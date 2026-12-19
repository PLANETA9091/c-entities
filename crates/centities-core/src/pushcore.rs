//! L12 — the native push kernel.
//!
//! The doc-21 CI profile (ab-paired #12, mixed-150k WITH the bench bot) put
//! **79.95% of all server-thread samples** inside
//! `LivingEntity.pushEntities() -> Level.getPushableEntities() ->
//! CeHooks.getEntities -> CeHooks.mirror -> EntityLookup.getEntities`: every
//! mob's push is a section scan whose cost is O(section population), and in
//! the bench the anchor section holds ~100k items + 30k stands + the pile.
//! Both paths (mirror AND the native index scan) are O(population) there —
//! the EMA gate honestly prefers the mirror and the win evaporates.
//!
//! The kernel removes the query AND the per-pair Java floor:
//!
//! * a second, PUSHABLE-ONLY index (this file's `pidx` view) — push queries
//!   stop paying for 130k non-pushable items/stands;
//! * the whole `pushEntities` body computed natively per pusher, from the
//!   exact 26.3 bytecode (`javap` dumps in docs/research/23):
//!   `isPushable` gate, team rule (routed vanilla), cramming RNG/audit,
//!   `numCollisions` reset + `maxEntityCollisions` cap, `Entity.push` force
//!   math (absMax metric, 0.009999999776482582 threshold, 0.05f quantum),
//!   mutual delta writes, `needsSync`.
//! * candidates are served in the EXACT vanilla EntityLookup.getEntities
//!   scan order — (chunkZ, chunkX, sectionY, section-insertion seq), the
//!   seq mirrors Java's ORD_SEQ stamps (addEntity / moveEntity re-append);
//!   the kernel's per-cell `sort_cell_by_keys` keeps each cell sorted at
//!   most once per tick and the cell walk is chunkZ-major, so the merged
//!   stream is bit-identical to vanilla's for the cap and force math.
//!
//! State mirrors (the arena): exact f64 box6 (probeBox), exact x/z, delta
//! xyz (probeDelta + kernel writes), flag bits, `numCollisions`. Java reads
//! the mirrors back at the entity's own kernel call — the accumulation
//! window between two writebacks is exactly the vanilla between-ticks
//! window, so intra-tick causality matches vanilla for every entity that
//! pushes (all of them run pushEntities each tick).

use std::collections::HashMap;

// Flag bits — must match CeHooks.PF_*.
pub const PF_PUSHABLE: u8 = 1;
pub const PF_SPECTATOR: u8 = 2;
pub const PF_NOPHYSICS: u8 = 4;
pub const PF_PASSENGER: u8 = 8;
pub const PF_VEHICLE: u8 = 16;
pub const PF_PLAYER: u8 = 32;
pub const PF_NEEDSSYNC: u8 = 64;

/// L182 SLOT-CAP DIET: was 1 << 22. The push mirror's per-slot arrays
/// (key + box6 + px/pz + dx/dy/dz + flags + numCollisions) preallocate
/// PS_CAP slots at new(): 4M slots = ~390MB of live native memory (the
/// items-100k ON profile's alloc histogram: the 192MB box6 bucket alone).
/// 1 << 20 keeps a 6.6x headroom over the 150k-entity worst case; the
/// slot-exactness contract is unchanged — every slot stores the FULL id
/// (key[slot] == id) and a removed entity's slot is nulled synchronously,
/// so a wrapped/colliding successor can never inherit a push mirror row.
const PS_CAP: usize = 1 << 20;
const PS_MASK: usize = PS_CAP - 1;

/// Vanilla constants (javap-verified, Entity.push / pushEntities).
pub const PUSH_EPS: f64 = 0.009999999776482582;
pub const PUSH_QUANTUM: f64 = 0.05000000074505806;

pub const R_MIRROR: i64 = 0; // kernel declined — vanilla body must run
pub const R_OK: i64 = 1;

/// The density gate (see centities-core::cell_population): below this many
/// pushable rows in the covered cells the vanilla body is cheaper than the
/// kernel's fixed cost. Measured: break-even ~50-80 rows; the A/B spread
/// legs (10-30 rows/cell) lost +27ms/tick without the gate.
pub const GATE_MIN: usize = 96;

/// Per-entity push mirror. Slots are addressed `id & PS_MASK` with the full
/// id stored for exactness (the Java ARENA pattern). A slot is live iff
/// `key[slot] == id` — removals null the key synchronously, so a removed
/// entity can never be pushed as a candidate.
#[derive(Default)]
pub struct PushCore {
    pub key: Vec<i64>,
    /// exact AABB: [x0,y0,z0,x1,y1,z1] per slot
    pub box6: Vec<f64>,
    /// exact getX/getZ per slot
    pub px: Vec<f64>,
    pub pz: Vec<f64>,
    /// delta mirror per slot
    pub dx: Vec<f64>,
    pub dy: Vec<f64>,
    pub dz: Vec<f64>,
    pub flags: Vec<u8>,
    /// direct vehicle id (0 = none) — for the isPassengerOfSameVehicle check
    pub vid: Vec<i64>,
    /// numCollisions mirror (the ONLY reader/writer outside is the vanilla
    /// pushEntities body — javap-verified — so the mirror is authoritative)
    pub ncol: Vec<i32>,
    /// L41c: the tick of the last KERNEL-RUN ncol write per slot (0 = never).
    /// The decline path's ncol resync is authoritative ONLY for an entity
    /// the kernel computed THIS tick (see the note in new()).
    pub ncol_tick: Vec<u32>,
    /// L37 vanilla-order key halves: the clamped section Y and the global
    /// insertion seq (Java bumps at addEntity / moveEntity re-append). With
    /// px/pz (chunkZ/X at sort time) the kernel sorts cell candidates into
    /// the exact EntityLookup.getEntities scan order — merge partner choice
    /// and the maxEntityCollisions cap depend on it.
    pub sy: Vec<i32>,
    pub seq: Vec<i32>,
    /// L37b: the entity's home-cell key (world+cell of the box center) at
    /// the last upsert — structural invalidation: when an entity's order
    /// key (sy/seq) or home cell CHANGES, the affected cells' cached sorts
    /// are stale and must be cleared (vanilla re-appends on every section
    /// change — the per-tick sort cache would otherwise serve the old
    /// order to later pushes in that cell).
    pub home_key: Vec<u64>,
    /// cell key -> tick of the last id-sort (the kernel sorts at most once
    /// per (cell, tick))
    pub sorted_at: HashMap<u64, u64>,
    pub population: u64,
    /// L104b: the single-scan replay scratch (cleared and refilled every
    /// push_tick; the capacity is the worst row count seen — reused across
    /// calls, zero steady-state allocation)
    replay: Vec<CandRec>,
}

impl PushCore {
    pub fn new() -> Self {
        PushCore {
            key: vec![0; PS_CAP],
            box6: vec![0.0; PS_CAP * 6],
            px: vec![0.0; PS_CAP],
            pz: vec![0.0; PS_CAP],
            dx: vec![0.0; PS_CAP],
            dy: vec![0.0; PS_CAP],
            dz: vec![0.0; PS_CAP],
            flags: vec![0; PS_CAP],
            vid: vec![0; PS_CAP],
            ncol: vec![0; PS_CAP],
            ncol_tick: vec![0; PS_CAP],
            sy: vec![0; PS_CAP],
            seq: vec![0; PS_CAP],
            home_key: vec![0; PS_CAP],
            sorted_at: HashMap::new(),
            population: 0,
            replay: Vec::new(),
        }
    }

    #[inline]
    pub fn slot_of(&self, id: i64) -> Option<usize> {
        let s = (id as usize) & PS_MASK;
        if self.key[s] == id {
            Some(s)
        } else {
            None
        }
    }

