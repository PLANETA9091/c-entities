//! L6 — module-side item tick core: the per-world persistent store, the
//! flush native (one JNI crossing per world-tick) and the section-cache
//! JNI up-call into CeHooks.itemSectionData.
//!
//! Persistent per-item state is MINIMAL by design: the batch carries the
//! full per-tick state (the collector reads the entity fields), the store
//! keeps only what Java cannot cheaply provide every tick — the cobweb
//! stuck multiplier, the supporting-block triple and the friction memo —
//! tagged by id so id-slot reuse cannot cross-contaminate.

use centities_core::itemtick::Aabb6;
use centities_core::sections::{PaletteEntry, SectionCache, SectionData, SectionGrid, AIR_IDX};
use centities_core::tick::{
    tick_item, tick_item_inactive, ItemState, Scratch, TickEnv, TickOutcome, AB_COMPLEX, AB_FALL,
    AB_FLUID, AB_STUCK, AB_UNLOADED,
};
use jvmti_bindings::env::JniEnv;
use jvmti_bindings::sys::jni;
use std::cell::RefCell;

use crate::HOOKS_CLASS_GLOBAL;

// Keep every item in a contiguous 200k-entity ID window resident.
// The full ID below still guards reuse after the mask wraps.
const STORE_CAP: usize = 1 << 18;
const STORE_MASK: u64 = (STORE_CAP - 1) as u64;

/// L169b: the return-value bit marking a TRUNCATED candidate list — the
/// buffer filled before the scan exhausted, so the returned entries are the
/// exact SCAN-ORDER PREFIX of the full stream. The Java consumer walks the
/// prefix; a fired merge is the vanilla absorb-stop, an exhausted prefix
/// costs one big-buffer rescan (the same deterministic query). Mirrors the
/// MS_TRUNC_BIT constant in CeHooks.java.
pub const MS_TRUNC_BIT: i32 = 0x4000_0000;

/// The L55-diag traced id (CE_RTRACE_ID) — shared by the FTICK flush print
/// and the CMT commit witness. Cached: the env is fixed for the process.
fn rtrace_id() -> i64 {
    static RT: std::sync::OnceLock<i64> = std::sync::OnceLock::new();
    *RT.get_or_init(|| {
        std::env::var("CE_RTRACE_ID")
            .ok()
            .and_then(|v| v.parse::<i64>().ok())
            .unwrap_or(-1)
    })
}

#[derive(Clone, Copy)]
struct ItemEntry {
    // Zero denotes an unused entry. Compare the complete ID on every lookup.
    id: i64,
    // L7 dispatch-owned state: for IF_NATIVE entries the STORE is the source
    // of truth (the dispatch guard suppresses the whole vanilla dispatcher,
    // so nothing else reads or writes these fields between flushes; the
    // applier mirrors every commit back into the entity). Probed external
    // mutations (setBoundingBox/setDeltaMovement prefixes) clear the item's
    // native mode, forcing a full vanilla tick + re-ingest.
    x: f64,
    y: f64,
    z: f64,
    dx: f64,
    dy: f64,
    dz: f64,
    age: i32,
    pickup_delay: i32,
    tick_count: i32,
    despawn_rate: i32,
    fall_dist: f32,
    on_ground: bool,
    /// Consecutive native aborts without a commit. >= 4 forces VANILLA_NEXT
    /// so a permanently-imprecise item cannot freeze forever (vanilla runs,
    /// the resync re-ingests, the streak resets).
    aborts: u8,
    // L6 persistent parts (Java cannot cheaply provide these every tick)
    stuck: (f64, f64, f64),
    sup: (i32, i32, i32),
    sup_present: bool,
    sup_no_blocks: bool,
    fr_pos: (i32, i32, i32),
    friction: f32,
    speed: f32,
    fr_step_special: bool,
    /// L150e: the noPhysics-probe memo (persists across flushes)
    np_rev: u64,
    np_valid: bool,
    np_stuck: bool,
    np_flags: u8,
    np_box: [f64; 6],
    /// L155: the rest fast-path memo (persists across flushes; cleared by
    /// every resync/vanilla ingest — the full body re-proves before
    /// re-arming).
    rest_valid: bool,
    rest_rev: u64,
    rest_dy: f64,
    /// L160: the flush generation this entry last participated in. The
    /// merge-scan pre-filter trusts pd/age/rate ONLY when the row was in
    /// the current flush's batch (the mirror is dispatch-fresh and
    /// natively modeled); 0 = never batched.
    sync_gen: u64,
    /// B21 (the kernel verdict walk): the LAST flush's i0-a2 verdict for
    /// this entry — 0 = none (the applier writes FAST_STAMP 0L, the
    /// dispatch slow chain re-approves), 1 = B_VERDICT (the active fast
    /// arm), 2 = B_VERDICT_INACT (the inactive fast arm). Written at the
    /// commit from the SAME bits the applier transcribes into FAST_STAMP;
    /// the validity rides verdict_gen (a per-flush decision).
    verdict: u8,
    /// B21: the flush generation the verdict was computed at. A stale gen
    /// (abort / resync / not batched) vetoes the fast verdict exactly like
    /// the zeroed FAST_STAMP does on the Java side.
    verdict_gen: u64,
    /// B22: the activation-truth ANCHOR — the batch ATI triple the item's
    /// LAST COMMITTED row carried (activatedTick + the isTemp/defAct flag
    /// byte). The packed rows consume the row's own ATI for the verdict
    /// recomputation: a cohort-hit row's ATI is the item's LAST APPEND-TIME
    /// capture, FROZEN (the L186 audit removed the refresh) — an item that
    /// arms the verdict stamp never re-anchors unless it re-appends (a
    /// slow-chain dispatch after a veto/belt tick). Feeding the LIVE field
    /// instead hit the immunity loop (the falling-phase grant wrote
    /// activatedTick = cur+100; the fresh capture kept the verdict ACTIVE
    /// for the whole grant window while vanilla rode the 1-in-20 wakeup —
    /// the armed-parity items-100k vy divergence, run 45249174531). The
    /// identity the parity proved: row ATI == the last commit's anchor, so
    /// the synthesized fast row consumes EXACTLY what the packed row would.
    at_anchor: i64,
    /// B22: the anchor's flag byte (bit0 = isTemporarilyActive, bit1 =
    /// defaultActivationState — the appendDispatch stamp layout).
    atf_anchor: u8,
}

impl ItemEntry {
    fn fresh() -> ItemEntry {
        ItemEntry {
            id: 0,
            x: 0.0,
            y: 0.0,
            z: 0.0,
            dx: 0.0,
            dy: 0.0,
            dz: 0.0,
            age: 0,
            pickup_delay: 0,
            tick_count: 0,
            // 6000 = vanilla default; a dispatch entry can only appear after
            // a resync flush ingested the real value, so this is a seatbelt.
            despawn_rate: 6000,
            fall_dist: 0.0,
            on_ground: false,
            aborts: 0,
            stuck: (0.0, 0.0, 0.0),
            sup: (0, 0, 0),
            sup_present: false,
            sup_no_blocks: false,
            fr_pos: (i32::MIN, i32::MIN, i32::MIN),
            friction: 0.6,
            speed: 1.0,
            fr_step_special: false,
            np_rev: 0,
            np_valid: false,
            np_stuck: false,
            np_flags: 0,
            np_box: [0.0; 6],
            rest_valid: false,
            rest_rev: 0,
            rest_dy: 0.0,
            sync_gen: 0,
            verdict: 0,
            verdict_gen: 0,
            at_anchor: 0,
            atf_anchor: 0,
        }
    }
}

/// Per-world: the item store + the section cache + the PERSISTENT flush
/// scratch (L8.2: the per-tick working arrays are reused instead of
/// reallocated — the previous fresh-Vec-per-flush scheme churned ~25 MB of
/// touched memory per tick at 100k items, page-faulting it in every time).
#[derive(Clone, Copy, Debug, Default, PartialEq, Eq)]
struct WalkKey {
    // A negative ID denotes a quiet item. Zero marks an unused slot.
    owner: i32,
    quiet_rev: i32,
    // Store the two-bit verdict alongside its flush generation.
    fast: u64,
}

pub struct ItemWorld {
    walk_keys: Vec<WalkKey>,
    entries: Vec<ItemEntry>,
    /// L160: bumped once per n_item_tick flush of THIS world; entries
    /// stamped with the current value carry tick-fresh pd/age/rate.
    flush_gen: u64,
    /// B22: the flush_gen value the LAST walk prep answered verdicts at.
    /// 0 = no prep this cycle. The fast-row validation requires the
    /// entry's verdict_gen to equal THIS value exactly (the verdict the
    /// walk consulted was computed at that flush and nothing re-wrote it
    /// between the prep and this flush — no flush ran in between).
    prep_gen: u64,
    pub grid: SectionGrid,
    // ---- flush scratch (sized to n; only grows) ----
    /// Phase-1 hydrated states, mutated in place by phase 2.
    sts: Vec<ItemState>,
    tickable: Vec<bool>,
    aborts_in: Vec<u8>,
    /// Phase-2 commit records (SoA, L8.2): a slim flag byte + the L6
    /// persistent parts. The physics fields ride in od/oi as before and are
    /// NOT duplicated here any more (the old fat CommitRec was ~200B x n
    /// = ~12MB of per-tick allocation and double-writes).
    c_flag: Vec<u8>,
    c_l6: Vec<L6Rec>,
    /// B22: per-row "this position is a synthesized fast row" flag — phase
    /// 2 ORs B22_FAST into the abort/normal bit writes, phase 3 inherits
    /// them (the compact-list rows keep the marker for loop B's routing).
    fr_flag: Vec<bool>,
}

/// The L6 persistent parts of one committed tick (store-only fields the
/// entity mirror does not carry).
#[derive(Clone, Copy, Default)]
struct L6Rec {
    stuck: [f64; 3],
    sup: [i32; 3],
    fr_pos: [i32; 3],
    friction: f32,
    speed: f32,
    /// sup_present | sup_no_blocks<<1 | fr_step_special<<2
    flags: u8,
    /// L150e: the noPhysics-probe memo (see ItemState.np_* in tick.rs)
    np_rev: u64,
    np_valid: bool,
    np_stuck: bool,
    np_flags: u8,
    np_box: [f64; 6],
    /// L155: the rest fast-path memo
    rest_valid: bool,
    rest_rev: u64,
    rest_dy: f64,
}

/// The full per-entry state snapshot used by the L7 dispatch protocol.
struct EntryState {
    x: f64,
    y: f64,
    z: f64,
    dx: f64,
    dy: f64,
    dz: f64,
    age: i32,
    pickup_delay: i32,
    tick_count: i32,
    despawn_rate: i32,
    fall_dist: f32,
    on_ground: bool,
}

impl ItemWorld {
    fn new() -> ItemWorld {
        ItemWorld {
            walk_keys: vec![WalkKey::default(); STORE_CAP],
            entries: (0..STORE_CAP).map(|_| ItemEntry::fresh()).collect(),
            flush_gen: 1,
            prep_gen: 0,
            grid: SectionGrid::new(),
            sts: Vec::new(),
            tickable: Vec::new(),
            aborts_in: Vec::new(),
            c_flag: Vec::new(),
            c_l6: Vec::new(),
            fr_flag: Vec::new(),
        }
    }

    #[inline]
    fn entry(&mut self, id: i64) -> &mut ItemEntry {
        let slot = (id as u64 & STORE_MASK) as usize;
        let e = &mut self.entries[slot];
        if e.id != id {
            *e = ItemEntry::fresh();
            e.id = id;
            self.walk_keys[slot] = WalkKey {
                owner: i32::try_from(id).unwrap_or(0).max(0),
                ..WalkKey::default()
            };
        }
        e
    }

    /// The exact item-membership test for index candidates: the shared
    /// query index holds EVERY entity (the push/mob wires), so a merge scan
    /// over a cell can hit a zombie standing on a dropped stack. The entry
    /// table is items-only (entry() ingests item state exclusively), and
    /// the id compare is exact — a live item in this world matches, a
    /// never-ingested or aliased slot does not.
    #[inline]
    fn is_live_item(&self, id: i64) -> bool {
        let e = &self.entries[(id as u64 & STORE_MASK) as usize];
        id != 0 && e.id == id
    }

    pub fn invalidate_section(&mut self, cx: i32, cy: i32, cz: i32) {
        self.grid.invalidate(cx, cy, cz);
    }
}

/// Allocate a store only for worlds that actually use the item engine.
pub struct ItemCore {
    pub worlds: Vec<Option<ItemWorld>>,
    /// B31: the last FD_PROBE_CNT this core saw (the fdSnap gate). The
    /// MIN sentinel makes the first dispatch untrusted — the mirror path
    /// establishes the store/field invariant first.
    pub fd_probe_seen: i32,
}

impl ItemCore {
    pub fn new() -> ItemCore {
        ItemCore {
            worlds: (0..8).map(|_| None).collect(),
            fd_probe_seen: i32::MIN,
        }
    }

    #[inline]
    pub fn world(&mut self, wid: usize) -> &mut ItemWorld {
        self.worlds[wid].get_or_insert_with(ItemWorld::new)
    }
}

// ---------------------------------------------------------------------------
// section provider: JNI up-call into CeHooks.itemSectionData
// ---------------------------------------------------------------------------

thread_local! {
    static SEC_B: RefCell<Vec<i32>> = const { RefCell::new(Vec::new()) };
    static SEC_D: RefCell<Vec<f64>> = const { RefCell::new(Vec::new()) };
}

pub fn make_provider(wid: i32) -> impl FnMut(i32, i32, i32, bool) -> Result<SectionData, ()> {
    use std::sync::atomic::Ordering::Relaxed;
    move |cx: i32, cy: i32, cz: i32, load: bool| -> Result<SectionData, ()> {
        SEC_UPCALLS.fetch_add(1, Relaxed);
        SEC_MIN_X.fetch_min(cx, Relaxed);
        SEC_MAX_X.fetch_max(cx, Relaxed);
        SEC_MIN_Y.fetch_min(cy, Relaxed);
        SEC_MAX_Y.fetch_max(cy, Relaxed);
        SEC_MIN_Z.fetch_min(cz, Relaxed);
        SEC_MAX_Z.fetch_max(cz, Relaxed);
        let hooks_cls = HOOKS_CLASS_GLOBAL.load(std::sync::atomic::Ordering::Acquire);
        if hooks_cls == 0 {
            SEC_ERRS.fetch_add(1, Relaxed);
            return Err(());
        }
        // These are the same persistent workers used by the item
        // applier. Keep the Java thread and its buffers across misses.
        let vm = cplug_sdk::vm() as *mut jni::JavaVM;
        if vm.is_null() || unsafe { (*vm).is_null() } {
            SEC_ERRS.fetch_add(1, Relaxed);
            return Err(());
        }
        let Some(env) = ap_worker_env(vm) else {
            SEC_ERRS.fetch_add(1, Relaxed);
            return Err(());
        };
        unsafe { item_section_upcall(&env, hooks_cls, wid, cx, cy, cz, load) }
    }
}

/// # Safety
/// `env` must belong to the currently attached worker.
unsafe fn item_section_upcall(
    env: &JniEnv,
    hooks_cls: usize,
    wid: i32,
    cx: i32,
    cy: i32,
    cz: i32,
    load: bool,
) -> Result<SectionData, ()> {
    let cls = hooks_cls as jni::jclass;
    let Some(mid) = env.get_static_method_id(cls, "itemSectionData", "(IIIIZ)[Ljava/lang/Object;") else {
        return Err(());
    };
    let raw = env.raw();
    let vt = *raw;
    let args: [jni::jvalue; 5] = [
        jni::jvalue { i: wid },
        jni::jvalue { i: cx },
        jni::jvalue { i: cy },
        jni::jvalue { i: cz },
        jni::jvalue { z: load as u8 },
    ];
    let result = ((*vt).CallStaticObjectMethodA)(raw, cls, mid, args.as_ptr());
    if env.exception_check() {
        env.exception_clear();
        return Err(());
    }
    if result.is_null() {
        return Err(());
    }
    if ((*vt).GetArrayLength)(raw, result) == 0 {
        ((*vt).DeleteLocalRef)(raw, result);
        return Ok(SectionData::all_air());
    }
    let arr_d = ((*vt).GetObjectArrayElement)(raw, result, 0);
    let arr_b = ((*vt).GetObjectArrayElement)(raw, result, 1);
    if arr_d.is_null() || arr_b.is_null() || env.exception_check() {
        env.exception_clear();
        ((*vt).DeleteLocalRef)(raw, arr_d);
        ((*vt).DeleteLocalRef)(raw, arr_b);
        ((*vt).DeleteLocalRef)(raw, result);
        return Err(());
    }
    let copied = SEC_D.with(|sd| {
        SEC_B.with(|sb| {
            let mut d = sd.borrow_mut();
            let mut b = sb.borrow_mut();
            let mut entry_n = 0;
            ((*vt).GetIntArrayRegion)(raw, arr_b, 4096, 1, &mut entry_n);
            if !(1..=256).contains(&entry_n) || env.exception_check() {
                env.exception_clear();
                return Err(());
            }
            d.resize(24 * entry_n as usize, 0.0);
            b.resize(4096, AIR_IDX as i32);
            ((*vt).GetDoubleArrayRegion)(raw, arr_d, 0, d.len() as i32, d.as_mut_ptr());
            ((*vt).GetIntArrayRegion)(raw, arr_b, 0, b.len() as i32, b.as_mut_ptr());
            if env.exception_check() {
                env.exception_clear();
                return Err(());
            }
            Ok(parse_section(&d, &b))
        })
    });
    ((*vt).DeleteLocalRef)(raw, arr_d);
    ((*vt).DeleteLocalRef)(raw, arr_b);
    ((*vt).DeleteLocalRef)(raw, result);
    copied
}

fn parse_section(d: &[f64], b: &[i32]) -> SectionData {
    // entries: PAL_STRIDE=24 doubles each: [collider-count (0..3),
    //          cuboid0 x0..z1, cuboid1 x0..z1, cuboid2 x0..z1,
    //          friction, speed, water, fluid, flags]
    // flags bits: cobweb=1, insideSpecial=2, stepSpecial=4, fallSpecial=8,
    //             shapeOverride=16, complex=32
    const F_COBWEB: f64 = 1.0;
    const F_INSIDE: f64 = 2.0;
    const F_STEP: f64 = 4.0;
    const F_FALL: f64 = 8.0;
    const F_SHAPE: f64 = 16.0;
    const F_COMPLEX: f64 = 32.0;
    let mut entries: Vec<PaletteEntry> = Vec::with_capacity(16);
    let mut complex = false;
    let mut any_fluid = false;
    let mut any_inside = false;
    for slot in 0..d.len() / 24 {
        let o = slot * 24;
        let flags = d[o + 23] as i64;
        let shape_override = flags & F_SHAPE as i64 != 0;
        let entry_complex = flags & F_COMPLEX as i64 != 0;
        let count = d[o].max(0.0).min(3.0) as usize;
        let mut colliders = Vec::with_capacity(count);
        if !shape_override && !entry_complex {
            for c in 0..count {
                let co = o + 1 + c * 6;
                colliders.push(Aabb6::new(
                    d[co],
                    d[co + 1],
                    d[co + 2],
                    d[co + 3],
                    d[co + 4],
                    d[co + 5],
                ));
            }
        }
        let entry = PaletteEntry {
            colliders,
            friction: d[o + 19] as f32,
            speed: d[o + 20] as f32,
            is_water: d[o + 21] != 0.0,
            has_fluid: d[o + 22] != 0.0,
            cobweb: flags & F_COBWEB as i64 != 0,
            entity_inside_special: flags & F_INSIDE as i64 != 0,
            step_on_special: flags & F_STEP as i64 != 0,
            fall_on_special: flags & F_FALL as i64 != 0,
        };
        // ABORT-STORM ROOT CAUSE (run 39927156887, b66f61b diag): cpx ~= 25k
        // aborts/flush with stuck/unl/fld/fal = 0. The Java provider (L8.2)
        // deliberately writes ZERO-cuboid shape-override entries (plants,
        // torches: getShape overridden, getCollisionShape empty everywhere)
        // with complex=0 — an empty collision shape is natively exact as 0
        // colliders for every vanilla block (context-sensitive collision
        // with boxes — fences, walls, chests, snow layers — carries
        // complex=32 from the Java side). This parser however re-poisoned
        // the whole section from the bare shape_override bit, undoing the
        // Java refinement: one tall-grass tuft in a 16^3 section aborted
        // every item sharing that section (~50% of the bench floor).
        // FIX: the section-complex decision trusts ONLY the complex bit.
        if entry_complex {
            complex = true;
        }
        if entry.has_fluid {
            any_fluid = true;
        }
        if entry.entity_inside_special {
            any_inside = true;
        }
        entries.push(entry);
        if entries.len() >= 256 {
            break;
        }
    }
    // Memory diet (the sparse-fill explosion): an all-air section stores NO
    // blocks array (empty Vec == air in the accessors), and the palette is
    // shrunk to its exact size — a 2400x2400-block fill touches ~500k
    // sections and the previous 8KB-per-section blocks array alone was 4GB
    // of mostly-air cache.
    let all_air = b[..4096].iter().all(|&v| v == 0);
    let blocks = if all_air {
        Vec::new()
    } else {
        let mut blocks = vec![AIR_IDX; 4096];
        for (i, v) in b.iter().take(4096).enumerate() {
            blocks[i] = *v as u16;
        }
        blocks
    };
    let mut entries = entries;
    entries.shrink_to_fit();
    SectionData {
        entries,
        blocks,
        complex,
        any_fluid,
        any_inside_special: any_inside,
    }
}

// ---------------------------------------------------------------------------
// the flush native
// ---------------------------------------------------------------------------

// out bits (mirror of TickOutcome + the mode protocol)
// The bit positions are the JAVA APPLIER'S CONTRACT (CeHooks.itemTickFlush):
// MOVED 1, ON_GROUND 2, IMPULSE 4, MERGE 32, DESPAWN 128, VOID 256,
// LAND 512 (1<<9), VANILLA_NEXT 2048 (1<<11), NATIVE_OK 4096 (1<<12),
// ABORTED 8192 (1<<13). (The pre-L8 constants had LAND/VANILLA_NEXT/ABORTED
// shifted one row: the applier then read aborted items as normal ones and
// applied zeros — the frozen-world CI failure.)
const B_MOVED: i32 = 1;
const B_ON_GROUND: i32 = 1 << 1;
const B_IMPULSE: i32 = 1 << 2;
const B_MERGE: i32 = 1 << 5;
/// Diagnostic: the merge cadence saw a floor change (rate 2, not 40) —
/// rides ONLY to feed the MS telemetry line (mv=1); the applier ignores it.
const B_MERGE2: i32 = 1 << 6;
const B_DESPAWN: i32 = 1 << 7;
const B_VOID: i32 = 1 << 8;
const B_LAND: i32 = 1 << 9;
const B_VANILLA_NEXT: i32 = 1 << 11;
const B_NATIVE_OK: i32 = 1 << 12;
const B_ABORTED: i32 = 1 << 13;
/// L16: post-tick delta is bit-identical to the pre-tick delta. Vanilla
/// still allocates a fresh Vec3 and rewrites the field every tick — the
/// FIELD VALUE is the same, so skipping the Java writeback is value-exact.
/// A resting item reaches the (0,0,0) fixed point after landing: gravity
/// (-0.04) is applied, move() collides and zeroes the collided axis, and
/// 0.0 * friction == 0.0 exactly — so the mask holds every tick after the
/// item settles and the flush drops the setDeltaMovement call entirely.
const B_DELTA_SAME: i32 = 1 << 14;
/// REST candidate: the tick was a VALUE fixed point (pos/delta/ground/fall
/// identical, no events, no vanilla_next) — the dispatch guard may run the
/// counter arithmetic (tickCount/totalEntityAge/age/pickupDelay/despawn)
/// inline and keep the item out of the flush cycle entirely. Wakes
/// (probes, section changes, the 256-tick belt) clear the rest mode; the
/// next full native tick re-proves it.
const B_REST_CAND: i32 = 1 << 15;
/// L78 TAIL_NONE: the Java applier's ENTIRE post-counter tail is a provable
/// no-op for this entry (DELTA_SAME + no event bits + the out-fd/pd/onGround
/// equal their pre-states; for inactive entries — no DESPAWN/VOID/LAND + the
/// out-pd equals the pre-pd). The applier skips straight to the next entry
/// after the counters — the skipped compares are exactly the ones the tails
/// would skip themselves.
const B_TAIL_NONE: i32 = 1 << 16;
/// L172a: the item stands on a speed-factor block (soul sand/honey) — the
/// quiet pass cannot replicate the extra dx/dz decay, so the stamp gate
/// refuses these (see TickOutcome::SPEED_FACTOR). Diagnostic/kill path:
/// the applier checks this bit before stamping.
const B_SPD: i32 = 1 << 22;
/// B31: the AP_FD core-proven fd-same verdict — the applier skips the
/// mirror slot load + compare when the core proved the field already
/// holds the emitted fd. The proof is two-legged: (a) the dispatch
/// chain is probe-clean (the fdSnap counter the dispatcher passes equals
/// the core's last-seen — any probeFallDistWrite between dispatches
/// bumps the counter and the WHOLE batch goes untrusted, riding the
/// exact L186 mirror which restores the store-owned fd over the
/// external write), and (b) st.fall_dist equals the pre-tick fd (pfall —
/// the store-hydrated last committed fd for the store rows, the live
/// field for the batch-carried rows) and no vanilla body ran for the
/// row (NATIVE_OK only — the VANILLA_NEXT/inactive rows never reach the
/// fd mirror region). Both legs together prove field == fd at apply
/// time, so the skip is value-exact by construction; the first dispatch
/// ever is untrusted (the seen sentinel starts MIN).
const B_FD_SAME: i32 = 1 << 26;

// B22 (doc 67): the kernel-owned fast rows — read-back bits. The verdict
// cohort's rows are synthesized from the store + the walk lane at phase 1;
// the applier routes their identity/ref through the sequential FAST_ROW
// lanes instead of the packed IB_ rows.
/// the row is a B22 fast row: the applier consumes FAST_ROW_KEY/REFS at
/// this position (the sequential fast cursor) and skips the stale IB_
/// id/ref/flags/ATI reads.
const B22_FAST: i32 = 1 << 23;
/// the row's tick ran the INACTIVE body (the applier's loop B routes the
/// inactive tail for fast rows without the stale IB_FLAGS read).
const B22_INACT: i32 = 1 << 24;
/// the row's post-tick pickupDelay equals its pre-tick value (the applier's
/// same-value skip for fast rows — the IB_I quad is stale for them).
const B22_PD_SAME: i32 = 1 << 25;
/// the row's pre-tick pickupDelay was the 32767 inert sentinel (the quiet
/// stamp's pd clause for fast rows — the IB_I quad is stale for them).
const B22_PD_INERT: i32 = 1 << 26;
/// the row's activation anchor carries isTemporarilyActive (bit0 of the
/// anchor's flag byte) — the applier's isTemp echo condition for fast rows
/// (the packed rows read the stale-but-faithful IB_ATI bit; the fast rows'
/// packed slot is foreign content).
const B22_ISTEMP: i32 = 1 << 27;

// L118-diag: the outcome-bits census (the merge=0 hunt) — module-level so
// both the per-item body and the flush-stats print reach them.
static CB_MERGE_S: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
static CB_ACT_S: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
static CB_INACT_S: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
static CB_TICKS_S: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
use CB_MERGE_S as CB_MERGE;
use CB_ACT_S as CB_ACT;
use CB_INACT_S as CB_INACT;
use CB_TICKS_S as CB_TICKS;
/// i0-a STAY verdict (doc 62): the Java dispatch guard's activation port
/// early-returns TRUE with ZERO side effects on the %4 rotation clause
/// ((tickCount+1+id) % 4 == 0 — itemCheckActive's first clause returns
/// before isTemporarilyActive=false). The core owns tick_count (the
/// applier mirrors it into e.tickCount) and the entity id, so the NEXT
/// dispatch's fast-path verdict is computable exactly here: the Java
/// guard (CeHooks.itemDispatch) skips the whole gate chain and appends
/// active. Inactive entries and the 256-tick belt keep the proven slow
/// chain (VANILLA_NEXT => no verdict; the applier clears the slot).
const B_STAY: i32 = 1 << 17;
/// i0-a2 (doc 62): the full verdict's decision — the fast path's active
/// flag (DISP_VAL); paired with B_IS_TEMP (the isTemporarilyActive
/// writeback bit).
const B_VERDICT: i32 = 1 << 18;
const B_IS_TEMP: i32 = 1 << 19;
/// i0-a2b: the INACTIVE verdict — the fast path appends with
/// IF_INACTIVE for these (the stamp covers ~100% of the steady state).
const B_VERDICT_INACT: i32 = 1 << 20;
/// i0-a2c: the activatedTick writeback is REAL (at_write was Some) — the
/// applier writes the Java field only then; the echo case (None) leaves
/// the field untouched (value-exact: the batch carried the current value).
const B_AT_WRITE: i32 = 1 << 21;

// flags from Java (mirror of CeHooks.IF_*)
const F_INACTIVE: i32 = 1;

/// i0-a2 (doc 62): the activation verdict — the EXACT port of
/// CeHooks.itemCheckActive, computed post-tick over the batch-carried
/// truth: `at` = the Java activatedTick at the NEXT dispatch (the
/// vanilla sweep's stamps ride it — the sweep runs before the
/// dispatches), `was_temp` = the field's pre-verdict value, `def` =
/// defaultActivationState. The clause order is the port's; the Java-
/// visible side effects return packed: (is_active, at_write, is_temp).
///
/// The port for reference (the %4 clause first — ZERO side effects):
///   tc = tickCount+1; if ((tc+id) % 4 == 0) return true;
///   if (defaultActivationState) return true;
///   if (tc < 200) return true;
///   isActive = activatedTick >= cur; isTemporarilyActive = false;
///   if (!isActive && (cur - activatedTick - 1) % 20 == 0) {
///       i = itemImmunities(e); if (i >= 0) activatedTick = cur + i;
///       else isTemporarilyActive = true; isActive = true; }
///   return isActive;
///
/// L118 THE SWEEP-TIME CONVENTIONS (the parity-items zero-merge root, red
/// since i0-a2b): the verdict serves the NEXT tick's ACTIVATION SWEEP, and
/// the sweep reads the entity's tickCount BEFORE that tick's dispatcher
/// increment plus the NEXT MinecraftServer.currentTick — the port's
/// dispatch-time conventions (tc = post-++ tickCount, cur = this tick)
/// shifted EVERY clause by one: the %4 exception fired on the wrong tick
/// (the no-player parity legs went 100% inactive — the full body never
/// ran — tick_item_inactive served counters only — the merge cadence,
/// which lives in the full body, never fired: merge=0, the ON leg kept
/// 20000 items while vanilla merged 3463). The javap ground truth
/// (ActivationRange.checkIfActive, 26.3-249): the sweep's tickCount = the
/// post-previous-tick value = st.tick_count (the core's post-body mirror)
/// = tc - 1, and the sweep's currentTick = this batch's cur_tick + 1.
///
/// itemImmunities for a NATIVE item reduces exactly: fire routes vanilla
/// (the mirror carries no fire — the water/lava/fire gates), the
/// activatedImmunityTick clause is dead (CeHooks never writes the field —
/// javap cross-check), water routes vanilla — the remaining: !onGround →
/// 100, onGround && |dv|² > 9.999999747378752E-6 → 100, else -1.
#[inline]
fn activation_verdict(
    id: i64,
    tc: i32,
    tenv: &TickEnv,
    at: i64,
    was_temp: bool,
    def: bool,
    on_ground: bool,
    dx: f64,
    dz: f64,
) -> (bool, Option<i64>, bool) {
    // L119 THE PHASE FIX (the L118 sweep-time note mis-read tickNonPassenger):
    // the verdict tc argument = st.tick_count + 1 = POST_{T+1} = EXACTLY the
    // tickCount the vanilla checkIfActive reads — ServerLevel.tickNonPassenger
    // 26.3-249 offsets 55-62: commonTick (tickCount++) runs BEFORE
    // checkIfActive, so the sweep sees the POST value, not the PRE. The Java
    // source (CeHooks.itemCheckActive, tc = e.tickCount + 1) was always
    // right; the port's "- 1" and "tc < 201" were the off-by-ones — the
    // %4 activation phase was inverted (vanilla-active ticks went inactive
    // and vice versa) and POST=200 granted one extra active tick (the L52
    // bug class, reintroduced). Byte-exact ground trace: run tr29, OFF id 29
    // moved at POST tc 15/19/23 = (tc+id)%4==0 with tc<200 active-everywhere.
    if ((tc as i64 + id) % 4) == 0 {
        return (true, None, was_temp);
    }
    if def {
        return (true, None, was_temp);
    }
    if tc < 200 {
        return (true, None, was_temp);
    }
    let cur = tenv.cur_tick as i64 + 1;
    let mut is_active = at >= cur;
    let mut at_write: Option<i64> = None;
    let mut is_temp = false; // e.isTemporarilyActive = false (the port writes it)
    if !is_active && (cur - at - 1) % 20 == 0 {
        let dv2 = dx * dx + dz * dz;
        let immunity: i64 = if !on_ground || dv2 > 9.999_999_747_378_752E-6 {
            100
        } else {
            -1
        };
        if immunity >= 0 {
            at_write = Some(cur + immunity);
        } else {
            is_temp = true;
        }
        is_active = true;
    }
    (is_active, at_write, is_temp)
}
#[allow(dead_code)]
const F_NATIVE: i32 = 2;
const F_RESYNC: i32 = 4;
const F_FRIC_OFF: i32 = 8;
const F_FORCE_VANILLA: i32 = 16;
const F_ON_GROUND: i32 = 32;

static FLUSH_NANOS: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
static FLUSH_COUNT: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
/// Diagnostics: how many section up-calls the provider served and how many
/// SectionData slots the grid retains (the CI 100k-mod legs exploded RSS at
/// ~300MB/s with NMT flat — this line names the growing structure).
static SEC_UPCALLS: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
/// Provider coordinate extremes: if the gather feeds garbage (NaN/huge
/// deltas), these explode — the 100k fill showed 457k retained sections for
/// ~12k items, which is impossible for sane coords.
static SEC_MIN_X: std::sync::atomic::AtomicI32 = std::sync::atomic::AtomicI32::new(i32::MAX);
static SEC_MAX_X: std::sync::atomic::AtomicI32 = std::sync::atomic::AtomicI32::new(i32::MIN);
static SEC_MIN_Y: std::sync::atomic::AtomicI32 = std::sync::atomic::AtomicI32::new(i32::MAX);
static SEC_MAX_Y: std::sync::atomic::AtomicI32 = std::sync::atomic::AtomicI32::new(i32::MIN);
static SEC_MIN_Z: std::sync::atomic::AtomicI32 = std::sync::atomic::AtomicI32::new(i32::MAX);
static SEC_MAX_Z: std::sync::atomic::AtomicI32 = std::sync::atomic::AtomicI32::new(i32::MIN);
static SEC_ERRS: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);

fn cst_ab(a: &std::sync::atomic::AtomicU64) -> u64 {
    a.load(std::sync::atomic::Ordering::Relaxed)
}

fn proc_rss_mb() -> u64 {
    // /proc/self/statm: [total, resident, ...] in 4KB pages
    let Ok(s) = std::fs::read_to_string("/proc/self/statm") else {
        return 0;
    };
    s.split_whitespace()
        .nth(1)
        .and_then(|v| v.parse::<u64>().ok())
        .map(|pages| pages * 4096 / 1024 / 1024)
        .unwrap_or(0)
}

/// B22 (doc 67): the fast-row KEY stream validation — the positions ride
/// bits 40+, must STRICTLY increase and land inside the batch; the id half
/// (bits 0-31) must be nonzero. Any drift refuses the whole tick (the
/// flush's rc != 0 path recovers vanilla-exact).
fn b22_keys_valid(keys: &[i64], n: usize) -> bool {
    let mut prev: i64 = -1;
    for &k in keys {
        let pos = k >> 40;
        if pos <= prev || pos >= n as i64 || (k & 0xFFFF_FFFF) == 0 {
            return false;
        }
        prev = pos;
    }
    true
}

