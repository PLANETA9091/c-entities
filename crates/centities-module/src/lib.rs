//! c-entities CRUSSTY module (v0.2): exact entity proximity index.
//!
//! Weave targets (Paper 26.3, mojang-mapped):
//!   1. Level.getEntities(Entity, AABB, Predicate)  — replace_body → CeHooks.getEntities
//!   2. EntityLookup.addEntity(Entity, boolean, boolean) — prefix probe
//!   3. EntityLookup.removeEntity(Entity)               — prefix probe
//!   4. Entity.setBoundingBox(AABB)                     — prefix probe (exact box;
//!      single box-change choke point: setPos -> setPosRaw -> setBoundingBox)
//!
//! Kill switch: any patch failure leaves the class untouched (vanilla runs);
//! any runtime anomaly flips CeHooks.ACTIVE=false → bridges take the
//! vanilla-mirror path.

pub mod itemcore;
#[doc(hidden)]
pub mod mobcore;
#[doc(hidden)]
pub mod patch;
pub use centities_core::pushcore;



use cplug_abi::{CPluginApi, JavaVmPtr};
use jvmti_bindings::prelude::*;
use jvmti_bindings::sys::jni;
use std::collections::HashMap;
use std::ffi::{c_char, c_void};
use std::sync::atomic::{AtomicBool, AtomicI64, AtomicU64, AtomicUsize, Ordering};
use std::sync::{LazyLock, Mutex};

const LEVEL_CLASS: &str = "net/minecraft/world/level/Level";
const ENTITY_CLASS: &str = "net/minecraft/world/entity/Entity";
const LOOKUP_CLASS: &str = "ca/spottedleaf/moonrise/patches/chunk_system/level/entity/EntityLookup";
// b22 CT: the server-side lookup subclass — the checkThread entrypoints
// (javap 26.3: both bodies are ONE ensureTickThread passthrough).
const SERVER_ENTITY_LOOKUP_CLASS: &str = "ca/spottedleaf/moonrise/patches/chunk_system/level/entity/server/ServerEntityLookup";
// b24 PFC: the chunk-system holder — updateCurrentState is the ONLY runtime
// writer of currentFullChunkStatus (the javap whole-jar census), the state
// the LivingEntity.isCollidable holder-walk reads per pushFlags probe.
const NEW_CHUNK_HOLDER_CLASS: &str = "ca/spottedleaf/moonrise/patches/chunk_system/scheduling/NewChunkHolder";
const ITEM_ENTITY_CLASS: &str = "net/minecraft/world/entity/item/ItemEntity";
/// L186 AP-FD mirror: the Bukkit wrapper — its setFallDistance writes the
/// Entity.fallDistance field directly (the whole-jar putfield audit named
/// CraftEntity alongside ItemEntity itself); the probe invalidates the
/// mirror slot.
const CRAFT_ENTITY_CLASS: &str = "org/bukkit/craftbukkit/entity/CraftEntity";
const SERVER_LEVEL_CLASS: &str = "net/minecraft/server/level/ServerLevel";
const LIVING_ENTITY_CLASS: &str = "net/minecraft/world/entity/LivingEntity";
const SERVER_ENTITY_CLASS: &str = "net/minecraft/server/level/ServerEntity";
/// b125: the scan-set pool weave target — the BlockGetter interface static
/// forEachBlockIntersectedBetween (the inside-protocol's clip-scan; the
/// class loads at boot with the first Level — the stash/precompute/
/// retransform dance applies).
const BLOCKGETTER_CLASS: &str = "net/minecraft/world/level/BlockGetter";
// b127: the save-funnel host — the quiet-GC compactor's gate rides the HEAD
// of saveAllChunks(ZZZZ) (javap 26.3 pinned: the 3-arg overload delegates
// bc 0-8, stopServer calls the 4-arg body directly at bc 302, autoSave ->
// saveEverything -> the 3-arg chain — ONE chokepoint owns every burst). The
// class loads at boot — BEFORE the arm; the stash/precompute/retransform
// dance applies the weave at arm.
const MINECRAFT_SERVER_CLASS: &str = "net/minecraft/server/MinecraftServer";
const ENTITY_TICK_LIST_CLASS: &str = "net/minecraft/world/level/entity/EntityTickList";
const GOAL_SELECTOR_CLASS: &str = "net/minecraft/world/entity/ai/goal/GoalSelector";
const MOB_CLASS: &str = "net/minecraft/world/entity/Mob";
/// N2-M1.5: the zombie family — Zombie OVERRIDES tick() (the conversion
/// tracker tick runs AFTER the super call, so a guard in Mob's bytes only
/// skips the super half). The wire's classified population is
/// `instanceof Zombie`, so the tick guard must ALSO ride the override(s):
/// Zombie.tick covers Drowned/Husk (they inherit it); ZombieVillager has
/// its own tick() override and needs its own weave.
const ZOMBIE_CLASS: &str = "net/minecraft/world/entity/monster/zombie/Zombie";
const ZOMBIE_VILLAGER_CLASS: &str = "net/minecraft/world/entity/monster/zombie/ZombieVillager";
/// N2-M1.8b: Paper's activation gate — `checkIfActive(Entity)` runs per
/// entity per tick and walks `isAlive() -> getHealth() -> the FULL
/// SynchedEntityData chain` for every mob past tickCount 200 (the m10k
/// profiles: getItem+getValue+getHealth ≈ 3-5% of the server thread at 10k,
/// exactly this call chain). For in-store natives the result is irrelevant
/// (both tick() and inactiveTick() routes die in the Mob.tick guard), so
/// the check short-circuits to `true` through a pure NmMap probe.
const ACTIVATION_CLASS: &str = "io/papermc/paper/entity/activation/ActivationRange";
const CONVERSION_TRACKER_CLASS: &str = "net/minecraft/world/entity/ConversionTracker";
// B27: the SIT_N belt-mirror probe class — the COMPLETE size-mutator census
// (the raw-byte scan of all 10768 classes of the mojang-mapped 26.3 jar)
// pinned EVERY trackedSteps mutation to this class: List.add @ addStep and
// List.clear @ clear, no escape, no subclass, no reflection-by-name. The
// two prefix probes poison the row's SITAL+SITN stamp on any mutation —
// the Java mirror read is sound exactly while these probes own the class.
const SIT_TRACKER_CLASS: &str = "net/minecraft/world/entity/SteppedInterpolationTracker";
// B23/T1: the syncVelocity true-writer census classes (the javap putfield
// audit of the shipped paper-26.3 build 262 — every putfield syncVelocity
// in the jar, paper patches and the CraftBukkit API layer included). Each
// class gets a prefix probe on the exact method whose body writes `true`;
// a weave refusal anywhere disarms the word table (svWordScheme=0) — a bare
// writer without its bit can never exist while the reads trust the bits.
const PRIMED_TNT_CLASS: &str = "net/minecraft/world/entity/item/PrimedTnt";
const RAVAGER_CLASS: &str = "net/minecraft/world/entity/monster/Ravager";
const HOGLIN_BASE_CLASS: &str = "net/minecraft/world/entity/monster/hoglin/HoglinBase";
const APPLY_IMPULSE_CLASS: &str =
    "net/minecraft/world/item/enchantment/effects/ApplyEntityImpulse";
const CRAFT_PLAYER_CLASS: &str = "org/bukkit/craftbukkit/entity/CraftPlayer";
/// b76: the flushStep mirror target — the per-Entity inside-block-effect
/// collector (the f139 1M ON map: flushStep self 4.30% + EnumMap.get 1.37%
/// (100% inside flushStep) + Arrays.copyOf 0.48% (100% flushStep addAll
/// churn) = 6.15% killable, ALL of it the ItemEntity.tick protocol).
const STEP_COLLECTOR_CLASS: &str =
    "net/minecraft/world/entity/InsideBlockEffectApplier$StepBasedCollector";
const SENSING_CLASS: &str = "net/minecraft/world/entity/ai/sensing/Sensing";
const TRACKED_ENTITY_CLASS: &str = "net/minecraft/server/level/ChunkMap$TrackedEntity";
/// L30: the tracker-loop floor target — ChunkMap.newTrackerTick replace_body.
const CHUNKMAP_CLASS: &str = "net/minecraft/server/level/ChunkMap";
/// L163: the spawner-walk floor target — NaturalSpawner.createState replace_body.
/// The vanilla 5-arg createState walks getAllEntities() and for EVERY entity
/// runs the Mob-persistence gates + getType().getCategory() + the paperConfig
/// spawnReason gate; an ItemEntity always dies at the MISC category compare
/// (EntityType.ITEM's category is ctor-fixed), so the whole per-item body is
/// dead weight at items scale (4.3% self on items-100k, another few % of
/// getState/getCategory leaves on spread/mixed). The bridge is the byte-exact
/// transcription with ONE added pre-gate: `instanceof ItemEntity -> continue`
/// — value-exact because vanilla itself continues at the MISC compare.
const NATURALSPAWNER_CLASS: &str = "net/minecraft/world/level/NaturalSpawner";
/// wave15.4 (b53): the spawner-create-state ROSTER mirror target — the
/// moonrise EntityList (the accessibleEntities backing list). The javap
/// order contract (the CeHooks section header): getAllEntities() yields
/// the EntityList backing array in index order, add = append-at-count,
/// remove = swap-remove — so the mob subsequence depends on the FULL
/// add/remove history, and the roster is a FULL layout mirror maintained
/// by prefix probes on add/remove/clear (the only three mutators), the
/// walk serving the createState candidates off the candidate bitset in
/// the EXACT vanilla order (the sums bit-for-bit; the drift guard routes
/// the flight-proven L163 walk on any doubt).
const ENTITY_LIST_CLASS: &str = "ca/spottedleaf/moonrise/common/list/EntityList";
/// L171: the pickup canHold floor target — Inventory.canHold replace_body.
const INVENTORY_CLASS: &str = "net/minecraft/world/entity/player/Inventory";
// L36: the idle AI-control classes (nav/move/look early-out guards).
const NAVIGATION_CLASS: &str = "net/minecraft/world/entity/ai/navigation/PathNavigation";
const MOVE_CONTROL_CLASS: &str = "net/minecraft/world/entity/ai/control/MoveControl";
const LOOK_CONTROL_CLASS: &str = "net/minecraft/world/entity/ai/control/LookControl";
/// L62a: the empty-equipment floor target — EnchantmentHelper.tickEffects
/// early-return prefix (op-5 guard2 on the static; the baseTick
/// enchantment walk; 47.5% of the mobs leg's ImmutableList$ListItr
/// leaves). NOT a ReplaceBody: a replay into the woven static recurses
/// (the L62a parity lesson, 2026-11-02).
const ENCH_HELPER_CLASS: &str = "net/minecraft/world/item/enchantment/EnchantmentHelper";
const HOOKS_CLASS: &str = "dev/planeta9091/centities/CeHooks";
/// L38f: LivingEntity.die(DamageSource) — the cramming-audit freshness feed
/// (javap-verified 26.3 descriptor).
const DIE_DESC: &str = "(Lnet/minecraft/world/damagesource/DamageSource;)V";
/// The probe bridge signature shared by every Entity-receiver prefix probe.
const PROBE_ENTITY_DESC: &str = "(Lnet/minecraft/world/entity/Entity;)V";

// ---------------------------------------------------------------------------
// 4b.2a — zero-JNI steady state: the native side publishes every changed
// cell's id row into Java-visible arrays (CeHooks.ROWS). Java then serves
// small queries from those rows without crossing JNI at all.
//
// Row layout (one long[] per published cell, lazily allocated):
//   [0] = cell key (the SAME 64-bit packing centities_core uses)
//   [1] = (publish stamp << 11) | id_count   (count == ROW_SENTINEL = dense)
//   [2..] = entity ids homed in the cell at publish time
// Validity: row[0] == expected key AND row[1] >>> 11 == PUBLISH_SEQ.
// The stamp changes ONLY on n_reset (index dropped) — everything else keeps
// the invariant "stamp == seq implies row content is exact", which holds
// because every index change that alters a cell's id list marks the cell
// dirty, and dirty cells are republished under the SAME index mutex before
// the query runs (flush-merged), on the server thread.
// ---------------------------------------------------------------------------

const ROW_CAP: usize = 510; // cells denser than this are never published
const ROW_SENTINEL: i64 = 0x7FF; // count-field value marking a killed row
const DIRECT_CAP: usize = 1 << 16; // off-thread event queue bound

pub(crate) static INDEX: Mutex<Option<CeState>> = Mutex::new(None);

// L113 phantom-guard thresholds + the rebuild window. The caps sit far
// above every legitimate census (bench tops at 150k entities; the probe
// stream mirrors Java adds/removes 1:1) — crossing one is a burst.
const ENTITY_CAP: usize = 2_000_000;
const CELL_CAP: usize = 4_000_000;
/// L113c: the IdMap TABLE cap — the table only grows when DISTINCT entity
/// ids flow in; a bench never legitimately holds >2M distinct ids (bench
/// tops at 150k entities + respawn churn). The Nov 12 legs held ~11.7M
/// (the table reached 2^25 keys = 268MB + 134MB vals, retained forever
/// after the phantom ids were removed — backward-shift deletion never
/// shrinks the vector). Crossing the cap reclaims via clear + mirror.
const IDMAP_CAP: usize = 1 << 21;
/// L113b: the allocator-live cap — contains ANY retained-growth bug (the
/// Nov 12 CI legs died with ~12GB of module-side native heap). Crossing it
/// drops the index + push state and forces the mirror until repopulated;
/// the steady state never comes close (PushCore's 541MB of slot arrays +
/// a 150k-entity index ≈ 600MB).
const ALLOC_LIVE_CAP: u64 = 3_000_000_000;
static REBUILD_UNTIL_MS: AtomicI64 = AtomicI64::new(0);
static IDX_ENTITIES: AtomicU64 = AtomicU64::new(0);
pub static BAD_BATCH: AtomicU64 = AtomicU64::new(0);
pub static OUT_STORM_REFUSED: AtomicU64 = AtomicU64::new(0);
static IDX_CELLS: AtomicU64 = AtomicU64::new(0);
static ARMED: AtomicBool = AtomicBool::new(false);
static BRIDGE_READY: AtomicBool = AtomicBool::new(false);
static PATCHES_OK: AtomicU64 = AtomicU64::new(0);
static PATCHES_FAIL: AtomicU64 = AtomicU64::new(0);

/// Global ref of the Level class loader, captured once at arm time. Byte
/// hooks run inside JVMTI ClassFileLoadHook callbacks where class queries
/// (GetLoadedClasses etc.) are restricted — they must NEVER call find_class;
/// they resolve everything from this cached loader instead.
static LOADER: AtomicUsize = AtomicUsize::new(0);
/// Global ref of the DEFINED CeHooks class (the one the woven code calls).
pub(crate) static HOOKS_CLASS_GLOBAL: AtomicUsize = AtomicUsize::new(0);
/// Original class bytes seen at boot load (stash — hooks may not do heavy
/// work inside the ClassFileLoadHook callback).
static STASH: LazyLock<Mutex<HashMap<&'static str, Vec<u8>>>> =
    LazyLock::new(|| Mutex::new(HashMap::new()));
/// Precomputed rewrites, produced OUTSIDE any hook callback at arm time.
/// The Level.getEntities rewrite runs the Java ASM helper with
/// COMPUTE_FRAMES; ASM resolves common superclasses via loadClass — class
/// loading inside the callback re-enters the runtime's non-reentrant hook
/// registry and self-deadlocks. So: rewrite here, the hook just returns it.
static PRECOMPUTED: LazyLock<Mutex<HashMap<&'static str, Vec<u8>>>> =
    LazyLock::new(|| Mutex::new(HashMap::new()));

/// JNI surface of the Java row table, resolved once at arm time.
/// The raw JNI refs live as global refs for the process lifetime and are
/// dereferenced only inside attach scopes — Send is sound.
#[derive(Clone, Copy)]
struct PubInfo {
    rows: jni::jobject, // global ref of CeHooks.ROWS (long[][])
    cls: jni::jobject,  // global ref of CeHooks
    fid_pop: jni::jfieldID,
}
unsafe impl Send for PubInfo {}

static PUB_INFO: Mutex<Option<PubInfo>> = Mutex::new(None);
/// Stamp the next publisher instance uses; n_reset bumps it past everything
/// ever published so stale rows can never validate again.
static NEXT_SEQ: AtomicI64 = AtomicI64::new(1);

/// Off-thread probe events (worldgen workers spawning entities). They are
/// QUEUED and drained by the next server-thread apply (n_query/n_flush) —
/// the index and the published rows stay single-thread-writer, and the
/// drain-before-query discipline keeps the flush-in-query window.
enum DirEv {
    Upsert {
        id: i64,
        wid: u16,
        b: centities_core::Aabb,
    },
    Remove {
        id: i64,
    },
}
static DIRECT_Q: Mutex<Vec<DirEv>> = Mutex::new(Vec::new());

struct Publisher {
    info: Option<PubInfo>, // None = publishing disabled (arm incomplete / JNI error)
    dirty: Vec<u32>,
    in_dirty: Vec<bool>, // parallel to the index's cell ids
    dense: Vec<bool>,    // sticky: cells that ever exceeded ROW_CAP
    oversize_changed: bool,
    buf: Vec<i64>, // row write scratch (2 + ROW_CAP)
    ids: Vec<i64>, // cell_scan scratch
    seq: i64,      // stamp this publisher instance writes into rows
}

struct CeState {
    idx: centities_core::EntityIndex,
    /// L12: pushable-only index + the per-entity push mirror (the kernel's
    /// arena). Fed by the same probe batches, read by nativePush.
    pidx: centities_core::EntityIndex,
    push: pushcore::PushCore,
    p: Publisher,
    items: Option<itemcore::ItemCore>,
}

pub(crate) fn new_state() -> CeState {
    CeState {
        idx: centities_core::EntityIndex::new(),
        pidx: centities_core::EntityIndex::new(),
        push: pushcore::PushCore::new(),
        items: None,
        p: Publisher {
            info: PUB_INFO.lock().ok().and_then(|g| *g),
            dirty: Vec::new(),
            in_dirty: Vec::new(),
            dense: Vec::new(),
            oversize_changed: false,
            buf: Vec::new(),
            ids: Vec::new(),
            seq: NEXT_SEQ.load(Ordering::Acquire),
        },
    }
}

impl CeState {
    fn mark_dirty(&mut self, cell: u32) {
        let ci = cell as usize;
        if ci >= self.p.in_dirty.len() {
            self.p.in_dirty.resize(ci + 1, false);
            self.p.dense.resize(ci + 1, false);
        }
        if !self.p.in_dirty[ci] {
            self.p.in_dirty[ci] = true;
            self.p.dirty.push(cell);
        }
    }

    fn note_upsert(&mut self, ev: centities_core::UpsertEv) {
        use centities_core::UpsertEv as E;
        match ev {
            E::Same | E::OversizeSame => {}
            // L44c: a same-cell box change altered the packed row data — the
            // cell's row must be republished before the next row query (the
            // window pre-filter reads the publish-time intervals).
            E::BoxChanged { cell } => self.mark_dirty(cell),
            E::New {
                cell,
                from_oversize,
            } => {
                self.mark_dirty(cell);
                if from_oversize {
                    self.p.oversize_changed = true;
                }
            }
            E::Moved { old, new } => {
                self.mark_dirty(old);
                self.mark_dirty(new);
            }
            E::ToOversize { old } => {
                if let Some(c) = old {
                    self.mark_dirty(c);
                }
                self.p.oversize_changed = true;
            }
        }
    }

    fn note_remove(&mut self, ev: centities_core::RemoveEv) {
        use centities_core::RemoveEv as E;
        match ev {
            E::Absent => {}
            E::Normal { cell } => self.mark_dirty(cell),
            E::Oversize => self.p.oversize_changed = true,
        }
    }

    fn upsert(&mut self, id: i64, wid: u16, b: &centities_core::Aabb) {
        let ev = self.idx.upsert(id, wid, b);
        self.note_upsert(ev);
    }

    fn remove(&mut self, id: i64) {
        let ev = self.idx.remove(id);
        self.note_remove(ev);
    }
}

fn push_direct(ev: DirEv) {
    for _ in 0..20_000 {
        if let Ok(mut q) = DIRECT_Q.lock() {
            if q.len() < DIRECT_CAP {
                q.push(ev);
                return;
            }
        }
        std::thread::yield_now();
        std::thread::sleep(std::time::Duration::from_micros(200));
    }
    // Queue stuck (server thread not draining): fall back to a direct apply.
    // Correct for the index; the row may go briefly stale — only reachable
    // when queries are not happening anyway.
    let _ = with_state(|st| match ev {
        DirEv::Upsert { id, wid, b } => st.upsert(id, wid, &b),
        DirEv::Remove { id } => st.remove(id),
    });
}

fn drain_direct(st: &mut CeState) {
    let taken = match DIRECT_Q.lock() {
        Ok(mut q) => {
            if q.is_empty() {
                return;
            }
            std::mem::take(&mut *q)
        }
        Err(_) => return,
    };
    for ev in taken {
        match ev {
            DirEv::Upsert { id, wid, b } => {
                // L114: the off-thread probes ride the same sanity contract
                // as the batch (finite, min<=max, <=64 per axis) — a garbage
                // box lands in the oversize list and poisons every query.
                let sane = b.x0.is_finite()
                    && b.y0.is_finite()
                    && b.z0.is_finite()
                    && b.x1.is_finite()
                    && b.y1.is_finite()
                    && b.z1.is_finite()
                    && b.x1 >= b.x0
                    && b.y1 >= b.y0
                    && b.z1 >= b.z0
                    && (b.x1 - b.x0) <= 64.0
                    && (b.y1 - b.y0) <= 64.0
                    && (b.z1 - b.z0) <= 64.0;
                if sane {
                    st.upsert(id, wid, &b);
                } else {
                    BAD_BATCH.fetch_add(1, Ordering::Relaxed);
                }
            }
            DirEv::Remove { id } => st.remove(id),
        }
    }
}

fn with_state<R>(f: impl FnOnce(&mut CeState) -> R) -> Option<R> {
    let mut g = INDEX.lock().ok()?;
    let st = g.get_or_insert_with(new_state);
    Some(f(st))
}

#[inline]
fn row_slot(key: u64) -> i32 {
    // [wid:3][cx:10][cz:10] — must match CeHooks.rowQuery. Folding the world
    // into the slot keeps another dimension's cell from evicting this one's
    // row (observed: nether spawn-chunk entities at (0,0) ping-ponged the
    // overworld's row out of the slot on every publish).
    let wid = ((key >> 44) & 0xFFFF) as i32;
    let (cx, cz) = centities_core::key_coords(key);
    ((wid & 0x7) << 20) | (cx & 0x3FF) | ((cz & 0x3FF) << 10)
}

unsafe fn set_static_long(env: &JniEnv, cls: jni::jclass, fid: jni::jfieldID, v: i64) {
    let e = env.raw();
    let vt = *e;
    ((*vt).SetStaticLongField)(e, cls, fid, v);
}

unsafe fn set_static_int(env: &JniEnv, cls: jni::jclass, fid: jni::jfieldID, v: i32) {
    let e = env.raw();
    let vt = *e;
    ((*vt).SetStaticIntField)(e, cls, fid, v);
}

/// Publish every dirty cell's id row into the Java table. Runs ONLY on the
/// server thread, under the INDEX mutex, inside an existing JNI call — so
/// the server-thread Java readers need no synchronization, and no write
/// ever races a row read.
fn publish(env: &JniEnv, st: &mut CeState) {
    let Some(info) = st.p.info else { return };
    if st.p.dirty.is_empty() && !st.p.oversize_changed {
        return;
    }
    let cells = std::mem::take(&mut st.p.dirty);
    for c in &cells {
        let ci = *c as usize;
        if ci < st.p.in_dirty.len() {
            st.p.in_dirty[ci] = false;
        }
    }
    st.p.oversize_changed = false;
    let cls = info.cls as jni::jclass;
    let pop = st.idx.stats().oversize as i32;
    unsafe { set_static_int(env, cls, info.fid_pop, pop) };

    for cell in cells {
        let ci = cell as usize;
        if st.p.dense.get(ci).copied().unwrap_or(false) {
            continue; // killed rows stay killed; zero publish cost
        }
        let Some(key) = st.idx.cell_key_of(cell) else {
            continue;
        };
        // PARITY ORDER: the published row is served by rowQuery in row
        // order — bring the cell's physical layout to the vanilla
        // (chunkZ, chunkX, sectionY, seq) order first (versioned no-op
        // when the layout is already current).
        st.idx.ensure_order(cell);
        let slot = row_slot(key);
        // L4c windowed rows: entries carry a conservative packed x-interval
        // (id + xLo + xHi, 1/1024-block units, cell-relative) so the Java row
        // scan skips x-disjoint candidates without dereferencing the Entity.
        // See EntityIndex::cell_scan_packed for the conservativeness contract.
        let (count, overflow) = st.idx.cell_scan_packed(cell, &mut st.p.ids, ROW_CAP);
        if overflow {
            // sticky dense: kill any published row (Java sees the sentinel).
            // A cell that went dense BEFORE its first publish has a NULL slot
            // — the row path's null contract ("never occupied = empty cell")
            // would then answer an EMPTY candidate list for a cell holding
            // thousands of entities: every merge scan inside the pile
            // returned n=0, the merge survivors flipped (items t=159 971/1873,
            // mixed t=152 469/964 — run 40889274763), and the merges were
            // silently dropped. The sentinel MUST be visible: allocate the
            // row array when absent (the Java side reads count=0x7FF >
            // ROW_CAP -> rowBig -> the native path).
            if st.p.dense.len() <= ci {
                st.p.dense.resize(ci + 1, false);
            }
            st.p.dense[ci] = true;
            let mut row = env.get_object_array_element(info.rows as jni::jobjectArray, slot);
            if row.is_null() {
                match env.new_long_array((2 + ROW_CAP) as i32) {
                    Some(narr) => {
                        env.set_object_array_element(info.rows as jni::jobjectArray, slot, narr);
                        row = narr;
                    }
                    None => {
                        st.p.info = None; // OOM: publishing off for good
                        return;
                    }
                }
            }
            st.p.buf.resize(2 + ROW_CAP, 0);
            st.p.buf[0] = key as i64;
            st.p.buf[1] = (st.p.seq << 11) | ROW_SENTINEL;
            env.set_long_array_region(row as jni::jlongArray, 0, 2, &st.p.buf[..2]);
            continue;
        }
        st.p.buf.resize(2 + ROW_CAP, 0);
        st.p.buf[0] = key as i64;
        st.p.buf[1] = (st.p.seq << 11) | count as i64;
        for (k, id) in st.p.ids.iter().enumerate() {
            st.p.buf[2 + k] = *id;
        }
        let mut row = env.get_object_array_element(info.rows as jni::jobjectArray, slot);
        if row.is_null() {
            match env.new_long_array((2 + ROW_CAP) as i32) {
                Some(narr) => {
                    env.set_object_array_element(info.rows as jni::jobjectArray, slot, narr);
                    row = narr;
                }
                None => {
                    st.p.info = None; // OOM: publishing off for good
                    return;
                }
            }
        }
        env.set_long_array_region(
            row as jni::jlongArray,
            0,
            (2 + count) as i32,
            &st.p.buf[..2 + count],
        );
    }
    if env.exception_check() {
        env.exception_describe();
        env.exception_clear();
        st.p.info = None; // any JNI anomaly: publishing off, fast path stays exact
    }
}

// ---------------------------------------------------------------------------
// entry point
// ---------------------------------------------------------------------------

#[no_mangle]
pub unsafe extern "C" fn cplugin_init(
    api: *const CPluginApi,
    vm: JavaVmPtr,
    _options: *const c_char,
) -> i32 {
    cplug_sdk::init(api, vm);

    // Byte hooks fire at class load AND at our own retransform passes.
    cplug_sdk::hooks::register_bytes(LEVEL_CLASS, |_n, b| patch_level(b));
    cplug_sdk::hooks::register_bytes(CRAFT_ENTITY_CLASS, |_n, b| patch_craft_entity(b));
    cplug_sdk::hooks::register_bytes(ENTITY_CLASS, |_n, b| patch_entity(b));
    // b125: the BlockGetter scan-set pool hook — stashes the bytes pre-arm
    // (the interface loads with the first Level), serves the PRECOMPUTED
    // woven bytes post-arm (the patch_synched shape).
    cplug_sdk::hooks::register_bytes(BLOCKGETTER_CLASS, |_n, b| patch_blockgetter(b));
    // b127: the MinecraftServer save-funnel gate — the class loads at boot
    // (pre-arm on every boot), the stash/precompute/retransform dance
    // applies the head-insert at arm (the byte hook owns the late-load
    // case defensively).
    cplug_sdk::hooks::register_bytes(MINECRAFT_SERVER_CLASS, |_n, b| {
        patch_minecraft_server(b)
    });
    cplug_sdk::hooks::register_bytes(LOOKUP_CLASS, |_n, b| patch_lookup(b));
    // b22 CT: the ServerEntityLookup checkThread pass-through (the boundary
    // window skips the tautology tick-thread check for the module's own
    // applier walks; every OTHER caller keeps the exact vanilla body).
    cplug_sdk::hooks::register_bytes(SERVER_ENTITY_LOOKUP_CLASS, |_n, b| {
        patch_server_entity_lookup(b)
    });
    // b24 PFC: the NewChunkHolder updateCurrentState invalidation feed (the
    // ONLY runtime writer of currentFullChunkStatus — the census; the class
    // loads with the first chunks, the stash/precompute/retransform dance
    // mirrors the ServerEntityLookup one).
    cplug_sdk::hooks::register_bytes(NEW_CHUNK_HOLDER_CLASS, |_n, b| {
        patch_new_chunk_holder(b)
    });
    cplug_sdk::hooks::register_bytes(CHUNK_SLICES_CLASS, |_n, b| patch_chunk_slices(b));
    // b13 bl-hash: the BasicEntityList side-index (the has/add/remove triple).
    cplug_sdk::hooks::register_bytes(BASIC_LIST_CLASS, |_n, b| patch_basic_list(b));
    cplug_sdk::hooks::register_bytes(ITEM_ENTITY_CLASS, |_n, b| patch_item(b));
    // b15 edget floor: the SynchedEntityData accessor-read weave (the
    // stash/precompute/retransform dance — the class loads at boot).
    cplug_sdk::hooks::register_bytes(SYNCHED_CLASS, |_n, b| patch_synched(b));
    // b84 stand-epoch: the DataItem write-funnel probe (the stash/
    // precompute/retransform dance — the class loads with the first
    // entity construction, pre-arm on every bench boot).
    cplug_sdk::hooks::register_bytes(DATA_ITEM_CLASS, |_n, b| patch_data_item(b));
    cplug_sdk::hooks::register_bytes(SERVER_LEVEL_CLASS, |_n, b| patch_serverlevel(b));
    cplug_sdk::hooks::register_bytes(LIVING_ENTITY_CLASS, |_n, b| patch_livingentity(b));
    cplug_sdk::hooks::register_bytes(SERVER_ENTITY_CLASS, |_n, b| patch_serverentity(b));
    cplug_sdk::hooks::register_bytes(ENTITY_TICK_LIST_CLASS, |_n, b| patch_entityticklist(b));
    cplug_sdk::hooks::register_bytes(GOAL_SELECTOR_CLASS, |_n, b| patch_goalselector(b));
    cplug_sdk::hooks::register_bytes(MOB_CLASS, |_n, b| patch_mob(b));
    cplug_sdk::hooks::register_bytes(ACTIVATION_CLASS, |_n, b| patch_activation(b));
    cplug_sdk::hooks::register_bytes(ZOMBIE_CLASS, |_n, b| patch_zombie_family(b, ZOMBIE_CLASS));
    cplug_sdk::hooks::register_bytes(ZOMBIE_VILLAGER_CLASS, |_n, b| {
        patch_zombie_family(b, ZOMBIE_VILLAGER_CLASS)
    });
    cplug_sdk::hooks::register_bytes(CONVERSION_TRACKER_CLASS, |_n, b| patch_conversion(b));
    cplug_sdk::hooks::register_bytes(TRACKED_ENTITY_CLASS, |_n, b| patch_trackedentity(b));
    cplug_sdk::hooks::register_bytes(CHUNKMAP_CLASS, |_n, b| patch_chunkmap(b));
    cplug_sdk::hooks::register_bytes(NATURALSPAWNER_CLASS, |_n, b| patch_naturalspawner(b));
    // wave15.4 (b53): the EntityList roster mirror probes (the class loads
    // at boot — the stash/precompute/retransform dance).
    cplug_sdk::hooks::register_bytes(ENTITY_LIST_CLASS, |_n, b| patch_entity_list(b));
    cplug_sdk::hooks::register_bytes(INVENTORY_CLASS, |_n, b| patch_inventory(b));
    // B23/T1: the syncVelocity census probes — the lazy classes (TNT,
    // Ravager, HoglinBase, ApplyEntityImpulse) and the CraftPlayer wrapper.
    for spec in SV_PROBES_LAZY.iter() {
        let spec: &'static SvProbe = spec;
        cplug_sdk::hooks::register_bytes(spec.class, move |_n, b| {
            patch_sv_probe(b, spec)
        });
    }
    cplug_sdk::hooks::register_bytes(CRAFT_PLAYER_CLASS, |_n, b| {
        patch_craft_player(b)
    });
    // b76: the flushStep mirror — the collector loads with the first Entity
    // construction (pre-arm on every bench boot: the world spawn precedes
    // the kernel-ready arm; the verifier block owns a post-arm first load).
    cplug_sdk::hooks::register_bytes(STEP_COLLECTOR_CLASS, |_n, b| {
        patch_step_collector(b)
    });
    // B27: the SIT_N belt-mirror probes — the poison prefixes on the
    // tracker's ONLY two size mutators (the census: addStep + clear).
    cplug_sdk::hooks::register_bytes(SIT_TRACKER_CLASS, |_n, b| {
        patch_sit_tracker(b)
    });
    cplug_sdk::hooks::register_bytes(SENSING_CLASS, |_n, b| patch_sensing(b));
    cplug_sdk::hooks::register_bytes(NAVIGATION_CLASS, |_n, b| patch_navigation(b));
    cplug_sdk::hooks::register_bytes(MOVE_CONTROL_CLASS, |_n, b| patch_movecontrol(b));
    cplug_sdk::hooks::register_bytes(LOOK_CONTROL_CLASS, |_n, b| patch_lookcontrol(b));
    cplug_sdk::hooks::register_bytes(ENCH_HELPER_CLASS, |_n, b| patch_ench(b));

    // When the first ServerLevel exists: define bridge + natives, then
    // retransform the targets and arm.
    cplug_sdk::on_kernel_ready("net/minecraft/server/level/ServerLevel", || {
        std::thread::spawn(arm_module);
    });

    // NOTE: never call cplug_sdk::log::info here — cplugin_init may run on a
    // fresh native thread during Agent_OnLoad, before the VM heap exists;
    // AttachCurrentThread at that point SIGSEGVs (TLAB init on null heap).
    // Plain stderr is safe; after kernel-ready the VM is fully initialized.
    eprintln!("[c-entities] module init: hooks registered, waiting for kernel");
    0
}

// ---------------------------------------------------------------------------
// arming
// ---------------------------------------------------------------------------

// ---------------------------------------------------------------------------
// L36 — idle AI-control guards (nav/move/look early-outs).
//
// Three INDEPENDENT no-arg-instance-method guards (op-4, receiver-as-local-0
// — the tickEffects lesson): PathNavigation.tick / MoveControl.tick /
// LookControl.tick. The Java checks (navIdle$/moveIdle$/lookIdle$) return
// true only when the javap-proven no-op conditions hold; any doubt routes
// the exact vanilla body. A refusal of one guard keeps the other two.
// ---------------------------------------------------------------------------

static SP_WOVEN: AtomicBool = AtomicBool::new(false);
static SP_DECLINED: AtomicBool = AtomicBool::new(false);
// wave15.4 (b53): the EntityList roster mirror gate state (the weave is
// all-or-nothing on the three probes; a decline keeps vanilla forever).
static EL_WOVEN: AtomicBool = AtomicBool::new(false);
static EL_DECLINED: AtomicBool = AtomicBool::new(false);
// B23/T1: the syncVelocity word-table gate state — WANTED (the census is
// enabled), DISARMED (a refusal anywhere killed the layer for the run).
static SV_WANTED: AtomicBool = AtomicBool::new(true);
static SV_DISARMED: AtomicBool = AtomicBool::new(false);
static NAV_WOVEN: AtomicBool = AtomicBool::new(false);
static NAV_DECLINED: AtomicBool = AtomicBool::new(false);
static MOVE_WOVEN: AtomicBool = AtomicBool::new(false);
static MOVE_DECLINED: AtomicBool = AtomicBool::new(false);
static LOOK_WOVEN: AtomicBool = AtomicBool::new(false);
static LOOK_DECLINED: AtomicBool = AtomicBool::new(false);
static ACT_WOVEN: AtomicBool = AtomicBool::new(false);
static ACT_DECLINED: AtomicBool = AtomicBool::new(false);
// b178: the ACTIVATION ENTITY-SURFACE SERVE weave state (the second stage
// of the ActivationRange precompute chain — the checkIfActive guard stays
// stage 1; the AENT replace_body lands UNCONDITIONALLY — the env gates
// the serve at runtime, the passive-token contract).
static AENT_WOVEN: AtomicBool = AtomicBool::new(false);
static AENT_DECLINED: AtomicBool = AtomicBool::new(false);
// b22 CT: the boundary-window checkThread pass-through gate state.
static CT_WOVEN: AtomicBool = AtomicBool::new(false);
static CT_DECLINED: AtomicBool = AtomicBool::new(false);
// b24 PFC: the pushFlags chunk-flag cache gate state (the updateCurrentState
// invalidation feed + the isCollidable cache bridge; the cache itself is
// Java-side, tick-thread-only).
static PFC_WOVEN: AtomicBool = AtomicBool::new(false);
static PFC_DECLINED: AtomicBool = AtomicBool::new(false);

fn patch_navigation(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_idle_inner(bytes, NAVIGATION_CLASS, &NAV_WOVEN))
        .ok()
        .flatten()
}

fn patch_movecontrol(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_idle_inner(bytes, MOVE_CONTROL_CLASS, &MOVE_WOVEN))
        .ok()
        .flatten()
}

fn patch_lookcontrol(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_idle_inner(bytes, LOOK_CONTROL_CLASS, &LOOK_WOVEN))
        .ok()
        .flatten()
}

/// N2-M1.8b: the activation gate byte hook — same stash-or-serve contract.
fn patch_activation(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_idle_inner(bytes, ACTIVATION_CLASS, &ACT_WOVEN))
        .ok()
        .flatten()
}

fn patch_idle_inner(bytes: &[u8], cls: &'static str, woven: &AtomicBool) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        let mut st = STASH.lock().ok()?;
        st.entry(cls).or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED.lock().ok()?.get(cls).cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            Some(b)
        }
        _ if !woven.load(Ordering::Acquire) => {
            // post-arm load (or a pending precompute) — stash for the
            // verifier's deferred weave, keep the class vanilla meanwhile.
            let mut st = STASH.lock().ok()?;
            st.entry(cls).or_insert_with(|| bytes.to_vec());
            None
        }
        _ => None,
    }
}

fn precompute_idle_controls(loader: jni::jobject) {
    // (class, woven, declined, java check name, java check desc, init, ok flag,
    //  log label). Each entry is fully independent.
    type IdleSpec = (
        &'static str,
        &'static AtomicBool,
        &'static AtomicBool,
        &'static str,
        &'static str,
        &'static str,
        &'static str,
        &'static str,
    );
    let specs: [IdleSpec; 3] = [
        (
            NAVIGATION_CLASS,
            &NAV_WOVEN,
            &NAV_DECLINED,
            "navIdle$",
            "(Lnet/minecraft/world/entity/ai/navigation/PathNavigation;)Z",
            "initNavHandles",
            "NAV_HANDLES_OK",
            "navIdle",
        ),
        (
            MOVE_CONTROL_CLASS,
            &MOVE_WOVEN,
            &MOVE_DECLINED,
            "moveIdle$",
            "(Lnet/minecraft/world/entity/ai/control/MoveControl;)Z",
            "initMoveHandles",
            "MOVE_HANDLES_OK",
            "moveIdle",
        ),
        (
            LOOK_CONTROL_CLASS,
            &LOOK_WOVEN,
            &LOOK_DECLINED,
            "lookIdle$",
            "(Lnet/minecraft/world/entity/ai/control/LookControl;)Z",
            "initLookHandles",
            "LOOK_HANDLES_OK",
            "lookIdle",
        ),
    ];
    for (cls, woven, declined, check_name, check_desc, init, ok_flag, label) in specs {
        if woven.load(Ordering::Acquire) || declined.load(Ordering::Acquire) {
            continue;
        }
        // Property kill switch (the CeHooks FLAG_ON static is folded at class
        // init from the same property — this read just mirrors the decision
        // in the rust log).
        let flag_field = match label {
            "navIdle" => "NAV_FLAG_ON",
            "moveIdle" => "MOVE_FLAG_ON",
            _ => "LOOK_FLAG_ON",
        };
        if read_java_flag(flag_field) != Some(true) {
            declined.store(true, Ordering::Release);
            cplug_sdk::log::info(&format!(
                "[c-entities] {label} guard disabled (property) — vanilla kept"
            ));
            continue;
        }
        if prove_handles(init, ok_flag) != Some(true) {
            declined.store(true, Ordering::Release);
            cplug_sdk::log::info(&format!(
                "[c-entities] {label} guard handle probe failed — vanilla kept"
            ));
            continue;
        }
        let Some(bytes) = STASH.lock().ok().and_then(|mut s| s.remove(cls)) else {
            // not loaded yet — leave UNDECIDED (the verifier retries when
            // the class loads); never decline on a missing stash.
            continue;
        };
        let spec = cplug_sdk::asm::EarlyReturnGuard {
            method_name: "tick",
            method_desc: "()V",
            check_class: HOOKS_CLASS,
            check_name,
            check_desc,
        };
        let patched = cplug_sdk::jni_util::with_attached(|env| {
            cplug_sdk::asm::insert_early_return_guard(env, loader, &bytes, &spec)
        });
        match patched {
            Some(Some(b)) if !b.is_empty() => {
                if let Ok(mut pc) = PRECOMPUTED.lock() {
                    pc.insert(cls, b);
                }
                woven.store(true, Ordering::Release);
                cplug_sdk::log::info(&format!("[c-entities] precomputed {label} idle guard"));
            }
            _ => {
                declined.store(true, Ordering::Release);
                cplug_sdk::log::info(&format!(
                    "[c-entities] FAILED to precompute {label} guard — vanilla kept"
                ));
            }
        }
    }
}

/// N2-M1.8b: the activation-gate weave — natives-only (the same gate as the
/// zombie family: CE_NATIVE_MOB=1 without centities.mobAi). One op-4 guard
/// at the head of `checkIfActive(Entity)Z`: `nativeMobTracked(Entity)Z` is a
/// PURE NmMap probe (no classification, no counters — the sight semantics
/// stay pinned to the tick route). `true` -> the method returns `true`
/// (active) -> vanilla proceeds to entity.tick() -> the Mob.tick guard
/// already kills that body; `false` -> the vanilla body runs unchanged for
/// every non-native entity.
///
/// b178: the function is now a TWO-STAGE chain on ONE stash take (the
/// precompute_level chain pattern — a stage refusal keeps the EARLIER
/// stage's weave):
///   stage 1 = the N2-M1.8b checkIfActive guard (the era-gated legacy —
///     natives-only without mob_ai; its decline no longer blocks stage 2);
///   stage 2 = the QUEUE-178 item (1) AENT replace_body — the
///     activateEntities(Level) bridge (the ROUTER-INVISIBLE activation
///     serve; the b117 closure's named form). The stage lands
///     UNCONDITIONALLY — the CE_AENT env gates the serve at runtime (the
///     bridge's first line routes the exact vanilla replica when unset),
///     the passive-token contract (the TT_ON/ISRV_ON precedent). The
///     PRECOMPUTED entry carries whatever landed — the byte hook serves
///     it at the retransform and owns the late-load case.
fn precompute_activation(loader: jni::jobject) {
    let guard_done = ACT_WOVEN.load(Ordering::Acquire)
        || ACT_DECLINED.load(Ordering::Acquire);
    let aent_done = AENT_WOVEN.load(Ordering::Acquire)
        || AENT_DECLINED.load(Ordering::Acquire);
    if guard_done && aent_done {
        return;
    }
    let Some(bytes) = STASH.lock().ok().and_then(|mut s| s.remove(ACTIVATION_CLASS)) else {
        // not loaded yet — UNDECIDED (the verifier retries on the class load)
        cplug_sdk::log::info(
            "[c-entities] ActivationRange not stashed yet — activation chain deferred to the verifier",
        );
        return;
    };
    // stage 1: the checkIfActive guard (the era-gated legacy). A decline
    // FALLS THROUGH to stage 2 (the stash bytes survive — the b178 AENT
    // weave must land in BOTH era shapes; the early return here was the
    // b178-rc1 defect: the guard's decline ate the stash and the chain
    // retried on an empty stash forever — "deferred to the verifier").
    let mut woven: Option<Vec<u8>> = None;
    if !guard_done {
        let native_mob = read_java_flag("NATIVE_MOB_ON_INIT") == Some(true);
        let mob_ai = read_java_flag("MOB_AI_ON_INIT") == Some(true);
        if !native_mob || mob_ai {
            ACT_DECLINED.store(true, Ordering::Release);
        } else {
            let spec = cplug_sdk::asm::EarlyReturnGuard {
                method_name: "checkIfActive",
                method_desc: "(Lnet/minecraft/world/entity/Entity;)Z",
                check_class: HOOKS_CLASS,
                check_name: "nativeMobTracked",
                check_desc: "(Lnet/minecraft/world/entity/Entity;)Z",
            };
            let patched = cplug_sdk::jni_util::with_attached(|env| {
                cplug_sdk::asm::insert_early_return_guard(env, loader, &bytes, &spec)
            });
            match patched {
                Some(Some(b)) if !b.is_empty() => {
                    ACT_WOVEN.store(true, Ordering::Release);
                    cplug_sdk::log::info(
                        "[c-entities] precomputed activation gate (native fast-active)",
                    );
                    woven = Some(b);
                }
                _ => {
                    ACT_DECLINED.store(true, Ordering::Release);
                    cplug_sdk::log::info(
                        "[c-entities] FAILED to precompute the activation gate — vanilla kept",
                    );
                }
            }
        }
    }
    // stage 2: the AENT replace_body — on the GUARDED bytes when stage 1
    // landed, on the ORIGINAL bytes otherwise (the stash was consumed
    // once — the chain composes in-place).
    if !aent_done {
        let base: Option<Vec<u8>> = match woven.take() {
            Some(b) => Some(b),
            None => {
                // stage 1 declined or already decided: the PRECOMPUTED
                // bytes (a previous entry's woven shape — the guard may
                // live inside) beat the stash's ORIGINAL bytes (weaving
                // on the originals would REPLACE the guard weave — the
                // silent lose-the-guard class)
                let pre = PRECOMPUTED
                    .lock()
                    .ok()
                    .and_then(|pc| pc.get(ACTIVATION_CLASS).cloned());
                match pre {
                    Some(b) if !b.is_empty() => Some(b),
                    _ => {
                        if AENT_DECLINED.load(Ordering::Acquire) {
                            None
                        } else {
                            Some(bytes)
                        }
                    }
                }
            }
        };
        let Some(base) = base else { return };
        match cplug_sdk::jni_util::with_attached(|env| {
            cplug_sdk::asm::replace_body(env, loader, &base, &aent_spec())
        }) {
            Some(Some(b2)) if !b2.is_empty() => {
                if let Ok(mut pc) = PRECOMPUTED.lock() {
                    pc.insert(ACTIVATION_CLASS, b2);
                }
                AENT_WOVEN.store(true, Ordering::Release);
                cplug_sdk::log::info(
                    "[c-entities] precomputed aent serve (activateEntities -> bridge)",
                );
            }
            _ => {
                AENT_DECLINED.store(true, Ordering::Release);
                cplug_sdk::log::info(
                    "[c-entities] FAILED to precompute the aent serve — vanilla kept",
                );
            }
        }
    }
}

// ---------------------------------------------------------------------------
// b130 THE PAGE-FAULT CENSUS (queue-172 rank 1 — the invisible-class diet):
// the per-thread fault counters ride procfs (/proc/self/task/<tid>/stat —
// getrusage(RUSAGE_THREAD) sees ONLY the calling thread; the census needs
// the tick thread, every worker, the GC and IO threads) sampled at the
// FIXED 500ms cadence (Instant-anchored — no drift accumulation; the
// b128 cadence method: the console prints drift ±0.5s against the judge
// cumsum, so the w-index × 2s window IS the census axis and the fault
// cadence CO-RANKS with the tick (40 ticks/window), GC (2.56s ≈ 1.28w)
// and join (2.19s ≈ 1.1w) cadences instead of any tick-precise binding).
// The deltas are per-tid (minflt/majflt/utime+stime jiffies), the window
// aggregate merges tids by comm (top-6 by majf*8+minf on the line, the
// faultless cohort counted in zero=). The sampler meters ITSELF (its tid
// rides the census as "ce-pgf") — the read tax stays visible. The line:
//   [c-entities] PGF w=N n=<threads> minf=D majf=D cpuMs=D thr=name:mf/Mf/cpu;...; zero=K
// CE_PGF=1 opt-in (the b115/b120/b122 consultable precedent); unset/0 =
// the exact pre-b130 shape — no thread, no reads, no lines; parity
// bit-identical (the parity flights never set CE_PGF). Zero JNI additions
// (the JNI-WIRE GUARD untouched) — pure procfs, behavior-neutral.
// ---------------------------------------------------------------------------

static PGF_ARMED: AtomicBool = AtomicBool::new(false);

/// The stat parser (pure — unit-tested below): after the LAST ')' the
/// fields are state ppid pgrp session tty tpgid flags minflt cminflt
/// majflt cmajflt utime stime ... (proc(5) — minflt is the 10th, majflt
/// the 12th, utime the 14th, stime the 15th column of the full line).
/// Returns (minflt, majflt, utime+stime jiffies).
fn pgf_parse_stat(stat: &str) -> Option<(u64, u64, u64)> {
    let rp = stat.rfind(')')?;
    let rest = &stat[stat[..rp].len() + 1..];
    let (mut minf, mut majf, mut cj) = (0u64, 0u64, 0u64);
    for (i, f) in rest.split_ascii_whitespace().enumerate() {
        match i {
            7 => minf = f.parse::<u64>().unwrap_or(0),
            9 => majf = f.parse::<u64>().unwrap_or(0),
            11 | 12 => cj += f.parse::<u64>().unwrap_or(0),
            _ => {}
        }
        if i >= 12 {
            break;
        }
    }
    Some((minf, majf, cj))
}

/// One thread snapshot: (comm, minflt, majflt, utime+stime jiffies).
fn pgf_thread_snap(tid: u32) -> Option<(String, u64, u64, u64)> {
    let stat = std::fs::read_to_string(format!("/proc/self/task/{tid}/stat")).ok()?;
    let (minf, majf, cj) = pgf_parse_stat(&stat)?;
    let name = std::fs::read_to_string(format!("/proc/self/task/{tid}/comm"))
        .map(|s| s.trim().to_string())
        .unwrap_or_else(|_| format!("tid{tid}"));
    Some((name, minf, majf, cj))
}

#[cfg(test)]
mod pgf_tests {
    use super::*;

    #[test]
    fn pgf_stat_field_indices_are_proc5_exact() {
        // comm embeds a space AND a ')'; after it: state(0) ppid(1) pgrp(2)
        // session(3) tty(4) tpgid(5) flags(6) minflt(7) cminflt(8)
        // majflt(9) cmajflt(10) utime(11) stime(12) — the synthetic line
        // carries 111/222/333/444 so a shifted index reads a wrong number.
        let line = "1234 (Server threa)d #1) S 1 2 3 4 5 6 111 0 222 0 333 444 0 0 extra\n";
        let (mf, mj, cj) = pgf_parse_stat(line).expect("parse");
        assert_eq!(mf, 111, "minflt index");
        assert_eq!(mj, 222, "majflt index");
        assert_eq!(cj, 333 + 444, "utime+stime index");
        // a truncated line (the read raced the thread death) still parses
        let short = "55 (w) R 1 2 3 4 5 6 9\n";
        let (mf2, mj2, cj2) = pgf_parse_stat(short).expect("parse short");
        assert_eq!((mf2, mj2, cj2), (9, 0, 0), "missing fields default 0");
    }

    #[test]
    fn pgf_thread_snap_parses_a_live_thread() {
        let ent = std::fs::read_dir("/proc/self/task")
            .expect("procfs")
            .next()
            .expect("a live thread")
            .expect("readdir");
        let tid: u32 = ent.file_name().to_string_lossy().parse().expect("tid");
        let (name, _minf, _majf, cj) = pgf_thread_snap(tid).expect("stat");
        assert!(!name.is_empty(), "comm empty");
        assert!(
            name.len() <= 15,
            "comm longer than the kernel 15-char bound: {name}"
        );
        assert!(cj < 100_000_000, "jiffies implausible: {cj}");
    }
}

/// The census loop: fixed-rate 500ms samples, 2s window aggregates, ONE log
/// line per window through the kernel logger. Exits on a procfs read
/// failure (the honest dead census beats a spinning one) — the series just
/// stops in the log. Counter-wrap/replace guards: a tid whose counters
/// went backwards is skipped for that sample (never negative deltas).
fn pgf_sampler() {
    const SAMPLE_MS: u64 = 500;
    const WIN_SAMPLES: u64 = 4;
    use std::collections::HashMap;
    let mut prev: HashMap<u32, (u64, u64, u64)> = HashMap::new();
    let mut win: HashMap<String, (u64, u64, u64)> = HashMap::new();
    let mut samples = 0u64;
    let t0 = std::time::Instant::now();
    loop {
        samples += 1;
        let target = t0 + std::time::Duration::from_millis(samples * SAMPLE_MS);
        let now = std::time::Instant::now();
        if target > now {
            std::thread::sleep(target - now);
        }
        // fell behind: no spin-catch-up — the next target already slid
        // (the axis degrades to a coarser cadence, it never skips ahead).
        let mut cur: HashMap<u32, (String, u64, u64, u64)> = HashMap::new();
        let dir = match std::fs::read_dir("/proc/self/task") {
            Ok(d) => d,
            Err(e) => {
                cplug_sdk::log::info(&format!(
                    "[c-entities] PGF procfs read failed ({e}) — census stops at w={}",
                    samples / WIN_SAMPLES
                ));
                return;
            }
        };
        for ent in dir.flatten() {
            let tid: u32 = match ent.file_name().to_string_lossy().parse() {
                Ok(t) => t,
                Err(_) => continue,
            };
            if let Some((name, mf, mj, cj)) = pgf_thread_snap(tid) {
                cur.insert(tid, (name, mf, mj, cj));
            }
        }
        if samples == 1 {
            prev = cur.into_iter().map(|(k, (_, a, b, c))| (k, (a, b, c))).collect();
            continue; // the baseline sample — deltas start at w=1
        }
        for (tid, (name, mf, mj, cj)) in &cur {
            let (pmf, pmj, pcj) = prev.get(tid).copied().unwrap_or((0, 0, 0));
            if *mf < pmf || *mj < pmj || *cj < pcj {
                continue; // wrap/replace — skip the sample
            }
            let e = win
                .entry(name.replace(';', "_").replace(':', "_"))
                .or_insert((0, 0, 0));
            e.0 += mf - pmf;
            e.1 += mj - pmj;
            e.2 += cj - pcj;
        }
        prev = cur.into_iter().map(|(k, (_, a, b, c))| (k, (a, b, c))).collect();
        if samples % WIN_SAMPLES == 0 {
            let (mut tm, mut tmj, mut tc) = (0u64, 0u64, 0u64);
            for v in win.values() {
                tm += v.0;
                tmj += v.1;
                tc += v.2;
            }
            let mut rows: Vec<(&String, &(u64, u64, u64))> =
                win.iter().filter(|(_, v)| v.0 + v.1 > 0).collect();
            rows.sort_by_key(|(_, v)| std::cmp::Reverse((v.1 * 8 + v.0, v.2)));
            let mut body = String::new();
            for (n, v) in rows.iter().take(6) {
                body.push_str(&format!(
                    "{}:{}/{}/{};",
                    n,
                    v.0,
                    v.1,
                    v.2 * 10 // jiffies (100Hz) -> ms
                ));
            }
            body.pop(); // the trailing ';'
            let zero = win.values().filter(|v| v.0 == 0 && v.1 == 0).count();
            cplug_sdk::log::info(&format!(
                "[c-entities] PGF w={} n={} minf={} majf={} cpuMs={} thr={} zero={}",
                samples / WIN_SAMPLES,
                win.len(),
                tm,
                tmj,
                tc * 10,
                body,
                zero
            ));
            // b131 v2: the CPU-RANKED line (the b130 lesson — the PGF body
            // lists only FAULTING threads, the CPU-busy faultless cohort
            // (the steady-state tick thread!) was invisible per-thread and
            // only the totals carried it): the same window aggregate,
            // ranked by cpu desc, top-6, zero-fault threads INCLUDED.
            //   [c-entities] PGFC w=N cpuMs=D thr=name:cpu;...; idle=K
            // (idle = the threads with zero CPU in the window).
            let mut crows: Vec<(&String, &(u64, u64, u64))> =
                win.iter().filter(|(_, v)| v.2 > 0).collect();
            crows.sort_by_key(|(_, v)| std::cmp::Reverse(v.2));
            let mut cbody = String::new();
            for (n, v) in crows.iter().take(6) {
                cbody.push_str(&format!("{}:{};", n, v.2 * 10));
            }
            cbody.pop(); // the trailing ';'
            let idle = win.values().filter(|v| v.2 == 0).count();
            cplug_sdk::log::info(&format!(
                "[c-entities] PGFC w={} cpuMs={} thr={} idle={}",
                samples / WIN_SAMPLES,
                tc * 10,
                cbody,
                idle
            ));
            win.clear();
        }
    }
}

fn arm_module() {
    // define_bridge returns (GLOBAL ref of the Level class loader, GLOBAL ref
    // of the defined CeHooks class). Arming MUST go through the exact class
    // object define_class returned: resolving CeHooks again via FindClass can
    // land on a DIFFERENT loader's copy (kernel/paperclip loader labyrinths),
    // arming a class the woven code never calls — the module silently stays
    // vanilla (observed 2026-10-19: ARMED logged, every query mirrored).
    let Some(Some((loader, hooks_cls))) = cplug_sdk::jni_util::with_attached(define_bridge) else {
        cplug_sdk::log::info("[c-entities] arm: bridge setup failed — staying vanilla");
        return;
    };
    LOADER.store(loader as usize, Ordering::Release);
    HOOKS_CLASS_GLOBAL.store(hooks_cls as usize, Ordering::Release);

    // Precompute the Level.getEntities rewrite OUTSIDE any ClassFileLoadHook
    // callback: replace_body runs the Java ASM helper with COMPUTE_FRAMES,
    // which resolves common superclasses via loadClass — class loading inside
    // the callback self-deadlocks the runtime's non-reentrant hook registry.
    // Uses the bytes stashed by the boot-time hook.
    precompute_level(loader);
    force_init_item_entity_raw(loader);
    precompute_item(loader);
    precompute_craft_entity(loader);
    precompute_serverlevel(loader);
    // b24 PFC: the NewChunkHolder invalidation feed FIRST — the
    // LivingEntity.isCollidable cache weave below gates on PFC_WOVEN (no
    // dead bridge: the b22 lesson — a guard paid on every call must buy
    // something). The class loads with the first chunks (pre-arm on every
    // bench boot); the verifier block owns the late-load case.
    precompute_new_chunk_holder(loader);
    precompute_livingentity(loader);
    precompute_serverentity(loader);
    precompute_entityticklist(loader);
    precompute_entity(loader);
    // b125: the BlockGetter scan-set pool (the interface loads with the
    // first Level — usually BEFORE the arm; the byte hook owns the
    // late-load case).
    precompute_blockgetter(loader);
    // b127: the MinecraftServer save-gate (the class loads at boot —
    // pre-arm; the stash/precompute/retransform dance; the byte hook owns
    // the late-load case defensively).
    precompute_minecraft_server(loader);
    precompute_goalselector(loader);
    precompute_mob(loader);
    precompute_zombie_family(loader, ZOMBIE_CLASS);
    precompute_zombie_family(loader, ZOMBIE_VILLAGER_CLASS);
    precompute_conversion(loader);
    precompute_sensing(loader);
    precompute_idle_controls(loader);
    precompute_activation(loader);
    precompute_trackedentity(loader);
    // b78: the updatePlayer range skip rides the TT-guarded bytes — the
    // arm order is load-bearing (the skip weaves ON TOP of whatever the
    // TT stage produced, the verifier owns the late-load retry).
    precompute_tracked_skip(loader);
    // b140: THE WIRE CENSUS send needle — the synchronizer prefix weaves ON
    // TOP of the composed TrackedEntity bytes (the TT/skip/knock stages),
    // the same PRECOMPUTED entry (the byte hook serves the entry whatever
    // the TT/TSK decline state — the first match arm; the stash owns the
    // never-composed case). Must run BEFORE the retransform pass.
    precompute_vlsn_send(loader);
    // b143(b): THE IDLE-SERVE send needle — the fix's own staleness-ledger
    // writer stacks on the same slot (the (te, pkt) prefixes compose in
    // order, the last insert runs first). Must run BEFORE the retransform.
    precompute_isrv_send(loader);
    // b143(c): THE seenBy-RANGE census needle — the removePlayer (te,
    // player) prefix stacks beside the b118 knock (the same method, the
    // same stack-neutral contract). Must run BEFORE the retransform pass.
    precompute_rgc_remove(loader);
    precompute_chunkmap(loader);
    precompute_naturalspawner(loader);
    precompute_inventory(loader);
    // b22 CT: the ServerEntityLookup checkThread window (the class loads
    // with the first ServerLevel — usually BEFORE the arm; the stash /
    // precompute / retransform dance applies both overloads at arm, the
    // verifier block owns the late-load case).
    precompute_server_entity_lookup(loader);
    // b13 bl-hash: BasicEntityList loads with the first chunks — usually
    // BEFORE the arm; the stash/precompute/retransform dance applies the
    // triple weave at arm (the verifier block owns the late-load case).
    precompute_basic_list(loader);
    // wave15.4 (b53): the EntityList roster mirror (the class loads at
    // boot — BEFORE the arm; the stash/precompute/retransform dance applies
    // the triple weave at arm, the verifier block owns the late-load case).
    precompute_entity_list(loader);
    // b15 edget floor: SynchedEntityData loads at boot (the first entity
    // construction) — BEFORE the arm; the stash/precompute/retransform
    // dance applies the get() weave at arm (the byte hook owns the
    // late-load case). Runs AFTER precompute_item: the O_ED_ITEMS /
    // O_DI_VALUE offsets ride initMergeMirror inside precompute_item, and
    // the mirror's guards read them (a -1 keeps vanilla forever).
    precompute_synched(loader);
    // b84 stand-epoch: the DataItem class loads with the first entity
    // construction (the same moment as SynchedEntityData — pre-arm on
    // every bench boot); the stash/precompute/retransform dance applies
    // the setValue prefix probe at arm (the byte hook owns the late-load
    // case).
    precompute_data_item(loader);
    // B23/T1: the syncVelocity census precompute (the pre-arm-loaded lazy
    // classes — ApplyEntityImpulse rides the bootstrap enchant registry).
    precompute_sv_probes(loader);
    // b75 THE CANSEE MIRROR: CraftPlayer loads at boot (the first player
    // connect — BEFORE the arm on every bench boot); the byte hook stashed
    // the knockback-probed bytes, this step weaves canSee on top, and the
    // arm-time retransform below serves (the verifier block owns the
    // late-load case — the connect after the arm).
    precompute_craft_cansee(loader);
    // b76 THE FLUSH MIRROR: the collector loads with the first Entity
    // construction (pre-arm on every bench boot); the byte hook stashed the
    // vanilla bytes, this step weaves flushStep on top, and the arm-time
    // retransform below serves (the verifier block owns a post-arm first
    // load — the same discipline as the slices/basic-list family).
    precompute_flush(loader);
    // L161a: the dispatch-quiet protocol — arms after the tracker-loop
    // handle init (which allocates DS_QUIET/QUIET_REV regardless of the
    // tracker weave's own gate). CE_QUIET=0 keeps it off Java-side; the
    // stamp additionally requires MERGP_ON (the same isMergable predicate
    // the scan gate runs licenses the no-scan guarantee).
    if prove_handles("initTrackerLoopHandles", "TTL_HANDLES_OK") == Some(true) {
        let _ = set_java_bool("setItemQuietOn", true);
    }

    BRIDGE_READY.store(true, Ordering::Release);

    // Retransform → ClassFileLoadHook → our byte hooks patch the classes.
    for cls in [
        LEVEL_CLASS,
        ENTITY_CLASS,
        // b125: the BlockGetter scan-set pool rides the arm-time retransform
        // (the class loads at boot, pre-arm; the byte hook owns the
        // late-load case — a failed retransform leaves the class vanilla,
        // the honest no-op).
        BLOCKGETTER_CLASS,
        // b127: the MinecraftServer save-funnel gate rides the arm-time
        // retransform (the class loads at boot, pre-arm; the byte hook
        // owns the late-load case — a failed retransform leaves the class
        // vanilla, the honest no-op; the consult gate asserts the exec
        // line, a missing line is the honest FATAL).
        MINECRAFT_SERVER_CLASS,
        LOOKUP_CLASS,
        // b22 CT: the server lookup subclass (the checkThread window) — a
        // not-yet-loaded class retransform failing is benign, the verifier
        // block owns the late-load case.
        SERVER_ENTITY_LOOKUP_CLASS,
        // b24 PFC: the NewChunkHolder updateCurrentState invalidation feed —
        // the same late-load discipline (the byte hook owns the post-arm
        // load case).
        NEW_CHUNK_HOLDER_CLASS,
        ITEM_ENTITY_CLASS,
        SERVER_LEVEL_CLASS,
        LIVING_ENTITY_CLASS,
        SERVER_ENTITY_CLASS,
        ENTITY_TICK_LIST_CLASS,
        GOAL_SELECTOR_CLASS,
        MOB_CLASS,
        CONVERSION_TRACKER_CLASS,
        TRACKED_ENTITY_CLASS,
        CHUNKMAP_CLASS,
        NATURALSPAWNER_CLASS,
        INVENTORY_CLASS,
        // b13 bl-hash: the arm-time retransform of the precomputed side-index
        // weave (a not-yet-loaded class retransform failing is benign — the
        // verifier block owns the late-load case).
        BASIC_LIST_CLASS,
        // wave15.4 (b53): the EntityList roster mirror rides the same
        // arm-time retransform (the class loads at boot, pre-arm; the byte
        // hook owns the late-load case).
        ENTITY_LIST_CLASS,
        // b15 edget floor: the get() weave rides the same arm-time
        // retransform (the class loads at boot, pre-arm; the byte hook owns
        // the late-load case). A failed retransform leaves the class
        // vanilla — the honest no-op, the counters stay the judge.
        SYNCHED_CLASS,
        SENSING_CLASS,
        NAVIGATION_CLASS,
        MOVE_CONTROL_CLASS,
        LOOK_CONTROL_CLASS,
        ACTIVATION_CLASS,
        // N2-M1.8 fix: the zombie family MUST ride the arm-time retransform
        // too. When the classes load PRE-arm (bootstrap entity-type
        // registration — the common bench boot), the deferred verifier path
        // can never fire: the class-load hook already ran AND
        // precompute_zombie_family REMOVED the bytes from the stash, so the
        // deferred STASH.contains_key gate is dead — the guard never reached
        // the JVM and Zombie.tick kept running its whole vanilla body
        // (ConversionTracker.tick + the drowning probe) for every native
        // zombie every tick (the m10k-native6 JFR: setConverting$ 1.5% +
        // the tracker's data reads under Zombie.tick at 10k). The retransform
        // fires the ClassFileLoadHook -> patch_zombie_family serves the
        // PRECOMPUTED bytes (BRIDGE_READY is already stored above).
        ZOMBIE_CLASS,
        ZOMBIE_VILLAGER_CLASS,
        // b75: the canSee mirror rides the arm-time retransform — the
        // stashed knockback-probed bytes with the canSee bridge serve (a
        // not-yet-loaded CraftPlayer retransform failing is benign — the
        // byte hook owns the post-arm connect).
        CRAFT_PLAYER_CLASS,
        // b76: the flushStep mirror rides the same arm-time retransform —
        // the stashed vanilla collector bytes with the flushStep$ bridge
        // serve (a not-yet-loaded collector retransform failing is benign —
        // the byte hook + the verifier block own the post-arm connect).
        STEP_COLLECTOR_CLASS,
    ] {
        let rc = cplug_sdk::retransform_class(cls);
        cplug_sdk::log::info(&format!("[c-entities] retransform {cls}: rc={rc}"));
    }

    // b127: the arm flip — the save-gate weave is PRECOMPUTED (the
    // retransform above served it). The platform rebind (CRUSSTY_SYSTEM_GC
    // =force, the d0cab9a GC brick) is the EXECUTOR — the platform's own
    // log line ("executed as CRUSSTY Rust code (policy: force)") is the
    // second witness; the gate self-print is the first.
    if QGC_WOVEN.load(Ordering::Acquire) && set_java_bool("setQgcOn", true) {
        cplug_sdk::log::info(
            "[c-entities] b127 QGC_ON raised (arm — the save-gate compaction is live)",
        );
    }

    // b130: the page-fault census arm (CE_PGF=1 opt-in — the b115/b120/b122
    // consultable precedent). The procfs sampler rides its own thread;
    // unset/0 = the exact pre-b130 shape (no thread, no reads, no lines).
    if std::env::var("CE_PGF")
        .map(|v| v == "1" || v == "true")
        .unwrap_or(false)
    {
        match std::thread::Builder::new()
            .name("ce-pgf".into())
            .spawn(pgf_sampler)
        {
            Ok(_) => {
                PGF_ARMED.store(true, Ordering::Release);
                cplug_sdk::log::info(
                    "[c-entities] PGF_ON raised (the b130 per-thread fault census: cadence 500ms, window 2000ms)",
                );
            }
            Err(e) => cplug_sdk::log::info(&format!(
                "[c-entities] PGF sampler spawn failed ({e}) — census stays off"
            )),
        }
    }

    // B23/T1: the syncVelocity census classes' retransform pass. Classes
    // with PRECOMPUTED bytes were loaded pre-arm — a failed retransform
    // leaves their writers bare, so the word table disarms. Absent bytes =
    // the class never loaded = the byte hook owns its first load (a
    // not-yet-loaded class retransform failing is benign).
    if SV_WANTED.load(Ordering::Acquire) {
        for spec in SV_PROBES_LAZY.iter() {
            let precomputed = PRECOMPUTED
                .lock()
                .ok()
                .and_then(|pc| pc.get(spec.class).cloned())
                .map(|b| !b.is_empty())
                .unwrap_or(false);
            let rc = cplug_sdk::retransform_class(spec.class);
            cplug_sdk::log::info(&format!(
                "[c-entities] retransform {} (sv census): rc={rc}",
                spec.class
            ));
            if precomputed && rc != 0 {
                cplug_sdk::log::info(&format!(
                    "[c-entities] {} loaded pre-arm but retransform failed — word table disarmed",
                    spec.class
                ));
                sv_disarm();
            }
        }
    }

    // B27: the SIT_N probe class' retransform pass — the same discipline as
    // the sv census classes: a pre-arm stashed SteppedInterpolationTracker
    // re-fires the hook with BRIDGE_READY up and weaves inline (raising
    // sitMirrorScheme only on BOTH lands). A class that never loaded fails
    // the retransform benignly — its first load is owned by the byte hook.
    // The Java stamp side is fail-closed regardless: scheme stays 0 until
    // the weave itself calls setSitMirrorScheme(1).
    if sit_mirror_wanted() && !SIT_WOVEN.load(Ordering::Acquire) {
        let rc = cplug_sdk::retransform_class(SIT_TRACKER_CLASS);
        cplug_sdk::log::info(&format!(
            "[c-entities] retransform {} (b27 sit mirror): rc={rc}",
            SIT_TRACKER_CLASS
        ));
    }

    // B27: the scheme raise attempt at arm (the pre-arm-load case: the
    // retransform above may have woven the probes; if the class never
    // loaded, the verifier's one-shot raise below covers the post-arm
    // weave within its first 2s pass). Failure is silent — the verifier
    // retries until the server thread answers.
    if SIT_WOVEN.load(Ordering::Acquire)
        && !SIT_RAISED.load(Ordering::Acquire)
        && set_java_int("sitMirrorScheme", 1)
    {
        SIT_RAISED.store(true, Ordering::Release);
        cplug_sdk::log::info("[c-entities] B27 sitMirrorScheme=1 raised (arm)");
    }

    // b116: the sitTicksScheme raise at arm (the same discipline as the B27
    // block above — the verifier's one-shot raise below covers the post-arm
    // weave; failure is silent — the verifier retries). The Java allocation
    // (SIT_M) rides the raise; the arm sites additionally check the CE_SITM
    // env — the exact pre-b116 shape without it.
    if SITM_WOVEN.load(Ordering::Acquire)
        && !SITM_RAISED.load(Ordering::Acquire)
        && set_java_int("sitTicksScheme", 1)
    {
        SITM_RAISED.store(true, Ordering::Release);
        cplug_sdk::log::info("[c-entities] b116 sitTicksScheme=1 raised (arm)");
    }

    // B28: the scheme raise attempt at arm (the same discipline as the B27
    // block above: the verifier's one-shot raise below covers the post-arm
    // Entity weave; failure is silent — the verifier retries until the
    // server thread answers).
    if NM_WOVEN.load(Ordering::Acquire)
        && !NM_RAISED.load(Ordering::Acquire)
        && set_java_int("nmPosMirrorScheme", 1)
    {
        NM_RAISED.store(true, Ordering::Release);
        cplug_sdk::log::info("[c-entities] B28 nmPosMirrorScheme=1 raised (arm)");
    }

    // B23/T1: arm the word table. The pre-arm probe classes (Entity.markHurt
    // via entity_probes, CraftEntity.setVelocity via the fd probe chain) are
    // woven above; the lazy census classes (TNT/Ravager/HoglinBase/
    // ApplyEntityImpulse/CraftPlayer) weave at their own load, and any
    // refusal there re-zeroes the scheme per-read. The Java reads stay on
    // the exact plain shape until this lands (svWordScheme starts 0).
    if SV_WANTED.load(Ordering::Acquire)
        && !SV_DISARMED.load(Ordering::Acquire)
        && set_java_int("svWordScheme", 1)
    {
        cplug_sdk::log::info(
            "[c-entities] sv word table armed (census probes woven, scheme=1)",
        );
    } else if SV_WANTED.load(Ordering::Acquire) {
        cplug_sdk::log::info(
            "[c-entities] sv word table NOT armed (refusal or the scheme setter failed)",
        );
    }

    // Paper re-loads kernel classes after bootstrap: a retransform that
    // landed on a doomed bootstrap class object never reaches the running
    // code (observed 2026-10-20: ItemEntity rc=0, hook bytes ignored, the
    // live class stayed vanilla). The woven code itself is the proof:
    // the verifier reads the Java counters and re-applies a class until its
    // counter moves (probes fire = the woven call executes). JVMTI hands the
    // hook the ORIGINAL bytes on every pass, so byte-level markers cannot
    // detect "already applied" — only live execution can.
    std::thread::spawn(|| {
        // b132 THE VERIFIER STORM DIET: the deferred-weave re-apply is
        // ONE-SHOT per class (the b132 verdict: KEPT — SHIPPED DEFAULT
        // ARMED — unset = the diet; CE_VRDIET=0 = the exact pre-b132 storm
        // shape as the opt-out). The pre-b132 shape re-applied the
        // idle-control (L36) and activation (N2-M1.8b) classes on EVERY
        // verifier check while the static woven flag stood — the b131
        // record census: 55 RedefineClasses ops in the 44s measure band
        // (LookControl x19 / PathNavigation x18 / MoveControl x18), p50
        // 76.4ms STW each (max 100.5), 4252ms = 9.7% of the band, the burst
        // ticks (2-3 ops back-to-back per 2s check) = THE TAIL OWNER (the
        // b128/b129 monster parks of the "join family" = the storm seen
        // through the drain joins; the log witness: 213 "deferred idle
        // guard applied" lines). The repeat is PURE WASTE: the re-patch is
        // idempotent (the same original bytes -> the same woven result),
        // the weave is already live. The deferred duty (the late class
        // load) needs ONE apply — the one-shot state below restores it; a
        // failed rc (<0) stays unmarked and retries on the next check. The
        // reloaded-class edge (the first rc=0 closes the re-apply; a
        // mid-run reload stays vanilla until the next boot) was not
        // observed on the workload and the pre-b132 repeats were blind
        // anyway (the deferred block never had a counter gate).
        let vr_diet = std::env::var("CE_VRDIET")
            .map(|v| !(v == "0" || v == "false"))
            .unwrap_or(true);
        let mut idle_applied: std::collections::HashSet<&'static str> =
            std::collections::HashSet::new();
        let mut act_applied: std::collections::HashSet<&'static str> =
            std::collections::HashSet::new();
        let targets = [
            (LEVEL_CLASS, Counter::Queries),
            (ENTITY_CLASS, Counter::Boxes),
            (LOOKUP_CLASS, Counter::Adds),
            (ITEM_ENTITY_CLASS, Counter::ItemChecks),
            (SERVER_LEVEL_CLASS, Counter::DispChecks),
            (LIVING_ENTITY_CLASS, Counter::PushChecks),
            (SERVER_ENTITY_CLASS, Counter::TrackerChecks),
        ];
        // The L13 weave is optional (-Dcentities.tickListRaw=false refuses it
        // at precompute time); the verifier must not chase a target that was
        // deliberately never installed.
        let tl_woven = TL_WOVEN.load(Ordering::Acquire);
        let mut targets: Vec<(&str, Counter)> = targets.to_vec();
        if tl_woven {
            targets.push((ENTITY_TICK_LIST_CLASS, Counter::TickListChecks));
        }
        let merge_woven = MERGE_WOVEN.load(Ordering::Acquire);
        let mut logged_done = false;
        for attempt in 0..180 {
            std::thread::sleep(std::time::Duration::from_millis(2000));
            // Deferred weaves (L14 ServerEntity / L13 EntityTickList): the
            // classes may load AFTER the arm; once the byte hook has stashed
            // their bytes, redo the precompute OUTSIDE any ClassFileLoadHook
            // callback (the ASM helper's loadClass deadlocks inside one) and
            // retransform to apply.
            // B27: the one-shot sitMirrorScheme raise — the post-arm-load
            // weave (the byte hook) canNOT raise the scheme from inside the
            // ClassFileLoadHook callback (the JNI static call fails
            // silently — observed on the 2026-11-27 parity-mobs-on leg).
            // The verifier runs OUTSIDE callbacks; SIT_WOVEN pins the
            // weave. Until the raise lands the fills keep the exact
            // pre-B27 shape (fail-closed by default).
            if SIT_WOVEN.load(Ordering::Acquire)
                && !SIT_RAISED.load(Ordering::Acquire)
            {
                if set_java_int_diag("sitMirrorScheme", 1) {
                    SIT_RAISED.store(true, Ordering::Release);
                    cplug_sdk::log::info("[c-entities] B27 sitMirrorScheme=1 raised (verifier)");
                } else if attempt % 10 == 0 {
                    cplug_sdk::log::info(&format!(
                        "[c-entities] B27 raise diag: set_java_int false (attempt {attempt})"
                    ));
                }
            }
            // B28: the one-shot nmPosMirrorScheme raise — the post-arm Entity
            // load (the byte hook) cannot raise from inside the callback; the
            // verifier runs OUTSIDE callbacks, NM_WOVEN pins the weave. Until
            // the raise lands the applier keeps the exact pre-B28 compare
            // shape (fail-closed by default).
            if NM_WOVEN.load(Ordering::Acquire)
                && !NM_RAISED.load(Ordering::Acquire)
            {
                if set_java_int_diag("nmPosMirrorScheme", 1) {
                    NM_RAISED.store(true, Ordering::Release);
                    cplug_sdk::log::info("[c-entities] B28 nmPosMirrorScheme=1 raised (verifier)");
                } else if attempt % 10 == 0 {
                    cplug_sdk::log::info(&format!(
                        "[c-entities] B28 raise diag: set_java_int false (attempt {attempt})"
                    ));
                }
            }
            // b116: the one-shot sitTicksScheme raise — the same discipline
            // (the verifier outside callbacks; SITM_WOVEN pins the THIRD
            // weave). The raise allocates the Java mirror table; the arm
            // sites additionally check the CE_SITM env (fail-closed).
            if SITM_WOVEN.load(Ordering::Acquire)
                && !SITM_RAISED.load(Ordering::Acquire)
            {
                if set_java_int_diag("sitTicksScheme", 1) {
                    SITM_RAISED.store(true, Ordering::Release);
                    cplug_sdk::log::info("[c-entities] b116 sitTicksScheme=1 raised (verifier)");
                } else if attempt % 10 == 0 {
                    cplug_sdk::log::info(&format!(
                        "[c-entities] b116 raise diag: set_java_int false (attempt {attempt})"
                    ));
                }
            }
            let loader = LOADER.load(Ordering::Acquire);
            if loader != 0 {
                if !SE_WOVEN.load(Ordering::Acquire)
                    && STASH
                        .lock()
                        .map(|s| s.contains_key(SERVER_ENTITY_CLASS))
                        .unwrap_or(false)
                {
                    precompute_serverentity(loader as jni::jobject);
                    if SE_WOVEN.load(Ordering::Acquire) {
                        let rc = cplug_sdk::retransform_class(SERVER_ENTITY_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred ServerEntity weave applied, rc={rc}"
                        ));
                    }
                }
                if !TL_WOVEN.load(Ordering::Acquire)
                    && !TL_DECLINED.load(Ordering::Acquire)
                    && STASH
                        .lock()
                        .map(|s| s.contains_key(ENTITY_TICK_LIST_CLASS))
                        .unwrap_or(false)
                {
                    precompute_entityticklist(loader as jni::jobject);
                    if TL_WOVEN.load(Ordering::Acquire) {
                        let rc = cplug_sdk::retransform_class(ENTITY_TICK_LIST_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred EntityTickList weave applied, rc={rc}"
                        ));
                    }
                }
                // PARITY ORDER (doc 36b): ChunkEntitySlices loads with the
                // first chunks — usually BEFORE the arm; the stash/serve
                // path applies the append-order probe at the verifier.
                if !SLICES_WOVEN.load(Ordering::Acquire)
                    && !SLICES_DECLINED.load(Ordering::Acquire)
                    && STASH
                        .lock()
                        .map(|s| s.contains_key(CHUNK_SLICES_CLASS))
                        .unwrap_or(false)
                {
                    precompute_chunk_slices(loader as jni::jobject);
                    if SLICES_WOVEN.load(Ordering::Acquire) {
                        let rc = cplug_sdk::retransform_class(CHUNK_SLICES_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred ChunkEntitySlices weave applied, rc={rc}"
                        ));
                    }
                }
                // b13 bl-hash: the BasicEntityList triple rides the same
                // slices-family timing (the first chunks). The arm sequence
                // owns the pre-arm stash; this block owns the late load.
                if !BL_WOVEN.load(Ordering::Acquire)
                    && !BL_DECLINED.load(Ordering::Acquire)
                    && STASH
                        .lock()
                        .map(|s| s.contains_key(BASIC_LIST_CLASS))
                        .unwrap_or(false)
                {
                    precompute_basic_list(loader as jni::jobject);
                    if PRECOMPUTED
                        .lock()
                        .map(|p| p.get(BASIC_LIST_CLASS).map(|b| !b.is_empty()).unwrap_or(false))
                        .unwrap_or(false)
                    {
                        let rc = cplug_sdk::retransform_class(BASIC_LIST_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred BasicEntityList weave applied, rc={rc}"
                        ));
                    }
                }
                // b125: the BlockGetter scan-set pool — the interface loads
                // WITH the first Level (AFTER the arm): the byte hook stashes
                // the bytes post-arm, this block completes the weave outside
                // any ClassFileLoadHook callback (the EntityTickList shape).
                if !BG_WOVEN.load(Ordering::Acquire)
                    && !BG_DECLINED.load(Ordering::Acquire)
                    && STASH
                        .lock()
                        .map(|s| s.contains_key(BLOCKGETTER_CLASS))
                        .unwrap_or(false)
                {
                    precompute_blockgetter(loader as jni::jobject);
                    if BG_WOVEN.load(Ordering::Acquire) {
                        let rc = cplug_sdk::retransform_class(BLOCKGETTER_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred BlockGetter scan-set pool applied, rc={rc}"
                        ));
                    }
                }
                // wave15.4 (b53): the EntityList roster mirror — the same
                // late-load discipline (the class loads at boot, but the
                // verifier owns any post-arm load case).
                if !EL_WOVEN.load(Ordering::Acquire)
                    && !EL_DECLINED.load(Ordering::Acquire)
                    && STASH
                        .lock()
                        .map(|s| s.contains_key(ENTITY_LIST_CLASS))
                        .unwrap_or(false)
                {
                    precompute_entity_list(loader as jni::jobject);
                    if PRECOMPUTED
                        .lock()
                        .map(|p| p.get(ENTITY_LIST_CLASS).map(|b| !b.is_empty()).unwrap_or(false))
                        .unwrap_or(false)
                    {
                        let rc = cplug_sdk::retransform_class(ENTITY_LIST_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred EntityList roster weave applied, rc={rc}"
                        ));
                    }
                }
                // b76: the flushStep mirror — the collector loads with the
                // first Entity construction; if that lands POST-arm (an empty
                // boot world), the byte hook stashed the bytes but no
                // precompute ran — this block completes the weave (the same
                // late-load discipline as the slices/basic-list family).
                if !FL_WOVEN.load(Ordering::Acquire)
                    && STASH
                        .lock()
                        .map(|s| s.contains_key(STEP_COLLECTOR_CLASS))
                        .unwrap_or(false)
                {
                    precompute_flush(loader as jni::jobject);
                    if PRECOMPUTED
                        .lock()
                        .map(|p| {
                            p.get(STEP_COLLECTOR_CLASS)
                                .map(|b| !b.is_empty())
                                .unwrap_or(false)
                        })
                        .unwrap_or(false)
                    {
                        let rc = cplug_sdk::retransform_class(STEP_COLLECTOR_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred flushStep mirror applied, rc={rc}"
                        ));
                    }
                }
                // L15 deferred weaves: the GoalSelector/ConversionTracker
                // classes load with the first mobs — usually AFTER the arm.
                if !GOAL_WOVEN.load(Ordering::Acquire)
                    && !GOAL_DECLINED.load(Ordering::Acquire)
                    && STASH
                        .lock()
                        .map(|s| s.contains_key(GOAL_SELECTOR_CLASS))
                        .unwrap_or(false)
                {
                    precompute_goalselector(loader as jni::jobject);
                    if GOAL_WOVEN.load(Ordering::Acquire) {
                        let rc = cplug_sdk::retransform_class(GOAL_SELECTOR_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred GoalSelector floor applied, rc={rc}"
                        ));
                    }
                }
                // L22a deferred weave: Mob loads with the first mobs too.
                if !MOB_WOVEN.load(Ordering::Acquire)
                    && !MOB_DECLINED.load(Ordering::Acquire)
                    && STASH
                        .lock()
                        .map(|s| s.contains_key(MOB_CLASS))
                        .unwrap_or(false)
                {
                    precompute_mob(loader as jni::jobject);
                    if MOB_WOVEN.load(Ordering::Acquire) {
                        let rc = cplug_sdk::retransform_class(MOB_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred Mob AI floor applied, rc={rc}"
                        ));
                    }
                }
                // N2-M1.5 deferred weaves: the zombie classes load with the
                // first zombie (post-arm on every bench boot).
                for zcls in [ZOMBIE_CLASS, ZOMBIE_VILLAGER_CLASS] {
                    let woven = PRECOMPUTED
                        .lock()
                        .map(|p| p.contains_key(zcls))
                        .unwrap_or(false);
                    if !ZOMBIE_DECLINED.load(Ordering::Acquire)
                        && !woven
                        && STASH
                            .lock()
                            .map(|s| s.contains_key(zcls))
                            .unwrap_or(false)
                    {
                        precompute_zombie_family(loader as jni::jobject, zcls);
                        let woven = PRECOMPUTED
                            .lock()
                            .map(|p| p.contains_key(zcls))
                            .unwrap_or(false);
                        if woven {
                            let rc = cplug_sdk::retransform_class(zcls);
                            cplug_sdk::log::info(&format!(
                                "[c-entities] verifier: deferred zombie-family tick weave applied ({zcls}), rc={rc}"
                            ));
                        }
                    }
                }
                // L62a deferred weave: EnchantmentHelper loads with the first
                // mob baseTick (post-arm on most boots).
                if !ENCH_WOVEN.load(Ordering::Acquire)
                    && !ENCH_DECLINED.load(Ordering::Acquire)
                    && STASH
                        .lock()
                        .map(|s| s.contains_key(ENCH_HELPER_CLASS))
                        .unwrap_or(false)
                {
                    precompute_ench(loader as jni::jobject);
                    if ENCH_WOVEN.load(Ordering::Acquire) {
                        let rc = cplug_sdk::retransform_class(ENCH_HELPER_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred EnchantmentHelper floor applied, rc={rc}"
                        ));
                    }
                }
                if !FROZEN_WOVEN.load(Ordering::Acquire)
                    && !FROZEN_DECLINED.load(Ordering::Acquire)
                    && STASH
                        .lock()
                        .map(|s| s.contains_key(ENTITY_CLASS))
                        .unwrap_or(false)
                {
                    precompute_entity(loader as jni::jobject);
                    // retransform is idempotent and safe even when only the
                    // probes were re-prepared (no gate) — apply unconditionally
                    let rc = cplug_sdk::retransform_class(ENTITY_CLASS);
                    cplug_sdk::log::info(&format!(
                        "[c-entities] verifier: deferred Entity weave re-applied, rc={rc}"
                    ));
                }
                if !CONV_WOVEN.load(Ordering::Acquire)
                    && !CONV_DECLINED.load(Ordering::Acquire)
                    && STASH
                        .lock()
                        .map(|s| s.contains_key(CONVERSION_TRACKER_CLASS))
                        .unwrap_or(false)
                {
                    precompute_conversion(loader as jni::jobject);
                    if CONV_WOVEN.load(Ordering::Acquire) {
                        let rc = cplug_sdk::retransform_class(CONVERSION_TRACKER_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred ConversionTracker gate applied, rc={rc}"
                        ));
                    }
                }
                // L26 deferred weave: Sensing loads with the first mobs.
                if !SENSING_WOVEN.load(Ordering::Acquire)
                    && !SENSING_DECLINED.load(Ordering::Acquire)
                    && STASH
                        .lock()
                        .map(|s| s.contains_key(SENSING_CLASS))
                        .unwrap_or(false)
                {
                    precompute_sensing(loader as jni::jobject);
                    if SENSING_WOVEN.load(Ordering::Acquire) {
                        let rc = cplug_sdk::retransform_class(SENSING_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred Sensing floor applied, rc={rc}"
                        ));
                    }
                }
                if !TT_WOVEN.load(Ordering::Acquire)
                    && !TT_DECLINED.load(Ordering::Acquire)
                    && STASH
                        .lock()
                        .map(|s| s.contains_key(TRACKED_ENTITY_CLASS))
                        .unwrap_or(false)
                {
                    precompute_trackedentity(loader as jni::jobject);
                    if TT_WOVEN.load(Ordering::Acquire) {
                        let rc = cplug_sdk::retransform_class(TRACKED_ENTITY_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred TrackedEntity gate applied, rc={rc}"
                        ));
                    }
                }
                // b78 deferred weave: the skip rides the same class — retry
                // AFTER the TT retry above (the composition is load-bearing).
                if !TSK_WOVEN.load(Ordering::Acquire)
                    && !TSK_DECLINED.load(Ordering::Acquire)
                    && (STASH
                        .lock()
                        .map(|s| s.contains_key(TRACKED_ENTITY_CLASS))
                        .unwrap_or(false)
                        || PRECOMPUTED
                            .lock()
                            .map(|pc| pc.contains_key(TRACKED_ENTITY_CLASS))
                            .unwrap_or(false))
                {
                    precompute_tracked_skip(loader as jni::jobject);
                    if TSK_WOVEN.load(Ordering::Acquire) {
                        let rc = cplug_sdk::retransform_class(TRACKED_ENTITY_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred tracker range skip applied, rc={rc}"
                        ));
                    }
                }
                // b140 deferred weave: the send census rides the same class
                // — a post-arm TrackedEntity load order must not strand the
                // wire ledger (the same stash/retry protocol; the compose
                // reads the PRECOMPUTED entry first so the TT/skip weaves
                // survive the stacking).
                if std::env::var("CE_VLSN").as_deref() == Ok("1")
                    && !VLSN_SEND_WOVEN.load(Ordering::Acquire)
                    && (STASH
                        .lock()
                        .map(|s| s.contains_key(TRACKED_ENTITY_CLASS))
                        .unwrap_or(false)
                        || PRECOMPUTED
                            .lock()
                            .map(|pc| pc.contains_key(TRACKED_ENTITY_CLASS))
                            .unwrap_or(false))
                {
                    precompute_vlsn_send(loader as jni::jobject);
                    if VLSN_SEND_WOVEN.load(Ordering::Acquire) {
                        let rc = cplug_sdk::retransform_class(TRACKED_ENTITY_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred VLSN send census applied, rc={rc}"
                        ));
                    }
                }
                // b143 deferred weaves: the idle-serve send needle + the
                // range census ride the same class — a post-arm TrackedEntity
                // load order must not strand either (the same stash/retry
                // protocol; the compose reads the PRECOMPUTED entry first so
                // the TT/skip/knock/VLSN weaves survive the stacking).
                if std::env::var("CE_ISRV").as_deref() == Ok("1")
                    && !ISRV_SEND_WOVEN.load(Ordering::Acquire)
                    && (STASH
                        .lock()
                        .map(|s| s.contains_key(TRACKED_ENTITY_CLASS))
                        .unwrap_or(false)
                        || PRECOMPUTED
                            .lock()
                            .map(|pc| pc.contains_key(TRACKED_ENTITY_CLASS))
                            .unwrap_or(false))
                {
                    precompute_isrv_send(loader as jni::jobject);
                    if ISRV_SEND_WOVEN.load(Ordering::Acquire) {
                        let rc = cplug_sdk::retransform_class(TRACKED_ENTITY_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred ISRV send needle applied, rc={rc}"
                        ));
                    }
                }
                if std::env::var("CE_RGCEN").as_deref() == Ok("1")
                    && !RGC_WOVEN.load(Ordering::Acquire)
                    && (STASH
                        .lock()
                        .map(|s| s.contains_key(TRACKED_ENTITY_CLASS))
                        .unwrap_or(false)
                        || PRECOMPUTED
                            .lock()
                            .map(|pc| pc.contains_key(TRACKED_ENTITY_CLASS))
                            .unwrap_or(false))
                {
                    precompute_rgc_remove(loader as jni::jobject);
                    if RGC_WOVEN.load(Ordering::Acquire) {
                        let rc = cplug_sdk::retransform_class(TRACKED_ENTITY_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred RGC remove needle applied, rc={rc}"
                        ));
                    }
                }
                // L30 deferred weave: ChunkMap may load post-arm on some
                // boot orders — same stash/retry protocol as TrackedEntity.
                if !TTL_WOVEN.load(Ordering::Acquire)
                    && !TTL_DECLINED.load(Ordering::Acquire)
                    && STASH
                        .lock()
                        .map(|s| s.contains_key(CHUNKMAP_CLASS))
                        .unwrap_or(false)
                {
                    precompute_chunkmap(loader as jni::jobject);
                    if TTL_WOVEN.load(Ordering::Acquire) {
                        let rc = cplug_sdk::retransform_class(CHUNKMAP_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred tracker-loop floor applied, rc={rc}"
                        ));
                    }
                }
                // L163 deferred weave: NaturalSpawner usually loads at boot
                // (bootstrap entity-type registration) — but a post-arm load
                // order must not strand the floor: same stash/retry protocol
                // as ChunkMap.
                if !SP_WOVEN.load(Ordering::Acquire)
                    && !SP_DECLINED.load(Ordering::Acquire)
                    && STASH
                        .lock()
                        .map(|s| s.contains_key(NATURALSPAWNER_CLASS))
                        .unwrap_or(false)
                {
                    precompute_naturalspawner(loader as jni::jobject);
                    if SP_WOVEN.load(Ordering::Acquire) {
                        let rc = cplug_sdk::retransform_class(NATURALSPAWNER_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred NaturalSpawner walk filter applied, rc={rc}"
                        ));
                    }
                }
                // b22 deferred weave: the ServerEntityLookup class loads with
                // the first ServerLevel (pre-arm on every bench boot) — a
                // post-arm load order must not strand the window: the same
                // stash/retry protocol as NaturalSpawner.
                if !CT_WOVEN.load(Ordering::Acquire)
                    && !CT_DECLINED.load(Ordering::Acquire)
                    && STASH
                        .lock()
                        .map(|s| s.contains_key(SERVER_ENTITY_LOOKUP_CLASS))
                        .unwrap_or(false)
                {
                    precompute_server_entity_lookup(loader as jni::jobject);
                    if CT_WOVEN.load(Ordering::Acquire) {
                        let rc = cplug_sdk::retransform_class(SERVER_ENTITY_LOOKUP_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred ServerEntityLookup CT window applied, rc={rc}"
                        ));
                    }
                }
                // b24 deferred weave: the NewChunkHolder class loads with the
                // first chunks (pre-arm on every bench boot) — a post-arm load
                // order must not strand the invalidation feed: the same
                // stash/retry protocol. NOTE: the isCollidable bridge is
                // woven at LivingEntity precompute (boot-time class) gated on
                // PFC_WOVEN — a deferred feed after that point leaves the
                // cache dormant (the bridge never landed, vanilla body kept,
                // PFC_ON never set by the collidable path) — the honest
                // no-op, the counters stay the judge.
                if !PFC_WOVEN.load(Ordering::Acquire)
                    && !PFC_DECLINED.load(Ordering::Acquire)
                    && STASH
                        .lock()
                        .map(|s| s.contains_key(NEW_CHUNK_HOLDER_CLASS))
                        .unwrap_or(false)
                {
                    precompute_new_chunk_holder(loader as jni::jobject);
                    if PFC_WOVEN.load(Ordering::Acquire) {
                        let rc = cplug_sdk::retransform_class(NEW_CHUNK_HOLDER_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred NewChunkHolder PFC feed applied, rc={rc}"
                        ));
                    }
                }
                // L171 deferred weave: the Inventory class loads with the
                // first player (post-arm on every headless bench boot) — the
                // same stash/retry protocol.
                if !CH_WOVEN.load(Ordering::Acquire)
                    && !CH_DECLINED.load(Ordering::Acquire)
                    && STASH
                        .lock()
                        .map(|s| s.contains_key(INVENTORY_CLASS))
                        .unwrap_or(false)
                {
                    precompute_inventory(loader as jni::jobject);
                    if CH_WOVEN.load(Ordering::Acquire) {
                        let rc = cplug_sdk::retransform_class(INVENTORY_CLASS);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] verifier: deferred Inventory.canHold floor applied, rc={rc}"
                        ));
                    }
                }
                // L36 deferred weave: the AI-control classes load with the
                // first mobs (same wave as Sensing) — same stash/retry
                // protocol. Each guard is independent; retransform only the
                // classes whose weave actually landed. b132: with CE_VRDIET
                // the re-apply is ONE-SHOT per class (marked on rc=0; a
                // failed rc retries on the next check) — the pre-b132 shape
                // re-applied every check while the woven flag stood (the
                // storm the b131 census pinned).
                precompute_idle_controls(loader as jni::jobject);
                for (cls, woven) in [
                    (NAVIGATION_CLASS, &NAV_WOVEN),
                    (MOVE_CONTROL_CLASS, &MOVE_WOVEN),
                    (LOOK_CONTROL_CLASS, &LOOK_WOVEN),
                ] {
                    if !woven.load(Ordering::Acquire) {
                        continue;
                    }
                    if vr_diet && idle_applied.contains(cls) {
                        continue;
                    }
                    let rc = cplug_sdk::retransform_class(cls);
                    if vr_diet && rc == 0 {
                        idle_applied.insert(cls);
                    }
                    cplug_sdk::log::info(&format!(
                        "[c-entities] verifier: deferred idle guard applied to {cls}, rc={rc}"
                    ));
                }
                // N2-M1.8b deferred weave: ActivationRange loads with the
                // first level entity tick on most boots (post-arm).
                // b132: the same one-shot diet (the block is dormant while
                // the arm declines, but the shape was the same latent storm).
                // b178: the chain's EITHER stage landing licenses the
                // retransform (the guard AND the aent serve share the
                // PRECOMPUTED entry — a stage that landed alone still
                // needs the class rewrite).
                precompute_activation(loader as jni::jobject);
                if (ACT_WOVEN.load(Ordering::Acquire)
                    || AENT_WOVEN.load(Ordering::Acquire))
                    && !(vr_diet && act_applied.contains(ACTIVATION_CLASS))
                {
                    let rc = cplug_sdk::retransform_class(ACTIVATION_CLASS);
                    if vr_diet && rc == 0 {
                        act_applied.insert(ACTIVATION_CLASS);
                    }
                    cplug_sdk::log::info(&format!(
                        "[c-entities] verifier: deferred activation chain applied, rc={rc}"
                    ));
                }
            }
            let snap = read_hook_counters();
            // L15 arming: flip a gate ON only when its replaced body is
            // PROVEN live (its liveness counter moved — the GoalSelector
            // bodies bump gsMirrorTicks while disarmed; frozen/conv bump
            // frozenCalls/convCalls on every entry). PLAIN longs may lag a
            // moment behind on another core — the verifier retries anyway.
            if GOAL_WOVEN.load(Ordering::Acquire)
                && !AI_ARMED.load(Ordering::Acquire)
                && snap.get(&Counter::GoalChecks).copied().unwrap_or(0) > 0
            {
                if set_java_bool("setAiFloorOn", true) {
                    AI_ARMED.store(true, Ordering::Release);
                    cplug_sdk::log::info("[c-entities] AI floor ARMED (verified live)");
                }
            }
            if FROZEN_WOVEN.load(Ordering::Acquire)
                && !FROZEN_ARMED.load(Ordering::Acquire)
                && snap.get(&Counter::FrozenChecks).copied().unwrap_or(0) > 0
            {
                if set_java_bool("setFrozenGateOn", true) {
                    FROZEN_ARMED.store(true, Ordering::Release);
                    cplug_sdk::log::info("[c-entities] frozen gate ARMED (verified live)");
                }
            }
            if CONV_WOVEN.load(Ordering::Acquire)
                && !CONV_ARMED.load(Ordering::Acquire)
                && snap.get(&Counter::ConvChecks).copied().unwrap_or(0) > 0
            {
                if set_java_bool("setConvGateOn", true) {
                    CONV_ARMED.store(true, Ordering::Release);
                    cplug_sdk::log::info("[c-entities] conv gate ARMED (verified live)");
                }
            }
            // L62 arming: the equipment floors flip ON only when their bridges
            // are proven live (enchCalls/equipCalls move — the bridges bump
            // them on every entry even disarmed; the gates move after).
            if ENCH_WOVEN.load(Ordering::Acquire)
                && !ENCH_ARMED.load(Ordering::Acquire)
                && snap.get(&Counter::EnchChecks).copied().unwrap_or(0) > 0
            {
                if set_java_bool("setEnchTickGateOn", true) {
                    ENCH_ARMED.store(true, Ordering::Release);
                    cplug_sdk::log::info("[c-entities] enchTick floor ARMED (verified live)");
                }
            }
            if EQUIP_WOVEN.load(Ordering::Acquire)
                && !EQUIP_ARMED.load(Ordering::Acquire)
                && snap.get(&Counter::EquipChecks).copied().unwrap_or(0) > 0
            {
                if set_java_bool("setEquipGateOn", true) {
                    EQUIP_ARMED.store(true, Ordering::Release);
                    cplug_sdk::log::info("[c-entities] equip floor ARMED (verified live)");
                }
            }
            if TT_WOVEN.load(Ordering::Acquire)
                && !TT_ARMED.load(Ordering::Acquire)
                && snap.get(&Counter::TTChecks).copied().unwrap_or(0) > 0
            {
                if set_java_bool("setTrackerTickGateOn", true) {
                    TT_ARMED.store(true, Ordering::Release);
                    cplug_sdk::log::info("[c-entities] tracker-tick gate ARMED (verified live)");
                }
            }
            // L30 arming: ttlCalls bumps on every newTrackerTick$ entry even
            // with the fast path disarmed (the mirror IS the body) — the
            // counter proves the replaced loop is live before the fast path
            // is allowed to fire.
            if TTL_WOVEN.load(Ordering::Acquire)
                && !TTL_ARMED.load(Ordering::Acquire)
                && snap.get(&Counter::TTLoopChecks).copied().unwrap_or(0) > 0
            {
                if set_java_bool("setTrackerLoopOn", true) {
                    TTL_ARMED.store(true, Ordering::Release);
                    cplug_sdk::log::info("[c-entities] tracker-loop floor ARMED (verified live)");
                }
            }
            // L33 arming: effCalls bumps on every tickEffectsNoOp entry even
            // disarmed (the gate declines and the vanilla body runs) — the
            // counter proves the woven call is live.
            if EFF_WOVEN.load(Ordering::Acquire)
                && !EFF_ARMED.load(Ordering::Acquire)
                && snap.get(&Counter::EffChecks).copied().unwrap_or(0) > 0
            {
                if set_java_bool("setTickEffectsGateOn", true) {
                    EFF_ARMED.store(true, Ordering::Release);
                    cplug_sdk::log::info("[c-entities] tickEffects gate ARMED (verified live)");
                }
            }
            if FLAGG_WOVEN.load(Ordering::Acquire)
                && !FLAGG_ARMED.load(Ordering::Acquire)
                && snap.get(&Counter::FlagChecks).copied().unwrap_or(0) > 0
            {
                if set_java_bool("setFlagGateOn", true) {
                    FLAGG_ARMED.store(true, Ordering::Release);
                    cplug_sdk::log::info("[c-entities] flag gate ARMED (verified live)");
                }
            }
            if DELTA_WOVEN.load(Ordering::Acquire)
                && !DELTA_ARMED.load(Ordering::Acquire)
                && snap.get(&Counter::DeltaChecks).copied().unwrap_or(0) > 0
            {
                if set_java_bool("setDeltaGateOn", true) {
                    DELTA_ARMED.store(true, Ordering::Release);
                    cplug_sdk::log::info("[c-entities] delta gate ARMED (verified live)");
                }
            }
            if SENSING_WOVEN.load(Ordering::Acquire)
                && !SENSING_ARMED.load(Ordering::Acquire)
                && snap.get(&Counter::SenseChecks).copied().unwrap_or(0) > 0
            {
                if set_java_bool("setSenseOn", true) {
                    SENSING_ARMED.store(true, Ordering::Release);
                    cplug_sdk::log::info("[c-entities] sensing floor ARMED (verified live)");
                }
            }
            if FLAGR_WOVEN.load(Ordering::Acquire)
                && !FLAGR_ARMED.load(Ordering::Acquire)
                && snap.get(&Counter::FlagRChecks).copied().unwrap_or(0) > 0
            {
                if set_java_bool("setFlagROn", true) {
                    FLAGR_ARMED.store(true, Ordering::Release);
                    cplug_sdk::log::info("[c-entities] flag-read floor ARMED (verified live)");
                }
            }
            if attempt < 6 || attempt % 25 == 0 {
                let dbg: Vec<(String, i64)> =
                    snap.iter().map(|(k, v)| (format!("{:?}", k), *v)).collect();
                cplug_sdk::log::info(&format!("[c-entities] verifier snapshot: {:?}", dbg));
            }
            let mut pending: Vec<&str> = Vec::new();
            for (cls, c) in targets.iter() {
                if snap.get(c).copied().unwrap_or(0) == 0 {
                    pending.push(cls);
                }
            }
            if merge_woven && snap.get(&Counter::MergeChecks).copied().unwrap_or(0) == 0 {
                pending.push(ITEM_ENTITY_CLASS);
            }
            if pending.is_empty() {
                if !logged_done {
                    cplug_sdk::log::info(&format!(
                        "[c-entities] patch verifier: all woven code live after {attempt} checks"
                    ));
                    logged_done = true;
                }
                continue; // keep watching: a class reload would zero nothing,
                          // but a future re-apply request must still find us
            }
            for cls in pending {
                let rc = cplug_sdk::retransform_class(cls);
                if attempt < 3 {
                    cplug_sdk::log::info(&format!(
                        "[c-entities] patch verifier: re-apply {cls}: rc={rc}"
                    ));
                }
            }
        }
    });

    let ok_n = PATCHES_OK.load(Ordering::Acquire);
    let fail_n = PATCHES_FAIL.load(Ordering::Acquire);
    if ok_n >= 4 && fail_n == 0 {
        // CeHooks.setActive(true) — on the EXACT class object define_class
        // returned (global ref), never via find_class (loader mismatch).
        let hooks_cls = HOOKS_CLASS_GLOBAL.load(Ordering::Acquire);
        if hooks_cls != 0 {
            let armed = cplug_sdk::jni_util::with_attached(|env| {
                let cls = hooks_cls as jni::jclass;
                let mid = env.get_static_method_id(cls, "setActive", "(Z)V")?;
                env.call_static_void_method(cls, mid, &[jni::jvalue { z: 1 }]);
                // call_static_void_method leaves a pending exception
                // (e.g. ExceptionInInitializerError) unchecked — check and
                // clear, otherwise the arm would be reported OK while the
                // flag never flipped.
                if env.exception_check() {
                    env.exception_describe();
                    env.exception_clear();
                    return None::<()>;
                }
                Some(())
            })
            .is_some();
            if armed {
                ARMED.store(true, Ordering::Release);
                cplug_sdk::log::info("[c-entities] ARMED: index fast path active");
                return;
            }
        }
    }
    cplug_sdk::log::info(&format!(
        "[c-entities] NOT armed (ok={ok_n}, fail={fail_n}) — vanilla behavior kept"
    ));
}

fn precompute_level(loader: jni::jobject) {
    let stash = STASH.lock().ok().and_then(|mut s| s.remove(LEVEL_CLASS));
    let Some(bytes) = stash else {
        PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
        cplug_sdk::log::info(
            "[c-entities] precompute Level.getEntities: original bytes not seen at boot",
        );
        return;
    };
    // Three bodies, chained (the goal_tick chain pattern): getEntities,
    // getEntitiesOfClass, then the EntityTypeTest funnel. A refusal of a
    // LATER spec must keep the EARLIER ones (degrade one weave at a time —
    // the refused path routes vanilla); dropping all on a later-spec
    // failure would silently disable the whole Level fast path.
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        let one = cplug_sdk::asm::replace_body(env, loader, &bytes, &level_spec());
        let one = match one {
            Some(b) if !b.is_empty() => {
                match cplug_sdk::asm::replace_body(env, loader, &b, &level_class_spec()) {
                    Some(b2) if !b2.is_empty() => Some(b2),
                    _ => Some(b), // second refused — keep the first weave
                }
            }
            other => other,
        };
        match one {
            Some(b) if !b.is_empty() => {
                match cplug_sdk::asm::replace_body(env, loader, &b, &level_test_spec()) {
                    Some(b3) if !b3.is_empty() => Some(b3),
                    _ => Some(b), // third refused — keep the first two weaves
                }
            }
            other => other,
        }
    });
    match patched {
        Some(Some(b)) if !b.is_empty() => {
            // No PATCHES_OK here: the counter is bumped by the byte hook when
            // the rewrite is actually APPLIED via retransform.
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(LEVEL_CLASS, b);
            }
            cplug_sdk::log::info(
                "[c-entities] precomputed Level.getEntities + getEntitiesOfClass rewrite",
            );
        }
        _ => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] FAILED to precompute Level.getEntities — vanilla kept",
            );
        }
    }
}

/// Precompute the ItemEntity.tick skip guard (L2a). The guard's skip path
/// jumps to bytecode offset 432 — the merge-gate `istore_2` of tick()V in
/// Paper 1.21.8-60 (javap-verified): past ALL physics (oldPos, gravity,
/// noCollision, move, friction, landing damping, the block-position-change
/// event) but BEFORE the merge gate, so the vanilla tail (merge scan,
/// age/despawn incl. the Bukkit despawn event) still runs in bytecode with
/// full private access. The skip path initializes local 1 (the pre-move
/// Vec3, read by the hasImpulse check at 517-541) with the FROZEN delta and
/// pushes iconst_0 for i2 (position unchanged → merge interval 40) — the
/// local/stack types at the target then match the vanilla flow exactly.
fn force_init_item_entity_raw(loader: jni::jobject) {
    // The retransform of a PREPARED-but-not-INITIALIZED class (status 0x3)
    // returned rc=0 yet the woven guard never executed (observed 2026-10-20:
    // restChecks stayed 0 while vanilla tick ran). Forcing <clinit> first
    // brings ItemEntity to status 0x7, same as every target that works.
    let _ = cplug_sdk::jni_util::with_attached(|e| {
        let sys = cplug_sdk::classes::find_class("java/lang/Class")?.0;
        if let Some(mid) = e.get_static_method_id(
            sys,
            "forName",
            "(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;",
        ) {
            if let Some(name) = e.new_string_utf("net.minecraft.world.entity.item.ItemEntity") {
                let res = e.call_static_object_method(
                    sys,
                    mid,
                    &[
                        jni::jvalue { l: name },
                        jni::jvalue { z: 1 },
                        jni::jvalue { l: loader },
                    ],
                );
                if e.exception_check() {
                    e.exception_describe();
                    e.exception_clear();
                } else if !res.is_null() {
                    e.delete_local_ref(res);
                }
            }
        }
        Some(())
    });
}

/// Whether the L3 merge fast path was woven into the precomputed ItemEntity
/// bytes. The patch verifier only demands its counter when this is set —
/// a refused merge weave must NOT block arming (the tick guard stays live).
static MERGE_WOVEN: AtomicBool = AtomicBool::new(false);
/// L14: set when the sendChanges early-return guard was woven. The class
/// may load AFTER the arm (it is only referenced by ChunkMap once a level
/// instance exists) — the precompute then defers and the patch verifier
/// completes the weave once the boot hook has stashed the bytes.
static SE_WOVEN: AtomicBool = AtomicBool::new(false);
/// b140: the VLSN needle arm bits accumulated across the precompute stages
/// (bit0 = the ring/base ledger, bit1 = the gate prefix, bit2 = the send
/// prefix). compose_vlsn_needles stores 0b011; precompute_vlsn_send ORs
/// bit2 and re-raises the vlsnScheme kernel handoff — the belt reports
/// 7=ok / 3=p3 (the send needle refused — honest degradation).
static VLSN_SCHEME_BITS: std::sync::atomic::AtomicI32 =
    std::sync::atomic::AtomicI32::new(0);
/// b140: set when the send census needle actually landed in the PRECOMPUTED
/// entry — the verifier's deferred retry owns the post-arm TrackedEntity
/// load order (the TT/skip retry protocol form).
static VLSN_SEND_WOVEN: AtomicBool = AtomicBool::new(false);
/// b143(b): set when the IDLE-SERVE send needle (the isrvSend prefix on
/// sendToTrackingPlayers) actually landed — the verifier's deferred retry
/// owns the post-arm TrackedEntity load order. The Java reader refuses
/// without it (the arm state is part of the gate — setIsrvWoven).
static ISRV_SEND_WOVEN: AtomicBool = AtomicBool::new(false);
/// b143(c): set when the seenBy-range census needle (the rgcRemove prefix
/// on removePlayer) actually landed — the same deferred retry protocol.
static RGC_WOVEN: AtomicBool = AtomicBool::new(false);
/// L13: set when the tickListForEach replacement was actually prepared —
/// gates the patch verifier so a -Dcentities.tickListRaw=false refusal does
/// not send it chasing a target that will never be woven.
static TL_WOVEN: AtomicBool = AtomicBool::new(false);
/// L13: set when the weave was deliberately declined (flag off) — the
/// verifier stops retrying the precompute for it.
static TL_DECLINED: AtomicBool = AtomicBool::new(false);
/// L15: the AI floor (GoalSelector microkernel) weave is prepared. The floor
/// itself arms LATER — the verifier flips CeHooks.setAiFloorOn(true) only
/// after the replaced bodies are proven live (gsMirrorTicks moves).
static GOAL_WOVEN: AtomicBool = AtomicBool::new(false);
static GOAL_DECLINED: AtomicBool = AtomicBool::new(false);
static AI_ARMED: AtomicBool = AtomicBool::new(false);
/// L15: the Entity.setTicksFrozen no-op gate weave is prepared.
static FROZEN_WOVEN: AtomicBool = AtomicBool::new(false);
static FROZEN_DECLINED: AtomicBool = AtomicBool::new(false);
static FROZEN_ARMED: AtomicBool = AtomicBool::new(false);
/// L15: the ConversionTracker.setConverting no-op gate weave is prepared.
static CONV_WOVEN: AtomicBool = AtomicBool::new(false);
static CONV_DECLINED: AtomicBool = AtomicBool::new(false);
static CONV_ARMED: AtomicBool = AtomicBool::new(false);
/// L15c: the TrackedEntity.moonrise$tick no-op gate weave is prepared.
static TT_WOVEN: AtomicBool = AtomicBool::new(false);
static TT_DECLINED: AtomicBool = AtomicBool::new(false);
/// b78: the updatePlayer range-skip guard is served (the tsk= belt).
static TSK_WOVEN: AtomicBool = AtomicBool::new(false);
static TSK_DECLINED: AtomicBool = AtomicBool::new(false);
static TT_ARMED: AtomicBool = AtomicBool::new(false);
/// L30: the ChunkMap.newTrackerTick tracker-loop floor weave state.
static TTL_WOVEN: AtomicBool = AtomicBool::new(false);
static TTL_DECLINED: AtomicBool = AtomicBool::new(false);
static TTL_ARMED: AtomicBool = AtomicBool::new(false);
/// B27: the SIT_N belt-mirror probe weave state (SteppedInterpolationTracker
/// addStep + clear). The Java stamp side rides SIT_MIRROR_SCHEME — raised
/// ONLY after BOTH probes landed; any refusal re-zeroes it (fail-closed).
static SIT_WOVEN: AtomicBool = AtomicBool::new(false);
static SIT_DECLINED: AtomicBool = AtomicBool::new(false);
/// B27: the scheme raise is ONE-SHOT and rides the VERIFIER (outside any
/// ClassFileLoadHook callback — the in-callback JNI static call fails
/// silently, observed live on the parity-mobs-on leg: the weave logged
/// licensed, the diag kept sitMirrorScheme=0, the mirror never stamped).
static SIT_RAISED: AtomicBool = AtomicBool::new(false);
/// b116: the SIT-TICKS MIRROR weave state — the THIRD probe on the same
/// class (SteppedInterpolationTracker.updateTracking). The decline paths'
/// vanilla body RMWs ticksSinceLastStep; the probe flushes the b116 mirror
/// BEFORE the body runs (the exactness license: the b116 javap census —
/// the field's COMPLETE vanilla touch surface is updateTracking/addStep/
/// clear + the constructor, each riding a woven prefix). Opt-in until the
/// verdict (the b115/b111 precedent): CE_SITM=1 arms the weave; a refusal
/// or the unset env keeps the exact pre-b116 object RMW (the Java arm
/// sites check sitTicksScheme AND CE_SITM — fail-closed by construction).
static SITM_WOVEN: AtomicBool = AtomicBool::new(false);
static SITM_DECLINED: AtomicBool = AtomicBool::new(false);
static SITM_RAISED: AtomicBool = AtomicBool::new(false);
/// B28: the NM applier position mirror (the setPosRaw probe). The census
/// (scripts/pos_census.py: exactly TWO putfield sites on Entity.position in
/// the whole 10768-class jar — the constructor (pre-registration, monotonic
/// never-recycled ids) and setPosRaw(DDDZ), the chokepoint the 3-arg
/// overload forwards into; setPos*/absSnapTo*/moveTo/reapplyPosition carry
/// NO putfield — they delegate) gives ONE prefix probe the COMPLETE
/// mutation surface. The stamps ride NM_MIRROR_SCHEME — raised ONLY after
/// the probe landed; a refusal re-zeroes it (fail-closed to the exact
/// pre-B28 three-load compare shape).
static NM_WOVEN: AtomicBool = AtomicBool::new(false);
/// B28: the one-shot scheme raise — the same VERIFIER discipline as B27.
static NM_RAISED: AtomicBool = AtomicBool::new(false);
/// L33: the LivingEntity.tickEffects empty-map early-out weave state.
static EFF_WOVEN: AtomicBool = AtomicBool::new(false);
static COLLIDE_WOVEN: AtomicBool = AtomicBool::new(false);
static EFF_DECLINED: AtomicBool = AtomicBool::new(false);
static EFF_ARMED: AtomicBool = AtomicBool::new(false);
/// L18: the Entity.setSharedFlag no-op-write gate weave is prepared.
static FLAGG_WOVEN: AtomicBool = AtomicBool::new(false);
static FLAGG_DECLINED: AtomicBool = AtomicBool::new(false);
static FLAGG_ARMED: AtomicBool = AtomicBool::new(false);
/// b75: the CraftPlayer.canSee mirror weave is served (the csm= belt).
static CS_WOVEN: AtomicBool = AtomicBool::new(false);
/// b76: the flushStep mirror weave is served (the flm= belt).
static FL_WOVEN: AtomicBool = AtomicBool::new(false);
/// b79: the isInRain floor weave is served (the rinf= belt).
static RINF_WOVEN: AtomicBool = AtomicBool::new(false);
static RINF_DECLINED: AtomicBool = AtomicBool::new(false);
/// b107: the inside-blocks air serve weave is served (the inb= belt).
static INSIDE_WOVEN: AtomicBool = AtomicBool::new(false);
static INSIDE_DECLINED: AtomicBool = AtomicBool::new(false);
/// L20b: the Entity.setDeltaMovement same-value no-op gate weave is prepared.
static DELTA_WOVEN: AtomicBool = AtomicBool::new(false);
static DELTA_DECLINED: AtomicBool = AtomicBool::new(false);
static BLOCKFX_WOVEN: AtomicBool = AtomicBool::new(false);
static BLOCKFX_DECLINED: AtomicBool = AtomicBool::new(false);
static DELTA_ARMED: AtomicBool = AtomicBool::new(false);
/// L22a: the Mob.serverAiStep native AI floor weave state.
static MOB_WOVEN: AtomicBool = AtomicBool::new(false);
static MOB_DECLINED: AtomicBool = AtomicBool::new(false);
static MOB_ARMED: AtomicBool = AtomicBool::new(false);
/// N2-M1.5: the zombie-family tick weaves (Zombie + ZombieVillager) — the
/// tick guard must ride the OVERRIDES or the subclass pre/post-super body
/// (the drowning-conversion tracker) keeps running for natives. The
/// per-class woven state lives in PRECOMPUTED (contains_key); this atomic
/// is only the global native-mode refusal.
static ZOMBIE_DECLINED: AtomicBool = AtomicBool::new(false);
/// L26: the Sensing.tick O(1)-clear floor weave state.
static SENSING_WOVEN: AtomicBool = AtomicBool::new(false);
static SENSING_DECLINED: AtomicBool = AtomicBool::new(false);
static SENSING_ARMED: AtomicBool = AtomicBool::new(false);
/// L26: the Entity.getSharedFlag direct-read floor weave state.
static FLAGR_WOVEN: AtomicBool = AtomicBool::new(false);
static FLAGR_DECLINED: AtomicBool = AtomicBool::new(false);
static FLAGR_ARMED: AtomicBool = AtomicBool::new(false);
/// L62: the empty-equipment floors (EnchantmentHelper.tickEffects +
/// LivingEntity.detectEquipmentUpdates) weave state.
static ENCH_WOVEN: AtomicBool = AtomicBool::new(false);
static ENCH_DECLINED: AtomicBool = AtomicBool::new(false);
static ENCH_ARMED: AtomicBool = AtomicBool::new(false);
static EQUIP_WOVEN: AtomicBool = AtomicBool::new(false);
static EQUIP_DECLINED: AtomicBool = AtomicBool::new(false);
static EQUIP_ARMED: AtomicBool = AtomicBool::new(false);
/// L171: the pickup canHold floor weave state.
static CH_WOVEN: AtomicBool = AtomicBool::new(false);
static CH_DECLINED: AtomicBool = AtomicBool::new(false);

fn precompute_item(loader: jni::jobject) {
    // L39: resolve the merge-mirror offsets (despawnRate/count/DATA_ITEM) —
    // failure keeps the MH-based predicate (mergePredTest falls back).
    let _ = cplug_sdk::jni_util::with_attached(|env| {
        let hooks_cls = HOOKS_CLASS_GLOBAL.load(Ordering::Acquire);
        if hooks_cls == 0 {
            return false;
        }
        let cls = hooks_cls as jni::jclass;
        let Some(mid) = env.get_static_method_id(cls, "initMergeMirror", "()V") else {
            return false;
        };
        env.call_static_void_method(cls, mid, &[]);
        if env.exception_check() {
            env.exception_describe();
            env.exception_clear();
        }
        true
    });
    let stash = STASH
        .lock()
        .ok()
        .and_then(|mut s| s.remove(ITEM_ENTITY_CLASS));
    let Some(bytes) = stash else {
        PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
        cplug_sdk::log::info(
            "[c-entities] precompute ItemEntity guard: original bytes not seen at boot",
        );
        return;
    };
    // L6: the tick is COMPUTED natively — a conditional early-return prefix
    // (`if (CeHooks.itemSkip(e)) return;`) suppresses the vanilla body for
    // items the Rust core computes at the flush. The rest-skip era is over
    // (owner directive: compute in Rust, never skip).
    let tick_spec = cplug_sdk::asm::EarlyReturnGuard {
        method_name: "tick",
        method_desc: "()V",
        check_class: HOOKS_CLASS,
        check_name: "itemSkip",
        check_desc: "(Lnet/minecraft/world/entity/item/ItemEntity;)Z",
    };
    let inactive_spec = cplug_sdk::asm::EarlyReturnGuard {
        method_name: "inactiveTick",
        method_desc: "()V",
        check_class: HOOKS_CLASS,
        check_name: "itemInactiveCollect",
        check_desc: "(Lnet/minecraft/world/entity/item/ItemEntity;)Z",
    };
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        let Some(b1) = cplug_sdk::asm::insert_early_return_guard(env, loader, &bytes, &tick_spec)
        else {
            return None;
        };
        cplug_sdk::asm::insert_early_return_guard(env, loader, &b1, &inactive_spec)
    });
    match patched {
        Some(Some(mut b)) if !b.is_empty() => {
            // L3 Rust merge broad-phase (best-effort): weave the early-return
            // guard into mergeWithNeighbours on TOP of the tick guard. A
            // refusal here keeps the module armed with vanilla merges.
            let mspec = cplug_sdk::asm::EarlyReturnGuard {
                method_name: "mergeWithNeighbours",
                method_desc: "()V",
                check_class: HOOKS_CLASS,
                check_name: "mergeScanNative",
                check_desc: "(Lnet/minecraft/world/entity/item/ItemEntity;)Z",
            };
            match cplug_sdk::jni_util::with_attached(|env| {
                cplug_sdk::asm::insert_early_return_guard(env, loader, &b, &mspec)
            }) {
                Some(Some(b2)) if !b2.is_empty() => {
                    b = b2;
                    MERGE_WOVEN.store(true, Ordering::Release);
                    cplug_sdk::log::info(
                        "[c-entities] precomputed ItemEntity skip guard + merge fast path",
                    );
                }
                _ => {
                    cplug_sdk::log::info(
                        "[c-entities] merge fast path refused — vanilla merge kept (arm continues)",
                    );
                }
            }
            // L172: the iget floor — replace getItem()'s body with the
            // javap-exact plain-load replay (the B13-gate items leg put the
            // vanilla SynchedEntityData chain at 4.13% of the ON tick under
            // the pickup). Best-effort: a refusal keeps the vanilla body;
            // the woven body's own guards route the exact chain (the
            // IGET_OFF latch — the safe direction).
            //
            // L172b diagnostics: the helper's failure paths are INVISIBLE
            // in the CI sink (the arm-sequence log::info calls never reach
            // it, a helper throw only rides stderr LAST_ERROR) while the
            // B14 profiles read iget=0/0/0/0/0 with the vanilla chain alive
            // — so the outcome is bit-packed into CeHooks.igetArm and read
            // off the hook line: bit0/1 the stash has the "getItem" name /
            // the method desc UTF8; bit2 the post-step bytes carry the
            // igetMirror bridge (the weave APPLIED); bit3 the helper
            // returned null/empty (a throw — LAST_ERROR rode stderr);
            // bit4 Some-but-byte-identical (the SILENT PASSTHROUGH — the
            // helper did not match the method); bit5/6 the post-guard
            // input bytes have the name / the desc UTF8. The local probe
            // (scripts/iget_probe) proves the helper + spec + serialization
            // weave the jar bytes (delta=+214) and the output VERIFIES.
            fn has_ascii(hay: &[u8], needle: &[u8]) -> bool {
                hay.windows(needle.len()).any(|w| w == needle)
            }
            let mut bits: i32 = if has_ascii(&bytes, b"getItem") { 1 } else { 0 }
                | if has_ascii(&bytes, b"()Lnet/minecraft/world/item/ItemStack;") { 2 } else { 0 }
                | if has_ascii(&b, b"getItem") { 32 } else { 0 }
                | if has_ascii(&b, b"()Lnet/minecraft/world/item/ItemStack;") { 64 } else { 0 };
            let iget_res = cplug_sdk::jni_util::with_attached(|env| {
                cplug_sdk::asm::replace_body(env, loader, &b, &item_iget_spec())
            });
            match iget_res {
                Some(Some(b3)) if !b3.is_empty() => {
                    let woven = has_ascii(&b3, b"igetMirror");
                    let passthrough = b3 == b;
                    if woven {
                        bits |= 4;
                        IGET_WOVEN.store(true, Ordering::Release);
                    } else if passthrough {
                        bits |= 16;
                    } else {
                        bits |= 4;
                    }
                    b = b3;
                    cplug_sdk::log::info(&format!(
                        "[c-entities] iget floor step done, bits={bits}",
                    ));
                }
                _ => {
                    bits |= 8;
                    cplug_sdk::log::info(&format!(
                        "[c-entities] iget floor step refused, bits={bits}",
                    ));
                }
            }
            let _ = set_java_int("igetArm", bits);
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(ITEM_ENTITY_CLASS, b);
            }
            if !MERGE_WOVEN.load(Ordering::Acquire) {
                cplug_sdk::log::info("[c-entities] precomputed ItemEntity skip guard (target 432)");
            }
        }
        _ => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] FAILED to precompute ItemEntity guard — vanilla tick kept",
            );
        }
    }
}

/// b15 edget floor: the SynchedEntityData.get(accessor) weave — the
/// javap-exact two-hop replay (get = getItem(acc).getValue(), the L173
/// block in CeHooks). The class loads at boot (pre-arm): the byte hook
/// stashes the original bytes; this step weaves at arm and the retransform
/// pass serves them (the ItemEntity shape). The bridge is UNTYPED
/// (get returns Object at erasure — no cast needed at bytecode level):
/// invokestatic CeHooks.edGetMirror(SynchedEntityData,EntityDataAccessor)
/// Object, COMPUTE_FRAMES rebuilds the stack map. Best-effort: a refusal
/// keeps the vanilla body; the mirror's guards route the exact chain (the
/// EDGET_OFF latch — the safe direction).
fn precompute_synched(loader: jni::jobject) {
    fn has_ascii(hay: &[u8], needle: &[u8]) -> bool {
        hay.windows(needle.len()).any(|w| w == needle)
    }
    let Some(bytes) = STASH
        .lock()
        .ok()
        .and_then(|mut s| s.remove(SYNCHED_CLASS))
    else {
        // The class never booted pre-arm (no entity constructed yet) — the
        // byte hook owns its first load (BRIDGE_READY is stored right after
        // this step... it is NOT: precompute_synched runs BEFORE the
        // BRIDGE_READY store, so a not-yet-loaded class would stash-and-
        // serve-vanilla forever). The bench boots construct entities before
        // the arm (the world load); a fully-lazy boot keeps vanilla get()
        // — the honest no-op, the hook-line edArm=0 names it.
        PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
        cplug_sdk::log::info(
            "[c-entities] edget precompute guard: SynchedEntityData bytes not seen at boot",
        );
        set_java_int("edArm", 0);
        return;
    };
    let mut bits: i32 = if has_ascii(&bytes, b"get") { 1 } else { 0 }
        | if has_ascii(
            &bytes,
            b"(Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;",
        ) {
            2
        } else {
            0
        };
    let res = cplug_sdk::jni_util::with_attached(|env| {
        cplug_sdk::asm::replace_body(env, loader, &bytes, &edget_spec())
    });
    match res {
        Some(Some(b3)) if !b3.is_empty() => {
            let woven = has_ascii(&b3, b"edGetMirror");
            let passthrough = b3 == bytes;
            if woven {
                bits |= 4;
                EDGET_WOVEN.store(true, Ordering::Release);
            } else if passthrough {
                bits |= 16;
            } else {
                bits |= 4;
            }
            // bits 5/6: the helper INPUT bytes carry the name/desc (the
            // shape-parity with the iget arm bits; the input is the stash).
            bits |= if has_ascii(&bytes, b"get") { 32 } else { 0 }
                | if has_ascii(
                    &bytes,
                    b"(Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;",
                ) {
                    64
                } else {
                    0
                };
            cplug_sdk::log::info(&format!("[c-entities] edget floor step done, bits={bits}"));
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(SYNCHED_CLASS, b3);
            }
        }
        _ => {
            bits |= 8;
            cplug_sdk::log::info(&format!("[c-entities] edget floor step refused, bits={bits}"));
        }
    }
    set_java_int("edArm", bits);
}

/// L7 dispatch takeover: the tick is suppressed ONE LEVEL HIGHER — a
/// conditional early-return prefix on `ServerLevel.tickNonPassenger(Entity)`:
///
///   if (CeHooks.itemDispatch(entity)) return;
///   ...vanilla dispatcher: setOldPosAndRot, tickCount++/totalEntityAge++,
///      profiler, checkIfActive (AABB vs players), tick()/inactiveTick(),
///      postTick (handlePortal), passengers...
///
/// For a dispatch-owned item the Rust core computes the equivalent of the
/// ENTIRE body natively (active: full physics tick; inactive: the
/// inactiveTick semantics), and the applier mirrors the dispatcher's
/// tickCount/totalEntityAge side effects. A suppressed item therefore skips
/// setOldPosAndRot (5% of tick CPU at 100k items), the per-entity profiler
/// push (a lambda alloc per entity per tick), checkIfActive's AABB work and
/// the tick() entry itself — the Java per-item floor collapses to the guard.
///
/// BEST-EFFORT: if this weave is refused, the module still arms at the L6
/// level (the ItemEntity.tick guard computes the tick natively; only the
/// dispatcher floor stays vanilla).
fn precompute_serverlevel(loader: jni::jobject) {
    let stash = STASH
        .lock()
        .ok()
        .and_then(|mut s| s.remove(SERVER_LEVEL_CLASS));
    let Some(bytes) = stash else {
        PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
        cplug_sdk::log::info(
            "[c-entities] precompute ServerLevel dispatch: original bytes not seen at boot",
        );
        return;
    };
    let spec = cplug_sdk::asm::EarlyReturnGuard {
        method_name: "tickNonPassenger",
        method_desc: "(Lnet/minecraft/world/entity/Entity;)V",
        check_class: HOOKS_CLASS,
        check_name: "itemDispatch",
        check_desc: "(Lnet/minecraft/world/entity/Entity;)Z",
    };
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        cplug_sdk::asm::insert_early_return_guard(env, loader, &bytes, &spec)
    });
    match patched {
        Some(Some(b)) if !b.is_empty() => {
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(SERVER_LEVEL_CLASS, b);
            }
            cplug_sdk::log::info("[c-entities] precomputed ServerLevel dispatch guard");
        }
        _ => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] FAILED to precompute ServerLevel dispatch — L6 tick guard kept",
            );
        }
    }
}

fn patch_serverlevel(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_serverlevel_inner(bytes))
        .ok()
        .flatten()
}

fn patch_serverlevel_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        // Boot load: stash the original bytes, stay vanilla. The guard is
        // woven at arm time (precompute_serverlevel) — outside the callback.
        let mut st = STASH.lock().ok()?;
        st.entry(SERVER_LEVEL_CLASS)
            .or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED.lock().ok()?.get(SERVER_LEVEL_CLASS).cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] patched ServerLevel tickNonPassenger dispatch guard",
            );
            Some(b)
        }
        _ => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] FAILED to patch ServerLevel dispatch — vanilla kept",
            );
            None
        }
    }
}

/// L12 push dispatch takeover: a conditional early-return prefix on
/// `LivingEntity.pushEntities()`:
///
///   if (CeHooks.pushDispatch(this)) return;
///   ...vanilla pushEntities: isPushable gate, team rule, cramming audit,
///      getPushableEntities query, the doPush force loop...
///
/// For a kernel-owned living entity the Rust push core computes the ENTIRE
/// body natively (pushable-only index scan, exact f64 intersects, the
/// Entity.push force math in vanilla candidate order, numCollisions
/// bookkeeping); the Java guard applies the self writeback + cramming hurt.
/// The doc-21 profile put 79.95% of the mixed-150k server thread inside the
/// vanilla body's section scans — this weave removes the query and the
/// per-pair Java floor while the observable push semantics stay byte-faithful
/// (constants, order, RNG consumption all ported from the 26.3 bytecode).
///
/// BEST-EFFORT: a refusal here keeps the module armed with vanilla pushes.
fn precompute_livingentity(loader: jni::jobject) {
    let stash = STASH
        .lock()
        .ok()
        .and_then(|mut s| s.remove(LIVING_ENTITY_CLASS));
    let Some(bytes) = stash else {
        PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
        cplug_sdk::log::info(
            "[c-entities] precompute LivingEntity push guard: original bytes not seen at boot",
        );
        return;
    };
    // NOTE: check_desc MUST equal the Java method's exact descriptor —
    // pushDispatch(Entity) — or the woven call fails to LINK at runtime
    // (NoSuchMethodError per entity tick, and Paper 26.3 DISCARDS entities
    // that throw in their tick; the first CI run lost every zombie to
    // exactly this). Passing the receiver as the base Entity type is the
    // itemDispatch pattern (widening is verifier-clean).
    let push_spec = cplug_sdk::asm::EarlyReturnGuard {
        method_name: "pushEntities",
        method_desc: "()V",
        check_class: HOOKS_CLASS,
        check_name: "pushDispatch",
        check_desc: "(Lnet/minecraft/world/entity/Entity;)Z",
    };
    // L20 quiet-travel floor: the same class carries the second guard.
    // Op 5 (EARLY_RETURN_GUARD2) is REQUIRED here: the op-4 helper guesses
    // the receiver slot from the descriptor (a reference first-param reads
    // as local 1), which is correct only for no-arg instance methods and
    // statics — travel(Vec3) loaded the VEC3 as the receiver and the JVM
    // rejected the class (FAILS_VERIFICATION, "Vec3 is not assignable to
    // LivingEntity", javap-confirmed bci@1). Op 5 loads local 0 explicitly.
    let travel_spec = cplug_sdk::asm::EarlyReturnGuard2 {
        method_name: "travel",
        method_desc: "(Lnet/minecraft/world/phys/Vec3;)V",
        check_class: HOOKS_CLASS,
        check_name: "mobTravelNative",
        check_desc: "(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/phys/Vec3;)Z",
    };
    // L33: the tickEffects empty-map early-out — a THIRD independent guard
    // on the same class, chained after whatever the mode selection kept.
    // tickEffects()V is a NO-ARG instance method — op-4 (receiver-only,
    // the descriptor's reference first-param reads as local 0) is the
    // correct op; op-5 (guard2) refuses it ("bad first param") because it
    // demands a real first argument (the same lesson as the travel note
    // below, mirrored).
    let eff_ok = read_java_flag("EFF_FLAG_ON") == Some(true)
        && prove_handles("initEffHandles", "EFF_HANDLES_OK") == Some(true);
    if !eff_ok {
        EFF_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] tickEffects gate declined (flag/handles) — vanilla kept",
        );
    }
    let eff_spec = cplug_sdk::asm::EarlyReturnGuard {
        method_name: "tickEffects",
        method_desc: "()V",
        check_class: HOOKS_CLASS,
        check_name: "tickEffectsNoOp",
        check_desc: "(Lnet/minecraft/world/entity/LivingEntity;)Z",
    };
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        // CE_WEAVE_MODE=push|travel|both (default both) — the bisect lever
        // for the two-guard FAILS_VERIFICATION hunt
        let mode = std::env::var("CE_WEAVE_MODE").unwrap_or_else(|_| "both".into());
        let base = match mode.as_str() {
            "push" => cplug_sdk::asm::insert_early_return_guard(env, loader, &bytes, &push_spec),
            "travel" => {
                cplug_sdk::asm::insert_early_return_guard2(env, loader, &bytes, &travel_spec)
            }
            _ => {
                // The two guards are INDEPENDENT prefixes on the same class:
                // a refusal of one keeps the other (both are optional weaves).
                let Some(b1) =
                    cplug_sdk::asm::insert_early_return_guard(env, loader, &bytes, &push_spec)
                else {
                    return cplug_sdk::asm::insert_early_return_guard2(
                        env,
                        loader,
                        &bytes,
                        &travel_spec,
                    );
                };
                let Some(b2) =
                    cplug_sdk::asm::insert_early_return_guard2(env, loader, &b1, &travel_spec)
                else {
                    return Some(b1); // the push guard alone
                };
                Some(b2)
            }
        };
        // L33 chain: a refusal of the tickEffects guard keeps the base
        // guards (all three are optional weaves).
        if !eff_ok {
            return base;
        }
        let base = match base {
            Some(b) => {
                match cplug_sdk::asm::insert_early_return_guard(env, loader, &b, &eff_spec) {
                    Some(b2) => {
                        EFF_WOVEN.store(true, Ordering::Release);
                        Some(b2)
                    }
                    None => Some(b),
                }
            }
            None => {
                // no base guard survived; the eff guard alone is still worth
                // applying — vanilla keeps the other two bodies.
                match cplug_sdk::asm::insert_early_return_guard(env, loader, &bytes, &eff_spec) {
                    Some(b2) => {
                        EFF_WOVEN.store(true, Ordering::Release);
                        Some(b2)
                    }
                    None => None,
                }
            }
        };
        // L38 chain: the collide fast path (CE_COLLIDE=0 disables). An
        // OPTIONAL ReplaceBody — a refusal keeps the guards above.
        if std::env::var("CE_COLLIDE").as_deref() == Ok("0") {
            return base;
        }
        let collide_spec = cplug_sdk::asm::ReplaceBody {
            method_name: "canCollideWithBukkit",
            method_desc: "(Lnet/minecraft/world/entity/Entity;)Z",
            bridge_owner: HOOKS_CLASS,
            bridge_name: "canCollideWithBukkit$",
            bridge_desc:
                "(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/Entity;)Z",
            args: &[
                cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' },
                cplug_sdk::asm::ArgSpec::Local { slot: 1, ty: b'L' },
            ],
        };
        let guarded: Option<Vec<u8>> = match base {
            Some(b) => match cplug_sdk::asm::replace_body(env, loader, &b, &collide_spec) {
                Some(b2) if !b2.is_empty() => {
                    COLLIDE_WOVEN.store(true, Ordering::Release);
                    Some(b2)
                }
                _ => Some(b),
            },
            None => match cplug_sdk::asm::replace_body(env, loader, &bytes, &collide_spec) {
                Some(b2) if !b2.is_empty() => {
                    COLLIDE_WOVEN.store(true, Ordering::Release);
                    Some(b2)
                }
                _ => None,
            },
        };
        // L62b chain: the detectEquipmentUpdates empty-equipment ReplaceBody
        // (the per-mob equipment-change scan — 39.3% of the mobs leg's
        // ImmutableList$ListItr leaves). OPTIONAL: a refusal keeps every
        // guard above. The bridge's decline path replays the protected trio
        // via the handles proven here; arming stays verifier-gated.
        let equip_ok = read_java_flag("EQUIP_FLAG_ON") == Some(true)
            && prove_handles("initEquipHandles", "EQUIP_HANDLES_OK") == Some(true);
        if !equip_ok {
            EQUIP_DECLINED.store(true, Ordering::Release);
            cplug_sdk::log::info(
                "[c-entities] equipUpdates floor declined (flag/handles) — vanilla kept",
            );
        }
        let equip_spec = cplug_sdk::asm::ReplaceBody {
            method_name: "detectEquipmentUpdates",
            method_desc: "()V",
            bridge_owner: HOOKS_CLASS,
            bridge_name: "equipUpdates$",
            bridge_desc: "(Lnet/minecraft/world/entity/LivingEntity;)V",
            args: &[cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' }],
        };
        let guarded = if equip_ok {
            match guarded {
                Some(b) => match cplug_sdk::asm::replace_body(env, loader, &b, &equip_spec) {
                    Some(b2) if !b2.is_empty() => {
                        EQUIP_WOVEN.store(true, Ordering::Release);
                        Some(b2)
                    }
                    _ => Some(b),
                },
                None => match cplug_sdk::asm::replace_body(env, loader, &bytes, &equip_spec) {
                    Some(b2) if !b2.is_empty() => {
                        EQUIP_WOVEN.store(true, Ordering::Release);
                        Some(b2)
                    }
                    _ => None,
                },
            }
        } else {
            guarded
        };
        // L38f chain: the die-probe feed for the push view (doc 40). The
        // cramming audit reads hits/nonPass from the mirror; a dying mob's
        // flags are stale for its whole ~20-tick deathTime animation (no
        // box/delta events) unless THIS prefix recomputes them — at the
        // die() entry hp is already <= 0 (hurtServer deducted it before
        // calling die, javap-verified), so the refresh clears PF_PUSHABLE
        // and the corpse leaves the kernel's view in the same tick.
        // INDEPENDENT of the guards above: applied to whatever survived
        // them (or to the original bytes), optional on refusal.
        match guarded {
            Some(b) => match patch::insert_static_call_at_start(
                b.clone(),
                "die",
                DIE_DESC,
                HOOKS_CLASS,
                "probeDie",
                PROBE_ENTITY_DESC,
                &[(0, b'L')],
            ) {
                Ok(b2) => Some(weave_lhurt_probe(b2)),
                Err(e) => {
                    PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
                    cplug_sdk::log::info(&format!(
                        "[c-entities] LivingEntity.die probe refused: {e}"
                    ));
                    Some(b)
                }
            },
            None => match patch::insert_static_call_at_start(
                bytes.to_vec(),
                "die",
                DIE_DESC,
                HOOKS_CLASS,
                "probeDie",
                PROBE_ENTITY_DESC,
                &[(0, b'L')],
            ) {
                Ok(b2) => Some(weave_lhurt_probe(b2)),
                Err(e) => {
                    PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
                    cplug_sdk::log::info(&format!(
                        "[c-entities] LivingEntity.die probe refused: {e}"
                    ));
                    None
                }
            },
        }
    });
    // b24 PFC: the isCollidable cache bridge — the javap-exact vanilla body
    // with the tick-thread chunk-answer cache on the isPositionEntityTicking
    // site. Gated on the FEED being live (PFC_WOVEN — precompute_new_chunk_
    // holder ran FIRST in the arm sequence): no cache without its
    // invalidation, no dead bridge (the b22 guard-cost lesson). A refusal
    // here keeps the vanilla isCollidable (the class is optional for the
    // cut — the rest of the chain survives).
    let patched = if PFC_WOVEN.load(Ordering::Acquire) {
        match patched {
            Some(Some(b)) if !b.is_empty() => {
                let woven = cplug_sdk::jni_util::with_attached(|env| {
                    cplug_sdk::asm::replace_body(env, loader, &b, &pfc_collidable_spec())
                });
                match woven {
                    Some(Some(b2)) if !b2.is_empty() => {
                        cplug_sdk::log::info(
                            "[c-entities] patched LivingEntity.isCollidable (the PFC cache bridge)",
                        );
                        Some(Some(b2))
                    }
                    _ => {
                        PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
                        cplug_sdk::log::info(
                            "[c-entities] FAILED to weave the PFC isCollidable bridge — vanilla kept",
                        );
                        Some(Some(b))
                    }
                }
            }
            other => other,
        }
    } else {
        patched
    };
    match patched {
        Some(Some(b)) if !b.is_empty() => {
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(LIVING_ENTITY_CLASS, b.clone());
            }
            // CE_DUMP_CLASSES=/dir: dump the patched bytes for standalone
            // verifier diagnosis (the two-guard FAILS_VERIFICATION hunt)
            if let Ok(dir) = std::env::var("CE_DUMP_CLASSES") {
                let _ = std::fs::write(format!("{}/LivingEntity.patched.class", dir), &b);
            }
            if EFF_WOVEN.load(Ordering::Acquire) {
                cplug_sdk::log::info(
                    "[c-entities] precomputed LivingEntity push + quiet-travel + tickEffects guards",
                );
            } else {
                cplug_sdk::log::info(
                    "[c-entities] precomputed LivingEntity push + quiet-travel guards",
                );
            }
        }
        _ => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] FAILED to precompute LivingEntity guards — vanilla kept",
            );
        }
    }
}

fn patch_livingentity(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_livingentity_inner(bytes))
        .ok()
        .flatten()
}

/// L81 hunt: the LivingEntity.hurtServer prefix probe — names EVERY
/// living-entity hurt (damage type + amount) inside the PH_DUMP window.
/// The LRF armor-draw diff (RemoveBinomial) proved the kernel's cramming
/// audit diverges from vanilla's live list in BOTH directions (mobs t=143
/// ON-extra hurt, mixed t=146 / spread t=145 OFF-extra); this probe is the
/// ON leg's hurt ledger against the OFF leg's LRF draw stream. Chained
/// AFTER the die-probe weave: applied to whatever bytes survived it,
/// optional on refusal (hunt-only instrument — the module ships without
/// needing it). Window-gated hook body: zero hot-path cost outside
/// PH_DUMP.
fn weave_lhurt_probe(b: Vec<u8>) -> Vec<u8> {
    const HURT_DESC: &str =
        "(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/damagesource/DamageSource;F)Z";
    const PROBE_LHURT_DESC: &str =
        "(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/damagesource/DamageSource;F)V";
    match patch::insert_static_call_at_start(
        b.clone(),
        "hurtServer",
        HURT_DESC,
        HOOKS_CLASS,
        "probeLHurt",
        PROBE_LHURT_DESC,
        // hurtServer is an INSTANCE method: slot 0 = this (LivingEntity),
        // slot 1 = ServerLevel (not passed), slot 2 = DamageSource,
        // slot 3 = the float amount. The e2e's JVMTI_ERROR_FAILS_VERIFICATION
        // (run 41651515234) was THIS map reading (0,1,2) with 'F' on the
        // DamageSource slot — ALOAD of a reference into the bridge's float
        // param fails verification and the module's fail-closed stop killed
        // the server at the deferred retransform.
        &[(0, b'L'), (2, b'L'), (3, b'F')],
    ) {
        Ok(b2) => b2,
        Err(e) => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(&format!(
                "[c-entities] LivingEntity.hurtServer probe refused: {e}"
            ));
            b
        }
    }
}

/// L62a: EnchantmentHelper byte hook — the stash/serve pattern.
fn patch_ench(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_ench_inner(bytes))
        .ok()
        .flatten()
}

fn patch_ench_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        // Boot load: stash the original bytes, stay vanilla. The floor is
        // woven by the verifier (precompute_ench).
        let mut st = STASH.lock().ok()?;
        st.entry(ENCH_HELPER_CLASS)
            .or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED.lock().ok()?.get(ENCH_HELPER_CLASS).cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info("[c-entities] patched EnchantmentHelper tickEffects floor");
            Some(b)
        }
        _ if !ENCH_WOVEN.load(Ordering::Acquire) && !ENCH_DECLINED.load(Ordering::Acquire) => {
            let mut st = STASH.lock().ok()?;
            st.entry(ENCH_HELPER_CLASS)
                .or_insert_with(|| bytes.to_vec());
            cplug_sdk::log::info(
                "[c-entities] EnchantmentHelper bytes stashed post-arm — verifier will decide",
            );
            None
        }
        _ => None,
    }
}

/// L62a: the deferred weave — the empty-equipment early-return PREFIX on
/// EnchantmentHelper.tickEffects (op-5 guard2: a STATIC method, so locals
/// 0+1 are its two parameters — ServerLevel, LivingEntity). The vanilla
/// body stays intact behind the check; the L62a lesson (2026-11-02, parity
/// mobs-ON mass removal) outlaws the ReplaceBody+replay shape here: a
/// replay into the woven static re-enters the guard and recurses until
/// StackOverflowError. No Unsafe handles are needed (the gate is
/// public-API only), so the weave applies right after the knob check; the
/// GATE arming stays verifier-gated on the enchCalls liveness.
fn precompute_ench(loader: jni::jobject) {
    let stash = STASH
        .lock()
        .ok()
        .and_then(|mut s| s.remove(ENCH_HELPER_CLASS));
    let Some(bytes) = stash else {
        PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
        cplug_sdk::log::info("[c-entities] precompute Ench floor: original bytes not seen at boot");
        return;
    };
    if read_java_flag("ENCH_FLAG_ON") != Some(true) {
        ENCH_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] enchTick floor declined (centities.enchTick) — vanilla kept",
        );
        return;
    }
    let spec = cplug_sdk::asm::EarlyReturnGuard2 {
        method_name: "tickEffects",
        method_desc:
            "(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/LivingEntity;)V",
        check_class: HOOKS_CLASS,
        check_name: "enchGate$",
        check_desc:
            "(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/LivingEntity;)Z",
    };
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        cplug_sdk::asm::insert_early_return_guard2(env, loader, &bytes, &spec)
    });
    match patched {
        Some(Some(b)) if !b.is_empty() => {
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(ENCH_HELPER_CLASS, b.clone());
            }
            ENCH_WOVEN.store(true, Ordering::Release);
            cplug_sdk::log::info(
                "[c-entities] precomputed EnchantmentHelper tickEffects floor (op-5 prefix)",
            );
        }
        _ => {
            ENCH_DECLINED.store(true, Ordering::Release);
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] FAILED to precompute EnchantmentHelper floor — vanilla kept",
            );
        }
    }
}

/// L14 tracker fast gate: boot-time hook stashes the original bytes; the
/// guard is woven at arm time (precompute_serverentity). The weave is an
/// early-return prefix — the vanilla sendChanges body stays intact behind
/// it, so any refusal is vanilla by construction.
fn patch_serverentity(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_serverentity_inner(bytes))
        .ok()
        .flatten()
}

fn patch_serverentity_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        let mut st = STASH.lock().ok()?;
        st.entry(SERVER_ENTITY_CLASS)
            .or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED.lock().ok()?.get(SERVER_ENTITY_CLASS).cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info("[c-entities] patched ServerEntity.sendChanges fast gate");
            Some(b)
        }
        _ if !SE_WOVEN.load(Ordering::Acquire) => {
            // Not woven YET (the class loaded after the arm — its bytes are
            // stashed here and the patch verifier completes the weave outside
            // any ClassFileLoadHook callback). Vanilla until then.
            let mut st = STASH.lock().ok()?;
            st.entry(SERVER_ENTITY_CLASS)
                .or_insert_with(|| bytes.to_vec());
            cplug_sdk::log::info(
                "[c-entities] ServerEntity bytes stashed post-arm — verifier will weave",
            );
            None
        }
        _ => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] FAILED to patch ServerEntity.sendChanges — vanilla kept",
            );
            None
        }
    }
}

/// L13 tick-list raw walk: the body of EntityTickList.forEach is REPLACED
/// (not prefixed) — the vanilla body cannot stay behind a full-body
/// replacement, so the exactness burden sits entirely on the mirror. The
/// -Dcentities.tickListRaw=false refusal happens at precompute time and
/// leaves the class untouched (no PATCHES_FAIL: a deliberate disable is not
/// a failure).
fn patch_entityticklist(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_entityticklist_inner(bytes))
        .ok()
        .flatten()
}

/// L15: GoalSelector byte hook — stash before the arm / serve precomputed
/// after the retransform. The bodies themselves carry the pre-arm mirror.
fn patch_goalselector(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_goalselector_inner(bytes))
        .ok()
        .flatten()
}

/// L22a: Mob byte hook — same stash/serve pattern as GoalSelector.
/// L81b hunt: the Mob.burnUndead prefix probe — names every sunlight-burn
/// event inside the PH_DUMP window. javap 26.3: burnUndead consumes the
/// ENTITY random twice (the isSunBurnTick nextFloat roll in aiStep + the
/// nextInt(2) here) and one LEVEL.random draw per enchanted damageable
/// piece (hurtAndBreak -> processDurabilityChange -> RemoveBinomial) —
/// ALL without hurtServer, which is why the L81 LHURT ledger printed
/// nothing on a leg whose LRC/LRF showed identical burn draws. The
/// engine hunt's t=143 +1 Level.random draw rides this path (a burn-roll
/// flip after an ENTITY-random split), so this probe + the OFF leg's
/// RemoveBinomial lines localize the flipping mob. Chained into BOTH
/// serve paths (the engine cache inside precompute_mob and the shipped
/// declined arm of patch_mob_inner). Window-gated hook body, optional on
/// refusal.
fn weave_burn_probe(b: Vec<u8>) -> Vec<u8> {
    match patch::insert_static_call_at_start(
        b.clone(),
        "burnUndead",
        "()V",
        HOOKS_CLASS,
        "probeBurn",
        "(Lnet/minecraft/world/entity/Entity;)V",
        &[(0, b'L')],
    ) {
        Ok(b2) => b2,
        Err(e) => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(&format!("[c-entities] Mob.burnUndead probe refused: {e}"));
            b
        }
    }
}

fn patch_mob(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_mob_inner(bytes))
        .ok()
        .flatten()
}

/// N2-M1.5: the zombie-family byte hook — same stash-or-serve contract as
/// the Mob hook, keyed per class. The woven bytes (the nativeMobTick guard
/// at the head of the class's tick()V) come from precompute_zombie_family;
/// a native-mode-off boot serves vanilla (the guard is never precomputed,
/// the bytes are stashed once and never re-woven).
fn patch_zombie_family(bytes: &[u8], cls: &'static str) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_zombie_family_inner(bytes, cls))
        .ok()
        .flatten()
}

fn patch_zombie_family_inner(bytes: &[u8], cls: &'static str) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        let mut st = STASH.lock().ok()?;
        st.entry(cls).or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED.lock().ok()?.get(cls).cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info("[c-entities] patched zombie-family tick guard");
            Some(b)
        }
        _ if !ZOMBIE_DECLINED.load(Ordering::Acquire) => {
            let mut st = STASH.lock().ok()?;
            st.entry(cls).or_insert_with(|| bytes.to_vec());
            cplug_sdk::log::info("[c-entities] zombie bytes stashed post-arm — verifier will weave");
            None
        }
        _ => None, // native mode off: vanilla serves
    }
}

/// N2-M1.5: the zombie-family tick weave. Only armed in native mode
/// (CE_NATIVE_MOB=1 without centities.mobAi): one op-4 guard at the head of
/// the class's tick()V — check `nativeMobTick(Mob)Z` (the receiver widens
/// Zombie→Mob, verifier-clean). The check does the first-sight
/// classification AND the in-store skip, so the whole override body (the
/// drowning-conversion tracker + the super chain) dies in one early return.
fn precompute_zombie_family(loader: jni::jobject, cls: &'static str) {
    let native_mob = read_java_flag("NATIVE_MOB_ON_INIT") == Some(true);
    let mob_ai = read_java_flag("MOB_AI_ON_INIT") == Some(true);
    if !native_mob || mob_ai {
        ZOMBIE_DECLINED.store(true, Ordering::Release);
        return;
    }
    let Some(bytes) = STASH.lock().ok().and_then(|mut s| s.remove(cls)) else {
        cplug_sdk::log::info(&format!(
            "[c-entities] {cls} not stashed yet — zombie-family tick weave deferred to the verifier"
        ));
        return;
    };
    let spec = cplug_sdk::asm::EarlyReturnGuard {
        method_name: "tick",
        method_desc: "()V",
        check_class: HOOKS_CLASS,
        check_name: "nativeMobTick",
        check_desc: "(Lnet/minecraft/world/entity/Mob;)Z",
    };
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        cplug_sdk::asm::insert_early_return_guard(env, loader, &bytes, &spec)
    });
    match patched {
        Some(Some(b)) if !b.is_empty() => {
            // NO burnUndead probe here (the m10k-native5 forensics): the
            // probe's insert_static_call_at_start looks up burnUndead()V in
            // the TARGET class's method table — the zombie family does not
            // declare it (javap 26.3: burnUndead is Mob-private, Zombie
            // inherits), so the chain PATCHES_FAIL++ed on every
            // CE_NATIVE_MOB=1 boot and the arm gate (fail==0) killed the
            // whole wholesale wire. The burn hunt rides the Mob weave only.
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(cls, b);
            }
            cplug_sdk::log::info(&format!(
                "[c-entities] precomputed zombie-family tick guard ({cls})"
            ));
        }
        _ => {
            cplug_sdk::log::info(&format!(
                "[c-entities] FAILED to precompute the zombie-family tick guard ({cls}) — vanilla kept"
            ));
        }
    }
}

fn patch_mob_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    eprintln!(
        "[c-entities] MOB-HOOK pass (dbg) bridge_ready={}",
        BRIDGE_READY.load(Ordering::Acquire)
    );
    if !BRIDGE_READY.load(Ordering::Acquire) {
        let mut st = STASH.lock().ok()?;
        st.entry(MOB_CLASS).or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED.lock().ok()?.get(MOB_CLASS).cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info("[c-entities] patched Mob AI floor guard");
            Some(b)
        }
        _ if !MOB_WOVEN.load(Ordering::Acquire) && !MOB_DECLINED.load(Ordering::Acquire) => {
            let mut st = STASH.lock().ok()?;
            st.entry(MOB_CLASS).or_insert_with(|| bytes.to_vec());
            cplug_sdk::log::info("[c-entities] Mob bytes stashed post-arm — verifier will decide");
            None
        }
        _ => {
            // The AI floor is declined (the SHIPPED config): the Mob class
            // serves vanilla. The L81b burn probe STILL weaves — the engine
            // hunt needs the burn ledger in BOTH configs. NO idempotency
            // flag: JVMTI hands the hook the ORIGINAL bytes on every pass
            // (the 697 comment), so each pass gets exactly one insert — the
            // flag would only kill the re-application on the LIVE class
            // after the boot retransform landed on the doomed bootstrap
            // object (the smoke-8 lesson: the arm line + rc=0 + a dump with
            // the probe, and ZERO executions — the live class was vanilla).
            let b2 = weave_burn_probe(bytes.to_vec());
            eprintln!(
                "[c-entities] MOB-HOOK declined-arm woven delta={}",
                b2.len() as isize - bytes.len() as isize
            );
            if b2.len() != bytes.len() {
                if let Ok(dir) = std::env::var("CE_DUMP_CLASSES") {
                    let _ = std::fs::write(format!("{dir}/Mob.patched.class"), &b2);
                }
                Some(b2)
            } else {
                None
            }
        }
    }
}

fn patch_goalselector_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        let mut st = STASH.lock().ok()?;
        st.entry(GOAL_SELECTOR_CLASS)
            .or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED.lock().ok()?.get(GOAL_SELECTOR_CLASS).cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info("[c-entities] patched GoalSelector microkernel");
            Some(b)
        }
        _ if !GOAL_WOVEN.load(Ordering::Acquire) && !GOAL_DECLINED.load(Ordering::Acquire) => {
            let mut st = STASH.lock().ok()?;
            st.entry(GOAL_SELECTOR_CLASS)
                .or_insert_with(|| bytes.to_vec());
            cplug_sdk::log::info(
                "[c-entities] GoalSelector bytes stashed post-arm — verifier will decide",
            );
            None
        }
        _ => None,
    }
}

/// L15: ConversionTracker byte hook — same stash/serve pattern.
fn patch_conversion(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_conversion_inner(bytes))
        .ok()
        .flatten()
}

fn patch_conversion_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        let mut st = STASH.lock().ok()?;
        st.entry(CONVERSION_TRACKER_CLASS)
            .or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED
        .lock()
        .ok()?
        .get(CONVERSION_TRACKER_CLASS)
        .cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info("[c-entities] patched ConversionTracker conv gate");
            Some(b)
        }
        _ if !CONV_WOVEN.load(Ordering::Acquire) && !CONV_DECLINED.load(Ordering::Acquire) => {
            let mut st = STASH.lock().ok()?;
            st.entry(CONVERSION_TRACKER_CLASS)
                .or_insert_with(|| bytes.to_vec());
            cplug_sdk::log::info(
                "[c-entities] ConversionTracker bytes stashed post-arm — verifier will decide",
            );
            None
        }
        _ => None,
    }
}

/// L26: Sensing byte hook — same stash/serve pattern as GoalSelector.
fn patch_sensing(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_sensing_inner(bytes))
        .ok()
        .flatten()
}

fn patch_sensing_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        let mut st = STASH.lock().ok()?;
        st.entry(SENSING_CLASS).or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED.lock().ok()?.get(SENSING_CLASS).cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info("[c-entities] patched Sensing O(1)-clear floor");
            Some(b)
        }
        _ if !SENSING_WOVEN.load(Ordering::Acquire)
            && !SENSING_DECLINED.load(Ordering::Acquire) =>
        {
            let mut st = STASH.lock().ok()?;
            st.entry(SENSING_CLASS).or_insert_with(|| bytes.to_vec());
            cplug_sdk::log::info(
                "[c-entities] Sensing bytes stashed post-arm — verifier will decide",
            );
            None
        }
        _ => None,
    }
}

fn patch_entityticklist_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        let mut st = STASH.lock().ok()?;
        st.entry(ENTITY_TICK_LIST_CLASS)
            .or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED
        .lock()
        .ok()?
        .get(ENTITY_TICK_LIST_CLASS)
        .cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info("[c-entities] patched EntityTickList.forEach raw walk");
            Some(b)
        }
        _ if !TL_WOVEN.load(Ordering::Acquire) => {
            // Deliberate disable (-Dcentities.tickListRaw=false), a refused
            // precompute, or a post-arm class load — the class stays vanilla
            // for now; stashed bytes let the verifier complete (or reject)
            // the weave outside any ClassFileLoadHook callback. None of these
            // is a genuine weave error, so the FAIL ledger stays untouched
            // (a FAIL here would block arming of the whole module).
            let mut st = STASH.lock().ok()?;
            st.entry(ENTITY_TICK_LIST_CLASS)
                .or_insert_with(|| bytes.to_vec());
            cplug_sdk::log::info(
                "[c-entities] EntityTickList bytes stashed post-arm — verifier will decide",
            );
            None
        }
        _ => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] FAILED to patch EntityTickList.forEach — vanilla kept",
            );
            None
        }
    }
}

fn serverentity_spec() -> cplug_sdk::asm::EarlyReturnGuard<'static> {
    // NOTE (the L12 lesson): check_desc must equal the Java method's exact
    // receiver type — sendChanges is declared on ServerEntity, so the guard
    // takes the ServerEntity itself byte-for-byte, or the woven call fails
    // to LINK at runtime.
    cplug_sdk::asm::EarlyReturnGuard {
        method_name: "sendChanges",
        method_desc: "()V",
        check_class: HOOKS_CLASS,
        check_name: "trackerDispatch",
        check_desc: "(Lnet/minecraft/server/level/ServerEntity;)Z",
    }
}

fn precompute_serverentity(loader: jni::jobject) {
    let stash = STASH
        .lock()
        .ok()
        .and_then(|mut s| s.remove(SERVER_ENTITY_CLASS));
    let Some(bytes) = stash else {
        // The class has not loaded yet (it is only referenced once a level
        // instance exists). DEFER — the boot/post-arm hook stashes the bytes
        // whenever they appear and the patch verifier calls this again.
        cplug_sdk::log::info(
            "[c-entities] ServerEntity not loaded yet — tracker gate deferred to the verifier",
        );
        return;
    };
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        cplug_sdk::asm::insert_early_return_guard(env, loader, &bytes, &serverentity_spec())
    });
    match patched {
        Some(Some(b)) if !b.is_empty() => {
            let b = compose_vlsn_needles(b);
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(SERVER_ENTITY_CLASS, b);
            }
            SE_WOVEN.store(true, Ordering::Release);
            cplug_sdk::log::info("[c-entities] precomputed ServerEntity.sendChanges fast gate");
        }
        _ => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] FAILED to precompute ServerEntity tracker gate — vanilla kept",
            );
        }
    }
}

/// b139: the VLSN census needles — CE_VLSN=1 arms the vanilla-body serving
/// census: two probes woven into the (already fast-gate-prefixed) bytes.
///   * censusVBase — the MID-BODY needle (patch::insert_call_before_invoke):
///     an `aload_0; invokestatic` probe before EVERY VecDeltaCodec.setBase
///     invokevirtual inside sendChanges (javap 26.3: two sites, bc 503 and
///     bc 983 — the sync-branch and the encode-path base stamps). The
///     probe is stack-neutral and side-effect-only — the vanilla body's
///     semantics are untouched by construction;
///   * censusVGate — the createMovePacket PREFIX (the proven
///     insert_static_call_at_start path).
/// A refusal anywhere logs and keeps the pre-needle bytes (the L26 rule:
/// a miss disarms the census wholesale, vanilla kept). The arm state
/// rides the vlsnScheme handoff (the sitMirrorScheme form): bit0 = the
/// base needle landed, bit1 = the gate needle landed, 0 = refused.
/// b139-fix4 — THE FORM VERDICT (the local HotSpot reproduction chain):
/// the mid-body censusVBase needle is RETIRED-BY-VERDICT. The empirical
/// bisect (the local paper+CRUSSTY boot, JDK 25.0.5.1+2 — the identical
/// CI stack): the ASM rewrites AND the offset-0 raw prefix splices land
/// through RetransformClasses (29 rc=0 on the clean boot — Level, Entity,
/// ItemEntity, ServerLevel, LivingEntity, GoalSelector, ChunkMap, Zombie,
/// CraftPlayer, Sensing, SteppedInterpolationTracker, ...), while ANY
/// raw mid-body splice into sendChanges — the full needle, a single site,
/// even the 4-byte stack-neutral probe at body+8 — is refused with
/// RetransformClasses: INVALID_CLASS, although the exact composed bytes
/// verify clean through BOTH the ASM data-flow verifier (CheckClassAdapter)
/// and the boundary/branch/StackMapTable audit. The offset-0 prefix form
/// (the censusVGate needle, the insert_static_call_at_start machinery)
/// lands rc=0. THE VBASE LSN STAMP MOVES TO THE RING ROW: the census
/// reads the vanilla body's own base advance at the ring's vanilla-call
/// rows (the pre/post codec.base identity compare — setBase stores the
/// FRESH trackingPosition Vec3 ref, javap-verified: `putfield base`) —
/// the same serving semantics captured OUTSIDE the body. The censusVBase
/// hook becomes the census's own in-Java ring probe (CeHooks::vBaseStamp).
fn compose_vlsn_needles(b: Vec<u8>) -> Vec<u8> {
    if std::env::var("CE_VLSN").as_deref() != Ok("1") {
        return b; // the exact pre-b139 shape — the needles never weave
    }
    let mut out = b;
    let mut scheme = 0i32;
    // needle 1: the censusVGate prefix on createMovePacket (the offset-0
    // form — the PROVEN landing shape). b140: the hook ALSO carries the
    // resync/look flags (slots 4/5 — javap 26.3: resync = moved || tc%60==0
    // is the 4th arg, look = the rotation-delta flag is the 5th; the
    // resync60 channel = the ONLY regular motion stream for the alias-zero
    // cohort, so the build-side moved/tc60/rot-path split names WHERE the
    // client's motion view comes from) — the desc grows two Z params.
    match patch::insert_static_call_at_start(
        out.clone(),
        "createMovePacket",
        "(Lnet/minecraft/world/entity/PositionPath;BBZZ)Lnet/minecraft/network/protocol/game/MovementPacket;",
        HOOKS_CLASS,
        "censusVGate",
        "(Lnet/minecraft/server/level/ServerEntity;ZZ)V",
        &[(0, b'L'), (4, b'Z'), (5, b'Z')],
    ) {
        Ok(x) => {
            out = x;
            scheme |= 2;
            cplug_sdk::log::info(
                "[c-entities] VLSN censusVGate prefix woven (createMovePacket)",
            );
        }
        Err(e) => {
            cplug_sdk::log::info(&format!(
                "[c-entities] VLSN censusVGate refused ({e}) — the gate witness stays off"
            ));
        }
    }
    // the VBASE ledger rides the ring-side stamp (the CeHooks vBaseStamp —
    // the pre/post codec.base identity compare at the vanilla-call rows);
    // the mid-body needle is retired (the INVALID_CLASS verdict above).
    scheme |= 1;
    // the kernel handoff (the sitMirrorScheme form — outside any
    // ClassFileLoadHook callback: this runs in the precompute/verifier path)
    // b140: the bits MERGE with the Rust static — the send census (bit2)
    // may have already landed via precompute_vlsn_send at the arm (the
    // boot-order race the local stand caught: the ServerEntity verifier
    // path ran AFTER the send needle and its overwrite dropped bit2 —
    // scheme=4 → 3). fetch_or is the only honest form: whoever runs last
    // re-raises the merged state.
    let scheme = VLSN_SCHEME_BITS.fetch_or(scheme, Ordering::AcqRel) | scheme;
    let raised = set_java_int("vlsnScheme", scheme);
    cplug_sdk::log::info(&format!(
        "[c-entities] b139 vlsnScheme={scheme} raised={raised} (the base ledger = the ring-side stamp)"
    ));
    out
}

fn ticklist_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "forEach",
        method_desc: "(Ljava/util/function/Consumer;)V",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "tickListForEach",
        bridge_desc:
            "(Lnet/minecraft/world/level/entity/EntityTickList;Ljava/util/function/Consumer;)V",
        args: &[
            cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 1, ty: b'L' },
        ],
    }
}

fn precompute_entityticklist(loader: jni::jobject) {
    // Honor the kill switch BEFORE any weaving: read CeHooks.TICKLIST_ON
    // (a Java system property folded into a static final at class init).
    let flag_on: Option<bool> = cplug_sdk::jni_util::with_attached(|env| -> Option<bool> {
        let hooks_cls = HOOKS_CLASS_GLOBAL.load(Ordering::Acquire);
        if hooks_cls == 0 {
            return None;
        }
        let cls = hooks_cls as jni::jclass;
        let fid = env.get_static_field_id(cls, "TICKLIST_ON", "Z")?;
        let raw = env.raw();
        // SAFETY: `raw` is a live JNI env inside this attach scope; the
        // vtable deref mirrors the counter reads in read_hook_counters.
        let v = unsafe {
            let vt = *raw;
            ((*vt).GetStaticBooleanField)(raw, cls, fid)
        };
        if env.exception_check() {
            env.exception_describe();
            env.exception_clear();
            return None;
        }
        Some(v != 0)
    })
    .flatten();
    if flag_on != Some(true) {
        TL_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] L13 disabled (centities.tickListRaw) — vanilla forEach kept",
        );
        return;
    }
    // PROVE the private-handle set before the body is replaced: the mirror
    // has no vanilla escape, so a runtime handle failure would crash the
    // first tick (the first CI run crashed exactly there — the lazy init was
    // never wired into the mirror). Refusal here keeps vanilla forever.
    let handles_ok: Option<bool> = cplug_sdk::jni_util::with_attached(|env| -> Option<bool> {
        let hooks_cls = HOOKS_CLASS_GLOBAL.load(Ordering::Acquire);
        if hooks_cls == 0 {
            return None;
        }
        let cls = hooks_cls as jni::jclass;
        // void call (the variadic boolean-method slot is *mut c_void in
        // these bindings) + the result read back through a static field.
        let mid = env.get_static_method_id(cls, "initTickListHandles", "()V")?;
        env.call_static_void_method(cls, mid, &[]);
        if env.exception_check() {
            env.exception_describe();
            env.exception_clear();
            return None;
        }
        let fid = env.get_static_field_id(cls, "TL_HANDLES_OK", "Z")?;
        let raw = env.raw();
        // SAFETY: `raw` is a live JNI env inside this attach scope; the
        // vtable deref mirrors the counter reads in read_hook_counters.
        let v = unsafe {
            let vt = *raw;
            ((*vt).GetStaticBooleanField)(raw, cls, fid)
        };
        Some(v != 0)
    })
    .flatten();
    if handles_ok != Some(true) {
        TL_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] L13 handle probe failed — vanilla forEach kept (lastErr in stats)",
        );
        return;
    }
    let stash = STASH
        .lock()
        .ok()
        .and_then(|mut s| s.remove(ENTITY_TICK_LIST_CLASS));
    let Some(bytes) = stash else {
        // DEFERRED: the class may load after the arm; the boot/post-arm hook
        // stashes the bytes and the patch verifier retries this precompute.
        cplug_sdk::log::info(
            "[c-entities] EntityTickList not loaded yet — raw walk deferred to the verifier",
        );
        return;
    };
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        cplug_sdk::asm::replace_body(env, loader, &bytes, &ticklist_spec())
    });
    match patched {
        Some(Some(b)) if !b.is_empty() => {
            // L179: the TL mirror's probes ride the SAME class — the EXACT
            // TL membership events. javap-verified 26.3: the ONLY callers of
            // EntityTickList.add/remove are ServerLevel$EntityCallbacks
            // onTickingStart/onTickingEnd (the LevelCallback the lookup
            // drives), and both primitives are straight-line bodies with NO
            // StackMapTable (the callbacks' own onTickingEnd carries a
            // same_frame at offset 60 that the prefix shift cannot re-encode
            // — observed live, run parity-l179-items-on: "onTickingEnd probe
            // refused: StackMapTable re-encoding refused"). Probing the
            // primitives beats probing the callbacks: a marker stand
            // (markers.tick=false) never reaches TL.add, so the mirror
            // matches the TL membership exactly — no marker caveat.
            // Optional: a refusal keeps the raw walk (the mirror's live-count
            // gate never passes without BOTH probes).
            let (b2, probes) = weave_tl_mirror_probes(b);
            if probes {
                cplug_sdk::log::info("[c-entities] TL mirror add/remove probes woven");
            }
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(ENTITY_TICK_LIST_CLASS, b2);
            }
            TL_WOVEN.store(true, Ordering::Release);
            cplug_sdk::log::info("[c-entities] precomputed EntityTickList.forEach raw walk");
        }
        _ => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] FAILED to precompute EntityTickList.forEach — vanilla kept",
            );
        }
    }
}

/// The TL mirror's two prefix inserts on EntityTickList.add/remove. A
/// refusal degrades gracefully: the original (forEach-replaced) bytes come
/// back and the mirror stays off — the raw walk owns correctness.
fn weave_tl_mirror_probes(b: Vec<u8>) -> (Vec<u8>, bool) {
    let b1 = match patch::insert_static_call_at_start(
        b.clone(),
        "add",
        "(Lnet/minecraft/world/entity/Entity;)V",
        HOOKS_CLASS,
        "probeTickStart",
        "(Lnet/minecraft/world/entity/Entity;)V",
        &[(1, b'L')],
    ) {
        Ok(x) => x,
        Err(e) => {
            cplug_sdk::log::info(&format!(
                "[c-entities] TL add probe refused ({e}) — the TL mirror stays off"
            ));
            return (b, false);
        }
    };
    let b2 = match patch::insert_static_call_at_start(
        b1,
        "remove",
        "(Lnet/minecraft/world/entity/Entity;)V",
        HOOKS_CLASS,
        "probeTickStop",
        "(Lnet/minecraft/world/entity/Entity;)V",
        &[(1, b'L')],
    ) {
        Ok(x) => x,
        Err(e) => {
            cplug_sdk::log::info(&format!(
                "[c-entities] TL remove probe refused ({e}) — the TL mirror stays off"
            ));
            return (b, false);
        }
    };
    (b2, true)
}

// ---------------------------------------------------------------------------
// L15 — the AI floor + the no-op write gates (doc 26).
//
// Three optional weaves, each with its own kill switch, handle-proof and
// verifier counter:
//   * GoalSelector.tick / tickRunningGoals -> CeHooks.goalSelectorTick{,Running}
//     (the scheduler microkernel; the bodies carry an internal mirror for the
//     pre-arm state, so the weave is provably live BEFORE the floor arms —
//     gsMirrorTicks moves first);
//   * Entity.setTicksFrozen -> CeHooks.setTicksFrozen$ (chained onto the
//     existing Entity probe surgery — one precompute for both);
//   * ConversionTracker.setConverting -> CeHooks.setConverting$.
// Failure policy: OPTIONAL features — a refusal logs + declines and the rest
// of the module arms normally (a failed AI floor must never disable the push
// kernel). PATCHES_FAIL is left untouched here on purpose.
// ---------------------------------------------------------------------------

fn read_java_flag(field: &str) -> Option<bool> {
    cplug_sdk::jni_util::with_attached(|env| -> Option<bool> {
        let hooks_cls = HOOKS_CLASS_GLOBAL.load(Ordering::Acquire);
        if hooks_cls == 0 {
            return None;
        }
        let cls = hooks_cls as jni::jclass;
        let fid = env.get_static_field_id(cls, field, "Z")?;
        let raw = env.raw();
        // SAFETY: `raw` is a live JNI env inside this attach scope; the
        // vtable deref mirrors the counter reads in read_hook_counters.
        let v = unsafe {
            let vt = *raw;
            ((*vt).GetStaticBooleanField)(raw, cls, fid)
        };
        if env.exception_check() {
            env.exception_describe();
            env.exception_clear();
            return None;
        }
        Some(v != 0)
    })
    .flatten()
}

/// Call a no-arg void static on CeHooks (the handle-proof inits) and report
/// whether the referenced *HANDLES_OK flag flipped true.
fn prove_handles(init_method: &str, ok_field: &str) -> Option<bool> {
    cplug_sdk::jni_util::with_attached(|env| -> Option<bool> {
        let hooks_cls = HOOKS_CLASS_GLOBAL.load(Ordering::Acquire);
        if hooks_cls == 0 {
            return None;
        }
        let cls = hooks_cls as jni::jclass;
        let mid = env.get_static_method_id(cls, init_method, "()V")?;
        env.call_static_void_method(cls, mid, &[]);
        if env.exception_check() {
            env.exception_describe();
            env.exception_clear();
            return None;
        }
        let fid = env.get_static_field_id(cls, ok_field, "Z")?;
        let raw = env.raw();
        // SAFETY: `raw` is a live JNI env inside this attach scope; the
        // vtable deref mirrors the counter reads in read_hook_counters.
        let v = unsafe {
            let vt = *raw;
            ((*vt).GetStaticBooleanField)(raw, cls, fid)
        };
        Some(v != 0)
    })
    .flatten()
}

/// Flip a boolean static setter on CeHooks (the L15 arm switches). Returns
/// false on any JNI trouble — the caller then retries on a later pass.
fn set_java_bool(setter: &str, value: bool) -> bool {
    cplug_sdk::jni_util::with_attached(|env| -> bool {
        let hooks_cls = HOOKS_CLASS_GLOBAL.load(Ordering::Acquire);
        if hooks_cls == 0 {
            return false;
        }
        let cls = hooks_cls as jni::jclass;
        let Some(mid) = env.get_static_method_id(cls, setter, "(Z)V") else {
            return false;
        };
        env.call_static_void_method(cls, mid, &[jni::jvalue { z: value as u8 }]);
        if env.exception_check() {
            env.exception_describe();
            env.exception_clear();
            return false;
        }
        true
    })
    .unwrap_or(false)
}

/// Set an int static setter on CeHooks (the stamp-scheme fallback switch).
fn set_java_int(setter: &str, value: i32) -> bool {
    cplug_sdk::jni_util::with_attached(|env| -> bool {
        let hooks_cls = HOOKS_CLASS_GLOBAL.load(Ordering::Acquire);
        if hooks_cls == 0 {
            return false;
        }
        let cls = hooks_cls as jni::jclass;
        let Some(mid) = env.get_static_method_id(cls, setter, "(I)V") else {
            return false;
        };
        env.call_static_void_method(cls, mid, &[jni::jvalue { i: value }]);
        if env.exception_check() {
            env.exception_describe();
            env.exception_clear();
            return false;
        }
        true
    })
    .unwrap_or(false)
}

/// B27: the raise with the failing step named. The verifier's plain
/// set_java_int failed silently on the 2026-11-27 parity-mobs-on leg
/// (the AI-floor/frozen-gate set_java_bool calls from the SAME thread
/// worked — the difference is this exact method, so the diag names the
/// step: the global, the lookup, the call, the attach).
fn set_java_int_diag(setter: &str, value: i32) -> bool {
    let r = cplug_sdk::jni_util::with_attached(|env| -> bool {
        let hooks_cls = HOOKS_CLASS_GLOBAL.load(Ordering::Acquire);
        if hooks_cls == 0 {
            cplug_sdk::log::info("[c-entities] B27 raise diag: HOOKS_CLASS_GLOBAL==0");
            return false;
        }
        let cls = hooks_cls as jni::jclass;
        let Some(mid) = env.get_static_method_id(cls, setter, "(I)V") else {
            cplug_sdk::log::info("[c-entities] B27 raise diag: method lookup failed");
            return false;
        };
        env.call_static_void_method(cls, mid, &[jni::jvalue { i: value }]);
        if env.exception_check() {
            env.exception_describe();
            env.exception_clear();
            cplug_sdk::log::info("[c-entities] B27 raise diag: the setter threw");
            return false;
        }
        true
    });
    match r {
        Some(v) => v,
        None => {
            cplug_sdk::log::info("[c-entities] B27 raise diag: with_attached failed");
            false
        }
    }
}

fn goal_tick_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "tick",
        method_desc: "()V",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "goalSelectorTick",
        bridge_desc: "(Lnet/minecraft/world/entity/ai/goal/GoalSelector;)V",
        args: &[cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' }],
    }
}

fn goal_tick_running_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "tickRunningGoals",
        method_desc: "(Z)V",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "goalSelectorTickRunning",
        bridge_desc: "(Lnet/minecraft/world/entity/ai/goal/GoalSelector;Z)V",
        args: &[
            cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 1, ty: b'Z' },
        ],
    }
}

fn frozen_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "setTicksFrozen",
        method_desc: "(I)V",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "setTicksFrozen$",
        bridge_desc: "(Lnet/minecraft/world/entity/Entity;I)V",
        args: &[
            cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 1, ty: b'I' },
        ],
    }
}

/// L68: the Entity.getTicksFrozen memo read — the body becomes
/// `CeHooks.getTicksFrozen$`; the jar-wide scan proves the setter is the
/// accessor's only writer, so the slot memo is an exact read.
fn frozen_get_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "getTicksFrozen",
        method_desc: "()I",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "getTicksFrozen$",
        bridge_desc: "(Lnet/minecraft/world/entity/Entity;)I",
        args: &[cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' }],
    }
}

fn conv_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "setConverting",
        method_desc: "(Z)V",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "setConverting$",
        bridge_desc: "(Ljava/lang/Object;Z)V",
        args: &[
            cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 1, ty: b'Z' },
        ],
    }
}

/// L26: the Sensing.tick floor — the body becomes `CeHooks.sensingTick$`;
/// the first call per Sensing swaps the seen/unseen fields to GenIntSet
/// (O(1) generation-stamped clear), every call then clears in O(1).
fn sensing_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "tick",
        method_desc: "()V",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "sensingTick$",
        bridge_desc: "(Lnet/minecraft/world/entity/ai/sensing/Sensing;)V",
        args: &[cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' }],
    }
}

/// L26: the Entity.getSharedFlag direct-read floor — the body becomes
/// `CeHooks.getSharedFlag$`; the mirror is the byte-exact vanilla chain.
fn flagr_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "getSharedFlag",
        method_desc: "(I)Z",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "getSharedFlag$",
        bridge_desc: "(Lnet/minecraft/world/entity/Entity;I)Z",
        args: &[
            cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 1, ty: b'I' },
        ],
    }
}

/// L18: the shared-flags write gate. `(int, boolean)` — the boolean arg
/// occupies one int slot (slot 2) like every other boolean in the ASM
/// bridge builder.
fn flag_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "setSharedFlag",
        method_desc: "(IZ)V",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "setSharedFlag$",
        bridge_desc: "(Lnet/minecraft/world/entity/Entity;IZ)V",
        args: &[
            cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 1, ty: b'I' },
            cplug_sdk::asm::ArgSpec::Local { slot: 2, ty: b'I' },
        ],
    }
}

/// b75 THE CANSEE MIRROR: CraftPlayer.canSee(Entity) — the Bukkit
/// inverted-visibility probe on the tracker hot path (the f137 1M map:
/// 98.8% of HashMap.getNode = containsKey <- canSee <- TrackedEntity
/// .updatePlayer <- moonrise$tick, 4.62% self #3). THE CENSUS (javap on
/// the real paper-26.3 CraftPlayer from the flight artifact):
///   canSee == entity.equals(this) || entity.isVisibleByDefault()
///            ^ invertedVisibilityEntities.containsKey(uuid)
/// the map is a FINAL field mutated ONLY via Map.put/remove by
/// addInvertedVisibility / removeInvertedVisibility / unregisterEntity /
/// setPlayerProfile / onEntityRemove — every mutator rides the live map
/// object. The third bridge arg is ThisField — the JVM reads the field
/// FRESH per call, so any mutator flips isEmpty() on the next call and
/// the empty-map fast path (a probe on an empty map is false:
/// equals || (visible ^ false) == equals || visible) is EXACT BY
/// CONSTRUCTION — no cache state, no stamps, no invalidation surface.
/// The bridge keeps the byte-exact vanilla chain as the fallback and
/// judges the fast path 1/4096 (a mismatch is impossible unless the
/// weave misfires — it latches csLatchBad, the belt FATAL witness).
/// centities.csmirror=false keeps the exact chain inert-by-content.
fn cansee_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "canSee",
        method_desc: "(Lorg/bukkit/entity/Entity;)Z",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "canSee$",
        bridge_desc: "(Ljava/lang/Object;Lorg/bukkit/entity/Entity;Ljava/util/Map;)Z",
        args: &[
            cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 1, ty: b'L' },
            cplug_sdk::asm::ArgSpec::ThisField {
                name: "invertedVisibilityEntities",
                desc: "Ljava/util/Map;",
            },
        ],
    }
}

/// b76: the flushStep mirror weave — the per-Entity InsideBlockEffectApplier
/// $StepBasedCollector.flushStep() body replaced by the flushStep$ bridge.
/// THE CENSUS (javap on the real paper-26.3 collector from the flight
/// artifact): flushStep unconditionally walks the 5-constant APPLY_ORDER
/// (FREEZE/CLEAR_FREEZE/FIRE_IGNITE/LAVA_IGNITE/EXTINGUISH) and per type
/// pays 2x EnumMap.get + 1x EnumMap.remove + 2x List.addAll (each addAll
/// from the pre-filled EMPTY ArrayList allocates an Object[0] via
/// ArrayList.toArray = Arrays.copyOf — the f139 map's Arrays.copyOf #37)
/// + 2x List.clear + 1x instanceof — ALL of it NO-OP work when nothing is
/// pending. THE WRITERS (the full mutation census): apply() (the ONLY
/// effectsInStep.put), runBefore()/runAfter() (the ONLY adds into the
/// pre-filled before/after lists), flushStep itself (the clearer) — the
/// constructor pre-fills before/after with EMPTY lists via
/// Util.makeEnumMap and leaves effectsInStep EMPTY. advanceStep writes
/// only lastStep/currentBlockPos; applyAndClear clears finalEffects and
/// resets lastStep — NEITHER touches the three probed maps. THE ALGEBRA:
/// on effectsInStep.isEmpty() AND every before/after list empty, the
/// vanilla chain mutates NOTHING (EnumMap.remove on absent keys mutates
/// nothing, addAll from empty appends nothing, clear on empty clears
/// nothing) — skipping the whole walk is EXACT BY CONSTRUCTION: no cache
/// state, no stamps, no invalidation surface — the collector's own
/// emptiness IS the invalidation, re-read FRESH per call via the ThisField
/// getfields. The bridge keeps the byte-exact vanilla chain as the
/// fallback (the slow path AND the flmirror=false shape) and judges the
/// fast path 1/4096 by RUNNING the exact chain (on a truly-empty state it
/// mutates nothing — if the pending state or finalEffects changes, the
/// probe mis-served: latch flLatchBad, the belt FATAL witness; even a
/// misjudge is state-safe — the judge itself performed the exact flush).
/// centities.flmirror=false keeps the exact chain inert-by-content.
fn flush_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "flushStep",
        method_desc: "()V",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "flushStep$",
        // b77 FIX (the b76 in-vivo lesson): the receiver arg MUST be
        // Ljava/lang/Object; — the canSee$ convention — because CeHooks
        // declares flushStep$(Object self, ...). The b76 form named the
        // concrete StepBasedCollector: a valid symbolic reference at javap
        // time but UNRESOLVABLE at runtime against the compiled Object
        // descriptor (NoSuchMethodError on every flushStep call -> the
        // ItemEntity tick wrapper discards the entity -> every item in the
        // world removed; parity-mixed-on died, flights 140/141 items=0).
        // The receiver instance is assignable to Object; resolution is the
        // only thing the descriptor governs.
        bridge_desc: "(Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;)V",
        args: &[
            cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' },
            cplug_sdk::asm::ArgSpec::ThisField {
                name: "effectsInStep",
                desc: "Ljava/util/Map;",
            },
            cplug_sdk::asm::ArgSpec::ThisField {
                name: "beforeEffectsInStep",
                desc: "Ljava/util/Map;",
            },
            cplug_sdk::asm::ArgSpec::ThisField {
                name: "afterEffectsInStep",
                desc: "Ljava/util/Map;",
            },
            cplug_sdk::asm::ArgSpec::ThisField {
                name: "finalEffects",
                desc: "Ljava/util/List;",
            },
        ],
    }
}

/// L20b: the same-value delta gate — op 5 (receiver + the Vec3 argument;
/// op 4 would load the Vec3 as the receiver — the LivingEntity.travel
/// lesson, javap-verified).
fn delta_spec() -> cplug_sdk::asm::EarlyReturnGuard2<'static> {
    cplug_sdk::asm::EarlyReturnGuard2 {
        method_name: "setDeltaMovement",
        method_desc: "(Lnet/minecraft/world/phys/Vec3;)V",
        check_class: HOOKS_CLASS,
        check_name: "deltaNoOp",
        check_desc: "(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/Vec3;)Z",
    }
}

/// L22a: the Mob.serverAiStep native AI floor weave. The guard is the
/// read-only-safe mobAiFloor — a refusal keeps vanilla; the internal
/// mirror/fallback paths keep exactness, so arming rides the weave + the
/// handle proof (no separate liveness gate). The engine (Rust) and the
/// L15 GoalSelector floor do not overlap: a floored mob never reaches the
/// GoalSelector bodies.
fn precompute_mob(loader: jni::jobject) {
    // N2-M0: CE_NATIVE_MOB=1 arms the wholesale wire on the SAME weave (the
    // serverAiStep EarlyReturnGuard) — with its own leaner handle probe; the
    // L22a per-mob engine stays the path when centities.mobAi is set (the
    // native route wins inside mobAiFloor when both are armed).
    let mob_ai = read_java_flag("MOB_AI_ON_INIT") == Some(true);
    let native_mob = read_java_flag("NATIVE_MOB_ON_INIT") == Some(true);
    if !mob_ai && !native_mob {
        MOB_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] mob AI floor disabled (centities.mobAi / CE_NATIVE_MOB) — vanilla serverAiStep kept",
        );
        return;
    }
    let (init_name, ok_name) = if native_mob && !mob_ai {
        ("initNativeMobHandles", "NATIVE_MOB_HANDLES_OK")
    } else {
        ("initMobAiHandles", "MOB_AI_HANDLES_OK")
    };
    if prove_handles(init_name, ok_name) != Some(true) {
        MOB_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] mob AI floor handle probe failed — vanilla serverAiStep kept",
        );
        return;
    }
    let Some(bytes) = STASH.lock().ok().and_then(|mut s| s.remove(MOB_CLASS)) else {
        cplug_sdk::log::info(
            "[c-entities] Mob not stashed yet — AI floor deferred to the verifier",
        );
        return;
    };
    let spec = cplug_sdk::asm::EarlyReturnGuard {
        method_name: "serverAiStep",
        method_desc: "()V",
        check_class: HOOKS_CLASS,
        check_name: "mobAiFloor",
        check_desc: "(Lnet/minecraft/world/entity/Mob;)Z",
    };
    // N2-M1/M1.5: the wholesale wire chains FOUR guards on the same stashed
    // Mob bytes, outermost first:
    //   1. `tick` ← nativeMobTick — the M1.5 FULL-JAVA-TICK skip: Mob.tick's
    //      super call (LivingEntity.tick → Entity.tick: baseTick fire/air/
    //      tickCount, pushEntities) plus every layer above dies in one early
    //      return; the first-sight classification moved here (aiStep is
    //      skipped for natives, it could never fire there). The applier
    //      keeps tickCount/ticksLived advancing.
    //   2. `aiStep` ← nativeMobStep — the M1 body skip (travel/gravity/
    //      sensors/burnUndead/looting): the route for a config where the
    //      tick weave is absent, dead code for a fully-armed wire.
    //   3. `serverAiStep` ← mobAiFloor — the L22a route + the fallback.
    //   4. `checkDespawn` ← nativeMobTracked (M2c) — the per-mob per-tick
    //      paper-config walk (despawnRanges Map.get + paperConfig() chain +
    //      findNearbyPlayer) is dead weight for a RESIDENT native: the
    //      10k profile priced it at ~3% of the thread (the HashMap.get
    //      leaf alone 1.9%). PURE residency probe — no classification, the
    //      route stays pinned to the tick guard. DELTA (the honesty
    //      ledger): a resident native no longer hard-despawns — the paper
    //      despawn ranges return with the N3 event outbox; the wire's
    //      removal driver still covers death/discard (isRemoved), and the
    //      bench population is persistenceRequired anyway (despawn never
    //      fired for it).
    // All check methods are no-arg-instance op-4 shapes (receiver =
    // local 0, exact descriptor == link safety — the Paper-26.3 entity-
    // discard lesson). With CE_NATIVE_MOB unset only the serverAiStep guard
    // is woven (the L22a path) — CI parity/e2e are byte-path-identical.
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        if native_mob && !mob_ai {
            let tick_g = cplug_sdk::asm::EarlyReturnGuard {
                method_name: "tick",
                method_desc: "()V",
                check_class: HOOKS_CLASS,
                check_name: "nativeMobTick",
                check_desc: "(Lnet/minecraft/world/entity/Mob;)Z",
            };
            let Some(b1) = cplug_sdk::asm::insert_early_return_guard(env, loader, &bytes, &tick_g)
                .filter(|b| !b.is_empty())
            else {
                return None;
            };
            let step = cplug_sdk::asm::EarlyReturnGuard {
                method_name: "aiStep",
                method_desc: "()V",
                check_class: HOOKS_CLASS,
                check_name: "nativeMobStep",
                check_desc: "(Lnet/minecraft/world/entity/Mob;)Z",
            };
            let Some(b2) = cplug_sdk::asm::insert_early_return_guard(env, loader, &b1, &step)
                .filter(|b| !b.is_empty())
            else {
                return None;
            };
            // M2c: checkDespawn's paper-config walk dies for residents (the
            // receiver Mob is assignable to the check's Entity parameter —
            // the same link-safety shape as the Zombie.tick weave).
            let desp = cplug_sdk::asm::EarlyReturnGuard {
                method_name: "checkDespawn",
                method_desc: "()V",
                check_class: HOOKS_CLASS,
                check_name: "nativeMobTracked",
                check_desc: "(Lnet/minecraft/world/entity/Entity;)Z",
            };
            let Some(b3) = cplug_sdk::asm::insert_early_return_guard(env, loader, &b2, &desp)
                .filter(|b| !b.is_empty())
            else {
                return None;
            };
            cplug_sdk::asm::insert_early_return_guard(env, loader, &b3, &spec)
        } else {
            cplug_sdk::asm::insert_early_return_guard(env, loader, &bytes, &spec)
        }
    });
    match patched {
        Some(Some(b)) if !b.is_empty() => {
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(MOB_CLASS, weave_burn_probe(b));
            }
            MOB_WOVEN.store(true, Ordering::Release);
            if native_mob && !mob_ai {
                if set_java_bool("setNativeMobOn", true) {
                    MOB_ARMED.store(true, Ordering::Release);
                    cplug_sdk::log::info(
                        "[c-entities] precomputed + armed the WHOLESALE native mob executor (N2-M0)",
                    );
                }
            } else if set_java_bool("setMobAiOn", true) {
                MOB_ARMED.store(true, Ordering::Release);
                cplug_sdk::log::info("[c-entities] precomputed + armed the Mob AI floor");
            }
        }
        _ => {
            cplug_sdk::log::info(
                "[c-entities] FAILED to precompute the Mob AI floor — vanilla kept",
            );
        }
    }
}

fn precompute_goalselector(loader: jni::jobject) {
    if read_java_flag("AI_FLAG_ON") != Some(true) {
        GOAL_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] AI floor disabled (centities.aiFloor) — vanilla GoalSelector kept",
        );
        return;
    }
    if prove_handles("initAIHandles", "AI_HANDLES_OK") != Some(true) {
        GOAL_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] AI floor handle probe failed — vanilla GoalSelector kept",
        );
        return;
    }
    let Some(bytes) = STASH
        .lock()
        .ok()
        .and_then(|mut s| s.remove(GOAL_SELECTOR_CLASS))
    else {
        // GoalSelector loads with the first mob — frequently AFTER the arm;
        // the boot/post-arm hook stashes the bytes and the verifier retries.
        cplug_sdk::log::info(
            "[c-entities] GoalSelector not loaded yet — AI floor deferred to the verifier",
        );
        return;
    };
    // Two bodies, chained: tick() first, then tickRunningGoals on its output.
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        let one = cplug_sdk::asm::replace_body(env, loader, &bytes, &goal_tick_spec());
        match one {
            Some(b) if !b.is_empty() => {
                cplug_sdk::asm::replace_body(env, loader, &b, &goal_tick_running_spec())
            }
            other => other,
        }
    });
    match patched {
        Some(Some(b)) if !b.is_empty() => {
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(GOAL_SELECTOR_CLASS, b);
            }
            GOAL_WOVEN.store(true, Ordering::Release);
            // L22: arm immediately — the GoalChecks liveness gate is DEAD
            // now that the Mob AI floor owns the zombie serverAiStep (a
            // classified zombie never reaches the GoalSelector bodies, so
            // the counter cannot move). The floor's own mirrors carry the
            // pre-arm exactness; the mob-floor refusal paths keep the L15
            // floor live for every NON-Zombie mob species.
            if set_java_bool("setAiFloorOn", true) {
                AI_ARMED.store(true, Ordering::Release);
                cplug_sdk::log::info("[c-entities] AI floor ARMED (weave verified)");
            }
            cplug_sdk::log::info(
                "[c-entities] precomputed GoalSelector microkernel (tick + tickRunningGoals)",
            );
        }
        _ => {
            cplug_sdk::log::info(
                "[c-entities] FAILED to precompute GoalSelector floor — vanilla kept",
            );
        }
    }
}

/// The Entity.setTicksFrozen gate rides the SAME precomputed Entity bytes as
/// the probe surgery: replace_body first (JNI helper), then the rust probe
/// prefixes on top. `bytes` = the stashed ORIGINAL Entity class file.
/// b79: the isInRain floor — the world-rain gate read LIVE per call (the
/// vanilla precipitationAt's FIRST branch — the javap-pinned order, the
/// harness enforces it against the real jar): when the world is not
/// raining BOTH isRainingAt calls deterministically return false, so the
/// whole chain collapses to the flag read. NO cache NO epoch NO invalidation
/// (the flag is re-read at every call — the exactness needs NO writer
/// census). centities.rinfloor=false keeps the exact chain inert-by-content.
fn rinfloor_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "isInRain",
        method_desc: "()Z",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "isInRain$",
        bridge_desc: "(Ljava/lang/Object;)Z",
        args: &[cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' }],
    }
}

/// b107: the inside-blocks air serve — the per-Entity PRIVATE
/// applyEffectsFromBlocks(List<Movement>) body replaced by the
/// applyEffectsFromBlocks$ bridge (the b79 ReplaceBody class, chained
/// onto the same precomputed Entity bytes; the (Vec3,Vec3) public
/// overload and the two no-arg routes DELEGATE to this body — javap:
/// every caller invokevirtuals the (List) variant, so one replace covers
/// the whole protocol). The Java gate INSIDE_ON = CE_INSIDE=1 && the
/// centities.insideFast property != false — unset/0 = the exact pre-b107
/// shape (the vanilla body intact, the belt inb=0/0/0/0/0/0/0/off).
/// The ThisField arg carries the per-Entity insideEffectCollector — the
/// JVM getfield reads it FRESH per call (no offsets, no handles).
fn inside_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "applyEffectsFromBlocks",
        method_desc: "(Ljava/util/List;)V",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "applyEffectsFromBlocks$",
        bridge_desc: "(Ljava/lang/Object;Ljava/util/List;Lnet/minecraft/world/entity/InsideBlockEffectApplier$StepBasedCollector;)V",
        args: &[
            cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 1, ty: b'L' },
            cplug_sdk::asm::ArgSpec::ThisField {
                name: "insideEffectCollector",
                desc: "Lnet/minecraft/world/entity/InsideBlockEffectApplier$StepBasedCollector;",
            },
        ],
    }
}

fn apply_entity_frozen_and_probes(loader: jni::jobject, bytes: &[u8]) -> Option<Vec<u8>> {
    let gated = if read_java_flag("FROZEN_FLAG_ON") == Some(true)
        && prove_handles("initFrozenHandles", "FROZEN_HANDLES_OK") == Some(true)
    {
        match cplug_sdk::jni_util::with_attached(|env| {
            cplug_sdk::asm::replace_body(env, loader, bytes, &frozen_spec())
        }) {
            Some(Some(b)) if !b.is_empty() => b,
            _ => {
                cplug_sdk::log::info(
                    "[c-entities] setTicksFrozen replace refused — Entity keeps probes only",
                );
                bytes.to_vec()
            }
        }
    } else {
        FROZEN_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] frozen gate disabled/refused (centities.frozenGate) — vanilla write kept",
        );
        bytes.to_vec()
    };
    // L68: the getTicksFrozen memo read chains onto the same Entity bytes,
    // gated by the SAME frozen knob — the memo protocol is atomic (the
    // setter's only-writer proof), so one knob bisects the whole layer.
    let gated = if read_java_flag("FROZEN_FLAG_ON") == Some(true)
        && prove_handles("initFrozenHandles", "FROZEN_HANDLES_OK") == Some(true)
    {
        match cplug_sdk::jni_util::with_attached(|env| {
            cplug_sdk::asm::replace_body(env, loader, &gated, &frozen_get_spec())
        }) {
            Some(Some(b)) if !b.is_empty() => {
                cplug_sdk::log::info("[c-entities] precomputed getTicksFrozen memo read");
                b
            }
            _ => {
                cplug_sdk::log::info(
                    "[c-entities] getTicksFrozen replace refused — vanilla read kept",
                );
                gated
            }
        }
    } else {
        gated
    };
    // L18: the shared-flags gate chains onto the same Entity bytes. The
    // flag gate is OPTIONAL like the frozen one — a refusal keeps vanilla
    // flags writes (and the frozen gate if it already landed).
    let gated = if read_java_flag("FLAGG_FLAG_ON") == Some(true)
        && prove_handles("initFlagHandles", "FLAGG_HANDLES_OK") == Some(true)
    {
        match cplug_sdk::jni_util::with_attached(|env| {
            cplug_sdk::asm::replace_body(env, loader, &gated, &flag_spec())
        }) {
            Some(Some(b)) if !b.is_empty() => {
                FLAGG_WOVEN.store(true, Ordering::Release);
                cplug_sdk::log::info("[c-entities] precomputed setSharedFlag gate");
                b
            }
            _ => {
                FLAGG_DECLINED.store(true, Ordering::Release);
                cplug_sdk::log::info(
                    "[c-entities] setSharedFlag replace refused — vanilla flags writes kept",
                );
                gated
            }
        }
    } else {
        FLAGG_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] flag gate disabled/refused (centities.flagGate) — vanilla writes kept",
        );
        gated
    };
    // L20b: the same-value delta gate chains onto the same Entity bytes
    // (before the probe prefixes — the gate must run FIRST so a skipped
    // write also skips the L12 probe mirror and the worldId tax).
    let gated = if read_java_flag("DELTA_FLAG_ON") == Some(true) {
        match cplug_sdk::jni_util::with_attached(|env| {
            cplug_sdk::asm::insert_early_return_guard2(env, loader, &gated, &delta_spec())
        }) {
            Some(Some(b)) if !b.is_empty() => {
                DELTA_WOVEN.store(true, Ordering::Release);
                cplug_sdk::log::info("[c-entities] precomputed setDeltaMovement no-op gate");
                b
            }
            _ => {
                DELTA_DECLINED.store(true, Ordering::Release);
                cplug_sdk::log::info(
                    "[c-entities] setDeltaMovement gate refused — vanilla writes kept",
                );
                gated
            }
        }
    } else {
        DELTA_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] delta gate disabled (centities.deltaGate) — vanilla writes kept",
        );
        gated
    };
    // L22b: the inside-block-effect no-op gate chains onto the same Entity
    // bytes (op 4 — the no-arg applyEffectsFromBlocks() body; the receiver
    // load is the op-4 default). The gate must run before the probes: the
    // skipped work includes the applyEffectsFromBlocks → movement list
    // maintenance the probes would otherwise observe.
    let gated = if read_java_flag("BLOCK_FX_ON") == Some(true) {
        let blockfx = cplug_sdk::asm::EarlyReturnGuard {
            method_name: "applyEffectsFromBlocks",
            method_desc: "()V",
            check_class: HOOKS_CLASS,
            check_name: "mobBlockEffectsNoOp",
            check_desc: "(Lnet/minecraft/world/entity/Entity;)Z",
        };
        match cplug_sdk::jni_util::with_attached(|env| {
            cplug_sdk::asm::insert_early_return_guard(env, loader, &gated, &blockfx)
        }) {
            Some(Some(b)) if !b.is_empty() => {
                BLOCKFX_WOVEN.store(true, Ordering::Release);
                cplug_sdk::log::info("[c-entities] precomputed applyEffectsFromBlocks no-op gate");
                b
            }
            _ => {
                BLOCKFX_DECLINED.store(true, Ordering::Release);
                cplug_sdk::log::info(
                    "[c-entities] applyEffectsFromBlocks gate refused — vanilla block effects kept",
                );
                gated
            }
        }
    } else {
        BLOCKFX_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] block-fx gate disabled (CE_BLOCK_FX=0) — vanilla effects kept",
        );
        gated
    };
    // L26: the getSharedFlag direct-read floor chains onto the same Entity
    // bytes (after the block-fx gate — a different method, order is free).
    let gated = if read_java_flag("FLAGR_FLAG_ON") == Some(true)
        && prove_handles("initFlagRHandles", "FLAGR_HANDLES_OK") == Some(true)
    {
        match cplug_sdk::jni_util::with_attached(|env| {
            cplug_sdk::asm::replace_body(env, loader, &gated, &flagr_spec())
        }) {
            Some(Some(b)) if !b.is_empty() => {
                FLAGR_WOVEN.store(true, Ordering::Release);
                cplug_sdk::log::info("[c-entities] precomputed getSharedFlag direct floor");
                b
            }
            _ => {
                FLAGR_DECLINED.store(true, Ordering::Release);
                cplug_sdk::log::info(
                    "[c-entities] getSharedFlag replace refused — vanilla flag reads kept",
                );
                gated
            }
        }
    } else {
        FLAGR_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] flag-read floor disabled/refused (centities.flagRead) — vanilla kept",
        );
        gated
    };
    // b79: the isInRain world-rain floor chains onto the same Entity bytes
    // (a different method — the order vs the flag-read floor is free; the
    // floor must land BEFORE the probe prefixes touch other methods).
    let gated = if read_java_flag("RINFLOOR_ON") == Some(true) {
        match cplug_sdk::jni_util::with_attached(|env| {
            cplug_sdk::asm::replace_body(env, loader, &gated, &rinfloor_spec())
        }) {
            Some(Some(b)) if !b.is_empty() => {
                RINF_WOVEN.store(true, Ordering::Release);
                cplug_sdk::log::info("[c-entities] precomputed isInRain world-rain floor");
                b
            }
            _ => {
                RINF_DECLINED.store(true, Ordering::Release);
                cplug_sdk::log::info(
                    "[c-entities] isInRain replace refused — vanilla rain checks kept",
                );
                gated
            }
        }
    } else {
        RINF_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] isInRain floor disabled (centities.rinfloor) — vanilla kept",
        );
        gated
    };
    // b85: the syncPosition pass memo — the restitute prefix probe on the
    // gated Entity bytes (the ONLY true-writer census: restitute
    // bc 270-272 iconst_1+putfield; ServerEntity.sendChanges bc 320-321 and
    // SteppedInterpolationTracker bc 60-61 ride iconst_0 — the clears
    // cannot break a false verdict). The probe bumps the GLOBAL epoch per
    // call; the SIT branch's per-slot stamp (SP_STAMP[m] == SP_KNOCK_EPOCH)
    // proves the flag still false and the byte read leaves the per-tick
    // path. centities.spmemo=false / a refused install keeps the exact
    // pre-b85 read (spArm names the arm state).
    let gated = if prove_handles("initSpMemo", "SPMEMO_OK") == Some(true) {
        match cplug_sdk::jni_util::with_attached(|env| {
            patch::insert_static_call_at_start(
                gated.clone(),
                "restituteMovementAfterCollisions",
                "(Lnet/minecraft/world/level/block/state/BlockState;ZZLnet/minecraft/world/phys/Vec3;)V",
                HOOKS_CLASS,
                "spKnockBump",
                "(Ljava/lang/Object;)V",
                &[(0, b'L')],
            )
        }) {
            Some(Ok(b2)) => {
                set_java_int("spMemoScheme", 1);
                set_java_int("spArm", 2);
                cplug_sdk::log::info(
                    "[c-entities] precomputed restitute knock prefix (the spMemo epoch)",
                );
                b2
            }
            Some(Err(e)) => {
                set_java_int("spArm", 3);
                cplug_sdk::log::info(&format!(
                    "[c-entities] restitute prefix refused ({e}) — the vanilla byte read stays"
                ));
                gated
            }
            None => {
                set_java_int("spArm", 3);
                cplug_sdk::log::info(
                    "[c-entities] restitute prefix attach failed — the vanilla byte read stays",
                );
                gated
            }
        }
    } else {
        set_java_int("spArm", 1);
        cplug_sdk::log::info(
            "[c-entities] spMemo handles refused (centities.spmemo) — the vanilla byte read stays",
        );
        gated
    };
    // b107: the inside-blocks air serve chains onto the same Entity bytes
    // (a DIFFERENT method — the private (List) overload; the order vs the
    // other floors is free — the floors land before the probe prefixes
    // touch other methods, the b79 chain license). The gate rides the
    // Java INSIDE_ON flag (CE_INSIDE=1 + the centities.insideFast
    // property) — unset/0 = the weave never applies, the exact pre-b107
    // vanilla body stays.
    let gated = if read_java_flag("INSIDE_ON") == Some(true) {
        match cplug_sdk::jni_util::with_attached(|env| {
            cplug_sdk::asm::replace_body(env, loader, &gated, &inside_spec())
        }) {
            Some(Some(b)) if !b.is_empty() => {
                INSIDE_WOVEN.store(true, Ordering::Release);
                cplug_sdk::log::info("[c-entities] precomputed inside-blocks air serve");
                b
            }
            _ => {
                INSIDE_DECLINED.store(true, Ordering::Release);
                cplug_sdk::log::info(
                    "[c-entities] inside-blocks replace refused — the vanilla inside protocol kept",
                );
                gated
            }
        }
    } else {
        INSIDE_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] inside-blocks serve disabled (CE_INSIDE unset/0) — vanilla kept",
        );
        gated
    };
    // b125 T4 ALLOC RANK-2: the SBB clamp-identity serve — op 5
    // (EARLY_RETURN_GUARD2: receiver + the box argument) on
    // Entity.setBoundingBox(Lnet/minecraft/world/phys/AABB;)V. The vanilla
    // tail clamps each axis (size<0 -> min; size>64.0 -> min+64.0, the
    // dcmpg/dcmpl NaN semantics transcribed exactly) and allocates a fresh
    // clamped copy; the identity case (no clamp fires — every box on the
    // bench/parity workloads) can putfield the param directly: the copy is
    // value-identical (AABB = 6 public final doubles, javap 26.3) and the
    // makeBoundingBox result has NO other consumer at the setPosRaw site
    // (bc 442-445: make -> setBound -> putfield bb). ~1 of 2 AABB
    // allocations per setPos dies. Kill switch CE_SBB unset/0 = the exact
    // pre-b125 shape (the weave does not land; the gate returns false
    // forever). Belt sbb=skip/copy + ok/off.
    let gated = if read_java_flag("SBB_ON") == Some(true)
        && prove_handles("initSbbHandles", "SBB_OK") == Some(true)
    {
        let sbb_spec = cplug_sdk::asm::EarlyReturnGuard2 {
            method_name: "setBoundingBox",
            method_desc: "(Lnet/minecraft/world/phys/AABB;)V",
            check_class: HOOKS_CLASS,
            check_name: "sbbGate",
            check_desc:
                "(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;)Z",
        };
        match cplug_sdk::jni_util::with_attached(|env| {
            cplug_sdk::asm::insert_early_return_guard2(env, loader, &gated, &sbb_spec)
        }) {
            Some(Some(b)) if !b.is_empty() => {
                let _ = set_java_bool("setSbbWoven", true);
                cplug_sdk::log::info(
                    "[c-entities] precomputed setBoundingBox clamp-identity guard (b125)",
                );
                b
            }
            _ => {
                cplug_sdk::log::info(
                    "[c-entities] setBoundingBox guard refused — the vanilla clamped copy kept",
                );
                gated
            }
        }
    } else {
        gated
    };
    // the existing rust probe prefixes (box/impulse probes), on the gated bytes
    match entity_probes(gated) {
        Ok(b) => Some(b),
        Err(e) => {
            // B23/T1: a refused Entity chain means the markHurt census probe
            // never wove — the word table must fall back to the plain reads.
            sv_disarm();
            cplug_sdk::log::info(&format!(
                "[c-entities] Entity probe surgery refused ({e}) — vanilla kept, word table disarmed"
            ));
            None
        }
    }
}

fn precompute_entity(loader: jni::jobject) {
    let Some(bytes) = STASH.lock().ok().and_then(|s| s.get(ENTITY_CLASS).cloned()) else {
        // Entity loads at boot before the arm in every observed run; if it
        // ever loads post-arm the in-hook path applies the probes and the
        // verifier retries this precompute for the frozen gate.
        cplug_sdk::log::info(
            "[c-entities] Entity not stashed yet — frozen gate deferred to the verifier",
        );
        return;
    };
    let Some(gated) = apply_entity_frozen_and_probes(loader, &bytes) else {
        cplug_sdk::log::info(
            "[c-entities] Entity probe surgery refused in precompute — vanilla kept",
        );
        return;
    };
    if let Ok(mut pc) = PRECOMPUTED.lock() {
        pc.insert(ENTITY_CLASS, gated);
    }
    if !FROZEN_DECLINED.load(Ordering::Acquire) {
        FROZEN_WOVEN.store(true, Ordering::Release);
        cplug_sdk::log::info("[c-entities] precomputed Entity probes + setTicksFrozen gate");
    } else {
        cplug_sdk::log::info("[c-entities] precomputed Entity probes (frozen gate off)");
    }
}

fn precompute_conversion(loader: jni::jobject) {
    if read_java_flag("CONV_FLAG_ON") != Some(true) {
        CONV_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] conv gate disabled (centities.convGate) — vanilla setConverting kept",
        );
        return;
    }
    if prove_handles("initConvHandles", "CONV_HANDLES_OK") != Some(true) {
        CONV_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] conv gate handle probe failed — vanilla setConverting kept",
        );
        return;
    }
    let Some(bytes) = STASH
        .lock()
        .ok()
        .and_then(|mut s| s.remove(CONVERSION_TRACKER_CLASS))
    else {
        cplug_sdk::log::info(
            "[c-entities] ConversionTracker not loaded yet — conv gate deferred to the verifier",
        );
        return;
    };
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        cplug_sdk::asm::replace_body(env, loader, &bytes, &conv_spec())
    });
    match patched {
        Some(Some(b)) if !b.is_empty() => {
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(CONVERSION_TRACKER_CLASS, b);
            }
            CONV_WOVEN.store(true, Ordering::Release);
            cplug_sdk::log::info("[c-entities] precomputed ConversionTracker.setConverting gate");
        }
        _ => {
            cplug_sdk::log::info(
                "[c-entities] FAILED to precompute ConversionTracker gate — vanilla kept",
            );
        }
    }
}

/// L26: the Sensing.tick floor precompute. Same shape as the conv gate:
/// honor the kill switch, prove the handles, weave, stash the patched bytes
/// for the post-arm class load.
fn precompute_sensing(loader: jni::jobject) {
    if read_java_flag("SENSE_FLAG_ON") != Some(true) {
        SENSING_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] sensing floor disabled (centities.sensing) — vanilla tick kept",
        );
        return;
    }
    if prove_handles("initSenseHandles", "SENSE_HANDLES_OK") != Some(true) {
        SENSING_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] sensing floor handle probe failed — vanilla Sensing.tick kept",
        );
        return;
    }
    let Some(bytes) = STASH.lock().ok().and_then(|mut s| s.remove(SENSING_CLASS)) else {
        cplug_sdk::log::info(
            "[c-entities] Sensing not loaded yet — floor deferred to the verifier",
        );
        return;
    };
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        cplug_sdk::asm::replace_body(env, loader, &bytes, &sensing_spec())
    });
    match patched {
        Some(Some(b)) if !b.is_empty() => {
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(SENSING_CLASS, b);
            }
            SENSING_WOVEN.store(true, Ordering::Release);
            cplug_sdk::log::info("[c-entities] precomputed Sensing O(1)-clear floor");
            // NOTE: no retransform here — the precomputes run BEFORE
            // BRIDGE_READY, and the hook's reentrancy check would re-stash
            // and serve the ORIGINAL bytes (the L28a attempt logged rc=0 but
            // was a verified no-op: SenseChecks stayed 0). The boot-loaded
            // class is retransformed by the arm sequence BELOW (SENSING_CLASS
            // joined the list), where the hook serves the precomputed bytes;
            // a post-arm load is served directly by the hook.
        }
        _ => {
            cplug_sdk::log::info("[c-entities] FAILED to precompute Sensing floor — vanilla kept");
        }
    }
}

/// L15c: the TrackedEntity.moonrise$tick guard via the SDK's op-5
/// (receiver + first argument; COMPUTE_FRAMES rebuilds the frames — the
/// hand-rolled rust branch FAILED_VERIFICATION because a branch merge at
/// the original body start needs an explicit full frame). ChunkMap loads
/// at boot (pre-arm); if it ever loads post-arm the hook stashes and the
/// verifier retries.
fn precompute_trackedentity(loader: jni::jobject) {
    if read_java_flag("TT_FLAG_ON") != Some(true) {
        TT_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] tracker-tick gate disabled (centities.trackerTick) — vanilla kept",
        );
        return;
    }
    if prove_handles("initTTHandles", "TT_HANDLES_OK") != Some(true) {
        TT_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info("[c-entities] tracker-tick handle probe failed — vanilla kept");
        return;
    }
    let Some(bytes) = STASH
        .lock()
        .ok()
        .and_then(|s| s.get(TRACKED_ENTITY_CLASS).cloned())
    else {
        cplug_sdk::log::info(
            "[c-entities] TrackedEntity not stashed yet — gate deferred to the verifier",
        );
        return;
    };
    let spec = cplug_sdk::asm::EarlyReturnGuard2 {
        method_name: "moonrise$tick",
        method_desc: "(Lca/spottedleaf/moonrise/common/misc/NearbyPlayers$TrackedChunk;)V",
        check_class: HOOKS_CLASS,
        check_name: "trackerTickNoOp",
        check_desc: "(Ljava/lang/Object;Ljava/lang/Object;)Z",
    };
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        cplug_sdk::asm::insert_early_return_guard2(env, loader, &bytes, &spec)
    })
    .flatten();
    match patched {
        Some(b) if !b.is_empty() => {
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(TRACKED_ENTITY_CLASS, b);
            }
            TT_WOVEN.store(true, Ordering::Release);
            cplug_sdk::log::info("[c-entities] precomputed TrackedEntity.moonrise$tick no-op gate");
        }
        _ => {
            cplug_sdk::log::info(
                "[c-entities] FAILED to precompute TrackedEntity gate — vanilla kept",
            );
        }
    }
}

/// b78: the updatePlayer EarlyReturnGuard spec — the receiver + the player
/// arg pass to CeHooks.updatePlayerSkip (the Object receiver per the b77
/// bridge-descriptor lesson: the check desc MUST match the compiled bridge
/// byte-exactly — bridge_resolve_b77.py enforces it).
fn tracked_skip_spec() -> cplug_sdk::asm::EarlyReturnGuard2<'static> {
    cplug_sdk::asm::EarlyReturnGuard2 {
        method_name: "updatePlayer",
        method_desc: "(Lnet/minecraft/server/level/ServerPlayer;)V",
        check_class: HOOKS_CLASS,
        check_name: "updatePlayerSkip",
        check_desc: "(Ljava/lang/Object;Ljava/lang/Object;)Z",
    }
}

/// b78: the tracker range skip precompute — weaves the updatePlayer guard
/// ON TOP of the already-precomputed TrackedEntity bytes (the TT
/// moonrise$tick guard if it landed, else the stashed vanilla bytes — the
/// ItemEntity stack-the-guards pattern). The guard's skip condition is the
/// CONSERVATIVE inequality d2 > (viewDist*16)^2 + the seenBy-absent probe:
/// vanilla computes in=false and its removePlayer tail is a bytecode-proven
/// no-op when the player is not in seenBy (see CeHooks.updatePlayerSkip).
/// A refusal keeps the composed bytes as-is (the TT gate still serves).
fn precompute_tracked_skip(loader: jni::jobject) {
    if read_java_flag("TSK_ON") != Some(true) {
        TSK_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] tracker range skip disabled (centities.tskip) — vanilla kept",
        );
        return;
    }
    if prove_handles("initTrackerSkipHandles", "TSK_HANDLES_OK") != Some(true) {
        TSK_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] tracker-skip handle probe failed — vanilla kept",
        );
        return;
    }
    // the source bytes: the TT-guarded PRECOMPUTED entry when present, else
    // the stashed vanilla bytes (the stash is non-consuming for this class).
    let composed = {
        let pre = PRECOMPUTED
            .lock()
            .ok()
            .and_then(|pc| pc.get(TRACKED_ENTITY_CLASS).cloned());
        match pre {
            Some(b) if !b.is_empty() => Some(b),
            _ => STASH
                .lock()
                .ok()
                .and_then(|s| s.get(TRACKED_ENTITY_CLASS).cloned()),
        }
    };
    let Some(bytes) = composed else {
        cplug_sdk::log::info(
            "[c-entities] TrackedEntity bytes absent — tracker-skip deferred to the verifier",
        );
        return;
    };
    let res = cplug_sdk::jni_util::with_attached(|env| {
        cplug_sdk::asm::insert_early_return_guard2(env, loader, &bytes, &tracked_skip_spec())
    })
    .flatten();
    match res {
        Some(b) if !b.is_empty() => {
            // b118: the removePlayer knock prefix rides the SAME composed
            // bytes (the probe is stack-neutral void; a refusal keeps the
            // guard-only bytes and the mirror stays unarmed — the arm gate
            // below requires BOTH weaves: the guard IS the add-path knock,
            // the prefix is the removal-path knock). The probe builder is
            // the module's own patch.rs (the L42/probeBox weave machinery).
            let guard_len = b.len();
            let composed = match crate::patch::insert_static_call_at_start(
                b.clone(),
                "removePlayer",
                "(Lnet/minecraft/server/level/ServerPlayer;)V",
                HOOKS_CLASS,
                "probeTpKnock",
                "(Ljava/lang/Object;)V",
                &[(0, b'L')],
            ) {
                Ok(b2) if !b2.is_empty() => {
                    cplug_sdk::log::info(
                        "[c-entities] b118 removePlayer knock probe woven",
                    );
                    b2
                }
                _ => {
                    cplug_sdk::log::info(
                        "[c-entities] b118 removePlayer knock probe refused — mirror stays unarmed",
                    );
                    b
                }
            };
            let probe_ok = composed.len() != guard_len;
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(TRACKED_ENTITY_CLASS, composed);
            }
            TSK_WOVEN.store(true, Ordering::Release);
            cplug_sdk::log::info(
                "[c-entities] precomputed TrackedEntity.updatePlayer range skip",
            );
            // b118: the arm — BOTH knock weaves landed (the b78 guard above
            // = the add-path knock; the removePlayer prefix = the
            // removal-path knock). The arm flips the Java SEMIRR_ARM static
            // (the serve sites read it; the env kill CE_SEMIRR=0 stays the
            // Java-side master switch).
            if probe_ok && set_java_bool("setSemirrArm", true) {
                cplug_sdk::log::info("[c-entities] b118 SEMIRR_ARM raised (arm)");
            } else {
                cplug_sdk::log::info(
                    "[c-entities] b118 SEMIRR_ARM stayed off (probe or raise missing)",
                );
            }
        }
        _ => {
            cplug_sdk::log::info(
                "[c-entities] tracker-skip guard refused — the TT-gate bytes kept",
            );
        }
    }
}

fn patch_trackedentity(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_trackedentity_inner(bytes))
        .ok()
        .flatten()
}

/// b140: THE WIRE CENSUS send needle — the offset-0 prefix on
/// ChunkMap$TrackedEntity.sendToTrackingPlayers (the ServerEntity$
/// Synchronizer impl; javap 26.3: EVERY per-tick entity wire send funnels
/// through it — the vanilla body's five send sites bc 62/473/913/943/959/
/// 1062 + the module's own transcriber sends at the direct synchronizer
/// surface). The prefix passes (receiver, packet) to CeHooks.censusSend —
/// the send-side ledger: the packet-kind split (Sync/Pos/PosRot/Rot/other),
/// the seenBy split (what the WIRE CARRIED vs the sends that reached
/// nobody), the per-slot pos-wire send stamp (the REAL wire cadence —
/// replaces the structurally-dead base stamp; the b139 alias verdict).
/// Composed ON TOP of whatever the TT/skip/knock stages landed (the same
/// PRECOMPUTED entry — the byte hook's first match arm serves it whatever
/// the TT/TSK decline state), BEFORE the retransform pass. A refusal keeps
/// the entry as-is and bit2 stays clear (the belt reports p3 — honest
/// degradation, the L26 rule). The gate rides CE_VLSN=1 (the same census
/// pin — unset = the exact pre-b140 shape, parity never sets it).
fn precompute_vlsn_send(loader: jni::jobject) {
    let _ = loader; // the splice machine is pure bytecode — no env needed
    if std::env::var("CE_VLSN").as_deref() != Ok("1") {
        return; // the exact pre-b140 shape
    }
    // the source bytes: the current PRECOMPUTED entry (the TT+skip+knock
    // composition) when present, else the stashed vanilla bytes (the stash
    // is non-consuming for this class — the b78 lesson).
    let composed = {
        let pre = PRECOMPUTED
            .lock()
            .ok()
            .and_then(|pc| pc.get(TRACKED_ENTITY_CLASS).cloned());
        match pre {
            Some(b) if !b.is_empty() => Some(b),
            _ => STASH
                .lock()
                .ok()
                .and_then(|s| s.get(TRACKED_ENTITY_CLASS).cloned()),
        }
    };
    let Some(bytes) = composed else {
        cplug_sdk::log::info(
            "[c-entities] b140 VLSN send census: TrackedEntity bytes absent — the send needle stays off",
        );
        return;
    };
    let res = std::panic::catch_unwind(|| {
        patch::insert_static_call_at_start(
            bytes.clone(),
            "sendToTrackingPlayers",
            "(Lnet/minecraft/network/protocol/Packet;)V",
            HOOKS_CLASS,
            "censusSend",
            "(Ljava/lang/Object;Ljava/lang/Object;)V",
            &[(0, b'L'), (1, b'L')],
        )
    });
    match res {
        Ok(Ok(b)) if !b.is_empty() => {
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(TRACKED_ENTITY_CLASS, b);
            }
            VLSN_SEND_WOVEN.store(true, Ordering::Release);
            let bits = VLSN_SCHEME_BITS.fetch_or(4, Ordering::AcqRel) | 4;
            let raised = set_java_int("vlsnScheme", bits);
            cplug_sdk::log::info(&format!(
                "[c-entities] b140 VLSN send census woven (sendToTrackingPlayers prefix, scheme={bits} raised={raised})"
            ));
        }
        _ => {
            cplug_sdk::log::info(
                "[c-entities] b140 VLSN send census refused — the wire ledger stays off (p3 honest)",
            );
        }
    }
}

/// b143(b): THE IDLE-SERVE send needle — the offset-0 prefix on
/// ChunkMap$TrackedEntity.sendToTrackingPlayers passing (receiver, packet)
/// to CeHooks.isrvSend. The fix's OWN writer for the ISRV_LSEND staleness
/// ledger (the reader rides trackerDispatch's final fast exit): the two
/// (te, pkt) prefixes stack (the b140 censusSend needle composed the same
/// slot — the last insert runs first, both stack-neutral void). Composed ON
/// TOP of whatever the TT/skip/knock/VLSN stages landed (the same
/// PRECOMPUTED entry), BEFORE the retransform pass. A refusal keeps the
/// entry as-is and ISRV_SEND_WOVEN stays clear — the Java reader refuses
/// (the belt reports arm — honest degradation, the L26 rule). The gate
/// rides CE_ISRV=1 (unset = the exact pre-b143 shape, parity never sets it
/// without the extra_env arm).
fn precompute_isrv_send(loader: jni::jobject) {
    let _ = loader; // the splice machine is pure bytecode — no env needed
    if std::env::var("CE_ISRV").as_deref() != Ok("1") {
        return; // the exact pre-b143 shape
    }
    let composed = {
        let pre = PRECOMPUTED
            .lock()
            .ok()
            .and_then(|pc| pc.get(TRACKED_ENTITY_CLASS).cloned());
        match pre {
            Some(b) if !b.is_empty() => Some(b),
            _ => STASH
                .lock()
                .ok()
                .and_then(|s| s.get(TRACKED_ENTITY_CLASS).cloned()),
        }
    };
    let Some(bytes) = composed else {
        cplug_sdk::log::info(
            "[c-entities] b143 ISRV send needle: TrackedEntity bytes absent — the idle-serve ledger stays off",
        );
        return;
    };
    let res = std::panic::catch_unwind(|| {
        patch::insert_static_call_at_start(
            bytes.clone(),
            "sendToTrackingPlayers",
            "(Lnet/minecraft/network/protocol/Packet;)V",
            HOOKS_CLASS,
            "isrvSend",
            "(Ljava/lang/Object;Ljava/lang/Object;)V",
            &[(0, b'L'), (1, b'L')],
        )
    });
    match res {
        Ok(Ok(b)) if !b.is_empty() => {
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(TRACKED_ENTITY_CLASS, b);
            }
            ISRV_SEND_WOVEN.store(true, Ordering::Release);
            let raised = set_java_bool("setIsrvWoven", true);
            cplug_sdk::log::info(&format!(
                "[c-entities] b143 ISRV send needle woven (sendToTrackingPlayers prefix, woven-raised={raised})"
            ));
        }
        _ => {
            cplug_sdk::log::info(
                "[c-entities] b143 ISRV send needle refused — the idle-serve ledger stays off (arm honest)",
            );
        }
    }
}

/// b143(c): THE seenBy-RANGE CENSUS needle — the offset-0 prefix on
/// ChunkMap$TrackedEntity.removePlayer passing (receiver, player) to
/// CeHooks.rgcRemove. javap 26.3: `public void removePlayer(ServerPlayer)`
/// — the explicit per-connection removal (the updatePlayer out-of-range
/// tail, the clearPlayers path, the broadcast death removal — every
/// subscription death funnels here). Composed ON TOP of the TT/skip/knock/
/// VLSN/ISRV stages (the b118 knock prefix already rides this method with
/// the receiver-only form — the (te, player) needle stacks at bc 0, both
/// run, both stack-neutral). The gate rides CE_RGCEN=1 (unset = the exact
/// pre-b143 shape).
fn precompute_rgc_remove(loader: jni::jobject) {
    let _ = loader; // the splice machine is pure bytecode — no env needed
    if std::env::var("CE_RGCEN").as_deref() != Ok("1") {
        return; // the exact pre-b143 shape
    }
    let composed = {
        let pre = PRECOMPUTED
            .lock()
            .ok()
            .and_then(|pc| pc.get(TRACKED_ENTITY_CLASS).cloned());
        match pre {
            Some(b) if !b.is_empty() => Some(b),
            _ => STASH
                .lock()
                .ok()
                .and_then(|s| s.get(TRACKED_ENTITY_CLASS).cloned()),
        }
    };
    let Some(bytes) = composed else {
        cplug_sdk::log::info(
            "[c-entities] b143 RGC remove needle: TrackedEntity bytes absent — the range census stays off",
        );
        return;
    };
    let res = std::panic::catch_unwind(|| {
        patch::insert_static_call_at_start(
            bytes.clone(),
            "removePlayer",
            "(Lnet/minecraft/server/level/ServerPlayer;)V",
            HOOKS_CLASS,
            "rgcRemove",
            "(Ljava/lang/Object;Ljava/lang/Object;)V",
            &[(0, b'L'), (1, b'L')],
        )
    });
    match res {
        Ok(Ok(b)) if !b.is_empty() => {
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(TRACKED_ENTITY_CLASS, b);
            }
            RGC_WOVEN.store(true, Ordering::Release);
            let raised = set_java_bool("setRgcWoven", true);
            cplug_sdk::log::info(&format!(
                "[c-entities] b143 RGC remove needle woven (removePlayer prefix, woven-raised={raised})"
            ));
        }
        _ => {
            cplug_sdk::log::info(
                "[c-entities] b143 RGC remove needle refused — the range census stays off (honest)",
            );
        }
    }
}

fn patch_trackedentity_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        let mut st = STASH.lock().ok()?;
        st.entry(TRACKED_ENTITY_CLASS)
            .or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED.lock().ok()?.get(TRACKED_ENTITY_CLASS).cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info("[c-entities] patched TrackedEntity tracker-tick gate");
            Some(b)
        }
        _ if !TT_WOVEN.load(Ordering::Acquire) && !TT_DECLINED.load(Ordering::Acquire) => {
            let mut st = STASH.lock().ok()?;
            st.entry(TRACKED_ENTITY_CLASS)
                .or_insert_with(|| bytes.to_vec());
            cplug_sdk::log::info(
                "[c-entities] TrackedEntity bytes stashed post-arm — verifier will decide",
            );
            None
        }
        _ => None,
    }
}

/// L30: the ChunkMap.newTrackerTick tracker-loop floor — the body becomes
/// `CeHooks.newTrackerTick$(Object)` (the byte-exact vanilla loop mirror +
/// the fused no-tracking fast path; the mirror is always the body, the fast
/// path arms after the ttlCalls liveness proof).
fn trackerloop_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "newTrackerTick",
        method_desc: "()V",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "newTrackerTick$",
        bridge_desc: "(Ljava/lang/Object;)V",
        args: &[cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' }],
    }
}

fn precompute_chunkmap(loader: jni::jobject) {
    if read_java_flag("TTL_FLAG_ON") != Some(true) {
        TTL_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] tracker-loop floor disabled (centities.trackerLoop) — vanilla kept",
        );
        return;
    }
    if prove_handles("initTrackerLoopHandles", "TTL_HANDLES_OK") != Some(true) {
        TTL_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] tracker-loop handle probe failed — vanilla kept (lastErr in stats)",
        );
        return;
    }
    let Some(bytes) = STASH
        .lock()
        .ok()
        .and_then(|s| s.get(CHUNKMAP_CLASS).cloned())
    else {
        cplug_sdk::log::info(
            "[c-entities] ChunkMap not stashed yet — tracker-loop floor deferred to the verifier",
        );
        return;
    };
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        cplug_sdk::asm::replace_body(env, loader, &bytes, &trackerloop_spec())
    });
    match patched {
        Some(Some(b)) if !b.is_empty() => {
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(CHUNKMAP_CLASS, b);
            }
            TTL_WOVEN.store(true, Ordering::Release);
            cplug_sdk::log::info("[c-entities] precomputed ChunkMap.newTrackerTick loop floor");
        }
        _ => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] FAILED to precompute ChunkMap tracker-loop floor — vanilla kept",
            );
        }
    }
}

/// L163: the NaturalSpawner.createState floor — the body becomes
/// `CeHooks.spawnerCreateState$(I, ServerLevel, ChunkGetter, LocalMobCapCalculator, boolean)`
/// (the byte-exact vanilla transcription + the ItemEntity pre-filter; the
/// mob path runs the real lambda$createState$0 handle through the real
/// ChunkGetter.query).
fn spawner_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "createState",
        method_desc: "(ILnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/level/NaturalSpawner$ChunkGetter;Lnet/minecraft/world/level/LocalMobCapCalculator;Z)Lnet/minecraft/world/level/NaturalSpawner$SpawnState;",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "spawnerCreateState$",
        bridge_desc: "(ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)Lnet/minecraft/world/level/NaturalSpawner$SpawnState;",
        args: &[
            cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'I' },
            cplug_sdk::asm::ArgSpec::Local { slot: 1, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 2, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 3, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 4, ty: b'Z' },
        ],
    }
}

fn precompute_naturalspawner(loader: jni::jobject) {
    if read_java_flag("SP_FLAG_ON") != Some(true) {
        SP_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] spawner walk filter disabled (CE_SPAWNER_FILTER) — vanilla kept",
        );
        return;
    }
    if prove_handles("initSpawnerHandles", "SP_HANDLES_OK") != Some(true) {
        SP_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] spawner-walk handle probe failed — vanilla kept (lastErr in stats)",
        );
        return;
    }
    let Some(bytes) = STASH
        .lock()
        .ok()
        .and_then(|s| s.get(NATURALSPAWNER_CLASS).cloned())
    else {
        cplug_sdk::log::info(
            "[c-entities] NaturalSpawner not stashed yet — spawner floor deferred to the verifier",
        );
        return;
    };
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        cplug_sdk::asm::replace_body(env, loader, &bytes, &spawner_spec())
    });
    match patched {
        Some(Some(b)) if !b.is_empty() => {
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(NATURALSPAWNER_CLASS, b);
            }
            SP_WOVEN.store(true, Ordering::Release);
            // Telemetry arm only — the bridge body is total and gates on
            // nothing; a failed weave would keep the vanilla body entirely.
            let _ = set_java_bool("setSpawnerOn", true);
            cplug_sdk::log::info("[c-entities] precomputed NaturalSpawner.createState walk filter");
        }
        _ => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] FAILED to precompute NaturalSpawner walk filter — vanilla kept",
            );
        }
    }
}

/// L171: the Inventory.canHold pickup floor — the body becomes
/// `CeHooks.canHold$(Inventory, ItemStack)` (the fingerprint-memoized exact
/// port; the memo serves a verdict only on an element-wise-equal full
/// observable state, so the hit value is the walk value).
fn canhold_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "canHold",
        method_desc: "(Lnet/minecraft/world/item/ItemStack;)I",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "canHold$",
        bridge_desc:
            "(Lnet/minecraft/world/entity/player/Inventory;Lnet/minecraft/world/item/ItemStack;)I",
        args: &[
            cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 1, ty: b'L' },
        ],
    }
}

fn precompute_inventory(loader: jni::jobject) {
    if read_java_flag("CANHOLD_FLAG_ON") != Some(true) {
        CH_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] canHold floor disabled (CE_CANHOLD) — vanilla kept",
        );
        return;
    }
    if prove_handles("initCanHold", "CANHOLD_HANDLES_OK") != Some(true) {
        CH_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] canHold handle probe failed — vanilla kept (lastErr in stats)",
        );
        return;
    }
    let Some(bytes) = STASH
        .lock()
        .ok()
        .and_then(|s| s.get(INVENTORY_CLASS).cloned())
    else {
        cplug_sdk::log::info(
            "[c-entities] Inventory not stashed yet — canHold floor deferred to the verifier",
        );
        return;
    };
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        cplug_sdk::asm::replace_body(env, loader, &bytes, &canhold_spec())
    });
    match patched {
        Some(Some(b)) if !b.is_empty() => {
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(INVENTORY_CLASS, b);
            }
            CH_WOVEN.store(true, Ordering::Release);
            // Telemetry arm — the bridge body is total (the memo gate falls
            // back to the exact walk); a failed weave keeps the vanilla body.
            let _ = set_java_bool("setCanHoldOn", true);
            cplug_sdk::log::info("[c-entities] precomputed Inventory.canHold pickup floor");
        }
        _ => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] FAILED to precompute Inventory.canHold floor — vanilla kept",
            );
        }
    }
}

fn patch_naturalspawner(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_naturalspawner_inner(bytes))
        .ok()
        .flatten()
}

fn patch_inventory(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_inventory_inner(bytes))
        .ok()
        .flatten()
}

fn patch_inventory_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        // Boot load (the Inventory class loads with the first player or the
        // server's connection layer): stash the original bytes, stay vanilla.
        // The floor is woven at arm time (precompute_inventory).
        let mut st = STASH.lock().ok()?;
        st.entry(INVENTORY_CLASS).or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED.lock().ok()?.get(INVENTORY_CLASS).cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info("[c-entities] patched Inventory.canHold pickup floor");
            Some(b)
        }
        _ if !CH_WOVEN.load(Ordering::Acquire) && !CH_DECLINED.load(Ordering::Acquire) => {
            let mut st = STASH.lock().ok()?;
            st.entry(INVENTORY_CLASS)
                .or_insert_with(|| bytes.to_vec());
            cplug_sdk::log::info(
                "[c-entities] Inventory bytes stashed post-arm — verifier will decide",
            );
            None
        }
        _ => None,
    }
}

fn patch_naturalspawner_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        // Boot load: stash the original bytes, stay vanilla. The floor is
        // woven at arm time (precompute_naturalspawner).
        let mut st = STASH.lock().ok()?;
        st.entry(NATURALSPAWNER_CLASS).or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED.lock().ok()?.get(NATURALSPAWNER_CLASS).cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info("[c-entities] patched NaturalSpawner.createState walk filter");
            Some(b)
        }
        _ if !SP_WOVEN.load(Ordering::Acquire) && !SP_DECLINED.load(Ordering::Acquire) => {
            let mut st = STASH.lock().ok()?;
            st.entry(NATURALSPAWNER_CLASS)
                .or_insert_with(|| bytes.to_vec());
            cplug_sdk::log::info(
                "[c-entities] NaturalSpawner bytes stashed post-arm — verifier will decide",
            );
            None
        }
        _ => None,
    }
}

// ---------------------------------------------------------------------------
// b22 CT: the ServerEntityLookup.checkThread pass-through (addendum 48).
// Both overloads (javap 26.3) are ONE ensureTickThread passthrough each;
// the bridge skips ONLY inside the module's own applier windows (the
// ThreadLocal CT_WINDOW — the chunk-system workers racing the window keep
// their full check). CE_CT_WINDOW=1 arms the window — b23 ships the window
// OFF (the env unset default; the ct-off pricing flight 46595949474,
// addendum 51). The Java flag gate is the single arming switch.
// ---------------------------------------------------------------------------

fn ct_ent_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "checkThread",
        method_desc: "(Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "checkThreadE$",
        bridge_desc: "(Ljava/lang/Object;Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V",
        args: &[
            cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 1, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 2, ty: b'L' },
        ],
    }
}

fn ct_sect_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "checkThread",
        method_desc: "(IILjava/lang/String;)V",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "checkThreadS$",
        bridge_desc: "(Ljava/lang/Object;IILjava/lang/String;)V",
        args: &[
            cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 1, ty: b'I' },
            cplug_sdk::asm::ArgSpec::Local { slot: 2, ty: b'I' },
            cplug_sdk::asm::ArgSpec::Local { slot: 3, ty: b'L' },
        ],
    }
}

fn patch_server_entity_lookup(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_sel_inner(bytes))
        .ok()
        .flatten()
}

fn patch_sel_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        // Boot load: stash the original bytes, stay vanilla. The weave is
        // applied at arm time (precompute_server_entity_lookup).
        let mut st = STASH.lock().ok()?;
        st.entry(SERVER_ENTITY_LOOKUP_CLASS)
            .or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED
        .lock()
        .ok()?
        .get(SERVER_ENTITY_LOOKUP_CLASS)
        .cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] patched ServerEntityLookup.checkThread window",
            );
            Some(b)
        }
        _ if !CT_WOVEN.load(Ordering::Acquire) && !CT_DECLINED.load(Ordering::Acquire) => {
            let mut st = STASH.lock().ok()?;
            st.entry(SERVER_ENTITY_LOOKUP_CLASS)
                .or_insert_with(|| bytes.to_vec());
            cplug_sdk::log::info(
                "[c-entities] ServerEntityLookup bytes stashed post-arm — verifier will decide",
            );
            None
        }
        _ => None,
    }
}

fn precompute_server_entity_lookup(loader: jni::jobject) {
    if read_java_flag("CT_FLAG_ON") != Some(true) {
        CT_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] checkThread window disabled (CE_CT_WINDOW) — vanilla kept",
        );
        return;
    }
    if prove_handles("initCtHandles", "CT_HANDLES_OK") != Some(true) {
        CT_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] checkThread handle probe failed — vanilla kept (lastErr in stats)",
        );
        return;
    }
    let Some(bytes) = STASH
        .lock()
        .ok()
        .and_then(|s| s.get(SERVER_ENTITY_LOOKUP_CLASS).cloned())
    else {
        cplug_sdk::log::info(
            "[c-entities] ServerEntityLookup not stashed yet — CT deferred to the verifier",
        );
        return;
    };
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        let b1 = cplug_sdk::asm::replace_body(env, loader, &bytes, &ct_ent_spec());
        let Some(b1) = b1 else {
            return None;
        };
        if b1.is_empty() {
            return None;
        }
        let b2 = cplug_sdk::asm::replace_body(env, loader, &b1, &ct_sect_spec());
        let Some(b2) = b2 else {
            return None;
        };
        if b2.is_empty() {
            return None;
        }
        Some(b2)
    });
    match patched {
        Some(Some(b)) if !b.is_empty() => {
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(SERVER_ENTITY_LOOKUP_CLASS, b);
            }
            CT_WOVEN.store(true, Ordering::Release);
            let _ = set_java_bool("setCtOn", true);
            cplug_sdk::log::info(
                "[c-entities] precomputed ServerEntityLookup.checkThread window (both overloads)",
            );
        }
        _ => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] FAILED to precompute ServerEntityLookup CT window — vanilla kept",
            );
        }
    }
}

// ---------------------------------------------------------------------
// b24 PFC: the pushFlags chunk-flag cache. Two replace_body weaves:
//   1. LivingEntity.isCollidable(Z)Z -> collidable$ — the javap-exact
//      vanilla body with the tick-thread chunk-answer cache on the
//      isPositionEntityTicking site (the cache rides PFC_ON: the arm
//      happens only when the invalidation feed below has landed);
//   2. NewChunkHolder.updateCurrentState(FullChunkStatus)V -> stateUpd$ —
//      the ONLY runtime writer of currentFullChunkStatus (the whole-jar
//      census: constructor init + this method; every write passes here,
//      main-thread asserted). Body = the exact vanilla putfield + the
//      invalidation of the holder's chunk entry — the feed that keeps the
//      cache exact. The isCollidable weave arms at LivingEntity precompute
//      time (the class loads at boot); the cache flips live when the feed
//      arms (PFC_ON) — before that the bridge runs the exact vanilla body,
//      so no stale window exists.
// CE_PFC_CACHE=0 = the kill switch (no weave at all — vanilla kept).
// ---------------------------------------------------------------------
fn pfc_collidable_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "isCollidable",
        method_desc: "(Z)Z",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "collidable$",
        bridge_desc: "(Ljava/lang/Object;Z)Z",
        args: &[
            cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 1, ty: b'I' },
        ],
    }
}

fn pfc_state_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "updateCurrentState",
        method_desc: "(Lnet/minecraft/server/level/FullChunkStatus;)V",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "stateUpd$",
        bridge_desc: "(Ljava/lang/Object;Ljava/lang/Object;)V",
        args: &[
            cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 1, ty: b'L' },
        ],
    }
}

fn patch_new_chunk_holder(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_nch_inner(bytes))
        .ok()
        .flatten()
}

fn patch_nch_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        // Boot load: stash the original bytes, stay vanilla. The weave is
        // applied at arm time (precompute_new_chunk_holder).
        let mut st = STASH.lock().ok()?;
        st.entry(NEW_CHUNK_HOLDER_CLASS)
            .or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED
        .lock()
        .ok()?
        .get(NEW_CHUNK_HOLDER_CLASS)
        .cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] patched NewChunkHolder.updateCurrentState (PFC feed)",
            );
            Some(b)
        }
        _ if !PFC_WOVEN.load(Ordering::Acquire) && !PFC_DECLINED.load(Ordering::Acquire) => {
            let mut st = STASH.lock().ok()?;
            st.entry(NEW_CHUNK_HOLDER_CLASS)
                .or_insert_with(|| bytes.to_vec());
            cplug_sdk::log::info(
                "[c-entities] NewChunkHolder bytes stashed post-arm — verifier will decide",
            );
            None
        }
        _ => None,
    }
}

fn precompute_new_chunk_holder(loader: jni::jobject) {
    if read_java_flag("PFC_FLAG_ON") != Some(true) {
        PFC_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] PFC cache disabled (CE_PFC_CACHE) — vanilla kept",
        );
        return;
    }
    if prove_handles("initPfcHandles", "PFC_HANDLES_OK") != Some(true) {
        PFC_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] PFC handle probe failed — vanilla kept (lastErr in stats)",
        );
        return;
    }
    let Some(bytes) = STASH
        .lock()
        .ok()
        .and_then(|s| s.get(NEW_CHUNK_HOLDER_CLASS).cloned())
    else {
        cplug_sdk::log::info(
            "[c-entities] NewChunkHolder not stashed yet — PFC deferred to the verifier",
        );
        return;
    };
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        let b1 = cplug_sdk::asm::replace_body(env, loader, &bytes, &pfc_state_spec());
        match b1 {
            Some(b) if !b.is_empty() => Some(b),
            _ => None,
        }
    });
    match patched {
        Some(Some(b)) if !b.is_empty() => {
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(NEW_CHUNK_HOLDER_CLASS, b);
            }
            PFC_WOVEN.store(true, Ordering::Release);
            let _ = set_java_bool("setPfcOn", true);
            cplug_sdk::log::info(
                "[c-entities] precomputed NewChunkHolder.updateCurrentState invalidation feed (the PFC cache live)",
            );
        }
        _ => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] FAILED to precompute the NewChunkHolder PFC feed — vanilla kept",
            );
        }
    }
}

fn patch_chunkmap(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_chunkmap_inner(bytes))
        .ok()
        .flatten()
}

fn patch_chunkmap_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        // Boot load: stash the original bytes, stay vanilla. The floor is
        // woven at arm time (precompute_chunkmap).
        let mut st = STASH.lock().ok()?;
        st.entry(CHUNKMAP_CLASS).or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED.lock().ok()?.get(CHUNKMAP_CLASS).cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info("[c-entities] patched ChunkMap.newTrackerTick loop floor");
            Some(b)
        }
        _ if !TTL_WOVEN.load(Ordering::Acquire) && !TTL_DECLINED.load(Ordering::Acquire) => {
            let mut st = STASH.lock().ok()?;
            st.entry(CHUNKMAP_CLASS).or_insert_with(|| bytes.to_vec());
            cplug_sdk::log::info(
                "[c-entities] ChunkMap bytes stashed post-arm — verifier will decide",
            );
            None
        }
        _ => None,
    }
}

fn patch_livingentity_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        // Boot load: stash the original bytes, stay vanilla. The guard is
        // woven at arm time (precompute_livingentity).
        let mut st = STASH.lock().ok()?;
        st.entry(LIVING_ENTITY_CLASS)
            .or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED.lock().ok()?.get(LIVING_ENTITY_CLASS).cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info("[c-entities] patched LivingEntity pushEntities dispatch guard");
            Some(b)
        }
        _ => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] FAILED to patch LivingEntity pushEntities — vanilla kept",
            );
            None
        }
    }
}

#[derive(Clone, Copy, PartialEq, Eq, Hash, Debug)]
enum Counter {
    Queries,
    Boxes,
    Adds,
    RestChecks,
    MergeChecks,
    ItemChecks,
    DispChecks,
    PushChecks,
    TrackerChecks,
    TickListChecks,
    GoalChecks,
    FrozenChecks,
    ConvChecks,
    TTChecks,
    TTLoopChecks,
    EffChecks,
    FlagChecks,
    DeltaChecks,
    SenseChecks,
    FlagRChecks,
    EnchChecks,
    EquipChecks,
}

/// Read the Java-side woven-code counters (probes that fire = the patch is
/// live). Zero on any JNI trouble: the verifier then keeps re-applying,
/// which is the safe direction.
fn read_hook_counters() -> std::collections::HashMap<Counter, i64> {
    let mut out = std::collections::HashMap::new();
    let hooks_cls = HOOKS_CLASS_GLOBAL.load(Ordering::Acquire);
    if hooks_cls == 0 {
        return out;
    }
    let _ = cplug_sdk::jni_util::with_attached(|e| {
        let cls = hooks_cls as jni::jclass;
        let mut fids: std::collections::HashMap<Counter, jni::jfieldID> =
            std::collections::HashMap::new();
        for (c, (n, sig)) in [
            (Counter::Queries, ("queriesFast", "J")),
            (Counter::Boxes, ("probesBox", "J")),
            (Counter::Adds, ("probesAdd", "J")),
            (Counter::RestChecks, ("restChecks", "J")),
            (Counter::MergeChecks, ("mergeChecks", "J")),
            (Counter::ItemChecks, ("itemChecks", "J")),
            (Counter::DispChecks, ("dispChecks", "J")),
            (Counter::PushChecks, ("pushChecks", "J")),
            (Counter::TrackerChecks, ("trackerChecks", "J")),
            (Counter::TickListChecks, ("tickListChecks", "J")),
            // L15 liveness counters: the GoalSelector bridge bumps gsMirrorTicks
            // while the floor is disarmed (proving the weave BEFORE arming);
            // frozenCalls/convCalls bump on every gated-body entry.
            (Counter::GoalChecks, ("gsMirrorTicks", "J")),
            (Counter::FrozenChecks, ("frozenCalls", "J")),
            (Counter::ConvChecks, ("convCalls", "J")),
            (Counter::TTChecks, ("ttCalls", "J")),
            (Counter::TTLoopChecks, ("ttlCalls", "J")),
            (Counter::EffChecks, ("effCalls", "J")),
            (Counter::FlagChecks, ("flagCalls", "J")),
            (Counter::DeltaChecks, ("deltaCalls", "J")),
            (Counter::SenseChecks, ("senseCalls", "J")),
            (Counter::FlagRChecks, ("flagrCalls", "J")),
            // L62 liveness counters (every bridge entry — proven before arming).
            (Counter::EnchChecks, ("enchCalls", "J")),
            (Counter::EquipChecks, ("equipCalls", "J")),
        ] {
            if let Some(fid) = e.get_static_field_id(cls, n, sig) {
                fids.insert(c, fid);
            }
        }
        let raw = e.raw();
        for (c, fid) in fids {
            // SAFETY: `raw` is a live JNI env inside this attach scope; the
            // vtable deref mirrors the other direct vtable calls in this file.
            let v = unsafe {
                let vt = *raw;
                ((*vt).GetStaticLongField)(raw, cls, fid)
            };
            out.insert(c, v);
        }
        if e.exception_check() {
            e.exception_clear();
        }
        Some(())
    });
    out
}

fn define_bridge(env: &JniEnv) -> Option<(jni::jobject, jni::jobject)> {
    cplug_sdk::log::info("[c-entities] bridge: step 1 claim class");
    if !cplug_sdk::claim(&format!("class:{HOOKS_CLASS}")) {
        cplug_sdk::log::info("[c-entities] bridge class name already claimed");
        return None;
    }
    cplug_sdk::log::info("[c-entities] bridge: step 2 find Level");
    let Some(level_cls) = cplug_sdk::classes::find_class(LEVEL_CLASS) else {
        cplug_sdk::log::info("[c-entities] bridge: Level not found");
        return None;
    };
    cplug_sdk::log::info("[c-entities] bridge: step 3 getClassLoader mid");
    // level_cls.0 is a jclass == an instance of java.lang.Class: getClassLoader
    // must be resolved on java.lang.Class, not on ServerLevel itself.
    let class_class = env.get_object_class(level_cls.0);
    let Some(mid) = env.get_method_id(class_class, "getClassLoader", "()Ljava/lang/ClassLoader;")
    else {
        cplug_sdk::log::info("[c-entities] bridge: getClassLoader mid not found");
        return None;
    };
    let loader = env.call_object_method(level_cls.0, mid, &[]);
    cplug_sdk::log::info("[c-entities] bridge: step 4 define_class");
    // define nested/helper classes FIRST (the outer class references them)
    for (name, bytes) in hooks_classes() {
        if name == "dev/planeta9091/centities/CeHooks.class" {
            continue;
        }
        let iname = &name[..name.len() - 6]; // strip ".class"
        if env.define_class(iname, loader, bytes).is_none() {
            cplug_sdk::log::info(&format!(
                "[c-entities] bridge define_class failed for {iname}"
            ));
            return None;
        }
    }
    let Some(cls) = env.define_class(HOOKS_CLASS, loader, HOOKS_CLASS_BYTES) else {
        cplug_sdk::log::info("[c-entities] bridge define_class failed");
        return None;
    };
    // Keep the EXACT class object: global ref (this attach scope's local ref
    // dies at scope end) — arm_module uses it for setActive(true).
    let cls_global = env.new_global_ref(cls);
    cplug_sdk::log::info("[c-entities] bridge: step 5 register_natives");
    if !register_natives(env, cls) {
        return None;
    }
    // 4b.2a: wire the Java row table (forces <clinit> so ROWS is allocated,
    // resolves field ids, takes a global ref). Failure only disables the
    // zero-JNI row path — the native fast path and the mirror stay exact.
    if init_publisher(env, cls) {
        cplug_sdk::log::info("[c-entities] bridge: publisher wired (ROWS + seq)");
    } else {
        cplug_sdk::log::info("[c-entities] bridge: publisher NOT wired — row path disabled");
    }
    // Promote the loader to a global ref while we are still attached (the
    // local ref dies with this attach scope).
    Some((env.new_global_ref(loader), cls_global))
}

/// Resolve the CeHooks static row-table surface and stash it for the
/// publisher. Called once, inside define_bridge's attach scope.
fn init_publisher(env: &JniEnv, cls: jni::jclass) -> bool {
    // Force <clinit> (allocates ROWS = new long[1<<20][]): any static method
    // call initializes the class; setActive(false) is a no-op right now.
    if let Some(mid) = env.get_static_method_id(cls, "setActive", "(Z)V") {
        env.call_static_void_method(cls, mid, &[jni::jvalue { z: 0 }]);
        if env.exception_check() {
            env.exception_describe();
            env.exception_clear();
            return false;
        }
    }
    let Some(fid_rows) = env.get_static_field_id(cls, "ROWS", "[[J") else {
        return false;
    };
    let Some(fid_seq) = env.get_static_field_id(cls, "PUBLISH_SEQ", "J") else {
        return false;
    };
    let Some(fid_pop) = env.get_static_field_id(cls, "OVERSIZE_POP", "I") else {
        return false;
    };
    let rows = env.get_static_object_field(cls, fid_rows);
    if rows.is_null() {
        return false;
    }
    let rows_g = env.new_global_ref(rows);
    let cls_g = env.new_global_ref(cls);
    let info = PubInfo {
        rows: rows_g,
        cls: cls_g,
        fid_pop,
    };
    // Align Java's PUBLISH_SEQ with the stamp this publisher instance writes.
    let seq = NEXT_SEQ.load(Ordering::Acquire);
    unsafe { set_static_long(env, cls_g as jni::jclass, fid_seq, seq) };
    if env.exception_check() {
        env.exception_clear();
        return false;
    }
    if let Ok(mut g) = PUB_INFO.lock() {
        *g = Some(info);
        return true;
    }
    false
}

fn register_natives(env: &JniEnv, cls: jni::jclass) -> bool {
    if !cplug_sdk::claim(&format!("native:{HOOKS_CLASS}")) {
        return false;
    }
    let mut methods: Vec<jni::JNINativeMethod> = Vec::new();
    macro_rules! push {
        ($name:literal, $sig:literal, $f:expr) => {{
            let n: &'static [u8] = concat!($name, "\0").as_bytes();
            let s: &'static [u8] = concat!($sig, "\0").as_bytes();
            methods.push(jni::JNINativeMethod {
                name: n.as_ptr() as *mut c_char,
                signature: s.as_ptr() as *mut c_char,
                fnPtr: $f as *mut c_void,
            });
        }};
    }
    push!(
        "queryNative",
        "(IDDDDDD[JI[J[D)I",
        n_query
            as extern "system" fn(
                *mut jni::JNIEnv,
                jni::jclass,
                i32,
                f64,
                f64,
                f64,
                f64,
                f64,
                f64,
                jni::jlongArray,
                i32,
                jni::jlongArray,
                jni::jdoubleArray,
            ) -> i32
    );
    push!(
        "queryNative2",
        "(IDDDDDDI[J[D)I",
        n_query2
            as extern "system" fn(
                *mut jni::JNIEnv,
                jni::jclass,
                i32,
                f64,
                f64,
                f64,
                f64,
                f64,
                f64,
                i32,
                jni::jlongArray,
                jni::jdoubleArray,
            ) -> i32
    );
    push!(
        "nativeSetOutBuffer",
        "(Ljava/nio/ByteBuffer;)I",
        n_set_out_buffer as extern "system" fn(*mut jni::JNIEnv, jni::jclass, jni::jobject) -> i32
    );
    push!(
        "nativeFlush",
        "(I[J[DI[J[D)V",
        n_flush
            as extern "system" fn(
                *mut jni::JNIEnv,
                jni::jclass,
                i32,
                jni::jlongArray,
                jni::jdoubleArray,
                i32,
                jni::jlongArray,
                jni::jdoubleArray,
            )
    );
    push!(
        "nativeBoxDirect",
        "(JIDDDDDD)V",
        n_box
            as extern "system" fn(
                *mut jni::JNIEnv,
                jni::jclass,
                i64,
                i32,
                f64,
                f64,
                f64,
                f64,
                f64,
                f64,
            )
    );
    push!(
        "nativeRemoveDirect",
        "(J)V",
        n_remove as extern "system" fn(*mut jni::JNIEnv, jni::jclass, i64)
    );
    push!(
        "nativeReset",
        "()V",
        n_reset as extern "system" fn(*mut jni::JNIEnv, jni::jclass)
    );
    push!(
        "nativeItemTick",
        // b114: + the NATIVE APPLIER wire — the refs (the batch arrays as
        // Object[] — the Java declaration's erasure), the mirror/marker
        // arrays, the out/work lists, the flags and the three Class pins.
        "(II[J[I[DI[I[D[I[D[I[II[J[II[Ljava/lang/Object;[Ljava/lang/Object;[B[F[B[I[I[I[IILjava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)I",
        itemcore::n_item_tick as *const c_void
    );
    // B21: the kernel verdict walk — the walk-verdict precompute (doc 66).
    // b87: + the trailing I — the diet flag (0 = every live slot, the exact
    // pre-b87 shape; 1 = the kind-3 quiet rows omit from the list).
    push!(
        "nativeWalkPrep",
        "(I[J[I[I[IIIIIIII[I[II)I",
        itemcore::n_prep as *const c_void
    );
    // WAVE15.1 (b32): the native quiet sweep — quietPass's body off the
    // server thread (the rayon pool, the JNI field hops), the report list
    // feeds the Java tail (the delta clause + the despawn tail).
    push!(
        "nativeQuietSweep",
        "([Lnet/minecraft/world/entity/Entity;[J[F[I[ILjava/lang/Class;Ljava/lang/Class;[I[II)I",
        itemcore::n_quiet_sweep as *const c_void
    );
    // WAVE15.1 (b42): the native tracker batch — the L174 pass's quiet
    // bump + the bulk arm (the ttlCachedPath L178 shape) on the rayon
    // pool; the batched bitmap feeds Java's loop-head skip, the sv
    // dirty-true slots stay Java (the exact chain). s22 in ALLOC_SITE.
    // b91: the serve-mirror rides the SAME wire — the arm passes flags
    // bit4 and the natives fetch the SM_* statics from the declaring
    // class (the JNI-WIRE GUARD stays byte-identical, no new natives).
    push!(
        "nativeTrackerBatch",
        "([J[J[J[J[Lnet/minecraft/world/entity/Entity;Ljava/lang/Class;[I[J[II)I",
        itemcore::n_tracker_batch as *const c_void
    );
    // THE STORM BISECT: the call happens, the result is ignored.
    push!(
        "nativeMergeScan",
        "(IDDDDDJ[J)I",
        itemcore::n_merge_scan as *const c_void
    );
    // b95: the ACTIVATION QUERY SERVE — the paper activation's per-player
    // getEntities(null, maxBB, lambda-TRUE) served natively (the shared
    // index query + the exact f64 trim; the predicate is a CONSTANT TRUE
    // — javap lambda$activateEntities$0 — the pure box query). s23 in
    // ALLOC_SITE (the table grew 23->24 BOTH sides in this commit).
    push!(
        "nativeActivationScan",
        "(IDDDDDD[J)I",
        itemcore::n_activation_scan as *const c_void
    );
    push!(
        "nativeItemInvalidate",
        "(II[I[I[I)V",
        itemcore::n_item_invalidate as *const c_void
    );
    push!(
        "nativePush",
        "(IIIIIIIIII)J",
        n_push
            as extern "system" fn(
                *mut jni::JNIEnv,
                jni::jclass,
                i32,
                i32,
                i32,
                i32,
                i32,
                i32,
                i32,
                i32,
                i32,
                i32,
            ) -> i64
    );
    push!(
        "nativePushNcol",
        "(II)I",
        n_push_ncol as extern "system" fn(*mut jni::JNIEnv, jni::jclass, i32, i32) -> i32
    );
    push!(
        "nativeIndexBox",
        "(IJ[D)I",
        n_index_box
            as extern "system" fn(
                *mut jni::JNIEnv,
                jni::jclass,
                i32,
                i64,
                jni::jdoubleArray,
            ) -> i32
    );
    push!(
        "nativeMobAiFloor",
        "([I[I)I",
        n_mob_ai_floor
            as extern "system" fn(
                *mut jni::JNIEnv,
                jni::jclass,
                jni::jintArray,
                jni::jintArray,
            ) -> i32
    );
    push!(
        "nativeAllocStats",
        "([J)I",
        n_alloc_stats as extern "system" fn(*mut jni::JNIEnv, jni::jclass, jni::jlongArray) -> i32
    );
    push!(
        "nativeGlTake",
        "(I)[I",
        n_gl_take as extern "system" fn(*mut jni::JNIEnv, jni::jclass, i32) -> jni::jintArray
    );
    push!(
        "nativeMobLedgerTake",
        "(I)[J",
        n_mob_ledger_take
            as extern "system" fn(*mut jni::JNIEnv, jni::jclass, i32) -> jni::jlongArray
    );
    // N2-M0: the wholesale native-mob wire (mobcore.rs — the shim over the
    // tested MobBatch protocol; the Java side gates on CE_NATIVE_MOB=1).
    push!(
        "nativeMobInit",
        "(J)V",
        crate::mobcore::n_mob_init
            as extern "system" fn(*mut jni::JNIEnv, jni::jclass, i64)
    );
    push!(
        "nativeMobReset",
        "()V",
        crate::mobcore::n_mob_reset as extern "system" fn(*mut jni::JNIEnv, jni::jclass)
    );
    push!(
        "nativeMobAdd",
        // N3-N1 phase-2d: + the level key (the per-level executor split)
        "(IIJDDDI)I",
        crate::mobcore::n_mob_add as extern "system" fn(
            *mut jni::JNIEnv,
            jni::jclass,
            i32,
            i32,
            i64,
            f64,
            f64,
            f64,
            i32,
        ) -> i32
    );
    push!(
        "nativeMobRemove",
        // N3-N1 phase-2d: + the level key
        "(IJ)I",
        crate::mobcore::n_mob_remove
            as extern "system" fn(*mut jni::JNIEnv, jni::jclass, i32, i64) -> i32
    );
    push!(
        "nativeMobPlayers",
        // N3-N1 phase-2d: + the level key
        "(I[D[I)V",
        crate::mobcore::n_mob_players as extern "system" fn(
            *mut jni::JNIEnv,
            jni::jclass,
            i32,
            jni::jdoubleArray,
            jni::jintArray,
        )
    );
    push!(
        "nativeMobBatch",
        // N3-N1 phase-2b: + the Difficulty ordinal (the peaceful gate reads
        // it per tick — a /difficulty change is exact on the next boundary);
        // phase-2d: + the level key (the per-level executor split)
        "(III[J[D)I",
        crate::mobcore::n_mob_batch as extern "system" fn(
            *mut jni::JNIEnv,
            jni::jclass,
            i32,
            i32,
            i32,
            jni::jlongArray,
            jni::jdoubleArray,
        ) -> i32
    );
    // N3-N1 phase-2a: the resolved despawn config table (doc 61) — the
    // decision stays UNWIRED; the push only lands the numbers
    push!(
        "nativeDespawnCfg",
        // N3-N1 phase-2d: + the level key (the cfg is per-level state)
        "(III[D[I)Z",
        crate::mobcore::n_despawn_cfg as extern "system" fn(
            *mut jni::JNIEnv,
            jni::jclass,
            i32,
            i32,
            i32,
            jni::jdoubleArray,
            jni::jintArray,
        ) -> u8
    );
    match env.register_natives(cls, &methods) {
        Ok(()) => {
            cplug_sdk::log::info("[c-entities] natives registered");
            true
        }
        Err(rc) => {
            cplug_sdk::log::info(&format!("[c-entities] register_natives failed rc={rc}"));
            false
        }
    }
}

// ---------------------------------------------------------------------------
// byte hooks
// ---------------------------------------------------------------------------

/// b178: the ActivationRange.activateEntities(Level) replace_body spec —
/// the QUEUE-178 item (1) DIET, the ROUTER-INVISIBLE form (the b117
/// closure): the activation maxBB query never reaches the getEntities
/// weave. The bridge replicates the javap-pinned vanilla body and serves
/// the scan/stamps natively (the b95/b105-proven halves). The slot-0 arg
/// is the static method's Level.
fn aent_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "activateEntities",
        method_desc: "(Lnet/minecraft/world/level/Level;)V",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "activateEntities",
        bridge_desc: "(Lnet/minecraft/world/level/Level;)V",
        args: &[cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' }],
    }
}

fn level_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "getEntities",
        method_desc: "(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "getEntities",
        bridge_desc: "(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;",
        args: &[
            cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 1, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 2, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 3, ty: b'L' },
        ],
    }
}

// L86: the class-typed funnel — Level.getEntitiesOfClass(Class, AABB,
// Predicate). The EntityGetter 2-arg default dispatches here through the
// override (invokeinterface on a Level receiver), so ONE weave covers both
// overloads. This is the targeting cluster's funnel (HurtByTargetGoal.
// alertOthers, findTarget's non-player branch): the vanilla body AABB-tests
// every entity in the section range (the profile's ~14% AABB.intersects +
// getBoundingBox + ListItr cluster); the bridge serves the spatial answer
// from the Rust index (exact vanilla order, doc 36b) and applies the class
// + predicate filters on the survivors.
fn level_class_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "getEntitiesOfClass",
        method_desc: "(Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "getEntitiesOfClass",
        bridge_desc: "(Lnet/minecraft/world/level/Level;Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;",
        args: &[
            cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 1, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 2, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 3, ty: b'L' },
        ],
    }
}

// L87: the DEEPEST EntityTypeTest funnel — Level.getEntities(typeTest,
// AABB, Predicate, List, int). Both the 3-arg and 4-arg overloads
// delegate here; class-shaped tests reach EntityLookup.getEntities(Class,
// ...) DIRECTLY through this route, bypassing the L86 weave (spread:
// 2.36% caller entry). The bridge (CeHooks.getEntitiesTest$) refuses the
// EntityType-indexed shape (no type partition in the Rust index) and
// serves the entity-typed + class-typed shapes with the exact tryCast
// combining predicate (javap-verified lambdas), the limit semantics
// (first `limit` matches in scan order — the index order IS the vanilla
// scan order) and the PlatformHooks.addToGetEntities tail.
fn level_test_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "getEntities",
        method_desc: "(Lnet/minecraft/world/level/entity/EntityTypeTest;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;Ljava/util/List;I)V",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "getEntitiesTest$",
        bridge_desc: "(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/level/entity/EntityTypeTest;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;Ljava/util/List;I)V",
        args: &[
            cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 1, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 2, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 3, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 4, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 5, ty: b'I' },
        ],
    }
}

// LAW: a panic unwinding through the extern "C" JVMTI callback aborts the
// JVM (observed: signal 6 during the 4a patcher bring-up). Every hook body
// is wrapped in catch_unwind — a failure degrades to vanilla bytes (class
// untouched), never a crash. Zero cost on the happy path.
fn patch_level(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_level_inner(bytes))
        .ok()
        .flatten()
}

fn patch_level_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        // Boot load: stash the original bytes and stay vanilla. The actual
        // rewrite happens at arm time OUTSIDE the hook callback (see
        // precompute_level) — never inside this callback.
        let mut st = STASH.lock().ok()?;
        st.entry(LEVEL_CLASS).or_insert_with(|| bytes.to_vec());
        return None;
    }
    // Retransform pass: hand back the precomputed rewrite (no heavy work
    // allowed in-callback).
    let pre = PRECOMPUTED.lock().ok()?.get(LEVEL_CLASS).cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            // 4b.2a + L2a: the Level hook carries BOTH rewrites — the
            // precomputed getEntities replace_body AND the setBlock wake
            // prefixes (a wake-probe failure must fail the arm: resting
            // items without wakes would go stale).
            let b2 = match patch_level_setblock_wakes(b) {
                Ok(b2) => b2,
                Err(e) => {
                    PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
                    cplug_sdk::log::info(&format!("[c-entities] setBlock wake probe refused: {e}"));
                    return None;
                }
            };
            // L6 flush prefix (best-effort): if refused, the mode table never
            // arms (items stay vanilla) — inherently safe, arm continues.
            let b3 = match patch::insert_static_call_at_start(
                b2.clone(),
                "tickBlockEntities",
                "()V",
                HOOKS_CLASS,
                "itemTickFlush",
                "(Lnet/minecraft/world/level/Level;)V",
                &[(0, b'L')],
            ) {
                Ok(b3) => {
                    cplug_sdk::log::info(
                        "[c-entities] L6 flush prefix woven (Level.tickBlockEntities)",
                    );
                    b3
                }
                Err(e) => {
                    cplug_sdk::log::info(&format!(
                        "[c-entities] L6 flush prefix refused (items stay vanilla): {e}"
                    ));
                    b2.clone()
                }
            };
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info("[c-entities] patched Level.getEntities + setBlock wakes");
            Some(b3)
        }
        _ => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info("[c-entities] FAILED to patch Level.getEntities — no precomputed rewrite, vanilla kept");
            None
        }
    }
}

fn patch_lookup(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_lookup_inner(bytes))
        .ok()
        .flatten()
}

fn patch_lookup_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        return None;
    }

    let add = patch::insert_static_call_at_start(
        bytes.to_vec(),
        "addEntity",
        "(Lnet/minecraft/world/entity/Entity;ZZ)Z",
        HOOKS_CLASS,
        "probeAdd",
        "(Lnet/minecraft/world/entity/Entity;)V",
        &[(1, b'L')],
    );
    let bytes2 = match add {
        Ok(b) => b,
        Err(e) => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(&format!("[c-entities] addEntity probe refused: {e}"));
            return None;
        }
    };
    match patch::insert_static_call_at_start(
        bytes2,
        "removeEntity",
        "(Lnet/minecraft/world/entity/Entity;)V",
        HOOKS_CLASS,
        "probeRemove",
        "(Lnet/minecraft/world/entity/Entity;)V",
        &[(1, b'L')],
    ) {
        Ok(b2) => {
            // L37: the moveEntity re-append probe. KEPT as the fail-safe
            // stamp for the LEGACY scheme (probeMoveSection no-ops when the
            // slices scheme below landed) — without SOME re-append probe the
            // ORD_SEQ stamps go stale on every section-crossing move and the
            // vanilla-order sort (merge partners, maxEntityCollisions cap)
            // silently diverges. A refused patch keeps the whole module
            // vanilla (exact, just slower).
            match patch::insert_static_call_at_start(
                b2,
                "moveEntity",
                "(Lnet/minecraft/world/entity/Entity;)Lca/spottedleaf/moonrise/patches/chunk_system/level/entity/ChunkEntitySlices;",
                HOOKS_CLASS,
                "probeMoveSection",
                "(Lnet/minecraft/world/entity/Entity;)V",
                &[(1, b'L')],
            ) {
                Ok(b3) => {
                    PATCHES_OK.fetch_add(1, Ordering::AcqRel);
                    cplug_sdk::log::info(
                        "[c-entities] patched EntityLookup add/remove/move probes",
                    );
                    Some(b3)
                }
                Err(e) => {
                    PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
                    cplug_sdk::log::info(&format!(
                        "[c-entities] moveEntity probe refused: {e}"
                    ));
                    None
                }
            }
        }
        Err(e) => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(&format!("[c-entities] removeEntity probe refused: {e}"));
            None
        }
    }
}

const CHUNK_SLICES_CLASS: &str =
    "ca/spottedleaf/moonrise/patches/chunk_system/level/entity/ChunkEntitySlices";

/// b13 bl-hash: the inner BasicEntityList class — its own class file, loaded
/// with the first chunks (the slices family timing). The O(n) identity scan
/// in has()/indexOf() is the items-100k top leaf (the flight-73 profile:
/// has->indexOf 4.58% + remove->indexOf 1.86% of the ON samples).
const BASIC_LIST_CLASS: &str =
    "ca/spottedleaf/moonrise/patches/chunk_system/level/entity/ChunkEntitySlices$BasicEntityList";

/// b15 edget floor: the SynchedEntityData class — the accessor-read surface
/// EVERY entity rides (getHealth/isAlive/isSleeping/flags/fuse — the fresh
/// B14d mobs profile: DataItem.getValue 1.92% + getItem 0.53% of the ON
/// samples). Loaded at boot (the first entity construction), so the
/// stash/precompute/retransform dance applies the weave (the ItemEntity
/// shape). get() is the single class-level read surface (javap: get =
/// getItem(acc).getValue(), two plain hops).
const SYNCHED_CLASS: &str = "net/minecraft/network/syncher/SynchedEntityData";

/// b84 stand-epoch: the DataItem class — the VALUE-WRITE funnel of the
/// synced-data surface (javap 26.3: EVERY putfield of DataItem.value goes
/// through DataItem.setValue — the 3-arg set's notEqual branch bc 23-26 and
/// the private assignValue tail bc 92-97; markDirty/packDirty never write
/// values). Loads with the first entity construction (pre-arm on every
/// bench boot), so the stash/precompute/retransform dance applies the
/// prefix probe at arm (the SynchedEntityData shape). The probe is
/// stack-neutral (aload 0 + invokestatic CeHooks.edWriteBump(Object)V) and
/// side-effect-free for vanilla: the bump only counts and bumps the global
/// epoch when the item's accessor is one of the three boot-pinned stand
/// accessors.
const DATA_ITEM_CLASS: &str = "net/minecraft/network/syncher/SynchedEntityData$DataItem";

/// PARITY ORDER (doc 36b): the ChunkEntitySlices.addEntity PREFIX probe —
/// the exact vanilla re-append point. Woven INSTEAD of relying on the
/// moveEntity prefix for the seq stamp: between removeEntity and addEntity
/// the entity is invisible to vanilla scans, so the probe's pre-write of the
/// moonrise fields + the seq bump make the order key consistent with the
/// live structure with NO observation window (the moveEntity-prefix scheme
/// sorted a stale-section/fresh-seq key across the whole remove+add+setSection
/// span — the residual parity divergence). probeMoveSection stays woven as
/// the fail-safe but no-ops when this scheme is live.
fn patch_chunk_slices(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_chunk_slices_inner(bytes))
        .ok()
        .flatten()
}

static SLICES_WOVEN: AtomicBool = AtomicBool::new(false);
static SLICES_DECLINED: AtomicBool = AtomicBool::new(false);

fn patch_chunk_slices_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        let mut st = STASH.lock().ok()?;
        st.entry(CHUNK_SLICES_CLASS)
            .or_insert_with(|| bytes.to_vec());
        return None;
    }
    // retransform serve: the verifier precomputed the weave
    if let Some(b) = PRECOMPUTED.lock().ok()?.get(CHUNK_SLICES_CLASS).cloned() {
        if !b.is_empty() {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info("[c-entities] patched ChunkEntitySlices add-order probe");
            return Some(b);
        }
    }
    if SLICES_DECLINED.load(Ordering::Acquire) {
        return None;
    }
    match patch::insert_static_call_at_start(
        bytes.to_vec(),
        "addEntity",
        "(Lnet/minecraft/world/entity/Entity;I)Z",
        HOOKS_CLASS,
        "probeSectionAppend",
        "(Lnet/minecraft/world/entity/Entity;I)V",
        &[(1, b'L'), (2, b'I')],
    ) {
        Ok(b) => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            SLICES_WOVEN.store(true, Ordering::Release);
            cplug_sdk::log::info(
                "[c-entities] patched ChunkEntitySlices.addEntity append-order probe",
            );
            Some(b)
        }
        Err(e) => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            SLICES_DECLINED.store(true, Ordering::Release);
            // the moveEntity fallback must own the stamps now
            set_java_int("setSectionStampScheme", 0);
            cplug_sdk::log::info(&format!(
                "[c-entities] ChunkEntitySlices.addEntity probe refused: {e} — moveEntity stamp scheme kept"
            ));
            None
        }
    }
}

/// Deferred weave: the ChunkEntitySlices class loads with the FIRST chunks —
/// usually BEFORE the arm (the boot hook stashed the bytes). Precompute the
/// weave from the stash; the verifier retransforms the class afterwards.
fn precompute_chunk_slices(loader: jni::jobject) {
    let Some(bytes) = STASH
        .lock()
        .ok()
        .and_then(|mut s| s.remove(CHUNK_SLICES_CLASS))
    else {
        return;
    };
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        patch::insert_static_call_at_start(
            bytes,
            "addEntity",
            "(Lnet/minecraft/world/entity/Entity;I)Z",
            HOOKS_CLASS,
            "probeSectionAppend",
            "(Lnet/minecraft/world/entity/Entity;I)V",
            &[(1, b'L'), (2, b'I')],
        )
    });
    match patched {
        Some(Ok(b)) if !b.is_empty() => {
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(CHUNK_SLICES_CLASS, b);
            }
            SLICES_WOVEN.store(true, Ordering::Release);
            cplug_sdk::log::info(
                "[c-entities] precomputed ChunkEntitySlices add-order probe (deferred)",
            );
        }
        _ => {
            SLICES_DECLINED.store(true, Ordering::Release);
            set_java_int("setSectionStampScheme", 0);
            cplug_sdk::log::info(
                "[c-entities] FAILED to precompute ChunkEntitySlices probe — moveEntity stamp scheme kept",
            );
        }
    }
    let _ = loader;
}

// ---------------------------------------------------------------------------
// b13 bl-hash: the BasicEntityList has/add/remove triple weave.
//
// The side-index invariant is ATOMIC across the three weaves: has() serving
// from the set while the add/remove prefixes miss a mutation would return a
// false negative and the has()-guarded caller would append a duplicate.
// The weave is therefore ALL-OR-NOTHING — any refused member keeps the whole
// class vanilla (the prefixes-only shape stays safe if it ever needs to
// exist: the map maintenance is additive, has() keeps the scan).
// ---------------------------------------------------------------------------

static BL_WOVEN: AtomicBool = AtomicBool::new(false);
static BL_DECLINED: AtomicBool = AtomicBool::new(false);
// b125: the BlockGetter scan-set pool weave state (the late-load discipline
// — BlockGetter is an interface: it loads WITH the first Level class, which
// is AFTER the arm — the stash/precompute/retransform dance applies at the
// verifier).
static BG_WOVEN: AtomicBool = AtomicBool::new(false);
static BG_DECLINED: AtomicBool = AtomicBool::new(false);
// b127: the quiet-GC compactor weave state (the blockgetter shape — the
// class loads at boot pre-arm; the byte hook stashes, the arm-time
// precompute weaves, the retransform serves).
static QGC_WOVEN: AtomicBool = AtomicBool::new(false);
static QGC_DECLINED: AtomicBool = AtomicBool::new(false);

fn basic_list_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "has",
        method_desc: "(Lnet/minecraft/world/entity/Entity;)Z",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "blHas",
        bridge_desc: "(Ljava/lang/Object;Ljava/lang/Object;)Z",
        args: &[
            cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 1, ty: b'L' },
        ],
    }
}

// L172: the iget floor target — ItemEntity.getItem() replace_body. The
// bridge is TYPED (the level_spec shape): the helper emits
// `invokestatic CeHooks.igetMirror(ItemEntity)ItemStack` and COMPUTE_FRAMES
// rebuilds the stack map. The Java body is the javap-exact plain-load
// replay of the SynchedEntityData chain (belt-judged, IGET_OFF latch —
// see the L172 block in CeHooks). Best-effort: a refusal keeps the
// vanilla body; the tick guards ride unchanged.
static IGET_WOVEN: AtomicBool = AtomicBool::new(false);

/// b15 edget floor: set once the SynchedEntityData.get body carries the
/// edGetMirror bridge (the weave APPLIED) — the honest-serve marker the
/// diagnostics read.
static EDGET_WOVEN: AtomicBool = AtomicBool::new(false);

fn item_iget_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "getItem",
        method_desc: "()Lnet/minecraft/world/item/ItemStack;",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "igetMirror",
        bridge_desc: "(Lnet/minecraft/world/entity/item/ItemEntity;)Lnet/minecraft/world/item/ItemStack;",
        args: &[cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' }],
    }
}

// b15 edget floor target — SynchedEntityData.get(EntityDataAccessor)
// replace_body. Erasure makes the descriptor Object-returning; the bridge
// is UNTYPED (no cast at bytecode level): invokestatic
// CeHooks.edGetMirror(SynchedEntityData,EntityDataAccessor)Object — the
// two plain-load replay of getItem(acc).getValue(), belt-judged against
// the UNWOVEN getItem+getValue hops (see the L173 block in CeHooks).
fn edget_spec() -> cplug_sdk::asm::ReplaceBody<'static> {
    cplug_sdk::asm::ReplaceBody {
        method_name: "get",
        method_desc: "(Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;",
        bridge_owner: HOOKS_CLASS,
        bridge_name: "edGetMirror",
        bridge_desc: "(Lnet/minecraft/network/syncher/SynchedEntityData;Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;",
        args: &[
            cplug_sdk::asm::ArgSpec::Local { slot: 0, ty: b'L' },
            cplug_sdk::asm::ArgSpec::Local { slot: 1, ty: b'L' },
        ],
    }
}

fn patch_basic_list(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_basic_list_inner(bytes))
        .ok()
        .flatten()
}

fn patch_basic_list_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        // Boot load: stash the original bytes and stay vanilla — the rewrite
        // happens at arm time / at the verifier, never inside this callback.
        let mut st = STASH.lock().ok()?;
        st.entry(BASIC_LIST_CLASS)
            .or_insert_with(|| bytes.to_vec());
        return None;
    }
    // Retransform serve: the verifier / arm precomputed the weave.
    let pre = PRECOMPUTED.lock().ok()?.get(BASIC_LIST_CLASS).cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            BL_WOVEN.store(true, Ordering::Release);
            cplug_sdk::log::info(
                "[c-entities] patched BasicEntityList side-index (has/add/remove)",
            );
            Some(b)
        }
        _ if !BL_WOVEN.load(Ordering::Acquire)
            && !BL_DECLINED.load(Ordering::Acquire) =>
        {
            // Post-arm load (the slices family loads with the first chunks —
            // AFTER the arm on every bench boot): the bytes are stashed here
            // and the verifier completes the weave OUTSIDE any
            // ClassFileLoadHook callback (the ASM helper's loadClass
            // deadlocks inside one — the ServerEntity pattern). Vanilla
            // until then (the prefixes-only shape stays safe if it ever
            // happens: the map maintenance is additive, has() keeps the
            // scan).
            let mut st = STASH.lock().ok()?;
            st.entry(BASIC_LIST_CLASS)
                .or_insert_with(|| bytes.to_vec());
            cplug_sdk::log::info(
                "[c-entities] BasicEntityList bytes stashed post-arm — verifier will weave",
            );
            None
        }
        _ => None,
    }
}

fn precompute_basic_list(loader: jni::jobject) {
    let Some(bytes) = STASH
        .lock()
        .ok()
        .and_then(|mut s| s.remove(BASIC_LIST_CLASS))
    else {
        return;
    };
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        // 1) has(E) -> blHas: the side-index read.
        let one = cplug_sdk::asm::replace_body(env, loader, &bytes, &basic_list_spec());
        let one = match one {
            Some(b) if !b.is_empty() => b,
            _ => return None, // all-or-nothing: the invariant needs all three
        };
        // 2) add(E) prefix -> blAddProbe: the membership maintenance.
        let two = match patch::insert_static_call_at_start(
            one,
            "add",
            "(Lnet/minecraft/world/entity/Entity;)V",
            HOOKS_CLASS,
            "blAddProbe",
            "(Ljava/lang/Object;Ljava/lang/Object;)V",
            &[(0, b'L'), (1, b'L')],
        ) {
            Ok(b) => b,
            Err(_) => return None,
        };
        // 3) remove(E) prefix -> blRemoveProbe.
        match patch::insert_static_call_at_start(
            two,
            "remove",
            "(Lnet/minecraft/world/entity/Entity;)Z",
            HOOKS_CLASS,
            "blRemoveProbe",
            "(Ljava/lang/Object;Ljava/lang/Object;)V",
            &[(0, b'L'), (1, b'L')],
        ) {
            Ok(b) => Some(b),
            Err(_) => None,
        }
    });
    match patched {
        Some(Some(b)) if !b.is_empty() => {
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(BASIC_LIST_CLASS, b);
            }
            cplug_sdk::log::info(
                "[c-entities] precomputed BasicEntityList side-index weave (has/add/remove)",
            );
        }
        _ => {
            BL_DECLINED.store(true, Ordering::Release);
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] FAILED to precompute BasicEntityList weave — vanilla kept",
            );
        }
    }
    let _ = loader;
}

fn patch_entity_list(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_entity_list_inner(bytes))
        .ok()
        .flatten()
}

fn patch_entity_list_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        // Boot load: stash the original bytes and stay vanilla — the rewrite
        // happens at arm time / at the verifier, never inside this callback.
        let mut st = STASH.lock().ok()?;
        st.entry(ENTITY_LIST_CLASS)
            .or_insert_with(|| bytes.to_vec());
        return None;
    }
    // Retransform serve: the verifier / arm precomputed the weave.
    let pre = PRECOMPUTED.lock().ok()?.get(ENTITY_LIST_CLASS).cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            EL_WOVEN.store(true, Ordering::Release);
            cplug_sdk::log::info(
                "[c-entities] patched EntityList roster mirror (add/remove/clear probes)",
            );
            Some(b)
        }
        _ if !EL_WOVEN.load(Ordering::Acquire)
            && !EL_DECLINED.load(Ordering::Acquire) =>
        {
            // Post-arm load: the bytes are stashed here and the verifier
            // completes the weave OUTSIDE any ClassFileLoadHook callback
            // (the b13 ServerEntity pattern). Vanilla until then.
            let mut st = STASH.lock().ok()?;
            st.entry(ENTITY_LIST_CLASS)
                .or_insert_with(|| bytes.to_vec());
            cplug_sdk::log::info(
                "[c-entities] EntityList bytes stashed post-arm — verifier will weave",
            );
            None
        }
        _ => None,
    }
}

/// wave15.4 (b53): the EntityList roster mirror — the triple prefix weave
/// (add/remove/clear), ALL OR NOTHING (the mirror is only sound when every
/// mutator is probed). Gated on the Java-side EL_ROSTER_ON read — the
/// b62 FLIP: the shipped default ARMS the weave (the var unset = armed,
/// the flight-117 verdict); CE_SPAWNER_ROSTER=0 declines (vanilla kept,
/// the exact pre-b53 shape).
fn precompute_entity_list(loader: jni::jobject) {
    if read_java_flag("EL_ROSTER_ON") != Some(true) {
        EL_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] spawner roster mirror disabled (CE_SPAWNER_ROSTER) — vanilla kept",
        );
        return;
    }
    let Some(bytes) = STASH
        .lock()
        .ok()
        .and_then(|mut s| s.remove(ENTITY_LIST_CLASS))
    else {
        return;
    };
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        // 1) add(E) prefix -> elAddProbe (the javap transcription of the
        //    vanilla layout mutation, applied to the mirror first).
        let one = match patch::insert_static_call_at_start(
            bytes,
            "add",
            "(Lnet/minecraft/world/entity/Entity;)Z",
            HOOKS_CLASS,
            "elAddProbe",
            "(Ljava/lang/Object;Ljava/lang/Object;)V",
            &[(0, b'L'), (1, b'L')],
        ) {
            Ok(b) => b,
            Err(_) => return None,
        };
        // 2) remove(E) prefix -> elRemoveProbe (the swap-remove + the map
        //    remap + the candidate-bit move).
        let two = match patch::insert_static_call_at_start(
            one,
            "remove",
            "(Lnet/minecraft/world/entity/Entity;)Z",
            HOOKS_CLASS,
            "elRemoveProbe",
            "(Ljava/lang/Object;Ljava/lang/Object;)V",
            &[(0, b'L'), (1, b'L')],
        ) {
            Ok(b) => b,
            Err(_) => return None,
        };
        // 3) clear() prefix -> elClearProbe (the mirror resets with the list).
        patch::insert_static_call_at_start(
            two,
            "clear",
            "()V",
            HOOKS_CLASS,
            "elClearProbe",
            "(Ljava/lang/Object;)V",
            &[(0, b'L')],
        )
        .ok()
    });
    match patched {
        Some(Some(b)) if !b.is_empty() => {
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(ENTITY_LIST_CLASS, b);
            }
            let _ = set_java_bool("setRosterWeave", true);
            cplug_sdk::log::info(
                "[c-entities] precomputed EntityList roster mirror weave (add/remove/clear)",
            );
        }
        _ => {
            EL_DECLINED.store(true, Ordering::Release);
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] FAILED to precompute EntityList roster weave — vanilla kept",
            );
        }
    }
    let _ = loader;
}

fn patch_entity(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_entity_inner(bytes))
        .ok()
        .flatten()
}

/// b125: the BlockGetter byte hook — stash pre-arm, serve PRECOMPUTED
/// post-arm (the patch_synched shape). A missing PRECOMPUTED entry keeps
/// the interface vanilla — the honest no-op.
// ---------------------------------------------------------------------------
// b127 THE QUIET-GC COMPACTOR (form (c) b124): the save-funnel gate.
// MinecraftServer loads at boot (pre-arm on every boot); the byte hook
// stashes the vanilla bytes, the arm-time precompute weaves the head-insert,
// the retransform serves. CE_QGC unset/0 = the exact pre-b127 shape (no
// weave, no flip — vanilla saves forever; the consultable arm rides the
// CE_QGC=1 opt-in, the b115/b120/b122 precedent).
// ---------------------------------------------------------------------------

fn patch_minecraft_server(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_minecraft_server_inner(bytes))
        .ok()
        .flatten()
}

fn patch_minecraft_server_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        let mut st = STASH.lock().ok()?;
        st.entry(MINECRAFT_SERVER_CLASS)
            .or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED
        .lock()
        .ok()?
        .get(MINECRAFT_SERVER_CLASS)
        .cloned();
    match pre {
        Some(b) if !b.is_empty() => Some(b),
        _ if !QGC_WOVEN.load(Ordering::Acquire) && !QGC_DECLINED.load(Ordering::Acquire) => {
            // A post-arm class load (defensive — MinecraftServer always
            // loads at boot, pre-arm): the class stays vanilla for now;
            // the stashed bytes let the verifier complete (or reject) the
            // weave outside any ClassFileLoadHook callback (the
            // EntityTickList shape).
            let mut st = STASH.lock().ok()?;
            st.entry(MINECRAFT_SERVER_CLASS)
                .or_insert_with(|| bytes.to_vec());
            cplug_sdk::log::info(
                "[c-entities] MinecraftServer bytes stashed post-arm — verifier will decide",
            );
            None
        }
        _ => None,
    }
}

/// b127: the arm-time precompute — the HEAD-INSERT probe on
/// saveAllChunks(ZZZZ): the receiver rides slot 0 (the aload_0 prefix) into
/// CeHooks.qgcSaveGate(Object)V — the compaction runs BEFORE the burst's
/// first chunk-serialization allocation. The funnel (javap 26.3 pinned):
/// autoSave -> saveEverything(ZZZ) -> saveAllChunks(ZZZ) -> saveAllChunks(ZZZZ)
/// (bc 0-8 delegate), stopServer -> saveAllChunks(ZZZZ) directly (bc 302) —
/// ONE probe owns every burst. The refusal direction is the safe one (the
/// module falls back to vanilla saves).
fn precompute_minecraft_server(_loader: jni::jobject) {
    let qgc_env = std::env::var("CE_QGC")
        .map(|v| v == "1" || v == "true")
        .unwrap_or(false);
    if !qgc_env {
        QGC_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] quiet-GC compactor disabled (CE_QGC unset/0) — vanilla saves kept",
        );
        return;
    }
    let Some(bytes) = STASH
        .lock()
        .ok()
        .and_then(|s| s.get(MINECRAFT_SERVER_CLASS).cloned())
    else {
        QGC_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] MinecraftServer not stashed — quiet-GC compactor declined",
        );
        return;
    };
    match patch::insert_static_call_at_start(
        bytes,
        "saveAllChunks",
        "(ZZZZ)Z",
        HOOKS_CLASS,
        "qgcSaveGate",
        "(Ljava/lang/Object;)V",
        &[(0, b'L')],
    ) {
        Ok(woven) => {
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(MINECRAFT_SERVER_CLASS, woven);
            }
            QGC_WOVEN.store(true, Ordering::Release);
            cplug_sdk::log::info(
                "[c-entities] precomputed MinecraftServer.saveAllChunks save-gate probe",
            );
        }
        Err(e) => {
            QGC_DECLINED.store(true, Ordering::Release);
            cplug_sdk::log::info(&format!(
                "[c-entities] save-gate probe refused ({e}) — vanilla saves kept"
            ));
        }
    }
}

fn patch_blockgetter(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_blockgetter_inner(bytes))
        .ok()
        .flatten()
}

fn patch_blockgetter_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        let mut st = STASH.lock().ok()?;
        st.entry(BLOCKGETTER_CLASS)
            .or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED.lock().ok()?.get(BLOCKGETTER_CLASS).cloned();
    match pre {
        Some(b) if !b.is_empty() => Some(b),
        _ if !BG_WOVEN.load(Ordering::Acquire) => {
            // A post-arm class load (the interface loads with the first Level
            // — AFTER the arm) or a refused precompute — the class stays
            // vanilla for now; the stashed bytes let the verifier complete
            // (or reject) the weave outside any ClassFileLoadHook callback
            // (the EntityTickList shape — a genuine weave error would have
            // already latched BG_DECLINED at the arm-time precompute).
            let mut st = STASH.lock().ok()?;
            st.entry(BLOCKGETTER_CLASS)
                .or_insert_with(|| bytes.to_vec());
            cplug_sdk::log::info(
                "[c-entities] BlockGetter bytes stashed post-arm — verifier will decide",
            );
            None
        }
        _ => None,
    }
}

/// b125 T4 ALLOC RANK-4: the BlockGetter scan-set pool — op 6
/// (ALLOC_SITE_REPLACE) on the interface static
/// forEachBlockIntersectedBetween(Vec3,Vec3,AABB,BlockStepVisitor): the
/// vanilla body allocates a fresh LongOpenHashSet per real-movement call
/// (javap bc 75-82; the static-cohort simple path bc 0-20 allocates
/// NOTHING already). The op-6 swap = the minimal surgery: ONLY the
/// NEW;DUP;INVOKESPECIAL triple becomes INVOKESTATIC CeHooks.scanSetPooled
/// — the rest of the vanilla body runs UNMODIFIED on the returned ref
/// (zero transcription risk). The pool is value-exact: the set is a
/// non-escaping local (the only caller family = Entity.checkInsideBlocks
/// — the JFR callers census; the collector visitor is passive;
/// addCollisionsAlongTravel never re-enters — javap-pinned) and fastutil
/// clear() = Arrays.fill (javap 8.5.18). Kill switch CE_SCANSET unset/0 =
/// the exact pre-b125 shape (the weave does not land; the bridge returns
/// a fresh set forever). Belt ss=clears/twarn + ok/off.
fn precompute_blockgetter(loader: jni::jobject) {
    if read_java_flag("SS_ON") != Some(true) {
        BG_DECLINED.store(true, Ordering::Release);
        cplug_sdk::log::info(
            "[c-entities] scan-set pool disabled (CE_SCANSET unset/0) — vanilla kept",
        );
        return;
    }
    let Some(bytes) = STASH
        .lock()
        .ok()
        .and_then(|s| s.get(BLOCKGETTER_CLASS).cloned())
    else {
        cplug_sdk::log::info(
            "[c-entities] BlockGetter not stashed yet — scan-set pool deferred to the verifier",
        );
        return;
    };
    // b125-debug: dump the stashed bytes so the runtime-vs-jar diff is
    // checkable when the op-6 rewrite refuses (the AIOOBE -2 witness).
    if std::env::var("CE_B125_DEBUG").map(|v| v == "1").unwrap_or(false) {
        let _ = std::fs::write("/tmp/b125_bg_stash.bin", &bytes);
    }
    if std::env::var("CE_B125_DEBUG").map(|v| v == "1").unwrap_or(false) {
        let _ = std::fs::write("/tmp/b125_bg_spec.bin", cplug_sdk::asm::debug_alloc_replace_spec(&cplug_sdk::asm::AllocSiteReplace {
            method_name: "forEachBlockIntersectedBetween",
            method_desc: "(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/AABB;Lnet/minecraft/world/level/BlockGetter$BlockStepVisitor;)Z",
            alloc_class: "it/unimi/dsi/fastutil/longs/LongOpenHashSet",
            bridge_class: HOOKS_CLASS,
            bridge_name: "scanSetPooled",
            bridge_desc: "()Lit/unimi/dsi/fastutil/longs/LongOpenHashSet;",
        }));
    }
    let spec = cplug_sdk::asm::AllocSiteReplace {
        method_name: "forEachBlockIntersectedBetween",
        method_desc: "(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/AABB;Lnet/minecraft/world/level/BlockGetter$BlockStepVisitor;)Z",
        alloc_class: "it/unimi/dsi/fastutil/longs/LongOpenHashSet",
        bridge_class: HOOKS_CLASS,
        bridge_name: "scanSetPooled",
        bridge_desc: "()Lit/unimi/dsi/fastutil/longs/LongOpenHashSet;",
    };
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        cplug_sdk::asm::insert_alloc_site_replace(env, loader, &bytes, &spec)
    });
    match patched {
        Some(Some(b)) if !b.is_empty() => {
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(BLOCKGETTER_CLASS, b);
            }
            BG_WOVEN.store(true, Ordering::Release);
            let _ = set_java_bool("setSsWoven", true);
            cplug_sdk::log::info(
                "[c-entities] precomputed BlockGetter scan-set pool (b125)",
            );
        }
        _ => {
            BG_DECLINED.store(true, Ordering::Release);
            cplug_sdk::log::info(
                "[c-entities] scan-set pool weave refused — vanilla LongOpenHashSet kept",
            );
        }
    }
}

/// L2a resting items: the tick guard is precomputed at arm time
/// (precompute_item); the boot-time hook only stashes the bytes.
fn patch_item(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_item_inner(bytes))
        .ok()
        .flatten()
}

/// b15 edget floor: the boot-time SynchedEntityData hook — stashes the
/// original bytes pre-arm (the class loads with the first entity, long
/// before the arm); post-arm (the retransform pass) serves the PRECOMPUTED
/// woven bytes (the patch_item shape). A missing PRECOMPUTED entry keeps
/// the class vanilla — the honest no-op.
fn patch_synched(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_synched_inner(bytes))
        .ok()
        .flatten()
}

fn patch_synched_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        let mut st = STASH.lock().ok()?;
        st.entry(SYNCHED_CLASS)
            .or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED.lock().ok()?.get(SYNCHED_CLASS).cloned();
    match pre {
        Some(b) if !b.is_empty() => Some(b),
        _ => None,
    }
}

// ---------------------------------------------------------------------------
// b84 stand-epoch: the DataItem.setValue prefix probe. The write-path
// census: ONE global epoch bumps when the written accessor is one of the
// three stand-classification accessors, so the standMirror L176 rows ride
// the packed verdicts instead of re-reading the values every tick. The
// probe target must stay (Ljava/lang/Object;)V — the erased DataItem value
// type; the bridge is UNTYPED (no cast needed at the bytecode level; the
// Java body does the accessor read through the b84 Unsafe pair). Refusal
// keeps the class vanilla: the memo never arms (EPOCH_ARMED gates on the
// Java side... the arm-bit report names it: sdEpochArm).
// ---------------------------------------------------------------------------

fn patch_data_item(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_data_item_inner(bytes))
        .ok()
        .flatten()
}

fn patch_data_item_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        let mut st = STASH.lock().ok()?;
        st.entry(DATA_ITEM_CLASS)
            .or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED.lock().ok()?.get(DATA_ITEM_CLASS).cloned();
    match pre {
        Some(b) if !b.is_empty() => Some(b),
        _ => None,
    }
}

fn precompute_data_item(loader: jni::jobject) {
    fn has_ascii(hay: &[u8], needle: &[u8]) -> bool {
        hay.windows(needle.len()).any(|w| w == needle)
    }
    let Some(bytes) = STASH
        .lock()
        .ok()
        .and_then(|mut s| s.remove(DATA_ITEM_CLASS))
    else {
        // The class never booted pre-arm (no entity constructed yet) —
        // the byte hook owns its first load. The honest no-op; the
        // arm-bit line names it.
        PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
        cplug_sdk::log::info(
            "[c-entities] stand-epoch precompute guard: DataItem bytes not seen at boot",
        );
        set_java_int("sdEpochArm", 0);
        return;
    };
    let mut bits: i32 = if has_ascii(&bytes, b"setValue") { 1 } else { 0 }
        | if has_ascii(&bytes, b"(Ljava/lang/Object;)V") { 2 } else { 0 };
    let len_in = bytes.len();
    let res = cplug_sdk::jni_util::with_attached(|env| {
        patch::insert_static_call_at_start(
            bytes,
            "setValue",
            "(Ljava/lang/Object;)V",
            HOOKS_CLASS,
            "edWriteBump",
            "(Ljava/lang/Object;)V",
            &[(0, b'L')],
        )
    });
    match res {
        Some(Ok(b3)) if !b3.is_empty() => {
            let woven = has_ascii(&b3, b"edWriteBump");
            let passthrough = !woven && b3.len() == len_in;
            if woven {
                bits |= 4;
                cplug_sdk::log::info(
                    "[c-entities] stand-epoch DataItem.setValue probe woven",
                );
            } else if passthrough {
                bits |= 16;
            } else {
                bits |= 4;
            }
            cplug_sdk::log::info(&format!("[c-entities] stand-epoch step done, bits={bits}"));
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(DATA_ITEM_CLASS, b3);
            }
        }
        _ => {
            bits |= 8;
            cplug_sdk::log::info(&format!(
                "[c-entities] stand-epoch step refused, bits={bits}"
            ));
        }
    }
    set_java_int("sdEpochArm", bits);
    let _ = loader;
}

fn patch_item_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        let mut st = STASH.lock().ok()?;
        st.entry(ITEM_ENTITY_CLASS)
            .or_insert_with(|| bytes.to_vec());
        return None;
    }

    let pre = PRECOMPUTED.lock().ok()?.get(ITEM_ENTITY_CLASS).cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            // Wake insurance: an explosion that only knocks an item back (no
            // block broken nearby) would leave it resting while vanilla moves
            // it. hurtServer fires before any knockback — clear the rest state.
            let pre2 = match patch::insert_static_call_at_start(
                b,
                "hurtServer",
                "(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/damagesource/DamageSource;F)Z",
                HOOKS_CLASS,
                "probeHurt",
                "(Lnet/minecraft/world/entity/Entity;)V",
                &[(0, b'L')],
            ) {
                Ok(b2) => b2,
                Err(e) => {
                    PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
                    cplug_sdk::log::info(&format!(
                        "[c-entities] ItemEntity.hurtServer probe refused: {e}"
                    ));
                    return None;
                }
            };
            // L8.4 empty-stack dispatch cache: EVERY ItemEntity stack write
            // goes through setItem (both ctors, NBT load, merge absorb —
            // javap-verified), so this prefix probe keeps the guard's
            // empty-parity bit fresh and the dispatch off the SynchedEntityData
            // read (6.55% MSPT on items-100k-mod). Pure cache refresh — the
            // woven call must never fail arming (the fallback read is exact).
            let pre3 = match patch::insert_static_call_at_start(
                pre2,
                "setItem",
                "(Lnet/minecraft/world/item/ItemStack;)V",
                HOOKS_CLASS,
                "probeSetItem",
                "(Lnet/minecraft/world/entity/item/ItemEntity;Lnet/minecraft/world/item/ItemStack;)V",
                &[(0, b'L'), (1, b'L')],
            ) {
                Ok(b3) => b3,
                Err(e) => {
                    PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
                    cplug_sdk::log::info(&format!(
                        "[c-entities] ItemEntity.setItem probe refused: {e}"
                    ));
                    return None;
                }
            };
            // L184 PD-DIRTY BELT probes: EVERY ItemEntity pickupDelay setter
            // (the javap putfield audit of the paper-26.3 jar lists exactly
            // these four methods; CraftItem's Bukkit setter delegates to
            // setPickUpDelay, so the net covers the whole API surface) trips
            // CeHooks.probePickupDelayWrite — the belt lets the i0-a2 row
            // refresh skip the per-item field read. A REFUSAL here must NOT
            // kill the tick guard (the belt is optional): disarm the Java
            // gate via pdDirtyScheme(0) and keep weaving — the row refresh
            // returns to the exact unconditional read.
            let mut belt_bytes = pre3;
            let mut belt_ok = true;
            for (mname, mdesc) in [
                ("setDefaultPickUpDelay", "()V"),
                ("setNoPickUpDelay", "()V"),
                ("setNeverPickUp", "()V"),
                ("setPickUpDelay", "(I)V"),
            ] {
                match patch::insert_static_call_at_start(
                    belt_bytes.clone(),
                    mname,
                    mdesc,
                    HOOKS_CLASS,
                    "probePickupDelayWrite",
                    "(Lnet/minecraft/world/entity/item/ItemEntity;)V",
                    &[(0, b'L')],
                ) {
                    Ok(b) => belt_bytes = b,
                    Err(e) => {
                        belt_ok = false;
                        PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
                        cplug_sdk::log::info(&format!(
                            "[c-entities] ItemEntity.{mname} probe refused: {e} — pd belt disarmed"
                        ));
                        break;
                    }
                }
            }
            if !belt_ok {
                set_java_int("pdDirtyScheme", 0);
            }
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] patched ItemEntity.tick guard + hurt/setItem/pickupDelay probes",
            );
            Some(belt_bytes)
        }
        _ => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info("[c-entities] FAILED to patch ItemEntity.tick — vanilla kept");
            None
        }
    }
}

/// L186 AP-FD mirror: the CraftEntity.setFallDistance prefix probe — the
/// Bukkit API's only fallDistance writer (it putfields the Entity field
/// directly, f2d-widened). The probe invalidates the dense slot mirror so
/// the next apply re-reads the real field. A weave refusal disarms the
/// mirror via fdMirrorScheme(0) — the apply returns to the exact field
/// read; a missed invalidation can never skip a needed write.
fn patch_craft_entity(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_craft_entity_inner(bytes))
        .ok()
        .flatten()
}

fn patch_craft_entity_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        let mut st = STASH.lock().ok()?;
        st.entry(CRAFT_ENTITY_CLASS)
            .or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED.lock().ok()?.get(CRAFT_ENTITY_CLASS).cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            match craft_entity_fd_probe(b.clone()) {
                Ok(b2) => Some(craft_entity_sv_probe(b2)),
                Err(e) => {
                    PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
                    set_java_int("fdMirrorScheme", 0);
                    cplug_sdk::log::info(&format!(
                        "[c-entities] CraftEntity.setFallDistance probe refused: {e} — fd mirror disarmed"
                    ));
                    // B23/T1: the sv probe rides the SAME bytes — disarm it
                    // too when the fd weave refused (the census must stay
                    // complete or the reads fall back).
                    sv_disarm();
                    Some(b)
                }
            }
        }
        _ => None,
    }
}

fn craft_entity_fd_probe(b: Vec<u8>) -> Result<Vec<u8>, String> {
    patch::insert_static_call_at_start(
        b,
        "setFallDistance",
        "(F)V",
        HOOKS_CLASS,
        "probeFallDistWrite",
        "(Lorg/bukkit/craftbukkit/entity/CraftEntity;)V",
        &[(0, b'L')],
    )
}

/// B23/T1: the CraftEntity.setVelocity census probe — the Bukkit API writes
/// the HANDLE's syncVelocity directly (the whole-jar putfield audit: the
/// putfield target is this.entity). SOFT: a refusal disarms the word table
/// and keeps the fd probe bytes.
fn craft_entity_sv_probe(b: Vec<u8>) -> Vec<u8> {
    match patch::insert_static_call_at_start(
        b.clone(),
        "setVelocity",
        "(Lorg/bukkit/util/Vector;)V",
        HOOKS_CLASS,
        "probeSyncVelWriteCraft",
        "(Lorg/bukkit/craftbukkit/entity/CraftEntity;)V",
        &[(0, b'L')],
    ) {
        Ok(b2) => b2,
        Err(e) => {
            sv_disarm();
            cplug_sdk::log::info(&format!(
                "[c-entities] CraftEntity.setVelocity sv probe refused: {e} — word table disarmed"
            ));
            b
        }
    }
}

/// Deferred weave: the CraftEntity class loads with the FIRST entity wrap
/// (usually BEFORE the arm) — the boot hook stashed the bytes; precompute
/// the probe from the stash and let the verifier retransform afterwards.
fn precompute_craft_entity(loader: jni::jobject) {
    let Some(bytes) = STASH
        .lock()
        .ok()
        .and_then(|mut s| s.remove(CRAFT_ENTITY_CLASS))
    else {
        cplug_sdk::log::info(
            "[c-entities] CraftEntity bytes not seen at boot — fd mirror disarmed",
        );
        let _ = set_java_int("fdMirrorScheme", 0);
        // B23/T1: a post-arm CraftEntity load would leave setVelocity bare —
        // disarm the word table with the fd mirror (the reads fall back).
        sv_disarm();
        return;
    };
    let patched = cplug_sdk::jni_util::with_attached(|env| {
        craft_entity_fd_probe(bytes)
    });
    let patched = match patched {
        Some(Ok(b)) if !b.is_empty() => Some(b),
        _ => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            let _ = set_java_int("fdMirrorScheme", 0);
            cplug_sdk::log::info(
                "[c-entities] CraftEntity probe precompute refused — fd mirror disarmed",
            );
            None
        }
    };
    match patched {
        Some(b) => {
            let b = craft_entity_sv_probe(b);
            if let Ok(mut pc) = PRECOMPUTED.lock() {
                pc.insert(CRAFT_ENTITY_CLASS, b);
            }
            cplug_sdk::log::info(
                "[c-entities] precomputed CraftEntity.setFallDistance + setVelocity probes",
            );
        }
        None => {
            // the sv census rides the same weave — disarm it with the fd one
            sv_disarm();
        }
    }
    let _ = loader;
}

// ---------------------------------------------------------------------------
// B23/T1 — the syncVelocity writer-census probes (the lazy classes + the
// CraftPlayer wrapper). The spec table carries the javap-verified method
// shapes: the putfield receiver per site (the slot index into the method's
// locals — instance methods hold the receiver at 0, static methods start
// their locals at the first argument).
// ---------------------------------------------------------------------------

struct SvProbe {
    class: &'static str,
    method: &'static str,
    desc: &'static str,
    probe: &'static str,
    probe_desc: &'static str,
    args: &'static [(u16, u8)],
}

static SV_PROBES_LAZY: [SvProbe; 4] = [
    // PrimedTnt.tick: `aload_0; iconst_1; putfield syncVelocity` (the
    // explosion knockback writes the TNT itself).
    SvProbe {
        class: PRIMED_TNT_CLASS,
        method: "tick",
        desc: "()V",
        probe: "probeSyncVelWrite",
        probe_desc: "(Lnet/minecraft/world/entity/Entity;)V",
        args: &[(0, b'L')],
    },
    // Ravager.blockedByItem (instance): the blocked entity is the FIRST
    // argument (slot 1; the receiver is slot 0) — `aload_1; iconst_1;
    // putfield LivingEntity.syncVelocity`.
    SvProbe {
        class: RAVAGER_CLASS,
        method: "blockedByItem",
        desc: "(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/damagesource/DamageSource;FZ)V",
        probe: "probeSyncVelWrite",
        probe_desc: "(Lnet/minecraft/world/entity/Entity;)V",
        args: &[(1, b'L')],
    },
    // HoglinBase.throwTarget (STATIC): the shove lands on the second
    // argument (slot 1); both are probed conservatively (a false-positive
    // bit costs one exact field read, never a missed one).
    SvProbe {
        class: HOGLIN_BASE_CLASS,
        method: "throwTarget",
        desc: "(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/LivingEntity;)V",
        probe: "probeSyncVelWrite2",
        probe_desc: "(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V",
        args: &[(0, b'L'), (1, b'L')],
    },
    // ApplyEntityImpulse.apply (instance): the wind-burst impulse target is
    // the Entity argument at slot 4 (`aload 4; ...; putfield`, both sites).
    SvProbe {
        class: APPLY_IMPULSE_CLASS,
        method: "apply",
        desc: "(Lnet/minecraft/server/level/ServerLevel;ILnet/minecraft/world/item/enchantment/EnchantedItemInUse;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/Vec3;)V",
        probe: "probeSyncVelWrite",
        probe_desc: "(Lnet/minecraft/world/entity/Entity;)V",
        args: &[(4, b'L')],
    },
];

fn sv_census_wanted() -> bool {
    std::env::var("CE_SV_WORD").map(|v| v != "0").unwrap_or(true)
}

fn sv_disarm() {
    SV_DISARMED.store(true, Ordering::Release);
    set_java_int("svWordScheme", 0);
}

// B27 — the SIT_N belt-mirror probes. The census (scripts/sit_census.py:
// the raw-byte scan of every class in the mojang-mapped 26.3 jar) proved
// the ONLY size mutators of the fill-stamped ArrayList live on
// SteppedInterpolationTracker: List.add @ addStep+23 and List.clear @
// clear+4. The prefix probes poison the row's SITAL+SITN stamp — the Java
// per-tick mirror read is sound exactly while these probes own the class.
// License chain: BOTH weaves must land (any refusal re-zeroes
// sitMirrorScheme — the Java stamps never ride, fail-closed to the exact
// B24 live-read shape). Kill switch CE_SIT_MIRROR=0 (the Java-side
// -Dcentities.sitMirror=false door is checked by setSitMirrorScheme).
fn sit_mirror_wanted() -> bool {
    std::env::var("CE_SIT_MIRROR").map(|v| v != "0").unwrap_or(true)
}

/// b116: the SIT-TICKS MIRROR weave gate — opt-in (the b115/b111
/// consultable precedent): CE_SITM=1 arms; unset/0 = the exact pre-b116
/// shape (no third weave, the Java arm sites never pass the scheme gate).
fn sit_ticks_wanted() -> bool {
    std::env::var("CE_SITM").map(|v| v == "1").unwrap_or(false)
}

/// B28 kill switch: CE_NM_MIRROR=0 never weaves the setPosRaw probe (the
/// Java-side -Dcentities.nmPosMirror=false door is checked by
/// nmPosMirrorScheme). Fail-closed: no weave -> no raise -> scheme 0 -> the
/// exact pre-B28 three-load compare shape.
fn nm_mirror_wanted() -> bool {
    std::env::var("CE_NM_MIRROR").map(|v| v != "0").unwrap_or(true)
}

fn patch_sit_tracker(bytes: &[u8]) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_sit_tracker_inner(bytes))
        .ok()
        .flatten()
}

fn patch_sit_tracker_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !sit_mirror_wanted() {
        SIT_DECLINED.store(true, Ordering::Release);
        set_java_int("sitMirrorScheme", 0);
        return None;
    }
    if !BRIDGE_READY.load(Ordering::Acquire) {
        // Pre-arm load: stash (the arm's retransform pass re-fires this
        // hook with BRIDGE_READY up — the same discipline as the sv
        // census classes).
        let mut st = STASH.lock().ok()?;
        st.entry(SIT_TRACKER_CLASS)
            .or_insert_with(|| bytes.to_vec());
        return None;
    }
    // addStep is PRIVATE with exactly two in-class callers (updateTracking
    // L66, getPositionPath L0) — the concrete-method prefix covers every
    // List.add in the jar. Slot 0 = the receiver (the tracker).
    let b1 = match patch::insert_static_call_at_start(
        bytes.to_vec(),
        "addStep",
        "(Lnet/minecraft/world/phys/Vec3;)V",
        HOOKS_CLASS,
        "probeSitAdd",
        "(Ljava/lang/Object;)V",
        &[(0, b'L')],
    ) {
        Ok(x) => x,
        Err(e) => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(&format!(
                "[c-entities] SteppedInterpolationTracker.addStep probe refused: {e} — SIT_N mirror disarmed"
            ));
            SIT_DECLINED.store(true, Ordering::Release);
            set_java_int("sitMirrorScheme", 0);
            return None;
        }
    };
    let b2 = match patch::insert_static_call_at_start(
        b1,
        "clear",
        "()V",
        HOOKS_CLASS,
        "probeSitClear",
        "(Ljava/lang/Object;)V",
        &[(0, b'L')],
    ) {
        Ok(x) => x,
        Err(e) => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(&format!(
                "[c-entities] SteppedInterpolationTracker.clear probe refused: {e} — SIT_N mirror disarmed"
            ));
            SIT_DECLINED.store(true, Ordering::Release);
            set_java_int("sitMirrorScheme", 0);
            return None;
        }
    };
    // b116: the THIRD probe on the same class — updateTracking (the decline
    // paths' vanilla body: sendChanges bc 287 reaches it through the
    // InterpolationTracker interface, the concrete-method prefix covers the
    // dispatch). The probe flushes the sit-ticks mirror BEFORE the vanilla
    // ticks++ RMW (the b116 javap census license). Opt-in (CE_SITM=1); a
    // refusal keeps the B27 pair woven and the mirror never arms (the
    // scheme raise is gated on SITM_WOVEN — fail-closed). The B27 flag
    // chain below runs for BOTH outcomes (the early return would have
    // skipped it — the sitmReady gate needs SIT_MIRROR_SCHEME raised).
    let mut b2 = b2;
    let mut sitm_wove = false;
    if sit_ticks_wanted() {
        match patch::insert_static_call_at_start(
            b2.clone(),
            "updateTracking",
            "(Lnet/minecraft/world/phys/Vec3;)V",
            HOOKS_CLASS,
            "probeSitUpdate",
            "(Ljava/lang/Object;)V",
            &[(0, b'L')],
        ) {
            Ok(b3) => {
                PATCHES_OK.fetch_add(1, Ordering::AcqRel);
                b2 = b3;
                sitm_wove = true;
            }
            Err(e) => {
                PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
                cplug_sdk::log::info(&format!(
                    "[c-entities] updateTracking probe refused: {e} — b116 sit-ticks mirror disarmed (the B27 pair stays woven)"
                ));
                SITM_DECLINED.store(true, Ordering::Release);
            }
        }
    }
    PATCHES_OK.fetch_add(1, Ordering::AcqRel);
    SIT_WOVEN.store(true, Ordering::Release);
    if sitm_wove {
        SITM_WOVEN.store(true, Ordering::Release);
    }
    // NOTE: NO set_java_int here — the in-callback JNI static call fails
    // silently (the parity-mobs-on leg of the 2026-11-27 sweep proved it:
    // the weave log landed, the diag kept scheme=0). The VERIFIER raises
    // sitMirrorScheme=1 on its next 2s pass (B27 raise block) — until then
    // the fills keep the exact pre-B27 shape (fail-closed by default). The
    // b116 sitTicksScheme raise rides the same verifier discipline.
    cplug_sdk::log::info(
        "[c-entities] B27 SIT_N probes woven (addStep+clear) — belt mirror licensed (scheme raise rides the verifier)",
    );
    if sitm_wove {
        cplug_sdk::log::info(
            "[c-entities] b116 updateTracking probe woven — sit-ticks mirror licensed (the scheme raise rides the verifier)",
        );
    }
    Some(b2)
}

/// The census probe weave for one spec. Pre-arm loads stash (the arm's
/// precompute + retransform applies); post-arm loads weave inline (the
/// probe surgery is pure byte work — no class queries inside the hook).
fn patch_sv_probe(bytes: &[u8], spec: &SvProbe) -> Option<Vec<u8>> {
    std::panic::catch_unwind(|| patch_sv_probe_inner(bytes, spec))
        .ok()
        .flatten()
}

fn patch_sv_probe_inner(bytes: &[u8], spec: &SvProbe) -> Option<Vec<u8>> {
    if !sv_census_wanted() {
        return None;
    }
    if !BRIDGE_READY.load(Ordering::Acquire) {
        let mut st = STASH.lock().ok()?;
        st.entry(spec.class).or_insert_with(|| bytes.to_vec());
        return None;
    }
    let pre = PRECOMPUTED.lock().ok()?.get(spec.class).cloned();
    if let Some(b) = pre {
        if !b.is_empty() {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            return Some(b);
        }
    }
    match patch::insert_static_call_at_start(
        bytes.to_vec(),
        spec.method,
        spec.desc,
        HOOKS_CLASS,
        spec.probe,
        spec.probe_desc,
        spec.args,
    ) {
        Ok(b) => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(&format!(
                "[c-entities] patched {} {} sv census probe",
                spec.class.replace('/', "."),
                spec.method
            ));
            Some(b)
        }
        Err(e) => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(&format!(
                "[c-entities] {} {} sv census probe refused: {e} — word table disarmed",
                spec.class.replace('/', "."),
                spec.method
            ));
            sv_disarm();
            None
        }
    }
}

/// CraftPlayer.knockback(DDD) — the Bukkit API's second handle-flag writer.
/// b75: the same load event now also carries THE CANSEE MIRROR — the
/// stash-or-serve contract (the BasicEntityList shape): at the boot load
/// the knockback probe applies inline (no env inside the callback) and the
/// PROBED bytes are stashed for the canSee precompute (the precompute
/// weaves canSee ON TOP of the probed bytes — the knockback probe must
/// survive the retransform); at the arm-time retransform / a post-arm load
/// the PRECOMPUTED bytes serve.
fn patch_craft_player(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        // Boot load: the knockback sv-probe inline + the stash for canSee.
        let spec = SvProbe {
            class: CRAFT_PLAYER_CLASS,
            method: "knockback",
            desc: "(DDD)V",
            probe: "probeSyncVelWriteCraft",
            probe_desc: "(Lorg/bukkit/craftbukkit/entity/CraftEntity;)V",
            args: &[(0, b'L')],
        };
        let probed = patch_sv_probe(bytes, &spec);
        if let Ok(mut st) = STASH.lock() {
            match probed {
                Some(ref p) => {
                    st.entry(CRAFT_PLAYER_CLASS)
                        .or_insert_with(|| p.clone());
                }
                None => {
                    st.entry(CRAFT_PLAYER_CLASS)
                        .or_insert_with(|| bytes.to_vec());
                }
            }
        }
        return probed;
    }
    // Retransform serve: the arm precomputed the canSee weave (or the
    // refusal keeps the knockback-probed vanilla shape).
    let pre = PRECOMPUTED.lock().ok()?.get(CRAFT_PLAYER_CLASS).cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            if !CS_WOVEN.swap(true, Ordering::AcqRel) {
                cplug_sdk::log::info(
                    "[c-entities] patched CraftPlayer.canSee (the csm mirror)",
                );
            }
            Some(b)
        }
        _ => None,
    }
}

/// b75: the canSee precompute — weaves the cansee_spec ReplaceBody onto the
/// knockback-probed CraftPlayer bytes stashed by the boot byte hook. A
/// refusal keeps vanilla canSee (the stashed probed bytes still serve —
/// the knockback probe survives either way).
fn precompute_craft_cansee(loader: jni::jobject) {
    fn has_ascii(hay: &[u8], needle: &[u8]) -> bool {
        hay.windows(needle.len()).any(|w| w == needle)
    }
    let Some(bytes) = STASH
        .lock()
        .ok()
        .and_then(|mut s| s.remove(CRAFT_PLAYER_CLASS))
    else {
        cplug_sdk::log::info(
            "[c-entities] cansee precompute: CraftPlayer bytes not stashed — the late-load/verifier owns it",
        );
        return;
    };
    let res = cplug_sdk::jni_util::with_attached(|env| {
        cplug_sdk::asm::replace_body(env, loader, &bytes, &cansee_spec())
    });
    match res {
        Some(Some(b)) if !b.is_empty() => {
            let woven = has_ascii(&b, b"canSee$");
            if PRECOMPUTED.lock().map(|mut pc| pc.insert(CRAFT_PLAYER_CLASS, b)).is_ok() {
                if woven {
                    cplug_sdk::log::info(
                        "[c-entities] precomputed CraftPlayer.canSee bridge (the csm mirror)",
                    );
                } else {
                    cplug_sdk::log::info(
                        "[c-entities] canSee precompute landed passthrough — vanilla kept",
                    );
                }
            }
        }
        _ => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] canSee replace refused — vanilla canSee kept (the knockback probe kept)",
            );
            if PRECOMPUTED.lock().map(|mut pc| pc.insert(CRAFT_PLAYER_CLASS, bytes)).is_ok() {
            }
        }
    }
}

/// b76: the flushStep byte hook — the collector loads with the first Entity
/// construction (pre-arm on every bench boot: the world spawn precedes the
/// kernel-ready arm). Boot load: the vanilla bytes stash (the collector has
/// no other weave — no probe to inline). Retransform/late-load serve: the
/// arm precomputed the flush weave (or the refusal keeps vanilla — the
/// verifier block owns a post-arm first load either way).
fn patch_step_collector(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        if let Ok(mut st) = STASH.lock() {
            st.entry(STEP_COLLECTOR_CLASS)
                .or_insert_with(|| bytes.to_vec());
        }
        return None;
    }
    let pre = PRECOMPUTED.lock().ok()?.get(STEP_COLLECTOR_CLASS).cloned();
    match pre {
        Some(b) if !b.is_empty() => {
            if !FL_WOVEN.swap(true, Ordering::AcqRel) {
                cplug_sdk::log::info(
                    "[c-entities] patched StepBasedCollector.flushStep (the flm mirror)",
                );
            }
            Some(b)
        }
        _ => None,
    }
}

/// b76: the flush precompute — weaves the flush_spec ReplaceBody onto the
/// vanilla collector bytes stashed by the boot byte hook. A refusal keeps
/// vanilla flushStep (the stashed bytes still serve — vanilla forever).
fn precompute_flush(loader: jni::jobject) {
    fn has_ascii(hay: &[u8], needle: &[u8]) -> bool {
        hay.windows(needle.len()).any(|w| w == needle)
    }
    let Some(bytes) = STASH
        .lock()
        .ok()
        .and_then(|mut s| s.remove(STEP_COLLECTOR_CLASS))
    else {
        cplug_sdk::log::info(
            "[c-entities] flush precompute: collector bytes not stashed — the late-load/verifier owns it",
        );
        return;
    };
    let res = cplug_sdk::jni_util::with_attached(|env| {
        cplug_sdk::asm::replace_body(env, loader, &bytes, &flush_spec())
    });
    match res {
        Some(Some(b)) if !b.is_empty() => {
            let woven = has_ascii(&b, b"flushStep$");
            if PRECOMPUTED.lock().map(|mut pc| pc.insert(STEP_COLLECTOR_CLASS, b)).is_ok() {
                if woven {
                    cplug_sdk::log::info(
                        "[c-entities] precomputed StepBasedCollector.flushStep bridge (the flm mirror)",
                    );
                } else {
                    cplug_sdk::log::info(
                        "[c-entities] flushStep precompute landed passthrough — vanilla kept",
                    );
                }
            }
        }
        _ => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] flushStep replace refused — vanilla flushStep kept",
            );
            if PRECOMPUTED.lock().map(|mut pc| pc.insert(STEP_COLLECTOR_CLASS, bytes)).is_ok() {
            }
        }
    }
}

/// The arm-time precompute for the census classes that loaded pre-arm
/// (ApplyEntityImpulse rides the bootstrap enchant registry). Absent stash
/// = the class never loaded = no writers have run = the hook covers it.
fn precompute_sv_probes(loader: jni::jobject) {
    if !sv_census_wanted() {
        SV_WANTED.store(false, Ordering::Release);
        return;
    }
    SV_WANTED.store(true, Ordering::Release);
    for spec in SV_PROBES_LAZY.iter() {
        let Some(bytes) = STASH
            .lock()
            .ok()
            .and_then(|mut s| s.remove(spec.class))
        else {
            continue; // not loaded yet — the byte hook owns the first load
        };
        let patched = cplug_sdk::jni_util::with_attached(|env| {
            patch::insert_static_call_at_start(
                bytes,
                spec.method,
                spec.desc,
                HOOKS_CLASS,
                spec.probe,
                spec.probe_desc,
                spec.args,
            )
        });
        match patched {
            Some(Ok(b)) if !b.is_empty() => {
                if let Ok(mut pc) = PRECOMPUTED.lock() {
                    pc.insert(spec.class, b);
                }
                cplug_sdk::log::info(&format!(
                    "[c-entities] precomputed {} {} sv census probe",
                    spec.class.replace('/', "."),
                    spec.method
                ));
            }
            _ => {
                PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
                cplug_sdk::log::info(&format!(
                    "[c-entities] {} {} sv census precompute refused — word table disarmed",
                    spec.class.replace('/', "."),
                    spec.method
                ));
                sv_disarm();
            }
        }
    }
    let _ = loader;
}

/// L2a wake probes: EVERY gameplay block write funnels through
/// Level.setBlock(pos, state, flags[, recursion]) — Paper made it concrete on
/// Level (javap-verified; ServerLevel does not declare it). Resting items are
/// woken via CeHooks.probeWake so their next tick runs full vanilla physics.
/// A probe failure here MUST disable arming entirely (silent wake loss would
/// make resting items stale — the arm gate counts this class).
fn patch_level_setblock_wakes(bytes: Vec<u8>) -> Result<Vec<u8>, String> {
    const WAKE_DESC: &str = "(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)V";
    // 26.3 RETARGET: Level.setBlock is now the 4-arg overload
    // (pos, state, flags, recursion) — the 3-arg overload was REMOVED by
    // Mojang (javap-verified on the shipped 26.3-218 jar; on 1.21.8 both
    // existed and both were probed). At least ONE probe must land or arming
    // is refused (silent wake loss would make resting items stale — the arm
    // gate counts this class). "not found" on one overload is therefore
    // tolerated as long as the other landed; any structural failure aborts.
    let mut out = bytes;
    let mut landed = false;
    for desc in [
        "(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;II)Z",
        "(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I)Z",
    ] {
        match patch::insert_static_call_at_start(
            out.clone(),
            "setBlock",
            desc,
            HOOKS_CLASS,
            "probeWake",
            WAKE_DESC,
            &[(0, b'L'), (1, b'L')],
        ) {
            Ok(next) => {
                out = next;
                landed = true;
            }
            Err(e) => {
                if !e.contains("not found") {
                    return Err(e);
                }
            }
        }
    }
    if !landed {
        return Err("setBlock: no overload found (probe refused)".to_string());
    }
    Ok(out)
}

fn patch_entity_inner(bytes: &[u8]) -> Option<Vec<u8>> {
    if !BRIDGE_READY.load(Ordering::Acquire) {
        return None;
    }
    // stash the originals for the precompute (frozen gate + probes chained);
    // idempotent — JVMTI hands the hook the ORIGINAL bytes on every pass
    if let Ok(mut st) = STASH.lock() {
        st.entry(ENTITY_CLASS).or_insert_with(|| bytes.to_vec());
    }
    // Post-arm retransform pass: serve the precomputed rewrite when present.
    if let Some(pre) = PRECOMPUTED
        .lock()
        .ok()
        .and_then(|pc| pc.get(ENTITY_CLASS).cloned())
    {
        if !pre.is_empty() {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info(
                "[c-entities] patched Entity (probes + setTicksFrozen gate, precomputed)",
            );
            return Some(pre);
        }
    }
    // First post-arm define (frozen gate still pending — the verifier will
    // complete it): apply the probes inline exactly like the old path.
    match entity_probes(bytes.to_vec()) {
        Ok(b) => {
            PATCHES_OK.fetch_add(1, Ordering::AcqRel);
            cplug_sdk::log::info("[c-entities] patched Entity box probe + wake-on-impulse");
            Some(b)
        }
        Err(e) => {
            PATCHES_FAIL.fetch_add(1, Ordering::AcqRel);
            // B23/T1: the refused chain never wove the markHurt census probe.
            sv_disarm();
            cplug_sdk::log::info(&format!("[c-entities] Entity probe refused: {e} — word table disarmed"));
            None
        }
    }
}

/// The Entity probe prefixes (box + impulse), factored out so the frozen-gate
/// precompute can chain them onto the replace_body output.
fn entity_probes(bytes: Vec<u8>) -> Result<Vec<u8>, String> {
    // setBoundingBox is the SINGLE box-change choke point in 1.21.8
    // (setPos(DDD) -> setPosRaw(DDD,Z) -> makeBoundingBox -> setBoundingBox,
    // javap-verified on the shipped jar). One probe covers every move with
    // the EXACT new box — no separate setPos probe, half the JNI traffic.
    let boxed = patch::insert_static_call_at_start(
        bytes,
        "setBoundingBox",
        "(Lnet/minecraft/world/phys/AABB;)V",
        HOOKS_CLASS,
        "probeBox",
        "(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;)V",
        &[(0, b'L'), (1, b'L')],
    )?;

    // L3.2 wake-on-impulse: a RESTING item's tick is skipped, so ANY external
    // velocity change (a zombie/boat pushing it, knockback, plugin velocity)
    // would never surface — the item would stay put while vanilla slides it
    // away, and pushers re-query it every tick (measured on CI spread/mixed:
    // pushed-resting items densified their piles, 2.27x AABB.intersects CPU
    // across the 19M push queries, +32..70% p50). setDeltaMovement is the
    // complete choke point for velocity writes (Entity.push(*) lands here;
    // both overloads write the field directly). Waking a NON-resting entity
    // is a no-op (one array read + branch, ~3ns — the common case for every
    // mob/stacked item), so the probe is free outside the rest guard.
    // L42: the Vec3 overload's probe is VALUE-CARRYING — the 26.3 body
    // assigns the argument, so the probe batches the post-write field value
    // (the old field-read capture batched the PRE-write value and left the
    // push mirror's delta permanently stale — the first-move divergence).
    // The DDD overload DELEGATES to the Vec3 one, so its probe stays
    // wake-only: the inner value event lands after it and wins the drain.
    let d1 = patch::insert_static_call_at_start(
        boxed,
        "setDeltaMovement",
        "(Lnet/minecraft/world/phys/Vec3;)V",
        HOOKS_CLASS,
        "probeDelta",
        "(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/Vec3;)V",
        &[(0, b'L'), (1, b'L')],
    )?;
    patch::insert_static_call_at_start(
        d1,
        "setDeltaMovement",
        "(DDD)V",
        HOOKS_CLASS,
        "probeDelta",
        "(Lnet/minecraft/world/entity/Entity;)V",
        &[(0, b'L')],
    )
    // B23/T1: the markHurt prefix — Entity.markHurt is the BASE hurt-flag
    // writer of the syncVelocity census (`iconst_1; putfield syncVelocity`,
    // javap bc 0-5). SOFT probe: a refusal disarms the word table
    // (svWordScheme=0) and keeps the bytes WITHOUT the markHurt weave —
    // the box/delta probes above stay load-bearing exactly as before.
    .and_then(|d2| {
        match patch::insert_static_call_at_start(
            d2.clone(),
            "markHurt",
            "()V",
            HOOKS_CLASS,
            "probeSyncVelWrite",
            "(Lnet/minecraft/world/entity/Entity;)V",
            &[(0, b'L')],
        ) {
            Ok(b) => Ok(b),
            Err(e) => {
                sv_disarm();
                cplug_sdk::log::info(&format!(
                    "[c-entities] Entity.markHurt sv probe refused: {e} — word table disarmed, box/delta probes kept"
                ));
                Ok(d2)
            }
        }
    })
    // B28: the setPosRaw prefix — the census's ONLY non-constructor
    // position writer (pos_census.py: one Entity.position fieldref entry in
    // the whole jar, the javap putfield sites are the constructor + this
    // method; the 3-arg overload forwards here). SOFT probe: a refusal
    // re-zeroes nmPosMirrorScheme and keeps the bytes WITHOUT the weave —
    // the box/delta/markHurt probes stay load-bearing exactly as before.
    // The probe poisons the belt stamp row on EVERY position write; the
    // applier's own setPos restamps right after the call (the mover
    // self-heals), the parked population never probes at all.
    .and_then(|d3| {
        if !nm_mirror_wanted() {
            set_java_int("nmPosMirrorScheme", 0);
            cplug_sdk::log::info(
                "[c-entities] B28 setPosRaw probe disabled (CE_NM_MIRROR=0) — compare shape kept",
            );
            return Ok(d3);
        }
        match patch::insert_static_call_at_start(
            d3.clone(),
            "setPosRaw",
            "(DDDZ)V",
            HOOKS_CLASS,
            "probePosMutate",
            "(Lnet/minecraft/world/entity/Entity;)V",
            &[(0, b'L')],
        ) {
            Ok(b) => {
                NM_WOVEN.store(true, Ordering::Release);
                cplug_sdk::log::info(
                    "[c-entities] B28 setPosRaw probe woven — position mirror licensed (scheme raise rides the verifier)",
                );
                Ok(b)
            }
            Err(e) => {
                set_java_int("nmPosMirrorScheme", 0);
                cplug_sdk::log::info(&format!(
                    "[c-entities] Entity.setPosRaw pos-mirror probe refused: {e} — compare shape kept"
                ));
                Ok(d3)
            }
        }
    })
}

// ---------------------------------------------------------------------------
// natives — all AABB doubles arrive as arguments (no JNI field reads).
// Iteration 2b: queries write into a caller-provided buffer (no per-query
// jlongArray alloc); probe changes arrive as ONE packed batch per flush.
// ---------------------------------------------------------------------------

thread_local! {
    /// Scratch for query results (native side); reused across calls.
    static QSCRATCH: std::cell::RefCell<Vec<jni::jlong>> = const { std::cell::RefCell::new(Vec::new()) };
    /// Batch-array read buffers (grow-only, one JNI region copy per apply).
    static BIDBUF: std::cell::RefCell<Vec<jni::jlong>> = const { std::cell::RefCell::new(Vec::new()) };
    static BBOXBUF: std::cell::RefCell<Vec<f64>> = const { std::cell::RefCell::new(Vec::new()) };
}

/// Shared core of n_query / n_query2 (doc 21): applies the direct queue and
/// the caller's pending probe batch under ONE lock acquisition, publishes
/// dirty rows, runs the exact query into `out`. Returns false when the index
/// lock is unavailable (caller maps that to its own not-ready contract).
///
/// SAFETY: `e` must be a live env on the calling thread; batch arrays are
/// read via JNI region ops inside the lock.
unsafe fn locked_flush_query(
    e: &JniEnv,
    world: i32,
    x0: f64,
    y0: f64,
    z0: f64,
    x1: f64,
    y1: f64,
    z1: f64,
    bn: usize,
    batch_ids: jni::jlongArray,
    batch_boxes: jni::jdoubleArray,
    out: &mut Vec<i64>,
) -> bool { let _site_guard = centities_core::SiteGuard::enter(8); 
    let mut g = match INDEX.lock() {
        Ok(g) => g,
        Err(_) => return false,
    };
    let st = g.get_or_insert_with(new_state);
    // L113 PHANTOM GUARD: the CI baseline legs (Nov 12) died with the
    // module-side native heap climbing to ~12GB against a stable vanilla
    // leg — the local leak probe attributed the growth to the index state
    // inside locked_flush_query (live allocations retained across ticks,
    // none of the per-call temporaries). The honest containment: when the
    // index population explodes past any legitimate bench/production
    // census (the probe stream cannot create entities — it mirrors Java
    // adds/removes — so a population burst is a phantom burst: garbage
    // entries upserted from a corrupted batch), DROP the index and force
    // the mirror until the probe stream repopulates it. The query fns
    // return -1 ("not ready") while REBUILD_UNTIL holds, which the Java
    // gate already treats as the safe vanilla path (mNotReady). Parity is
    // never violated: vanilla answers everything during the rebuild.
    {
        let stt = st.idx.stats();
        let now_ms = std::time::SystemTime::now()
            .duration_since(std::time::UNIX_EPOCH)
            .map(|d| d.as_millis() as i64)
            .unwrap_or(0);
        if now_ms < REBUILD_UNTIL_MS.load(Ordering::Acquire) {
            // still rebuilding — skip the apply/publish work entirely
            return false;
        }
        IDX_ENTITIES.store(stt.entities as u64, Ordering::Relaxed);
        IDX_CELLS.store(stt.cells as u64, Ordering::Relaxed);
        if stt.entities > ENTITY_CAP
            || stt.cells > CELL_CAP
            || stt.idmap_cap > IDMAP_CAP
            || centities_core::ALLOC_LIVE.load(Ordering::Relaxed) > ALLOC_LIVE_CAP
        {
            cplug_sdk::log::info(&format!(
                "[c-entities] L113 guard: entities={} cells={} idmapCap={} allocLive={} — state cleared, mirror until repopulated",
                stt.entities,
                stt.cells,
                stt.idmap_cap,
                centities_core::ALLOC_LIVE.load(Ordering::Relaxed)
            ));
            st.idx.clear();
            st.push.clear();
            REBUILD_UNTIL_MS.store(
                now_ms + 10_000,
                Ordering::Release,
            );
            return false;
        }
    }
    {
        let _ss = centities_core::SiteGuard::enter(15);
        drain_direct(st);
    }
    if bn > 0 {
        let _ss = centities_core::SiteGuard::enter(16);
        BIDBUF.with(|b| {
            let mut b = b.borrow_mut();
            b.clear();
            b.resize(bn * 4, 0);
            e.get_long_array_region(batch_ids, 0, (bn * 4) as i32, &mut b);
            BBOXBUF.with(|bx| {
                let mut bx = bx.borrow_mut();
                bx.clear();
                bx.resize(bn * 11, 0.0);
                jni_get_double_array_region(e, batch_boxes, 0, (bn * 11) as i32, &mut bx);
                // b68 packed strides: b[i*4+0] = the id long, +1 = pf:vid
                // (the push state — not used by the index apply), +2 =
                // (sy << 32) | (seq & 0xFFFFFFFF); bx[i*11..i*11+6] = the
                // box. Unpack matches the b67 per-field semantics exactly:
                // sy = high 32 bits as i32, seq = low 32 bits as i32 (then
                // sign-extended to i64 — the b67 `seqb[i] as i64` shape).
                for i in 0..bn {
                    let l = b[i * 4];
                    if l < 0 {
                        let ev = st.idx.remove(l & 0xFFFF_FFFF);
                        st.note_remove(ev);
                    } else {
                        // L114 ENTRY SANITIZER: the CI legs fed the index
                        // garbage entries (a 70x70x70 box 30 blocks below
                        // the flat world's bedrock, inverted min/max pairs
                        // — no vanilla entity box looks like that). One
                        // garbage entry with half-span > MAX_HALF_SPAN
                        // lands in the oversize list, never matches a
                        // removal id, and EVERY later query pushes its
                        // intersections into out — the QSCRATCH grow-to-2GB
                        // family, the idmap 2^25 table, the 12GB CI death.
                        // Vanilla boxes are finite, min<=max, and (for any
                        // mob/item/stand) <= 64 blocks per axis; everything
                        // else is dropped with a counter.
                        let o = i * 11;
                        let x0 = bx[o];
                        let y0 = bx[o + 1];
                        let z0 = bx[o + 2];
                        let x1 = bx[o + 3];
                        let y1 = bx[o + 4];
                        let z1 = bx[o + 5];
                        let sane = x0.is_finite()
                            && y0.is_finite()
                            && z0.is_finite()
                            && x1.is_finite()
                            && y1.is_finite()
                            && z1.is_finite()
                            && x1 >= x0
                            && y1 >= y0
                            && z1 >= z0
                            && (x1 - x0) <= 64.0
                            && (y1 - y0) <= 64.0
                            && (z1 - z0) <= 64.0;
                        if !sane {
                            BAD_BATCH.fetch_add(1, Ordering::Relaxed);
                            continue;
                        }
                        let pk = b[i * 4 + 2];
                        let sy = (pk >> 32) as i32;
                        let seq = pk as i32;
                        let ev = st.idx.upsert_ord(
                            l & 0xFFFF_FFFF,
                            ((l >> 32) & 0xFFFF) as u16,
                            &centities_core::Aabb::new(x0, y0, z0, x1, y1, z1),
                            sy,
                            seq as i64,
                        );
                        // L119-DIAG: per-id upsert trace (CE_UPT_TRACE=<id>) —
                        // which boxes reach the index and in what order.
                        static UT_ID: std::sync::OnceLock<i64> = std::sync::OnceLock::new();
                        let ut = *UT_ID.get_or_init(|| {
                            std::env::var("CE_UPT_TRACE")
                                .ok()
                                .and_then(|v| v.parse::<i64>().ok())
                                .unwrap_or(-1)
                        });
                        if ut == (l & 0xFFFF_FFFF) {
                            cplug_sdk::log::info(&format!(
                                "[ce] UPT id={} box=({:.4},{:.4},{:.4})..({:.4},{:.4},{:.4}) sy={} seq={} ev={:?}",
                                l & 0xFFFF_FFFF, x0, y0, z0, x1, y1, z1, sy, seq, ev
                            ));
                        }
                        st.note_upsert(ev);
                    }
                }
            });
        });
    }
    {
        let _ss = centities_core::SiteGuard::enter(17);
        publish(e, st);
    }
    {
        let _ss = centities_core::SiteGuard::enter(18);
        centities_core::QUERY_STORM.store(false, Ordering::Relaxed);
        st.idx.query(
            world as u16,
            &centities_core::Aabb::new(x0, y0, z0, x1, y1, z1),
            out,
        );
        if centities_core::QUERY_STORM.load(Ordering::Relaxed) {
            // the candidate stream crossed the sane cap — refuse, the Java
            // gate answers vanilla (n_query returns -1 = "not ready")
            OUT_STORM_REFUSED.fetch_add(1, Ordering::Relaxed);
            return false;
        }
    }
    true
}

/// Returns: n >= 0 — count written into `out`; n > out.len — required
/// capacity (caller regrows and retries); -1 — index not ready.
pub extern "system" fn n_query(
    env: *mut jni::JNIEnv,
    _cls: jni::jclass,
    world: i32,
    x0: f64,
    y0: f64,
    z0: f64,
    x1: f64,
    y1: f64,
    z1: f64,
    out: jni::jlongArray,
    batch_n: i32,
    batch_ids: jni::jlongArray,
    batch_boxes: jni::jdoubleArray,
) -> i32 { let _site_guard = centities_core::SiteGuard::enter(3); 
    // FLUSH-MERGED QUERY (iteration 3): the caller's pending probe batch is
    // applied under the SAME lock acquisition right before the query — one
    // JNI crossing and one lock per query (2b paid a separate flush call).
    // 4b.2a: after the apply, dirty cells' id rows are published into the
    // Java table (same lock, same thread) — Java then serves small queries
    // without ever entering this function.
    let bn = if batch_n > 0 { batch_n as usize } else { 0 };
    let n = unsafe {
        let e = JniEnv::from_raw(env);
        QSCRATCH
            .with(|q| {
                let mut q = q.borrow_mut();
                if locked_flush_query(
                    &e,
                    world,
                    x0,
                    y0,
                    z0,
                    x1,
                    y1,
                    z1,
                    bn,
                    batch_ids,
                    batch_boxes,
                    &mut q,
                ) {
                    Some(q.len() as i32)
                } else {
                    None
                }
            })
            .unwrap_or(-1)
    };
    if n < 0 {
        return -1;
    }
    if n > 0 {
        unsafe {
            let e = JniEnv::from_raw(env);
            let cap = e.get_array_length(out as jni::jarray);
            if cap < n {
                return n; // caller regrows and retries
            }
            QSCRATCH.with(|q| {
                let q = q.borrow();
                // jlong == i64 — write straight from the scratch buffer.
                e.set_long_array_region(out, 0, n, &q[..n as usize]);
            });
        }
    }
    n
}

// ---------------------------------------------------------------------------
// doc 21 — DIRECT OUT BUFFER. The query result ids are written with raw
// pointer stores into a pinned direct ByteBuffer (registered once at arm,
// regrown only when a query outgrows it) — the per-query JNI array ops
// (get_array_length + set_long_array_region) disappear from the hot path.
// A NewGlobalRef keeps the buffer object alive for as long as it is
// registered; re-registration releases the previous one.
// ---------------------------------------------------------------------------

static OUT_ADDR: AtomicU64 = AtomicU64::new(0);
static OUT_CAP: AtomicI64 = AtomicI64::new(0);
static OUT_GREF: AtomicUsize = AtomicUsize::new(0);

pub extern "system" fn n_set_out_buffer(
    env: *mut jni::JNIEnv,
    _cls: jni::jclass,
    buf: jni::jobject,
) -> i32 {
    unsafe {
        let e = JniEnv::from_raw(env);
        let raw = e.raw();
        let vt = *raw;
        // release the previous registration first (if any)
        let prev = OUT_GREF.swap(0, Ordering::AcqRel);
        OUT_ADDR.store(0, Ordering::Release);
        if prev != 0 {
            ((*vt).DeleteGlobalRef)(raw, prev as jni::jobject);
        }
        if buf.is_null() {
            OUT_CAP.store(0, Ordering::Release);
            return 0;
        }
        let addr = ((*vt).GetDirectBufferAddress)(raw, buf);
        if addr.is_null() {
            OUT_CAP.store(0, Ordering::Release);
            return 0;
        }
        let cap_bytes = ((*vt).GetDirectBufferCapacity)(raw, buf);
        if cap_bytes < 8 {
            OUT_CAP.store(0, Ordering::Release);
            return 0;
        }
        let g = ((*vt).NewGlobalRef)(raw, buf);
        if g.is_null() {
            OUT_CAP.store(0, Ordering::Release);
            return 0;
        }
        OUT_GREF.store(g as usize, Ordering::Release);
        OUT_CAP.store(cap_bytes / 8, Ordering::Release);
        OUT_ADDR.store(addr as u64, Ordering::Release); // published LAST
        (cap_bytes / 8).min(i32::MAX as i64) as i32
    }
}

/// queryNative2: identical semantics to n_query, but results land in the
/// registered direct buffer instead of a JNI long array.
/// Returns: n >= 0 — count in the buffer; n <= -2 — required capacity (-n),
/// the batch was already consumed; -1 — not ready / no buffer.
pub extern "system" fn n_query2(
    env: *mut jni::JNIEnv,
    _cls: jni::jclass,
    world: i32,
    x0: f64,
    y0: f64,
    z0: f64,
    x1: f64,
    y1: f64,
    z1: f64,
    batch_n: i32,
    batch_ids: jni::jlongArray,
    batch_boxes: jni::jdoubleArray,
) -> i32 { let _site_guard = centities_core::SiteGuard::enter(4); 
    let bn = if batch_n > 0 { batch_n as usize } else { 0 };
    let n = unsafe {
        let e = JniEnv::from_raw(env);
        QSCRATCH
            .with(|q| {
                let mut q = q.borrow_mut();
                if locked_flush_query(
                    &e,
                    world,
                    x0,
                    y0,
                    z0,
                    x1,
                    y1,
                    z1,
                    bn,
                    batch_ids,
                    batch_boxes,
                    &mut q,
                ) {
                    Some(q.len() as i32)
                } else {
                    None
                }
            })
            .unwrap_or(-1)
    };
    if n < 0 {
        return -1;
    }
    let addr = OUT_ADDR.load(Ordering::Acquire) as *mut i64;
    if addr.is_null() {
        return -1; // buffer vanished — caller falls back to the legacy path
    }
    let cap = OUT_CAP.load(Ordering::Acquire);
    if n as i64 > cap {
        // regrow hint. cap >= 1024 at arm, so n >= 1025 -> -n <= -1025,
        // safely distinct from -1 (not ready).
        return -n;
    }
    if n > 0 {
        unsafe {
            QSCRATCH.with(|q| {
                let q = q.borrow();
                // jlong == i64 — raw stores into the pinned direct buffer.
                std::ptr::copy_nonoverlapping(q.as_ptr(), addr, n as usize);
            });
        }
    }
    n
}

/// jvmti-bindings has no double-array wrapper — call the JNI table directly.
unsafe fn jni_get_double_array_region(
    e: &JniEnv,
    array: jni::jdoubleArray,
    start: i32,
    len: i32,
    buf: &mut [f64],
) {
    let env = e.raw();
    let vtable = *env;
    ((*vtable).GetDoubleArrayRegion)(env, array, start, len, buf.as_mut_ptr());
}

/// Apply one packed batch: entries with bit63 set are removals
/// ([remove:1][world:16][id:32]), the rest are upserts with 6 doubles each.
/// L12: the same call applies the push-state extension (flags/pxz/delta/vid
/// per entry) and the delta-only batch into the push mirror + the
/// pushable-only index.
pub extern "system" fn n_flush(
    env: *mut jni::JNIEnv,
    _cls: jni::jclass,
    n: i32,
    ids: jni::jlongArray,
    boxes: jni::jdoubleArray,
    dbn: i32,
    db_ids: jni::jlongArray,
    db_dv: jni::jdoubleArray,
) {
    if n <= 0 && dbn <= 0 {
        return;
    }
    unsafe {
        let e = JniEnv::from_raw(env);
        let nn = n.max(0) as usize;
        // b68 THE PACKED FLUSH WIRE: 2 region reads into 2 Vecs (the b67
        // shape region-copied 8 arrays into 8 fresh Vecs per drain) — the
        // Java side packs the strides (IDS 4-long / BOX 11-double per
        // entry); the unpack below recovers the exact b67 field values.
        let mut id_buf: Vec<i64> = vec![0; nn * 4];
        let mut box_buf: Vec<f64> = vec![0.0; nn * 11];
        if n > 0 {
            e.get_long_array_region(ids, 0, (nn * 4) as i32, &mut id_buf);
            jni_get_double_array_region(&e, boxes, 0, (nn * 11) as i32, &mut box_buf);
        }
        let mut db_buf: Vec<i64> = vec![0; dbn.max(0) as usize];
        let mut dbdv_buf: Vec<f64> = vec![0.0; dbn.max(0) as usize * 3];
        if dbn > 0 {
            e.get_long_array_region(db_ids, 0, dbn, &mut db_buf);
            jni_get_double_array_region(&e, db_dv, 0, dbn * 3, &mut dbdv_buf);
        }
        let _ = with_state(|st| {
            drain_direct(st);
            for i in 0..nn {
                let l = id_buf[i * 4];
                let id = l & 0xFFFF_FFFF;
                if l < 0 {
                    let ev = st.idx.remove(id);
                    st.note_remove(ev);
                    // the push view drops removals unconditionally (a no-op
                    // for entities that were never pushable)
                    st.push.remove(id as i64);
                    let ev2 = st.pidx.remove(id as i64);
                    let _ = ev2;
                } else {
                    let wid = ((l >> 32) & 0xFFFF) as u16;
                    let o = i * 11;
                    let b = centities_core::Aabb::new(
                        box_buf[o],
                        box_buf[o + 1],
                        box_buf[o + 2],
                        box_buf[o + 3],
                        box_buf[o + 4],
                        box_buf[o + 5],
                    );
                    // b68 packed strides: ids[i*4+1] = (pf << 32) |
                    // (vid & 0xFFFFFFFF), ids[i*4+2] = (sy << 32) |
                    // (seq & 0xFFFFFFFF); box_buf[o+6..o+11] = pxz + dv.
                    // The unpack is the exact b67 per-field semantics: pf
                    // and sy from the high 32 bits as i32, vid and seq
                    // from the low 32 bits as i32 (seq sign-extends to
                    // i64 — the b67 `seq_buf[i] as i64` shape).
                    let pk1 = id_buf[i * 4 + 1];
                    let pf = (pk1 >> 32) as i32;
                    let vid = pk1 as i32;
                    let pk2 = id_buf[i * 4 + 2];
                    let sy = (pk2 >> 32) as i32;
                    let seq = pk2 as i32;
                    let ev = st.idx.upsert_ord(id, wid, &b, sy, seq as i64);
                    // L119-DIAG: per-id upsert trace (CE_UPT_TRACE=<id>) —
                    // the n_flush wire's boxes (the Java flush() batch path).
                    static UT2_ID: std::sync::OnceLock<i64> = std::sync::OnceLock::new();
                    let ut2 = *UT2_ID.get_or_init(|| {
                        std::env::var("CE_UPT_TRACE")
                            .ok()
                            .and_then(|v| v.parse::<i64>().ok())
                            .unwrap_or(-1)
                    });
                    if ut2 == id {
                        cplug_sdk::log::info(&format!(
                            "[ce] UPT2 id={} box=({:.4},{:.4},{:.4})..({:.4},{:.4},{:.4}) sy={} seq={} ev={:?}",
                            id, b.x0, b.y0, b.z0, b.x1, b.y1, b.z1, sy, seq, ev
                        ));
                    }
                    st.note_upsert(ev);
                    if pf & (pushcore::PF_PUSHABLE as i32) != 0 {
                        let evicted = st.push.upsert(
                            id as i64,
                            wid,
                            &b,
                            box_buf[o + 6],
                            box_buf[o + 7],
                            box_buf[o + 8],
                            box_buf[o + 9],
                            box_buf[o + 10],
                            pf as u8,
                            vid as i64,
                            sy,
                            seq,
                        );
                        if let Some(old) = evicted {
                            // arena slot collision: the previous owner lost
                            // its mirror slot — it must leave the push index
                            // too (it routes vanilla via the guard's mirror
                            // miss from now on)
                            st.pidx.remove(old);
                        }
                        let ev2 = st.pidx.upsert(id as i64, wid, &b);
                        let _ = ev2;
                    } else {
                        // reclassified non-pushable (or a plain living): drop
                        // it from the push view (no-ops when absent)
                        st.push.remove(id as i64);
                        st.pidx.remove(id as i64);
                    }
                }
            }
            for (j, l) in db_buf.iter().enumerate() {
                let id = (*l & 0xFFFF_FFFF) as i64;
                st.push.set_delta(
                    id,
                    dbdv_buf[j * 3],
                    dbdv_buf[j * 3 + 1],
                    dbdv_buf[j * 3 + 2],
                );
            }
            // Mid-tick cap flush: publish now, or the rows would be
            // stale-with-valid-stamp until the next native query.
            publish(&e, st);
        });
    }
}

// ---------------------------------------------------------------------------
// L12 — the native push kernel.
// ---------------------------------------------------------------------------

thread_local! {
    static PUSH_OUT: std::cell::RefCell<pushcore::PushOut> =
        std::cell::RefCell::new(pushcore::PushOut::default());
}

/// b94 R5-DEEP: the density-gate floor. The shipped default is the
/// addendum-18 constant (96 — the L12-era break-even measurement); the
/// env pin CE_PUSH_GATE re-calibrates it for the flight (the fresh
/// profile named the vanilla-body route's section-scan floor: the
/// covered cells hold ~77 pushable rows at mixed-200k — the kernel's
/// pushable-only cell walk is the cheaper route well below the old
/// floor, and the empty-cell fast verdict serves the zero-row cells
/// scan-free). Values >100_000 are rejected (the belt would never see
/// the gate).
fn push_gate_min() -> usize {
    static G: std::sync::OnceLock<usize> = std::sync::OnceLock::new();
    *G.get_or_init(|| {
        std::env::var("CE_PUSH_GATE")
            .ok()
            .and_then(|v| v.trim().parse::<usize>().ok())
            .filter(|v| *v <= 100_000)
            .unwrap_or(pushcore::GATE_MIN)
    })
}

/// Compute one `LivingEntity.pushEntities()` natively. Returns the packed
/// verdict (bit0 ok, bit1 cramming, bits 2..21 non-passenger hits,
/// bits 22..53 numCollisions); the full post-tick delta is written into the
/// PUSH_SDX/SDY/SDZ statics. The caller's pending probe batches were flushed
/// by the Java guard (flushIfPending) BEFORE this call, so the mirror is
/// current.
pub extern "system" fn n_push(
    env: *mut jni::JNIEnv,
    cls: jni::jclass,
    world: i32,
    self_id: i32,
    self_vehicle: i32,
    self_player: i32,
    only_players: i32,
    max_ec: i32,
    cramming: i32,
    cur_tick: i32,
    real_ncol: i32,
    diag: i32,
) -> i64 { let _site_guard = centities_core::SiteGuard::enter(0); 
    let res = with_state(|st| {
        drain_direct(st);
        let slot = match st.push.slot_of(self_id as i64) {
            Some(s) if st.push.flags[s] & pushcore::PF_PUSHABLE != 0 => s,
            _ => {
                // ADDENDUM-18: decline reason 4 (arena/flags miss) rides bits
                // 54..56; the KPX line reads PUSH_RAW/PUSH_DROWS for the
                // scan-stage witnesses.
                PUSH_OUT.with(|o| {
                    let mut o = o.borrow_mut();
                    o.raw = 0;
                    o.drows = 0;
                    o.reason = 4;
                    o.diag.clear(); // the KPI reader must see no stale records
                });
                return (4i64) << 54;
            }
        };
        PUSH_OUT.with(|o| {
            let mut o = o.borrow_mut();
            pushcore::push_tick(
                &mut st.push,
                &mut st.pidx,
                world as u16,
                self_id as i64,
                slot,
                self_vehicle != 0,
                self_player != 0, // now carries the enablePlayerCollisions config
                only_players != 0,
                self_player != 0,
                max_ec,
                cramming,
                push_gate_min(),
                cur_tick as u64,
                real_ncol,
                diag != 0,
                &mut o,
            );
            if o.ok {
                // b94: bit 57 = the EMPTY-CELL fast verdict (the zero
                // pushable-row serve — the exact vanilla no-op; the Java
                // belt counts it).
                let empty_bit = if o.empty { 1i64 << 57 } else { 0i64 };
                (1i64)
                    | ((o.cramming as i64) << 1)
                    | (((o.non_passengers.max(0) as i64) & 0xF_FFFF) << 2)
                    | (((o.ncol.max(0) as i64) & 0xFFFF_FFFF) << 22)
                    | empty_bit
            } else {
                // ADDENDUM-18: the decline reason (1=density gate,
                // 2=crammed route) rides bits 54..56 so the KPX line can
                // name it without a second JNI crossing.
                ((o.reason as i64) & 0x7) << 54
            }
        })
    })
    .unwrap_or(0i64);
    // ADDENDUM-18: the scan-stage witnesses ride the statics for BOTH the
    // served and the declined passes (the Java KPX/KPH lines read them).
    PUSH_OUT.with(|o| {
        let o = o.borrow();
        let (raw, drows, n_diag, sb, walk, diag_ids, diag_stages, diag_boxes) = (
            o.raw as i32,
            o.drows as i32,
            if diag != 0 { o.diag.len() as i32 } else { 0 },
            o.diag_sb,
            o.diag_walk,
            if diag != 0 {
                o.diag.iter().map(|d| d.1).collect::<Vec<i64>>()
            } else {
                Vec::new()
            },
            if diag != 0 {
                o.diag.iter().map(|d| d.0 as i64).collect::<Vec<i64>>()
            } else {
                Vec::new()
            },
            if diag != 0 {
                o.diag
                    .iter()
                    .flat_map(|d| d.2.iter().copied())
                    .collect::<Vec<f64>>()
            } else {
                Vec::new()
            },
        );
        unsafe {
            let e = JniEnv::from_raw(env);
            let raw_env = e.raw();
            let vt = *raw_env;
            for (name, v) in [
                ("PUSH_RAW", raw),
                ("PUSH_DROWS", drows),
                ("PUSH_DIAG_N", n_diag),
            ] {
                if let Some(fid) = e.get_static_field_id(cls, name, "I") {
                    ((*vt).SetStaticIntField)(raw_env, cls, fid, v);
                }
            }
            if diag != 0 {
                // ADDENDUM-18e: the per-candidate intersect diag — the self's
                // mirror box + (id, stage, mirror box6) per raw candidate.
                // In-place region writes (the static-final JIT-fold pattern).
                if let Some(fid) = e.get_static_field_id(cls, "PUSH_DIAG_SB", "[D") {
                    let arr = ((*vt).GetStaticObjectField)(raw_env, cls, fid);
                    if !arr.is_null() {
                        ((*vt).SetDoubleArrayRegion)(
                            raw_env,
                            arr as jni::jdoubleArray,
                            0,
                            6,
                            sb.as_ptr(),
                        );
                    }
                }
                if let Some(fid) = e.get_static_field_id(cls, "PUSH_DIAG_WALK", "[D") {
                    let arr = ((*vt).GetStaticObjectField)(raw_env, cls, fid);
                    if !arr.is_null() {
                        ((*vt).SetDoubleArrayRegion)(
                            raw_env,
                            arr as jni::jdoubleArray,
                            0,
                            6,
                            walk.as_ptr(),
                        );
                    }
                }
                if n_diag > 0 {
                    if let Some(fid) = e.get_static_field_id(cls, "PUSH_DIAG_IDS", "[J") {
                        let arr = ((*vt).GetStaticObjectField)(raw_env, cls, fid);
                        if !arr.is_null() {
                            ((*vt).SetLongArrayRegion)(
                                raw_env,
                                arr as jni::jlongArray,
                                0,
                                n_diag,
                                diag_ids.as_ptr(),
                            );
                        }
                    }
                    if let Some(fid) = e.get_static_field_id(cls, "PUSH_DIAG_STAGES", "[J") {
                        let arr = ((*vt).GetStaticObjectField)(raw_env, cls, fid);
                        if !arr.is_null() {
                            ((*vt).SetLongArrayRegion)(
                                raw_env,
                                arr as jni::jlongArray,
                                0,
                                n_diag,
                                diag_stages.as_ptr(),
                            );
                        }
                    }
                    if let Some(fid) = e.get_static_field_id(cls, "PUSH_DIAG_MB", "[D") {
                        let arr = ((*vt).GetStaticObjectField)(raw_env, cls, fid);
                        if !arr.is_null() {
                            ((*vt).SetDoubleArrayRegion)(
                                raw_env,
                                arr as jni::jdoubleArray,
                                0,
                                diag_boxes.len() as i32,
                                diag_boxes.as_ptr(),
                            );
                        }
                    }
                }
            }
            if e.exception_check() {
                e.exception_clear();
            }
        }
    });
    if res & 1 == 1 {
        // write the delta statics OUTSIDE the state borrow (server-thread
        // confined statics, no race)
        let (dx, dy, dz, npairs, ids, ds, nhits, hit_ids) = PUSH_OUT.with(|o| {
            let o = o.borrow();
            (
                o.dx,
                o.dy,
                o.dz,
                o.pairs.len(),
                o.pairs.iter().map(|p| p.0).collect::<Vec<i64>>(),
                o.pairs
                    .iter()
                    .flat_map(|p| [p.1, p.2])
                    .collect::<Vec<f64>>(),
                o.hits.len(),
                o.hits.iter().copied().collect::<Vec<i64>>(),
            )
        });
        unsafe {
            let e = JniEnv::from_raw(env);
            let raw = e.raw();
            let vt = *raw;
            for (name, v) in [("PUSH_SDX", dx), ("PUSH_SDY", dy), ("PUSH_SDZ", dz)] {
                if let Some(fid) = e.get_static_field_id(cls, name, "D") {
                    ((*vt).SetStaticDoubleField)(raw, cls, fid, v);
                }
            }
            // L42: the pushed-pair outputs. PUSH_PAIR_N rides EVERY ok call
            // (zero pairs -> 0, no stale replay into the next dispatch); the
            // arrays are written IN PLACE (SetLongArrayRegion on the field's
            // EXISTING array) — the Java arrays are `static final` and the
            // JIT constant-folds the array REFERENCE, so replacing the field
            // value with a fresh array (SetStaticObjectField) would leave
            // every compiled reader on the original never-updated object
            // (the first CI run: 210/223 pairs missed their ARENA resolve
            // because the loop read all-zero ids).
            if let Some(fid) = e.get_static_field_id(cls, "PUSH_PAIR_N", "I") {
                ((*vt).SetStaticIntField)(raw, cls, fid, npairs as i32);
            }
            // ADDENDUM-18: the pre-break candidate hits (superset of the
            // pairs) — the Java apply loop does the REAL numCollisions
            // increment for EVERY hit, gated candidates included.
            if let Some(fid) = e.get_static_field_id(cls, "PUSH_HIT_N", "I") {
                ((*vt).SetStaticIntField)(raw, cls, fid, nhits as i32);
            }
            if nhits > 0 {
                if let Some(fid) = e.get_static_field_id(cls, "PUSH_HIT_IDS", "[J") {
                    let arr = ((*vt).GetStaticObjectField)(raw, cls, fid);
                    if !arr.is_null() {
                        ((*vt).SetLongArrayRegion)(
                            raw,
                            arr as jni::jlongArray,
                            0,
                            nhits as i32,
                            hit_ids.as_ptr(),
                        );
                    }
                }
            }
            if npairs > 0 {
                if let Some(fid) = e.get_static_field_id(cls, "PUSH_PAIR_IDS", "[J") {
                    let arr = ((*vt).GetStaticObjectField)(raw, cls, fid);
                    if !arr.is_null() {
                        ((*vt).SetLongArrayRegion)(
                            raw,
                            arr as jni::jlongArray,
                            0,
                            npairs as i32,
                            ids.as_ptr(),
                        );
                    }
                }
                if let Some(fid) = e.get_static_field_id(cls, "PUSH_PAIR_D", "[D") {
                    let arr = ((*vt).GetStaticObjectField)(raw, cls, fid);
                    if !arr.is_null() {
                        ((*vt).SetDoubleArrayRegion)(
                            raw,
                            arr as jni::jdoubleArray,
                            0,
                            (npairs * 2) as i32,
                            ds.as_ptr(),
                        );
                    }
                }
            }
            if e.exception_check() {
                e.exception_clear();
            }
        }
        // NOTE: no PUSH_PAIR_N reset on the declined path — the Java consume
        // zeroes it after the apply loop, and every ok call rewrites it
        // unconditionally; a GetStaticFieldID here would tax the hot
        // mirror-route dispatches.
    }
    res
}

/// The numCollisions mirror value for `id`, or -1 (mirror miss). L41c: the
/// value is returned ONLY when the kernel computed this entity's push in
/// `cur_tick` — the mirror ncol of an entity the kernel never ran for is
/// stale garbage (the vanilla body updates the real field every tick; the
/// mirror never sees those writes), and resyncing it RESET the vanilla
/// maxEntityCollisions cap (the mobs legs: pushNative=0, every dispatch
/// declined, and the resync zeroed numCollisions every tick).
pub extern "system" fn n_push_ncol(
    _env: *mut jni::JNIEnv,
    _cls: jni::jclass,
    id: i32,
    cur_tick: i32,
) -> i32 { let _site_guard = centities_core::SiteGuard::enter(1); 
    with_state(|st| match st.push.slot_of(id as i64) {
        Some(s) => {
            if st.push.ncol_tick[s] == cur_tick as u32 && cur_tick > 0 {
                st.push.ncol[s]
            } else {
                -1
            }
        }
        None => -1,
    })
    .unwrap_or(-1)
}

/// L53-diag: the INDEX box of (world, id) — the marginExtra sample's Rust
/// side. Writes 6 doubles (x0,y0,z0,x1,y1,z1) into `out` and returns 1,
/// or returns 0 when the id is not indexed (the Java sampler pairs this
/// with the LIVE box it already captured; a 0 names a vanished candidate).
/// Read-only: takes the INDEX lock briefly, never mutates, never creates
/// the state (an unarmed module answers 0 — no side effects).
pub extern "system" fn n_index_box(
    env: *mut jni::JNIEnv,
    _cls: jni::jclass,
    world: i32,
    id: i64,
    out: jni::jdoubleArray,
) -> i32 { let _site_guard = centities_core::SiteGuard::enter(2); 
    let g = match INDEX.lock() {
        Ok(g) => g,
        Err(_) => return 0,
    };
    let st = match g.as_ref() {
        Some(s) => s,
        None => return 0,
    };
    let b = st.idx.box_of(world as u16, id);
    drop(g);
    if let Some(b6) = b {
        unsafe {
            let e = JniEnv::from_raw(env);
            let env = e.raw();
            let vtable = *env;
            ((*vtable).SetDoubleArrayRegion)(env, out, 0, 6, b6.as_ptr());
        }
        1
    } else {
        0
    }
}

// bridge class bytes (compiled by build.rs against the paper jar)
static HOOKS_CLASS_BYTES: &[u8] = include_bytes!(concat!(env!("CE_HOOKS_CLASS")));
static HOOKS_BLOB: &[u8] = include_bytes!(concat!(env!("CE_HOOKS_BLOB")));

/// All compiled bridge classes: (internal name, bytes). The bridge may
/// declare nested classes — each must be defined into the SAME loader.
fn hooks_classes() -> Vec<(&'static str, &'static [u8])> {
    let mut out = Vec::new();
    let b = HOOKS_BLOB;
    let mut i = 0usize;
    let count = u32::from_be_bytes([b[0], b[1], b[2], b[3]]) as usize;
    i = 4;
    for _ in 0..count {
        let nl = u16::from_be_bytes([b[i], b[i + 1]]) as usize;
        i += 2;
        let name = std::str::from_utf8(&b[i..i + nl]).expect("utf8 name");
        i += nl;
        let cl = u32::from_be_bytes([b[i], b[i + 1], b[i + 2], b[i + 3]]) as usize;
        i += 4;
        out.push((name, &b[i..i + cl]));
        i += cl;
    }
    out
}

/// Off-thread upsert (worldgen workers): queued, drained by the next
/// server-thread apply so the index and the published rows keep a single
/// writer thread.
pub extern "system" fn n_box(
    _env: *mut jni::JNIEnv,
    _cls: jni::jclass,
    id: i64,
    world: i32,
    x0: f64,
    y0: f64,
    z0: f64,
    x1: f64,
    y1: f64,
    z1: f64,
) {
    let b = centities_core::Aabb::new(x0, y0, z0, x1, y1, z1);
    push_direct(DirEv::Upsert {
        id,
        wid: world as u16,
        b,
    });
}

/// Off-thread remove (worldgen workers): queued like n_box.
pub extern "system" fn n_remove(_env: *mut jni::JNIEnv, _cls: jni::jclass, id: i64) {
    push_direct(DirEv::Remove { id });
}

/// Full index drop (parity-gate suspend/resume, iteration 4): the Java gate
/// suspends indexing when the fast path is measurably useless for the current
/// traffic; on resume it fully re-syncs the index from the live lookups, so
/// the native side only needs to forget everything it had.
pub extern "system" fn n_reset(env: *mut jni::JNIEnv, cls: jni::jclass) {
    if let Ok(mut g) = INDEX.lock() {
        *g = None; // lazily re-created by the next apply/query
    }
    // Invalidate EVERY published row: PUBLISH_SEQ jumps past all stamps ever
    // written (rows carry seq << 11, so +2^40 can never collide with an old
    // stamp). The next publisher instance continues from NEXT_SEQ. Rare path
    // (suspend/resync) — resolve the field locally.
    unsafe {
        let e = JniEnv::from_raw(env);
        if let Some(fid) = e.get_static_field_id(cls, "PUBLISH_SEQ", "J") {
            let raw = e.raw();
            let vt = *raw;
            let cur = ((*vt).GetStaticLongField)(raw, cls, fid);
            let next = cur.wrapping_add(1 << 40);
            ((*vt).SetStaticLongField)(raw, cls, fid, next);
            NEXT_SEQ.store(next, Ordering::Release);
        }
    }
}

// ===================================================================
// L22a — the native goal engine entry (centities-core::goals)
// ===================================================================

/// nativeMobAiFloor(int[] in, int[] out) — copy in, run the engine, copy out.
pub extern "system" fn n_mob_ai_floor(
    env: *mut jni::JNIEnv,
    _cls: jni::jclass,
    in_arr: jni::jintArray,
    out_arr: jni::jintArray,
) -> i32 { let _site_guard = centities_core::SiteGuard::enter(7); 
    unsafe {
        let e = JniEnv::from_raw(env);
        let raw = e.raw();
        let vt = *raw;
        let n_in = ((*vt).GetArrayLength)(raw, in_arr);
        let n_out = ((*vt).GetArrayLength)(raw, out_arr);
        if n_in < 1 || n_out < 1 {
            return centities_core::goals::ST_FALLBACK;
        }
        // thread-local scratch (server-thread confined; avoids a copy into a
        // fresh allocation per mob)
        thread_local! {
            static IN_BUF: std::cell::RefCell<Vec<i32>> =
                const { std::cell::RefCell::new(Vec::new()) };
            static OUT_BUF: std::cell::RefCell<Vec<i32>> =
                const { std::cell::RefCell::new(Vec::new()) };
        }
        IN_BUF.with(|c| {
            OUT_BUF.with(|oc| {
                let mut ib = c.borrow_mut();
                let mut ob = oc.borrow_mut();
                ib.resize(n_in as usize, 0);
                ob.resize(n_out as usize, 0);
                ((*vt).GetIntArrayRegion)(raw, in_arr, 0, n_in, ib.as_mut_ptr());
                if e.exception_check() {
                    e.exception_clear();
                    return centities_core::goals::ST_FALLBACK;
                }
                let st = centities_core::goals::ai_floor(&ib, &mut ob);
                ((*vt).SetIntArrayRegion)(raw, out_arr, 0, n_out, ob.as_ptr());
                if e.exception_check() {
                    e.exception_clear();
                    return centities_core::goals::ST_FALLBACK;
                }
                st
            })
        })
    }
}


/// L112: the leak-probe counters over JNI — [live, total, peak, s0..s18].
pub extern "system" fn n_alloc_stats(
    env: *mut jni::JNIEnv,
    _cls: jni::jclass,
    out: jni::jlongArray,
) -> i32 {
    unsafe {
        let e = JniEnv::from_raw(env);
        let mut v: Vec<i64> = Vec::with_capacity(22);
        v.push(centities_core::ALLOC_LIVE.load(Ordering::Relaxed) as i64);
        v.push(centities_core::ALLOC_TOTAL.load(Ordering::Relaxed) as i64);
        v.push(centities_core::ALLOC_PEAK.load(Ordering::Relaxed) as i64);
        for sv in centities_core::ALLOC_SITE.iter() {
            v.push(sv.load(Ordering::Relaxed) as i64);
        }
        for hv in centities_core::ALLOC_HIST.iter() {
            v.push(hv.load(Ordering::Relaxed) as i64);
        }
        v.push(IDX_ENTITIES.load(Ordering::Relaxed) as i64);
        v.push(IDX_CELLS.load(Ordering::Relaxed) as i64);
        v.push(BAD_BATCH.load(Ordering::Relaxed) as i64);
        let n = v.len() as i32;
        e.set_long_array_region(out, 0, v.len() as i32, &v);
        n
    }
}

/// nativeGlTake(int on) -> int[] — the L89 gate ledger read+reset.
/// Java calls it once per level-tick at the entity-loop boundary: the return
/// carries the ledger collected while armed (27 ints: evals/no/staged per
/// class 0..8), `on != 0` arms the counting for the NEXT tick. Null when the
/// interval was not armed.
pub extern "system" fn n_gl_take(
    env: *mut jni::JNIEnv,
    _cls: jni::jclass,
    on: i32,
) -> jni::jintArray { let _site_guard = centities_core::SiteGuard::enter(9); 
    unsafe {
        let e = JniEnv::from_raw(env);
        let raw = e.raw();
        let vt = *raw;
        let mut buf = [0u32; 36];
        if !centities_core::goals::gl_take(&mut buf, on != 0) {
            return std::ptr::null_mut();
        }
        let arr = ((*vt).NewIntArray)(raw, 36);
        if arr.is_null() {
            return std::ptr::null_mut();
        }
        let tmp: [i32; 36] = std::array::from_fn(|i| buf[i] as i32);
        ((*vt).SetIntArrayRegion)(raw, arr, 0, 36, tmp.as_ptr());
        arr
    }
}

/// nativeMobLedgerTake(int arm) -> long[] — the doc-41 L101 per-mob serve
/// ledger read+drain (CE_MOB_LEDGER). Each record is 6 longs (see
/// centities-core::goals::ml_record): [0] id | tickCount<<32, [1] seed in,
/// [2] seed out, [3] draws | kinds<<32, [4] cursor | status<<56, [5] seq.
/// `arm != 0` keeps the ledger armed for the next interval; the plugin
/// dumps per tick inside LRC_WINDOW and disarms with one final arm=0 call.
pub extern "system" fn n_mob_ledger_take(
    env: *mut jni::JNIEnv,
    _cls: jni::jclass,
    arm: i32,
) -> jni::jlongArray { let _site_guard = centities_core::SiteGuard::enter(10); 
    unsafe {
        let e = JniEnv::from_raw(env);
        let raw = e.raw();
        let vt = *raw;
        let recs = centities_core::goals::mob_ledger_take(arm != 0).unwrap_or_default();
        const W: usize = 7; // u64 fields per record (see ml_record)
        let n = recs.len() * W;
        let arr = ((*vt).NewLongArray)(raw, n.max(1) as i32);
        if arr.is_null() {
            return std::ptr::null_mut();
        }
        if n > 0 {
            let flat: Vec<i64> = recs
                .iter()
                .flat_map(|r| r.iter().copied())
                .map(|v| v as i64)
                .collect();
            ((*vt).SetLongArrayRegion)(raw, arr, 0, n as i32, flat.as_ptr());
        }
        arr
    }
}