    /// Apply one upsert event (from the Java probe batch). `pushable == 0`
    /// removes the entity from the push view (it stays in the main index).
    #[allow(clippy::too_many_arguments)]
    pub fn upsert(
        &mut self,
        id: i64,
        wid: u16,
        b: &crate::Aabb,
        px: f64,
        pz: f64,
        dx: f64,
        dy: f64,
        dz: f64,
        flags: u8,
        vid: i64,
        sy: i32,
        seq: i32,
    ) -> Option<i64> {
        let s = (id as usize) & PS_MASK;
        let mut evicted = None;
        let mut structural = false;
        if self.key[s] != id {
            if self.key[s] != 0 {
                // slot collision (id & MASK): the previous owner loses its
                // arena slot — the caller must drop it from the push index
                // too, or its candidates would silently miss the mirror
                evicted = Some(self.key[s]);
            } else {
                self.population += 1;
            }
            self.key[s] = id;
            self.ncol[s] = 0; // a fresh id starts the counter at zero
            structural = true; // a fresh member changes the cell list
        } else {
            // the ORDER key changes only when the seq/section-Y changes or
            // the position crosses a CHUNK border (cz/cx in the key) — a
            // move within the chunk keeps both the vanilla list position
            // and the key, so the cached sort stays valid (per-move
            // invalidation would kill the once-per-tick amortization)
            let ocx = ((self.px[s].floor() as i64) >> 4) as i32;
            let ocz = ((self.pz[s].floor() as i64) >> 4) as i32;
            let ncx = ((px.floor() as i64) >> 4) as i32;
            let ncz = ((pz.floor() as i64) >> 4) as i32;
            structural = self.seq[s] != seq || self.sy[s] != sy || ocx != ncx || ocz != ncz;
        }
        let o = s * 6;
        self.box6[o] = b.x0;
        self.box6[o + 1] = b.y0;
        self.box6[o + 2] = b.z0;
        self.box6[o + 3] = b.x1;
        self.box6[o + 4] = b.y1;
        self.box6[o + 5] = b.z1;
        self.px[s] = px;
        self.pz[s] = pz;
        // Java-side delta view rebased onto the fresh Java field
        self.dx[s] = dx;
        self.dz[s] = dz;
        self.dy[s] = dy;
        self.flags[s] = flags;
        self.vid[s] = vid;
        self.sy[s] = sy;
        self.seq[s] = seq;
        // L37b structural invalidation: clear the cached sorts of BOTH the
        // old and the new home cell (position cell too — the center-based
        // home can sit one cell from the position near a border).
        if structural {
            let old_home = self.home_key[s];
            if old_home != 0 {
                self.sorted_at.remove(&old_home);
            }
            let ccx = (((b.x0 + b.x1) * 0.5).floor() as i32) >> crate::CELL_SHIFT;
            let ccz = (((b.z0 + b.z1) * 0.5).floor() as i32) >> crate::CELL_SHIFT;
            let new_home = crate::cell_key_pub(wid, ccx, ccz);
            self.sorted_at.remove(&new_home);
            let pcx = ((px.floor() as i32) >> crate::CELL_SHIFT) as i64;
            let pcz = ((pz.floor() as i32) >> crate::CELL_SHIFT) as i64;
            let pos_key = crate::cell_key_pub(wid, pcx as i32, pcz as i32);
            if pos_key != new_home {
                self.sorted_at.remove(&pos_key);
            }
            self.home_key[s] = new_home;
        }
        evicted
    }

    /// Delta-only refresh (probeDelta events without a box change). The
    /// event value is the POST-write field value (the L42 value-carrying
    /// capture): rebase the mirror onto it.
    pub fn set_delta(&mut self, id: i64, dx: f64, dy: f64, dz: f64) {
        if let Some(s) = self.slot_of(id) {
            self.dx[s] = dx;
            self.dz[s] = dz;
            self.dy[s] = dy;
        }
    }

    pub fn remove(&mut self, id: i64) {
        let s = (id as usize) & PS_MASK;
        if self.key[s] == id {
            // L37b: a removal reshuffles the cell's list (vanilla arraycopy-
            // shifts) — the cached per-cell sort is stale
            let hk = self.home_key[s];
            if hk != 0 {
                self.sorted_at.remove(&hk);
            }
            self.home_key[s] = 0;
            self.key[s] = 0;
            self.flags[s] = 0;
            self.ncol[s] = 0;
            self.population -= 1;
        }
    }

    pub fn clear(&mut self) {
        for k in self.key.iter_mut() {
            *k = 0;
        }
        for f in self.flags.iter_mut() {
            *f = 0;
        }
        for n in self.ncol.iter_mut() {
            *n = 0;
        }
        self.sorted_at.clear();
        self.population = 0;
    }
}