/// B22: the fast-row store validation — the entry must be THIS id (the
/// full-id membership test, slot aliasing cannot cross) and carry the
/// verdict the walk consulted, committed at the prep's generation. A
/// verdict_gen older than prep_gen means the verdict died (an abort, a
/// resync, a vanilla_next) — the prep's own gate would have answered 0 and
/// the walk would have run the exact chain, so a live KEY with a stale
/// verdict is drift; the row aborts (one frozen tick, exact recovery).
fn b22_row_valid(ent: &ItemEntry, eid: i64, prep_gen: u64, want_verdict: u8) -> bool {
    eid != 0 && ent.id == eid
        && prep_gen != 0
        && ent.verdict_gen == prep_gen
        && ent.verdict == want_verdict
}

thread_local! {
    static T_IDS: RefCell<Vec<i64>> = const { RefCell::new(Vec::new()) };
    static T_FLAGS: RefCell<Vec<i32>> = const { RefCell::new(Vec::new()) };
    static T_IND: RefCell<Vec<f64>> = const { RefCell::new(Vec::new()) };
    static T_INI: RefCell<Vec<i32>> = const { RefCell::new(Vec::new()) };
    static T_OUTD: RefCell<Vec<f64>> = const { RefCell::new(Vec::new()) };
    static T_OUTI: RefCell<Vec<i32>> = const { RefCell::new(Vec::new()) };
    /// i0-a2 (doc 62): the per-entry activation truth — [atLo, atHi, flags2]
    /// (flags2: bit0 = isTemporarilyActive, bit1 = defaultActivationState),
    /// packed by the flush from the live entities (the vanilla sweep's
    /// stamps ride it).
    static T_ATI: RefCell<Vec<i32>> = const { RefCell::new(Vec::new()) };
    /// B22: the walk's fast-row lane — FAST_ROW_KEY longs
    /// ([63..40) = the batch position, [33] inactive, [32] pd-dirty,
    /// [31..0] = the entity id) and the sparse pd lane (read only when
    /// the KEY's dirty bit is set). The activation truth rides the
    /// STORE's anchor (at_anchor/atf_anchor — the last committed row's
    /// ATI triple), NOT a fresh field capture: the packed path's verdict
    /// consumes the row's own frozen ATI, and the identity the parity
    /// proved is anchor == row ATI.
    static T_FRK: RefCell<Vec<i64>> = const { RefCell::new(Vec::new()) };
    static T_FRPD: RefCell<Vec<i32>> = const { RefCell::new(Vec::new()) };
}

// ================================================================
// b114 — THE ITEMFLUSH NATIVE APPLY (doc 70 §3; the fresh census §1e:
// itemFlush 19.52% of the window — bucket self 33.6% + getBoolean 12.5%
// + putObject/putInt ≈ 5-8 ms untaxed). The loop-B STATIC arms (the
// delta write, the AP-FD mirror, the AP-GROUND mirror, the HAS_IMPULSE
// store) leave the tick thread onto the rayon pool — the b32
// quiet-sweep worker pattern: per-worker attached env (a daemon attach,
// latched per thread), disjoint rows, the fold at the join. THE
// ORDER-SENSITIVE CLASS STAYS JAVA (the b103 license + the pd
// field-read-order analysis): the counters block, the verdict tables,
// the quiet stamps, PICKUPDELAY/PD_DIRTY (the merge absorb's
// pickupDelay = Math.max(this, other) + isMergableFast read the
// candidate's LIVE pd field — vanilla's mid-loop view serves pd_pre for
// the not-yet-visited rows; an upfront native pd write would serve
// pd_post and shift the survivor's max by one decay step — the serial
// write order IS the vanilla order), setPos/MOVED (probeBox + the
// positional drain), the MERGE scan, the inactive arm, the
// DESPAWN/VOID/LAND events, the i0-c tracker-quiet expansion.
//
// THE WORKER SHAPE (three phases per chunk, the JNI spec discipline):
//   P2: the mirror/marker arrays pinned via GetPrimitiveArrayCritical —
//       PURE array reads/writes only (no JNI calls inside the critical)
//       — the row decisions, the mirror stamps, the counters, the two
//       emission lists (work/i0c, compact order preserved).
//   P4: the criticals released — the JNI writes per action row
//       (GetObjectArrayElement + the NewObject Vec3 + SetObjectField /
//       SetDoubleField / SetBooleanField + DeleteLocalRef), the
//       first-apply field reads, the deferred mirror stamps collected.
//   P5: the short pure-array re-pin — the deferred stamps land.
// The seen==cn invariant is the FATAL class; any internal failure
// flags err → the caller returns rc=-2 → the Java side runs the EXACT
// pre-b114 serial arms (the graceful degrade, the qs quietPass
// fallback precedent) with the belt err witness.
// ================================================================

/// The boot-once applier context (the QsCtx license: the global refs +
/// the field ids are captured ONCE on the server thread; the workers
/// only read them; the chunk rows are DISJOINT so the concurrent JNI
/// field writes never collide).
struct ApCtx {
    vm: *mut jni::JavaVM,
    items: jni::jobject, // the global ref of IB_ITEM (static final)
    fast_refs: std::cell::UnsafeCell<jni::jobject>, // the lazy global ref of FAST_ROW_REFS (null until the first non-null param)
    fid_pd: jni::jfieldID, // ItemEntity.pickupDelay "I" (the arm stays serial — kept for the wire symmetry)
    fid_fd: jni::jfieldID, // Entity.fallDistance "D"
    fid_gd: jni::jfieldID, // Entity.onGround "Z"
    fid_ns: jni::jfieldID, // Entity.needsSync "Z"
    fid_dm: jni::jfieldID, // Entity.deltaMovement "Lnet/minecraft/world/phys/Vec3;"
    vec3_cls: jni::jobject, // the global ref of Vec3.class
    mid_vec3: jni::jmethodID, // Vec3.<init> (DDD)V
    amask: usize,        // ARENA.length - 1 (derived from RM_BIT's length)
    arr_len: usize,      // the mirror arrays' shared length (= amask + 1)
}
unsafe impl Send for ApCtx {}
unsafe impl Sync for ApCtx {}

static AP_CTX: std::sync::Mutex<Option<std::sync::Arc<ApCtx>>> =
    std::sync::Mutex::new(None);
/// The permanent veto latch: a failed boot init retires the applier for
/// the process — the caller returns rc=-2 and the Java side serves the
/// exact serial arms from then on.
static AP_DEAD: std::sync::atomic::AtomicBool = std::sync::atomic::AtomicBool::new(false);

/// The per-worker JNIEnv latch (the qs_worker_env twin): rayon workers
/// persist, so each attaches to the JVM exactly once (as a daemon) and
/// reuses the env forever.
fn ap_worker_env(vm: *mut jni::JavaVM) -> Option<JniEnv> {
    thread_local! {
        static WENV: std::cell::Cell<*mut jni::JNIEnv> =
            const { std::cell::Cell::new(std::ptr::null_mut()) };
    }
    WENV.with(|c| {
        let cur = c.get();
        if !cur.is_null() {
            return Some(unsafe { JniEnv::from_raw(cur) });
        }
        unsafe {
            let attach = (**vm).AttachCurrentThreadAsDaemon;
            let mut p: *mut std::ffi::c_void = std::ptr::null_mut();
            if attach(vm, &mut p, std::ptr::null_mut()) != jni::JNI_OK || p.is_null() {
                return None;
            }
            let env = p as *mut jni::JNIEnv;
            c.set(env);
            Some(JniEnv::from_raw(env))
        }
    })
}

/// The per-chunk apply result (the parallel fold unit).
#[derive(Default)]
struct ApChunk {
    work: Vec<i32>,
    i0c: Vec<i32>,
    // the P4 action rows: (batch index i, fast-lane index, is_fast,
    // payload…) — the ref resolution rides the BATCH index for the packed
    // rows (IB_ITEM[i]) and the LANE index for the fast rows
    // (FAST_ROW_REFS[lane]); the compact-list position jx is NOT the
    // batch index (the parity-items T389/T639 drift root cause: the
    // first cut resolved by jx and wrote the deltas to the WRONG
    // entities whenever TAIL_NONE rows preceded in the batch).
    delta_rows: Vec<(u32, u32, bool, f64, f64, f64)>,
    fd_rows: Vec<(u32, u32, bool, i32, f32)>,
    fd_defers: Vec<(u32, u32, bool, i32, f32)>,
    gd_rows: Vec<(u32, u32, bool, i32, bool)>,
    gd_defers: Vec<(u32, u32, bool, i32, bool)>,
    imp_rows: Vec<(u32, u32, bool)>,
    delta_w: u64,
    dsame: u64,
    fd_w: u64,
    gd_w: u64,
    imp_w: u64,
    rest_w: u64,
    inactive_w: u64,
    pd_work: u64,
    sentinel: u64,
    seen: u64,
    rm_skip: u64,
    belt_skip: u64,
    err: bool,
}

/// The boot-once context ensure (the QS_CTX pattern): the global refs +
/// the field ids + the Vec3 ctor captured on the server thread; a miss
/// latches AP_DEAD (the honest retire) and returns None.
unsafe fn ap_ctx_ensure(
    e: &JniEnv,
    items: jni::jobjectArray,
    fast_refs: jni::jobjectArray,
    item_cls: jni::jclass,
    entity_cls: jni::jclass,
    vec3_cls: jni::jclass,
    rm_bit: jni::jintArray,
    rest_gen: jni::jintArray,
    ap_fd: jni::jfloatArray,
    ap_ground: jni::jbyteArray,
) -> Option<std::sync::Arc<ApCtx>> {
    if AP_DEAD.load(std::sync::atomic::Ordering::Relaxed) {
        return None;
    }
    let raw = e.raw();
    let vt = *raw;
    let mut g = match AP_CTX.lock() {
        Ok(g) => g,
        Err(_) => {
            AP_DEAD.store(true, std::sync::atomic::Ordering::Relaxed);
            return None;
        }
    };
    if let Some(c) = g.as_ref() {
        // the IB_ITEM is a static final array — the IsSameObject sanity
        // gate per call (the qs arena pattern); a mismatch retires the
        // applier honestly.
        if !e.is_same_object(c.items, items as jni::jobject) {
            drop(g);
            AP_DEAD.store(true, std::sync::atomic::Ordering::Relaxed);
            return None;
        }
        // the lazy FAST_ROW_REFS capture (the lane allocates on the first
        // armed fast visit — the boot call may pass null).
        let fr_cur = (*c.fast_refs.get()) as jni::jobject;
        if !fast_refs.is_null() {
            if fr_cur.is_null() {
                let gref = e.new_global_ref(fast_refs as jni::jobject);
                if gref.is_null() {
                    drop(g);
                    AP_DEAD.store(true, std::sync::atomic::Ordering::Relaxed);
                    return None;
                }
                *c.fast_refs.get() = gref;
            } else if !e.is_same_object(fr_cur, fast_refs as jni::jobject) {
                drop(g);
                AP_DEAD.store(true, std::sync::atomic::Ordering::Relaxed);
                return None;
            }
        }
        // the mirror arrays' length gate (the per-call sanity; the arrays
        // are stable statics so a mismatch names a Java-side resize —
        // never expected, fail-closed).
        let len = ((*vt).GetArrayLength)(raw, rm_bit as jni::jobject) as usize;
        if len != c.arr_len
            || ((*vt).GetArrayLength)(raw, ap_fd as jni::jobject) as usize != c.arr_len
            || ((*vt).GetArrayLength)(raw, ap_ground as jni::jobject) as usize != c.arr_len
            || ((*vt).GetArrayLength)(raw, rest_gen as jni::jobject) as usize != c.arr_len
        {
            drop(g);
            AP_DEAD.store(true, std::sync::atomic::Ordering::Relaxed);
            return None;
        }
        return Some(c.clone());
    }
    // ---- the first-ever boot ----
    let items_g = e.new_global_ref(items as jni::jobject);
    let vec3_g = e.new_global_ref(vec3_cls as jni::jobject);
    if items_g.is_null() || vec3_g.is_null() {
        drop(g);
        AP_DEAD.store(true, std::sync::atomic::Ordering::Relaxed);
        return None;
    }
    let (Some(f_pd), Some(f_fd), Some(f_gd), Some(f_ns), Some(f_dm)) = (
        e.get_field_id(item_cls, "pickupDelay", "I"),
        e.get_field_id(entity_cls, "fallDistance", "D"),
        e.get_field_id(entity_cls, "onGround", "Z"),
        e.get_field_id(entity_cls, "needsSync", "Z"),
        e.get_field_id(
            entity_cls,
            "deltaMovement",
            "Lnet/minecraft/world/phys/Vec3;",
        ),
    ) else {
        drop(g);
        AP_DEAD.store(true, std::sync::atomic::Ordering::Relaxed);
        return None;
    };
    let Some(mid) = e.get_method_id(vec3_cls, "<init>", "(DDD)V") else {
        drop(g);
        AP_DEAD.store(true, std::sync::atomic::Ordering::Relaxed);
        return None;
    };
    let Ok(vm) = e.get_java_vm() else {
        drop(g);
        AP_DEAD.store(true, std::sync::atomic::Ordering::Relaxed);
        return None;
    };
    let len = ((*vt).GetArrayLength)(raw, rm_bit as jni::jobject) as usize;
    if len == 0
        || ((*vt).GetArrayLength)(raw, ap_fd as jni::jobject) as usize != len
        || ((*vt).GetArrayLength)(raw, ap_ground as jni::jobject) as usize != len
        || ((*vt).GetArrayLength)(raw, rest_gen as jni::jobject) as usize != len
    {
        drop(g);
        AP_DEAD.store(true, std::sync::atomic::Ordering::Relaxed);
        return None;
    }
    let fr_g = if fast_refs.is_null() {
        std::ptr::null_mut()
    } else {
        let gref = e.new_global_ref(fast_refs as jni::jobject);
        if gref.is_null() {
            drop(g);
            AP_DEAD.store(true, std::sync::atomic::Ordering::Relaxed);
            return None;
        }
        gref
    };
    let c = std::sync::Arc::new(ApCtx {
        vm,
        items: items_g,
        fast_refs: std::cell::UnsafeCell::new(fr_g),
        fid_pd: f_pd,
        fid_fd: f_fd,
        fid_gd: f_gd,
        fid_ns: f_ns,
        fid_dm: f_dm,
        vec3_cls: vec3_g,
        mid_vec3: mid,
        amask: len - 1,
        arr_len: len,
    });
    *g = Some(c.clone());
    Some(c)
}

/// The Send-licensed call-scoped args (the arrays are stable JVM refs
/// for the call's duration; the workers use them only inside the join —
/// the QsCtx partition license: the chunk rows are disjoint).
struct ApArgs {
    items: jni::jobjectArray,
    fast_refs: jni::jobjectArray,
    ap_fd: jni::jfloatArray,
    ap_ground: jni::jbyteArray,
    rest_gen: jni::jintArray,
    rm_bit: jni::jintArray,
    fd_armed: bool,
    gd_armed: bool,
    amask: usize,
    arr_len: usize,
}
unsafe impl Send for ApArgs {}
unsafe impl Sync for ApArgs {}

/// The b114 apply phase: the compact list walks the rayon pool, the
/// static arms write through JNI, the fold merges the counters + the
/// emission lists. Returns Ok(()) when the phase completed (the caller
/// returns rc=0), Err(()) on any internal failure (the caller returns
/// rc=-2 — the Java side serves the exact serial arms).
#[allow(clippy::too_many_arguments)]
unsafe fn item_apply_phase(
    e: &JniEnv,
    od: &[f64],
    oi: &[i32],
    idv: &[i64],
    fv: &[i32],
    iv: &[i32],
    frk: &[i64],
    frpd: &[i32],
    fast_n: usize,
    cn: usize,
    n: usize,
    items: jni::jobjectArray,
    fast_refs: jni::jobjectArray,
    ap_fd: jni::jfloatArray,
    ap_ground: jni::jbyteArray,
    rest_gen: jni::jintArray,
    rm_bit: jni::jintArray,
    apply_out: jni::jintArray,
    apply_work: jni::jintArray,
    apply_flags: i32,
    item_cls: jni::jclass,
    entity_cls: jni::jclass,
    vec3_cls: jni::jclass,
) -> Result<(), ()> {
    let raw = e.raw();
    let vt = *raw;
    if oi.len() < n * 5 + 1 || cn > n {
        return Err(());
    }
    let list: &[i32] = &oi[n * 4 + 1..n * 4 + 1 + cn];
    let Some(ctx) = ap_ctx_ensure(
        e,
        items,
        fast_refs,
        item_cls,
        entity_cls,
        vec3_cls,
        rm_bit,
        rest_gen,
        ap_fd,
        ap_ground,
    ) else {
        return Err(());
    };
    let fd_armed = apply_flags & 2 != 0;
    let gd_armed = apply_flags & 4 != 0;

    // ---- the parallel apply: row chunks on the rayon pool ----
    use rayon::prelude::*;
    let n_threads = rayon::current_num_threads().max(1);
    const CHUNK_ROWS: usize = 8192;
    let chunk = if n_threads <= 1 { cn.max(1) } else { CHUNK_ROWS };
    let n_chunks = cn.div_ceil(chunk);
    let args = ApArgs {
        items,
        fast_refs,
        ap_fd,
        ap_ground,
        rest_gen,
        rm_bit,
        fd_armed,
        gd_armed,
        amask: ctx.amask,
        arr_len: ctx.arr_len,
    };
    let ctx_ref: &ApCtx = &ctx;
    let results: Vec<Option<ApChunk>> = (0..n_chunks)
        .into_par_iter()
        .map(|ci| {
            let js = ci * chunk;
            let je = ((js + chunk) as usize).min(cn);
            if js >= je {
                return None;
            }
            let Some(wenv) = ap_worker_env((*ctx_ref).vm) else {
                return None; // the attach failure: the caller vetoes the tick
            };
            ap_chunk_apply(
                &wenv, ctx_ref, &args, js, je, list, od, oi, idv, fv, iv, frk, frpd, fast_n,
            )
        })
        .collect();
    // ---- the fold (chunk order = compact order) ----
    let mut work: Vec<i32> = Vec::new();
    let mut i0c: Vec<i32> = Vec::new();
    let mut delta_rows: Vec<(u32, u32, bool, f64, f64, f64)> = Vec::new();
    let mut fd_rows: Vec<(u32, u32, bool, i32, f32)> = Vec::new();
    let mut fd_defers: Vec<(u32, u32, bool, i32, f32)> = Vec::new();
    let mut gd_rows: Vec<(u32, u32, bool, i32, bool)> = Vec::new();
    let mut gd_defers: Vec<(u32, u32, bool, i32, bool)> = Vec::new();
    let mut imp_rows: Vec<(u32, u32, bool)> = Vec::new();
    let mut delta_w = 0u64;
    let mut dsame = 0u64;
    let mut fd_w = 0u64;
    let mut gd_w = 0u64;
    let mut imp_w = 0u64;
    let mut rest_w = 0u64;
    let mut inactive_w = 0u64;
    let mut pd_work = 0u64;
    let mut sentinel = 0u64;
    let mut seen = 0u64;
    let mut rm_skip = 0u64;
    let mut belt_skip = 0u64;
    for r in &results {
        let Some(c) = r else {
            return Err(()); // a worker attach failure: the caller vetoes
        };
        if c.err {
            return Err(());
        }
        work.extend_from_slice(&c.work);
        i0c.extend_from_slice(&c.i0c);
        delta_rows.extend_from_slice(&c.delta_rows);
        fd_rows.extend_from_slice(&c.fd_rows);
        fd_defers.extend_from_slice(&c.fd_defers);
        gd_rows.extend_from_slice(&c.gd_rows);
        gd_defers.extend_from_slice(&c.gd_defers);
        imp_rows.extend_from_slice(&c.imp_rows);
        delta_w += c.delta_w;
        dsame += c.dsame;
        fd_w += c.fd_w;
        gd_w += c.gd_w;
        imp_w += c.imp_w;
        rest_w += c.rest_w;
        inactive_w += c.inactive_w;
        pd_work += c.pd_work;
        sentinel += c.sentinel;
        seen += c.seen;
        rm_skip += c.rm_skip;
        belt_skip += c.belt_skip;
    }
    if seen != cn as u64 {
        // the tc= 1:1 lesson: the walk invariant is the FATAL class
        return Err(());
    }
    if work.len() + i0c.len()
        > ((*vt).GetArrayLength)(raw, apply_work as jni::jobject) as usize
    {
        return Err(());
    }

    // ---- P4: the JNI writes (no criticals held) ----
    let fr_cur = (*ctx.fast_refs.get()) as jni::jobject;
    let mut fd_stamps: Vec<(i32, f32)> = Vec::with_capacity(fd_defers.len());
    let mut gd_stamps: Vec<(i32, bool)> = Vec::with_capacity(gd_defers.len());
    // the row ref resolve: the packed rows ride IB_ITEM[row], the fast
    // rows ride FAST_ROW_REFS[lane] (the null lane ref = the honest fail).
    macro_rules! row_ref {
        ($bi:expr, $lane:expr, $fast:expr) => {{
            let (arr, idx): (jni::jobject, jni::jsize) = if $fast {
                if fr_cur.is_null() {
                    return Err(());
                }
                (fr_cur, ($lane) as jni::jsize)
            } else {
                (items as jni::jobject, ($bi) as jni::jsize)
            };
            let obj = ((*vt).GetObjectArrayElement)(raw, arr, idx);
            if obj.is_null() {
                return Err(());
            }
            obj
        }};
    }
    macro_rules! chk {
        () => {
            if e.exception_check() {
                e.exception_clear();
                return Err(());
            }
        };
    }
    for &(bi, lane, fast, dx, dy, dz) in &delta_rows {
        let obj = row_ref!(bi, lane, fast);
        let jargs = [
            jni::jvalue { d: dx },
            jni::jvalue { d: dy },
            jni::jvalue { d: dz },
        ];
        let v = ((*vt).NewObjectA)(raw, ctx.vec3_cls, ctx.mid_vec3, jargs.as_ptr());
        if v.is_null() {
            ((*vt).DeleteLocalRef)(raw, obj);
            chk!();
            return Err(());
        }
        ((*vt).SetObjectField)(raw, obj, ctx.fid_dm, v);
        ((*vt).DeleteLocalRef)(raw, v);
        ((*vt).DeleteLocalRef)(raw, obj);
        chk!();
    }
    for &(bi, lane, fast, _slot, fdv) in &fd_rows {
        let obj = row_ref!(bi, lane, fast);
        ((*vt).SetDoubleField)(raw, obj, ctx.fid_fd, fdv as f64);
        ((*vt).DeleteLocalRef)(raw, obj);
        chk!();
    }
    for &(bi, lane, fast, slot, fdv) in &fd_defers {
        let obj = row_ref!(bi, lane, fast);
        let cur = ((*vt).GetDoubleField)(raw, obj, ctx.fid_fd);
        // the NaN-path verbatim: the stamp lands ONLY on a real write
        // (fd == cur leaves the mirror NaN — the next apply re-reads).
        if (fdv as f64) != cur {
            ((*vt).SetDoubleField)(raw, obj, ctx.fid_fd, fdv as f64);
            fd_stamps.push((slot, fdv));
        }
        ((*vt).DeleteLocalRef)(raw, obj);
        chk!();
    }
    for &(bi, lane, fast, _slot, want) in &gd_rows {
        let obj = row_ref!(bi, lane, fast);
        ((*vt).SetBooleanField)(raw, obj, ctx.fid_gd, want as jni::jboolean);
        ((*vt).DeleteLocalRef)(raw, obj);
        chk!();
    }
    for &(bi, lane, fast, slot, want) in &gd_defers {
        let obj = row_ref!(bi, lane, fast);
        let cur = ((*vt).GetBooleanField)(raw, obj, ctx.fid_gd) != 0;
        if want != cur {
            ((*vt).SetBooleanField)(raw, obj, ctx.fid_gd, want as jni::jboolean);
        }
        // the net first-apply stamp: the serial arm stores cur?2:1 then
        // want?2:1 on a flip — the fold is want?2:1 in both branches.
        gd_stamps.push((slot, want));
        ((*vt).DeleteLocalRef)(raw, obj);
        chk!();
    }
    for &(bi, lane, fast) in &imp_rows {
        let obj = row_ref!(bi, lane, fast);
        ((*vt).SetBooleanField)(raw, obj, ctx.fid_ns, 1);
        ((*vt).DeleteLocalRef)(raw, obj);
        chk!();
    }

    // ---- P5: the deferred mirror stamps (the short pure-array re-pin) ----
    if !fd_stamps.is_empty() {
        let p = ((*vt).GetPrimitiveArrayCritical)(raw, ap_fd as jni::jobject, std::ptr::null_mut());
        if p.is_null() {
            return Err(());
        }
        let fp = p as *mut f32;
        for &(slot, fdv) in &fd_stamps {
            *fp.add(slot as usize) = fdv;
        }
        ((*vt).ReleasePrimitiveArrayCritical)(raw, ap_fd as jni::jobject, p, 0);
    }
    if !gd_stamps.is_empty() {
        let p = ((*vt).GetPrimitiveArrayCritical)(
            raw,
            ap_ground as jni::jobject,
            std::ptr::null_mut(),
        );
        if p.is_null() {
            return Err(());
        }
        let gp = p as *mut i8;
        for &(slot, want) in &gd_stamps {
            *gp.add(slot as usize) = if want { 2 } else { 1 };
        }
        ((*vt).ReleasePrimitiveArrayCritical)(raw, ap_ground as jni::jobject, p, 0);
    }

    // ---- the write-backs: the emission lists + the out counters ----
    if !work.is_empty() {
        ((*vt).SetIntArrayRegion)(raw, apply_work, 0, work.len() as i32, work.as_ptr());
    }
    if !i0c.is_empty() {
        ((*vt).SetIntArrayRegion)(
            raw,
            apply_work,
            work.len() as i32,
            i0c.len() as i32,
            i0c.as_ptr(),
        );
    }
    // the Java NIA_OUT layout: [0] work [1] i0c [2] delta [3] fd [4] gd
    // [5] rest [6] dsame [7] inactive [8] pd_work [9] seen [10] sentinel
    // [11] imp [12] rm_skip [13] belt_skip [14] spare [15] err
    let out = [
        work.len() as i32,
        i0c.len() as i32,
        delta_w as i32,
        fd_w as i32,
        gd_w as i32,
        rest_w as i32,
        dsame as i32,
        inactive_w as i32,
        pd_work as i32,
        seen as i32,
        sentinel as i32,
        imp_w as i32,
        rm_skip as i32,
        belt_skip as i32,
        0i32, // spare
        0i32, // err = ok
    ];
    ((*vt).SetIntArrayRegion)(raw, apply_out, 0, 16, out.as_ptr());
    chk!();
    Ok(())
}

/// The per-chunk apply body: P2 (the critical-pinned decisions) + the
/// action collection. The P4/P5 JNI writes run in the caller after the
/// fold (no criticals held across JNI calls — the spec discipline).
#[allow(clippy::too_many_arguments)]
unsafe fn ap_chunk_apply(
    wenv: &JniEnv,
    _ctx: &ApCtx,
    args: &ApArgs,
    js: usize,
    je: usize,
    list: &[i32],
    od: &[f64],
    oi: &[i32],
    idv: &[i64],
    fv: &[i32],
    iv: &[i32],
    frk: &[i64],
    frpd: &[i32],
    fast_n: usize,
) -> Option<ApChunk> {
    let wr = wenv.raw();
    let wvt = *wr;
    let mut c = ApChunk::default();
    // the chunk's KEY cursor start: the first lane entry whose position
    // is >= the chunk's first row (the keys are validated strictly
    // increasing — the exact serial cursor state at list[js]).
    let mut cur = if fast_n > 0 && !frk.is_empty() {
        frk.partition_point(|&k| (((k as u64) >> 40) as i32) < list[js] as i32)
    } else {
        0
    };
    // P2: the mirror/marker arrays pinned — PURE array ops only inside
    // (no JNI calls while the criticals are held — the spec discipline).
    let rm_p = ((*wvt).GetPrimitiveArrayCritical)(
        wr,
        args.rm_bit as jni::jobject,
        std::ptr::null_mut(),
    );
    let rg_p = ((*wvt).GetPrimitiveArrayCritical)(
        wr,
        args.rest_gen as jni::jobject,
        std::ptr::null_mut(),
    );
    let fd_p = if args.fd_armed {
        ((*wvt).GetPrimitiveArrayCritical)(wr, args.ap_fd as jni::jobject, std::ptr::null_mut())
    } else {
        std::ptr::null_mut()
    };
    let gd_p = if args.gd_armed {
        ((*wvt).GetPrimitiveArrayCritical)(
            wr,
            args.ap_ground as jni::jobject,
            std::ptr::null_mut(),
        )
    } else {
        std::ptr::null_mut()
    };
    if rm_p.is_null()
        || rg_p.is_null()
        || (args.fd_armed && fd_p.is_null())
        || (args.gd_armed && gd_p.is_null())
    {
        if !rm_p.is_null() {
            ((*wvt).ReleasePrimitiveArrayCritical)(wr, args.rm_bit as jni::jobject, rm_p, 0);
        }
        if !rg_p.is_null() {
            ((*wvt).ReleasePrimitiveArrayCritical)(wr, args.rest_gen as jni::jobject, rg_p, 0);
        }
        if !fd_p.is_null() {
            ((*wvt).ReleasePrimitiveArrayCritical)(wr, args.ap_fd as jni::jobject, fd_p, 0);
        }
        if !gd_p.is_null() {
            ((*wvt).ReleasePrimitiveArrayCritical)(wr, args.ap_ground as jni::jobject, gd_p, 0);
        }
        return None;
    }
    let rm = rm_p as *const i32;
    let rg = rg_p as *const i32;
    let fdp = fd_p as *mut f32;
    let gdp = gd_p as *mut i8;
    let amask = args.amask;
    let arr_len = args.arr_len;
    'rows: for jx in js..je {
        let i = list[jx] as usize;
        let bits = oi[i * 4 + 2];
        while cur < fast_n && (((frk[cur] as u64) >> 40) as i32) < (i as i32) {
            cur += 1;
        }
        let row_fast = (bits & (1 << 23)) != 0
            && fast_n > 0
            && cur < fast_n
            && (((frk[cur] as u64) >> 40) as i32) == (i as i32);
        let (eid, lane) = if row_fast {
            ((frk[cur] & 0xFFFF_FFFF) as usize, cur)
        } else {
            ((idv[i] & 0xFFFF_FFFF) as usize, 0usize)
        };
        c.seen += 1;
        if *rm.add(eid & amask) == 1 {
            c.rm_skip += 1;
            continue; // L115b
        }
        if bits & (1 << 16) != 0 {
            c.belt_skip += 1;
            continue; // belt: the core excludes these (the defensive twin)
        }
        let f = fv[i] & 0x3F;
        let inactive = if row_fast {
            (bits & (1 << 24)) != 0
        } else {
            (f & 0x01) != 0 // IF_INACTIVE (the IF_ namespace bit 0 — javap
                            // constants: INACTIVE=1 NATIVE=2 RESYNC=4
                            // FORCE_VANILLA=16; the 0x08 first cut read the
                            // WRONG BIT and misrouted the inactive rows)
        };
        if inactive {
            c.work.push(i as i32);
            c.inactive_w += 1;
            continue;
        }
        let o = i * 9;
        let id_slot = eid; // the Java idSlot = eidRow unmasked
        let mut need_java = false;
        // 1. the delta arm — the direct write rows go native, the REST
        //    rows route to the serial arm (the setDeltaMovement fallback
        //    keeps its probe/rest semantics), the DELTA_SAME rows count
        //    dsame (the L60 census stays exact, the non-rest share only —
        //    the rest rows ride the serial arm's own counters).
        if *rg.add(id_slot & amask) != 0 {
            need_java = true;
            c.rest_w += 1;
        } else if bits & (1 << 14) == 0 {
            let (dx, dy, dz) = (od[o], od[o + 1], od[o + 2]);
            c.delta_w += 1; // the dwrite census: ALL bit14-clear non-rest rows
            if dx.is_finite() && dy.is_finite() && dz.is_finite() {
                c.delta_rows.push((i as u32, lane as u32, row_fast, dx, dy, dz));
            }
            // non-finite: the vanilla skip — replicated (no write)
        } else {
            c.dsame += 1;
        }
        // 2. the pd arm — STAYS SERIAL (the merge absorb's Math.max +
        //    isMergableFast read the candidate's LIVE field); the changed
        //    rows enter the work list. The sentinel-flip witness counts
        //    the structural-empty claim's live surface.
        let pd = oi[i * 4 + 1];
        let pd_changed = if row_fast {
            (bits & (1 << 25)) == 0
        } else {
            pd != iv[i * 4 + 2]
        };
        if pd_changed {
            need_java = true;
            c.pd_work += 1;
            let pre_pd = if row_fast {
                if ((frk[lane] as u64) >> 32) & 1 != 0 {
                    frpd[lane]
                } else {
                    pd // the lane unwritten = no change (the kernel's verdict)
                }
            } else {
                iv[i * 4 + 2]
            };
            if (pre_pd == 32767) != (pd == 32767) {
                c.sentinel += 1;
            }
        }
        // 3. the fd arm — the B31 bit-26 fd-same skip, the NaN first-apply
        //    defer (the field read is a JNI call — deferred to P4), the
        //    compare-hit store + the stamp land in P2.
        if args.fd_armed {
            if bits & (1 << 26) == 0 {
                if id_slot >= arr_len {
                    c.err = true;
                    break 'rows;
                }
                let fdv = od[o + 6] as f32;
                let m = *fdp.add(id_slot);
                if m.is_nan() {
                    c.fd_defers.push((i as u32, lane as u32, row_fast, id_slot as i32, fdv));
                } else if (fdv as f64) != (m as f64) {
                    *fdp.add(id_slot) = fdv;
                    c.fd_rows.push((i as u32, lane as u32, row_fast, id_slot as i32, fdv));
                    c.fd_w += 1;
                }
            }
        } else if bits & (1 << 26) == 0 {
            need_java = true; // the disarmed mirror: the exact serial arm
        }
        // 4. the ground arm — the byte mirror, the first-apply defer, the
        //    net stamp = want?2:1 (the two serial stores' exact fold).
        if args.gd_armed {
            if id_slot >= arr_len {
                c.err = true;
                break 'rows;
            }
            let want = bits & (1 << 1) != 0;
            let g = *gdp.add(id_slot);
            if g == 0 {
                c.gd_defers.push((i as u32, lane as u32, row_fast, id_slot as i32, want));
            } else {
                let cur_g = g == 2;
                if want != cur_g {
                    *gdp.add(id_slot) = if want { 2 } else { 1 };
                    c.gd_rows.push((i as u32, lane as u32, row_fast, id_slot as i32, want));
                    c.gd_w += 1;
                }
            }
        } else {
            need_java = true; // the disarmed mirror: the exact serial arm
        }
        // 5. the impulse arm — the OR-only needsSync=true store (native);
        //    the row may still owe the i0-c (the mask includes bit 2).
        if bits & (1 << 2) != 0 {
            c.imp_rows.push((i as u32, lane as u32, row_fast));
            c.imp_w += 1;
        }
        // 6. the serial-work bits: MOVED/MERGE/DESPAWN/VOID/LAND
        if bits & ((1 << 0) | (1 << 5) | (1 << 7) | (1 << 8) | (1 << 9)) != 0 {
            need_java = true;
        }
        if need_java {
            c.work.push(i as i32);
        } else {
            c.i0c.push(i as i32);
        }
    }
    // release the criticals (P2 done)
    ((*wvt).ReleasePrimitiveArrayCritical)(wr, args.rm_bit as jni::jobject, rm_p, 0);
    ((*wvt).ReleasePrimitiveArrayCritical)(wr, args.rest_gen as jni::jobject, rg_p, 0);
    if args.fd_armed {
        ((*wvt).ReleasePrimitiveArrayCritical)(wr, args.ap_fd as jni::jobject, fd_p, 0);
    }
    if args.gd_armed {
        ((*wvt).ReleasePrimitiveArrayCritical)(wr, args.ap_ground as jni::jobject, gd_p, 0);
    }
    Some(c)
}

/// JNI native: env is live on the calling (server) thread.
#[allow(clippy::too_many_arguments)]
pub extern "system" fn n_item_tick(
    env: *mut jni::JNIEnv,
    _cls: jni::jclass,
    wid: i32,
    n: i32,
    ids: jni::jlongArray,
    flags: jni::jintArray,
    in_d: jni::jdoubleArray,
    cdn: i32,
    in_i: jni::jintArray,
    env_d: jni::jdoubleArray,
    env_i: jni::jintArray,
    out_d: jni::jdoubleArray,
    out_i: jni::jintArray,
    at: jni::jintArray,
    fast_n: i32,
    fr_key: jni::jlongArray,
    fr_pd: jni::jintArray,
    fd_snap: i32,
    // b114: the NATIVE APPLIER wire — the loop-B static arms leave the
    // tick thread onto the rayon pool inside this call (the b32
    // quiet-sweep worker pattern). The refs ride the batch arrays; the
    // mirrors ride the same dense-slot arrays the serial arms ride;
    // apply_out/apply_work carry the counters + the two emission lists;
    // apply_flags: bit0 armed, bit1 the AP-FD mirror armed, bit2 the
    // AP-GROUND mirror armed. The Class params are the boot-once pins
    // (the qs Class-param precedent).
    items: jni::jobjectArray,
    fast_refs: jni::jobjectArray,
    pd_dirty: jni::jbyteArray,
    ap_fd: jni::jfloatArray,
    ap_ground: jni::jbyteArray,
    rest_gen: jni::jintArray,
    rm_bit: jni::jintArray,
    apply_out: jni::jintArray,
    apply_work: jni::jintArray,
    apply_flags: i32,
    item_cls: jni::jclass,
    entity_cls: jni::jclass,
    vec3_cls: jni::jclass,
) -> i32 { let _site_guard = centities_core::SiteGuard::enter(6);
    // SAFETY: the JVM passes a live env; every raw JNI call below mirrors the
    // vtable pattern proven in lib.rs.
    return unsafe {
        n_item_tick_impl(
            env, _cls, wid, n, ids, flags, in_d, cdn, in_i, env_d, env_i, out_d, out_i, at,
            fast_n, fr_key, fr_pd, fd_snap,
            items, fast_refs, pd_dirty, ap_fd, ap_ground, rest_gen, rm_bit,
            apply_out, apply_work, apply_flags, item_cls, entity_cls, vec3_cls,
        )
    };
}

#[allow(clippy::too_many_arguments)]
unsafe fn n_item_tick_impl(
    env: *mut jni::JNIEnv,
    _cls: jni::jclass,
    wid: i32,
    n: i32,
    ids: jni::jlongArray,
    flags: jni::jintArray,
    in_d: jni::jdoubleArray,
    cdn: i32,
    in_i: jni::jintArray,
    env_d: jni::jdoubleArray,
    env_i: jni::jintArray,
    out_d: jni::jdoubleArray,
    out_i: jni::jintArray,
    at: jni::jintArray,
    fast_n: i32,
    fr_key: jni::jlongArray,
    fr_pd: jni::jintArray,
    fd_snap: i32,
    items: jni::jobjectArray,
    fast_refs: jni::jobjectArray,
    pd_dirty: jni::jbyteArray,
    ap_fd: jni::jfloatArray,
    ap_ground: jni::jbyteArray,
    rest_gen: jni::jintArray,
    rm_bit: jni::jintArray,
    apply_out: jni::jintArray,
    apply_work: jni::jintArray,
    apply_flags: i32,
    item_cls: jni::jclass,
    entity_cls: jni::jclass,
    vec3_cls: jni::jclass,
) -> i32 {
    let n = n.max(0) as usize;
    if n == 0 || wid < 0 || wid >= 8 {
        return -1;
    }
    let Ok(mut g) = crate::INDEX.try_lock() else {
        return -1;
    };
    let cst = g.get_or_insert_with(crate::new_state);
    if cst.items.is_none() {
        cst.items = Some(ItemCore::new());
    }
    let core = cst.items.as_mut().unwrap();
    // B31: the fdSnap gate — any probeFallDistWrite since THIS core's last
    // dispatch puts the whole batch on the exact L186 mirror (the probe's
    // NaN slot is restored there); a clean counter proves the store/field
    // invariant the fd-same stamps rely on.
    let fd_trusted = fd_snap == core.fd_probe_seen;
    core.fd_probe_seen = fd_snap;
    let e = JniEnv::from_raw(env);
    let raw = e.raw();
    let vt = *raw;
    // B21c: one env parse per process; the mirror writes ride the flag.
    let wv_on = wv_live();

    T_IND.with(|td| {
        T_INI.with(|ti| {
            T_IDS.with(|tid| {
                T_FLAGS.with(|tf| {
                    T_OUTD.with(|tod| {
                        T_OUTI.with(|toi| {
                    T_ATI.with(|tat| {
                    T_FRK.with(|tfrk| {
                    T_FRPD.with(|tfrpd| {
                            let mut d = td.borrow_mut();
                            let mut iv = ti.borrow_mut();
                            let mut idv = tid.borrow_mut();
                            let mut fv = tf.borrow_mut();
                            let mut od = tod.borrow_mut();
                            let mut oi = toi.borrow_mut();
                            let mut atv = tat.borrow_mut();
                            atv.resize(n * 3, 0);
                            ((*vt).GetIntArrayRegion)(raw, at, 0, (n * 3) as i32, atv.as_mut_ptr());
                            iv.resize(n * 4, 0);
                            idv.resize(n, 0);
                            fv.resize(n, 0);
                            od.resize(n * 9, 0.0);
                            // L7 outI layout: [age, pickupDelay, bits, tickCount] —
                            // the applier mirrors the dispatcher's tickCount++/totalEntityAge++
                            // for entries whose vanilla dispatcher was suppressed.
                            // L79 COMPACT APPLY: outI grows to n*4 + 1 + n —
                            // outI[n*4] = cn, then the batch indices whose Java
                            // post-counter tail is NOT the proven TAIL_NONE
                            // no-op (the applier's loop B walks only those).
                            oi.resize(n * 5 + 1, 0);
                            ((*vt).GetLongArrayRegion)(raw, ids, 0, n as i32, idv.as_mut_ptr());
                            ((*vt).GetIntArrayRegion)(raw, flags, 0, n as i32, fv.as_mut_ptr());
                            ((*vt).GetIntArrayRegion)(raw, in_i, 0, (n * 4) as i32, iv.as_mut_ptr());
                            // B22: the walk's fast-row lane. fast_n == 0 (the
                            // dormant consult) keeps the exact pre-B22 path.
                            let fast_n = fast_n.max(0) as usize;
                            let mut frk = tfrk.borrow_mut();
                            let mut frpd = tfrpd.borrow_mut();
                            frk.clear();
                            frpd.clear();
                            if fast_n > 0 {
                                if !wv_on || fr_key.is_null() || fr_pd.is_null() {
                                    // the walk armed the lane but the kernel's
                                    // env parse disagrees — refuse the tick (the
                                    // flush treats rc != 0 as vanilla-this-tick).
                                    return -1;
                                }
                                let klen = ((*vt).GetArrayLength)(raw, fr_key) as usize;
                                let plen = ((*vt).GetArrayLength)(raw, fr_pd) as usize;
                                if klen < fast_n || plen < fast_n {
                                    return -1;
                                }
                                frk.resize(fast_n, 0);
                                frpd.resize(fast_n, 0);
                                ((*vt).GetLongArrayRegion)(raw, fr_key, 0, fast_n as i32, frk.as_mut_ptr() as *mut i64);
                                ((*vt).GetIntArrayRegion)(raw, fr_pd, 0, fast_n as i32, frpd.as_mut_ptr());
                                if e.exception_check() {
                                    e.exception_clear();
                                    return -1;
                                }
                                // The positions ride bits 40+: strictly
                                // increasing and inside the batch. Any drift
                                // refuses the whole tick (the exact-chain
                                // recovery is the flush's rc != 0 path).
                                if !b22_keys_valid(&frk, n) {
                                    return -1;
                                }
                            }
                            let mut envv_d = [0.0f64; 6];
                            let mut envv_i = [0i32; 6];
                            ((*vt).GetDoubleArrayRegion)(raw, env_d, 0, 6, envv_d.as_mut_ptr());
                            ((*vt).GetIntArrayRegion)(raw, env_i, 0, 6, envv_i.as_mut_ptr());
                            if e.exception_check() {
                                e.exception_clear();
                                return -1;
                            }
                            // L8.2 COMPACT BATCH: dispatch-owned entries (the
                            // dominant population) carry ONLY id+flags — their
                            // state lives in the store. Collector-data entries
                            // (resync / force-vanilla) side-pack their 14-double
                            // stride into a contiguous segment; the 1-based slot
                            // number rides in flags bits 6+. The JNI copy
                            // shrinks from n*14 doubles (~7MB/tick of dead zeros
                            // at 60k items) to cd_n*14. cdn (the segment count)
                            // comes from Java and is authoritative.
                            let cd_n = cdn.max(0) as usize;
                            d.resize(cd_n * 14, 0.0);
                            if cd_n > 0 {
                                ((*vt).GetDoubleArrayRegion)(
                                    raw,
                                    in_d,
                                    0,
                                    (cd_n * 14) as i32,
                                    d.as_mut_ptr(),
                                );
                                if e.exception_check() {
                                    e.exception_clear();
                                    return -1;
                                }
                            }
                            let tenv = TickEnv {
                                min_section_y: envv_i[0],
                                max_section_y: envv_i[1],
                                void_damage: envv_i[2] != 0,
                                void_threshold: envv_d[0],
                                border_min_x: envv_d[1],
                                border_max_x: envv_d[2],
                                border_min_z: envv_d[3],
                                border_max_z: envv_d[4],
                                border_margin: envv_d[5],
                                cur_tick: envv_i[4],
                                verdict_owned: envv_i[5] != 0,
                            };
                            let items_native = envv_i[3] != 0;
                            let t0 = std::time::Instant::now();
                            let world = core.world(wid as usize);
                            // L160: a new generation for this flush — every batch
                            // row is stamped with it in phase 1 (the trusted-set
                            // marker for the merge-scan pre-filter).
                            world.flush_gen = world.flush_gen.wrapping_add(1);

                            // ------------------------------------------------
                            // L8 PARALLEL FLUSH — three phases.
                            //
                            // Phase 1 (sequential): parse the batch + hydrate
                            // the persistent parts from the store. The store
                            // is touched ONLY here and in phase 3.
                            // Phase 2 (rayon-parallel): the tick itself —
                            // every item is independent; each chunk gets a
                            // worker-local SectionCache (no shared locks on
                            // the hot path) and per-chunk scratch/provider.
                            // All outputs are written by disjoint per-chunk
                            // slots, so the result is bit-identical to the
                            // sequential loop regardless of scheduling.
                            // Phase 3 (sequential): commit the tick results
                            // into the store in batch order (== vanilla tick
                            // order) + the diagnostic fold.
                            // ------------------------------------------------

                            let mut max_abs_delta: f64 = 0.0f64;
                            let mut max_abs_pos: f64 = 0.0f64;
                            // per-flush outcome counters (flush-log visibility:
                            // ok = committed native ticks, ab = aborted)
                            let mut flush_ok: u64 = 0;
                            let mut flush_aborts: u64 = 0;

                            // ---- phase 1: parse + hydrate (sequential) ----
                            // L8.2: the working arrays live in the world and are
                            // REUSED (resize-only) — a fresh alloc per flush
                            // churned ~25MB/tick of page-faulting memory.
                            if world.sts.len() != n {
                                world.sts.resize(n, ItemState::new());
                                world.tickable.clear();
                                world.tickable.resize(n, false);
                                world.aborts_in.clear();
                                world.aborts_in.resize(n, 0);
                                world.c_flag.clear();
                                world.c_flag.resize(n, 0);
                                world.c_l6.clear();
                                world.c_l6.resize(n, L6Rec::default());
                                world.fr_flag.clear();
                                world.fr_flag.resize(n, false);
                            } else {
                                world.tickable.fill(false);
                                world.aborts_in.fill(0);
                                world.c_flag.fill(0);
                                world.c_l6.fill(L6Rec::default());
                                world.fr_flag.fill(false);
                            }
                            // B22: the fast-row merge-join cursor. The keys'
                            // positions were validated strictly increasing in
                            // the phase-0 pre-scan, so a single forward cursor
                            // matches each key to exactly one batch position.
                            let mut fk: usize = 0;
                            for k in 0..n {
                                // B22 SYNTHESIS: a fast row's identity/flags/pd/
                                // activation truth are written into the LOCAL
                                // batch copies BEFORE the body reads them — the
                                // whole downstream pipeline (the F_NATIVE branch,
                                // phase 2, phase 3, TAIL_NONE) then treats it
                                // exactly like a hand-packed native row. The
                                // store is the state source (validated below);
                                // the stale IB_ content at this position is
                                // never read.
                                if fk < fast_n && (frk[fk] >> 40) as usize == k {
                                    let key = frk[fk];
                                    let eid = (key & 0xFFFF_FFFF) as i64;
                                    let inact = (key >> 33) & 1 == 1;
                                    let dirty = (key >> 32) & 1 == 1;
                                    let want_verdict: u8 = if inact { 2 } else { 1 };
                                    let slot = (eid as u64 & STORE_MASK) as usize;
                                    let valid = b22_row_valid(
                                        &world.entries[slot],
                                        eid,
                                        world.prep_gen,
                                        want_verdict,
                                    );
                                    if !valid {
                                        // Drift (the verdict died between the prep
                                        // and the visit — l7 veto, a mode clear):
                                        // the row ABORTS (bit 13) — the item
                                        // freezes this tick and the vanilla body
                                        // re-ingests next tick. The position still
                                        // carries B22_FAST so the applier consumes
                                        // the KEY/REF pair and keeps its cursor.
                                        oi[k * 4 + 2] = B22_FAST | B_ABORTED;
                                        world.tickable[k] = false;
                                        fk += 1;
                                        continue;
                                    }
                                    let pre_pd = if dirty {
                                        frpd[fk]
                                    } else {
                                        world.entries[slot].pickup_delay
                                    };
                                    // The activation truth rides the STORE's
                                    // anchor — the last committed row's ATI triple
                                    // (activatedTick + the isTemp/defAct flags).
                                    // The packed path's verdict consumes the row's
                                    // own frozen ATI; the anchor identity makes the
                                    // synthesized row consume the SAME value (see
                                    // ItemEntry.at_anchor for the immunity-loop
                                    // lesson). The batch ATI layout is (int)at /
                                    // (int)(at>>32) / flags — identical to
                                    // appendDispatch's stamp.
                                    let anch = world.entries[slot].at_anchor;
                                    let anchf = world.entries[slot].atf_anchor as i32;
                                    idv[k] = eid;
                                    fv[k] = F_NATIVE | (if inact { F_INACTIVE } else { 0 });
                                    // The pd freshness contract (L184/plugin
                                    // parity): a dirty bit carries the fresh value
                                    // in the lane; a clean bit means the row
                                    // already mirrors the store exactly (the
                                    // F_NATIVE branch's fresh_pd compare then
                                    // equals and the store wins — identical).
                                    iv[k * 4 + 2] = pre_pd;
                                    atv[k * 3] = (anch & 0xFFFF_FFFF) as i32;
                                    atv[k * 3 + 1] = ((anch >> 32) & 0xFFFF_FFFF) as i32;
                                    atv[k * 3 + 2] = anchf;
                                    fk += 1;
                                    world.fr_flag[k] = true;
                                    // fall through to the shared body with the
                                    // synthesized batch row
                                }
                                let id = idv[k];
                                let f_raw = fv[k];
                                let f = f_raw & 0x3F;
                                // 1-based collector-data slot in flags bits 6+;
                                // 0 = dispatch-owned (no per-tick fields). The
                                // clamp is a belt against a malformed batch.
                                let slot_raw = (f_raw >> 6) as usize;
                                let cd_slot = if slot_raw > 0 { slot_raw.min(cd_n) } else { 0 };
                                let has_cd = cd_slot > 0;
                                let dbo = if has_cd { (cd_slot - 1) * 14 } else { 0 };
                                let mut st = ItemState {
                                    x: if has_cd { d[dbo] } else { 0.0 },
                                    y: if has_cd { d[dbo + 1] } else { 0.0 },
                                    z: if has_cd { d[dbo + 2] } else { 0.0 },
                                    dx: if has_cd { d[dbo + 3] } else { 0.0 },
                                    dy: if has_cd { d[dbo + 4] } else { 0.0 },
                                    dz: if has_cd { d[dbo + 5] } else { 0.0 },
                                    xo: if has_cd { d[dbo] } else { 0.0 },
                                    yo: if has_cd { d[dbo + 1] } else { 0.0 },
                                    zo: if has_cd { d[dbo + 2] } else { 0.0 },
                                    on_ground: (f & F_ON_GROUND) != 0,
                                    fall_dist: if has_cd { d[dbo + 6] as f32 } else { 0.0 },
                                    // Batch tc semantics: PRE when the body was
                                    // suppressed (IF_NATIVE — the dispatcher's ++
                                    // runs after the tick body, trace-proven run
                                    // 40728505667), POST when the vanilla body
                                    // already ran (IF_RESYNC / IF_FORCE_VANILLA).
                                    // The store convention is POST; tick_item's
                                    // vanilla cadences read the PRE value via
                                    // tc-1, so both paths must land on POST.
                                    tick_count: if (f & F_NATIVE) != 0 {
                                        iv[k * 4].wrapping_add(1)
                                    } else {
                                        iv[k * 4]
                                    },
                                    age: iv[k * 4 + 1],
                                    pickup_delay: iv[k * 4 + 2],
                                    despawn_rate: iv[k * 4 + 3],
                                    has_impulse: false,
                                    stuck: (0.0, 0.0, 0.0),
                                    sup_x: 0,
                                    sup_y: 0,
                                    sup_z: 0,
                                    sup_present: false,
                                    on_ground_no_blocks: false,
                                    fr_pos: (i32::MIN, i32::MIN, i32::MIN),
                                    friction: 0.6,
                                    speed: 1.0,
                                    fr_step_special: false,
                                    // L150e: the memo hydrates from the store below
                                    np_valid: false,
                                    np_rev: 0,
                                    np_stuck: false,
                                    np_flags: 0,
                                    np_box: Aabb6::new(0.0, 0.0, 0.0, 0.0, 0.0, 0.0),
                                    friction_disabled: (f & F_FRIC_OFF) != 0,
                                    land_fall: 0.0,
                                    default_activation: false,
                                    rest_valid: false,
                                    rest_rev: 0,
                                    rest_dy: 0.0,
                                };
                                if (f & (F_RESYNC | F_FORCE_VANILLA)) != 0 {
                                    // vanilla body ran this tick: ingest the fresh
                                    // state (incl. stuck/sup) and re-eval the mode.
                                    // L7: FULL state ingest — the entry becomes the
                                    // dispatch-owned source of truth once the item
                                    // re-arms, so everything must be current here.
                                    let entry = world.entry(id);
                                    if has_cd {
                                        entry.stuck = (d[dbo + 7], d[dbo + 8], d[dbo + 9]);
                                        entry.sup = (
                                            d[dbo + 10] as i32,
                                            d[dbo + 11] as i32,
                                            d[dbo + 12] as i32,
                                        );
                                        entry.sup_present = d[dbo + 13] != 0.0;
                                    }
                                    entry.x = st.x;
                                    entry.y = st.y;
                                    entry.z = st.z;
                                    entry.dx = st.dx;
                                    entry.dy = st.dy;
                                    entry.dz = st.dz;
                                    entry.age = iv[k * 4 + 1];
                                    entry.pickup_delay = iv[k * 4 + 2];
                                    entry.tick_count = iv[k * 4];
                                    entry.despawn_rate = iv[k * 4 + 3];
                                    // B31: the pre-persist fd — the last committed
                                    // value the store held; the fd-same stamp compares
                                    // against it (the persist below overwrites the entry).
                                    let fd_prev_resync = entry.fall_dist;
                                    entry.fall_dist = st.fall_dist;
                                    entry.on_ground = (f & F_ON_GROUND) != 0;
                                    entry.aborts = 0;
                                    // L155: a vanilla body re-proved nothing about the
                                    // rest identity — clear the memo; the next native
                                    // identity tick re-arms.
                                    entry.rest_valid = false;
                                    entry.rest_rev = 0;
                                    st.stuck = entry.stuck;
                                    st.sup_x = entry.sup.0;
                                    st.sup_y = entry.sup.1;
                                    st.sup_z = entry.sup.2;
                                    st.sup_present = entry.sup_present;
                                    let mut bits: i32 = 0;
                                    if items_native
                                        && centities_core::tick::want_native(&st, &tenv)
                                    {
                                        bits |= B_NATIVE_OK;
                                    } else {
                                        bits |= B_VANILLA_NEXT;
                                    }
                                    // B31: the resync arm's fd-same verdict — the
                                    // emitted od fd IS the dispatch-time live field
                                    // (the vanilla body already ran), so a probe-clean
                                    // chain + fd == the pre-persist store value proves
                                    // the field holds fd at apply time. The has_cd belt
                                    // keeps the degenerate no-lane row on the mirror.
                                    if has_cd && fd_trusted && st.fall_dist == fd_prev_resync {
                                        bits |= B_FD_SAME;
                                    }
                                    od[k * 9] = st.dx;
                                    od[k * 9 + 1] = st.dy;
                                    od[k * 9 + 2] = st.dz;
                                    od[k * 9 + 3] = st.x;
                                    od[k * 9 + 4] = st.y;
                                    od[k * 9 + 5] = st.z;
                                    od[k * 9 + 6] = st.fall_dist as f64;
                                    // i0-a2: the resync entries carry no verdict (the
                                    // next dispatch re-derives on the slow path); the
                                    // writeback echoes the batch's at so the applier
                                    // never writes a stale slot-8 value.
                                    od[k * 9 + 8] = ((atv[k * 3 + 1] as i64) << 32
                                        | (atv[k * 3] as i64 & 0xFFFF_FFFF))
                                        as f64;
                                    oi[k * 4] = st.age;
                                    oi[k * 4 + 1] = st.pickup_delay;
                                    oi[k * 4 + 2] = bits;
                                    oi[k * 4 + 3] = st.tick_count;
                                    world.sts[k] = st; // tickable[k] stays false
                                    continue;
                                }
                                // hydrate the persistent parts
                                {
                                    let entry = world.entry(id);
                                    st.stuck = entry.stuck;
                                    st.sup_x = entry.sup.0;
                                    st.sup_y = entry.sup.1;
                                    st.sup_z = entry.sup.2;
                                    st.sup_present = entry.sup_present;
                                    st.on_ground_no_blocks = entry.sup_no_blocks;
                                    if entry.fr_pos == fr_key_of(&st) {
                                        st.fr_pos = entry.fr_pos;
                                        st.friction = entry.friction;
                                        st.speed = entry.speed;
                                        st.fr_step_special = entry.fr_step_special;
                                    }
                                    // L150e: the probe memo rides the store across
                                    // flushes (the tick validates rev+box)
                                    st.np_valid = entry.np_valid;
                                    st.np_rev = entry.np_rev;
                                    st.np_stuck = entry.np_stuck;
                                    st.np_flags = entry.np_flags;
                                    st.np_box = Aabb6::new(
                                        entry.np_box[0],
                                        entry.np_box[1],
                                        entry.np_box[2],
                                        entry.np_box[3],
                                        entry.np_box[4],
                                        entry.np_box[5],
                                    );
                                    // L155: the rest memo rides the store too
                                    st.rest_valid = entry.rest_valid;
                                    st.rest_rev = entry.rest_rev;
                                    st.rest_dy = entry.rest_dy;
                                }
                                // L7 dispatch-owned entries: the STORE is the state
                                // source (the vanilla dispatcher was suppressed, the
                                // batch carries no fresh fields except the guard's
                                // pickupDelay read for plugin parity).
                                if (f & F_NATIVE) != 0 {
                                    let es = {
                                        let e = world.entry(id);
                                        EntryState {
                                            x: e.x,
                                            y: e.y,
                                            z: e.z,
                                            dx: e.dx,
                                            dy: e.dy,
                                            dz: e.dz,
                                            age: e.age,
                                            pickup_delay: e.pickup_delay,
                                            tick_count: e.tick_count,
                                            despawn_rate: e.despawn_rate,
                                            fall_dist: e.fall_dist,
                                            on_ground: e.on_ground,
                                        }
                                    };
                                    st.x = es.x;
                                    st.y = es.y;
                                    st.z = es.z;
                                    st.dx = es.dx;
                                    st.dy = es.dy;
                                    st.dz = es.dz;
                                    st.xo = es.x;
                                    st.yo = es.y;
                                    st.zo = es.z;
                                    st.age = es.age;
                                    st.despawn_rate = es.despawn_rate;
                                    st.fall_dist = es.fall_dist;
                                    st.on_ground = es.on_ground;
                                    st.on_ground_no_blocks = world.entry(id).sup_no_blocks;
                                    // the suppressed tickNonPassenger would have ++ed
                                    st.tick_count = es.tick_count.wrapping_add(1);
                                    // plugin-parity: the guard re-read pickupDelay
                                    // every tick; a mid-flight change wins.
                                    let fresh_pd = iv[k * 4 + 2];
                                    if fresh_pd != es.pickup_delay {
                                        st.pickup_delay = fresh_pd;
                                    } else {
                                        st.pickup_delay = es.pickup_delay;
                                    }
                                }
                                world.aborts_in[k] = world.entry(id).aborts;
                                // L160: stamp THIS flush's generation — the row's
                                // pd/age/rate mirror is now dispatch-fresh (the
                                // resync branch re-ingested; the native branch's
                                // batch guard re-read pickupDelay) and the tick
                                // model owns the post-tick outcome.
                                world.entry(id).sync_gen = world.flush_gen;
                                world.tickable[k] = true;
                                world.sts[k] = st;
                            }

                            // ---- phase 2: the tick (rayon-parallel) ----
                            {
                                // Split the world borrow: the grid is read-only for
                                // the tick, the SoA scratch arrays are chunk-
                                // disjoint (each parallel chunk touches only its
                                // own 512 slots).
                                let ItemWorld { grid, sts, tickable, aborts_in, c_flag, c_l6, fr_flag, .. } =
                                    world;
                                let grid = &*grid;
                                use rayon::prelude::*;
                                sts.par_chunks_mut(512)
                                    .zip(od.par_chunks_mut(512 * 9))
                                    .zip(oi.par_chunks_mut(512 * 4))
                                    .zip(c_flag.par_chunks_mut(512))
                                    .zip(c_l6.par_chunks_mut(512))
                                    .zip(tickable.par_chunks(512))
                                    .zip(aborts_in.par_chunks(512))
                                    .zip(idv.par_chunks(512))
                                    .zip(fv.par_chunks(512))
                                    .zip(atv.par_chunks(512 * 3))
                                    .zip(fr_flag.par_chunks(512))
                                    .for_each(
                                        |((((((((((st_c, od_c), oi_c), cf_c), cl_c), tk_c), ab_c), id_c), f_c), at_c), ff_c)| {
                                            let mut scratch = Scratch::new();
                                            let mut provider = make_provider(wid);
                                            let mut cache = SectionCache::new(grid, &mut provider);
                                            let mut ticks = 0;
                                            let mut merges = 0;
                                            for j in 0..st_c.len() {
                                                if !tk_c[j] {
                                                    continue;
                                                }
                                                let id = id_c[j];
                                                let f = f_c[j] & 0x3F;
                                                let st = &mut st_c[j];
                                                // L53-diag: the flush-level view of the
                                                // traced id (CE_RTRACE_ID): the batch
                                                // flags + the store state AT the tick.
                                                static RTICK_ID: std::sync::OnceLock<i64> =
                                                    std::sync::OnceLock::new();
                                                let rtick = *RTICK_ID.get_or_init(|| {
                                                    let v = std::env::var("CE_RTRACE_ID")
                                                        .ok()
                                                        .and_then(|v| v.parse::<i64>().ok())
                                                        .unwrap_or(-1);
                                                    eprintln!("[ce] RTICK init: env={} -> {}", std::env::var("CE_RTRACE_ID").unwrap_or_else(|_| "<absent>".into()), v);
                                                    v
                                                });
                                                if rtick >= 0 && id == rtick {
                                                    eprintln!(
                                                        "[ce] FTICK id={} f={:#x} inactive={} tc={} onG={} pd={} dx={:e} dy={:e}",
                                                        id, f, (f & F_INACTIVE) != 0, st.tick_count, st.on_ground, st.pickup_delay, st.dx, st.dy
                                                    );
                                                }
                                                // L16: pre-tick delta snapshot for
                                                // the DELTA_SAME mask below; the
                                                // rest of the state snapshots feed
                                                // the REST_CAND fixed-point test
                                                let (pdx, pdy, pdz) = (st.dx, st.dy, st.dz);
                                                let (px, py, pz) = (st.x, st.y, st.z);
                                                let pground = st.on_ground;
                                                let pfall = st.fall_dist;
                                                let outcome = if (f & F_INACTIVE) != 0 {
                                                    tick_item_inactive(st)
                                                } else {
                                                    tick_item(st, id, &tenv, &mut cache, &mut scratch)
                                                };
                                                if outcome.has(TickOutcome::ABORTED) {
                                                    // no commit, no writeback: the item
                                                    // froze this tick; vanilla computes it
                                                    // next tick. L7 seatbelt: a run of 4
                                                    // aborts forces a vanilla tick (the
                                                    // streak is carried from phase 1 and
                                                    // updated in phase 3).
                                                    let want = items_native
                                                        && ab_c[j] < 4
                                                        && centities_core::tick::want_native(st, &tenv);
                                                    let mode =
                                                        if want { B_NATIVE_OK } else { B_VANILLA_NEXT };
                                                    // B22: the fast-row marker rides the
                                                    // abort write too — the applier consumes
                                                    // the KEY/REF pair at this position
                                                    // regardless of the outcome.
                                                    oi_c[j * 4 + 2] = B_ABORTED | mode
                                                        | (if ff_c[j] { B22_FAST } else { 0 })
                                                        | (if ff_c[j] && (f_c[j] & F_INACTIVE) != 0 { B22_INACT } else { 0 });
                                                    // c_flag: 2 = abort (streak+1),
                                                    // 3 = abort + clear the streak (the
                                                    // vanilla tick re-ingests)
                                                    cf_c[j] = if want { 2 } else { 3 };
                                                    continue;
                                                }
                                                od_c[j * 9] = st.dx;
                                                od_c[j * 9 + 1] = st.dy;
                                                od_c[j * 9 + 2] = st.dz;
                                                od_c[j * 9 + 3] = st.x;
                                                od_c[j * 9 + 4] = st.y;
                                                od_c[j * 9 + 5] = st.z;
                                                od_c[j * 9 + 6] = st.fall_dist as f64;
                                                // L172a: the LAND rows carry the
                                                // pre-reset fallDistance here (the
                                                // Java writeback reads it); the OTHER
                                                // rows carry the quiet pass's open-tick
                                                // friction multiplier — the f the full
                                                // body multiplies dx/dz by on every open
                                                // ((tc+id)%4==0) tick: (below_friction *
                                                // 0.98f32) as f64, or 1.0 when disabled/
                                                // speed-factored (the pass then decays
                                                // nothing; the speed items never stamp
                                                // via B_SPD). The stamp stores it per slot
                                                // and the pass applies it bit-exactly.
                                                od_c[j * 9 + 7] = if outcome.has(TickOutcome::LAND) {
                                                    st.land_fall as f64
                                                } else if st.friction_disabled
                                                    || outcome.has(TickOutcome::SPEED_FACTOR)
                                                {
                                                    1.0
                                                } else {
                                                    (st.friction * 0.98f32) as f64
                                                };
                                                oi_c[j * 4] = st.age;
                                                oi_c[j * 4 + 1] = st.pickup_delay;
                                                let mut ob = 0i32;
                                                if outcome.has(TickOutcome::MOVED) { ob |= B_MOVED; }
                                                if outcome.has(TickOutcome::ON_GROUND) { ob |= B_ON_GROUND; }
                                                if outcome.has(TickOutcome::HAS_IMPULSE) { ob |= B_IMPULSE; }
                                                if st.dx == pdx && st.dy == pdy && st.dz == pdz {
                                                    ob |= B_DELTA_SAME;
                                                }
                                                // B31: the fd-same verdict rides the same
                                                // pre-tick snapshot the REST fixed-point test
                                                // uses (pfall) — see the B_FD_SAME contract.
                                                if fd_trusted && st.fall_dist == pfall {
                                                    ob |= B_FD_SAME;
                                                }
                                                if outcome.has(TickOutcome::MERGE) { ob |= B_MERGE; }
                                                if outcome.has(TickOutcome::MERGE2) { ob |= B_MERGE2; }
                                                if outcome.has(TickOutcome::SPEED_FACTOR) { ob |= B_SPD; }
                                                ticks += 1;
                                                merges += u64::from(ob & B_MERGE != 0);
                                                if outcome.has(TickOutcome::DESPAWN) { ob |= B_DESPAWN; }
                                                if outcome.has(TickOutcome::VOID) { ob |= B_VOID; }
                                                if outcome.has(TickOutcome::LAND) { ob |= B_LAND; }
                                                if outcome.has(TickOutcome::VANILLA_NEXT)
                                                    || !items_native
                                                    // L7 cadence belt: every 256th tick the
                                                    // item runs one full vanilla tick +
                                                    // re-ingest (heals any drift window).
                                                    || (st.tick_count & 0xFF) == 0
                                                {
                                                    ob |= B_VANILLA_NEXT;
                                                } else {
                                                    ob |= B_NATIVE_OK;
                                                    // REST candidate: a value fixed point
                                                    // with no events. The %4 zero-delta
                                                    // move gate writes setPos with
                                                    // IDENTICAL values (MOVED set, no
                                                    // state change) — the pos compare
                                                    // below is the exact test, so MOVED
                                                    // is deliberately not in the mask.
                                                    let quiet = outcome.0
                                                        & (TickOutcome::HAS_IMPULSE
                                                            | TickOutcome::H_COLL
                                                            | TickOutcome::V_COLL
                                                            | TickOutcome::MERGE
                                                            | TickOutcome::MERGE2
                                                            | TickOutcome::DESPAWN
                                                            | TickOutcome::VOID
                                                            | TickOutcome::ABORTED
                                                            | TickOutcome::LAND)
                                                        == 0;
                                                    if quiet
                                                        && st.x == px
                                                        && st.y == py
                                                        && st.z == pz
                                                        && st.dx == pdx
                                                        && st.dy == pdy
                                                        && st.dz == pdz
                                                        && st.on_ground == pground
                                                        && st.fall_dist == pfall
                                                    {
                                                        ob |= B_REST_CAND;
                                                    }
                                                    // i0-a2 (doc 62): the FULL verdict, computed
                                                    // POST-tick — tick_count is the post-T value
                                                    // the T+1 dispatch will read; `at` rides the
                                                    // batch (the post-sweep Java truth). The STAY
                                                    // bit (the %4 clause) folds into the verdict:
                                                    // the fast path fires from DISP_VAL for every
                                                    // native entry whose decision the core knows.
                                                    let at_in = ((at_c[j * 3 + 1] as i64) << 32)
                                                        | (at_c[j * 3] as i64 & 0xFFFF_FFFF);
                                                    let (v_active, at_write, v_temp) =
                                                        activation_verdict(
                                                            id,
                                                            st.tick_count + 1,
                                                            &tenv,
                                                            at_in,
                                                            (at_c[j * 3 + 2] & 1) != 0,
                                                            (at_c[j * 3 + 2] & 2) != 0,
                                                            st.on_ground,
                                                            st.dx,
                                                            st.dz,
                                                        );
                                                    if v_active {
                                                        ob |= B_VERDICT;
                                                    } else {
                                                        ob |= B_VERDICT_INACT;
                                                    }
                                                    if v_temp {
                                                        ob |= B_IS_TEMP;
                                                    }
                                                    // od slot 8: the activatedTick the applier
                                                    // writes back ONLY on a real stamp (bit 21);
                                                    // the echo case leaves the field untouched —
                                                    // the batch carried the current value and the
                                                    // port had no side effect (the %4 early-return
                                                    // and the already-false isTemp write skip).
                                                    match at_write {
                                                        Some(v) => {
                                                            od_c[j * 9 + 8] = v as f64;
                                                            ob |= B_AT_WRITE;
                                                        }
                                                        None => od_c[j * 9 + 8] = 0.0,
                                                    }
                                                }
                                                oi_c[j * 4 + 2] = ob
                                                    | (if ff_c[j] { B22_FAST } else { 0 })
                                                    | (if ff_c[j] && (f_c[j] & F_INACTIVE) != 0 { B22_INACT } else { 0 })
                                                    | (if ff_c[j] && (at_c[j * 3 + 2] & 1) != 0 { B22_ISTEMP } else { 0 });
                                                oi_c[j * 4 + 3] = st.tick_count;
                                                // L6 persistent parts only — the physics
                                                // fields ride in od/oi (phase 3 reads them
                                                // back); the fat per-item CommitRec is gone.
                                                cf_c[j] = 1;
                                                cl_c[j] = L6Rec {
                                                    stuck: [st.stuck.0, st.stuck.1, st.stuck.2],
                                                    sup: [st.sup_x, st.sup_y, st.sup_z],
                                                    fr_pos: [st.fr_pos.0, st.fr_pos.1, st.fr_pos.2],
                                                    friction: st.friction,
                                                    speed: st.speed,
                                                    flags: (st.sup_present as u8)
                                                        | ((st.on_ground_no_blocks as u8) << 1)
                                                        | ((st.fr_step_special as u8) << 2),
                                                    np_rev: st.np_rev,
                                                    np_valid: st.np_valid,
                                                    np_stuck: st.np_stuck,
                                                    np_flags: st.np_flags,
                                                    np_box: [
                                                        st.np_box.x0,
                                                        st.np_box.y0,
                                                        st.np_box.z0,
                                                        st.np_box.x1,
                                                        st.np_box.y1,
                                                        st.np_box.z1,
                                                    ],
                                                    rest_valid: st.rest_valid,
                                                    rest_rev: st.rest_rev,
                                                    rest_dy: st.rest_dy,
                                                };
                                            }
                                            if ticks != 0 {
                                                CB_TICKS.fetch_add(ticks, std::sync::atomic::Ordering::Relaxed);
                                                CB_MERGE.fetch_add(merges, std::sync::atomic::Ordering::Relaxed);
                                            }
                                            // one shared-counter bump per chunk (not per
                                            // visit) — the old per-visit atomic was a
                                            // contended cache line across all workers
                                            grid.lookups
                                                .fetch_add(cache.visits, std::sync::atomic::Ordering::Relaxed);
                                        },
                                    );
                            }

                            // ---- phase 3: commit + diagnostics (sequential) ----
                            // c_flag: 0 = nothing (resync/inactive-collected),
                            // 1 = ok commit, 2 = abort, 3 = abort + clear streak.
                            // Physics fields are read back from od/oi (written by
                            // phase 2) instead of a fat per-item record.
                            // L79: the compact index list lives at oi[n4+1..];
                            // the count lands at oi[n4] after the loop.
                            let n4 = n * 4;
                            let mut cn: usize = 0;
                            for k in 0..n {
                                let flg = world.c_flag[k];
                                if flg == 0 {
                                    continue;
                                }
                                let id = idv[k];
                                let f = fv[k] & 0x3F;
                                if flg >= 2 {
                                    {
                                        let streak = world.aborts_in[k];
                                        let entry = world.entry(id);
                                        entry.aborts = streak.saturating_add(1);
                                        if flg == 3 {
                                            // L7 seatbelt: the vanilla tick will
                                            // re-ingest; clear the streak with it.
                                            entry.aborts = 0;
                                        }
                                    }
                                    flush_aborts += 1;
                                    continue;
                                }
                                flush_ok += 1;
                                let rec = world.c_l6[k];
                                {
                                    let entry = world.entry(id);
                                    entry.stuck = (rec.stuck[0], rec.stuck[1], rec.stuck[2]);
                                    entry.sup = (rec.sup[0], rec.sup[1], rec.sup[2]);
                                    entry.sup_present = rec.flags & 1 != 0;
                                    entry.sup_no_blocks = rec.flags & 2 != 0;
                                    entry.fr_pos = (rec.fr_pos[0], rec.fr_pos[1], rec.fr_pos[2]);
                                    entry.friction = rec.friction;
                                    entry.speed = rec.speed;
                                    entry.fr_step_special = rec.flags & 4 != 0;
                                    // L150e: the probe memo persists
                                    entry.np_valid = rec.np_valid;
                                    entry.np_rev = rec.np_rev;
                                    entry.np_stuck = rec.np_stuck;
                                    entry.np_flags = rec.np_flags;
                                    entry.np_box = rec.np_box;
                                    // L155: the rest memo persists
                                    entry.rest_valid = rec.rest_valid;
                                    entry.rest_rev = rec.rest_rev;
                                    entry.rest_dy = rec.rest_dy;
                                    // L7: mirror the full state back (dispatch-owned)
                                    entry.x = od[k * 9 + 3];
                                    entry.y = od[k * 9 + 4];
                                    entry.z = od[k * 9 + 5];
                                    entry.dx = od[k * 9];
                                    entry.dy = od[k * 9 + 1];
                                    entry.dz = od[k * 9 + 2];
                                    entry.age = oi[k * 4];
                                    entry.pickup_delay = oi[k * 4 + 1];
                                    entry.tick_count = oi[k * 4 + 3];
                                    // L78 TAIL_NONE: the pre-fd/ong must be read
                                    // BEFORE the overwrite below — they are the
                                    // same pre-states the Java tails compare
                                    // against (the store mirrors the entity at
                                    // batch time; mid-batch mutation rides the
                                    // removed/merge paths which never reach this
                                    // commit).
                                    let l78_pre_fd = entry.fall_dist;
                                    let l78_pre_ong = entry.on_ground;
                                    entry.fall_dist = od[k * 9 + 6] as f32;
                                    // L55-diag: the commit-side witness for the
                                    // traced id — the outcome bit AND the entry's
                                    // pre/post on_ground at the SAME line. The
                                    // belt dust (addendum 14) showed the store's
                                    // on_ground false at a t=412 ingest with no
                                    // body commit in the t=411 window; this names
                                    // the writing commit (or proves the t=410
                                    // rotation's own commit wrote FALSE while the
                                    // writeback left the Java entity TRUE).
                                    let cmt_pre_ong = entry.on_ground;
                                    let cmt_out_ong = (oi[k * 4 + 2] & B_ON_GROUND) != 0;
                                    let cmt_aborts = entry.aborts;
                                    entry.on_ground = cmt_out_ong;
                                    if rtrace_id() == id {
                                        eprintln!(
                                            "[ce] CMT id={} tc={} out_onG={} pre_onG={} aborts_in={}",
                                            id, entry.tick_count, cmt_out_ong, cmt_pre_ong, cmt_aborts
                                        );
                                    }
                                    entry.aborts = 0;
                                    if (f & F_NATIVE) == 0 {
                                        // collector-carried entries refresh despawnRate
                                        entry.despawn_rate = iv[k * 4 + 3];
                                    }
                                    // L78 TAIL_NONE — see the B_TAIL_NONE doc.
                                    // The pre-fd/ong were captured above BEFORE
                                    // the store overwrite (l78_pre_fd/ong).
                                    let bits_now = oi[k * 4 + 2];
                                    let inactive_k = (fv[k] & F_INACTIVE) != 0;
                                    let out_pd = oi[k * 4 + 1];
                                    let pre_pd = iv[k * 4 + 2];
                                    let tail_none = if inactive_k {
                                        (bits_now & (B_DESPAWN | B_VOID | B_LAND)) == 0
                                            && out_pd == pre_pd
                                    } else {
                                        (bits_now & B_DELTA_SAME) != 0
                                            && (bits_now
                                                & (B_MOVED | B_IMPULSE | B_MERGE
                                                    | B_DESPAWN | B_VOID | B_LAND))
                                                == 0
                                            && (od[k * 9 + 6] as f32) == l78_pre_fd
                                            && out_pd == pre_pd
                                            && ((bits_now & B_ON_GROUND) != 0) == l78_pre_ong
                                    };
                                    if tail_none {
                                        oi[k * 4 + 2] = bits_now | B_TAIL_NONE;
                                    } else if (f & F_NATIVE) != 0 {
                                        // L79 COMPACT APPLY: the applier's loop B
                                        // runs the full tail for exactly these —
                                        // the !TAIL_NONE set, the same predicate
                                        // the 12/12 L78 gate proved (non-NATIVE
                                        // entries never reach the Java tail: the
                                        // applier's IF_NATIVE gate continues first).
                                        oi[n4 + 1 + cn] = k as i32;
                                        cn += 1;
                                    }
                                    // B22: the fast rows' pd semantics ride bits —
                                    // the IB_I quad is stale for them, so the
                                    // applier's same-value skip (loop B) and the
                                    // quiet stamp's inert-pd clause route through
                                    // B22_PD_SAME / B22_PD_INERT instead.
                                    if world.fr_flag[k] {
                                        if out_pd == pre_pd {
                                            oi[k * 4 + 2] |= B22_PD_SAME;
                                        }
                                        if pre_pd == 32767 {
                                            oi[k * 4 + 2] |= B22_PD_INERT;
                                        }
                                    }
                                    // B21: the verdict mirror — the SAME bits the
                                    // applier transcribes into FAST_STAMP (18|20),
                                    // stamped with THIS flush's generation; plus the
                                    // quiet-bit reset for the work tails (the exact
                                    // shape of the applier's L99 persistent-quiet
                                    // reset: the !TAIL_NONE F_NATIVE rows cleared the
                                    // Java bit, so the mirror clears too). Aborts and
                                    // non-committed rows keep the stale verdict_gen —
                                    // the prep's gen gate vetoes them exactly like
                                    // the zeroed FAST_STAMP does. B21c: the writes run
                                    // only when the consult is armed (CE_WVERD=1).
                                    if wv_on {
                                        let flush_gen = world.flush_gen;
                                        let entry = world.entry(id);
                                        entry.verdict = if (bits_now & B_VERDICT) != 0 {
                                            1
                                        } else if (bits_now & B_VERDICT_INACT) != 0 {
                                            2
                                        } else {
                                            0
                                        };
                                        entry.verdict_gen = flush_gen;
                                        // B22: the activation anchor — the row's
                                        // own batch ATI triple (the append-time
                                        // capture for a chain row; the synthesized
                                        // anchor for a fast row — idempotent). The
                                        // packed path's next verdict consumes the
                                        // row's frozen ATI; the anchor identity
                                        // (anchor == row ATI) keeps the fast rows
                                        // on the exact same verdict evolution.
                                        entry.at_anchor = ((atv[k * 3 + 1] as i64) << 32)
                                            | (atv[k * 3] as i64 & 0xFFFF_FFFF);
                                        entry.atf_anchor = (atv[k * 3 + 2] & 3) as u8;
                                        let fast = (flush_gen << 2) | u64::from(entry.verdict);
                                        let key = &mut world.walk_keys[(id as u64 & STORE_MASK) as usize];
                                        key.fast = fast;
                                        if !tail_none && (f & F_NATIVE) != 0 {
                                            key.owner = key.owner.abs();
                                        }
                                    }
                                }
                                // state extremes (garbage-detector diagnostics)
                                let ad = od[k * 9]
                                    .abs()
                                    .max(od[k * 9 + 1].abs())
                                    .max(od[k * 9 + 2].abs());
                                if ad.is_finite() && ad > max_abs_delta {
                                    max_abs_delta = ad;
                                }
                                let ap = od[k * 9 + 3]
                                    .abs()
                                    .max(od[k * 9 + 4].abs())
                                    .max(od[k * 9 + 5].abs());
                                if ap.is_finite() && ap > max_abs_pos {
                                    max_abs_pos = ap;
                                }
                            }

                            oi[n4] = cn as i32;
                            ((*vt).SetDoubleArrayRegion)(raw, out_d, 0, (n * 9) as i32, od.as_ptr());
                            ((*vt).SetIntArrayRegion)(raw, out_i, 0, (n4 + 1 + cn) as i32, oi.as_ptr());
                            {
                                let dt = t0.elapsed().as_nanos() as u64;
                                FLUSH_NANOS.fetch_add(dt, std::sync::atomic::Ordering::Relaxed);
                                let cnt = FLUSH_COUNT.fetch_add(1, std::sync::atomic::Ordering::Relaxed) + 1;
                                if cnt % 50 == 0 {
                                    let total = FLUSH_NANOS.load(std::sync::atomic::Ordering::Relaxed);
                                    let g = &world.grid;
                                    let idx_stats = cst.idx.stats();
                                    cplug_sdk::log::info(&format!(
                                        "[c-entities] item-flush: {} flushes, avg {:.1}us, last n={} cd={} rss={}MB, upcalls={} errs={} grid pop={} look={} idx ents={} cells={} oversize={} secX[{}..{}] secY[{}..{}] secZ[{}..{}] maxD{} maxP{} ok{} ab{} stuck{} unl{} fld{} cpx{} fal{}) bits(merge={} act={} inact={} ticks={})",
                                        cnt,
                                        total as f64 / cnt as f64 / 1000.0,
                                        n,
                                        cd_n,
                                        proc_rss_mb(),
                                        SEC_UPCALLS.load(std::sync::atomic::Ordering::Relaxed),
                                        SEC_ERRS.load(std::sync::atomic::Ordering::Relaxed),
                                        g.populated.load(std::sync::atomic::Ordering::Relaxed),
                                        g.lookups.load(std::sync::atomic::Ordering::Relaxed),
                                        idx_stats.entities,
                                        idx_stats.cells,
                                        idx_stats.oversize,
                                        SEC_MIN_X.load(std::sync::atomic::Ordering::Relaxed),
                                        SEC_MAX_X.load(std::sync::atomic::Ordering::Relaxed),
                                        SEC_MIN_Y.load(std::sync::atomic::Ordering::Relaxed),
                                        SEC_MAX_Y.load(std::sync::atomic::Ordering::Relaxed),
                                        SEC_MIN_Z.load(std::sync::atomic::Ordering::Relaxed),
                                        SEC_MAX_Z.load(std::sync::atomic::Ordering::Relaxed),
                                        format_args!("{:e}", max_abs_delta),
                                        format_args!("{:e}", max_abs_pos),
                                        flush_ok,
                                        flush_aborts,
                                        cst_ab(&AB_STUCK),
                                        cst_ab(&AB_UNLOADED),
                                        cst_ab(&AB_FLUID),
                                        cst_ab(&AB_COMPLEX),
                                        cst_ab(&AB_FALL),
                                        CB_MERGE.load(std::sync::atomic::Ordering::Relaxed),
                                        CB_ACT.load(std::sync::atomic::Ordering::Relaxed),
                                        CB_INACT.load(std::sync::atomic::Ordering::Relaxed),
                                        CB_TICKS.load(std::sync::atomic::Ordering::Relaxed),
                                    ));
                                }
                            }
                            // ---- b114: the NATIVE APPLY phase (the loop-B
                            // static arms off the tick thread — the rayon
                            // join completes INSIDE this call, before the
                            // Java loop B runs its merge scans). rc = -2 on
                            // an internal failure: the core results above
                            // stay valid, the Java side runs the EXACT
                            // pre-b114 serial arms (the graceful degrade)
                            // with the belt err witness. The skipped shape
                            // zeroes the out counters (a stale belt witness
                            // from a previous tick would dirty the
                            // off-shape asserts).
                            if apply_flags & 1 != 0 && cn > 0 {
                                match item_apply_phase(
                                    &e,
                                    &od,
                                    &oi,
                                    &idv,
                                    &fv,
                                    &iv,
                                    &frk,
                                    &frpd,
                                    fast_n,
                                    cn,
                                    n,
                                    items,
                                    fast_refs,
                                    ap_fd,
                                    ap_ground,
                                    rest_gen,
                                    rm_bit,
                                    apply_out,
                                    apply_work,
                                    apply_flags,
                                    item_cls,
                                    entity_cls,
                                    vec3_cls,
                                ) {
                                    Ok(()) => 0,
                                    Err(()) => -2,
                                }
                            } else {
                                let z = [0i32; 16];
                                ((*vt).SetIntArrayRegion)(raw, apply_out, 0, 16, z.as_ptr());
                                0
                            }
                        })
                    })
                })
            })
        })
    })
})
})
})
}