/// One `LivingEntity.pushEntities()` computed natively.
///
/// `pidx` is the pushable-only index (already flushed with the caller's
/// pending probe batches). `tick` stamps cell sorts. Outputs ride back via
/// `&mut Out`.
#[allow(clippy::too_many_arguments)]
pub fn push_tick(
    pc: &mut PushCore,
    pidx: &mut crate::EntityIndex,
    world: u16,
    self_id: i64,
    self_slot: usize,
    self_vehicle: bool,
    self_player: bool,
    only_players_collide: bool,
    player_collisions: bool,
    max_ec: i32,
    cramming: i32,
    gate_min: usize,
    tick: u64,
    real_ncol: i32,
    diag: bool,
    out: &mut PushOut,
) {
    out.ok = false;
    out.cramming = false;
    out.non_passengers = 0;
    out.ncol = 0;
    out.diag.clear();
    out.diag_sb = [0.0; 6];
    out.diag_walk = [0.0; 6];
    out.ddx = 0.0;
    out.ddy = 0.0;
    out.ddz = 0.0;
    out.pairs.clear();
    out.hits.clear();
    out.raw = 0;
    out.drows = 0;
    out.reason = 0;

    let sc = self_slot * 6;
    let sx0 = pc.box6[sc];
    let sy0 = pc.box6[sc + 1];
    let sz0 = pc.box6[sc + 2];
    let sx1 = pc.box6[sc + 3];
    let sy1 = pc.box6[sc + 4];
    let sz1 = pc.box6[sc + 5];
    let spx = pc.px[self_slot];
    let spz = pc.pz[self_slot];
    let self_pushable = pc.flags[self_slot] & PF_PUSHABLE != 0;
    let self_nophys = pc.flags[self_slot] & PF_NOPHYSICS != 0;
    if diag {
        out.diag_sb.copy_from_slice(&pc.box6[sc..sc + 6]);
        out.diag_walk[5] = world as f64;
    }

    // Density gate FIRST (before any scanning work): sum the covered
    // cells' pushable-row populations; sparse worlds route vanilla.
    let ex_gate = pidx.max_half_span() + crate::MARGIN as f64;
    let gx0 = ((sx0 - ex_gate).floor() as i32) >> crate::CELL_SHIFT;
    let gx1 = ((sx1 + ex_gate).floor() as i32) >> crate::CELL_SHIFT;
    let gz0 = ((sz0 - ex_gate).floor() as i32) >> crate::CELL_SHIFT;
    let gz1 = ((sz1 + ex_gate).floor() as i32) >> crate::CELL_SHIFT;
    let mut rows = 0usize;
    for cz in gz0..=gz1 {
        for cx in gx0..=gx1 {
            rows += pidx.cell_population(world, cx, cz);
        }
    }
    // ADDENDUM-18 witness: the raw query_cell candidate count (pre-filter)
    // and the density-gate rows, packed back by n_push for the KPX lines.
    out.raw = 0;
    out.drows = rows as u32;
    // b94 R5-DEEP — THE EMPTY-CELL FAST VERDICT. Zero pushable rows in the
    // covered cells ⟹ the vanilla body's roster is provably EMPTY (the
    // predicate rejects every non-pushable row — the items/stands the
    // section scan would still walk at the full section floor are exactly
    // the rows the pushable-only index does NOT hold). The exact vanilla
    // outcome is the no-op: the roster empty ⟹ the counter body gated off
    // (ADDENDUM-18g: numCollisions UNTOUCHED — the writeback carries the
    // UNCHANGED real field), the delta unchanged (the writeback carries
    // the mirror's own values — the L42 probe rebase idempotent), ok=true.
    // The sort-cache checks + the cell queries die with the scan; the tail
    // below runs identically over zero records. THE EXACTNESS CHAIN: the
    // index's pushable view is the flight-graded L12 mirror (the flags
    // refresh per box/add event), the covered-cell census is the SAME
    // arithmetic the density gate has used since addendum-18, and the
    // cell extent (box ± max_half_span + MARGIN) covers the vanilla
    // section walk's box (the margin is the f32-prefilter slack).
    let empty_fast = rows == 0;
    out.empty = empty_fast;
    if rows < gate_min && !empty_fast {
        out.reason = 1; // the density gate declined — the KPX line names it
        return; // out.ok stays false -> the caller routes vanilla
    }

    // numCollisions reset (vanilla: max(0, ncol - maxEC) BEFORE the loop).
    // L50: the reset replay reads the REAL numCollisions field (passed in
    // from the Java guard — one Unsafe read at dispatch), NOT the mirror:
    // vanilla-routed pushEntities bodies (the density-gate refusals, the
    // decline paths) increment candidates' REAL counters without touching
    // pc.ncol, so the mirror lagged and the replay started below vanilla's
    // cap — the kernel pushed pairs vanilla's `break` had already excluded
    // (the KPH proof: zombie 927 pushed the resting stand 235 at t=232
    // where vanilla stayed zero; the same one-tick family on spread 4142
    // and mobs 1069). ncol_self_0 = the per-pass starting value (the
    // detection pass replays the increments too — the apply pass must
    // start from the SAME point).
    let ncol_self_0 = if real_ncol > max_ec {
        real_ncol - max_ec
    } else {
        0
    };
    let mut ncol_self = ncol_self_0;

    // Candidate scan over the pushable-only index. L37: cells are visited
    // CZ-MAJOR (vanilla iterates regions Z outer/X inner, chunks Z outer/
    // X inner — chunkZ-major), and each cell's entries are sorted at most
    // once per (cell, tick) by the EXACT vanilla scan key (chunkZ, chunkX,
    // sectionY, insertion seq — mirrors of the Java ORD_SEQ stamps). The
    // merged stream is therefore bit-identical to vanilla's
    // EntityLookup.getEntities order: the maxEntityCollisions cap and the
    // f64 force accumulation see the same neighbors in the same sequence.
    // `query_cell` is a provable superset (f32 prefilter + margin); the
    // exact f64 intersect below restores the vanilla set.
    let mut cell_hits: Vec<i64> = Vec::new();

    let ex = pidx.max_half_span() + crate::MARGIN as f64;
    let cx0 = ((sx0 - ex).floor() as i32) >> crate::CELL_SHIFT;
    let cx1 = ((sx1 + ex).floor() as i32) >> crate::CELL_SHIFT;
    let cz0 = ((sz0 - ex).floor() as i32) >> crate::CELL_SHIFT;
    let cz1 = ((sz1 + ex).floor() as i32) >> crate::CELL_SHIFT;
    if diag {
        out.diag_walk[0] = cx0 as f64;
        out.diag_walk[1] = cx1 as f64;
        out.diag_walk[2] = cz0 as f64;
        out.diag_walk[3] = cz1 as f64;
        out.diag_walk[4] = ex;
    }

    // L37e CRAMMED-PUSH ROUTING. Vanilla Entity.push for d0 < 0.01 takes
    // the CRAMMED branch: random-direction 0.05 offsets drawn from the
    // entity's own RandomSource (2 nextDouble draws) — the kernel mirrors
    // the seed but cannot draw. The old `if d0 < PUSH_EPS { continue; }`
    // silently DROPPED the crammed force AND the draws (the parity trace:
    // mobs id 1 t=207 — vanilla pushed the zombie, the kernel applied
    // nothing). Fix: TWO passes — the detection pass replays the exact
    // gate/ncol sequence with NO mutations; the first crammed pair routes
    // the WHOLE push tick vanilla (ok stays false, the mirrors are
    // untouched, the vanilla body computes everything including the RNG).
    // The apply pass runs only when the tick is provably crammed-free.
    let mut hits_count: i32 = 0;
    let mut non_pass: i32 = 0;
    let mut ddx = 0.0f64;
    let mut ddz = 0.0f64;
    let mut base_dx = pc.dx[self_slot];
    let mut base_dy = pc.dy[self_slot];
    let mut base_dz = pc.dz[self_slot];

    // L104b — SINGLE-SCAN REPLAY. The old structure walked the covered
    // cells TWICE (a detect pass, then an apply pass). The detect pass
    // mutates nothing it reads — the pc mirrors (box6/flags/px/pz/vid/
    // ncol) are untouched until the tail write, and pidx's per-tick sort
    // guard makes the second walk see the same sorted cells — so the
    // apply pass's decisions are a pure function of the same snapshot.
    // The second scan was provably redundant and doubled the kernel's
    // scan cost at farm density (FARM profile: push stage 21.4 ms/tick,
    // 73% of the whole tick). New structure: ONE scan records every raw
    // row's final stage (the same codes the diag stream uses); the apply
    // pass replays the records — same row order, same accumulations
    // (hits_count/non_pass/ncol_self re-derive in the recorded order),
    // the same diag stream (bit 4 set), and the force arithmetic runs as
    // the exact same expressions on the same unchanged inputs. The
    // scratch Vec rides PushCore and is reused across calls (zero
    // steady-state allocation, like the HotRing contract).
    let mut recs: Vec<CandRec> = std::mem::take(&mut pc.replay);
    recs.clear();

    let mut crammed = false;
    // b94: the empty-cell fast verdict skips the whole scan (the detect
    // walk, the sort-cache checks, the cell queries) — the records stay
    // empty and the apply pass + the tail run the exact zero-candidate
    // semantics (ADDENDUM-18g) below.
    'detect: {
        if !empty_fast {
        for cz in cz0..=cz1 {
            for cx in cx0..=cx1 {
                let key = crate::cell_key_pub(world, cx, cz);
                if pc.sorted_at.get(&key).copied().unwrap_or(0) != tick {
                    pidx.sort_cell_by_keys(world, cx, cz, |id| match pc.slot_of(id) {
                        Some(s) => {
                            // px/pz are POSITIONS: >> 4 first (chunk coords,
                            // ±2M), then the 22-bit bias — the same key shape
                            // as CeHooks.ordKey (which reads the already-chunk-
                            // sized moonrise section fields directly).
                            let czk = (((pc.pz[s].floor() as i64) >> 4) + 2097152) & 0x3F_FFFF;
                            let cxk = (((pc.px[s].floor() as i64) >> 4) + 2097152) & 0x3F_FFFF;
                            let syk = (pc.sy[s] as i64 + 2097152) & 0x3F_FFFF;
                            let seq = pc.seq[s] as i64 & 0xFFFF_FFFF;
                            ((czk << 22) | cxk, (syk << 40) | seq)
                        }
                        // unknown slot (index-only id): never a kernel candidate
                        // (the pushable filter needs the mirror); park it last.
                        None => (i64::MAX, i64::MAX),
                    });
                    pc.sorted_at.insert(key, tick);
                }
                cell_hits.clear();
                pidx.query_cell(world, cx, cz, sx0, sy0, sz0, sx1, sy1, sz1, &mut cell_hits);
                out.raw += cell_hits.len() as u32;
                for &id in cell_hits.iter() {
                    if id == self_id {
                        // ADDENDUM-18f: self rows are RECORDED (stage 10) — the
                        // duplicated-self family (raw=2 with zero records) was
                        // invisible to the KPI because the self skip was silent.
                        if diag && out.diag.len() < 128 {
                            let mut mb = [0.0; 6];
                            mb.copy_from_slice(&pc.box6[sc..sc + 6]);
                            out.diag.push((10, id, mb));
                        }
                        recs.push(CandRec { id, hs: 0, fl: 0, tag: 10 });
                        continue;
                    }
                    let Some(hs) = pc.slot_of(id) else {
                        if diag && out.diag.len() < 128 {
                            out.diag.push((9, id, [0.0; 6]));
                        }
                        recs.push(CandRec { id, hs: 0, fl: 0, tag: 9 });
                        continue;
                    };
                    let fl = pc.flags[hs];
                    if fl & PF_PUSHABLE == 0 || fl & PF_SPECTATOR != 0 || fl & PF_NOPHYSICS != 0 {
                        if diag && out.diag.len() < 128 {
                            let o = hs * 6;
                            let mut mb = [0.0; 6];
                            mb.copy_from_slice(&pc.box6[o..o + 6]);
                            out.diag.push((1, id, mb));
                        }
                        recs.push(CandRec { id, hs: hs as u32, fl, tag: 1 });
                        continue;
                    }
                    let o = hs * 6;
                    // exact vanilla AABB.intersects(AABB) — strict compares
                    if !(pc.box6[o] < sx1
                        && pc.box6[o + 3] > sx0
                        && pc.box6[o + 1] < sy1
                        && pc.box6[o + 4] > sy0
                        && pc.box6[o + 2] < sz1
                        && pc.box6[o + 5] > sz0)
                    {
                        if diag && out.diag.len() < 128 {
                            let mut mb = [0.0; 6];
                            mb.copy_from_slice(&pc.box6[o..o + 6]);
                            out.diag.push((2, id, mb));
                        }
                        recs.push(CandRec { id, hs: hs as u32, fl, tag: 2 });
                        continue;
                    }
                    hits_count += 1;
                    let is_pass = fl & PF_PASSENGER != 0;
                    if !is_pass {
                        non_pass += 1;
                    }
                    // numCollisions cap (vanilla `return`s the whole body)
                    if ncol_self >= max_ec {
                        // keep counting hits for the cramming audit, skip the rest
                        if diag && out.diag.len() < 128 {
                            let mut mb = [0.0; 6];
                            mb.copy_from_slice(&pc.box6[o..o + 6]);
                            out.diag.push((3, id, mb));
                        }
                        recs.push(CandRec { id, hs: hs as u32, fl, tag: 3 });
                        continue;
                    }
                    // ---- vanilla loop body: numCollisions bookkeeping happens
                    // BEFORE doPush — an Entity.push early return (same vehicle,
                    // noPhysics, eps) never undoes it (javap 295-319). The
                    // counter hit rides the replay (the old apply pass's
                    // `pc.ncol[hs] += 1` + the out.hits witness). ----
                    ncol_self += 1;
                    // Entity.push pair gates (all live INSIDE push, after ncol++);
                    // the eps gate decides crammed-vs-force on the SAME unchanged
                    // inputs — the recorded tag carries the verdict to the replay.
                    let d0 = abs_max(pc.px[hs] - spx, pc.pz[hs] - spz);
                    let tag: u8 = if is_pass && pc.vid[hs] == self_id {
                        4
                    } else if self_nophys || fl & PF_NOPHYSICS != 0 {
                        5
                    } else if only_players_collide && !self_player && fl & PF_PLAYER == 0 {
                        6
                    } else if fl & PF_PLAYER != 0 && !player_collisions {
                        6
                    } else if d0 < PUSH_EPS {
                        // vanilla crammed branch: 26.3 push(Entity) applies NO
                        // force here (the dd >= 0.01 gate has no else) — but the
                        // counters already moved. Route vanilla to keep the
                        // RNG/counter semantics byte-exact (the L37e contract):
                        // the replay never runs, ok stays false, the mirrors
                        // are untouched, the vanilla body computes everything
                        // including the RNG.
                        crammed = true;
                        break 'detect;
                    } else {
                        8
                    };
                    if diag && out.diag.len() < 128 {
                        let mut mb = [0.0; 6];
                        mb.copy_from_slice(&pc.box6[o..o + 6]);
                        out.diag.push((tag, id, mb));
                    }
                    recs.push(CandRec { id, hs: hs as u32, fl, tag });
                }
            }
        }
        } // if !empty_fast (the b94 empty-cell skip)
    }
    let scan_raw = out.raw;
    pc.replay = recs;
    if crammed {
        out.reason = 2;
        return; // ok stays false -> the caller routes vanilla
    }

    // ---- the apply pass: replay the recorded decisions (the old second
    // scan, minus the scan). Per-pass reset first, exactly like the old
    // apply pass: pc.dx[self] stays unmutated until the tail write, so it
    // is the correct base. ----
    hits_count = 0;
    non_pass = 0;
    ddx = 0.0;
    ddz = 0.0;
    base_dx = pc.dx[self_slot];
    base_dy = pc.dy[self_slot];
    base_dz = pc.dz[self_slot];
    ncol_self = ncol_self_0;
    let mut recs = std::mem::take(&mut pc.replay);
    for r in recs.iter() {
        let id = r.id;
        let hs = r.hs as usize;
        let fl = r.fl;
        let is_pass = fl & PF_PASSENGER != 0;
        match r.tag {
            10 => {
                if diag && out.diag.len() < 128 {
                    let mut mb = [0.0; 6];
                    mb.copy_from_slice(&pc.box6[sc..sc + 6]);
                    out.diag.push((16 | 10, id, mb));
                }
            }
            9 => {
                if diag && out.diag.len() < 128 {
                    out.diag.push((16 | 9, id, [0.0; 6]));
                }
            }
            1 | 2 => {
                if diag && out.diag.len() < 128 {
                    let o = hs * 6;
                    let mut mb = [0.0; 6];
                    mb.copy_from_slice(&pc.box6[o..o + 6]);
                    out.diag.push((16 | r.tag, id, mb));
                }
            }
            3 => {
                // the cap hit still consumed its intersect-pass bookkeeping
                hits_count += 1;
                if !is_pass {
                    non_pass += 1;
                }
                if diag && out.diag.len() < 128 {
                    let o = hs * 6;
                    let mut mb = [0.0; 6];
                    mb.copy_from_slice(&pc.box6[o..o + 6]);
                    out.diag.push((16 | 3, id, mb));
                }
            }
            4 | 5 | 6 => {
                hits_count += 1;
                if !is_pass {
                    non_pass += 1;
                }
                // numCollisions bookkeeping happens BEFORE the gate — a gated
                // candidate still consumes its counter hit (javap 295-319)
                pc.ncol[hs] += 1;
                if out.hits.len() < MAX_PUSH_PAIRS {
                    out.hits.push(id);
                }
                ncol_self += 1;
                if diag && out.diag.len() < 128 {
                    let o = hs * 6;
                    let mut mb = [0.0; 6];
                    mb.copy_from_slice(&pc.box6[o..o + 6]);
                    out.diag.push((16 | r.tag, id, mb));
                }
            }
            8 => {
                hits_count += 1;
                if !is_pass {
                    non_pass += 1;
                }
                pc.ncol[hs] += 1;
                if out.hits.len() < MAX_PUSH_PAIRS {
                    out.hits.push(id);
                }
                ncol_self += 1;
                // ---- Entity.push force math (exact constants) ----
                let o = hs * 6;
                let opx = pc.px[hs];
                let opz = pc.pz[hs];
                let mut dx = opx - spx;
                let mut dz = opz - spz;
                let d0 = abs_max(dx, dz);
                if d0 < PUSH_EPS {
                    // unreachable in the replay (the scan already routed the
                    // tick vanilla on the first crammed pair); kept defensive
                    // so the stage map stays total.
                    if diag && out.diag.len() < 128 {
                        let mut mb = [0.0; 6];
                        mb.copy_from_slice(&pc.box6[o..o + 6]);
                        out.diag.push((16 | 7, id, mb));
                    }
                    continue;
                }
                let d = d0.sqrt();
                dx /= d;
                dz /= d;
                let mut f = 1.0 / d;
                if f > 1.0 {
                    f = 1.0;
                }
                dx *= f;
                dz *= f;
                dx *= PUSH_QUANTUM;
                dz *= PUSH_QUANTUM;
                // this.push(-dx, 0, -dz) when not a vehicle and pushable
                if !self_vehicle && self_pushable {
                    base_dx += -dx;
                    base_dz += -dz;
                    ddx += -dx;
                    ddz += -dz;
                }
                // other.push(dx, 0, dz) when other is not a vehicle — L42:
                // the force is EMITTED for the Java apply loop (the
                // candidate's delta write lands THIS TICK, mirroring
                // vanilla's doPush mutual push); the write's own probe event
                // (the value-carrying capture) re-syncs the mirror before
                // the next kernel read (every dispatch flushes first).
                if fl & PF_VEHICLE == 0 && out.pairs.len() < MAX_PUSH_PAIRS {
                    out.pairs.push((id, dx, dz));
                }
                if diag && out.diag.len() < 128 {
                    let mut mb = [0.0; 6];
                    mb.copy_from_slice(&pc.box6[o..o + 6]);
                    out.diag.push((16 | 8, id, mb));
                }
            }
            _ => {
                // stage 7 never records (the crammed row routes vanilla
                // before the replay exists)
            }
        }
    }
    pc.replay = recs;
    // the old apply pass re-scanned the same cells and re-counted the raw
    // rows — the KPI's raw stays the double-pass count
    out.raw = scan_raw.saturating_mul(2);

    // ADDENDUM-18g — THE R-C ROOT. Vanilla gates the ENTIRE counter body
    // on a non-empty roster: `if (!pushableEntities.isEmpty()) { ...;
    // numCollisions = max(0, nc - maxEC); loop; }` — an EMPTY roster
    // leaves numCollisions UNTOUCHED (no reset). The kernel replayed the
    // reset unconditionally, wiping the ratchet that vanilla's
    // empty-roster ticks preserve: the OFF nc(78) table ratchets
    // 1,2,3,...,18 by t=274 (empty rosters on even ticks, 916's pass ++ on
    // odd ones) while the ON leg oscillated 0->1 (the kernel's own
    // empty 78-pass reset to 0 every tick, 916's serve +1) — flat 1 on
    // the PTRACE. The cap then never bound where vanilla's did and the
    // kernel's t=275 pass served a pair vanilla's cap had excluded (the
    // mobs/mixed/spread seed family). The KPI-18f/18g instrument chain
    // proved the serve set itself is parity-exact (module 3p-3 mapping:
    // the kernel serves at exactly vanilla's overlap ticks {244,245,247,
    // 249,251} and stage-2-drops at {246,248,250}); only the counter
    // writeback diverged. With zero candidates the writeback carries the
    // UNCHANGED real field (a no-op store — vanilla's outcome).
    let ncol_out = if hits_count > 0 { ncol_self } else { real_ncol };

    pc.ncol[self_slot] = ncol_out;
    pc.ncol_tick[self_slot] = tick as u32;
    pc.dx[self_slot] = base_dx;
    pc.dy[self_slot] = base_dy;
    pc.dz[self_slot] = base_dz;
    // the Java writeback (the guard's setDeltaMovement with these exact
    // values) makes the Java field equal the mirror; the write's own
    // probe event (the L42 value-carrying capture) rebases onto the same
    // value (idempotent).
    pc.flags[self_slot] |= PF_NEEDSSYNC;

    out.ok = true;
    out.cramming = cramming > 0 && hits_count > cramming - 1;
    out.non_passengers = non_pass;
    out.ncol = ncol_out;
    out.ddx = ddx;
    out.ddy = 0.0;
    out.ddz = ddz;
    // the FULL current delta rides back for the Java writeback
    out.dx = base_dx;
    out.dy = base_dy;
    out.dz = base_dz;
}

#[inline]
fn abs_max(a: f64, b: f64) -> f64 {
    // Mth.absMax: Math.max(Math.abs(a), Math.abs(b))
    let aa = a.abs();
    let bb = b.abs();
    if aa > bb {
        aa
    } else {
        bb
    }
}

/// L104b: one recorded candidate row of the single-scan replay (see
/// push_tick). `tag` is the row's final stage code (the diag stream's
/// low-nibble vocabulary: 10 self, 9 no-slot, 1 flags, 2 intersect,
/// 3 cap, 4/5/6 gates, 8 served force; 7 never records — the crammed
/// row routes vanilla before the replay exists).
struct CandRec {
    id: i64,
    hs: u32,
    fl: u8,
    tag: u8,
}

/// Outputs of one kernel call (Java reads them back through statics).
#[derive(Default)]
pub struct PushOut {
    pub ok: bool,
    pub cramming: bool,
    pub non_passengers: i32,
    pub ncol: i32,
    /// ADDENDUM-18e: per-candidate intersect diag — (pass, stage, id, mirror
    /// box6) for EVERY raw candidate at the traced id's pass (filled only
    /// when the `diag` param is set; the Java KPI line pairs each mirror box
    /// with the candidate's LIVE box to name the stale member and the
    /// magnitude). Stage codes: 1=flags-drop, 2=intersect-fail, 3=cap-break,
    /// 4=same-vehicle gate, 5=nophys gate, 6=players gate, 7=eps-crammed
    /// route, 8=served pair, 9=no-mirror-slot. Pass: 0=detect, 1=apply
    /// (the low nibble carries the stage, bit 4 the pass tag).
    pub diag: Vec<(u8, i64, [f64; 6])>,
    /// ADDENDUM-18e: the SELF's mirror box at scan time (the KPI header
    /// pairs it with the self's live box — the self publish (1324533)
    /// should keep them equal; verifying costs nothing).
    pub diag_sb: [f64; 6],
    /// ADDENDUM-18f: the scan WALK range — (cx0, cx1, cz0, cz1, ex) with
    /// ex = max_half_span + MARGIN, world packed by the caller (the KPI
    /// header prints it; a world/cell-key mismatch names itself here).
    pub diag_walk: [f64; 6],
    /// full post-tick delta (for the Java writeback)
    pub dx: f64,
    pub dy: f64,
    pub dz: f64,
    /// b94 R5-deep: the EMPTY-CELL fast verdict — zero pushable rows in
    /// the covered cells (the density-gate census already ran); the kernel
    /// served the exact vanilla no-op (the empty roster: numCollisions
    /// untouched per ADDENDUM-18g, the delta unchanged) without walking
    /// the sort caches or the cell queries. The Java belt counts it.
    pub empty: bool,
    /// the delta change contributed this call (diagnostics)
    pub ddx: f64,
    pub ddy: f64,
    pub ddz: f64,
    /// L42: the pushed candidates' (id, ddx, ddz) — the Java apply loop
    /// writes each candidate's delta at push time (the exact vanilla
    /// doPush order); the write's probe event re-syncs the mirror.
    pub pairs: Vec<(i64, f64, f64)>,
    /// ADDENDUM-18: EVERY pre-break candidate — vanilla increments
    /// `entityx.numCollisions++` BEFORE doPush, so the GATED candidates
    /// (same-vehicle, noPhysics, onlyPlayers, vehicle-receiver) still
    /// consume their counter hit. The kernel emitted only the pushed
    /// pairs, so every gated candidate lost its increment and the
    /// entity's numCollisions grew ~10x slower than vanilla — the
    /// maxEntityCollisions cap never bound where vanilla's did (the OFF
    /// nc(78) trace: 2..18 by t=274 vs the kernel's flat 0-1; the mobs
    /// t=275 seed: vanilla's 78-pass broke at post-decay nc=10 >= 8,
    /// the kernel's nc=1 pass served the pair — the seed).
    pub hits: Vec<i64>,
    /// ADDENDUM-18: the scan-stage witnesses (the raw pre-filter candidate
    /// count summed over the pass's cells, and the density-gate rows).
    pub raw: u32,
    pub drows: u32,
    /// ADDENDUM-18: the decline reason for the KPX line (1=density gate,
    /// 2=crammed route; the arena miss is set by n_push itself).
    pub reason: u8,
}