/// The friction-block position the memo is keyed by (mirrors the core's
/// get_on_pos_friction — only used to decide memo reuse on hydrate).
#[inline]
fn fr_key_of(st: &ItemState) -> (i32, i32, i32) {
    if st.sup_present {
        (
            st.sup_x,
            centities_core::itemtick::mth_floor(st.y - 0.999_999f32 as f64),
            st.sup_z,
        )
    } else {
        (
            centities_core::itemtick::mth_floor(st.x),
            centities_core::itemtick::mth_floor(st.y - 0.999_999f32 as f64),
            centities_core::itemtick::mth_floor(st.z),
        )
    }
}

/// JNI native: env is live on the calling (server) thread.
pub extern "system" fn n_item_invalidate(
    env: *mut jni::JNIEnv,
    _cls: jni::jclass,
    wid: i32,
    n: i32,
    xs: jni::jintArray,
    ys: jni::jintArray,
    zs: jni::jintArray,
) {
    unsafe { n_item_invalidate_impl(env, _cls, wid, n, xs, ys, zs) }
}

unsafe fn n_item_invalidate_impl(
    env: *mut jni::JNIEnv,
    _cls: jni::jclass,
    wid: i32,
    n: i32,
    xs: jni::jintArray,
    ys: jni::jintArray,
    zs: jni::jintArray,
) {
    let n = n.max(0) as usize;
    if n == 0 || wid < 0 || wid >= 8 {
        return;
    }
    let Ok(mut g) = crate::INDEX.try_lock() else {
        return;
    };
    let cst = g.get_or_insert_with(crate::new_state);
    if cst.items.is_none() {
        cst.items = Some(ItemCore::new());
    }
    let e = JniEnv::from_raw(env);
    let raw = e.raw();
    let vt = *raw;
    let mut vx = vec![0i32; n];
    let mut vy = vec![0i32; n];
    let mut vz = vec![0i32; n];
    ((*vt).GetIntArrayRegion)(raw, xs, 0, n as i32, vx.as_mut_ptr());
    ((*vt).GetIntArrayRegion)(raw, ys, 0, n as i32, vy.as_mut_ptr());
    ((*vt).GetIntArrayRegion)(raw, zs, 0, n as i32, vz.as_mut_ptr());
    let core = cst.items.as_mut().unwrap();
    let world = core.world(wid as usize);
    for k in 0..n {
        world.invalidate_section(vx[k], vy[k], vz[k]);
        // fr-memo hole-closer: items overlapping the changed section may sit
        // on a block whose friction/speed just changed. Query the index
        // (in-process, zero JNI) for the section's entity ids and clear
        // their memos — the next native tick re-resolves exactly.
        let sx = (vx[k] << 4) as f64;
        let sy = (vy[k] << 4) as f64;
        let sz = (vz[k] << 4) as f64;
        let box_ = centities_core::Aabb::new(sx, sy, sz, sx + 16.0, sy + 16.0, sz + 16.0);
        cst.idx.query(wid as u16, &box_, &mut cst.scan_ids);
        for &id in &cst.scan_ids {
            let slot = (id as u64 & STORE_MASK) as usize;
            let e = &mut world.entries[slot];
            // exact id (the tag degenerates below 2^18 — an aliased clear
            // would wipe an innocent item's friction memo)
            if e.id == id {
                e.fr_pos = (i32::MIN, i32::MIN, i32::MIN);
            }
        }
    }
}

/// THE STORM BISECT (doc 62 addendum 5): the v3 export re-applied — the
/// Java call happens but the result is IGNORED (fast=false always). If the
/// storm persists, the CALL ITSELF is the trigger; if not, the absorption.
#[allow(clippy::too_many_arguments)]
pub extern "system" fn n_merge_scan(
    env: *mut jni::JNIEnv,
    _cls: jni::jclass,
    wid: i32,
    x: f64,
    y: f64,
    z: f64,
    r: f64,
    yinf: f64,
    self_id: jni::jlong,
    out: jni::jlongArray,
) -> i32 { let _site_guard = centities_core::SiteGuard::enter(5); 
    // L118-diag: the scan's candidate census (the parity-items zero-merge
    // hunt) — the counters ride the hooks line via MS_STATS take.
    static MS_CALLS: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
    static MS_RAW: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
    static MS_STALE: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
    static MS_ZERO: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
    static MS_REFUSED: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
    pub static MS_STATS: [std::sync::atomic::AtomicU64; 7] = [
        std::sync::atomic::AtomicU64::new(0), std::sync::atomic::AtomicU64::new(0),
        std::sync::atomic::AtomicU64::new(0), std::sync::atomic::AtomicU64::new(0),
        std::sync::atomic::AtomicU64::new(0), std::sync::atomic::AtomicU64::new(0),
        std::sync::atomic::AtomicU64::new(0),
    ];
    /// L160: candidates dropped by the trusted pre-filter (telemetry only).
    static MS_PREFLT: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
    /// L169b: scans that filled the out buffer (the TRUNC-bit return) —
    /// telemetry only; the consumer continues with the big-buffer rescan.
    static MS_TRUNC: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
    let refused = |which: usize| -> i32 {
        MS_STATS[which].fetch_add(1, std::sync::atomic::Ordering::Relaxed);
        MS_REFUSED.fetch_add(1, std::sync::atomic::Ordering::Relaxed);
        -1
    };
    // L160 kill-switch: CE_MS_PREFILTER=0 routes every candidate to Java's
    // exact chain (the pre-L160 shape).
    fn ms_prefilter_on() -> bool {
        static ON: std::sync::OnceLock<bool> = std::sync::OnceLock::new();
        *ON.get_or_init(|| {
            std::env::var("CE_MS_PREFILTER")
                .map(|v| v != "0")
                .unwrap_or(true)
        })
    }
    // L169b kill-switch: CE_MS_TRUNC=0 restores the refused(5) full-scan
    // refusal (the vanilla-body route) for the bisect.
    fn ms_trunc_on() -> bool {
        static ON: std::sync::OnceLock<bool> = std::sync::OnceLock::new();
        *ON.get_or_init(|| {
            std::env::var("CE_MS_TRUNC")
                .map(|v| v != "0")
                .unwrap_or(true)
        })
    }
    if wid < 0 || wid >= 8 || r.is_nan() {
        return refused(1);
    }
    let Ok(mut g) = crate::INDEX.try_lock() else {
        return refused(2);
    };
    let cst = g.get_or_insert_with(crate::new_state);
    let Some(core) = cst.items.as_mut() else {
        return refused(3);
    };
    if wid as usize >= core.worlds.len() || core.worlds[wid as usize].is_none() {
        return refused(4);
    }
    // L118 HEALTH GUARD: the merge scan's fast=true-with-zero-candidates on
    // an UNPOPULATED index silently preempts the vanilla-body fallback (the
    // parity legs: the void-world index never populated while the items
    // store rode the batch — the ON leg performed ZERO merges where vanilla
    // merged 3463). An empty index means the scan cannot know the truth:
    // refuse (-1) and let the legacy scanner's own refusal route the exact
    // vanilla body. The perf legs hold a populated index — the guard never
    // fires there.
    if cst.idx.stats.entities == 0 {
        return refused(6);
    }
    MS_CALLS.fetch_add(1, std::sync::atomic::Ordering::Relaxed);
    let world = core.world(wid as usize);
    let qbox = centities_core::Aabb::new(
        x - 0.125 - r,
        y - yinf,
        z - 0.125 - r,
        x + 0.125 + r,
        y + 0.25 + yinf,
        z + 0.125 + r,
    );
    // L119-DIAG: the surgical scan trace — CE_MSCAN_TRACE=<entity id>
    // dumps the walked cells + every row's stored box + the exact-f64
    // intersect verdict for THAT scanner's query, before the query runs.
    static MT_ID: std::sync::OnceLock<i64> = std::sync::OnceLock::new();
    let mt = *MT_ID.get_or_init(|| {
        std::env::var("CE_MSCAN_TRACE")
            .ok()
            .and_then(|v| v.parse::<i64>().ok())
            .unwrap_or(-1)
    });
    if mt == self_id {
        eprintln!(
            "[ce] MSCAN self={} {}",
            self_id,
            cst.idx.debug_scan_trace(wid as u16, &qbox)
        );
    }
    let cands = &mut cst.scan_ids;
    // Use the strict stored-box query in vanilla order. The exact filter
    // can run while the cell is still hot, without looking up each ID again.
    cst.idx.query_activation(wid as u16, &qbox, cands);
    MS_RAW.fetch_add(cands.len() as u64, std::sync::atomic::Ordering::Relaxed);
    let mut n = 0usize;
    unsafe {
        let e = JniEnv::from_raw(env);
        let raw = e.raw();
        let vt = *raw;
        let out_len = ((*vt).GetArrayLength)(raw, out) as usize;
        let prefilter = ms_prefilter_on();
        // Compact in scan order. The write cursor never passes read.
        for read in 0..cands.len() {
            let cid = cands[read];
            if cid == self_id {
                continue;
            }
            // L150a EXACT MEMBERSHIP: the shared index answers with EVERY
            // entity in the box — a zombie overlapping the scan qbox carried
            // a matching degenerate tag ((id>>17)|1 == 1 for ALL ids below
            // 2^18 — the whole 150k fill) and reached the Java cast as an
            // ItemEntity, disarming the module mid-run (the mixed-150k
            // ClassCastException). The entry table is items-only; the full
            // id compare is the exact filter, and it also kills the latent
            // stale-skip hole the tag scheme had at this scale.
            if !world.is_live_item(cid) {
                MS_STALE.fetch_add(1, std::sync::atomic::Ordering::Relaxed);
                continue;
            }
            // L160 THE TRUSTED PRE-FILTER: a candidate whose entry
            // participated in THIS flush (sync_gen == flush_gen) carries a
            // tick-exact pd/age/rate mirror (dispatch-fresh at hydrate,
            // natively modeled post-tick). The three isMergable
            // single-side rejects are PROVABLE for the live field here:
            //   pd == 32767 — the decay never touches 32767 and no tick
            //     path raises it; exact for a trusted row.
            //   age >= rate + 1 — the store age is POST-tick; a not-yet-
            //     flushed row's live age is one behind (a_pre = a_post-1),
            //     so a_post >= rate+1 ⟺ live a_pre >= rate — exact; an
            //     already-flushed row rejects one tick conservatively
            //     (the safe direction).
            //   age == -32768 — the spawn-time marker is immutable.
            // L161a WIDENING (sync_gen != 0 = ever-ingested): the
            // dispatch-quiet cohort stops crossing the batch entirely, so
            // its rows freeze at the last dispatch (sync_gen stays old).
            // The three rejects stay monotone-safe for a frozen row:
            //   age — the quiet pass advances the LIVE age while the store
            //     freezes, so store age <= live age and a store-side
            //     reject implies the live one (the safe direction);
            //   pd == 32767 / age == -32768 — immutable while quiet
            //     (the quiet stamp requires age != -32768, and pd has no
            //     tick-path writer). An EXTERNAL pd write (plugin/hopper
            //     surface) is the one hole: it is not probed, so the
            //     mirror can lag — absent in the bench and parity shapes;
            //     CE_QUIET=0 (Java) and CE_MS_PREFILTER=0 (this wire) are
            //     the kill-switches.
            // Never-ingested rows (fresh belt / probe wake, sync_gen == 0)
            // still pass through: Java's exact chain decides. A false pass
            // costs the Java loop a candidate; a false reject would be the
            // dropped-merge red line — only these three provable terms.
            // CE_MS_PREFILTER=0 kills the wire for the bisect.
            if prefilter {
                let e2 = &world.entries[(cid as u64 & STORE_MASK) as usize];
                if e2.sync_gen != 0
                    && (e2.pickup_delay == 32767
                        || e2.age == -32768
                        || e2.age >= e2.despawn_rate.saturating_add(1))
                {
                    MS_PREFLT.fetch_add(1, std::sync::atomic::Ordering::Relaxed);
                    continue;
                }
            }
            // L169b THE TRUNCATION RETURN: a full buffer used to refuse the
            // WHOLE scan (-1 -> the vanilla mergeWithNeighbours body: the
            // O(section) has()/indexOf()/isMergable() walk — 6.43% + 4.47%
            // caller + 13.44% getMaxStackSize of the items-100k-mod CI
            // profile, run 43775592232). The candidates stream in scan
            // order, so the first out_len entries are the EXACT PREFIX of
            // the full stream: return them with the TRUNC bit set and let
            // the Java consumer decide — it walks the prefix; a fired merge
            // is the vanilla absorb-stop at the same candidate (the scan
            // order is the doc-36b vanilla scan order), an exhausted prefix
            // costs one big-buffer rescan of the SAME deterministic query
            // (the Rust scan is index-local: no batch, no Java side
            // effects, the two calls bracket zero intervening work — the
            // candidate stream is identical). CE_MS_TRUNC=0 restores the
            // refusal for the bisect.
            if n >= out_len {
                if ms_trunc_on() {
                    MS_TRUNC.fetch_add(1, std::sync::atomic::Ordering::Relaxed);
                    ((*vt).SetLongArrayRegion)(raw, out, 0, n as i32, cands.as_ptr());
                    return n as i32 | MS_TRUNC_BIT;
                }
                return refused(5);
            }
            cands[n] = cid;
            n += 1;
        }
        ((*vt).SetLongArrayRegion)(raw, out, 0, n as i32, cands.as_ptr());
    }
    if n == 0 {
        let z = MS_ZERO.fetch_add(1, std::sync::atomic::Ordering::Relaxed);
        if z % 2000 == 0 {
            eprintln!(
                "[ms] calls={} raw={} stale={} preflt={} trunc={} zero={} refused={{1:{},2:{},3:{},4:{},5:{}}}",
                MS_CALLS.load(std::sync::atomic::Ordering::Relaxed),
                MS_RAW.load(std::sync::atomic::Ordering::Relaxed),
                MS_STALE.load(std::sync::atomic::Ordering::Relaxed),
                MS_PREFLT.load(std::sync::atomic::Ordering::Relaxed),
                MS_TRUNC.load(std::sync::atomic::Ordering::Relaxed),
                z,
                MS_STATS[1].load(std::sync::atomic::Ordering::Relaxed),
                MS_STATS[2].load(std::sync::atomic::Ordering::Relaxed),
                MS_STATS[3].load(std::sync::atomic::Ordering::Relaxed),
                MS_STATS[4].load(std::sync::atomic::Ordering::Relaxed),
                MS_REFUSED.load(std::sync::atomic::Ordering::Relaxed),
            );
        }
    }
    MS_STATS[0].store(MS_CALLS.load(std::sync::atomic::Ordering::Relaxed), std::sync::atomic::Ordering::Relaxed);
    MS_STATS[1].store(MS_RAW.load(std::sync::atomic::Ordering::Relaxed), std::sync::atomic::Ordering::Relaxed);
    MS_STATS[2].store(MS_STALE.load(std::sync::atomic::Ordering::Relaxed), std::sync::atomic::Ordering::Relaxed);
    MS_STATS[3].store(MS_ZERO.load(std::sync::atomic::Ordering::Relaxed), std::sync::atomic::Ordering::Relaxed);
    MS_STATS[4].store(MS_REFUSED.load(std::sync::atomic::Ordering::Relaxed), std::sync::atomic::Ordering::Relaxed);
    MS_STATS[5].store(MS_PREFLT.load(std::sync::atomic::Ordering::Relaxed), std::sync::atomic::Ordering::Relaxed);
    MS_STATS[6].store(MS_TRUNC.load(std::sync::atomic::Ordering::Relaxed), std::sync::atomic::Ordering::Relaxed);
    n as i32
}

// ---------------------------------------------------------------------------
// b95: the ACTIVATION QUERY SERVE (n_activation_scan)
// ---------------------------------------------------------------------------

/// b95 — the paper activation's per-player getEntities(null, maxBB,
/// lambda-TRUE) served natively. THE EXACTNESS FILE: the predicate is a
/// CONSTANT TRUE (javap 26.3 lambda$activateEntities$0: iconst_1; ireturn)
/// — the query is a PURE BOX QUERY; the maxBB ref is passed straight from
/// the ActivationRange static (the Java route recognizes it by the ref
/// compare against the same static read); the shared index holds EVERY
/// entity (the push/mob wires upsert it); the stored boxes are the
/// probe-stamped scan-time view (the activation phase runs at the tick
/// HEAD, before any entity tick — the stored box = the previous tick's
/// end state = the exact view the vanilla section scan reads); the trim
/// is the vanilla strict f64 AABB.intersects on the stored boxes (the
/// L119 merge-scan pattern — the f32 prefilter superset exactified); the
/// removal hygiene (the removed entities between the flush and the query)
/// runs Java-side (the ARENA full-id resolve + the RM_BIT belt — the
/// vanilla query would not return them). THE ORDER LENIENCY: the
/// candidates stream in the doc-36b vanilla scan order (the index query
/// order); the consumer (activateEntity) stamps the SAME tick value per
/// candidate — the order-independent write class. The overflow (the
/// candidates > the out buffer) REFUSES (-1) — the vanilla body serves
/// (the honest safety valve). The L118 health guard: an EMPTY index
/// refuses (the scan cannot know the truth — the vanilla body serves).
pub extern "system" fn n_activation_scan(
    env: *mut jni::JNIEnv,
    _cls: jni::jclass,
    wid: i32,
    x0: f64, y0: f64, z0: f64, x1: f64, y1: f64, z1: f64,
    out: jni::jlongArray,
) -> i32 {
    let _site_guard = centities_core::SiteGuard::enter(23);
    static AQ_CALLS: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
    static AQ_RAW: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
    static AQ_TRIM: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
    static AQ_REFUSED: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
    // b179a: THE REFUSAL-REASON CENSUS — the refusal codes reach the Java
    // bridge as DISTINCT negative returns (-1 box, -2 lock-busy, -5
    // overflow, -6 empty-index); the tail route is IDENTICAL for every
    // negative (the vanilla body serves — the b95 contract), only the
    // Java-side per-reason counters read the code. The AQ_* statics keep
    // their per-which split for the future Rust-side readers.
    static AQ_R1: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
    static AQ_R2: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
    static AQ_R5: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
    static AQ_R6: std::sync::atomic::AtomicU64 = std::sync::atomic::AtomicU64::new(0);
    let refused = |which: usize| -> i32 {
        AQ_REFUSED.fetch_add(1, std::sync::atomic::Ordering::Relaxed);
        use std::sync::atomic::Ordering::Relaxed as R;
        let code: i32 = match which {
            1 => { AQ_R1.fetch_add(1, R); -1 }
            2 => { AQ_R2.fetch_add(1, R); -2 }
            5 => { AQ_R5.fetch_add(1, R); -5 }
            _ => { AQ_R6.fetch_add(1, R); -6 }
        };
        code
    };
    if wid < 0 || wid >= 8 || !(x1 > x0) || !(y1 > y0) || !(z1 > z0) {
        return refused(1);
    }
    if x0.is_nan() || y0.is_nan() || z0.is_nan()
        || x1.is_nan() || y1.is_nan() || z1.is_nan()
    {
        return refused(1);
    }
    let Ok(mut g) = crate::INDEX.try_lock() else {
        return refused(2);
    };
    let cst = g.get_or_insert_with(crate::new_state);
    if cst.idx.stats.entities == 0 {
        // the L118 health guard: an unpopulated index cannot know the
        // truth — the vanilla body serves.
        return refused(6);
    }
    AQ_CALLS.fetch_add(1, std::sync::atomic::Ordering::Relaxed);
    let qbox = centities_core::Aabb::new(x0, y0, z0, x1, y1, z1);
    let cands = &mut cst.scan_ids;
    let raw_count = cst.idx.query_activation(wid as u16, &qbox, cands);
    AQ_RAW.fetch_add(raw_count as u64, std::sync::atomic::Ordering::Relaxed);
    AQ_TRIM.fetch_add(cands.len() as u64, std::sync::atomic::Ordering::Relaxed);
    unsafe {
        let e = JniEnv::from_raw(env);
        let raw = e.raw();
        let vt = *raw;
        let out_len = ((*vt).GetArrayLength)(raw, out) as usize;
        if cands.len() > out_len {
            // Refuse before touching Java memory and release oversized scratch.
            *cands = Vec::new();
            return refused(5);
        }
        // GetArrayLength bounds the jsize conversion. JNI copies the
        // contiguous i64 slice synchronously while INDEX owns the buffer.
        if !cands.is_empty() {
            ((*vt).SetLongArrayRegion)(raw, out, 0, cands.len() as jni::jsize, cands.as_ptr());
        }
        cands.len() as i32
    }
}