/// The emission cap — matches CeHooks.PUSH_PAIR_CAP (the Java statics are
/// sized to it). The candidate loop already breaks at the
/// maxEntityCollisions cap, so this only guards a pathological config.
pub const MAX_PUSH_PAIRS: usize = 256;

#[cfg(test)]
mod tests {
    use super::*;
    use crate::Aabb;

    // All test entities use the zombie box (0.6 x 1.95 x 0.6). Boxes
    // INTERSECT iff |dx| < 0.6 on X (strict) — tests place candidates
    // within that window.

    fn zbox(x: f64, z: f64) -> Aabb {
        Aabb::new(x - 0.3, 0.0, z - 0.3, x + 0.3, 1.95, z + 0.3)
    }

    fn core_with(id: i64, x: f64, z: f64) -> PushCore {
        let mut pc = PushCore::new();
        pc.upsert(
            id,
            0,
            &zbox(x, z),
            x,
            z,
            0.0,
            0.0,
            0.0,
            PF_PUSHABLE,
            0,
            0,
            0,
        );
        pc
    }

    fn idx_with(id: i64, x: f64, z: f64) -> crate::EntityIndex {
        let mut idx = crate::EntityIndex::new();
        idx.upsert(id, 0, &zbox(x, z));
        idx
    }