// ---------------------------------------------------------------------------
// B21: the kernel verdict walk — the walk-verdict precompute (n_prep)
// ---------------------------------------------------------------------------

/// B21c: the commit-side verdict mirror writes run ONLY when the consult is
/// armed (CE_WVERD=1) — the dormant wire must be byte-neutral on the ON leg.
/// The Java belt appenders gate on the same env value.
static WV_LIVE: std::sync::atomic::AtomicU8 = std::sync::atomic::AtomicU8::new(2);

fn wv_live() -> bool {
    use std::sync::atomic::Ordering::Relaxed;
    let v = WV_LIVE.load(Relaxed);
    if v == 2 {
        let nv = std::env::var("CE_WVERD").map(|x| x == "1").unwrap_or(false) as u8;
        WV_LIVE.store(nv, Relaxed);
        return nv != 0;
    }
    v != 0
}

thread_local! {
    /// B21 scratch: the roster ids, the alive words, the belt events, the
    /// dirty-id list and the verdict buffer (all reused, sized to bound).
    static T_PREP_IDS: RefCell<(i64, Vec<i32>)> = const { RefCell::new((-1, Vec::new())) };
    static T_PREP_WORDS: RefCell<Vec<i64>> = const { RefCell::new(Vec::new()) };
    static T_PREP_BELT: RefCell<Vec<i32>> = const { RefCell::new(Vec::new()) };
    static T_PREP_DIRTY: RefCell<Vec<u64>> = const { RefCell::new(Vec::new()) };
    static T_PREP_VERD: RefCell<Vec<i32>> = const { RefCell::new(Vec::new()) };
    /// b37 phase B scratch: the compact walk list (reused, dense).
    static T_PREP_LIST: RefCell<Vec<i32>> = const { RefCell::new(Vec::new()) };
}

/// B21 verdict bytes (Java int[] out): 0 = the exact Java chain,
/// 1 = fast-native active, 2 = fast-native inactive, 3 = quiet-owned.
///
/// The contract (doc 66): Java hands the TL mirror's alive bitset + the
/// roster id array + THIS walk's per-wid event belt; the kernel answers
/// ONE verdict per live roster slot. The fast verdict replicates the
/// dispatch gate's stamp half BIT-EXACTLY (the entry's verdict bits are
/// the same 18/20 the applier transcribes into FAST_STAMP, the gen gate
/// mirrors the zeroed stamp, the (rev^epoch) compare is the stamp's own
/// field compare); the quiet verdict mirrors DS_QUIET + QUIET_REV (SET
/// only via the belt — the stamp decision is Java-only; the commit's
/// work-tail reset and the belt CLRs are the exact Java clear set). The
/// row-cohort half STAYS Java (B21 keeps the rows): a verdict-1/2 visit
/// runs itemDispatchItem(preVerdict) whose cohort check + appendDispatch
/// fallback are the untouched L152 shape. Any drift falls to verdict 0 =
/// the exact chain, and the belt overflow resets the quiet mirrors.
///
/// b37 phase B: the SAME crossing emits the compact walk list (the second
/// output int[]): per live slot in slot order one packed int
/// (slot << 2) | kind, kind 0 = accept/mob/non-item, 1/2 = the fast
/// dispatch verdicts, 3 = quiet. DENSE (no empty words, no dead slots);
/// slot order = the bitmap order = the walk order. out[0] carries the
/// list length (-1 = the list vetoed, the verdicts stay valid and the
/// walk rides the bitmap loop). No new JNI hops (the ~2/level-tick rule
/// intact — the list rides the prep that already happens).
#[allow(clippy::too_many_arguments)]
pub extern "system" fn n_prep(
    env: *mut jni::JNIEnv,
    _cls: jni::jclass,
    wid: i32,
    alive: jni::jlongArray,
    ids: jni::jintArray,
    verd: jni::jintArray,
    belt: jni::jintArray,
    belt_n: i32,
    cur_rev: i32,
    cur_epoch: i32,
    stamp_rev: i32,
    stamp_epoch: i32,
    quiet_rev: i32,
    ovf: i32,
    list: jni::jintArray,
    out: jni::jintArray,
    diet: i32,
    roster_rev: i64,
) -> i32 {
    let _site_guard = centities_core::SiteGuard::enter(21);
    // SAFETY: the JVM passes a live env; every raw JNI call below mirrors the
    // vtable pattern proven in lib.rs.
    unsafe { n_prep_impl(env, wid, alive, ids, verd, belt, belt_n, cur_rev, cur_epoch, stamp_rev, stamp_epoch, quiet_rev, ovf, list, out, diet, roster_rev) }
}

#[allow(clippy::too_many_arguments)]
unsafe fn n_prep_impl(
    env: *mut jni::JNIEnv,
    wid: i32,
    alive: jni::jlongArray,
    ids: jni::jintArray,
    verd: jni::jintArray,
    belt: jni::jintArray,
    belt_n: i32,
    cur_rev: i32,
    cur_epoch: i32,
    stamp_rev: i32,
    stamp_epoch: i32,
    quiet_rev: i32,
    ovf: i32,
    list: jni::jintArray,
    out: jni::jintArray,
    diet: i32,
    roster_rev: i64,
) -> i32 {
    if wid < 0 || wid >= 8 || alive.is_null() || ids.is_null() || verd.is_null()
        || list.is_null() || out.is_null()
    {
        return -1;
    }
    let Ok(mut g) = crate::INDEX.try_lock() else {
        return -1;
    };
    let cst = g.get_or_insert_with(crate::new_state);
    let e = JniEnv::from_raw(env);
    let raw = e.raw();
    let vt = *raw;
    let bound = ((*vt).GetArrayLength)(raw, ids) as usize;
    let vlen = ((*vt).GetArrayLength)(raw, verd) as usize;
    let alen = ((*vt).GetArrayLength)(raw, alive) as usize;
    if bound == 0 || vlen < bound || (alen << 6) < bound {
        return -1;
    }
    let words_n = (bound + 63) >> 6;
    T_PREP_IDS.with(|tid| {
    T_PREP_WORDS.with(|tw| {
    T_PREP_BELT.with(|tb| {
    T_PREP_DIRTY.with(|td| {
    T_PREP_VERD.with(|tv| {
        let mut id_cache = tid.borrow_mut();
        let (id_rev, idbuf) = &mut *id_cache;
        let mut wbuf = tw.borrow_mut();
        let mut bbuf = tb.borrow_mut();
        let mut dirty = td.borrow_mut();
        let mut vbuf = tv.borrow_mut();
        // Read the bitmap first. The roster arrays grow geometrically,
        // so their allocated capacity can far exceed the last live slot.
        wbuf.resize(words_n, 0);
        e.get_long_array_region(alive, 0, words_n as i32, &mut wbuf);
        let used_words = wbuf.iter().rposition(|&w| w != 0).map_or(0, |i| i + 1);
        let used = (used_words * 64).min(bound);
        wbuf.truncate(used_words);
        // The belt: (id<<1|kind) ints, FIFO. kind 0 = quiet SET, 1 = CLR.
        let belt_n = belt_n.max(0) as usize;
        let mut have_belt = belt_n > 0 && !belt.is_null();
        if have_belt {
            let blen = ((*vt).GetArrayLength)(raw, belt) as usize;
            if blen < belt_n {
                have_belt = false;
            } else {
                bbuf.resize(belt_n, 0);
                e.get_int_array_region(belt, 0, belt_n as i32, &mut bbuf);
            }
        }
        // Dropped events invalidate quiet stamps across all worlds.
        if ovf != 0 {
            if let Some(items) = cst.items.as_mut() {
                for world in items.worlds.iter_mut().flatten() {
                    for key in &mut world.walk_keys {
                        key.owner = key.owner.abs();
                    }
                }
            }
        }
        let mut iw_guard = cst
            .items
            .as_mut()
            .and_then(|c| c.worlds.get_mut(wid as usize).and_then(|x| x.as_mut()));
        if let Some(iw) = iw_guard.as_mut() {
            if used > 0 && (*id_rev != roster_rev || idbuf.len() < used) {
                idbuf.resize(used, 0);
                e.get_int_array_region(ids, 0, used as i32, idbuf);
                if e.exception_check() {
                    // A failed copy must never publish a reusable snapshot.
                    idbuf.clear();
                    e.exception_clear();
                    return -1;
                }
                *id_rev = roster_rev;
            }
            dirty.clear();
            dirty.resize(STORE_CAP / 64, 0u64);
            // B22: the fast-row validation anchors on THIS prep's generation —
            // the verdicts the walk consults were committed at flush_gen and
            // nothing re-writes them before this flush consumes the plan.
            iw.prep_gen = iw.flush_gen;
            if have_belt {
                for &ev in bbuf.iter() {
                    let kind = ev & 1;
                    let id = (ev >> 1) as i64;
                    if id <= 0 {
                        continue;
                    }
                    let slot = (id as u64 & STORE_MASK) as usize;
                    let key = &mut iw.walk_keys[slot];
                    if key.owner.abs() != id as i32 {
                        continue;
                    }
                    if kind == 0 {
                        key.owner = -(id as i32);
                        key.quiet_rev = quiet_rev;
                    } else {
                        key.owner = id as i32;
                        dirty[slot >> 6] |= 1u64 << (slot & 63);
                    }
                }
            }
        }

        // Derive the verdict and emit the packed row in a single walk.
        // A negative diet encodes the Java snapshot limit. Every set
        // bit emits at most one row, so a fitting population guarantees
        // the dense path and makes the full bitmap verdict copy redundant.
        let llen = ((*vt).GetArrayLength)(raw, list) as usize;
        let list_only = diet < 0 && {
            let capacity = llen.min((!diet) as usize);
            used <= capacity || wbuf.iter().map(|w| w.count_ones() as usize).sum::<usize>() <= capacity
        };
        let fast_fresh = ((stamp_rev ^ stamp_epoch) & 0x7FFF_FFFF)
            == ((cur_rev ^ cur_epoch) & 0x7FFF_FFFF);
        if !list_only {
            vbuf.clear();
            vbuf.resize(bound, 0);
        }
        T_PREP_LIST.with(|tl| {
        let mut lbuf = tl.borrow_mut();
        if let Some(iw) = iw_guard.as_ref() {
            build_walk(&wbuf, used, &mut lbuf, diet != 0, |p| {
                let id = idbuf[p] as i64;
                if id <= 0 {
                    return 0;
                }
                let slot = (id as u64 & STORE_MASK) as usize;
                if dirty[slot >> 6] & (1u64 << (slot & 63)) != 0 {
                    return 0;
                }
                let key = iw.walk_keys[slot];
                if key.owner.abs() != id as i32 {
                    return 0;
                }
                let verdict = if key.owner < 0 && key.quiet_rev == cur_rev {
                    3
                } else if !fast_fresh {
                    0
                } else if iw.flush_gen <= (u64::MAX >> 2) {
                    if key.fast >> 2 == iw.flush_gen { (key.fast & 3) as i32 } else { 0 }
                } else {
                    // Generations beyond the packed representation use the
                    // authoritative, full-width physics entry.
                    let ent = &iw.entries[slot];
                    if ent.verdict_gen == iw.flush_gen { ent.verdict as i32 } else { 0 }
                };
                if !list_only { vbuf[p] = verdict; }
                verdict
            });
        } else {
            build_walk(&wbuf, used, &mut lbuf, diet != 0, |_| 0);
        }
        let mut out0: i32 = -1;
        {
            let list_n = lbuf.len();
            if llen >= list_n {
                ((*vt).SetIntArrayRegion)(raw, list, 0, list_n as i32, lbuf.as_ptr());
                out0 = list_n as i32;
            }
        }
        ((*vt).SetIntArrayRegion)(raw, out, 0, 1, &out0);
        if !list_only {
            ((*vt).SetIntArrayRegion)(raw, verd, 0, bound as i32, vbuf.as_ptr());
        }
        });
        0
    })
    })
    })
    })
    })
}

/// b37 phase B PURE CORE: the compact walk list builder — the production
/// shape the twin tests (below, the b32 twin discipline). Per live slot in
/// slot order one packed int `(slot << 2) | kind`, kind = the verdict int
/// masked to its two low bits (0 = accept/mob/non-item, 1/2 = the fast
/// dispatch verdicts, 3 = quiet). DENSE: only live slots — no empty words,
/// no dead slots. Slot order = the bitmap order = the walk order (the
/// same trailing-zeros traversal the verdict pass and the Java bitmap loop
/// perform), so the dense loop's entity sequence (and the TLO hash
/// sequence) is bit-identical to the bitmap loop's. `dst` is reused
/// scratch (no per-walk allocation). Slots at/after `verd.len()` never
/// emit (the production invariant: the alive tail beyond the mirror bound
/// is zero; the guard makes the builder robust to junk words anyway).
pub fn wlist_build_into(words: &[i64], verd: &[i32], dst: &mut Vec<i32>, diet: bool) {
    build_walk(words, verd.len(), dst, diet, |slot| verd[slot]);
}

#[inline]
fn build_walk(
    words: &[i64],
    bound: usize,
    dst: &mut Vec<i32>,
    diet: bool,
    mut verdict: impl FnMut(usize) -> i32,
) {
    // b87 THE LIST DIET: when diet is set (Java passes !CE_QUIET_FUSE — the
    // quiet body is owned by the quiet pass, so the walk's quiet visit is a
    // pure skip), the kind-3 (quiet) rows OMIT from the list: the walk never
    // visits them. The omitted rows' bodies run in the quiet pass (the sweep
    // off-thread in slot order, or its quietPass fallback at the flush) — the
    // served (kind 0/1/2) sequence stays slot-ordered, so the tick-order
    // output is bit-identical. diet=false (the fuse shape, the TLO dump
    // ticks) emits EVERY live slot — the exact pre-b87 shape.
    dst.clear();
    'outer: for (wi, &w0) in words.iter().enumerate() {
        let mut word = w0 as u64;
        while word != 0 {
            let b = word.trailing_zeros() as usize;
            word &= word - 1;
            let p = (wi << 6) | b;
            if p >= bound {
                break 'outer;
            }
            let k = verdict(p) & 3;
            if diet && k == 3 {
                continue;
            }
            dst.push(((p as i32) << 2) | k);
        }
    }
}

// ============================================================================
// WAVE15.1 (b32): THE NATIVE QUIET SWEEP — quietPass's per-tick body in Rust.
//
// The quiet cohort (DS_QUIET, the arena-keyed bitset) today executes its
// per-tick body (the tickCount/totalEntityAge/age bumps, the open-tick
// friction delta, the despawn gate, the 256-tick belt clear) in ONE of two
// Java places: the walk's fused arm (CE_QUIET_FUSE, the default) or the
// quietPass() bitset sweep (quietFuse=false, the bisect shape). Both run on
// the server thread, serially. The mixed-150k decomposition (addendum 66)
// put the walk's quiet arm inside the 10.03% walk-self and quietPass at
// ~2ms/tick at the 100k-item scale.
//
// THE ARCHITECTURE CHANGE: the cohort's body moves OFF the server thread
// into the native executor (the wave14 pattern): ONE JNI crossing per real
// server tick (the contract stands — the crossing REPLACES quietPass's
// position at itemTickFlush entry), inside it the roster sweep runs on the
// rayon worker pool (the flush phase-2 pool, the same precedent), and the
// per-item body executes natively via JNI field access on the entity
// objects. Java keeps ONLY the two bodies that are player-visible logic:
// the friction delta (vec3Cached — a Java-side cache) and the despawn tail
// (despawnTail — the vanilla discard). Both ride the report list, in the
// sweep's slot order, at the sweep's own position (pre-flush) — the exact
// quietPass order.
//
// EXACTNESS CONTRACT (bit-exact vs quietPass, quietFuse=false shape):
// * the counters: native READS the live fields every item every tick
//   (JNI GetIntField — the same reads VH/plain fields do) and writes +1
//   (SetIntField). NO native counter caches — a cache would need an
//   invalidation protocol over every Java-side quiet-exit (the probes, the
//   dispatch re-verdicts, the applier resets); reading is cheap and exact
//   by construction. tickCount/totalEntityAge are Entity fields, age and
//   despawnRate are ItemEntity fields (javap 26.3: all four are ints; the
//   despawnRate is private — JNI ignores access, the same license
//   VH_DESPAWN_RATE.getInt carries).
// * the gates: the delta gate is (post-bump tc + true id) & 3 == 0 &&
//   qf != 1.0f && the delta-arm flags (O_ENT_DELTA > 0 && U != null, the
//   boot constants passed as bits); the despawn gate is post-bump age >=
//   the live despawnRate field (the >= of quietPass line 9246); the belt
//   gate is (post-bump tc & 255) == 0. The operands are the SAME values
//   quietPass reads (the post-bump field values), the order is the SAME
//   (delta clause -> despawn gate -> belt arm).
// * the reports: bit0 = the despawn tail, bit1 = the delta clause; the
//   tail runs delta-then-despawn per slot (the quietPass order), the
//   despawn success clears the bit + counts quietDespawns, the failure
//   falls to the tail's own belt arm (tc & 255) — the catch fall-through
//   of quietPass verbatim. The belt clear for despawn-fired items is
//   SKIPPED natively (the continue semantics).
// * the RM_BIT/instanceof arm: quietPass arm 1 (rm==1 or not an
//   ItemEntity) clears the bit and runs nothing else. Native replicates:
//   RM_BIT from the region read (bit-exact), and the class identity via
//   the last-seen-id cache: a quiet slot's occupant can only change
//   through probeAdd/probeRemove (the registration choke points — the
//   quietClearSlot callers clear the bit BEFORE the rebind), so a fresh
//   id on a visited slot = a fresh occupant = one GetObjectClass +
//   IsSameObject check; the steady state pays zero class hops. A failed
//   check = the dead-skip arm, bit-exact.
// * the kill switch: CE_QSWEEP=1 (env, default OFF — quietPass serves);
//   any native veto (rc != 0: the init failure, the attach failure, the
//   shape mismatch) falls back to quietPass() for that tick — the exact
//   old path, the bisect shape preserved.
// ============================================================================

/// The report-word layout: (slot << 2) | bit1 = the delta clause |
/// bit0 = the despawn tail. Slots are arena indices (< 1<<20), so the
/// word fits i32 with two flag bits to spare.
#[inline]
pub fn qs_report(slot: usize, delta: bool, despawn: bool) -> i32 {
    ((slot as i32) << 2)
        | (if delta { 2 } else { 0 })
        | (if despawn { 1 } else { 0 })
}

// The high bit is reserved for periodic exits when the Java walker
// maintains the quiet mirror. Combine it with a possible friction update.
fn sweep_report(slot: usize, output: &QsItemOut, notify_exits: bool) -> Option<i32> {
    if notify_exits && output.belt_clear {
        Some(output.report.unwrap_or_else(|| qs_report(slot, false, false)) | i32::MIN)
    } else {
        output.report
    }
}

/// WAVE15.1 PURE CORE: one quiet item's sweep decision — the Rust twin of
/// quietPass's per-slot body (CeHooks.quietPass lines 9211-9259, the
/// quietFuse=false shape). `inp` carries exactly what the JNI layer reads
/// for the slot; the output carries the new counter values, the report
/// word and the belt decision. Unit-tested against the transcribed
/// reference below — the transport (the JNI hops, the word write-back)
/// is belt-verified by the gate flight.
#[derive(Clone, Copy, Debug, PartialEq)]
pub struct QsItemIn {
    pub slot: usize,
    /// ARENA_ID[slot] — the true entity id (the delta gate's id term).
    pub id: i32,
    /// the live fields PRE-bump (JNI GetIntField).
    pub tc: i32,
    pub tea: i32,
    pub ag: i32,
    /// the live despawnRate field (JNI GetIntField).
    pub rate: i32,
    /// QUIET_FR[slot] (1.0 when the array is absent — quietPass's guard).
    pub qf: f32,
    /// RM_BIT[slot].
    pub rm: i32,
    /// O_ENT_DELTA > 0 && U != null — the boot constants as one bit.
    pub delta_armed: bool,
    /// the despawn-rate fid resolved at boot (else the gate never fires —
    /// the native veto covers the total-failure case, this is the shape).
    pub rate_armed: bool,
}

#[derive(Clone, Copy, Debug, PartialEq)]
pub struct QsItemOut {
    pub tc: i32,
    pub tea: i32,
    pub ag: i32,
    /// Some(report word) when the tail must run at this slot.
    pub report: Option<i32>,
    /// true = clear the DS_QUIET bit (the 256-tick belt arm).
    pub belt_clear: bool,
    /// true = the RM_BIT/not-an-item arm: clear the bit, run nothing.
    pub dead_skip: bool,
}

pub fn qs_item(inp: QsItemIn) -> QsItemOut {
    // quietPass arm 1: removed (or not an item — the dead-skip arm): the
    // bit clears, nothing else runs.
    if inp.rm == 1 {
        return QsItemOut {
            tc: inp.tc,
            tea: inp.tea,
            ag: inp.ag,
            report: None,
            belt_clear: false,
            dead_skip: true,
        };
    }
    let tc = inp.tc.wrapping_add(1);
    let tea = inp.tea.wrapping_add(1);
    let ag = inp.ag.wrapping_add(1);
    // the open-tick friction decay: quietPass's gate is
    //   qf != 1.0f && ((e.tickCount + ARENA_ID[slot]) & 3) == 0
    //   && O_ENT_DELTA > 0 && U != null
    // with e.tickCount = the POST-bump value (= tc here).
    let delta = inp.delta_armed
        && inp.qf != 1.0f32
        && (tc.wrapping_add(inp.id)) & 3 == 0;
    // the despawn gate: quietPass's try { if (e.age >= rate) { despawnTail;
    // live &= ~bit; quietDespawns++; continue; } } catch {} — the FIRE is
    // decided here (the report), the belt arm is skipped (the continue),
    // and the success/failure split lands in the Java tail.
    let despawn = inp.rate_armed && ag >= inp.rate;
    // the belt arm: quietPass's if ((e.tickCount & 255) == 0) — the
    // post-bump tc, skipped exactly when the despawn gate fired.
    let belt_clear = !despawn && (tc & 255) == 0;
    let report = if delta || despawn {
        Some(qs_report(inp.slot, delta, despawn))
    } else {
        None
    };
    QsItemOut {
        tc,
        tea,
        ag,
        report,
        belt_clear,
        dead_skip: false,
    }
}

// ---- the sweep context: the boot-resolved handles (one-time init) ----

/// The JVM-wide sweep handles: the global refs (the ARENA array, the two
/// classes) and the field ids (Entity.tickCount/totalEntityAge,
/// ItemEntity.age/despawnRate — all "I", javap 26.3). Raw JNI handles are
/// process-global constants once created; the wrapper is the Send/Sync
/// license for the rayon workers (the SAME license the flush phase-2
/// carries for its store handles).
struct QsCtx {
    vm: *mut jni::JavaVM,
    arena: jni::jobject,      // the global ref of ARENA (static final — stable)
    item_cls: jni::jobject,   // the global ref of ItemEntity.class
    fid_tc: jni::jfieldID,
    fid_tea: jni::jfieldID,
    fid_age: jni::jfieldID,
    fid_rate: jni::jfieldID,
    /// the last-seen entity id per ARENA slot — the class-identity license:
    /// a visited slot whose id differs from the last-seen one is a FRESH
    /// occupant (the registration choke points clear the bit before the
    /// rebind), so the worker class-checks once and re-arms the cache.
    /// UnsafeCell: the sweep chunks own DISJOINT slot ranges (the word
    /// chunks partition the slot space), so the concurrent writes never
    /// collide — the Sync impl is licensed by that partition.
    last_id: std::cell::UnsafeCell<Vec<i32>>,
}
unsafe impl Send for QsCtx {}
unsafe impl Sync for QsCtx {}

static QS_CTX: std::sync::Mutex<Option<std::sync::Arc<QsCtx>>> =
    std::sync::Mutex::new(None);
/// The permanent veto latch: a failed boot init (a missing field, a
/// failed global ref) retires the sweep for the process — quietPass
/// serves from then on (the exact old path).
static QS_DEAD: std::sync::atomic::AtomicBool = std::sync::atomic::AtomicBool::new(false);

/// The per-worker JNIEnv latch: rayon workers persist, so each attaches
/// to the JVM exactly once (as a daemon) and reuses the env forever.
fn qs_worker_env(vm: *mut jni::JavaVM) -> Option<JniEnv> {
    thread_local! {
        static WENV: std::cell::Cell<*mut jni::JNIEnv> =
            const { std::cell::Cell::new(std::ptr::null_mut()) };
    }
    WENV.with(|c| {
        let cur = c.get();
        if !cur.is_null() {
            return Some(unsafe { JniEnv::from_raw(cur) });
        }
        unsafe {
            let attach = (**vm).AttachCurrentThreadAsDaemon;
            let mut p: *mut std::ffi::c_void = std::ptr::null_mut();
            if attach(vm, &mut p, std::ptr::null_mut()) != jni::JNI_OK || p.is_null() {
                return None;
            }
            let env = p as *mut jni::JNIEnv;
            c.set(env);
            Some(JniEnv::from_raw(env))
        }
    })
}

/// The out-array indices (packed into the QS_OUT int[8] the caller owns).
#[allow(dead_code)]
pub const QS_OUT_SWEPT: usize = 1;
#[allow(dead_code)]
pub const QS_OUT_DELTA: usize = 2;
#[allow(dead_code)]
pub const QS_OUT_DESPAWN: usize = 3;
#[allow(dead_code)]
pub const QS_OUT_BELT: usize = 4;
#[allow(dead_code)]
pub const QS_OUT_REPORTS: usize = 5;
#[allow(dead_code)]
pub const QS_OUT_DEAD: usize = 6;
#[allow(dead_code)]
pub const QS_OUT_SEEN: usize = 7;

/// The per-chunk sweep result (the parallel fold unit).
struct QsChunk {
    reports: Vec<i32>,
    swept: u64,
    delta: u64,
    despawn: u64,
    belt: u64,
    dead: u64,
    seen: u64,
}

// JNI overwrites the active span of each input on every sweep. Keep
// allocations on the calling thread, never Java references or array pins.
#[derive(Default)]
struct SweepScratch {
    words: Vec<i64>,
    removed: Vec<i32>,
    ids: Vec<i32>,
    friction: Vec<f32>,
    reports: Vec<i32>,
}

thread_local! {
    static SWEEP_SCRATCH: RefCell<SweepScratch> = RefCell::new(SweepScratch::default());
}

#[allow(clippy::too_many_arguments)]
unsafe fn n_quiet_sweep_impl(
    env: *mut jni::JNIEnv,
    arena: jni::jobjectArray,
    dq: jni::jlongArray,
    quiet_fr: jni::jfloatArray,
    rm_bit: jni::jintArray,
    arena_id: jni::jintArray,
    entity_cls: jni::jclass,
    item_cls: jni::jclass,
    reports: jni::jintArray,
    out: jni::jintArray,
    flags: i32,
    scratch: &mut SweepScratch,
) -> i32 {
    if QS_DEAD.load(std::sync::atomic::Ordering::Relaxed) {
        return -1;
    }
    if arena.is_null() || dq.is_null() || rm_bit.is_null() || arena_id.is_null()
        || reports.is_null() || out.is_null()
    {
        return -1;
    }
    let e = JniEnv::from_raw(env);
    let raw = e.raw();
    let vt = *raw;

    // ---- the context: boot-once (the global refs + the field ids) ----
    let ctx = {
        let mut g = match QS_CTX.lock() {
            Ok(g) => g,
            Err(_) => return -1,
        };
        if let Some(c) = g.as_ref() {
            // the ARENA is a static final array — the IsSameObject check is
            // a one-hop sanity gate per call; a mismatch (never expected)
            // retires the sweep honestly.
            if !e.is_same_object(c.arena, arena as jni::jobject) {
                drop(g);
                QS_DEAD.store(true, std::sync::atomic::Ordering::Relaxed);
                return -1;
            }
            c.clone()
        } else {
            // the field ids: Entity.tickCount/totalEntityAge ("I"), the
            // ItemEntity.age/despawnRate ("I" — javap 26.3; despawnRate is
            // private: JNI ignores access, the VH license).
            let ent_g = e.new_global_ref(entity_cls as jni::jobject);
            let item_g = e.new_global_ref(item_cls as jni::jobject);
            let arena_g = e.new_global_ref(arena as jni::jobject);
            if ent_g.is_null() || item_g.is_null() || arena_g.is_null() {
                drop(g);
                QS_DEAD.store(true, std::sync::atomic::Ordering::Relaxed);
                return -1;
            }
            let (Some(f_tc), Some(f_tea)) = (
                e.get_field_id(entity_cls, "tickCount", "I"),
                e.get_field_id(entity_cls, "totalEntityAge", "I"),
            ) else {
                drop(g);
                QS_DEAD.store(true, std::sync::atomic::Ordering::Relaxed);
                return -1;
            };
            let (Some(f_age), Some(f_rate)) = (
                e.get_field_id(item_cls, "age", "I"),
                e.get_field_id(item_cls, "despawnRate", "I"),
            ) else {
                drop(g);
                QS_DEAD.store(true, std::sync::atomic::Ordering::Relaxed);
                return -1;
            };
            let Ok(vm) = e.get_java_vm() else {
                drop(g);
                QS_DEAD.store(true, std::sync::atomic::Ordering::Relaxed);
                return -1;
            };
            let n_slots = ((*vt).GetArrayLength)(raw, arena as jni::jobject) as usize;
            let c = std::sync::Arc::new(QsCtx {
                vm,
                arena: arena_g,
                item_cls: item_g,
                fid_tc: f_tc,
                fid_tea: f_tea,
                fid_age: f_age,
                fid_rate: f_rate,
                last_id: std::cell::UnsafeCell::new(vec![0i32; n_slots.max(1)]),
            });
            *g = Some(c.clone());
            c
        }
    };

    // ---- the region reads (server thread, one pass) ----
    let n_words = ((*vt).GetArrayLength)(raw, dq) as usize;
    let words = &mut scratch.words;
    words.resize(n_words, 0);
    e.get_long_array_region(dq, 0, n_words as i32, words);
    // Copy slot metadata only for the occupied span of the bitmap. The
    // arena has space for far more IDs than a typical world currently uses.
    let Some(first_word) = words.iter().position(|&word| word != 0) else {
        let empty = [0; 8];
        ((*vt).SetIntArrayRegion)(raw, out, 0, empty.len() as i32, empty.as_ptr());
        return 0;
    };
    let end_word = words.iter().rposition(|&word| word != 0).unwrap() + 1;
    let slot_start = first_word << 6;
    let n_slots = (end_word - first_word) << 6;
    let rm = &mut scratch.removed;
    rm.resize(n_slots, 0);
    e.get_int_array_region(rm_bit, slot_start as i32, n_slots as i32, rm);
    let ids = &mut scratch.ids;
    ids.resize(n_slots, 0);
    e.get_int_array_region(arena_id, slot_start as i32, n_slots as i32, ids);
    let delta_armed = flags & 1 != 0;
    let rate_armed = flags & 2 != 0;
    let fr = &mut scratch.friction;
    if delta_armed && !quiet_fr.is_null() {
        fr.resize(n_slots, 1.0f32);
        ((*vt).GetFloatArrayRegion)(raw, quiet_fr, slot_start as i32, n_slots as i32, fr.as_mut_ptr());
    } else {
        fr.clear(); // No friction array means a multiplier of 1.0.
    }
    let rep_cap = ((*vt).GetArrayLength)(raw, reports) as usize;
    let words = &mut words[first_word..end_word];

    // ---- the parallel sweep: word chunks on the rayon pool ----
    use rayon::prelude::*;
    const CHUNK_WORDS: usize = 256; // 16384 slots per chunk
    let n_threads = rayon::current_num_threads().max(1);
    let cw = if n_threads <= 1 { words.len() } else { CHUNK_WORDS };
    let chunk_results: Vec<Option<QsChunk>> = words
        .par_chunks_mut(cw)
        .enumerate()
        .map(|(ci, wchunk)| {
            let Some(wenv) = qs_worker_env(ctx.vm) else {
                return None; // the attach failure: the caller vetoes the tick
            };
            let wr = wenv.raw();
            let wvt = *wr;
            let mut acc = QsChunk {
                reports: Vec::new(),
                swept: 0,
                delta: 0,
                despawn: 0,
                belt: 0,
                dead: 0,
                seen: 0,
            };
            for wi in 0..wchunk.len() {
                let mut word = wchunk[wi] as u64;
                if word == 0 {
                    continue;
                }
                let base_slot = (ci * cw + wi) << 6;
                while word != 0 {
                    let b = word.trailing_zeros() as usize;
                    word &= word - 1;
                    let index = base_slot | b;
                    let slot = slot_start + index;
                    acc.seen += 1;
                    if rm[index] == 1 {
                        acc.dead += 1;
                        wchunk[wi] &= !(1i64 << b);
                        continue;
                    }
                    // the identity gate: a fresh occupant (a fresh id) pays
                    // ONE class check; the steady state pays none. The raw
                    // slot writes are chunk-disjoint (the word chunks
                    // partition the slot space) — the Sync license above.
                    let last_ptr = (*ctx.last_id.get()).as_mut_ptr();
                    let fresh = *last_ptr.add(slot) != ids[index];
                    if fresh {
                        *last_ptr.add(slot) = ids[index];
                    }
                    let obj = wenv.get_object_array_element(
                        ctx.arena as jni::jobjectArray,
                        slot as jni::jsize,
                    );
                    let mut inp = QsItemIn {
                        slot,
                        id: ids[index],
                        tc: 0,
                        tea: 0,
                        ag: 0,
                        rate: 0,
                        qf: fr.get(index).copied().unwrap_or(1.0),
                        rm: 0,
                        delta_armed,
                        rate_armed,
                    };
                    let mut live_obj = !obj.is_null();
                    if live_obj && fresh {
                        // not-an-ItemEntity => the dead-skip arm (the
                        // quietPass arm 1 twin). ItemEntity has no loaded
                        // subclass in the server; the IsSameObject compare
                        // against the boot class is the exact check.
                        let oc = wenv.get_object_class(obj);
                        live_obj = wenv.is_same_object(oc, ctx.item_cls);
                        ((*wvt).DeleteLocalRef)(wr, oc as jni::jobject);
                    }
                    if live_obj {
                        inp.tc = wenv.get_int_field(obj, ctx.fid_tc);
                        inp.tea = wenv.get_int_field(obj, ctx.fid_tea);
                        inp.ag = wenv.get_int_field(obj, ctx.fid_age);
                        if rate_armed {
                            inp.rate = wenv.get_int_field(obj, ctx.fid_rate);
                        }
                    }
                    let o = qs_item(inp);
                    if o.dead_skip || !live_obj {
                        // the dead-skip arm: the bit clears, no counters,
                        // no reports.
                        acc.dead += 1;
                        wchunk[wi] &= !(1i64 << b);
                    } else {
                        acc.swept += 1;
                        wenv.set_int_field(obj, ctx.fid_tc, o.tc);
                        wenv.set_int_field(obj, ctx.fid_tea, o.tea);
                        wenv.set_int_field(obj, ctx.fid_age, o.ag);
                        if let Some(report) = sweep_report(slot, &o, flags & 4 != 0) {
                            acc.delta += ((report >> 1) & 1) as u64;
                            acc.despawn += (report & 1) as u64;
                            if acc.reports.len() < rep_cap {
                                acc.reports.push(report);
                            }
                        }
                        if o.belt_clear {
                            acc.belt += 1;
                            wchunk[wi] &= !(1i64 << b);
                        }
                    }
                    ((*wvt).DeleteLocalRef)(wr, obj);
                }
            }
            Some(acc)
        })
        .collect();

    // ---- the fold + the write-backs ----
    let rep_buf = &mut scratch.reports;
    rep_buf.clear();
    let mut swept = 0u64;
    let mut delta = 0u64;
    let mut despawn = 0u64;
    let mut belt = 0u64;
    let mut dead = 0u64;
    let mut seen = 0u64;
    for r in &chunk_results {
        let Some(c) = r else {
            return -1; // a worker attach failure: the caller runs quietPass
        };
        rep_buf.extend_from_slice(&c.reports);
        swept += c.swept;
        delta += c.delta;
        despawn += c.despawn;
        belt += c.belt;
        dead += c.dead;
        seen += c.seen;
    }
    // the belt-and-suspenders cap: the per-chunk pushes already respect
    // rep_cap; the fold truncates defensively (the Java scratch is sized
    // SLOT_CAP — the seen slots per sweep never exceed it).
    if rep_buf.len() > rep_cap {
        rep_buf.truncate(rep_cap);
    }
    if !rep_buf.is_empty() {
        ((*vt).SetIntArrayRegion)(raw, reports, 0, rep_buf.len() as i32, rep_buf.as_ptr());
    }
    // Only removals and periodic belt exits clear bits in the native pass.
    if dead != 0 || belt != 0 {
        ((*vt).SetLongArrayRegion)(raw, dq, first_word as i32, words.len() as i32, words.as_ptr());
    }
    let outv = [
        0i32,
        swept as i32,
        delta as i32,
        despawn as i32,
        belt as i32,
        rep_buf.len() as i32,
        dead as i32,
        seen as i32,
    ];
    ((*vt).SetIntArrayRegion)(raw, out, 0, outv.len() as i32, outv.as_ptr());
    0
}