    /// Entity.push force math from the 26.3 bytecode: entity 2 at x=0.5
    /// (boxes overlap 0.1): dx=0.5, dz=0 -> d0=0.5 -> d=sqrt(0.5);
    /// dx' = 0.5/sqrt(0.5) = sqrt(0.5); f = min(1/d, 1) = 1 (d<1);
    /// force = sqrt(0.5) * 1 * 0.05000000074505806.
    #[test]
    fn push_force_matches_bytecode_math() {
        // replicate the exact vanilla op sequence: dx = 0.5/sqrt(0.5)
        // (division, not sqrt — one ULP apart), f capped to 1.0
        let sq = 0.5f64 / 0.5f64.sqrt();
        let mut pidx = idx_with(2, 0.5, 0.0);
        let mut pc = core_with(1, 0.0, 0.0);
        pc.upsert(
            2,
            0,
            &zbox(0.5, 0.0),
            0.5,
            0.0,
            0.0,
            0.0,
            0.0,
            PF_PUSHABLE,
            0,
            0,
            0,
        );
        let mut out = PushOut::default();
        let s1 = pc.slot_of(1).unwrap();
        let rn = pc.ncol[s1];
        push_tick(
            &mut pc, &mut pidx, 0, 1, s1, false, false, false, true, 8, 24, 0, 1, rn, false,
            &mut out,
        );
        assert!(out.ok);
        let want = sq * 0.05000000074505806;
        assert!(
            (out.ddx - (-want)).abs() < 1e-18,
            "ddx={} want -{want}",
            out.ddx
        );
        assert_eq!(out.ddz, 0.0);
        // L42: the OTHER's force is EMITTED (the Java apply writes it); the
        // candidate's mirror delta stays untouched (the apply's probe event
        // re-syncs it)
        let s2 = pc.slot_of(2).unwrap();
        assert_eq!(out.pairs.len(), 1, "one emitted pair");
        assert_eq!(out.pairs[0].0, 2, "the candidate's id");
        assert!((out.pairs[0].1 - want).abs() < 1e-18, "the +force on X");
        assert_eq!(out.pairs[0].2, 0.0);
        assert_eq!(pc.dx[s2], 0.0, "the mirror no longer pre-applies");
        // numCollisions advanced on BOTH sides (before doPush)
        assert_eq!(pc.ncol[s2], 1);
        assert_eq!(out.ncol, 1);
        assert!(pc.flags[s1] & PF_NEEDSSYNC != 0);
    }

    /// At the SAME position (d0 = 0 < eps) vanilla's Entity.push takes the
    /// CRAMMED branch: random 0.05 offsets from SHARED_RANDOM (2 draws).
    /// The kernel cannot draw — the detection pass routes the WHOLE tick
    /// vanilla (ok=false) with the mirrors UNTOUCHED; the vanilla body runs
    /// the numCollisions bookkeeping and the crammed push itself.
    #[test]
    fn same_position_eps_routes_vanilla() {
        let mut pidx = idx_with(2, 0.0, 0.0);
        let mut pc = core_with(1, 0.0, 0.0);
        pc.upsert(
            2,
            0,
            &zbox(0.0, 0.0),
            0.0,
            0.0,
            0.0,
            0.0,
            0.0,
            PF_PUSHABLE,
            0,
            0,
            0,
        );
        let mut out = PushOut::default();
        let s1 = pc.slot_of(1).unwrap();
        let rn = pc.ncol[s1];
        push_tick(
            &mut pc, &mut pidx, 0, 1, s1, false, false, false, true, 8, 24, 0, 1, rn, false,
            &mut out,
        );
        assert!(!out.ok, "a crammed pair routes the whole tick vanilla");
        assert_eq!(out.ncol, 0, "no kernel bookkeeping on the routed tick");
        let s2 = pc.slot_of(2).unwrap();
        assert_eq!(pc.ncol[s2], 0, "mirrors untouched on the routed tick");
        assert_eq!(out.ddx, 0.0);
        let s1 = pc.slot_of(1).unwrap();
        assert_eq!(pc.dx[s1], 0.0, "self delta untouched");
        assert_eq!(pc.dx[s2], 0.0, "candidate delta untouched");
    }

    /// The maxEntityCollisions cap: 5 candidates, maxEC=2 -> the two LOWEST
    /// ids get pairs (ID order), all five counted for the audit.
    #[test]
    fn cap_limits_pairs_but_not_audit() {
        let mut pidx = crate::EntityIndex::new();
        let mut pc = core_with(1, 0.0, 0.0);
        for k in 2..7i64 {
            let x = 0.05 * (k - 1) as f64; // 0.05..0.25 — all intersect
            pidx.upsert(k, 0, &zbox(x, 0.0));
            pc.upsert(
                k,
                0,
                &zbox(x, 0.0),
                x,
                0.0,
                0.0,
                0.0,
                0.0,
                PF_PUSHABLE,
                0,
                0,
                0,
            );
        }
        let mut out = PushOut::default();
        let s1 = pc.slot_of(1).unwrap();
        let rn = pc.ncol[s1];
        push_tick(
            &mut pc, &mut pidx, 0, 1, s1, false, false, false, true, 2, 24, 0, 1, rn, false,
            &mut out,
        );
        assert_eq!(out.non_passengers, 5, "all hits audited despite the cap");
        assert_eq!(out.ncol, 2, "the cap stops pair processing at maxEC");
        for k in 2..7i64 {
            let s = pc.slot_of(k).unwrap();
            let want = if k <= 3 { 1 } else { 0 };
            assert_eq!(pc.ncol[s], want, "id {k}");
        }
    }