/// WAVE15.1 (b32): the native quiet sweep — ONE JNI crossing per real
/// server tick at the quietPass position (itemTickFlush entry, the
/// L161a gameTime gate). The Java side arms it with CE_QSWEEP=1 and
/// falls back to quietPass() on any non-zero rc.
#[allow(clippy::too_many_arguments)]
pub extern "system" fn n_quiet_sweep(
    env: *mut jni::JNIEnv,
    _cls: jni::jclass,
    arena: jni::jobjectArray,
    dq: jni::jlongArray,
    quiet_fr: jni::jfloatArray,
    rm_bit: jni::jintArray,
    arena_id: jni::jintArray,
    entity_cls: jni::jclass,
    item_cls: jni::jclass,
    reports: jni::jintArray,
    out: jni::jintArray,
    flags: i32,
) -> i32 {
    // b33 (the flight-102 red light): the site id was 32 — outside the
    // counting allocator's 22-slot ALLOC_SITE table (0..21), so the FIRST
    // allocation inside the sweep entry panicked INSIDE GlobalAlloc::alloc
    // (index OOB), the panic machinery re-entered the allocator, the
    // double-panic aborted the process (signal 6) and the flight-102 ON leg
    // died at boot. 14 is the one free id in the table's range (the census:
    // 0..13,15..21 taken). The allocator itself is panic-proof now (the
    // modulo indexing + the debug_assert in enter(), the b33 core change).
    let _site_guard = centities_core::SiteGuard::enter(14);
    // SAFETY: the JVM passes a live env; every raw JNI call below mirrors
    // the vtable pattern proven in lib.rs / n_prep_impl.
    SWEEP_SCRATCH.with(|cell| {
        let Ok(mut scratch) = cell.try_borrow_mut() else {
            return -1;
        };
        unsafe {
            n_quiet_sweep_impl(
                env, arena, dq, quiet_fr, rm_bit, arena_id, entity_cls,
                item_cls, reports, out, flags, &mut scratch,
            )
        }
    })
}

// ============================================================================
// WAVE15.1 (b42): THE NATIVE TRACKER BATCH — the L174 arena tracker pass's
// quiet bump + the bulk-arm batch (the ttlCachedPath L178 arm) in Rust.
//
// The tracker pass (ChunkMap.newTrackerTick$, the L30/L63b/L174 machinery)
// today pays, per slot per tick on the SERVER THREAD: the arena load, the
// TT_QUIET bitmap test (+ the mirror bump for the quiet cohort), and for
// the non-quiet slots the ttlCachedPath identity/shape reads + the arm
// body (the bulk arm: the SV_DIRTY word test + the mirror bump — ZERO
// entity deref on the word-served path; the SIT arm: the interp steps
// consume + the updateDataBeforeSync virtual — ENTITY-TOUCHING, stays
// Java per the wave15 design).
//
// THE ARCHITECTURE CHANGE (the slice-3 batch): the quiet bumps + the bulk
// arm leave the server thread into the native executor (the b32 sweep
// pattern): ONE JNI crossing per tracker pass, the block walk on the rayon
// pool, the mirror bumps + the word-served sv consumes executed natively
// on the pinned-primitive arrays. Java's arena pass keeps the loop but
// every batched slot reduces to ONE bitmap word test at the loop head —
// the loop-head insertion is the ONLY bytecode growth on the per-slot
// path. The SIT arm and the te chain are UNTOUCHED.
//
// THE EXACTNESS CONTRACT (addendum 75, the identity crux): the natives
// decide the eligibility on the PRIMITIVE arrays alone (TT_QUIET bits +
// TT_FLAT shape words + SV_DIRTY words) — no Object[] hops on the decided
// path. The shape-word invariant licenses it: TT_OK set ⇒ ARENA[sid] IS
// the shape's owning entity (rf[ob+2]==ent implied), because the census
// of the TT_FLAT[2*slot] writers is EXACTLY [the fill stamps (same
// thread, the tracker pass), probeRemove (zeroes the word + the refs,
// same thread), the SIT poison probe (clears the SIT sub-bits, never
// sets TT_OK), the mirror reconcile (writes [lb+1] only, never [lb])] —
// the b27 SITN poison-census precedent. probeRemove's zero closes the
// slot-reuse window BEFORE the fresh fill re-stamps. The SV_DIRTY
// dirty-true slots are LEFT to Java (the existing ttlCachedPath chain
// runs them verbatim — the ServerPlayer decline and the real-field
// semantics stay Java; the natives never touch the field on that path).
//
// THE VETO: rc != 0 → the batched bitmap stays ZERO → the arena pass
// rides the EXACT old shape (the b32 discipline). A boot failure (a
// missing field, a failed global ref) latches TB_DEAD — vetoed forever.
// Kill switch: CE_TBATCH=1 (env, default OFF — Java reads it; the shipped
// default never calls this entry).
// ============================================================================

/// The TT_FLAT shape-word bits (the Java constants, CeHooks 17203-17208
/// and 17048-17049/17265): TT_OK=1, TT_SIT=2, TT_UBS=4, TT_SITAL=8,
/// TT_SITN=16, TT_SITLIVE=32.
const TB_TT_OK: i64 = 1;
const TB_TT_SIT: i64 = 2;
const TB_TT_UBS: i64 = 4;
const TB_TT_SITN: i64 = 16;
const TB_TT_SITLIVE: i64 = 32;

/// The pure per-slot decision — the ONE fn both the native walker and the
/// twin's independent transcription call. The Java chain it mirrors:
///   (a) the TT_QUIET bit → the quiet cohort (the mirror bump + the skip);
///   (b) the bulk arm (ttlCachedPath L178): (sh & (OK|SIT|UBS)) == (OK|UBS)
///       under the mirror mode, then the sv consume — the word-served path
///       (the clear bit = syncVelReadWord's svSkips shape) or the real
///       field (the set bit — the caller resolves it via the oracle).
#[derive(Clone, Copy, PartialEq, Eq, Debug)]
pub enum TbKind {
    /// not batched — the existing Java chain runs the slot verbatim
    None,
    /// the quiet cohort: the mirror bump + the batch bit
    Quiet,
    /// the bulk arm, sv word CLEAR: the mirror bump + the batch bit
    BulkSkip,
    /// the bulk arm, sv word SET: the caller resolves the real field
    /// (false = the self-heal + the bump + the batch bit; true = LEFT to
    /// Java, no effect)
    BulkField,
    /// b44 (wave15.3 phase B): the SIT arm, mirror-verdict-empty (the
    /// shape OK|SIT|SITN without LIVE, the flags bit2 statics gate on).
    /// The batched bit SET but NO mirror bump — the Java tail's declines
    /// (sitObj null, the syncPosition branch live, the sv ServerPlayer
    /// decline) precede the bump in the exact ttlCachedPath chain, and
    /// the vanilla chain's L70 re-capture is gate-guarded, not airtight:
    /// an eager native bump + a decline would fork the mirror. The tail
    /// owns the bump on the success path only.
    Sit,
}

#[inline]
pub fn tb_slot_decide(quiet_bit: bool, sh: i64, sv_bit: bool, flags: u32) -> TbKind {
    // the mirror mode (bit1) gates BOTH arms — the Java quiet bump is
    // mirror-gated in the raw loop (`flb != null && TT_MIRROR`) and the
    // arena pass only runs under quietArm (which implies TT_MIRROR); a
    // cleared bit vetoes the batch entirely (the mirror must never take
    // a write while it does not own the counter).
    if flags & 2 == 0 {
        return TbKind::None;
    }
    if quiet_bit {
        return TbKind::Quiet;
    }
    if (sh & (TB_TT_OK | TB_TT_SIT | TB_TT_UBS)) == (TB_TT_OK | TB_TT_UBS) {
        if flags & 1 == 0 {
            // the sv word scheme is dead: syncVelReadWord would ride the
            // pre-B23 direct-field shape — Java owns the whole arm.
            return TbKind::None;
        }
        if sv_bit {
            return TbKind::BulkField;
        }
        return TbKind::BulkSkip;
    }
    // b44: the SIT arm — the mirror-verdict-empty rows. The census:
    // TT_OK set implies the fill completed and ARENA[sid] is the owner
    // (probeRemove zeroes same-thread, the poison clears the sub-bits
    // never TT_OK, the reconcile writes [lb+1] only); TT_SITN implies
    // the probes own every steps mutator (the b27 census); TT_SITLIVE
    // == (the stamped SITN_ARR[sid] != 0) exactly while TT_SITN stands
    // (the B29 fold). The UBS bit is independent and irrelevant (the
    // fill stamps both freely). The flags bit2 = the SIT statics gate
    // (O_SIT_DELTA/O_SIT_TICKS/O_ENT_SYNC_POS resolved + TT_REF live):
    // without it the Java arm declines EVERY row (18183) — never queue.
    if flags & 4 != 0
        && (sh & (TB_TT_OK | TB_TT_SIT)) == (TB_TT_OK | TB_TT_SIT)
        && (sh & TB_TT_SITN) != 0
        && (sh & TB_TT_SITLIVE) == 0
    {
        return TbKind::Sit;
    }
    TbKind::None
}

/// The dirty-slot resolution — the field value decides: FALSE self-heals
/// the bit (the syncVelReadWord shape) and batches; TRUE leaves the slot
/// to Java (the ServerPlayer decline / the real consume both stay there).
#[inline]
pub fn tb_field_resolve(v: bool) -> bool {
    !v
}

/// The outcome of one 64-slot block.
#[derive(Clone, Copy, Default, Debug)]
pub struct TbBlockOut {
    pub batched_w: u64,
    pub sv_w: u64,
    pub bumps: u32,
    pub quiet: u32,
    pub bulk: u32,
    pub sv_skips: u32,
    pub sv_heal: u32,
    pub sv_left: u32,
    pub sit: u32,
    /// b88: the rows consumed natively (the field written false + the bit
    /// clear + the bump — the exact Java bulk-arm chain). Counted apart
    /// from sv_heal for the twin; the TB_OUT witness folds it into svHeal
    /// (the bit-clear class) and the svLeft counter collapses to the
    /// ServerPlayer cohort.
    pub sv_consume: u32,
    /// b89 (the quiet-map): the per-slot LIVE word — bit set = the Java
    /// pass owes this slot real service (the chain/cached-path/sit flow).
    /// EXACTLY the complement of the batch flag per processed slot: the
    /// paid classes (Quiet/BulkSkip/BulkField-resolved) leave the slot
    /// with a batched bit and Java's only act is the loop-head continue
    /// (no state, no counter — the b42 construction), the unpaid classes
    /// (None/Sit/sv_left) carry every Java-owned effect. A skipped block
    /// whose every populated slot is paid is therefore observationally
    /// identical to today's walk — the summary feeds the walk-source
    /// switch (TB_LIVE_NZ), the per-slot bits stay native-internal.
    pub live_w: u64,
    /// b89: the per-slot SIT word — bit set for Sit-kind rows only. The
    /// summary (TB_SIT_NZ) gates the walk's fl[sid*2] load for batched
    /// slots: a sit-word-zero block holds NO sit rows among the batched
    /// slots, so today's flow (load the shape, test TT_SIT, continue)
    /// reduces to the continue without the 16MB-array load. A batched
    /// slot outside the sit word is by construction non-SIT among the
    /// batched classes (the quiet∧SIT coexistence is excluded by the
    /// standQuietStamp license — the b44 bump-order crux census).
    pub sit_w: u64,
}

/// b88: the slot resolver bundle. The probe returns bit0 = the syncVelocity
/// field value and bit1 = the receiver is a ServerPlayer (only meaningful
/// when the field reads true and the consume arm (flags bit3) is on); the
/// consume closure writes the field false — the exact syncVelClearWord
/// field half (the bit clear rides the returned sv word, the bump rides the
/// span). The closures must be locals of the CALLER's frame (the struct
/// borrows them; the borrow lives through the tb_block call) — the test
/// helper tb_build_b and the worker site show the shape.
pub struct TbOracle<'a> {
    pub probe: &'a dyn Fn(usize) -> i32,
    pub consume: &'a dyn Fn(usize),
}

/// The pure per-block executor — mutates the block's flat span in place
/// (the mirror bumps), returns the batched word + the (possibly healed)
/// sv word + the counters. THE SAME fn the native worker and the twin
/// call. `base` = the block's first slot index (the oracle takes the
/// absolute slot). The block's flat span layout: [2*(base+s') .. 2*(base+s')+1]
/// mapped to span[2*s'] / span[2*s'+1] — the shape word first, the mirror
/// second (the Java layout fl[2*slot] / fl[2*slot+1]).
pub fn tb_block(
    flat_span: &mut [i64],
    quiet_w: u64,
    sv_w: u64,
    base: usize,
    flags: u32,
    oracle: &TbOracle<'_>,
) -> TbBlockOut {
    debug_assert_eq!(flat_span.len(), 128);
    if flags & 2 != 0 && quiet_w == u64::MAX {
        // Quiet takes precedence over every other kind. Each row owes
        // exactly one counter increment, with no velocity field probes.
        for pair in flat_span.chunks_exact_mut(2) {
            pair[1] += 1;
        }
        return TbBlockOut {
            batched_w: u64::MAX,
            sv_w,
            bumps: 64,
            quiet: 64,
            ..TbBlockOut::default()
        };
    }
    let mut out = TbBlockOut::default();
    let mut batched_w = 0u64;
    let mut sv_word = sv_w;
    for s_local in 0..64usize {
        let s = base + s_local;
        let bit = 1u64 << (s_local & 63);
        let sh = flat_span[2 * s_local];
        let kind = tb_slot_decide((quiet_w >> (s_local & 63)) & 1 == 1, sh, (sv_w >> (s_local & 63)) & 1 == 1, flags);
        let batch = match kind {
            TbKind::None => false,
            TbKind::Quiet => {
                out.quiet += 1;
                true
            }
            TbKind::BulkSkip => {
                out.sv_skips += 1;
                out.bulk += 1;
                true
            }
            TbKind::BulkField => {
                // the real-field hop: the JNI walker resolves it via the
                // oracle (the worker's GetBooleanField); the twin drives
                // the same rule with the synthesized field.
                // b88: the TRUE verdict (the consume cohort — the Java arm
                // would run syncVelReadWord TRUE → non-ServerPlayer →
                // syncVelClearWord (field false + the bit clear) + the bump
                // + the batched skip) rides the native batch under the
                // flags bit3 license: the field write precedes the bit
                // clear precedes the bump (the Java order verbatim), the
                // ServerPlayer verdict comes from the probe's bit1 (the
                // IsAssignableFrom class check — a subclass declines
                // exactly), and a non-ServerPlayer row batches. Without
                // the bit3 (or for a ServerPlayer row) the slot stays
                // sv_left — the exact pre-b88 shape.
                let p = (oracle.probe)(s);
                if tb_field_resolve(p & 1 == 1) {
                    out.sv_heal += 1;
                    out.bulk += 1;
                    sv_word &= !bit;
                    true
                } else if flags & 8 != 0 && (p & 2) == 0 {
                    // the consume write only — the bit clear rides the sv
                    // word, the bump + the batched bit ride the shared tail
                    // below (the heal branch's shape: batch=true bumps once)
                    (oracle.consume)(s);
                    out.sv_consume += 1;
                    out.bulk += 1;
                    sv_word &= !bit;
                    true
                } else {
                    out.sv_left += 1;
                    false
                }
            }
            TbKind::Sit => {
                // b44: the batched bit WITHOUT the bump — the Java tail's
                // declines precede the bump in the exact chain (the
                // bump-order crux); the span stays untouched.
                out.sit += 1;
                out.sit_w |= bit;
                batched_w |= bit;
                false
            }
        };
        if batch {
            flat_span[2 * s_local + 1] += 1;
            batched_w |= bit;
            out.bumps += 1;
        }
    }
    // SIT rows are marked batched, but still owe Java their tail.
    out.live_w = !batched_w | out.sit_w;
    out.batched_w = batched_w;
    out.sv_w = sv_word;
    out
}

/// The pure whole-array composition — the twin's production side: walks
/// the ARENA_NZ summary exactly like the L174 pass and the native walker
/// (nz bit → the 64-slot block → tb_block), producing the full batched
/// bitmap + the final sv words + the counters + the b89 summaries
/// (the live/sit block maps — the walk-source switch + the fl-load gate).
/// The slot bound: the block must fit BOTH the flat array (2 slots' words)
/// and the bitmap words. A block the bound SKIPS is conservatively
/// live+sit in the summaries (the exact old-shape walk — the b89 fold's
/// skip rule, mirrored from the JNI walker).
pub fn tb_build(
    tt_quiet: &[u64],
    tt_flat: &[i64],
    sv_dirty: &[u64],
    arena_nz: &[u64],
    flags: u32,
    oracle: &TbOracle<'_>,
) -> (
    Vec<u64>,
    Vec<u64>,
    Vec<i64>,
    TbBlockOut,
    Vec<u64>,
    Vec<u64>,
    Vec<u64>,
    Vec<u32>,
) {
    let n_slots = (tt_quiet.len() << 6).min(sv_dirty.len() << 6).min(tt_flat.len() / 2);
    let mut batched = vec![0u64; tt_quiet.len()];
    let mut sv_out = sv_dirty.to_vec();
    let mut flat_out = tt_flat.to_vec();
    let mut live = vec![0u64; tt_quiet.len()];
    let mut live_nz = vec![0u64; arena_nz.len()];
    let mut sit_nz = vec![0u64; arena_nz.len()];
    let mut total = TbBlockOut::default();
    for (wi, &w0) in arena_nz.iter().enumerate() {
        let mut w = w0;
        while w != 0 {
            let b = w.trailing_zeros() as usize;
            w &= w - 1;
            let word_idx = (wi << 6) | b;
            let base = word_idx << 6;
            if base + 64 > n_slots {
                // the bound skip: the natives never touched this block —
                // Java must walk it (the exact old shape): conservative
                // live+sit.
                live_nz[wi] |= 1u64 << (word_idx & 63);
                sit_nz[wi] |= 1u64 << (word_idx & 63);
                continue;
            }
            let mut span = [0i64; 128];
            span.copy_from_slice(&flat_out[2 * base..2 * base + 128]);
            let r = tb_block(
                &mut span,
                *tt_quiet.get(word_idx).unwrap_or(&0),
                sv_out.get(word_idx).copied().unwrap_or(0),
                base,
                flags,
                oracle,
            );
            if r.bumps > 0 {
                flat_out[2 * base..2 * base + 128].copy_from_slice(&span);
            }
            batched[word_idx] |= r.batched_w;
            live[word_idx] |= r.live_w;
            if r.sv_w != sv_out.get(word_idx).copied().unwrap_or(0) {
                sv_out[word_idx] = r.sv_w;
            }
            if r.live_w != 0 {
                live_nz[wi] |= 1u64 << (word_idx & 63);
            }
            if r.sit_w != 0 {
                sit_nz[wi] |= 1u64 << (word_idx & 63);
            }
            total.bumps += r.bumps;
            total.quiet += r.quiet;
            total.bulk += r.bulk;
            total.sv_skips += r.sv_skips;
            total.sv_heal += r.sv_heal;
            total.sv_left += r.sv_left;
            total.sit += r.sit;
            total.sv_consume += r.sv_consume;
        }
    }
    // b89b: the compact live-slot list — the block summaries' slot-level
    // truth (the set bits of the live words, block order, slot order
    // within a block; the bound-skipped blocks contribute ALL 64 slots —
    // the exact old-shape walk rides them verbatim). Any order is
    // observationally identical: the tracker pass's per-slot effects are
    // slot-independent (the slot-order license the arena pass has ridden
    // since b32), the list is the ITERATION source only.
    let mut live_slots: Vec<u32> = Vec::new();
    for (wi, &w0) in arena_nz.iter().enumerate() {
        let mut w = w0;
        while w != 0 {
            let b = w.trailing_zeros() as usize;
            w &= w - 1;
            let word_idx = (wi << 6) | b;
            let base = word_idx << 6;
            if base + 64 > n_slots {
                for sl in base..base + 64 {
                    live_slots.push(sl as u32);
                }
                continue;
            }
            let mut lw = live[word_idx];
            while lw != 0 {
                let lb = lw.trailing_zeros() as usize;
                lw &= lw - 1;
                live_slots.push((base + lb) as u32);
            }
        }
    }
    (batched, sv_out, flat_out, total, live, live_nz, sit_nz, live_slots)
}

// ---- the JNI side ----

struct TbCtx {
    vm: *mut jni::JavaVM,
    arena: jni::jobject,    // the global ref of ARENA (static final — stable)
    fid_sv: jni::jfieldID,  // Entity.syncVelocity "Z" (public, javap 26.3)
    // b88: the boot-pinned ServerPlayer class (the consume arm's decline
    // probe). None = the probe failed at boot — the arm degrades to the
    // exact pre-b88 sv_left shape (the class check is the ONLY new
    // decline source; a None rides sv_left for every TRUE row).
    cls_sp: Option<jni::jobject>,
    // b91: the serve-mirror field ids — Entity.position "Lnet/minecraft/
    // world/phys/Vec3;" + Vec3.x/z "D" (public final, javap-pinned by the
    // b83 license: the setPosRaw early-out keeps the OLD Vec3 only on a
    // same-value write; any move REPLACES the object). A resolution
    // failure is NOT fatal — mir_ok=false degrades the batch to the exact
    // pre-b91 shape (the fresh bitmap rides zero, Java never serves the
    // mirror, the belt witness is smServe=0 with the live reads counted).
    fid_pos: jni::jfieldID,
    fid_vx: jni::jfieldID,
    fid_vz: jni::jfieldID,
    mir_ok: bool,
    // b91: the serve-mirror tables ride CeHooks' own statics — the natives
    // fetch them through the DECLARING CLASS (the _cls param, boot-pinned
    // as a global ref) instead of extra wire params (the JNI-WIRE GUARD
    // stays byte-identical, the registration untouched). A static fetch
    // per worker per pass (3 calls) — the tables are assigned once at the
    // tracker-table init and never reassigned.
    cls_ce: jni::jobject,
    fid_sm_mx: jni::jfieldID,
    fid_sm_mz: jni::jfieldID,
    fid_sm_fresh: jni::jfieldID,
    sm_fids_ok: bool,
}
unsafe impl Send for TbCtx {}
unsafe impl Sync for TbCtx {}

// A local JNI reference belongs to its originating thread. Share only
// the global reference, for the duration of the disjoint region walk.
struct TbArrays {
    tt_flat: jni::jlongArray,
}
unsafe impl Sync for TbArrays {}

static TB_CTX: std::sync::Mutex<Option<std::sync::Arc<TbCtx>>> =
    std::sync::Mutex::new(None);
/// The permanent veto latch (the QS_DEAD precedent): a failed boot init
/// retires the batch for the process — Java's arena pass rides the exact
/// old shape from then on.
static TB_DEAD: std::sync::atomic::AtomicBool = std::sync::atomic::AtomicBool::new(false);