    /// The cramming audit: 30 hits > cramming-1=23 -> the Java side runs
    /// nextInt(4) + hurtServer. The cap (maxEC=8) does NOT affect the count.
    #[test]
    fn cramming_flag_needs_vanilla_condition() {
        let mut pidx = crate::EntityIndex::new();
        let mut pc = core_with(1, 0.0, 0.0);
        for k in 2..32i64 {
            let x = 0.01 * (k - 1) as f64; // 0.01..0.29 — all intersect
            pidx.upsert(k, 0, &zbox(x, 0.0));
            pc.upsert(
                k,
                0,
                &zbox(x, 0.0),
                x,
                0.0,
                0.0,
                0.0,
                0.0,
                PF_PUSHABLE,
                0,
                0,
                0,
            );
        }
        let mut out = PushOut::default();
        let s1 = pc.slot_of(1).unwrap();
        let rn = pc.ncol[s1];
        push_tick(
            &mut pc, &mut pidx, 0, 1, s1, false, false, false, true, 8, 24, 0, 1, rn, false,
            &mut out,
        );
        assert_eq!(out.non_passengers, 30);
        assert!(out.cramming);
    }

    /// Same-vehicle candidates: numCollisions++ runs (loop body), then
    /// Entity.push returns at isPassengerOfSameVehicle — no force.
    #[test]
    fn same_vehicle_candidate_no_force_but_counters() {
        let mut pidx = idx_with(2, 0.5, 0.0);
        let mut pc = core_with(1, 0.0, 0.0);
        pc.upsert(
            2,
            0,
            &zbox(0.5, 0.0),
            0.5,
            0.0,
            0.0,
            0.0,
            0.0,
            PF_PUSHABLE | PF_PASSENGER,
            1,
            0,
            0,
        );
        let mut out = PushOut::default();
        let s1 = pc.slot_of(1).unwrap();
        let rn = pc.ncol[s1];
        push_tick(
            &mut pc, &mut pidx, 0, 1, s1, false, false, false, true, 8, 24, 0, 1, rn, false,
            &mut out,
        );
        assert_eq!(out.non_passengers, 0, "passengers excluded from the audit");
        assert_eq!(out.ncol, 1, "the loop counted the pair");
        assert_eq!(out.ddx, 0.0, "no force for same-vehicle pairs");
        // ADDENDUM-18: the gated candidate still consumes its REAL counter
        // hit — vanilla's entityx.numCollisions++ precedes the push gates.
        assert_eq!(
            out.hits,
            vec![2i64],
            "the same-vehicle candidate rides the hits emission"
        );
    }

    /// Removed entities can never be pushed (the slot key check).
    #[test]
    fn removed_candidate_never_pushed() {
        let mut pidx = idx_with(2, 0.5, 0.0);
        let mut pc = core_with(1, 0.0, 0.0);
        pc.upsert(
            2,
            0,
            &zbox(0.5, 0.0),
            0.5,
            0.0,
            0.0,
            0.0,
            0.0,
            PF_PUSHABLE,
            0,
            0,
            0,
        );
        pc.remove(2);
        let mut out = PushOut::default();
        let s1 = pc.slot_of(1).unwrap();
        let rn = pc.ncol[s1];
        push_tick(
            &mut pc, &mut pidx, 0, 1, s1, false, false, false, true, 8, 24, 0, 1, rn, false,
            &mut out,
        );
        assert_eq!(out.non_passengers, 0);
        assert_eq!(out.ncol, 0);
    }

    /// Cells are served in the VANILLA scan order: (chunkZ, chunkX,
    /// sectionY, insertion seq). With maxEC=2 and ten same-spot candidates
    /// whose seqs run DESCENDING against their ids, the cap keeps the two
    /// LOWEST SEQs (the vanilla first-candidates), not the lowest ids.
    #[test]
    fn candidates_served_in_vanilla_order() {
        let mut pidx = crate::EntityIndex::new();
        let mut pc = core_with(1, 0.0, 0.0);
        for k in (2..12i64).rev() {
            let x = 0.02 * (k - 1) as f64; // 0.02..0.18 — all intersect
                                           // seq REVERSE of id: vanilla re-appends make seq, not id, the
                                           // order authority
            let seq = (14 - k) as i32;
            pidx.upsert(k, 0, &zbox(x, 0.0));
            pc.upsert(
                k,
                0,
                &zbox(x, 0.0),
                x,
                0.0,
                0.0,
                0.0,
                0.0,
                PF_PUSHABLE,
                0,
                0,
                seq,
            );
        }
        let mut out = PushOut::default();
        let s1 = pc.slot_of(1).unwrap();
        let rn = pc.ncol[s1];
        push_tick(
            &mut pc, &mut pidx, 0, 1, s1, false, false, false, true, 2, 24, 0, 1, rn, false,
            &mut out,
        );
        assert_eq!(out.ncol, 2);
        for k in 2..12i64 {
            let s = pc.slot_of(k).unwrap();
            // lowest seqs = ids 11, 10 (seq 3, 4)
            let want = if k >= 10 { 1 } else { 0 };
            assert_eq!(pc.ncol[s], want, "id {k}");
        }
    }

    /// THE L42 MERGE SCHEME: the kernel EMITS the candidate's force instead
    /// of mutating the mirror; the Java apply's own delta event (the
    /// post-write capture, force included) rebases the mirror onto the
    /// field value. The events drain in capture order and the apply's
    /// event is the entity's last, so a stale pre-apply event cannot erase
    /// anything.
    #[test]
    fn java_delta_event_resyncs_mirror_after_emitted_push() {
        let mut pidx = idx_with(2, 0.5, 0.0);
        let mut pc = core_with(1, 0.0, 0.0);
        pc.upsert(
            2,
            0,
            &zbox(0.5, 0.0),
            0.5,
            0.0,
            0.0,
            0.0,
            0.0,
            PF_PUSHABLE,
            0,
            0,
            0,
        );
        let mut out = PushOut::default();
        let s1 = pc.slot_of(1).unwrap();
        let rn = pc.ncol[s1];
        push_tick(
            &mut pc, &mut pidx, 0, 1, s1, false, false, false, true, 8, 24, 0, 1, rn, false,
            &mut out,
        );
        let s2 = pc.slot_of(2).unwrap();
        assert_eq!(out.pairs.len(), 1, "one emitted pair");
        let want = out.pairs[0].1;
        assert!(want > 0.0);
        assert_eq!(pc.dx[s2], 0.0, "the mirror holds the pre-push field value");
        // the Java apply wrote field = 0 + want; its probe event re-syncs
        pc.set_delta(2, want, 0.0, 0.0);
        assert!((pc.dx[s2] - want).abs() < 1e-18);
        // a LATER Java write (the candidate's own travel tail) rebases again
        pc.set_delta(2, 0.1, -0.0784, 0.0);
        assert!((pc.dx[s2] - 0.1).abs() < 1e-18);
        assert!((pc.dy[s2] - (-0.0784)).abs() < 1e-18);
    }