#[allow(clippy::too_many_arguments)]
unsafe fn n_tracker_batch_impl(
    env: *mut jni::JNIEnv,
    cls: jni::jclass,
    tt_quiet: jni::jlongArray,
    tt_flat: jni::jlongArray,
    sv_dirty: jni::jlongArray,
    arena_nz: jni::jlongArray,
    arena: jni::jobjectArray,
    entity_cls: jni::jclass,
    out: jni::jintArray,
    batched: jni::jlongArray,
    live_list: jni::jintArray,
    flags: i32,
) -> i32 {
    if TB_DEAD.load(std::sync::atomic::Ordering::Relaxed) {
        return -1;
    }
    if tt_quiet.is_null() || tt_flat.is_null() || sv_dirty.is_null()
        || arena_nz.is_null() || arena.is_null() || entity_cls.is_null()
        || out.is_null() || batched.is_null()
        // b89b: the live-slot list is part of the contract — a null array
        // is a boot-time inconsistency, the old shape rides (rc != 0).
        || live_list.is_null()
    {
        return -1;
    }
    let e = JniEnv::from_raw(env);
    let raw = e.raw();
    let vt = *raw;

    // ---- the context: boot-once (the arena global ref + the field id) ----
    let ctx = {
        let mut g = match TB_CTX.lock() {
            Ok(g) => g,
            Err(_) => return -1,
        };
        if let Some(c) = g.as_ref() {
            // the ARENA is a static final array — the IsSameObject check is
            // the one-hop sanity gate per call (the QS precedent).
            if !e.is_same_object(c.arena, arena as jni::jobject) {
                drop(g);
                TB_DEAD.store(true, std::sync::atomic::Ordering::Relaxed);
                return -1;
            }
            c.clone()
        } else {
            let ent_g = e.new_global_ref(entity_cls as jni::jobject);
            let arena_g = e.new_global_ref(arena as jni::jobject);
            if ent_g.is_null() || arena_g.is_null() {
                drop(g);
                TB_DEAD.store(true, std::sync::atomic::Ordering::Relaxed);
                return -1;
            }
            let Some(fid_sv) = e.get_field_id(entity_cls, "syncVelocity", "Z") else {
                drop(g);
                TB_DEAD.store(true, std::sync::atomic::Ordering::Relaxed);
                return -1;
            };
            let Ok(vm) = e.get_java_vm() else {
                drop(g);
                TB_DEAD.store(true, std::sync::atomic::Ordering::Relaxed);
                return -1;
            };
            // b88: the ServerPlayer class probe — a failure is NOT fatal
            // (the consume arm degrades to sv_left; the pre-b88 semantics
            // never depended on the class). The boot env is the server
            // thread inside the woven hook — the same context the fid_sv
            // GetFieldID rides.
            let cls_sp = match e.find_class("net/minecraft/server/level/ServerPlayer") {
                Some(c) => {
                    let gc = e.new_global_ref(c as jni::jobject);
                    if gc.is_null() { None } else { Some(gc) }
                }
                None => None,
            };
            // b91: the serve-mirror field ids — a failure is NOT fatal
            // (mir_ok=false keeps the batch alive, the mirror inert; the
            // field names ride the Mojang-mapped runtime the Java side
            // already reads via offOf(Entity.class, "position") and the
            // O_V3_X/O_V3_Z offsets — the same fields, the JNI names).
            let (fid_pos, fid_vx, fid_vz, mir_ok) = {
                let mut ok = false;
                let mut fp: jni::jfieldID = std::ptr::null_mut();
                let mut fx: jni::jfieldID = std::ptr::null_mut();
                let mut fz: jni::jfieldID = std::ptr::null_mut();
                if let Some(p) = e.get_field_id(entity_cls, "position", "Lnet/minecraft/world/phys/Vec3;") {
                    if let Some(v3) = e.find_class("net/minecraft/world/phys/Vec3") {
                        if let (Some(x), Some(z)) = (
                            e.get_field_id(v3, "x", "D"),
                            e.get_field_id(v3, "z", "D"),
                        ) {
                            fp = p; fx = x; fz = z; ok = true;
                        }
                    }
                }
                (fp, fx, fz, ok)
            };
            // b91: the CeHooks declaring class pinned as a global ref + the
            // SM_* static field ids ("[D"/"[D"/"[J"). A failure is NOT
            // fatal (sm_fids_ok=false keeps the batch alive, the mirror
            // inert — the belt witness smServe stays 0).
            let cls_g = e.new_global_ref(cls as jni::jobject);
            let (fid_sm_mx, fid_sm_mz, fid_sm_fresh, sm_fids_ok) = {
                let mut ok = false;
                let mut fm: jni::jfieldID = std::ptr::null_mut();
                let mut fz2: jni::jfieldID = std::ptr::null_mut();
                let mut ff: jni::jfieldID = std::ptr::null_mut();
                if !cls_g.is_null() {
                    if let (Some(a), Some(b), Some(c)) = (
                        e.get_static_field_id(cls, "SM_MX", "[D"),
                        e.get_static_field_id(cls, "SM_MZ", "[D"),
                        e.get_static_field_id(cls, "SM_FRESH", "[J"),
                    ) {
                        fm = a; fz2 = b; ff = c; ok = true;
                    }
                }
                (fm, fz2, ff, ok)
            };
            let c = std::sync::Arc::new(TbCtx { vm, arena: arena_g, fid_sv, cls_sp, fid_pos, fid_vx, fid_vz, mir_ok, cls_ce: cls_g, fid_sm_mx, fid_sm_mz, fid_sm_fresh, sm_fids_ok });
            *g = Some(c.clone());
            c
        }
    };

    // ---- the whole-array reads (the bitmaps: 128KB each — one region
    //      call each; the flat array is 16MB and is NEVER whole-copied —
    //      the workers ride per-block regions) ----
    let n_qw = ((*vt).GetArrayLength)(raw, tt_quiet as jni::jobject) as usize;
    let n_sw = ((*vt).GetArrayLength)(raw, sv_dirty as jni::jobject) as usize;
    let n_nzw = ((*vt).GetArrayLength)(raw, arena_nz as jni::jobject) as usize;
    let n_fw = ((*vt).GetArrayLength)(raw, tt_flat as jni::jobject) as usize;
    let mut quiet = vec![0u64; n_qw];
    e.get_long_array_region(tt_quiet, 0, n_qw as i32, unsafe {
        std::slice::from_raw_parts_mut(quiet.as_mut_ptr() as *mut jni::jlong, n_qw)
    });
    let mut sv = vec![0u64; n_sw];
    e.get_long_array_region(sv_dirty, 0, n_sw as i32, unsafe {
        std::slice::from_raw_parts_mut(sv.as_mut_ptr() as *mut jni::jlong, n_sw)
    });
    let mut nz = vec![0u64; n_nzw];
    e.get_long_array_region(arena_nz, 0, n_nzw as i32, unsafe {
        std::slice::from_raw_parts_mut(nz.as_mut_ptr() as *mut jni::jlong, n_nzw)
    });
    let batched_len = ((*vt).GetArrayLength)(raw, batched as jni::jobject) as usize;
    let mut batched_local = vec![0u64; batched_len];
    let mut sv_changed = false;
    // b91: the serve-mirror arm — flags bit4 (the Java arm) + the boot
    // field ids resolved + the SM_FRESH static present. The tables ride
    // CeHooks' own statics (fetched through the declaring class — the
    // JNI-WIRE GUARD stays byte-identical). Any miss leaves the mirror
    // inert (the fresh bitmap zero, the live reads serve — the exact
    // pre-b91 shape, the belt witness smServe stays 0).
    let mut sm_fresh_ref: jni::jobject = std::ptr::null_mut();
    let mut sm_fresh_len: usize = 0;
    let mut mir_arm = false;
    if flags & 16 != 0 && ctx.mir_ok && ctx.sm_fids_ok {
        let f = ((*vt).GetStaticObjectField)(raw, cls, ctx.fid_sm_fresh);
        if !f.is_null() {
            sm_fresh_len = ((*vt).GetArrayLength)(raw, f as jni::jlongArray) as usize;
            if sm_fresh_len > 0 {
                sm_fresh_ref = f;
                mir_arm = true;
            }
        }
    }
    let mut fresh_local: Vec<u64> = if mir_arm {
        vec![0u64; sm_fresh_len]
    } else {
        Vec::new()
    };
    let flat_global = e.new_global_ref(tt_flat as jni::jobject);
    if flat_global.is_null() {
        return -1;
    }
    let arrays = TbArrays { tt_flat: flat_global as jni::jlongArray };
    let arrays_ref: &TbArrays = &arrays;

    // ---- the parallel block walk (the rayon pool, the b32 chunking) ----
    use rayon::prelude::*;
    // one chunk = 64 nz words = up to 64 blocks = 4096 slots
    const CHUNK_NZ: usize = 64;
    let n_threads = rayon::current_num_threads().max(1);
    let cn = if n_threads <= 1 { n_nzw } else { CHUNK_NZ };
    struct TbChunk {
        quiet: u32,
        bulk: u32,
        sv_skips: u32,
        sv_heal: u32,
        sv_left: u32,
        sit: u32,
        sv_consume: u32,
        batched: Vec<(usize, u64)>, // (word idx, word) — the touched words
        sv: Vec<(usize, u64)>,      // the healed words
        // b89b: the per-block live words (the slot list's source) + the
        // FORCED blocks (the bound-skips — the natives never decided them,
        // Java must walk: the whole block rides the list, the exact
        // old-shape verbatim flow).
        live: Vec<(usize, u64)>,
        forced: Vec<usize>,
        // b91: the per-block FRESH words — the successfully-captured
        // subset of the live word (the mirror's same-pass validity; the
        // fold ORs them into the wholesale write-back).
        fresh: Vec<(usize, u64)>,
    }
    let chunk_results: Vec<Option<TbChunk>> = nz
        .par_chunks(cn)
        .enumerate()
        .map(|(ci, nzw)| {
            let Some(wenv) = qs_worker_env(ctx.vm) else {
                return None; // the attach failure: the caller vetoes the tick
            };
            let wr = wenv.raw();
            let wvt = *wr;
            let mut acc = TbChunk {
                quiet: 0, bulk: 0, sv_skips: 0, sv_heal: 0, sv_left: 0,
                sit: 0, sv_consume: 0, batched: Vec::new(), sv: Vec::new(),
                live: Vec::new(), forced: Vec::new(), fresh: Vec::new(),
            };
            // the per-worker field-read closures: the probe the pure block
            // fn drives — GetObjectArrayElement + GetBooleanField on the
            // ARENA's entity (the dirty slots only: ~0.1-0.9% of candidates);
            // b88: bit1 = the ServerPlayer verdict (the IsAssignableFrom
            // class probe against the boot-pinned class, gated on the flags
            // bit3 — dead arm, zero extra env calls), and the consume write
            // (the field := false, the exact syncVelClearWord field half).
            let consume_arm = flags & 8 != 0;
            let ctx_p = ctx.clone();
            let probe_field = move |s: usize| -> i32 {
                let obj = ((*wvt).GetObjectArrayElement)(wr, ctx_p.arena as jni::jobjectArray, s as jni::jsize);
                if obj.is_null() {
                    return 0;
                }
                let v = ((*wvt).GetBooleanField)(wr, obj, ctx_p.fid_sv) != 0;
                let mut code = v as i32;
                if v && consume_arm {
                    if let Some(sp) = ctx_p.cls_sp {
                        let cls = ((*wvt).GetObjectClass)(wr, obj);
                        if ((*wvt).IsAssignableFrom)(wr, cls, sp as jni::jclass) != 0 {
                            code |= 2;
                        }
                        ((*wvt).DeleteLocalRef)(wr, cls);
                    }
                }
                ((*wvt).DeleteLocalRef)(wr, obj);
                code
            };
            let ctx_w = ctx.clone();
            let consume_write = move |s: usize| {
                let obj = ((*wvt).GetObjectArrayElement)(wr, ctx_w.arena as jni::jobjectArray, s as jni::jsize);
                if !obj.is_null() {
                    ((*wvt).SetBooleanField)(wr, obj, ctx_w.fid_sv, 0);
                    ((*wvt).DeleteLocalRef)(wr, obj);
                }
            };
            // One summary word covers 4096 slots. A full valid word can
            // cross JNI as a single region. Keep sparse words block-local.
            const BLOCK_LONGS: usize = 128;
            const PAGE_LONGS: usize = 64 * BLOCK_LONGS;
            let block_limit = (n_fw / BLOCK_LONGS).min(n_qw).min(n_sw).min(batched_len);
            let mut page = Vec::<i64>::new();
            for wi in 0..nzw.len() {
                let mut w = nzw[wi];
                if w == 0 {
                    continue;
                }
                let first_block = (ci * cn + wi) << 6;
                let dense = w == u64::MAX && first_block + 64 <= block_limit;
                let mut page_dirty = false;
                if dense {
                    page.resize(PAGE_LONGS, 0);
                    ((*wvt).GetLongArrayRegion)(wr, arrays_ref.tt_flat,
                        (first_block * BLOCK_LONGS) as jni::jsize,
                        PAGE_LONGS as jni::jsize, page.as_mut_ptr());
                }
                while w != 0 {
                    let b = w.trailing_zeros() as usize;
                    w &= w - 1;
                    let word_idx = ((ci * cn + wi) << 6) | b;
                    let base = word_idx << 6;
                    if base + 64 > (n_fw >> 1) || word_idx >= n_qw || word_idx >= n_sw
                        || word_idx >= batched_len
                    {
                        // b89: the natives never decided this block — the
                        // Java pass must walk it in the exact old shape:
                        // conservative live+sit (the tb_build skip rule).
                        acc.forced.push(word_idx);
                        continue;
                    }
                    let mut block = [0i64; BLOCK_LONGS];
                    let span = if dense {
                        &mut page[b * BLOCK_LONGS..(b + 1) * BLOCK_LONGS]
                    } else {
                        ((*wvt).GetLongArrayRegion)(wr, arrays_ref.tt_flat,
                            (2 * base) as jni::jsize, BLOCK_LONGS as jni::jsize, block.as_mut_ptr());
                        &mut block[..]
                    };
                    let sv_w0 = sv[word_idx];
                    let or = TbOracle {
                        probe: &probe_field,
                        consume: &consume_write,
                    };
                    let r = tb_block(
                        span,
                        quiet[word_idx],
                        sv_w0,
                        base,
                        flags as u32,
                        &or,
                    );
                    if r.bumps != 0 {
                        if dense {
                            page_dirty = true;
                        } else {
                            ((*wvt).SetLongArrayRegion)(wr, arrays_ref.tt_flat,
                                (2 * base) as jni::jsize, BLOCK_LONGS as jni::jsize, span.as_ptr());
                        }
                    }
                    if r.batched_w != 0 {
                        acc.batched.push((word_idx, r.batched_w));
                    }
                    if r.sv_w != sv_w0 {
                        acc.sv.push((word_idx, r.sv_w));
                    }
                    // b89b: the slot list's source — the block's live
                    // word rides the chunk acc (the fold expands the set
                    // bits into the slots).
                    if r.live_w != 0 {
                        acc.live.push((word_idx, r.live_w));
                        // b91: the serve-mirror fill — the decided live
                        // slots' x/z ride the worker (the same-pass
                        // capture; the Java chain reads the mirror
                        // instead of the per-call Vec3 chase). A failed
                        // read (null slot / null position — a mid-churn
                        // slot) leaves the slot's fresh bit unset: the
                        // Java chain rides the exact live shape for it.
                        // The whole 64-slot block region is written (the
                        // untouched slots carry zeros — the fresh bits
                        // gate every read, they are never served).
                        if mir_arm {
                            // the worker fetches the mirror statics through
                            // the boot-pinned declaring class (the tables
                            // are assigned once at init, never reassigned —
                            // every thread reads the same refs). The block
                            // range guard rides the fetched length.
                            let mx_w = ((*wvt).GetStaticObjectField)(
                                wr, ctx.cls_ce, ctx.fid_sm_mx,
                            );
                            let mz_w = ((*wvt).GetStaticObjectField)(
                                wr, ctx.cls_ce, ctx.fid_sm_mz,
                            );
                            if !mx_w.is_null() && !mz_w.is_null() {
                            let sm_mx_len = ((*wvt).GetArrayLength)(
                                wr, mx_w as jni::jdoubleArray,
                            ) as usize;
                            if base + 64 <= sm_mx_len {
                            let mut lw = r.live_w;
                            let mut xi = [0f64; 64];
                            let mut zi = [0f64; 64];
                            let mut fw = 0u64;
                            while lw != 0 {
                                let b = lw.trailing_zeros() as usize;
                                lw &= lw - 1;
                                let obj = ((*wvt).GetObjectArrayElement)(
                                    wr, ctx.arena as jni::jobjectArray,
                                    (base + b) as jni::jsize,
                                );
                                if obj.is_null() {
                                    continue;
                                }
                                let pos = ((*wvt).GetObjectField)(
                                    wr, obj, ctx.fid_pos,
                                );
                                if pos.is_null() {
                                    ((*wvt).DeleteLocalRef)(wr, obj);
                                    continue;
                                }
                                xi[b] = ((*wvt).GetDoubleField)(wr, pos, ctx.fid_vx);
                                zi[b] = ((*wvt).GetDoubleField)(wr, pos, ctx.fid_vz);
                                ((*wvt).DeleteLocalRef)(wr, pos);
                                ((*wvt).DeleteLocalRef)(wr, obj);
                                fw |= 1u64 << b;
                            }
                            if fw != 0 {
                                ((*wvt).SetDoubleArrayRegion)(
                                    wr, mx_w as jni::jdoubleArray, base as jni::jsize,
                                    64, xi.as_ptr(),
                                );
                                ((*wvt).SetDoubleArrayRegion)(
                                    wr, mz_w as jni::jdoubleArray, base as jni::jsize,
                                    64, zi.as_ptr(),
                                );
                                acc.fresh.push((word_idx, fw));
                            }
                            }
                            }
                        }
                    }
                    acc.quiet += r.quiet;
                    acc.bulk += r.bulk;
                    acc.sv_skips += r.sv_skips;
                    acc.sv_heal += r.sv_heal;
                    acc.sv_left += r.sv_left;
                    acc.sit += r.sit;
                    acc.sv_consume += r.sv_consume;
                }
                if page_dirty {
                    ((*wvt).SetLongArrayRegion)(wr, arrays_ref.tt_flat,
                        (first_block * BLOCK_LONGS) as jni::jsize,
                        PAGE_LONGS as jni::jsize, page.as_ptr());
                }
            }
            Some(acc)
        })
        .collect();
    ((*vt).DeleteGlobalRef)(raw, flat_global);

    // ---- the fold + the write-backs ----
    let (mut quiet_n, mut bulk_n, mut sv_skips, mut sv_heal, mut sv_left, mut sit_n) =
        (0u64, 0u64, 0u64, 0u64, 0u64, 0u64);
    // b91: the serve-mirror capture witness (the TB_OUT[9] slot count).
    let mut fresh_w: u64 = 0;
    // b89b: the compact live-slot list — built in the fold (the chunks
    // arrive in nz order; the slot order inside the list is the block
    // order, the set-bit order within a block; any order is
    // observationally identical — the tracker pass's per-slot effects
    // are slot-independent, the slot-order license the arena pass has
    // ridden since b32). ONE SetIntArrayRegion(0..count) write-back; a
    // vetoed call returns before ANY write — the stale list is never
    // read (tbLive=false gates it, the same discipline the b89 summaries
    // rode). The bound-skipped blocks contribute ALL 64 slots (the exact
    // old-shape walk rides them verbatim — the b89a forced rule).
    let mut live_slots: Vec<i32> = Vec::new();
    for r in &chunk_results {
        let Some(c) = r else {
            return -1; // a worker attach failure: the caller rides the old shape
        };
        quiet_n += c.quiet as u64;
        bulk_n += c.bulk as u64;
        sv_skips += c.sv_skips as u64;
        // b88: the consumed rows fold into the svHeal witness (the same
        // bit-clear class) — the svLeft counter collapses to the
        // ServerPlayer cohort and is the flight's b88 read.
        sv_heal += (c.sv_heal + c.sv_consume) as u64;
        sv_left += c.sv_left as u64;
        sit_n += c.sit as u64;
        for (wi, w) in &c.batched {
            batched_local[*wi] |= *w;
        }
        for (wi, w) in &c.sv {
            sv[*wi] = *w;
            sv_changed = true;
        }
        // b89b: the live-slot list. The decided blocks contribute their
        // live words' set bits; the bound-skipped blocks contribute ALL
        // 64 slots (the exact old-shape walk — the b89a forced rule).
        for (wi, w) in &c.live {
            let mut lw = *w;
            while lw != 0 {
                let lb = lw.trailing_zeros() as usize;
                lw &= lw - 1;
                live_slots.push(((*wi << 6) | lb) as i32);
            }
        }
        for wi in &c.forced {
            for sl in (*wi << 6)..((*wi << 6) + 64) {
                live_slots.push(sl as i32);
            }
        }
        // b91: the fresh words — the successfully-captured subset of the
        // live word; the fold ORs them into the wholesale write-back and
        // counts the served slots for the TB_OUT[9] witness.
        for (wi, w) in &c.fresh {
            fresh_w += w.count_ones() as u64;
            fresh_local[*wi] |= *w;
        }
    }
    let queued = quiet_n + bulk_n;
    ((*vt).SetLongArrayRegion)(raw, batched as jni::jlongArray, 0, batched_local.len() as jni::jsize, batched_local.as_ptr() as *const jni::jlong);
    // b91: the fresh bitmap — ONE wholesale write-back (zeros where the
    // mirror did not capture; the Java serve gates on the per-slot bit,
    // so a stale bit from a previous pass can never survive this call).
    if mir_arm && !sm_fresh_ref.is_null() {
        ((*vt).SetLongArrayRegion)(raw, sm_fresh_ref as jni::jlongArray, 0, fresh_local.len() as jni::jsize, fresh_local.as_ptr() as *const jni::jlong);
    }
    // b89b: the live-slot list rides with the batched bitmap (ONE region
    // write 0..count; the tail beyond count is untouched — Java reads
    // exactly TB_OUT[8] entries, only when the rc == 0 armed shape holds).
    let live_count = live_slots.len();
    if live_count > 0 {
        ((*vt).SetIntArrayRegion)(raw, live_list as jni::jintArray, 0, live_count as jni::jsize, live_slots.as_ptr() as *const jni::jint);
    }
    if sv_changed {
        ((*vt).SetLongArrayRegion)(raw, sv_dirty as jni::jlongArray, 0, sv.len() as jni::jsize, sv.as_ptr() as *const jni::jlong);
    }
    // b89b: TB_OUT[8] = the live-slot list count (the Java walk's bound).
    // b91: TB_OUT[9] = the serve-mirror capture count (the slots whose
    // x/z the workers wrote THIS pass; the Java belt carries it as the
    // smW witness — a zero with the arm on names a dead capture).
    let outv = [
        0i32,
        queued as i32,
        quiet_n as i32,
        bulk_n as i32,
        sv_skips as i32,
        sv_heal as i32,
        sv_left as i32,
        sit_n as i32,
        live_count as i32,
        fresh_w as i32,
    ];
    ((*vt).SetIntArrayRegion)(raw, out, 0, outv.len() as i32, outv.as_ptr());
    0
}

/// b42: the native tracker batch — the L174 pass's quiet bump + the bulk
/// arm on the rayon pool. Java arms it with CE_TBATCH=1 and rides the
/// exact old shape on any non-zero rc (the batched bitmap stays zero).
/// b89b: the compact live-slot list rides along — ONE region write of
/// TB_OUT[8] entries, read by Java only under the rc == 0 armed shape.
#[allow(clippy::too_many_arguments)]
pub extern "system" fn n_tracker_batch(
    env: *mut jni::JNIEnv,
    cls: jni::jclass,
    tt_quiet: jni::jlongArray,
    tt_flat: jni::jlongArray,
    sv_dirty: jni::jlongArray,
    arena_nz: jni::jlongArray,
    arena: jni::jobjectArray,
    entity_cls: jni::jclass,
    out: jni::jintArray,
    batched: jni::jlongArray,
    live_list: jni::jintArray,
    flags: i32,
) -> i32 {
    // s22 — the b42 row (the ALLOC_SITE table grew 22->23 in the SAME
    // commit, both sides: the Java allocLine reader reads s0..s22 now).
    // The flight-102 lesson stands: the id MUST be inside the table's
    // range — the debug_assert in enter() fires loudly otherwise, and the
    // allocator indexes modulo the table length in release regardless.
    let _site_guard = centities_core::SiteGuard::enter(22);
    // SAFETY: the JVM passes a live env; every raw JNI call below mirrors
    // the vtable pattern proven in lib.rs / n_prep_impl / n_quiet_sweep_impl.
    unsafe { n_tracker_batch_impl(env, cls, tt_quiet, tt_flat, sv_dirty, arena_nz, arena, entity_cls, out, batched, live_list, flags) }
}

#[cfg(test)]
mod parse_tests {
    use super::*;

    /// Java writes shapeOv=16 + complex=0 + zero cuboids for zero-collision
    /// context-dependent shapes (plants, torches). The section must NOT be
    /// poisoned as complex (the b66f61b-era parser aborted ~50% of the bench
    /// exactly this way); the entry carries no colliders.
    #[test]
    fn plant_shape_override_is_not_section_complex() {
        let mut d = vec![0.0; 24 * 2];
        d[24 + 23] = 16.0; // shape_override only, NO complex bit
        let b = vec![0i32; 4096];
        let s = parse_section(&d, &b);
        assert!(
            !s.complex,
            "shapeOv with 0 cuboids must not poison the section"
        );
        assert!(!s.entries[1].colliders.is_empty() == false);
        assert!(s.entries[1].colliders.is_empty());
        assert!(!s.entries[1].fall_on_special);
        assert!(!s.entries[1].step_on_special);
    }

    /// A genuine complex entry (fence/chest/snow-layer class: shapeOv AND
    /// boxes, or >3 cuboids) carries complex=32 from the provider and must
    /// route the section vanilla.
    #[test]
    fn complex_bit_routes_section_vanilla() {
        let mut d = vec![0.0; 24 * 2];
        d[24 + 23] = 32.0;
        let b = vec![0i32; 4096];
        assert!(parse_section(&d, &b).complex);
        // shapeOv + complex together (Java sets both for boxed shape overrides)
        let mut d2 = vec![0.0; 24 * 2];
        d2[24 + 23] = 48.0;
        let s2 = parse_section(&d2, &b);
        assert!(s2.complex);
        assert!(
            s2.entries[1].colliders.is_empty(),
            "no cuboids may parse for complex entries"
        );
    }

    /// A plain full-cube block (no shape override, no special bits) parses
    /// its single collider and leaves the section natively tickable.
    #[test]
    fn plain_block_keeps_single_collider() {
        let mut d = vec![0.0; 24 * 2];
        let o = 24;
        d[o] = 1.0; // 1 cuboid
        d[o + 1] = 0.0;
        d[o + 2] = 0.0;
        d[o + 3] = 0.0;
        d[o + 4] = 1.0;
        d[o + 5] = 1.0;
        d[o + 6] = 1.0;
        d[o + 19] = 0.6; // friction
        d[o + 20] = 1.0; // speed
        let b = vec![0i32; 4096];
        let s = parse_section(&d, &b);
        assert!(!s.complex);
        assert_eq!(s.entries[1].colliders.len(), 1);
        assert_eq!(s.entries[1].colliders[0].x1, 1.0);
        assert_eq!(s.entries[1].friction, 0.6);
    }

    /// stepOn/fallOn override bits (slime, honey, magma) survive the parse
    /// and stay per-entry (NOT section-complex — the tick core handles the
    /// routing from the per-block flags during the swept gather).
    #[test]
    fn step_fall_bits_stay_per_entry() {
        let mut d = vec![0.0; 24 * 2];
        d[24] = 1.0;
        d[24 + 4] = 1.0;
        d[24 + 5] = 1.0;
        d[24 + 6] = 1.0;
        d[24 + 7] = 1.0;
        d[24 + 23] = 12.0; // stepOn(4) + fallOn(8)
        let b = vec![0i32; 4096];
        let s = parse_section(&d, &b);
        assert!(!s.complex);
        assert!(s.entries[1].step_on_special);
        assert!(s.entries[1].fall_on_special);
    }
}

/// B22 (doc 67) — the kernel-owned fast rows: the lane contract tests. The
/// verdict cohort's rows are synthesized from the store + the walk lane at
/// phase 1; these tests pin the lane layout, the plan validation and the
/// store-membership gate (the exactness envelope of the merge-join).
#[cfg(test)]
mod b22_tests {
    use super::*;

    /// The Java walk packs the KEY the same way the kernel unpacks it:
    /// [63..40) the batch position, [33] inactive, [32] pd-dirty,
    /// [31..0] the entity id. Round-trip both directions.
    #[test]
    fn key_layout_round_trip() {
        let mk = |pos: i64, eid: i64, dirty: bool, inact: bool| -> i64 {
            (pos << 40)
                | (eid & 0xFFFF_FFFF)
                | (if dirty { 1i64 << 32 } else { 0 })
                | (if inact { 1i64 << 33 } else { 0 })
        };
        let k = mk(17, 123_456, true, true);
        assert_eq!((k >> 40) as usize, 17);
        assert_eq!(k & 0xFFFF_FFFF, 123_456);
        assert!((k >> 32) & 1 == 1);
        assert!((k >> 33) & 1 == 1);
        // a position-shifted key never aliases the id half
        let k2 = mk(41, 7, false, false);
        assert_eq!(k2 & 0xFFFF_FFFF, 7);
        assert_eq!((k2 >> 40) as usize, 41);
    }

    /// The anchor identity: the store's anchor triple reconstructs into the
    /// batch ATI layout exactly like appendDispatch's stamp — the same
    /// (int)at / (int)(at>>32) / flags encoding the verdict consumes.
    #[test]
    fn anchor_reconstruction_matches_append_dispatch() {
        // the parity items' frozen anchor: activatedTick = INT_MIN, flags 0
        let anch: i64 = -2_147_483_648;
        let anchf: u8 = 0;
        let lo = (anch & 0xFFFF_FFFF) as i32;
        let hi = ((anch >> 32) & 0xFFFF_FFFF) as i32;
        assert_eq!(lo, i32::MIN); // the (int)at low word
        assert_eq!(hi, -1); // the (int)(at>>32) high word (arithmetic shift)
        // the verdict's at_in reconstruction (the batch echo path)
        let back = (hi as i64) << 32 | (lo as i64 & 0xFFFF_FFFF);
        assert_eq!(back, anch);
        assert_eq!(anchf & 3, 0);
        // an immunity-granted anchor (cur + 100) round-trips too
        let anch2: i64 = 700;
        let lo2 = (anch2 & 0xFFFF_FFFF) as i32;
        let hi2 = ((anch2 >> 32) & 0xFFFF_FFFF) as i32;
        assert_eq!((hi2 as i64) << 32 | (lo2 as i64 & 0xFFFF_FFFF), 700);
        // the flag byte: isTemp bit0 | defAct bit1
        let f: u8 = 1 | 2;
        assert_eq!(f & 1, 1);
        assert_eq!((f >> 1) & 1, 1);
    }

    /// The plan validation: strictly increasing positions inside the batch,
    /// nonzero ids; any drift refuses the tick.
    #[test]
    fn keys_validation_gates() {
        let mk = |pos: i64, eid: i64| -> i64 { (pos << 40) | (eid & 0xFFFF_FFFF) };
        // the clean interleave: 3 fast rows inside a 10-row batch
        assert!(b22_keys_valid(&[mk(0, 5), mk(2, 9), mk(7, 3)], 10));
        // out of range
        assert!(!b22_keys_valid(&[mk(10, 5)], 10));
        // non-monotonic (a repeat)
        assert!(!b22_keys_valid(&[mk(1, 5), mk(1, 6)], 10));
        // descending
        assert!(!b22_keys_valid(&[mk(4, 5), mk(2, 6)], 10));
        // a zero id half
        assert!(!b22_keys_valid(&[mk(0, 0)], 10));
        // empty plan is trivially valid (the dormant consult)
        assert!(b22_keys_valid(&[], 10));
    }

    #[test]
    fn periodic_exit_preserves_java_slot_and_friction() {
        for slot in [0, 131_072, 1_048_575] {
            for delta in [false, true] {
                let output = QsItemOut {
                    tc: 256, tea: 256, ag: 256, belt_clear: true, dead_skip: false,
                    report: delta.then(|| qs_report(slot, true, false)),
                };
                assert_eq!(sweep_report(slot, &output, false), output.report);
                let word = sweep_report(slot, &output, true).unwrap();
                assert!(word < 0);
                assert_eq!(((word & i32::MAX) >> 2) as usize, slot);
                assert_eq!(word & 3, if delta { 2 } else { 0 });
            }
        }
    }

    #[test]
    fn walk_key_resets_on_id_reuse_without_aliasing_large_ids() {
        let mut world = ItemWorld::new();
        world.entry(17);
        let previous = WalkKey { owner: -17, quiet_rev: i32::MIN, fast: 42 };
        world.walk_keys[17] = previous;
        world.entry(17);
        assert_eq!(world.walk_keys[17], previous);
        let next = 17 + STORE_CAP as i64;
        world.entry(next);
        assert_eq!(world.walk_keys[17], WalkKey { owner: next as i32, ..WalkKey::default() });
        world.entry(17 + (1_i64 << 32));
        assert_eq!(world.walk_keys[17], WalkKey::default());
        world.entry(-17);
        assert_eq!(world.walk_keys[STORE_CAP - 17], WalkKey::default());
    }

    #[test]
    fn item_state_survives_the_200k_id_window() {
        let mut world = ItemWorld::new();
        let first = 41;
        let second = first + (1 << 17);
        world.entry(first).age = 123;
        world.entry(second).age = 456;
        assert!(world.is_live_item(first));
        assert_eq!(world.entry(first).age, 123);
        assert_eq!(world.entry(second).age, 456);
        let wrapped = first + STORE_CAP as i64;
        world.entry(wrapped).age = 789;
        assert!(!world.is_live_item(first));
        assert!(world.is_live_item(wrapped));
        assert_eq!(world.entry(second).age, 456);
    }

    /// The store-membership gate: the verdict the walk consulted must be the
    /// entry's committed verdict at the prep's generation; a slot-aliased id,
    /// a stale verdict_gen or a verdict flip all veto the row.
    #[test]
    fn row_validity_gate() {
        let mut w = ItemWorld::new();
        let id: i64 = (17 << 17) + 555;
        {
            let e = w.entry(id);
            e.verdict = 1;
            e.verdict_gen = 9;
            e.at_anchor = -2_147_483_648; // the frozen append anchor
            e.atf_anchor = 0;
        }
        w.prep_gen = 9;
        let slot = (id as u64 & STORE_MASK) as usize;
        // the live verdict the walk consulted
        assert!(b22_row_valid(&w.entries[slot], id, w.prep_gen, 1));
        // the verdict flipped (the walk consulted 2, the store says 1)
        assert!(!b22_row_valid(&w.entries[slot], id, w.prep_gen, 2));
        // a stale gen (an abort / a resync re-wrote verdict_gen)
        assert!(!b22_row_valid(&w.entries[slot], id, 8, 1));
        // no prep this cycle
        assert!(!b22_row_valid(&w.entries[slot], id, 0, 1));
        // a slot-aliased different id (the full ID membership test)
        let other = id + 1;
        let o_slot = (other as u64 & STORE_MASK) as usize;
        assert!(o_slot == slot || !b22_row_valid(&w.entries[o_slot], other, w.prep_gen, 1));
        // an unknown id (never ingested): entry() would fresh-create, the
        // read-only gate must refuse
        let ghost: i64 = (42 << 17) + 1;
        let g_slot = (ghost as u64 & STORE_MASK) as usize;
        assert!(!b22_row_valid(&w.entries[g_slot], ghost, w.prep_gen, 1));
    }

    // ==================================================================
    // b32 (WAVE15.1): the native quiet sweep — the pure-core twins.
    // ==================================================================

    /// The INDEPENDENT transcription of quietPass's per-slot body
    /// (CeHooks.quietPass, the quietFuse=false shape) — the twin reference.
    /// Returns (tc, tea, ag, delta_fired, despawn_fired, belt_cleared).
    #[cfg(test)]
    fn quiet_pass_reference(
        rm: i32, tc0: i32, tea0: i32, ag0: i32, rate: i32, qf: f32, id: i32,
        delta_armed: bool, rate_armed: bool,
    ) -> (i32, i32, i32, bool, bool, bool) {
        // arm 1: removed -> the bit clears, nothing runs
        if rm == 1 {
            return (tc0, tea0, ag0, false, false, false);
        }
        let tc = tc0.wrapping_add(1);
        let tea = tea0.wrapping_add(1);
        let ag = ag0.wrapping_add(1);
        // the delta gate: qf != 1.0f && ((e.tickCount + ARENA_ID[slot]) & 3) == 0
        // && O_ENT_DELTA > 0 && U != null — the POST-bump tickCount.
        let delta = qf != 1.0f32
            && (tc.wrapping_add(id)) & 3 == 0
            && delta_armed;
        // the despawn gate: try { if (e.age >= rate) { ...; continue; } }
        let despawn = rate_armed && ag >= rate;
        // the belt arm: if ((e.tickCount & 255) == 0) — skipped on despawn.
        let belt = !despawn && (tc & 255) == 0;
        (tc, tea, ag, delta, despawn, belt)
    }

    /// The randomized twin: qs_item must agree with the quietPass
    /// transcription on EVERY arm for ANY input vector.
    #[test]
    fn qs_item_twin_vs_quietpass_reference() {
        // a deterministic LCG (reproducible failures)
        let mut s: u64 = 0x9E3779B97F4A7C15;
        let mut nxt = || {
            s = s
                .wrapping_mul(6364136223846793005)
                .wrapping_add(1442695040888963407);
            (s >> 33) as u32
        };
        for _ in 0..20000 {
            let rm = if nxt() % 8 == 0 { 1 } else { 0 };
            let tc0 = (nxt() % (1 << 20)) as i32;
            let tea0 = (nxt() % (1 << 20)) as i32;
            let ag0 = (nxt() % 8000) as i32;
            let rate = (nxt() % 12000) as i32;
            let qf = [1.0f32, 0.5, 0.25, 0.0, 2.0][(nxt() % 5) as usize];
            let id = (nxt() % (1 << 20)) as i32;
            let delta_armed = nxt() % 2 == 0;
            let rate_armed = nxt() % 4 != 0;
            let inp = QsItemIn {
                slot: (nxt() % (1 << 20)) as usize,
                id,
                tc: tc0,
                tea: tea0,
                ag: ag0,
                rate,
                qf,
                rm,
                delta_armed,
                rate_armed,
            };
            let out = qs_item(inp);
            let (tc, tea, ag, delta, despawn, belt) =
                quiet_pass_reference(rm, tc0, tea0, ag0, rate, qf, id, delta_armed, rate_armed);
            if rm == 1 {
                assert!(out.dead_skip, "rm==1 must dead-skip");
                assert!(!out.belt_clear && out.report.is_none());
                continue;
            }
            assert!(!out.dead_skip);
            assert_eq!(out.tc, tc, "tc twin");
            assert_eq!(out.tea, tea, "tea twin");
            assert_eq!(out.ag, ag, "ag twin");
            assert_eq!(out.belt_clear, belt, "belt twin");
            assert_eq!(
                out.report.map(|r| r & 2 != 0).unwrap_or(false),
                delta,
                "delta twin (qf={qf}, tc={tc}, id={id}, armed={delta_armed})"
            );
            assert_eq!(
                out.report.map(|r| r & 1 != 0).unwrap_or(false),
                despawn,
                "despawn twin (ag={ag}, rate={rate}, armed={rate_armed})"
            );
            if delta || despawn {
                assert!(out.report.is_some(), "a fired arm must report");
            }
            if despawn {
                assert!(!out.belt_clear, "the despawn continue skips the belt arm");
            }
        }
    }

    /// The hand-computed boundaries: the belt rollover, the despawn
    /// >= boundary, the delta phase, the double-fire report layout.
    #[test]
    fn qs_item_edge_cases() {
        // the belt boundary: pre-tc 255 -> post 256 -> 256 & 255 == 0 fires
        let out = qs_item(QsItemIn {
            slot: 7, id: 1, tc: 255, tea: 9, ag: 3, rate: 6000, qf: 1.0,
            rm: 0, delta_armed: false, rate_armed: true,
        });
        assert_eq!(out.tc, 256);
        assert!(out.belt_clear, "tc 255 -> 256 must belt-clear");
        // one below: post 257 -> no fire
        let out = qs_item(QsItemIn {
            slot: 7, id: 1, tc: 256, tea: 9, ag: 3, rate: 6000, qf: 1.0,
            rm: 0, delta_armed: false, rate_armed: true,
        });
        assert_eq!(out.tc, 257);
        assert!(!out.belt_clear);
        // the despawn boundary: post-ag == rate fires (quietPass's >=)
        let out = qs_item(QsItemIn {
            slot: 9, id: 5, tc: 10, tea: 10, ag: 5999, rate: 6000, qf: 1.0,
            rm: 0, delta_armed: false, rate_armed: true,
        });
        assert_eq!(out.ag, 6000);
        assert!(out.report.is_some() && out.report.unwrap() & 1 != 0, "ag==rate despawns");
        assert!(!out.belt_clear, "the despawn continue skips the belt arm");
        // one below: no fire, the belt arm owns the visit
        let out = qs_item(QsItemIn {
            slot: 9, id: 5, tc: 10, tea: 10, ag: 5998, rate: 6000, qf: 1.0,
            rm: 0, delta_armed: false, rate_armed: true,
        });
        assert!(out.report.is_none() && !out.belt_clear);
        // the delta phase: post-tc + id divisible by 4 with qf != 1.0
        let out = qs_item(QsItemIn {
            slot: 3, id: 1, tc: 6, tea: 0, ag: 0, rate: 6000, qf: 0.5,
            rm: 0, delta_armed: true, rate_armed: true,
        });
        assert_eq!(out.tc, 7);
        assert!(out.report.is_some() && out.report.unwrap() & 2 != 0, "(7+1)&3==0 delta fires");
        // the SAME phase with qf == 1.0: no delta
        let out = qs_item(QsItemIn {
            slot: 3, id: 1, tc: 6, tea: 0, ag: 0, rate: 6000, qf: 1.0,
            rm: 0, delta_armed: true, rate_armed: true,
        });
        assert!(out.report.is_none(), "qf 1.0 never deltas");
        // the disarmed delta: the gate never fires
        let out = qs_item(QsItemIn {
            slot: 3, id: 1, tc: 6, tea: 0, ag: 0, rate: 6000, qf: 0.5,
            rm: 0, delta_armed: false, rate_armed: true,
        });
        assert!(out.report.is_none(), "delta_armed=false never deltas");
        // the double fire: delta + despawn in one visit — the report word
        // carries BOTH bits; the despawn continue still skips the belt arm.
        let out = qs_item(QsItemIn {
            slot: 0x3FFFF, id: 1, tc: 6, tea: 0, ag: 5999, rate: 6000, qf: 0.5,
            rm: 0, delta_armed: true, rate_armed: true,
        });
        let rep = out.report.expect("both arms fire");
        assert_eq!(rep & 3, 3, "delta bit + despawn bit");
        assert_eq!(rep >> 2, 0x3FFFF, "the slot rides the top bits");
        assert!(!out.belt_clear);
        // the rm arm: the bit clears, no counters, no reports
        let out = qs_item(QsItemIn {
            slot: 4, id: 1, tc: 255, tea: 1, ag: 1, rate: 1, qf: 0.5,
            rm: 1, delta_armed: true, rate_armed: true,
        });
        assert!(out.dead_skip && out.report.is_none() && !out.belt_clear);
        assert_eq!(out.tc, 255, "the rm arm runs no counters");
        // the report packing round-trip
        for slot in [0usize, 1, 63, 1 << 12, (1 << 20) - 1] {
            for d in [false, true] {
                for s in [false, true] {
                    let r = qs_report(slot, d, s);
                    assert_eq!(r >> 2, slot as i32);
                    assert_eq!(r & 2 != 0, d);
                    assert_eq!(r & 1 != 0, s);
                }
            }
        }
    }
}

/// b37 phase B — the compact walk list: the twin + the edges. The
/// production builder (`wlist_build_into`, the same fn the n_prep tail
/// calls) vs an INDEPENDENT slot-by-slot transcription — the b32 twin
/// discipline (the transport itself is belt-verified by the gate flight).
#[cfg(test)]
mod b37_tests {
    use super::*;

    /// The INDEPENDENT transcription: slot-by-slot bit test — no word-scan,
    /// no trailing-zeros — the reference the builder must agree with.
    fn wlist_reference(words: &[i64], verd: &[i32]) -> Vec<i32> {
        let mut out = Vec::new();
        for p in 0..verd.len() {
            let wi = p >> 6;
            if wi >= words.len() {
                break;
            }
            if ((words[wi] as u64) >> (p & 63)) & 1 == 1 {
                out.push(((p as i32) << 2) | (verd[p] & 3));
            }
        }
        out
    }

    /// 20000 randomized vectors (the b32 twin shape): the builder and the
    /// transcription must produce the IDENTICAL packed list on every
    /// vector — empty words, full words, dead slots, unaligned bounds,
    /// junk words beyond the bound, all four kinds. BOTH diet shapes: the
    /// full shape agrees with the reference verbatim; the diet shape
    /// agrees with the reference MINUS the kind-3 rows (the b87 diet —
    /// the omitted rows' bodies ride the quiet pass).
    #[test]
    fn b37_wlist_twin_20000_vectors() {
        let mut s: u64 = 0x243F6A8885A308D3;
        let mut nxt = || {
            s = s
                .wrapping_mul(6364136223846793005)
                .wrapping_add(1442695040888963407);
            (s >> 33) as u32
        };
        for _ in 0..20000 {
            let bound = 1 + (nxt() % 5000) as usize;
            let words_n = (bound + 63) >> 6;
            let junk = (nxt() % 3) as usize;
            let mut words = vec![0i64; words_n + junk];
            for w in 0..words_n {
                let mut x = ((nxt() as u64) | ((nxt() as u64) << 32)) as i64;
                if nxt() % 4 == 0 {
                    x = 0; // the empty words
                }
                if nxt() % 8 == 0 {
                    x = !0i64; // the full words
                }
                words[w] = x;
            }
            let tail = bound & 63;
            if tail != 0 {
                words[words_n - 1] &= (((1u64 << tail) - 1) as i64);
            }
            for _ in 0..junk {
                words[words_n + (nxt() as usize) % junk] = nxt() as i64;
            }
            let verd: Vec<i32> = (0..bound).map(|_| (nxt() & 3) as i32).collect();
            let mut a = Vec::new();
            wlist_build_into(&words, &verd, &mut a, false);
            let b = wlist_reference(&words, &verd);
            assert_eq!(a, b, "wlist twin (bound={bound}, junk={junk})");
            // the b87 diet: the same vector through the diet shape — the
            // served sequence == the reference minus the kind-3 rows, in
            // slot order
            let mut a_diet = Vec::new();
            wlist_build_into(&words, &verd, &mut a_diet, true);
            let b_diet: Vec<i32> = b
                .iter()
                .copied()
                .filter(|packed| packed & 3 != 3)
                .collect();
            assert_eq!(a_diet, b_diet, "wlist diet twin (bound={bound}, junk={junk})");
        }
    }

    /// The edges: the empty roster, the single live slot, the word-aligned
    /// bound (the tail mask must not fire), the junk word beyond the bound,
    /// the density (the dead slots skip), the packing layout itself.
    #[test]
    fn b37_wlist_edges() {
        let mut dst = Vec::new();
        // the empty roster: no live slots -> the empty list
        wlist_build_into(&[0, 0, 0], &[0; 192], &mut dst, false);
        assert!(dst.is_empty());
        wlist_build_into(&[0, 0, 0], &[0; 192], &mut dst, true);
        assert!(dst.is_empty());
        // one live slot at 5 with kind 3: the packed word 5<<2|3 = 23;
        // the diet omits it (the quiet row), the full shape keeps it
        wlist_build_into(&[1 << 5], &[0, 3, 1, 2, 0, 3], &mut dst, false);
        assert_eq!(dst, vec![23]);
        wlist_build_into(&[1 << 5], &[0, 3, 1, 2, 0, 3], &mut dst, true);
        assert!(dst.is_empty());
        // the diet keeps the served rows verbatim (kind 0/1/2) — slot 5's
        // verdict is verd[5]=1, the packed word 5<<2|1 = 21 rides the diet
        wlist_build_into(&[1 << 5], &[0, 0, 1, 2, 0, 1], &mut dst, true);
        assert_eq!(dst, vec![21]);
        // the word-aligned bound (64): the tail mask must not fire
        let words = [!0i64, 0];
        let verd: Vec<i32> = (0..128).map(|i| (i & 3) as i32).collect();
        wlist_build_into(&words, &verd, &mut dst, false);
        assert_eq!(dst.len(), 64);
        assert_eq!(dst[0], (0 << 2) | 0);
        assert_eq!(dst[63], (63 << 2) | 3);
        wlist_build_into(&words, &verd, &mut dst, true);
        assert_eq!(dst.len(), 48);
        assert_eq!(dst[0], (0 << 2) | 0);
        // the junk word beyond the bound never emits
        wlist_build_into(&[1, 1], &[0; 64], &mut dst, false);
        assert_eq!(dst, vec![0]);
        // the density: the dead slots between the live ones skip
        wlist_build_into(&[(1 << 1) | (1 << 40)], &[0; 64], &mut dst, false);
        assert_eq!(dst, vec![(1 << 2), (40 << 2)]);
    }
}

/// b42 — the native tracker batch: the twin + the edges. The production
/// builder (`tb_block`/`tb_slot_decide`, the same fns the n_tracker_batch
/// worker calls) vs an INDEPENDENT slot-by-slot transcription of the Java
/// chain (the arena pass's quiet branch + ttlCachedPath's bulk arm) — the
/// b32/b37 twin discipline. The transport (the JNI region ops, the batched
/// bitmap hand-off) is belt-verified by the gate flight.
#[cfg(test)]
mod b42_tests {
    use super::*;

    /// b88: the pre-b88 convenience wrapper — the bool oracle + the never-SP
    /// probe + the discarded write set. The consume arm (flags bit3) still
    /// fires under it (every field-TRUE non-SP row consumes) — the edges
    /// that pass flags<8 keep the exact pre-b88 semantics.
    fn tb_build_b(
        quiet: &[u64],
        flat: &[i64],
        sv: &[u64],
        nz: &[u64],
        flags: u32,
        oracle: &dyn Fn(usize) -> bool,
        sp: &dyn Fn(usize) -> bool,
    ) -> (
        Vec<u64>,
        Vec<u64>,
        Vec<i64>,
        TbBlockOut,
        Vec<usize>,
    ) {
        let probe = |s: usize| {
            let mut c = if oracle(s) { 1 } else { 0 };
            if c == 1 && sp(s) {
                c |= 2;
            }
            c
        };
        let mut writes: Vec<usize> = Vec::new();
        let (batched, sv_out, flat_out, total, _live, _live_nz, _sit_nz, _live_slots) = {
            let cell = std::cell::RefCell::new(&mut writes);
            let consume = |s: usize| cell.borrow_mut().push(s);
            let or = TbOracle {
                probe: &probe,
                consume: &consume,
            };
            tb_build(quiet, flat, sv, nz, flags, &or)
        };
        (batched, sv_out, flat_out, total, writes)
    }

    /// The INDEPENDENT transcription: slot-by-slot, no trailing-zeros walk,
    /// no tb_block — the Java chain read literally:
    ///   (a) the quiet bit (the arena pass's TT_QUIET branch): the mirror
    ///       bump + the batched bit;
    ///   (b) the bulk arm (the ttlCachedPath L178 shape): TT_OK|TT_UBS set,
    ///       TT_SIT clear, the mirror mode on, the sv scheme live → the sv
    ///       consume: the word-served clear bit (svSkips) or the real field
    ///       (false = the self-heal + the batch; TRUE = LEFT to Java).
    ///   (c) b44: the SIT arm (the ttlCachedPath 18179-18274 eligibility
    ///       shape): TT_OK|TT_SIT set + TT_SITN set + TT_SITLIVE clear, the
    ///       mirror mode on, the flags bit2 statics gate on → the batched
    ///       bit WITHOUT the bump (the bump-order crux: the Java tail's
    ///       declines precede the bump; the tail owns it on success).
    #[allow(clippy::too_many_arguments)]
    fn tb_reference(
        quiet: &[u64],
        flat: &[i64],
        sv: &[u64],
        nz: &[u64],
        flags: u32,
        oracle: &dyn Fn(usize) -> bool,
        sp: &dyn Fn(usize) -> bool,
    ) -> (
        Vec<u64>,
        Vec<u64>,
        Vec<i64>,
        u64,
        u64,
        u64,
        u64,
        u64,
        u64,
        u64,
        u64,
        Vec<usize>,
    ) {
        let n_slots = (quiet.len() << 6).min(sv.len() << 6).min(flat.len() / 2);
        let mut batched = vec![0u64; quiet.len()];
        let mut sv_out = sv.to_vec();
        let mut flat_out = flat.to_vec();
        let (mut q_n, mut b_n, mut sk_n, mut h_n, mut l_n, mut sit_n, mut c_n) =
            (0u64, 0u64, 0u64, 0u64, 0u64, 0u64, 0u64);
        let mut wr_n: Vec<usize> = Vec::new();
        let tm = flags & 2 != 0;
        let scheme = flags & 1 != 0;
        let sit_gate = flags & 4 != 0;
        for s in 0..n_slots {
            let w = s >> 6; // the 64-slot BLOCK word index
            if (w >> 6) >= nz.len() || (nz[w >> 6] >> (w & 63)) & 1 == 0 {
                continue; // the pass never visits this block (the nz bit is
                          // per BLOCK: nz[w>>6] bit (w&63) — the same
                          // two-level summary the trailing-zeros walk rides)
            }
            if !tm {
                continue; // the mirror gates BOTH arms (the raw-loop gate)
            }
            let bit = 1u64 << (s & 63);
            if (quiet[w] >> (s & 63)) & 1 == 1 {
                flat_out[2 * s + 1] += 1;
                batched[w] |= bit;
                q_n += 1;
                continue;
            }
            let sh = flat[2 * s];
            if tm && (sh & 7) == 5 && scheme {
                if (sv_out[w] >> (s & 63)) & 1 == 0 {
                    flat_out[2 * s + 1] += 1;
                    batched[w] |= bit;
                    b_n += 1;
                    sk_n += 1;
                } else if !oracle(s) {
                    sv_out[w] &= !bit;
                    flat_out[2 * s + 1] += 1;
                    batched[w] |= bit;
                    b_n += 1;
                    h_n += 1;
                } else if flags & 8 != 0 && !sp(s) {
                    // b88: the native consume — the field write (observed
                    // via the write set), the bit clear, the bump, the
                    // batched bit — the Java bulk-arm chain verbatim.
                    sv_out[w] &= !bit;
                    flat_out[2 * s + 1] += 1;
                    batched[w] |= bit;
                    b_n += 1;
                    c_n += 1;
                    wr_n.push(s);
                } else {
                    l_n += 1;
                }
                continue;
            }
            // b44: the SIT arm — the shape word alone (the census), the
            // batched bit, NO mirror bump (the tail owns it on success).
            if sit_gate
                && (sh & (1 | 2)) == 3
                && (sh & 16) != 0
                && (sh & 32) == 0
            {
                batched[w] |= bit;
                sit_n += 1;
            }
        }
        (
            batched,
            sv_out,
            flat_out,
            q_n + b_n,
            q_n,
            b_n,
            sk_n,
            h_n,
            l_n,
            sit_n,
            c_n,
            wr_n,
        )
    }

    /// 20000 randomized vectors (the b32/b37 twin shape): the production
    /// composition (tb_build over the same arrays) and the independent
    /// transcription must agree EXACTLY on the batched bitmap, the sv
    /// words, the flat mutations and every counter — empty words, full
    /// words, dead slots, all four shape classes, junk bits, both flags,
    /// the dirty-oracle matrix.
    #[test]
    fn b42_tb_twin_20000_vectors() {
        let mut s: u64 = 0x452821E6380295C3;
        let mut nxt = || {
            s = s
                .wrapping_mul(6364136223846793005)
                .wrapping_add(1442695040888963407);
            (s >> 33) as u32
        };
        for _ in 0..20000 {
            let bound = 1 + (nxt() % 2000) as usize;
            let words_n = (bound + 63) >> 6;
            let flat_len = 2 * ((bound + 63) & !63).max(64);
            let mut quiet = vec![0u64; words_n];
            let mut flat = vec![0i64; flat_len];
            let mut sv = vec![0u64; words_n];
            // the shape-word classes: 0 / OK / OK|SIT / OK|UBS / OK|SIT|UBS
            // + the SIT sub-bit junk (the poison shapes never set OK) + the
            // b44 SIT shapes (OK|SIT|SITN, +UBS, +SITAL, +LIVE, +both).
            let shapes = [
                0i64, 1, 3, 5, 7, 8, 16, 32, 19, 23, 27, 51, 55, 59, 31,
            ];
            for s in 0..bound {
                if (nxt() % 4) == 0 {
                    quiet[s >> 6] |= 1u64 << (s & 63);
                }
                flat[2 * s] = shapes[(nxt() as usize) % shapes.len()];
                if (nxt() % 8) == 0 {
                    sv[s >> 6] |= 1u64 << (s & 63);
                }
            }
            // nz = the two-level live summary exactly like ARENA_NZ: the
            // bit nz[w>>6] bit (w&63) names the 64-slot BLOCK at word w —
            // every block word inside the bound is live (the choke-point
            // invariant: no quiet/shape bit outside a live block).
            let nz_len = (((words_n + 63) >> 6)).max(1);
            let mut nz = vec![0u64; nz_len];
            for w in 0..words_n {
                nz[w >> 6] |= 1u64 << (w & 63);
            }
            // the flags: the scheme bit0, the mirror bit1, the b44 SIT
            // statics gate bit2, the b88 consume bit3 — all sixteen combos
            // live.
            let flags = nxt() % 16;
            // the field oracle: deterministic per slot, both values live
            let oracle = |sl: usize| (sl.wrapping_mul(0x9E3779B9) >> 13) & 1 == 1;
            // the b88 ServerPlayer oracle: an independent phase, both
            // verdicts live over the field-TRUE cohort.
            let sp = |sl: usize| (sl.wrapping_mul(0x85EBCA6B) >> 17) & 1 == 1;
            let (b1, sv1, f1, t1, w1) =
                tb_build_b(&quiet, &flat, &sv, &nz, flags, &oracle, &sp);
            let (b2, sv2, f2, queued2, quiet2, bulk2, sk2, h2, l2, sit2, c2, w2) =
                tb_reference(&quiet, &flat, &sv, &nz, flags, &oracle, &sp);
            if b1 != b2 {
                for sl in 0..448.min(b1.len() << 6) {
                    let w = sl >> 6;
                    let bt = 1u64 << (sl & 63);
                    if (b1[w] & bt) != (b2[w] & bt) {
                        let wbit = (nz[(w >> 6).min(nz.len() - 1)] >> (w & 63)) & 1;
                        panic!("slot {sl} (block {w}, nzbit {wbit}) b1={} b2={} quietbit={} sh={} svbit={} flags={flags}",
                            (b1[w] & bt) != 0, (b2[w] & bt) != 0,
                            (quiet[w] >> (sl & 63)) & 1, flat[2 * sl], (sv[(w) % sv.len()] >> (sl & 63)) & 1);
                    }
                }
            }
            assert_eq!(b1, b2, "batched bitmap drift (bound={bound} flags={flags})");
            assert_eq!(sv1, sv2, "sv words drift (bound={bound} flags={flags})");
            assert_eq!(f1, f2, "flat mutations drift (bound={bound} flags={flags})");
            assert_eq!(t1.quiet as u64, quiet2, "quiet counter drift");
            assert_eq!(t1.bulk as u64, bulk2, "bulk counter drift");
            assert_eq!(t1.sv_skips as u64, sk2, "svSkips drift");
            assert_eq!(t1.sv_heal as u64, h2, "svHeal drift");
            assert_eq!(t1.sv_left as u64, l2, "svLeft drift");
            assert_eq!(t1.sit as u64, sit2, "sit drift");
            assert_eq!(t1.sv_consume as u64, c2, "svConsume drift");
            assert_eq!(w1, w2, "consume write-set drift");
            assert_eq!((t1.quiet + t1.bulk) as u64, queued2, "queued drift");
        }
    }

    /// The edges: the empty roster, the all-quiet roster, the mirror off
    /// (flags bit1 clear = NOTHING batches), the scheme dead (the bulk arm
    /// stays Java, the quiet still batches), the partial tail block (the
    /// production skip), and the per-slot decision matrix verbatim.
    #[test]
    fn b42_tb_edges() {
        let oracle = |_: usize| false;
        let no_sp = |_s: usize| false;
        // empty nz: nothing batches anywhere
        let (b, sv1, f1, t, _w) =
            tb_build_b(&[0, 0], &[0; 256], &[0, 0], &[0, 0], 3, &oracle, &no_sp);
        assert!(b.iter().all(|&w| w == 0));
        assert!(t.bumps == 0 && t.quiet == 0 && t.bulk == 0);
        assert_eq!(sv1, vec![0u64, 0]);
        assert!(f1.iter().all(|&v| v == 0));
        // the all-quiet roster: every slot batched as Quiet, every mirror +1
        let quiet = [u64::MAX, u64::MAX];
        let (b, _sv1, f1, t, _w) =
            tb_build_b(&quiet, &[0; 256], &[0, 0], &[u64::MAX, u64::MAX], 3, &oracle, &no_sp);
        assert_eq!(b, vec![u64::MAX, u64::MAX]);
        assert_eq!(t.quiet, 128);
        assert_eq!(t.bulk, 0);
        for s in 0..128 {
            assert_eq!(f1[2 * s + 1], 1, "mirror bump at slot {s}");
        }
        // the mirror off (flags=1: the scheme bit set, bit1 clear): the
        // quiet arm is mirror-gated TOO — nothing batches at all.
        let (b, _sv1, _f1, t, _w) =
            tb_build_b(&quiet, &[0; 256], &[0, 0], &[u64::MAX, u64::MAX], 1, &oracle, &no_sp);
        assert!(b.iter().all(|&w| w == 0));
        assert_eq!(t.quiet, 0);
        // the scheme dead (flags=2: the mirror on, bit0 clear): the quiet
        // cohort still batches, the bulk shapes stay Java.
        let mut flat = vec![0i64; 256];
        for s in 0..64 {
            flat[2 * s] = 5; // OK|UBS — the bulk shape
        }
        let (b, _sv1, _f1, t, _w) =
            tb_build_b(&[0, 0], &flat, &[0, 0], &[u64::MAX, u64::MAX], 2, &oracle, &no_sp);
        assert!(b.iter().all(|&w| w == 0));
        assert_eq!(t.quiet, 0);
        assert_eq!(t.bulk, 0);
        // the word-served bulk: the sv bits clear → every bulk slot batches
        let (b, _sv1, f1, t, _w) =
            tb_build_b(&[0, 0], &flat, &[0, 0], &[u64::MAX, u64::MAX], 3, &oracle, &no_sp);
        assert_eq!(b[0], u64::MAX);
        assert_eq!(t.bulk, 64);
        assert_eq!(t.sv_skips, 64);
        for s in 0..64 {
            assert_eq!(f1[2 * s + 1], 1);
        }
        // the dirty-false oracle: the sv bits set → the self-heal + the batch
        let sv = [u64::MAX, 0];
        let (b, sv1, _f1, t, _w) =
            tb_build_b(&[0, 0], &flat, &sv, &[u64::MAX, u64::MAX], 3, &oracle, &no_sp);
        assert_eq!(b[0], u64::MAX);
        assert_eq!(sv1[0], 0, "the healed word clears");
        assert_eq!(t.sv_heal, 64);
        // the dirty-true oracle: the slots LEFT to Java — no batch, no heal
        let ot = |_s: usize| true;
        let (b, sv1, _f1, t, _w) =
            tb_build_b(&[0, 0], &flat, &sv, &[u64::MAX, u64::MAX], 3, &ot, &no_sp);
        assert!(b[0] == 0);
        assert_eq!(sv1[0], u64::MAX, "the dirty-true word untouched");
        assert_eq!(t.sv_left, 64);
        // the partial tail block: a nz bit naming a block beyond the slot
        // bound never batches (the production skip; the reference agrees)
        let (b, _sv1, _f1, t, _w) =
            tb_build_b(&quiet, &[0; 256], &[0, 0], &[u64::MAX, u64::MAX], 3, &oracle, &no_sp);
        assert_eq!(t.bumps, 128); // exactly the 128 real slots, no tail junk
        assert_eq!(b, vec![u64::MAX, u64::MAX]);
        // b44: the SIT arm — the mirror-verdict-empty rows batch WITHOUT
        // the bump (the bump-order crux): the shape OK|SIT|SITN = 19, the
        // flags bit2 on, the mirror on, the sv scheme dead (bit0 clear —
        // the SIT arm must not need the sv scheme).
        let mut flat = vec![0i64; 256];
        for s in 0..128 {
            flat[2 * s] = 19; // OK|SIT|SITN — the batched SIT shape
        }
        let (b, _sv1, f1, t, _w) =
            tb_build_b(&[0, 0], &flat, &[u64::MAX, u64::MAX], &[u64::MAX, u64::MAX], 6, &oracle, &no_sp);
        assert_eq!(b, vec![u64::MAX, u64::MAX], "every SIT-empty row batches");
        assert_eq!(t.sit, 128);
        assert_eq!(t.bumps, 0, "NO mirror bump — the tail owns it");
        assert_eq!(t.quiet, 0);
        assert_eq!(t.bulk, 0);
        for s in 0..128 {
            assert_eq!(f1[2 * s + 1], 0, "the flat span untouched (no bump)");
        }
        // the flags bit2 off (the statics died): the SIT rows stay Java
        let (b, _sv1, _f1, t, _w) =
            tb_build_b(&[0, 0], &flat, &[0, 0], &[u64::MAX, u64::MAX], 2, &oracle, &no_sp);
        assert!(b.iter().all(|&w| w == 0));
        assert_eq!(t.sit, 0);
        // the LIVE fold set (the stamped size != 0): vanilla, no batch
        for s in 0..128 {
            flat[2 * s] = 51; // OK|SIT|SITN|LIVE
        }
        let (b, _sv1, _f1, t, _w) =
            tb_build_b(&[0, 0], &flat, &[0, 0], &[u64::MAX, u64::MAX], 6, &oracle, &no_sp);
        assert!(b.iter().all(|&w| w == 0));
        assert_eq!(t.sit, 0);
        // the SITN missing (the pre-B27 shape, SITAL only): vanilla
        for s in 0..128 {
            flat[2 * s] = 11; // OK|SIT|SITAL
        }
        let (b, _sv1, _f1, t, _w) =
            tb_build_b(&[0, 0], &flat, &[0, 0], &[u64::MAX, u64::MAX], 6, &oracle, &no_sp);
        assert!(b.iter().all(|&w| w == 0));
        assert_eq!(t.sit, 0);
        // the UBS bit rides freely: OK|SIT|SITN|UBS = 23 still batches
        for s in 0..128 {
            flat[2 * s] = 23;
        }
        let (b, _sv1, _f1, t, _w) =
            tb_build_b(&[0, 0], &flat, &[0, 0], &[u64::MAX, u64::MAX], 6, &oracle, &no_sp);
        assert_eq!(b[0], u64::MAX);
        assert_eq!(t.sit, 128);
        assert_eq!(t.bumps, 0);
        // the quiet bit dominates the SIT shape too
        let mut quiet = [0u64, 0];
        quiet[0] = u64::MAX;
        for s in 0..128 {
            flat[2 * s] = 19;
        }
        let (b, _sv1, f1, t, _w) =
            tb_build_b(&quiet, &flat, &[0, 0], &[u64::MAX, u64::MAX], 6, &oracle, &no_sp);
        assert_eq!(t.quiet, 64, "the quiet word-0 slots batch as Quiet");
        assert_eq!(t.sit, 64, "the quiet word-1 slots batch as Sit");
        assert_eq!(t.bumps, 64, "only the quiet rows bumped");
        for s in 0..64 {
            assert_eq!(f1[2 * s + 1], 1, "the quiet bump at slot {s}");
        }
        for s in 64..128 {
            assert_eq!(f1[2 * s + 1], 0, "no sit bump at slot {s}");
        }
    }

    /// The per-slot decision matrix verbatim (the Java-chain equivalence):
    /// the quiet bit wins over everything; the bulk shape needs
    /// OK|UBS without SIT under the mirror mode; the scheme dead routes
    /// the bulk arm to Java; the non-bulk shapes route to Java; the b44
    /// SIT shape (OK|SIT|SITN without LIVE) batches under the bit2 gate
    /// only and never bumps.
    #[test]
    fn b42_tb_slot_decide_matrix() {
        use TbKind::*;
        // the quiet bit dominates
        for sh in [0i64, 1, 2, 3, 4, 5, 6, 7, 8, 16, 32, 19, 51] {
            for sv in [false, true] {
                assert_eq!(tb_slot_decide(true, sh, sv, 7), Quiet);
            }
        }
        // the bulk shape OK|UBS=5: the word-served / the field / the lefts
        assert_eq!(tb_slot_decide(false, 5, false, 3), BulkSkip);
        assert_eq!(tb_slot_decide(false, 5, true, 3), BulkField);
        // the scheme dead: the bulk arm stays Java
        assert_eq!(tb_slot_decide(false, 5, false, 2), None);
        // the mirror off: nothing
        assert_eq!(tb_slot_decide(false, 5, false, 1), None);
        assert_eq!(tb_slot_decide(true, 5, false, 1), None);
        // b44: the SIT shape OK|SIT|SITN=19 batches under the bit2 gate
        assert_eq!(tb_slot_decide(false, 19, false, 7), Sit);
        assert_eq!(tb_slot_decide(false, 19, true, 7), Sit);
        assert_eq!(tb_slot_decide(false, 23, false, 7), Sit); // +UBS
        assert_eq!(tb_slot_decide(false, 27, false, 7), Sit); // +SITAL
        // the LIVE fold set: vanilla
        assert_eq!(tb_slot_decide(false, 51, false, 7), None);
        assert_eq!(tb_slot_decide(false, 55, false, 7), None); // +UBS
        // the SITN missing: vanilla (the pre-B27 shapes)
        assert_eq!(tb_slot_decide(false, 3, false, 7), None);
        assert_eq!(tb_slot_decide(false, 11, false, 7), None); // +SITAL
        // the bit2 gate off: the statics died — never queue (flags=3 =
        // the scheme + the mirror, bit2 clear); flags=6 (the mirror +
        // bit2) still batches — the gate is bit2 alone.
        assert_eq!(tb_slot_decide(false, 19, false, 3), None);
        assert_eq!(tb_slot_decide(false, 19, false, 6), Sit);
        // the mirror off: the SIT arm mirror-gated too
        assert_eq!(tb_slot_decide(false, 19, false, 5), None);
        // the non-bulk shapes: OK only (1), OK|SIT (3), SIT|UBS (6), 0,
        // and the poison sub-bit shapes never batch
        for sh in [0i64, 1, 2, 3, 6, 7, 8, 16, 32] {
            assert_eq!(tb_slot_decide(false, sh, false, 3), None);
        }
        // the field resolution: false = heal+batch, true = left to Java
        assert!(tb_field_resolve(false));
        assert!(!tb_field_resolve(true));
    }
}

fn n_slots_ref(quiet: &[u64], sv: &[u64], flat: &[i64]) -> usize {
    (quiet.len() << 6).min(sv.len() << 6).min(flat.len() / 2)
}

/// b89 — the quiet-map: the compact live-slot list. The production
/// builder's list vs an INDEPENDENT slot-by-slot predicate transcription
/// (the same classification rules the b42 reference runs, re-read for the
/// live verdicts): live = the slot's Java flow carries ANY effect beyond
/// the loop-head continue (None / Sit / sv_left), sit = the Sit-kind rows
/// only (their blocks are ALWAYS in the list — the Java belt invariant's
/// root). Under-inclusion is the FATAL direction (a missed live slot drops
/// Java-owned effects — the mirror/sit chains); the fuzz pins live ==
/// !batch-flag per slot and the list's block-grouped order (the bound-
/// skipped blocks contribute ALL 64 slots — the exact old-shape walk).
#[cfg(test)]
mod b89_tests {
    use super::*;

    /// The independent transcription: walks the nz summary like tb_build
    /// (the same bound-skip rule), classifies per slot with the b42
    /// reference's rules re-read for the live verdicts, and emits the
    /// live-slot list (block order, set-bit order inside a block).
    fn qm_reference(
        quiet: &[u64],
        flat: &[i64],
        sv: &[u64],
        nz: &[u64],
        flags: u32,
        oracle: &dyn Fn(usize) -> bool,
        sp: &dyn Fn(usize) -> bool,
    ) -> (Vec<u64>, Vec<u32>, u32) {
        let n_slots = (quiet.len() << 6).min(sv.len() << 6).min(flat.len() / 2);
        let mut live = vec![0u64; quiet.len()];
        let mut slots: Vec<u32> = Vec::new();
        let mut sit_n: u32 = 0;
        let tm = flags & 2 != 0;
        let scheme = flags & 1 != 0;
        let sit_gate = flags & 4 != 0;
        for (wi, &w0) in nz.iter().enumerate() {
            let mut w = w0;
            while w != 0 {
                let b = w.trailing_zeros() as usize;
                w &= w - 1;
                let word_idx = (wi << 6) | b;
                let base = word_idx << 6;
                if base + 64 > n_slots {
                    // the bound skip: the natives never decided the block —
                    // the whole block rides the list (the exact old-shape
                    // walk; the tb_build rule verbatim).
                    for sl in base..base + 64 {
                        slots.push(sl as u32);
                    }
                    continue;
                }
                for s_local in 0..64usize {
                    let s = base + s_local;
                    let bit = 1u64 << (s_local & 63);
                    let is_live;
                    let mut is_sit = false;
                    if !tm {
                        // the mirror off: the decide returns None for EVERY
                        // slot regardless of the quiet/shape words — the
                        // batch never arms, every populated slot is live.
                        is_live = true;
                    } else if (quiet[word_idx] >> (s_local & 63)) & 1 == 1 {
                        // the quiet cohort: the bump, the batched skip —
                        // the loop-head continue is Java's only act.
                        is_live = false;
                    } else {
                        let sh = flat[2 * s];
                        if (sh & 7) == 5 && scheme {
                            if (sv[word_idx] >> (s_local & 63)) & 1 == 0 {
                                is_live = false; // the word-served skip
                            } else if !oracle(s) {
                                is_live = false; // the self-heal
                            } else if flags & 8 != 0 && !sp(s) {
                                is_live = false; // the b88 consume
                            } else {
                                is_live = true; // sv_left — Java owns it
                            }
                        } else if sit_gate
                            && (sh & (1 | 2)) == 3
                            && (sh & 16) != 0
                            && (sh & 32) == 0
                        {
                            is_live = true;
                            is_sit = true;
                        } else {
                            is_live = true; // None — the full Java flow
                        }
                    }
                    if is_live {
                        live[word_idx] |= bit;
                        slots.push(s as u32);
                    }
                    if is_sit {
                        sit_n += 1;
                    }
                }
            }
        }
        (live, slots, sit_n)
    }

    /// 20000 randomized vectors: the production list (tb_build) vs the
    /// independent transcription — EXACT equality on the slot sequence
    /// (the order is part of the contract: block-grouped, slot-ordered).
    #[test]
    fn b89_qm_twin_20000_vectors() {
        let mut s: u64 = 0x9E3779B97F4A7C15;
        let mut nxt = || {
            s = s
                .wrapping_mul(6364136223846793005)
                .wrapping_add(1442695040888963407);
            (s >> 33) as u32
        };
        for _ in 0..20000 {
            let bound = 1 + (nxt() % 2000) as usize;
            let words_n = (bound + 63) >> 6;
            let flat_len = 2 * ((bound + 63) & !63).max(64);
            let mut quiet = vec![0u64; words_n];
            let mut flat = vec![0i64; flat_len];
            let mut sv = vec![0u64; words_n];
            let shapes = [
                0i64, 1, 3, 5, 7, 8, 16, 32, 19, 23, 27, 51, 55, 59, 31,
            ];
            for sl in 0..bound {
                if (nxt() % 4) == 0 {
                    quiet[sl >> 6] |= 1u64 << (sl & 63);
                }
                flat[2 * sl] = shapes[(nxt() as usize) % shapes.len()];
                if (nxt() % 8) == 0 {
                    sv[sl >> 6] |= 1u64 << (sl & 63);
                }
            }
            let nz_len = (((words_n + 63) >> 6)).max(1);
            let mut nz = vec![0u64; nz_len];
            for w in 0..words_n {
                nz[w >> 6] |= 1u64 << (w & 63);
            }
            let flags = nxt() % 16;
            let oracle = |sl: usize| (sl.wrapping_mul(0x9E3779B9) >> 13) & 1 == 1;
            let sp = |sl: usize| (sl.wrapping_mul(0x85EBCA6B) >> 17) & 1 == 1;
            let (r_live, r_slots, r_sit_n) =
                qm_reference(&quiet, &flat, &sv, &nz, flags, &oracle, &sp);
            let probe = |sl: usize| {
                let mut c = if oracle(sl) { 1 } else { 0 };
                if c == 1 && sp(sl) {
                    c |= 2;
                }
                c
            };
            let or = TbOracle {
                probe: &probe,
                consume: &|_sl| {},
            };
            let (_b, _sv1, _f1, t1, live, _live_nz, _sit_nz, live_slots) =
                tb_build(&quiet, &flat, &sv, &nz, flags, &or);
            assert_eq!(live, r_live, "live words drift (bound={bound} flags={flags})");
            assert_eq!(
                live_slots, r_slots,
                "live slot list drift (bound={bound} flags={flags})"
            );
            // the containment the Java belt invariant rests on: the sit
            // count from the reference equals the production sit counter
            // (Sit rows are ALWAYS in the list — the sit⊆live root).
            assert_eq!(t1.sit as u32, r_sit_n, "sit count drift (flags={flags})");
            // every slot in the production list is a set bit of the
            // production live words (the list == the words' expansion)
            for &sl in &live_slots {
                let w = (sl as usize) >> 6;
                let bit = 1u64 << ((sl as usize) & 63);
                assert_ne!(
                    live[w] & bit,
                    0,
                    "slot {sl} in the list but not live (flags={flags})"
                );
            }
        }
    }

    /// The edges: the mirror off (every populated slot live, in the list),
    /// the all-quiet block (live zero — the block drops from the list),
    /// the bound skip (the whole block rides the list), sv_left (live),
    /// the consume (drops), the empty roster.
    #[test]
    fn b89_qm_edges() {
        let oracle = |_: usize| false;
        let no_sp = |_s: usize| false;
        let probe = |s: usize| if oracle(s) { 1 } else { 0 };
        let or = TbOracle {
            probe: &probe,
            consume: &|_s| {},
        };
        // the mirror off: the batch never arms — every populated slot is
        // live, the list carries ALL 64 slots of the covered block.
        let quiet = [1u64, 0];
        let mut flat = vec![0i64; 128];
        flat[0] = 1; // slot 0: TT_OK
        flat[2] = 1; // slot 1: TT_OK
        let nz = [1u64, 0]; // nz bit0 of word0 = block 0
        let (_b, _sv1, _f1, _t1, _live, _lnz, _snz, slots) =
            tb_build(&quiet, &flat, &[0, 0], &nz, 0, &or);
        assert_eq!(slots.len(), 64);
        assert!(slots.contains(&0));
        assert!(slots.contains(&63));
        // the all-quiet block under the armed shape: the list is EMPTY —
        // the block drops entirely (the rung's whole point).
        let quiet_all = [!0u64, 0];
        let (_b, _sv1, _f1, _t1, live, _lnz, _snz, slots) =
            tb_build(&quiet_all, &flat, &[0, 0], &nz, 3, &or);
        assert_eq!(live[0], 0);
        assert!(slots.is_empty());
        // the bound skip: a nz bit naming a block the flat array does not
        // cover — the WHOLE block rides the list (64 slots).
        let flat_short = [0i64; 128]; // 64 slots = block 0 only
        let nz2 = [1u64, 1]; // block 0 covered + block 64 beyond the bound
        let (_b, _sv1, _f1, _t1, _live, _lnz, _snz, slots) =
            tb_build(&[0, 0], &flat_short, &[0, 0], &nz2, 3, &or);
        assert_eq!(slots.len(), 128, "the bound-skipped block must ride whole");
        assert!(slots.contains(&4096) && slots.contains(&4159));
        // the sv_left cohort: field TRUE + the consume arm off (flags<8) →
        // the slot stays in the list (the Java chain owns the sv_left row).
        let oracle_true = |_: usize| true;
        let probe_true = |s: usize| if oracle_true(s) { 1 } else { 0 };
        let or_true = TbOracle {
            probe: &probe_true,
            consume: &|_s| {},
        };
        let sv1 = [1u64, 0];
        let mut flat_bulk = vec![0i64; 128];
        flat_bulk[0] = 5; // slot 0: OK|UBS
        flat_bulk[2] = 5; // slot 1: OK|UBS
        let (_b, _sv1, _f1, t1, live, _lnz, _snz, slots) =
            tb_build(&[0, 0], &flat_bulk, &sv1, &[1, 0], 3, &or_true);
        assert_eq!(t1.sv_left, 1);
        assert_eq!(live[0] & 1, 1, "the sv_left slot stays live");
        assert!(slots.contains(&0));
        assert!(!slots.contains(&1), "the healed slot drops");
        // the same vector under the consume arm (flags bit3): the row
        // consumes (the SP probe declines never here) — the slot drops.
        let (_b, _sv1, _f1, t1c, live, _lnz, _snz, slots) =
            tb_build(&[0, 0], &flat_bulk, &sv1, &[1, 0], 11, &or_true);
        assert_eq!(t1c.sv_consume, 1);
        assert_eq!(live[0] & 1, 0, "the consumed slot drops");
        assert!(!slots.contains(&0));
        // the empty roster: nothing anywhere.
        let (_b, _sv1, _f1, _t1, _live, _lnz, _snz, slots) =
            tb_build(&[0, 0], &[0; 256], &[0, 0], &[0, 0], 3, &or);
        assert!(slots.is_empty());
    }
}