    /// The density gate: below gate_min rows the kernel declines (ok=false)
    /// without touching any state; at/above it, the tick runs.
    #[test]
    fn density_gate_routes_sparse_worlds() {
        let mut pidx = idx_with(2, 0.5, 0.0);
        let mut pc = core_with(1, 0.0, 0.0);
        pc.upsert(
            2,
            0,
            &zbox(0.5, 0.0),
            0.5,
            0.0,
            0.0,
            0.0,
            0.0,
            PF_PUSHABLE,
            0,
            0,
            0,
        );
        let mut out = PushOut::default();
        let s1 = pc.slot_of(1).unwrap();
        // gate_min=96 with 2 rows -> decline, NO state changes
        let rn = pc.ncol[s1];
        push_tick(
            &mut pc, &mut pidx, 0, 1, s1, false, false, false, true, 8, 24, 96, 1, rn, false,
            &mut out,
        );
        assert!(!out.ok, "sparse world must route vanilla");
        assert_eq!(out.ncol, 0);
        let s2 = pc.slot_of(2).unwrap();
        assert_eq!(pc.ncol[s2], 0, "declined call must not touch mirrors");
        // gate_min=0 -> the tick runs
        let rn = pc.ncol[s1];
        push_tick(
            &mut pc, &mut pidx, 0, 1, s1, false, false, false, true, 8, 24, 0, 1, rn, false,
            &mut out,
        );
        assert!(out.ok);
        assert_eq!(out.ncol, 1);
    }

    /// The dy axis is untouched by pushes (y force is always 0).
    #[test]
    fn dy_untouched() {
        let mut pidx = idx_with(2, 0.5, 0.0);
        let mut pc = core_with(1, 0.0, 0.0);
        let s1 = pc.slot_of(1).unwrap();
        pc.dy[s1] = -0.0784;
        pc.upsert(
            2,
            0,
            &zbox(0.5, 0.0),
            0.5,
            0.0,
            0.03,
            -0.08,
            0.0,
            PF_PUSHABLE,
            0,
            0,
            0,
        );
        let mut out = PushOut::default();
        let s1 = pc.slot_of(1).unwrap();
        let rn = pc.ncol[s1];
        push_tick(
            &mut pc, &mut pidx, 0, 1, s1, false, false, false, true, 8, 24, 0, 1, rn, false,
            &mut out,
        );
        assert_eq!(out.ddy, 0.0);
        let s2 = pc.slot_of(2).unwrap();
        assert_eq!(pc.dy[s2], -0.08);
    }

    /// ADDENDUM-18e: the KPI instrument's Rust contract — with `diag` set,
    /// the pass emits a record per raw candidate across BOTH passes, each
    /// tagged with the stage and the exact mirror box the intersect
    /// compared; diag_sb carries the self's mirror box; with `diag` off the
    /// records stay empty (the hot path is untouched).
    #[test]
    fn diag_records_cover_the_scan_stages() {
        let mut pidx = idx_with(2, 0.5, 0.0);
        let mut pc = core_with(1, 0.0, 0.0);
        // 2 = served pair (boxes overlap, dx=0.5 >= eps)
        pc.upsert(
            2,
            0,
            &zbox(0.5, 0.0),
            0.5,
            0.0,
            0.0,
            0.0,
            0.0,
            PF_PUSHABLE,
            0,
            0,
            0,
        );
        // 3 = intersect-fail: its x0 sits 4e-7 beyond the exact self box
        // (gap 4e-7) but inside the 1e-3 query margin (the f32 superset)
        let b3 = zbox(0.6 + 4e-7, 0.0);
        pidx.upsert(3, 0, &b3);
        pc.upsert(
            3,
            0,
            &b3,
            0.6 + 4e-7,
            0.0,
            0.0,
            0.0,
            0.0,
            PF_PUSHABLE,
            0,
            0,
            0,
        );
        // 4 = flags-drop (spectator)
        let b4 = zbox(0.5, 0.0);
        pidx.upsert(4, 0, &b4);
        pc.upsert(
            4,
            0,
            &b4,
            0.5,
            0.0,
            0.0,
            0.0,
            0.0,
            PF_PUSHABLE | PF_SPECTATOR,
            0,
            0,
            0,
        );
        // 9 = index-only id (never upserted into the push mirror)
        pidx.upsert(9, 0, &zbox(0.5, 0.0));
        let mut out = PushOut::default();
        let s1 = pc.slot_of(1).unwrap();
        let rn = pc.ncol[s1];
        push_tick(
            &mut pc, &mut pidx, 0, 1, s1, false, false, false, true, 8, 24, 0, 1, rn, true,
            &mut out,
        );
        assert!(out.ok);
        let sc = s1 * 6;
        assert_eq!(
            out.diag_sb,
            pc.box6[sc..sc + 6],
            "diag_sb = the self's mirror box6"
        );
        let (mut served, mut ifail, mut fdrop, mut noslot) = (false, false, false, false);
        for &(stage, id, ref mb) in out.diag.iter() {
            assert!(stage >> 4 <= 1, "pass tag only");
            let st = stage & 0xF;
            match (id, st) {
                (2, 8) => {
                    served = true;
                    let o = pc.slot_of(2).unwrap() * 6;
                    assert_eq!(*mb, pc.box6[o..o + 6], "the recorded mirror box is exact");
                }
                (3, 2) => ifail = true,
                (4, 1) => fdrop = true,
                (9, 9) => noslot = true,
                _ => {}
            }
        }
        assert!(served, "the served pair must be recorded (stage 8)");
        assert!(
            ifail,
            "the margin-superset miss must be recorded (stage 2); diag={:?}",
            out.diag
        );
        assert!(fdrop, "the spectator must be recorded (stage 1)");
        assert!(noslot, "the index-only id must be recorded (stage 9)");
        // the diag=off path stays empty
        let mut out2 = PushOut::default();
        push_tick(
            &mut pc, &mut pidx, 0, 1, s1, false, false, false, true, 8, 24, 0, 1, rn, false,
            &mut out2,
        );
        assert!(out2.diag.is_empty());
        assert_eq!(out2.diag_sb, [0.0; 6]);
    }

    /// ADDENDUM-18g — THE R-C ROOT REGRESSION: vanilla gates the
    /// numCollisions reset on a NON-EMPTY roster (`if (!list.isEmpty())
    /// { reset; loop; }`). An empty-roster pass must carry the UNCHANGED
    /// real field in the writeback — the old unconditional reset wiped
    /// the ratchet vanilla's empty-roster ticks preserve (the OFF nc(78)
    /// 1..18 table vs the ON flat 1; the t=275 cap seed).
    #[test]
    fn empty_roster_pass_never_resets_numcollisions() {
        let mut pidx = idx_with(1, 0.0, 0.0);
        let mut pc = core_with(1, 0.0, 0.0);
        let mut out = PushOut::default();
        let s1 = pc.slot_of(1).unwrap();
        // no candidates anywhere near: the roster is empty. The entity's
        // REAL numCollisions (ratcheted by earlier candidate hits) = 5.
        push_tick(
            &mut pc, &mut pidx, 0, 1, s1, false, false, false, true, 8, 24, 0, 1, 5, false,
            &mut out,
        );
        assert!(out.ok, "the kernel serves the pass (density gate passes)");
        assert_eq!(out.ncol, 5, "empty roster: the field rides back UNCHANGED");
        assert_eq!(out.hits.len(), 0);
        assert_eq!(out.pairs.len(), 0);
        // the mirror follows the real field (no reset to 0)
        assert_eq!(pc.ncol[s1], 5);
        // WITH a candidate the reset + cap replay applies as before:
        // real=5, maxEC=8 -> post-decay 0, one candidate -> ncol=1.
        pc.upsert(
            2,
            0,
            &zbox(0.5, 0.0),
            0.5,
            0.0,
            0.0,
            0.0,
            0.0,
            PF_PUSHABLE,
            0,
            0,
            0,
        );
        pidx.upsert(2, 0, &zbox(0.5, 0.0));
        let mut out2 = PushOut::default();
        push_tick(
            &mut pc, &mut pidx, 0, 1, s1, false, false, false, true, 8, 24, 0, 1, 5, false,
            &mut out2,
        );
        assert!(out2.ok);
        assert_eq!(
            out2.ncol, 1,
            "non-empty roster: reset-then-increment as vanilla"
        );
    }
}
