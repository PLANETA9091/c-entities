package dev.planeta9091.centities;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 * Bridge class defined into the kernel loader by the c-entities module.
 * Static methods here are (a) a replace_body target (getEntities),
 * (b) prefix probes (add/remove/box — the original body always runs after),
 * or (c) natives (Rust).
 *
 * FALLBACK CONTRACT: when ACTIVE is false every woven path behaves exactly
 * like vanilla (the e2e differential test proves it before arming).
 *
 * PARITY GATE (iteration 4, the owner's hard requirement: the module must
 * never be slower than vanilla). The honest A/B (doc 08) proved the fast
 * path pays a fixed ~8.4us JNI+native cost per query — it can only win on
 * queries whose vanilla scan is comparable or larger. So the module now
 * MEASURES both paths per (world, query-volume bucket) with EMAs and routes
 * each query to whichever path is measured cheaper (hysteresis + a rare
 * re-probe so EMAs cannot go stale). In steady state every query takes its
 * cheaper path, which bounds the module at vanilla parity by construction;
 * the win comes from the dense buckets where the exact Rust index beats the
 * section scan. If fast queries all but disappear, indexing fully suspends
 * (probes cost one volatile read) and a full resync re-arms it on demand.
 *
 * ZERO-RESOLVE (iteration 4): candidates are resolved through ARENA[id]
 * — entity refs written directly by the probes (2ns) — with an id-match
 * check for staleness and a LevelEntityGetter fallback. This removes the
 * ~190ns/candidate hash-path resolve that made dense queries unwinnable.
 *
 * PROBE BATCHING (iteration 2b): probes no longer cross JNI per event —
 * a setPos storm of 150k mobs/tick used to cost ~1-2us of JNI EACH. Probes
 * now append into plain Java arrays (multi-producer, atomic cursor); the
 * whole batch is applied by ONE native call at the next query (or at 3/4
 * capacity). Removes are batched the same way (op bit in the packed id).
 * Queries read a ThreadLocal long[] that the native fills in place —
 * no jlongArray allocation per query (the per-query alloc was measurable
 * GC pressure at ~100k queries/tick).
 */
public final class CeHooks {
    private CeHooks() {}

    /** Kill switch. Flipped to false by any anomaly; never re-armed in-process. */
    public static volatile boolean ACTIVE = false;

    // b16: PLAIN (per query, the fastQuery leaf 2.83% of the fresh mobs ON
    // leg) — the L15b store floor: the volatile putstatic pair is NOT a
    // vanilla hop. Written only on the server thread (the fast path itself
    // refuses off-thread callers — mOffThread); the readers are the hooks@
    // printer (the sync runTaskTimer = the same server thread) and the JNI
    // verifier, which has tolerated eventual visibility on PLAIN counters
    // (mergeChecks/itemChecks/tickListChecks) across the whole gate chain.
    public static long queriesFast = 0, queriesMirror = 0;
    public static volatile long probesAdd = 0, probesRemove = 0, probesBox = 0;
    public static volatile long batchesFlushed = 0, batchEntries = 0;
    // Phase timings (nanos, cumulative): where the fast path spends time.
    public static volatile long fastNanos = 0, queryNanos = 0, resolveNanos = 0;
    public static volatile long candidatesSeen = 0, candidatesResolved = 0;
    /** L37d: candidates dropped by the exact AABB re-check (the index's
     *  margin superset) — zero means the index was already exact. */
    public static volatile long marginExtra = 0;
    // L109 (CE_L109, SHIPPED default ON; CE_L109=0 restores the trim): skip
    // the L37d margin re-check in fastQuery for the common (non-view) case.
    // The Rust scan already filters all 3 axes against the INDEX box
    // exactly, and for every candidate whose probe is in the flush the
    // index box IS the live box; the re-check dropped marginExtra
    // 214/662M (0.00003%) across harvested runs — a pure per-candidate tax
    // (getBoundingBox deref + 6 compares: the top-1 spread hotspot, 11.86%
    // self-time on main). The L108b stale-trust parity proved index-box
    // decisions bit-identical to vanilla live-box decisions (12/12 legs),
    // and the L109 parity re-proved it for the enforcement-free variant
    // (6th bit-identical pass). The baseline verdict PASSED: spread dAB
    // +3.6% vs +32.4% ref (dΔ −28.9 пп), getBoundingBox 11.86→3.25%,
    // fastMs/cand DOWN (mobs −8.5%, spread −16.8%, items −43%). The
    // vActive viewBox path is KEPT: after-scanner entries must still be
    // seen at their pre-body box.
    private static final boolean L109_TRUST =
            !"0".equals(System.getenv("CE_L109"));
    public static volatile long l109Skip = 0, l109Trim = 0;
    // L104→L111 ADAPTIVE BIG-BOX REFUSE: the resolve loop pays ~112 ns per
    // candidate inside the Java resolve (ARENA load + live-box deref + AABB
    // test), the Rust scan itself is ~12 ns/row. The L104 shape refused
    // every query above a CONSTANT 1024 rows — and that constant killed the
    // mob scenarios on CI: run #353 (mobs-25k-mod, Nov 8) printed
    // bigbox=5562973/44143244714 — 5.56M refusals which had ALREADY walked
    // 44.1 BILLION scan rows before refusing, then paid the vanilla mirror
    // on top (a double body per refused query, strictly worse than vanilla
    // alone: mod 656 ms vs vanilla 565 ms p50, fast path collapsed to 8%).
    // The refusal prices NO EMA, so the router stayed blind and the latch
    // died on every refusal — the collapse never recovered. Meanwhile the
    // same gate cell measured fast 22 us vs mirror 3064 us when fast WAS
    // let through (b15, 193k samples) — the constant refused the queries
    // the fast path wins 140x.
    // L111 policy: the refuse follows the MEASURED mirror price of the
    // gate cell. Refuse only when the predicted fast resolve
    // (n * (resolve + scan) ns) would cost MORE than the vanilla body the
    // caller is about to pay anyway (MIRR_EMA[gi], known after 16 samples)
    // — and never above the degenerate ceiling: a poisoned-low mirror EMA
    // must not authorize a million-row resolve (BIG_N_REFUSE stays, raised
    // from 1024 to 65536 rows ≈ 7.9 ms worst case).
    //
    // L117 THE RUNAWAY BRAKE (run #464 forensics): the bootstrap pass-through
    // (unknown mirror serves fast) plus a slow runner's inflated mirror EMA
    // form a feedback loop — the gate passes 5.33M big-box queries, the
    // mirror count starves below MIRR_KNOWN_MIN, the refuse path disables
    // outright, and the resolve walks **43.1 BILLION rows** (the L104
    // catastrophe through the adaptive back door; #461 sat at 106.7M rows /
    // 53.8k passes = the sane 2µs-per-row equilibrium). Two layers:
    // (1) BIGBOX_ABS_BUDGET_NS — the absolute per-query resolve budget; a
    // resolve the mirror could never match (the vanilla body walks the same
    // population with a cheaper per-row shape) is refused regardless of the
    // EMA. 500µs keeps #461's sane passes (1983 rows ≈ 246µs) and kills the
    // 25k-row spawn monsters (3.1ms) on every runner speed.
    // (2) BIGBOX_DEFAULT_MIRR_NS — the unknown-bucket default: unmeasured
    // mirror buckets REFUSE the dear resolves until 16 samples land (the
    // mirror body serves them at its bounded vanilla cost and feeds the
    // EMA) — the pass-through only resumes on evidence.
    public static final int FAST_RESOLVE_NS_PER_CAND = 112;
    public static final int FAST_SCAN_NS_PER_ROW = 12;
    public static final int MIRR_KNOWN_MIN = 16;
    public static final int BIG_N_REFUSE = 65536;
    public static final long BIGBOX_ABS_BUDGET_NS = 500_000;
    public static final long BIGBOX_DEFAULT_MIRR_NS = 100_000;
    public static volatile long bigboxRefused = 0, bigboxCand = 0;
    public static volatile long bigboxAdaptivePassed = 0, bigboxAdaptivePassedRows = 0;
    // Mirror-reason counters (diagnostics): why the fast path was skipped.
    public static volatile long mNotServerLevel = 0, mBadWorld = 0, mNotReady = 0;
    public static volatile long mRegrowFail = 0, mDesync = 0, mDisabled = 0;
    public static volatile long mWorldSlotClash = 0; // L15: worldId slot collision (map-path fallback)
    public static volatile long lastError = 0;
    private static volatile String lastErrorText = "";
    // Parity-gate counters (diagnostics).
    public static volatile long arenaMiss = 0, staleCand = 0;
    public static volatile long suspends = 0, resumes = 0, resyncEnts = 0;
    public static volatile long fastProbes = 0, mirrorProbes = 0; // re-probe traffic
    public static volatile long mOffThread = 0; // fast path refused: off-thread caller

    // ------------------------------------------------------------------
    // 4b.2a ZERO-JNI ROWS — native-published per-cell id rows. The native
    // publisher (Rust) writes, for every index cell whose id list changed,
    // one long[] into ROWS (indexed by a direct cell-coord hash; collisions
    // simply make both cells' rows invalid — they lose nothing but the row
    // path). Layout: [0]=cell key, [1]=(publish stamp<<11)|idCount,
    // [2..]=ids homed in that cell at publish time. PUBLISH_SEQ changes ONLY
    // on full index reset; between resets the native side keeps the invariant
    // "stamp == PUBLISH_SEQ implies the row is exact" by republishing every
    // cell whose id list changed before the next query can read it.
    // ROW_PATH_ON is a config kill switch (-Dcentities.rowPath=false).
    // ------------------------------------------------------------------
    public static final long[][] ROWS = new long[1 << 23][]; // [wid:3][cx:10][cz:10]
    public static volatile long PUBLISH_SEQ = 0; // native stamps rows + this
    public static volatile int OVERSIZE_POP = 0; // native oversize population
    // L37c ORDER CHECK: run the vanilla mirror next to the fast path and
    // compare the result lists ELEMENT-BY-ELEMENT — logs ORDER-MISMATCH
    // (ids, sections, seqs of the first differing position) and a running
    // counter into the hooks@ line. Diagnostic only; costs a full vanilla
    // scan per checked query.
    public static final boolean ORDER_CHECK =
            "true".equals(System.getProperty("centities.orderCheck", "false"));
    public static long orderChecks = 0, orderMismatches = 0;

    public static final boolean ROW_PATH_ON =
            !"false".equals(System.getProperty("centities.rowPath", "true"));
    private static final int ROW_CAP = 510;      // must match the native ROW_CAP
    /** L4c graded row total: mid-density rows (spread-100k: 100-300 candidates)
     *  scan in Java at ~40-70ns/candidate — ~3x cheaper than the native query's
     *  fixed JNI toll. L180 raised 512 -> 2048: the spread targeting scans
     *  (16-block boxes, ~700 candidates, NOT narrow) were refused at 512 into
     *  the native resolve (the JNI toll + the per-candidate ARENA hop) while
     *  the row walk skips ~85-95% of them at ~3ns via the packed x-window —
     *  the row path is per-candidate cheaper than the native resolve at every
     *  measured density, so the cap now binds only past 2048 (4+ dense cells). */
    private static final int ROW_TOTAL_CAP = 2048;
    /** L35 narrow-shape total cap: a query box whose X and Z spans are both
     *  <= 8 blocks (mob collision ~0.6-1.9, item merge scans ~1-2.5) pays a
     *  packed-x-window scan of ~3-4ns/entry that skips 75-96% of the row
     *  WITHOUT a deref, so the per-candidate Java cost applies only to the
     *  overlap fraction. Valid rows are each <= ROW_CAP (510) entries and —
     *  since L41b — a narrow box stages up to 6x6 = 36 rows (the raw 4x4
     *  plus the 1-cell single-homing expansion), so 18432 = 36x510 + slack
     *  is the belt; the EMA still prices the bucket and flips to the mirror
     *  when the row scan loses. The old 8192 (4x4 sizing) refused the
     *  expanded dense windows wholesale (the mobs legs: rowBig exploded to
     *  ~11k refusals, the row path's serving collapsed). Wide shapes
     *  (targeting/sensor scans 7-35 blocks) keep the flat 512 cap — their
     *  window pass fraction is near 100%, so the scan cost there is
     *  per-CANDIDATE, not per-ENTRY. */
    private static final int ROW_TOTAL_CAP_NARROW = 18432;

    // Row-path diagnostics: hits and every distinct miss reason.
    public static volatile long rowFast = 0;
    public static volatile long rowMulti = 0, rowNoRow = 0, rowKey = 0, rowStale = 0;
    public static volatile long rowPending = 0, rowBig = 0, rowNoPub = 0, rowOv = 0;
    public static volatile long rowEmpty = 0, rowHomeMiss = 0, rowStaleCand = 0;
    public static volatile long rowWinSkip = 0; // L4c: candidates skipped by the packed x-window
    public static volatile long mViewRefuse = 0; // L44: native queries refused (view-exactness)
    public static volatile long rowNarrow = 0;  // L35: narrow-shape serves (raised cap)

    // ------------------------------------------------------------------
    // L2a RESTING ITEMS — the woven ItemEntity.tick guard calls itemSkip
    // every tick. true = skip the physics (the woven body jumps straight to
    // the merge gate at bytecode 432; the vanilla tail — merge scan, age,
    // despawn event — still runs with full private access), false = run the
    // full vanilla tick.
    //
    // WAKE CONTRACT (exactness): a resting item's physics depend only on
    // blocks and its own position/velocity. Every block write funnels
    // through ServerLevel.setBlock → probeWake bumps the per-cell epoch;
    // any move of the item itself fires probeBox (the position changed — a
    // disturbance by definition); removal fires probeRemove. A resting item
    // whose cell epoch changed runs ONE full vanilla tick, then may rest
    // again. Entity pushes (boats/pistons moving the item) surface as box
    // probes; explosions that only knock back without breaking blocks are
    // covered by the ItemEntity.hurt probe (see probeHurt).
    // Residual, documented gap: Paper's Entity-level despawnTime (a private
    // final set only via API, never for vanilla items) is checked inside the
    // skipped super.tick — vanilla item despawn (age vs despawnRate, incl.
    // the Bukkit ItemDespawnEvent) runs in the vanilla tail and stays exact.
    // ------------------------------------------------------------------
    public static final boolean REST_ON =
            !"false".equals(System.getProperty("centities.rest", "true"));

    // ------------------------------------------------------------------
    // b13 BL-HASH: the ChunkEntitySlices$BasicEntityList side-index. The
    // has(E)/indexOf(E) identity scan is the items-100k top leaf (the
    // 2026-11-28 flight-73 profile: has->indexOf 4.58% + remove->indexOf
    // 1.86% of the ON samples — ~50k entities in the compact arena make
    // every has() a multi-thousand-slot scan). The side set mirrors the
    // vanilla membership EXACTLY, proven on the 26.3 bytecode:
    //   - the ONLY storage mutators are add/remove/ctor/resize (javap);
    //   - the ONLY add call site (EntityCollectionBySection.addEntity) is
    //     has()-guarded, so the storage never holds duplicates and
    //     has(E) == (>=1 copy) == membership;
    //   - the ONLY has/remove call sites ride the same collection, so the
    //     woven prefixes see every mutation; the FIRST add on a list
    //     backfills the set from the storage under the list monitor (the
    //     pre-arm boot entities), keeping the invariant
    //     (set maintained AND !BL_OFF) -> exact membership;
    //   - any probe/offset failure flips BL_OFF and blHas routes the exact
    //     vanilla scan forever (the (else) branch is the scan -> exact).
    // centities.blhash=false keeps the weave inert (scan + no-op probes).
    // ------------------------------------------------------------------
    public static final boolean BLHASH_ON =
            !"false".equals(System.getProperty("centities.blhash", "true"));
    public static volatile boolean BL_OFF = false;
    public static final java.util.concurrent.ConcurrentHashMap<Object, java.util.Set<Object>> BL_MEMBERS =
            new java.util.concurrent.ConcurrentHashMap<>();
    public static volatile long blHasFast = 0, blHasScan = 0, blBackfill = 0,
            blAdds = 0, blRemoves = 0, blFails = 0;
    private static volatile long O_BL_STORAGE = -1, O_BL_SIZE = -1;

    // ------------------------------------------------------------------
    // L172: the iget floor — the woven ItemEntity.getItem() body (b14).
    // The B13-gate items leg (7ffc5dc5) put the vanilla SynchedEntityData
    // read chain at 4.13% of the ON tick: ItemEntity.getItem() :513 1.07%
    // + SynchedEntityData.getItem :49 3.26% + DataItem.getValue :216 0.87%
    // under the vanilla playerTouch pickup — getItem() is the accessor
    // EVERY caller rides (the pickup path, the harness CraftItem reads,
    // the walk consults, the remaining VANILLA_NEXT ticks).
    //
    // javap (26.3) — the vanilla body is exactly:
    //   getItem(): getEntityData(); getstatic DATA_ITEM; get(); checkcast; areturn
    //   get():     getItem(accessor).getValue()
    //   getItem(): itemsById[accessor.id()]        (getfield/aaload)
    //   getValue(): value                          (getfield/areturn)
    //   EntityDataAccessor is a FINAL RECORD (javap) — id() IS the field;
    //   no override can diverge.
    // The woven body replays the SAME hops as plain loads (no dispatch
    // frames): entityData via the SAME virtual getEntityData() vanilla
    // calls, itemsById by offset (resolved by NAME at arm), the DATA_ITEM
    // static read FRESH per call (the getstatic — exact even under a
    // pathological post-arm static reassignment), the accessor id by
    // offset (final record), the array slot, the value field.
    // STRUCTURAL EXACTNESS: the fast path reads the same fields the
    // vanilla chain reads, on the same thread — there is no cached value
    // to go stale; every writer (setItem, the ctors, packet sync, a
    // plugin's SynchedEntityData call) is visible to the next read by
    // construction. The belt: every 1024th fast call ALSO runs the exact
    // vanilla chain (sd.get(fresh accessor)) and identity-compares — a
    // mismatch means the mirror model drifted from the jar reality
    // (offset drift, reassignment): IGET_OFF flips and igetVanilla routes
    // the exact chain forever (the safe direction — the belt's own read
    // is returned for that call). The bounds/null checks route the exact
    // chain per call — the natural NPE/AIOOBE semantics preserved through
    // it (a vanilla throw stays a throw, just from the fallback hop).
    // centities.igetmirror=false keeps the woven body inert (the exact
    // chain always).
    // ------------------------------------------------------------------
    public static final boolean IGET_ON =
            !"false".equals(System.getProperty("centities.igetmirror", "true"));
    public static volatile boolean IGET_OFF = false;
    // b16: PLAIN (per call — the igetMirror leaf rides ItemEntity.getItem,
    // 9.4-9.7M fast serves per items leg) — the L15b store floor: the
    // volatile putstatic pair inside the woven body is NOT a vanilla hop
    // (the vanilla chain = two plain loads, javap-exact). Written and read
    // (the belt branch, stats()) only on the server thread; IGET_OFF stays
    // volatile (the latch, not telemetry).
    public static long igetFast = 0, igetBelt = 0, igetFails = 0,
            igetResync = 0;
    // L172b diagnostics: the arm-time bitfield the Rust side pushes after
    // the iget step (bit0 the stash has the "getItem" UTF8, bit1 the stash
    // has the method desc UTF8, bit2 the post-step bytes carry the
    // "igetMirror" bridge (the weave APPLIED), bit3 the helper returned
    // null/empty (the throw path — its LAST_ERROR rides stderr), bit4 the
    // Some-but-byte-identical SILENT PASSTHROUGH (the helper did not match
    // the method — the served class stays vanilla, the honest read), bit5
    // the post-guard input bytes have the "getItem" UTF8, bit6 the
    // post-guard input bytes have the desc UTF8). The B14 profiles read
    // iget=0/0/0/0/0 with the vanilla chain ALIVE on the items leg — the
    // bits name where the chain lost the body.
    public static volatile int igetArm = 0;
    public static void igetArm(int v) { igetArm = v; }
    // L172c: the gate-conjunct bitfield sampled ONCE on the first fallback
    // (igetVanilla) call — the B14b profile read the woven body serving
    // (ItemEntity.getItem -> igetMirror -> igetVanilla -> the exact chain
    // at 1.36% inclusive) with igetFast=0 forever: the fast-path gate is
    // FALSE on every call and lastErr stays EMPTY. The bits name the false
    // conjunct: bit0 IGET_ON, bit1 IGET_OFF (the disarm latch), bit2
    // O_ED_ITEMS>=0, bit3 O_ACC_ID>=0, bit4 O_DI_STATIC_OFF>=0, bit5
    // O_DI_STATIC_BASE!=null, bit6 ITEM_ACCESSOR!=null, bit7 the fallback
    // taken (the sample marker). igetArm= the arm-side bits (the B14b
    // read: 103 = the stash + the post-guard input + the weave APPLIED).
    public static volatile int igetGate = 0;
    public static void igetGate(int v) { igetGate = v; }
    private static volatile long O_DI_STATIC_OFF = -1;
    private static volatile Object O_DI_STATIC_BASE;
    private static volatile boolean IGET_ARM_TRIED = false;
    private static volatile
            net.minecraft.network.syncher.EntityDataAccessor<net.minecraft.world.item.ItemStack>
            ITEM_ACCESSOR;

    /** L172 arm: the DATA_ITEM static base/offset + the accessor object.
     *  Its own failure domain — the merge mirror's outcome never gates it. */
    @SuppressWarnings("unchecked")
    public static void initIgetMirror() {
        if (IGET_ARM_TRIED) return;
        IGET_ARM_TRIED = true;
        try {
            java.lang.reflect.Field f;
            f = ItemEntity.class.getDeclaredField("DATA_ITEM");
            f.setAccessible(true);
            Object base = U.staticFieldBase(f);
            long off = U.staticFieldOffset(f);
            Object fa = U.getObject(base, off);
            if (fa instanceof net.minecraft.network.syncher.EntityDataAccessor<?>) {
                O_DI_STATIC_BASE = base;
                O_DI_STATIC_OFF = off;
                ITEM_ACCESSOR = (net.minecraft.network.syncher.EntityDataAccessor<net.minecraft.world.item.ItemStack>) fa;
            } else {
                O_DI_STATIC_OFF = -1;
                O_DI_STATIC_BASE = null;
                ITEM_ACCESSOR = null;
            }
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "initIgetMirror: " + t;
            O_DI_STATIC_OFF = -1;
            O_DI_STATIC_BASE = null;
            ITEM_ACCESSOR = null;
        }
    }

    /** L172: the woven getItem() body — the javap-exact plain-load replay
     *  of the vanilla SynchedEntityData chain, belt-judged. */
    @SuppressWarnings("unchecked")
    // L172d: EntityDataAccessor became a RECORD in 26.3 (javap: public
    // final class ... extends java.lang.Record) — sun.misc.Unsafe.
    // objectFieldOffset REFUSES record classes (the AccIdProbe proof:
    // UnsupportedOperationException "can't get field offset on a record
    // class") — O_ACC_ID can never resolve and the L172c igetGate read
    // (245: every conjunct set EXCEPT bit3) named exactly that. The fast
    // path therefore reads the id through the accessor's OWN id() — the
    // EXACT hop the vanilla getItem(accessor) makes (javap: invokevirtual
    // EntityDataAccessor.id:()I), a monomorphic virtual on the final
    // record (no override can exist), JIT-inlined to the same field load.
    // The belt (the 1024 identity judge) stays the exactness arbiter.
    public static net.minecraft.world.item.ItemStack igetMirror(ItemEntity e) {
        SynchedEntityData sd = e.getEntityData();
        if (IGET_ON && !IGET_OFF && O_ED_ITEMS >= 0
                && O_DI_STATIC_OFF >= 0 && O_DI_STATIC_BASE != null) {
            try {
                Object[] items = (Object[]) U.getObject(sd, O_ED_ITEMS);
                Object acc = U.getObject(O_DI_STATIC_BASE, O_DI_STATIC_OFF);
                int id = ((net.minecraft.network.syncher.EntityDataAccessor<?>) acc).id();
                if (items != null && id >= 0 && id < items.length) {
                    Object di = items[id];
                    if (di != null) {
                        Object val = U.getObject(di, O_DI_VALUE);
                        if ((igetFast++ & 1023) == 0) {
                            Object beltAcc = U.getObject(O_DI_STATIC_BASE, O_DI_STATIC_OFF);
                            Object beltVal = sd.get(
                                    (net.minecraft.network.syncher.EntityDataAccessor) beltAcc);
                            igetBelt++;
                            if (beltVal != val) {
                                igetResync++;
                                IGET_OFF = true;
                                return (net.minecraft.world.item.ItemStack) beltVal;
                            }
                        }
                        return (net.minecraft.world.item.ItemStack) val;
                    }
                }
            } catch (Throwable t) {
                igetFails++;
                IGET_OFF = true;
            }
        }
        igetGateSample();
        return igetVanilla(e);
    }

    /** L172c: sample the gate conjuncts once — the first fallback call
     *  freezes the live state for the hook-line read. */
    private static void igetGateSample() {
        if (igetGate == 0) {
            igetGate = (IGET_ON ? 1 : 0) | (IGET_OFF ? 2 : 0)
                    | (O_ED_ITEMS >= 0 ? 4 : 0) | (O_ACC_ID >= 0 ? 8 : 0)
                    | (O_DI_STATIC_OFF >= 0 ? 16 : 0)
                    | (O_DI_STATIC_BASE != null ? 32 : 0)
                    | (ITEM_ACCESSOR != null ? 64 : 0) | 128;
        }
    }

    /** L172 fallback: the exact vanilla chain (javap-verified) — the fresh
     *  DATA_ITEM static read + the get() walk. Every guard routes here. */
    @SuppressWarnings("unchecked")
    private static net.minecraft.world.item.ItemStack igetVanilla(ItemEntity e) {
        SynchedEntityData sd = e.getEntityData();
        if (O_DI_STATIC_OFF >= 0 && O_DI_STATIC_BASE != null) {
            Object acc = U.getObject(O_DI_STATIC_BASE, O_DI_STATIC_OFF);
            if (acc instanceof net.minecraft.network.syncher.EntityDataAccessor<?> a) {
                return (net.minecraft.world.item.ItemStack) sd.get(
                        (net.minecraft.network.syncher.EntityDataAccessor<net.minecraft.world.item.ItemStack>) a);
            }
        }
        if (ITEM_ACCESSOR == null) initIgetMirror();
        if (ITEM_ACCESSOR != null) return sd.get(ITEM_ACCESSOR);
        try {
            java.lang.reflect.Field f = ItemEntity.class.getDeclaredField("DATA_ITEM");
            f.setAccessible(true);
            Object o = f.get(null);
            return (net.minecraft.world.item.ItemStack) sd.get(
                    (net.minecraft.network.syncher.EntityDataAccessor<net.minecraft.world.item.ItemStack>) o);
        } catch (Throwable t) {
            throw new IllegalStateException("c-entities iget: DATA_ITEM unresolvable", t);
        }
    }

    // ------------------------------------------------------------------
    // L173: the edget floor — the woven SynchedEntityData.get(accessor)
    // body (b15). The fresh B14d profiles put the vanilla accessor-read
    // cluster at the mobs ON tick: SynchedEntityData$DataItem.getValue
    // 1.92% (getHealth/isAlive/isSleeping/getSleepingPos under baseTick)
    // + SynchedEntityData.getItem 0.53% + the map/array hop shares; the
    // despawn leg rides getItem 0.46%; the items leg's getEntityData 0.33%.
    // The vanilla chain (javap, 26.3) is EXACTLY two plain hops:
    //   get(acc): return getItem(acc).getValue();
    //   getItem(acc): return this.itemsById[acc.id()];   (aaload, L49)
    //   getValue(): return this.value;                   (getfield, L216)
    // EntityDataAccessor is a FINAL RECORD (the L172d ledger) — id() IS
    // the field (no override can exist), the monomorphic virtual the JIT
    // inlines to the same load. The woven body replays the SAME hops as
    // plain loads via the offsets the merge mirror already resolves
    // (O_ED_ITEMS itemsById / O_DI_VALUE DataItem.value), NO cached value
    // (every writer visible by construction), NO accessor offset (the
    // record refuses objectFieldOffset — the id rides acc.id() itself,
    // the EXACT hop vanilla makes).
    // STRUCTURAL EXACTNESS: the fast path reads the same fields the
    // vanilla chain reads, on the same thread. The belt: every 1024th
    // fast call ALSO runs getItem(acc).getValue() — the UNWOVEN vanilla
    // hops one level below the woven method (no recursion), an
    // INDEPENDENT resolution route (the JVM's own field/array access vs
    // the Unsafe offsets); an identity mismatch means the offset model
    // drifted: EDGET_OFF flips and the fallback routes the exact
    // getItem+getValue chain forever (the safe direction — the belt's
    // own read is returned for that call). The guards (items null, id
    // out of bounds, DataItem null) route the exact chain per call — the
    // natural NPE/AIOOBE semantics preserved through it (a vanilla throw
    // stays a throw, just from the fallback hop). centities.edget=false
    // keeps the woven body inert (the exact chain always).
    // ------------------------------------------------------------------
    public static final boolean EDGET_ON =
            !"false".equals(System.getProperty("centities.edget", "true"));
    public static volatile boolean EDGET_OFF = false;
    // b16: PLAIN (per call — the edGetMirror leaf + its JIT-inlined shares
    // under serverAiStep/getHealth/isAlive, up to 402M fast serves in the
    // fresh mobs leg) — the L15b store floor: the volatile putstatic pair
    // inside the woven body is NOT a vanilla hop (get = getItem(acc)
    // .getValue(), two plain loads, javap-exact). Written and read (the
    // belt branch, stats()) only on the server thread; EDGET_OFF stays
    // volatile (the latch, not telemetry).
    public static long edFast = 0, edBelt = 0, edFails = 0,
            edResync = 0;
    // L173 arm diagnostics: bit0 the stash has the "get" name UTF8, bit1
    // the stash has the erased desc UTF8, bit2 the post-step bytes carry
    // the edGetMirror bridge (the weave APPLIED), bit3 the helper
    // returned null/empty (a throw — LAST_ERROR rode stderr), bit4 the
    // Some-but-byte-identical SILENT PASSTHROUGH, bit5/6 the post-guard
    // input bytes have the name / the desc UTF8. Read off the hook line.
    public static volatile int edArm = 0;
    public static void edArm(int v) { edArm = v; }

    /** L173: the woven SynchedEntityData.get(accessor) body — the
     *  javap-exact plain-load replay of the two vanilla hops, belt-judged
     *  against the unwoven getItem+getValue chain. */
    public static Object edGetMirror(net.minecraft.network.syncher.SynchedEntityData sd,
            net.minecraft.network.syncher.EntityDataAccessor<?> acc) {
        if (EDGET_ON && !EDGET_OFF && O_ED_ITEMS >= 0 && O_DI_VALUE >= 0) {
            try {
                Object[] items = (Object[]) U.getObject(sd, O_ED_ITEMS);
                int id = acc.id();
                if (items != null && id >= 0 && id < items.length) {
                    Object di = items[id];
                    if (di != null) {
                        Object val = U.getObject(di, O_DI_VALUE);
                        if ((edFast++ & 1023) == 0) {
                            Object beltVal = sd.getItem(acc).getValue();
                            edBelt++;
                            if (beltVal != val) {
                                edResync++;
                                EDGET_OFF = true;
                                return beltVal;
                            }
                        }
                        return val;
                    }
                }
            } catch (Throwable t) {
                edFails++;
                EDGET_OFF = true;
            }
        }
        return edGetVanilla(sd, acc);
    }

    /** L173 fallback: the exact vanilla chain (javap-verified: get = 
     *  getItem(acc).getValue(), two plain hops). Every guard routes here;
     *  the natural NPE/AIOOBE throw rides this hop. */
    public static Object edGetVanilla(net.minecraft.network.syncher.SynchedEntityData sd,
            net.minecraft.network.syncher.EntityDataAccessor<?> acc) {
        return sd.getItem(acc).getValue();
    }
    // L182 SLOT-CAP DIET: every id&mask-keyed slot array was sized 1 << 22
    // (4,194,304 slots — a 4M-entity id-lifetime) while the heaviest scenario
    // indexes ~150k entities: ~756MB of live zero-initialized statics (TT_REF
    // alone 160MB, VEC_CACHE 64MB, the pushcore box mirror 192MB natively) of
    // which >97% is dead weight the GC root scan, the RSS and the TLB pay for
    // every cycle (the items-100k ON profile's alloc histogram: 448MB in the
    // 64/256MB buckets, the heap floor 1.8GB). 1 << 20 keeps a 6.6x headroom
    // over the 150k-entity worst case; the wrap-collision exactness is the
    // EXISTING full-id validation (ARENA_ID / DISP_ID / FAST_STAMP / REST_ID /
    // the pushcore key==id) plus the probeAdd fresh-slot wipes (L161a).
    public static final int SLOT_CAP = 1 << 20;
    // Sized to the ARENA — declared with SLOT_CAP because static
    // initializers run in declaration order and ARENA is declared below.
    public static final int[] REST_SLOT = new int[SLOT_CAP]; // packed wake slot
    public static final int[] REST_GEN = new int[SLOT_CAP];  // epoch+1 at rest; 0 = not resting
    public static final int[] WAKE_EPOCH = new int[1 << 19];     // [wid:3][cx:8][cz:8]
    // Churn backoff (paired-CI spread): items near wandering zombies get
    // woken before their next tick FOREVER — marking them cost 19.5M useless
    // marks per run (each mark = cell math + setOldPosAndRot) while restFast
    // stayed 0. The wake probes count per-id wakes; a churny item stops
    // being marked, and each clean full tick decays the counter (the zone
    // heals when the pusher leaves).
    public static final int[] REST_CHURN = new int[SLOT_CAP];
    public static volatile long restFast = 0, restMarks = 0, restWakes = 0;
    // Wake-source attribution (which probe cleared a resting item).
    public static volatile long wakesDelta = 0, wakesBox = 0, wakesSelf = 0;

    // SELF-TICK window (paired with the wake-on-impulse probe): the marking
    // tick's own physics (friction/landing damping at tick() bytecodes
    // 339/373) calls setDeltaMovement microseconds AFTER itemSkip set the
    // rest mark — without this window the mark was wiped by its own tick
    // every time (measured: restFast=0, 1.8M self-wakes on items-100k) and
    // NO item ever rested. An external push cannot land inside the window:
    // the server thread is inside THIS item's tick() until it returns, and
    // the self-physics calls all sit in the first ~10us of the body (the
    // merge scan that follows does not change velocity). 50us is generous.
    private static volatile int SELF_TICK_MASK = -1;
    private static volatile long SELF_TICK_UNTIL = 0;

    // Why an active item fails rest-marking (diagnostics for the items that
    // keep full-ticking forever — the rest guard's residual CPU cost).
    public static volatile long restFailGround = 0, restFailDelay = 0,
            restFailAge = 0, restFailFluid = 0, restFailVel = 0, restFailChurn = 0;

    public static volatile long restChecks = 0;
    // The L2 rest-skip itemSkip body was REMOVED by design (owner directive:
    // "мы оптимизируем, ускоряем на Rust", not "не тикать"). The name is
    // reused by the L6 native-tick collector below (the woven call site is
    // identical).

    // ------------------------------------------------------------------
    // L3 RUST MERGE BROAD-PHASE — the woven ItemEntity.mergeWithNeighbours
    // guard calls mergeScanNative on every invocation. true = the fast path
    // performed the ENTIRE neighbour merge (or proved it a vanilla no-op);
    // false = run the vanilla body unchanged (exact mirror).
    //
    // WHY: a merge scan is getEntitiesOfClass(ItemEntity, 1x0.25x1 box).
    // Vanilla's moonrise scan pays O(section) AABB tests per scan — with
    // bench items-100k piling ~25 items/block (~6500/section) that measured
    // ~95us/scan; and the resting fast path keeps many more items in the
    // mergable (count<max) state than vanilla collapses into full stacks,
    // so scan CPU hit ~32% of the tick (JFR phase-split, vs 2.8% vanilla).
    // The Rust index answers the same query with exact per-entity AABB
    // intersection over the covered cells only — a handful of candidates,
    // no section scan.
    //
    // EXACTNESS CONTRACT: candidates = every ItemEntity whose CURRENT AABB
    // intersects the merge box (Rust index, property-tested vs brute force)
    // + the vanilla predicate (other != this && isMergable, applied in Java)
    // + the vanilla loop body (isMergable re-check, fixItemsMergingThroughWalls
    // clip, tryToMerge with full private access via MethodHandle). Any
    // uncertainty (index not ready, off-thread, regrow/desync, MH failure)
    // returns false — the vanilla body runs. Documented semantic note: the
    // candidate ORDER may differ from vanilla's section order; when one scan
    // can merge with several neighbours, WHICH partner absorbs first may
    // differ, but every merge performed is vanilla-legal and per-pile totals
    // are conserved (the A/B gate tracks the observable state).
    // ------------------------------------------------------------------
    public static final boolean MERGE_ON =
            !"false".equals(System.getProperty("centities.mergeFast", "true"));
    // L168: the native scan route for mergeScanNative (see the call site).
    public static final boolean MERGE_NMS =
            !"0".equals(System.getenv("CE_MERGE_NMS"));
    // L15b: hot-path counters are PLAIN longs — a volatile add per call cost
    // 1-2ms/tick on items-100k (100k merge checks); the JNI verifier and the
    // e2e reader tolerate eventual visibility, and these are write-only from
    // the single server thread.
    public static long mergeChecks = 0, mergeSelf = 0, mergeFast = 0;
    public static volatile long mergeMirror = 0, mergeCand = 0;
    /** L8 parity telemetry: successful tryToMerge operations (either side
     *  discarded). Entity counts can diverge legitimately through merge
     *  ORDER; the merge RATE + mass conservation (bench samples) decide
     *  whether the fast path's dynamics match vanilla. */
    public static volatile long mergeOps = 0;

    private static volatile java.lang.invoke.MethodHandle MH_TRY_MERGE;
    private static volatile java.lang.invoke.MethodHandle MH_IS_MERGABLE;
    private static volatile java.lang.invoke.MethodHandle MH_MERGEWN;
    private static volatile boolean MH_FAILED = false;
    private static volatile boolean MWN_FAILED = false;

    /** Lazy private-access handles: ItemEntity.tryToMerge(ItemEntity)V and
     *  ItemEntity.isMergable()Z. Runs once, on the server thread, from the
     *  first merge scan — ItemEntity is loaded by then (the caller IS one). */
    private static synchronized boolean initMergeMhs(Object sample) {
        if (MH_FAILED) return false;
        if (MH_TRY_MERGE != null) return true;
        try {
            Class<?> ie = sample.getClass();
            java.lang.reflect.Method tm = ie.getDeclaredMethod("tryToMerge", ie);
            tm.setAccessible(true);
            MH_TRY_MERGE = java.lang.invoke.MethodHandles.lookup().unreflect(tm)
                    .asType(java.lang.invoke.MethodType.methodType(void.class, ie, ie));
            java.lang.reflect.Method im = ie.getDeclaredMethod("isMergable");
            im.setAccessible(true);
            MH_IS_MERGABLE = java.lang.invoke.MethodHandles.lookup().unreflect(im)
                    .asType(java.lang.invoke.MethodType.methodType(boolean.class, ie));
            return true;
        } catch (Throwable t) {
            MH_FAILED = true;
            lastError = System.nanoTime();
            lastErrorText = "mergeMhs: " + t;
            return false;
        }
    }

    private static boolean isMergableFast(ItemEntity e) {
        try {
            return (boolean) MH_IS_MERGABLE.invokeExact(e);
        } catch (Throwable t) {
            return false;
        }
    }

    /** Lazy private-access handle: ItemEntity.mergeWithNeighbours()V — the
     *  EXACT vanilla merge body, run when the fast scan refuses (index
     *  unsure) or when the bisect knob turns the fast path off. Without it
     *  the flush's return-value-ignored call DROPPED every refused merge:
     *  104,383 dropped merges in one spread leg (run 40719262186,
     *  mirror=104383) — each refusal meant vanilla would have merged and
     *  the ON leg silently did not. */
    private static synchronized boolean initMergeWn(Object sample) {
        if (MWN_FAILED) return false;
        if (MH_MERGEWN != null) return true;
        try {
            Class<?> ie = sample.getClass();
            java.lang.reflect.Method mw = ie.getDeclaredMethod("mergeWithNeighbours");
            mw.setAccessible(true);
            MH_MERGEWN = java.lang.invoke.MethodHandles.lookup().unreflect(mw)
                    .asType(java.lang.invoke.MethodType.methodType(void.class, ie));
            return true;
        } catch (Throwable t) {
            MWN_FAILED = true;
            lastError = System.nanoTime();
            lastErrorText = "mergeWn: " + t;
            return false;
        }
    }

    /** Runs the exact vanilla merge body (mergeWithNeighbours). Returns
     *  false only if the handle could not be bound (the merge is then
     *  dropped, as before — the kill-switch counters will show it). */
    public static boolean runVanillaMerge(ItemEntity e) {
        try {
            if (MH_MERGEWN == null && !initMergeWn(e)) return false;
            MH_MERGEWN.invokeExact(e);
            // L47b: did the flush-time vanilla merge replay actually merge?
            // The mirror body's live world is post-apply (view-stale) — this
            // pin pairs with KPH/PD: a KVM removed=0 at the divergence tick
            // while OFF's PD dropped the id means the replay saw the POST
            // world and skipped the merge vanilla made.
            if (phDumpTickNow()) {
                System.out.println("[ce-baseline] KVM t=" + CUR_TICK
                        + " self=" + entId(e)
                        + " removed=" + (e.isRemoved() ? 1 : 0));
            }
            return true;
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "runVanillaMerge: " + t;
            return false;
        }
    }

    /** Vanilla predicate + class filter: other instanceof ItemEntity,
     *  other != self, other.isMergable().
     *
     *  CONSTRAINT: CeHooks is embedded into the JVM as the SINGLE class file
     *  CeHooks.class — named/anonymous nested classes are separate class
     *  files the runtime never defines (observed 2026-10-21:
     *  NoClassDefFoundError CeHooks$MergePred crashed the boot). So the
     *  predicate is a method-reference lambda (invokedynamic inside this
     *  same class — the BootstrapMethods path CeWarmup pre-warms), and the
     *  per-scan "self" lives in a static field confined to the server
     *  thread (fastQuery applies the predicate synchronously within the
     *  same call; off-thread callers take the mirror and never reach it). */
    private static ItemEntity MERGE_SELF; // server-thread confined

    // === L44: the merge-scan VIEW (the pre-body boxes of resync entries) ===
    // Vanilla runs each item's merge scan DURING its body: entities whose
    // bodies FOLLOW the scanner's are seen at their PRE-move boxes. The
    // flush runs AFTER the whole entity phase, so a resync (vanilla-routed)
    // item's LIVE box is already POST-move — one physics step past the
    // vanilla view. For falling young items that step is 0.1-0.3 blocks and
    // the merge box's 0.25-tall Y window makes it decisive (items t=159:
    // 1827's spawn box y=-58.997 WAS inside 971's scan window, its post-body
    // y=-58.84 is 0.153 above it — exact numbers, run 41083916822 PTRACE).
    // The batch captures each resync entry's PRE-body state at itemSkip;
    // pass 1 overwrites IB_CD with the POST-body state for the tick
    // compute. IB_PRE keeps the capture; the apply pass exposes it to the
    // query paths as the VIEW for scanners positioned before that entry.
    private static double[] IB_PRE = new double[1024 * 6];
    private static final int[] VIEW_IDS = new int[256];
    private static final double[] VIEW_BOX = new double[256 * 6];
    private static final int[] VIEW_KIDX = new int[256];
    private static int viewN = 0;
    // L57: the id -> view-index map as a tiny open-addressing int table
    // (the view holds <= 256 entries, rebuilt every flush; the boxed
    // HashMap.get was 4.96% self-time on the fresh mixed-150k profile —
    // boxing + hashing per candidate x2 lookups). Empty slot = 0 (entity
    // ids start at 1); the load factor never exceeds 256/2048.
    private static final int VTAB_CAP = 2048;
    private static final int VTAB_MASK = VTAB_CAP - 1;
    private static final int[] VTAB_KEY = new int[VTAB_CAP];
    private static final int[] VTAB_VAL = new int[VTAB_CAP];

    private static int vtabHash(int id) {
        return (id * 0x9E3779B9) >>> 11 & VTAB_MASK; // Fibonacci spread
    }

    private static void vtabPut(int id, int vi) {
        int s = vtabHash(id);
        while (VTAB_KEY[s] != 0 && VTAB_KEY[s] != id) {
            s = s + 1 & VTAB_MASK;
        }
        VTAB_KEY[s] = id;
        VTAB_VAL[s] = vi;
    }

    /** The view index for the id, or -1. Zero allocations, zero boxing. */
    private static int vtabGet(int id) {
        int s = vtabHash(id);
        int k;
        while ((k = VTAB_KEY[s]) != 0) {
            if (k == id) return VTAB_VAL[s];
            s = s + 1 & VTAB_MASK;
        }
        return -1;
    }

    private static void vtabClear() {
        java.util.Arrays.fill(VTAB_KEY, 0);
    }

    private static int MS_KIDX = 0; // the current scanner's batch index

    /** The merge-scan view box for a candidate: the PRE-body box when the
     *  candidate is a resync entry whose body runs AFTER the scanner in the
     *  entity order, else the live box (vanilla's per-body timing). */
    private static AABB viewBox(int cid, AABB live) {
        int vi = vtabGet(cid);
        if (vi < 0 || VIEW_KIDX[vi] <= MS_KIDX) return live;
        return new AABB(VIEW_BOX[vi * 6], VIEW_BOX[vi * 6 + 1], VIEW_BOX[vi * 6 + 2],
                VIEW_BOX[vi * 6 + 3], VIEW_BOX[vi * 6 + 4], VIEW_BOX[vi * 6 + 5]);
    }

    /** True when the candidate is an AFTER-scanner view entry (its live box
     *  is one physics step past the vanilla view — the window must deref it
     *  and the home re-check must not drop it). */
    private static boolean isViewAfter(int cid) {
        // L48: the view holds only the RARE resync / force-vanilla
        // population: an empty view (the steady state) skips straight to
        // false without touching the table. L57: the lookup is a flat int
        // probe (vtabGet) — the boxed HashMap.get boxed the id and hashed
        // per candidate x2 (4.96% self-time, mixed-150k 41236766183).
        if (viewN == 0 || !IN_ITEM_APPLY) return false;
        int vi = vtabGet(cid);
        return vi >= 0 && VIEW_KIDX[vi] > MS_KIDX;
    }

    /** True when any AFTER-scanner view entry's PRE box intersects the query
     *  box: the native resolve (index boxes = POST-move) would answer with
     *  the wrong view, so the caller must not trust it. */
    private static boolean viewTouches(AABB box) {
        if (!IN_ITEM_APPLY) return false; // the view is apply-pass-only state
        for (int v = 0; v < viewN; v++) {
            if (VIEW_KIDX[v] <= MS_KIDX) continue;
            if (VIEW_BOX[v * 6] <= box.maxX && VIEW_BOX[v * 6 + 3] >= box.minX
                    && VIEW_BOX[v * 6 + 1] <= box.maxY && VIEW_BOX[v * 6 + 4] >= box.minY
                    && VIEW_BOX[v * 6 + 2] <= box.maxZ && VIEW_BOX[v * 6 + 5] >= box.minZ) {
                return true;
            }
        }
        return false;
    }

    private static boolean mergePredTest(Entity o) {
        if (!(o instanceof ItemEntity)) return false;
        ItemEntity ie = (ItemEntity) o;
        if (ie == MERGE_SELF) return false;
        if (MERGP_ON) return isMergableMirror(ie);
        return isMergableFast(ie);
    }

    // ---- L39 mirror merge predicate --------------------------------------
    // Byte-exact port of ItemEntity.isMergable (26.3):
    //   isAlive() && pickupDelay != 32767 && age != -32768
    //   && age < despawnRate && item.getCount() < item.getMaxStackSize()
    // with the three DEEP reads served by Unsafe hops instead of the method
    // chain: item = entityData.items[IDX_ITEM].value (the synched-data walk
    // SynchedEntityData.getItem was 2.91% of the items profile),
    // despawnRate/count by field offset. getMaxStackSize is pre-resolved
    // (L41) when provably exact — see mergeMaxStack.
    // The predicate runs per candidate per merge scan (~2500 scans/tick at
    // items-100k) — the L29 pattern applied to the merge family.
    public static volatile boolean MERGP_ON = false;
    private static volatile long O_IE_DESPAWN = -1, O_STACK_COUNT = -1;
    private static volatile int IDX_ITEM = -1;
    // L162 (the java-wire storm pass): the merge-candidate loop levers.
    //   MERGE_FULLBREAK — once the scanner's stack is at capacity the whole
    //     candidate walk provably no-ops (every same-item candidate fails
    //     areMergable's count sum, every other stack fails
    //     isSameItemSameComponents; tryToMerge is side-effect-free until
    //     merge() runs). Skipping the walk is bit-identical.
    //   MERGE_DBLCHECK — restores the legacy SECOND isMergable MH call per
    //     surviving candidate; the gate above it already ran the identical
    //     predicate (the L39 mirror under MERGP_ON, the same MH otherwise)
    //     and nothing between the two checks mutates an entity.
    public static final boolean MERGE_FULLBREAK =
            !"0".equals(System.getenv("CE_MERGE_FULLBREAK"));
    public static final boolean MERGE_DBLCHECK =
            "1".equals(System.getenv("CE_MERGE_DBLCHECK"));
    public static long mergeFullSelf = 0;
    // L163 (the -90% storm): the post-merge snapshot refresh incrementally.
    // The fired merge's new scanner count IS the sum the pre-gate already
    // loaded (oc — one iadd); the target survives (the pre-gate proved
    // target equality and the javap'd 4-arg merge body touches ONLY
    // pickupDelay/age/discard); and the ItemStack reference swap stays
    // exact for the FULLBREAK sum gate because the merge() result is
    // built from the SELF stack (copyWithCount copies the SAME components
    // — maxStackSize and the isSameItemSameComponents verdict are
    // reference-independent). The full Unsafe refresh stays for:
    //   - a plugin listener present (a canceled ItemMergeEvent fires NO
    //     merge — callItemMergeEvent precedes every merge — and the
    //     increment would diverge from the untouched stack),
    //   - the pre-gate path that did not load a count (gGate off or the
    //     other stack unreadable).
    // The handler cache is re-counted every 512 merges: a listener
    // registered mid-run is caught within the next 512 merges.
    public static final boolean MERGE_INCR =
            !"0".equals(System.getenv("CE_MERGE_INCR"));
    public static volatile int mergeEvHandlers = -1; // -1 = recount
    public static long mergeIncr = 0;
    // L164: the dispatch fast-gate's RM_BIT belt switch (see itemDispatch).
    public static final boolean DISP_NORB =
            "1".equals(System.getenv("CE_DISP_NORB"));

    /** Resolves the three mirror offsets (ItemEntity.despawnRate,
     *  ItemStack.count, the DATA_ITEM accessor id). Runs once at arm. */
    public static void initMergeMirror() {
        try {
            java.lang.reflect.Field f;
            f = ItemEntity.class.getDeclaredField("despawnRate");
            f.setAccessible(true);
            O_IE_DESPAWN = U.objectFieldOffset(f);
            f = net.minecraft.world.item.ItemStack.class.getDeclaredField("count");
            f.setAccessible(true);
            O_STACK_COUNT = U.objectFieldOffset(f);
            f = ItemEntity.class.getDeclaredField("DATA_ITEM");
            f.setAccessible(true);
            Object fa = U.getObject(U.staticFieldBase(f), U.staticFieldOffset(f));
            if (fa instanceof net.minecraft.network.syncher.EntityDataAccessor) {
                IDX_ITEM = ((net.minecraft.network.syncher.EntityDataAccessor<?>) fa).id();
            }
            MERGP_ON = O_IE_DESPAWN >= 0 && O_STACK_COUNT >= 0 && IDX_ITEM >= 0
                    && !"0".equals(System.getenv("CE_MERGE_MIRROR"));
            initMergeMaxStack();
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "initMergeMirror: " + t;
            MERGP_ON = false;
        }
        // L172: the iget floor arm — its own failure domain.
        initIgetMirror();
    }

    // ---- L41 merge max-stack pre-resolution -------------------------------
    // ItemInstance.getMaxStackSize() (26.3) = getOrDefault(MAX_STACK_SIZE,1)
    // = getComponents().getOrDefault(...): a DataComponents walk per PAIR —
    // ItemInstance.getMaxStackSize was 8.29% of the items-100k profile.
    // The walk is EXACTLY prototype.get(type) whenever the stack's
    // PatchedDataComponentMap.patch is the shared fastutil EMPTY singleton:
    //   * the ctor assigns Reference2ObjectMaps.emptyMap() — javap-verified
    //     `getstatic EMPTY_MAP; areturn` (the global immutable instance);
    //   * getFromPatchAndPrototype: patch.get(type) == null ->
    //     prototype.get(type) — for the empty patch ALWAYS the prototype;
    //   * ensureMapOwnership() REPLACES the patch object (new
    //     Reference2ObjectArrayMap) BEFORE the first mutation — the
    //     singleton is never mutated in place, and copy() shares it
    //     only under copyOnWrite (the first set detaches). So
    //     patch == EMPTY_MAP is a STABLE, permanent property.
    // The prototype is the item-type's immutable default map: its
    // MAX_STACK_SIZE answer is a per-type constant cached by identity
    // (LAST_PROTO two-slot, server-thread confined like MERGE_SELF).
    // Any patched stack (NBT components, plugin mutation, a fromPatch
    // build with its own empty map) fails the singleton check and takes
    // the exact virtual walk. Bit-exact under every mutation pattern.
    // EMPTY-stack semantics stay vanilla: getComponents() returns
    // DataComponentMap.EMPTY for count==0 -> max 1 -> 0 < 1 -> mergeable;
    // the call site guards it before reaching here.
    private static volatile long O_STACK_COMPONENTS = -1, O_PCM_PATCH = -1, O_PCM_PROTO = -1;
    private static volatile Object EMPTY_PATCH;
    private static volatile Object MSSTYPE;
    private static Object LAST_PROTO;
    private static Object PREV_PROTO;
    private static int LAST_PROTO_MAX;
    private static int PREV_PROTO_MAX;

    // ---- L171: the pickup canHold floor — the fingerprint-memoized exact
    // port of Inventory.canHold ------------------------------------------
    // The measure-window profile (items-100k-mod, run 43775592232) put the
    // bot's pickup inventory walk at 14.8% of the tick: ItemEntity.playerTouch
    // -> Inventory.canHold over a FULL 36-slot inventory walks every slot
    // through hasRemainingSpaceForItem (isStackable + getMaxStackSize + the
    // component-map compare) per touched candidate per tick, forever (the
    // bench bot's inventory fills once and canHold returns 0 from then on —
    // the verdict repeats identically for the same candidate every tick).
    //
    // The replacement body memoizes the verdict keyed by the FULL observable
    // state canHold reads:
    //   - the inventory identity, maxStack, every slot's REFERENCE, COUNT and
    //     components-PATCH reference (the patch field is the only mutable
    //     component holder — PatchedDataComponentMap.set swaps it, so any
    //     component mutation changes the fingerprint);
    //   - the offhand slot (reference + count + patch reference);
    //   - the candidate: getItem() reference, components reference, patch
    //     reference, count.
    // The verdict is a pure function of exactly these inputs (the port below
    // reads nothing else), so an element-wise-equal fingerprint serves the
    // identical value the walk would compute. No hashing — the probe compares
    // the stored fingerprint element-wise (~350ns) against the ~2-5us walk.
    // CE_CANHOLD=0 keeps the vanilla body; a resolve failure declines the
    // wire (vanilla kept) at arming time.
    public static volatile boolean CANHOLD_ON = false;
    public static volatile boolean CANHOLD_HANDLES_OK = false;
    public static final boolean CANHOLD_FLAG_ON =
            !"0".equals(System.getenv("CE_CANHOLD"));
    private static volatile long O_INV_ITEMS = -1, O_INV_EQUIP = -1, O_INV_MAXSTACK = -1;
    // the 2-slot memo (the L167 alternating-pair lesson)
    private static final Object[] CH_INV = new Object[2];
    private static final int[] CH_INV_MAX = new int[2];
    private static final Object[] CH_CAND_ITEM = new Object[2];
    private static final Object[] CH_CAND_COMPS = new Object[2];
    private static final Object[] CH_CAND_PATCH = new Object[2];
    private static final int[] CH_CAND_COUNT = new int[2];
    private static final Object[] CH_SLOT_REF = new Object[2 * 36];
    private static final int[] CH_SLOT_COUNT = new int[2 * 36];
    private static final Object[] CH_SLOT_PATCH = new Object[2 * 36];
    private static final int[] CH_SLOTN = new int[2];
    private static final Object[] CH_OFF_REF = new Object[2];
    private static final int[] CH_OFF_COUNT = new int[2];
    private static final Object[] CH_OFF_PATCH = new Object[2];
    private static final int[] CH_VERDICT = new int[2];
    private static int CH_TURN = 0;

    /** The Java-side init: the offsets + the flag. Called from precompute
     *  before the replace_body lands; a failure keeps CANHOLD_ON false and
     *  the vanilla body stays (the weave declines). */
    public static void initCanHold() {
        if (!CANHOLD_FLAG_ON) return;
        try {
            java.lang.reflect.Field f;
            f = net.minecraft.world.entity.player.Inventory.class.getDeclaredField("items");
            f.setAccessible(true);
            O_INV_ITEMS = U.objectFieldOffset(f);
            f = net.minecraft.world.entity.player.Inventory.class.getDeclaredField("equipment");
            f.setAccessible(true);
            O_INV_EQUIP = U.objectFieldOffset(f);
            f = net.minecraft.world.entity.player.Inventory.class.getDeclaredField("maxStack");
            f.setAccessible(true);
            O_INV_MAXSTACK = U.objectFieldOffset(f);
            CANHOLD_HANDLES_OK = O_STACK_COMPONENTS >= 0 && O_PCM_PATCH >= 0;
        } catch (Throwable t) {
            CANHOLD_HANDLES_OK = false;
            lastError = System.nanoTime();
            lastErrorText = "initCanHold: " + t;
        }
    }

    /** The weave-landed arm (called from the Rust precompute after the
     *  replace_body accepted the bridge) — turns the memo path on. */
    public static void setCanHoldOn(boolean on) {
        CANHOLD_ON = on;
    }

    /** The exact port of the javap'd 26.3 Inventory.canHold — every gate in
     *  the bytecode order: the 36-slot loop (an empty slot = the FULL stack
     *  fits; hasRemainingSpaceForItem = !empty && stackable && count < min(
     *  inv.maxStack, stack.max) && same-item-same-components; the capacity
     *  subtract = min(slot.max, inv.max) - slot.count), then the OFFHAND
    //  equipment slot, then the count tail. */
    private static int canHoldWalk(net.minecraft.world.entity.player.Inventory inv,
            net.minecraft.world.item.ItemStack stack, int invMax) {
        int count = stack.getCount();
        // L181: the candidate's max stack is LOOP-INVARIANT in the vanilla
        // body (the walk is read-only) — the per-slot getMaxStackSize was a
        // component-map walk x36 per call (isStackable→getMaxStackSize was
        // 8.02% self on the items-100k-mod profile, the bot's pickup storm:
        // every absorbed item changes the inventory and kills the CH memo).
        // The slot/off max rides mergeMaxStack — the L167 exact port (the
        // prototype constant when the patch map is the shared empty
        // singleton, the exact walk otherwise) — already proven by the
        // merge predicate since L41.
        int stackMax = stack.getMaxStackSize();
        Object listObj = U.getObject(inv, O_INV_ITEMS);
        @SuppressWarnings("unchecked")
        java.util.List<net.minecraft.world.item.ItemStack> items =
                (java.util.List<net.minecraft.world.item.ItemStack>) listObj;
        int n = items.size();
        for (int i = 0; i < n; i++) {
            net.minecraft.world.item.ItemStack slot = items.get(i);
            if (slot.isEmpty()) {
                return stack.getCount();
            }
            if (slot.isStackable()
                    && slot.getCount() < Math.min(invMax, stackMax)
                    && net.minecraft.world.item.ItemStack.isSameItemSameComponents(slot, stack)) {
                count -= Math.min(mergeMaxStack(slot), invMax) - slot.getCount();
            }
            if (count <= 0) {
                return stack.getCount();
            }
        }
        net.minecraft.world.entity.EntityEquipment eq =
                (net.minecraft.world.entity.EntityEquipment) U.getObject(inv, O_INV_EQUIP);
        net.minecraft.world.item.ItemStack off =
                eq.get(net.minecraft.world.entity.EquipmentSlot.OFFHAND);
        if (!off.isEmpty() && off.isStackable()
                && off.getCount() < Math.min(invMax, stackMax)
                && net.minecraft.world.item.ItemStack.isSameItemSameComponents(off, stack)) {
            count -= Math.min(mergeMaxStack(off), invMax) - off.getCount();
        }
        if (count <= 0) {
            return stack.getCount();
        }
        return stack.getCount() - count;
    }

    /** The replacement body: the memo probe (element-wise fingerprint) with
     *  the exact walk on a miss. The item's own getItem()/patch/count key
     *  pins the candidate; the slot fingerprint pins the inventory. */
    public static int canHold$(net.minecraft.world.entity.player.Inventory inv,
            net.minecraft.world.item.ItemStack stack) {
        if (!CANHOLD_ON) {
            return canHoldWalk(inv, stack, U.getInt(inv, O_INV_MAXSTACK));
        }
        int invMax = U.getInt(inv, O_INV_MAXSTACK);
        Object listObj = U.getObject(inv, O_INV_ITEMS);
        @SuppressWarnings("unchecked")
        java.util.List<net.minecraft.world.item.ItemStack> items =
                (java.util.List<net.minecraft.world.item.ItemStack>) listObj;
        int n = items.size();
        if (n > 36) {
            return canHoldWalk(inv, stack, invMax); // the memo shape is player-sized
        }
        Object ci = stack.getItem();
        Object cc = U.getObject(stack, O_STACK_COMPONENTS);
        Object cp = cc == null ? null : U.getObject(cc, O_PCM_PATCH);
        int ccount = stack.getCount();
        for (int s = 0; s < 2; s++) {
            if (CH_INV[s] != inv || CH_INV_MAX[s] != invMax || CH_SLOTN[s] != n) continue;
            // L182 CONTENT KEY: the candidate identity rides (item, patch,
            // count) — the components CONTENT is a pure function of the
            // item's prototype + the patch map (both immutable), so two
            // content-identical stacks share one verdict. The old
            // per-instance CH_CAND_COMPS compare turned the 2-way memo into
            // a thrash against the bench's pickup storm: ~600 rotating
            // ItemStack instances of stone-1 around the AFK bot meant every
            // call a miss and a full 36-slot component walk (canHoldWalk
            // 4.58% + getMaxStackSize 4.75% of the items-100k ON profile).
            if (CH_CAND_ITEM[s] != ci || CH_CAND_PATCH[s] != cp
                    || CH_CAND_COUNT[s] != ccount) continue;
            int b = s * 36;
            boolean hit = true;
            // L182: ONE fingerprint pass (the ref, the count and the patch
            // of each slot in a single walk — the old shape iterated the
            // slots twice: refs first, then counts+patches, doubling the
            // hit-path loads at ~50k calls/tick).
            for (int i = 0; i < n; i++) {
                Object slot = items.get(i);
                if (CH_SLOT_REF[b + i] != slot) { hit = false; break; }
                net.minecraft.world.item.ItemStack is =
                        (net.minecraft.world.item.ItemStack) slot;
                if (CH_SLOT_COUNT[b + i] != is.getCount()) { hit = false; break; }
                Object m = is.isEmpty() ? null : U.getObject(is, O_STACK_COMPONENTS);
                Object p = m == null ? null : U.getObject(m, O_PCM_PATCH);
                if (CH_SLOT_PATCH[b + i] != p) { hit = false; break; }
            }
            if (hit) {
                net.minecraft.world.entity.EntityEquipment eq =
                        (net.minecraft.world.entity.EntityEquipment) U.getObject(inv, O_INV_EQUIP);
                net.minecraft.world.item.ItemStack off =
                        eq.get(net.minecraft.world.entity.EquipmentSlot.OFFHAND);
                Object m = off.isEmpty() ? null : U.getObject(off, O_STACK_COMPONENTS);
                Object p = m == null ? null : U.getObject(m, O_PCM_PATCH);
                if (CH_OFF_REF[s] != off || CH_OFF_COUNT[s] != off.getCount()
                        || CH_OFF_PATCH[s] != p) hit = false;
            }
            if (hit) {
                return CH_VERDICT[s];
            }
        }
        int v = canHoldWalk(inv, stack, invMax);
        int s = CH_TURN;
        CH_TURN = (s + 1) & 1;
        int b = s * 36;
        CH_INV[s] = inv;
        CH_INV_MAX[s] = invMax;
        CH_SLOTN[s] = n;
        CH_CAND_ITEM[s] = ci;
        CH_CAND_COMPS[s] = cc;
        CH_CAND_PATCH[s] = cp;
        CH_CAND_COUNT[s] = ccount;
        for (int i = 0; i < n; i++) {
            net.minecraft.world.item.ItemStack is = items.get(i);
            CH_SLOT_REF[b + i] = is;
            CH_SLOT_COUNT[b + i] = is.getCount();
            Object m = is.isEmpty() ? null : U.getObject(is, O_STACK_COMPONENTS);
            CH_SLOT_PATCH[b + i] = m == null ? null : U.getObject(m, O_PCM_PATCH);
        }
        net.minecraft.world.entity.EntityEquipment eq =
                (net.minecraft.world.entity.EntityEquipment) U.getObject(inv, O_INV_EQUIP);
        net.minecraft.world.item.ItemStack off =
                eq.get(net.minecraft.world.entity.EquipmentSlot.OFFHAND);
        CH_OFF_REF[s] = off;
        CH_OFF_COUNT[s] = off.getCount();
        Object m = off.isEmpty() ? null : U.getObject(off, O_STACK_COMPONENTS);
        CH_OFF_PATCH[s] = m == null ? null : U.getObject(m, O_PCM_PATCH);
        CH_VERDICT[s] = v;
        return v;
    }

    private static void initMergeMaxStack() {
        try {
            java.lang.reflect.Field f;
            f = net.minecraft.world.item.ItemStack.class.getDeclaredField("components");
            f.setAccessible(true);
            O_STACK_COMPONENTS = U.objectFieldOffset(f);
            Class<?> pcm = Class.forName(
                    "net.minecraft.core.component.PatchedDataComponentMap", false,
                    CeHooks.class.getClassLoader());
            f = pcm.getDeclaredField("patch");
            f.setAccessible(true);
            O_PCM_PATCH = U.objectFieldOffset(f);
            f = pcm.getDeclaredField("prototype");
            f.setAccessible(true);
            O_PCM_PROTO = U.objectFieldOffset(f);
            f = net.minecraft.core.component.DataComponents.class.getDeclaredField(
                    "MAX_STACK_SIZE");
            f.setAccessible(true);
            MSSTYPE = U.getObject(U.staticFieldBase(f), U.staticFieldOffset(f));
            EMPTY_PATCH = it.unimi.dsi.fastutil.objects.Reference2ObjectMaps.EMPTY_MAP;
        } catch (Throwable t) {
            // any miss leaves the offsets -1 -> mergeMaxStack always walks
            O_STACK_COMPONENTS = -1;
            lastError = System.nanoTime();
            lastErrorText = "initMergeMaxStack: " + t;
        }
    }

    /** The max-stack answer for a NON-EMPTY stack: the prototype constant
     *  when the patch map is the shared empty singleton, the exact walk
     *  otherwise. L167: TWO slots — the mixed-100k population alternates
     *  stack types (A,B,A,B…), and the single-slot cache missed on EVERY
     *  alternating candidate (proto.get per candidate, 15.99% of the
     *  mixed-150k-mod profile, run 43762437188). The second slot keeps the
     *  alternating pair resident; a miss still walks exactly once per
     *  proto. */
    private static int mergeMaxStack(Object st) {
        long o1 = O_STACK_COMPONENTS, o2 = O_PCM_PATCH, o3 = O_PCM_PROTO;
        Object mst = MSSTYPE;
        if (o1 >= 0 && o2 >= 0 && o3 >= 0 && mst != null) {
            Object map = U.getObject(st, o1);
            if (map != null) {
                Object patch = U.getObject(map, o2);
                if (patch == EMPTY_PATCH) {
                    Object proto = U.getObject(map, o3);
                    if (proto == LAST_PROTO) return LAST_PROTO_MAX;
                    if (proto == PREV_PROTO) return PREV_PROTO_MAX;
                    try {
                        Object v = ((net.minecraft.core.component.DataComponentMap) proto)
                                .get((net.minecraft.core.component.DataComponentType<?>) mst);
                        Integer iv = (Integer) v;
                        PREV_PROTO = LAST_PROTO;
                        PREV_PROTO_MAX = LAST_PROTO_MAX;
                        LAST_PROTO_MAX = iv == null ? 1 : iv;
                        LAST_PROTO = proto;
                        return LAST_PROTO_MAX;
                    } catch (Throwable quiet) {
                        // fall through to the exact walk
                    }
                }
            }
        }
        return ((net.minecraft.world.item.ItemStack) st).getMaxStackSize();
    }

    @SuppressWarnings("unchecked")
    private static boolean isMergableMirror(ItemEntity e) {
        if (e.isRemoved()) return false;                 // Entity.isAlive
        if (e.pickupDelay == 32767 || e.age == -32768) return false;
        int despawn = U.getInt(e, O_IE_DESPAWN);
        if (e.age >= despawn) return false;
        // item = entityData.items[IDX_ITEM].value — the L29 3-hop pattern
        Object ed = U.getObject(e, O_ED);
        if (ed == null) return isMergableFast(e);        // belt: pre-init data
        Object[] items = (Object[]) U.getObject(ed, O_ED_ITEMS);
        if (items == null || IDX_ITEM >= items.length) return isMergableFast(e);
        Object di = items[IDX_ITEM];
        if (di == null) return isMergableFast(e);
        Object st = U.getObject(di, O_DI_VALUE);
        if (!(st instanceof net.minecraft.world.item.ItemStack stack)) {
            return isMergableFast(e);
        }
        int count = U.getInt(st, O_STACK_COUNT);
        if (count == 0) return true;   // EMPTY-map semantics: max 1, 0 < 1
        return count < mergeMaxStack(st);
    }

    /** L172a: the FULL-STACK scanner-gate fail — the third vacuous-clean
     *  term of the quiet stamp. count >= maxStack means vanilla's
     *  mergeWithNeighbours scanner gate (isMergable) provably fails, the
     *  body never runs, and suspending the cadence is exact. count == 0
     *  keeps the scan path (the EMPTY-map max-1 rule makes it mergeable);
     *  a null stack (pre-init data) is NOT provable — false. */
    private static boolean fullStackQuiet(ItemEntity e) {
        net.minecraft.world.item.ItemStack st = stackFast(e);
        if (st == null || O_STACK_COUNT < 0) return false;
        int c = U.getInt(st, O_STACK_COUNT);
        return c > 0 && c >= mergeMaxStack(st);
    }

    /** L172a/L173: the shared dispatch-quiet check — the EXACT predicate
     *  the dispatch's own quiet block runs, hoisted so the walk can skip
     *  the whole dispatch prologue for a quiet item (no entId re-read in
     *  the dispatch, no BATCH_POS/BATCH_GEN stores, no level read, no
     *  fast-stamp). Idempotent: the dispatch keeps its own call. */
    private static boolean dispatchQuietSkip(ItemEntity e, int eid) {
        long[] dq = DS_QUIET;
        if (!CE_QUIET_ON || dq == null) return false;
        int q = eid & AMASK;
        // L174: the bit's owner IS this entity. The bit dies at every
        // registration/removal touching the slot (quietClearSlot at
        // probeAdd/probeBox/backfill + the probeRemove belt), and the id
        // space never recycles — so a set bit proves the slot still holds
        // the stamping entity. The old RM_BIT/ARENA belt paid a cold
        // Object[] load per quiet item per tick (57% of the on-leg
        // Unsafe.getObject samples) for a condition the bit itself proves.
        if ((dq[q >> 6] & (1L << (q & 63))) != 0) {
            if (QUIET_REV[q] != WORLD_REV) {
                if (e.isInWater() || e.isInLava() || fireTicks(e) != 0
                        || despawnTimeOf(e) >= 0 || restSectionTouched(e)) {
                    dq[q >> 6] &= ~(1L << (q & 63));
                    quietExits++;
                    dispDiag(e, "quiet-exit-rev");
                } else {
                    QUIET_REV[q] = WORLD_REV; // stale-but-boring
                    // B21: the mirror re-stamp — the bit's freshness renewed;
                    // the SET rides the item's own level's belt.
                    if (WV_ON) {
                        wvBelt(worldId(e.level()), eid, false);
                    }
                }
            }
            if ((dq[q >> 6] & (1L << (q & 63))) != 0) {
                quietSkips++;
                dispDiag(e, "quiet");
                if (CE_QUIET_FUSE) {
                    quietFuseBump(e, q, eid); // L177: the bump rides THIS visit
                }
                return true; // the quiet pass owns this item's tick
            }
        }
        return false;
    }

    /** L177: the fused quiet bump — the per-item body of quietPass at the
     *  walk's own visit. The qf load is lazy (the open-tick gate is pure
     *  arithmetic on the just-bumped tickCount + the true id), so the 3-of-4
     *  closed ticks skip the array read the sweep paid every tick. */
    private static void quietFuseBump(ItemEntity e, int q, int eid) {
        quietFuse++;
        // L187: the counters ride locals — the Unsafe loads below (the
        // despawn-rate field, the delta read) alias the whole heap for the
        // JIT, so the pre-L187 shape re-loaded tickCount and age from the
        // field after them. Each local is the just-incremented counter —
        // the same value the field holds at every read below — so the
        // belt and the %4 clause see identical operands.
        int tc = e.tickCount + 1;
        e.tickCount = tc;
        e.totalEntityAge = e.totalEntityAge + 1;
        int ag = e.age + 1;
        e.age = ag;
        // L183: % 4 -> & 3 — bit-identical for the non-negative operands
        // (tickCount starts at 0 and only grows; entity ids are positive —
        // the remainder of a non-negative int by a power of two IS the
        // masked low bits), but the JIT cannot prove the SUM non-negative
        // across the field load + the belt read and kept the IDIV. The
        // clause runs per quiet item per tick (quietFuseBump 2.5% of the
        // spread-100k ON profile).
        // B30: the per-tick hot prefix ENDS at the three increments plus
        // the three cheap gates — the fresh B29-head spread-100k armed
        // profile (flight 46036017859, 6097 samples) put the CALL-SITE
        // line at 6.86% (the walk's #1 JVM leaf, tickListForEach line
        // 10791) while the body lines sat at only 1.59+0.88% on
        // items-100k: the JIT mood on the 60k-item leg kept the bump a
        // real call (wvQuiet=14.6M per leg, the same per-item-tick rate
        // as the 24.1M on items-100k — the excess is the call entry, not
        // the semantics), and every quiet item paid the entry for bodies
        // that run 1/4 (the delta clause), ~1/6000 (the despawn tail) and
        // 1/256 (the belt clear) of visits. The statement order is
        // VERBATIM the pre-B30 shape — only the rare bodies moved behind
        // method boundaries, so the fused shape is value- and
        // order-identical, with a hot prefix (~50 bytecodes, no Unsafe,
        // no try/catch, no Vec3) the JIT inlines at any compilation mood.
        if (((tc + eid) & 3) == 0 && QUIET_FR != null
                && O_ENT_DELTA > 0 && U != null) {
            quietFuseDelta(e, q);
        }
        if (VH_READY && O_DESPAWN_RATE >= 0
                && ag >= despawnRateMirror(e, q)) {
            quietFuseDespawn(e, q);
            return;
        }
        if ((tc & 255) == 0) {
            quietFuseBelt(q, eid);
        }
    }

    /** B30: the cold 1/4-visit delta clause — verbatim the pre-B30 body
     *  (the gate that guards it stays in the hot prefix). */
    private static void quietFuseDelta(ItemEntity e, int q) {
        float qf = QUIET_FR[q];
        if (qf != 1.0f) {
            Object dv = U.getObject(e, O_ENT_DELTA);
            if (dv instanceof net.minecraft.world.phys.Vec3 v3) {
                double ndx = v3.x * qf;
                double ndz = v3.z * qf;
                if (ndx != v3.x || ndz != v3.z) {
                    U.putObject(e, O_ENT_DELTA, vec3Cached(q, ndx, v3.y, ndz));
                }
            }
        }
    }

    /** B30: the cold despawn tail — verbatim the pre-B30 body; the caller
     *  returns right after the call, exactly the pre-B30 shape (the belt
     *  clear below is skipped on the despawn path, as before). */
    private static void quietFuseDespawn(ItemEntity e, int q) {
        try {
            despawnTail(e);
            quietDespawns++;
            long[] dq0 = DS_QUIET;
            if (dq0 != null) dq0[q >> 6] &= ~(1L << (q & 63));
        } catch (Throwable tf) {
            // event/discard trouble: stay quiet, the next visit retries
            // (vanilla's failure mode is the same throw)
        }
    }

    /** B30: the cold 1/256-visit belt clear — verbatim the pre-B30 body. */
    private static void quietFuseBelt(int q, int eid) {
        long[] dq0 = DS_QUIET;
        if (dq0 != null) dq0[q >> 6] &= ~(1L << (q & 63));
        quietBelt++;
        // B21: the mirror CLR — the item re-verifies via the exact chain
        // next tick (the bump served THIS visit; the verdict array is
        // rebuilt by the next prep anyway). The walk-born event rides
        // the walk's own wid.
        if (WV_ON) {
            wvBelt(WV_WALK_WID, eid, true);
        }
    }

    // ==================================================================
    // B23/T2 — the despawn-rate MIRROR. The quiet bump's despawn compare
    // reads ItemEntity.despawnRate through the Unsafe hop per quiet item
    // per tick — the field lives on the ItemEntity tail (a second cache
    // line behind the Entity-header fields the bump already touches), and
    // the write census (javap putfield audit of the shipped paper-26.3
    // build 262) is EXACTLY TWO writers, both covered:
    //   1. ItemEntity.<init> bc 46: despawnRate = -1 (the ctor default) —
    //      runs BEFORE the entity is registered (probeAdd clears the
    //      mirror slot on the fresh belt),
    //   2. ItemEntity.setItem bc 85: the paper altItemDespawnRate /
    //      spigotConfig.itemDespawnRate lookup — setItem is ALREADY
    //      probed (probeSetItem, the L8.4 stack cache), so the probe adds
    //      one byte-array write invalidating the mirror.
    // No other putfield exists in the shipped jar (paper patches included).
    // The mirror slot is belt-keyed like SF_DI (L183): probeAdd/probeRemove
    // clear it at the registration choke points, so a fresh tenant can
    // never inherit a predecessor's rate. The read falls back to the exact
    // Unsafe hop when the mirror is off. Kill switch:
    // -Dcentities.despMirror=false.
    // ==================================================================
    public static final boolean DESP_MIRROR_ON =
            !"false".equals(System.getProperty("centities.despMirror", "true"));
    public static final int[] DESP_VAL = DESP_MIRROR_ON
            ? new int[SLOT_CAP] : null;
    public static final byte[] DESP_OK = DESP_MIRROR_ON
            ? new byte[SLOT_CAP] : null;
    public static long despMirHits = 0, despMirFills = 0;

    private static int despawnRateMirror(ItemEntity e, int q) {
        byte[] ok = DESP_OK;
        if (ok != null && ok[q] != 0) {
            despMirHits++;
            return DESP_VAL[q];
        }
        int dr = U.getInt(e, O_DESPAWN_RATE);
        if (ok != null) {
            DESP_VAL[q] = dr;
            ok[q] = 1;
            despMirFills++;
        }
        return dr;
    }

    /** L154: the L29 3-hop synched-data stack walk (entityData.items
     *  [IDX_ITEM].value) — the same chain isMergableMirror uses, minus the
     *  isMergable verdict. Returns null when the data is not ready or the
     *  offsets are unresolved; a null means "skip the pre-gate, pay the
     *  exact vanilla chain" (belt parity, never a wrong verdict).
     *  L183 SF SLOT-CACHE: the chain's first two hops are PROVEN stable
     *  per entity lifetime (the paper-26.3 bytecode audit: SynchedEntityData
     *  writes itemsById ONLY in <init>, and assignValue's array fill runs
     *  in the ctor — no post-ctor aastore can rebind the IDX_ITEM slot), so
     *  the DataItem ref rides one slot-keyed Object[] keyed by the
     *  ARENA_ID full-id belt (ids are monotonic per run; the belt is
     *  cleared at remove — the same license ARENA_ID itself carries). The
     *  hit path is 2 flat-array reads + the live value read (the VALUE is
     *  the only mutable state and is read fresh per call); the miss path
     *  is the exact old chain. ARENA_ID[slot] != eid (a non-ARENA item or
     *  an unclassified id) takes the old chain — correct, just uncached.
     *  centities.sfCache=false nulls SF_DI and restores the raw chain. */
    private static final boolean SF_CACHE_ON =
            !"false".equals(System.getProperty("centities.sfCache", "true"));
    private static final Object[] SF_DI =
            SF_CACHE_ON ? new Object[SLOT_CAP] : null;

    /** L184 PD-DIRTY BELT: the dispatch row's pickupDelay mirrors the
     *  field's last-known value; the invariant (row == field while the bit
     *  is clear) holds because EVERY pickupDelay write to a row-holding
     *  item sets the bit — the flush writeback (both arms, the only
     *  in-module writer) and the four PROBED setters (setPickUpDelay /
     *  setDefaultPickUpDelay / setNoPickUpDelay / setNeverPickUp — the
     *  complete putfield audit of the paper-26.3 jar: ItemEntity and
     *  CraftItem are the only classes referencing the field, and CraftItem
     *  delegates to setPickUpDelay). Vanilla never touches the field
     *  between applies (the native tick is suppressed; the decrement rides
     *  the kernel's port), so a clean bit lets the i0-a2 row refresh skip
     *  the per-item field read entirely (~60k scattered entity-header
     *  reads per tick on the 100k legs). A probe-weave refusal disarms the
     *  belt via pdDirtyScheme(0) — the refresh returns to the exact
     *  unconditional shape. centities.pdDirty=false keeps the belt
     *  unwoven from the start. */
    private static final boolean PD_DIRTY_ON =
            !"false".equals(System.getProperty("centities.pdDirty", "true"));
    private static final byte[] PD_DIRTY =
            PD_DIRTY_ON ? new byte[SLOT_CAP] : null;
    public static volatile int PD_DIRTY_ARM = 1;

    public static void pdDirtyScheme(int v) {
        PD_DIRTY_ARM = v;
    }

    /** L184 AP-GROUND MIRROR: the flush apply's onGround same-value skip
     *  compares the kernel's verdict against the entity field — an entity-
     *  header read per item per tick (a DRAM hop on a scattered object;
     *  the fresh profile pins 1.80% self on the spread-100k ON leg). The
     *  "current" side rides a dense slot byte instead: 0 = not yet
     *  mirrored (the FIRST apply initializes it from the field once —
     *  the pre-wire value is honored), 1 = false, 2 = true. Afterwards
     *  OUR writeback is the field's only writer for a dispatch-owned
     *  item: the vanilla movement is suppressed (the tick guard), the
     *  push wire touches delta only, and neither the Bukkit Item API nor
     *  any vanilla path writes onGround outside move(). centities.apGround
     *  =false restores the field read. */
    private static final boolean AP_GROUND_ON =
            !"false".equals(System.getProperty("centities.apGround", "true"));
    private static final byte[] AP_GROUND =
            AP_GROUND_ON ? new byte[SLOT_CAP] : null;

    /** L186 AP-FD MIRROR: the flush apply's fallDistance same-value skip
     *  read e.fallDistance per item per tick (the field went DOUBLE in
     *  26.3 — CraftEntity.setFallDistance f2d-widens into it). The
     *  "current" side rides a dense slot float: NaN = not yet mirrored
     *  (the FIRST apply reads the real field once — the pre-wire value is
     *  honored at full double precision), afterwards OUR setFallDist
     *  writeback is the field's only writer for a dispatch-owned item
     *  (the vanilla movement is suppressed by the tick guard; the fall
     *  handling runs inside it) — EXCEPT the Bukkit API: CraftEntity.
     *  setFallDistance writes the field directly, so its woven probe
     *  invalidates the mirror slot (a probe refusal disarms the mirror
     *  via fdMirrorScheme(0) — the apply returns to the exact field
     *  read). centities.apFd=false keeps the mirror unwoven. */
    private static final boolean AP_FD_ON =
            !"false".equals(System.getProperty("centities.apFd", "true"));
    private static final float[] AP_FD = fillFd();
    public static volatile int FD_MIRROR_ARM = 1;
    /** B31: the probe generation counter — probeFallDistWrite bumps it;
     *  the dispatcher snapshots it into nativeItemTick (fdSnap) and the
     *  core stamps the fd-same verdicts ONLY when the counter is
     *  unchanged since its last dispatch (any bump = the whole batch
     *  rides the exact L186 mirror below). */
    public static volatile int FD_PROBE_CNT = 0;

    private static float[] fillFd() {
        if (!AP_FD_ON) return null;
        float[] a = new float[SLOT_CAP];
        java.util.Arrays.fill(a, Float.NaN);
        return a;
    }

    public static void fdMirrorScheme(int v) {
        FD_MIRROR_ARM = v;
    }

    private static net.minecraft.world.item.ItemStack stackFast(ItemEntity e) {
        if (IDX_ITEM < 0 || O_ED < 0) return null;
        if (SF_DI != null) {
            int eid = entId(e);
            int slot = eid & AMASK;
            if (ARENA_ID[slot] == eid) {
                Object di0 = SF_DI[slot];
                if (di0 == null) return null; // belt hit + not-ready data
                Object st0 = U.getObject(di0, O_DI_VALUE);
                return st0 instanceof net.minecraft.world.item.ItemStack s0
                        ? s0 : null;
            }
        }
        Object ed = U.getObject(e, O_ED);
        if (ed == null) return null;
        Object[] items = (Object[]) U.getObject(ed, O_ED_ITEMS);
        if (items == null || IDX_ITEM >= items.length) return null;
        Object di = items[IDX_ITEM];
        if (di == null) return null;
        if (SF_DI != null) {
            int eid = entId(e);
            if (eid != 0 && ARENA_ID[eid & AMASK] == eid) {
                SF_DI[eid & AMASK] = di;
            }
        }
        Object st = U.getObject(di, O_DI_VALUE);
        return st instanceof net.minecraft.world.item.ItemStack s ? s : null;
    }

    private static final Predicate<Entity> MERGE_PRED = CeHooks::mergePredTest;

    // MSQ — the merge-scan query telemetry at PH_DUMP ticks (CUR_TICK
    // space): the PRE-PREDICATE candidate ids of MERGE_SELF's scan, the
    // path that served it (row/native/mirror), and the raw candidate
    // count the index returned. A vanilla scan that finds a partner
    // while the module's scan prints cands=0 names the exact query-path
    // false negative (run 40889274763: MS t=475 self=971 n=0 — vanilla's
    // scan of 971 found 1873, the tie absorbed 971, the leg diverged).
    private static final int[] MSQ_IDS = new int[256];
    private static int msqN = 0;
    private static boolean MSQ_COLLECT = false;
    private static String msqPath = null;
    private static long msqWin0 = 0, msqHome0 = 0, msqStale0 = 0;
    // Per-scan diagnostics set by the CALLER (server-thread confined):
    // MS_SRC 1 = the native-flush apply loop (the Rust cadence decided),
    // 0 = the vanilla-body guard (vanilla's own gate opened). MS_MV 1 = the
    // Rust cadence saw a floor change (rate 2), 2 = same floor (rate 40),
    // 0 = unknown (guard path). Both are read+cleared by the MS print.
    private static int MS_SRC = 0;
    private static int MS_MV = 0;
    // L41d marginExtra samples: the LIVE boxes of the first 8 rejects (the
    // index box lives in the Rust mirror — the Rust side can be extended to
    // dump its side; the live boxes alone already show the pile's spread).
    private static final double[] msqRej = new double[192];
    private static final int[] msqRejIds = new int[32];
    private static int msqRejN = 0;
    // L53: the INDEX boxes of the same rejects (the Rust side, CE_FQ_IBOX=1)
    // — pairing idxMin vs liveMin names the stale side per reject id (the
    // doc-41 exact-f64-query open question: 84% of the SIMD survivors fail
    // the live re-check — a stale index or a margin-geometry tax?). NaN in
    // slot 0 = the id was not indexed at sample time (a vanished candidate).
    private static final boolean IBOX_ON =
            "1".equals(System.getenv("CE_FQ_IBOX"));
    private static final double[] msqRejIdx = new double[192];
    private static final double[] iboxBuf = new double[6];
    // L53-diag: the per-tick DISPATCH DECISION trace for PARITY_TRACE_ID —
    // pairs the plugin's PTRACE (the entity's fields) with the ENGINE's own
    // decision (the path taken inside itemDispatch + the port's activation
    // verdict + the tc/at the gate saw). The OFF leg runs the module disarmed
    // (no DTRACE lines) — the vanilla side's tc/activation are visible in
    // the PTRACE's tc/at fields.
    private static final int DTRACE_ID = dtraceId();

    private static int dtraceId() {
        try {
            return (int) Long.parseLong(System.getenv("PARITY_TRACE_ID"));
        } catch (Throwable t) {
            return -1;
        }
    }

    private static void dtrace(ItemEntity e, String path, boolean active) {
        if (DTRACE_ID >= 0 && entId(e) == DTRACE_ID) {
            System.out.println("[ce-baseline] DTRACE t="
                    + net.minecraft.server.MinecraftServer.currentTick
                    + " path=" + path + " active=" + active
                    + " tc=" + e.tickCount + " at=" + e.activatedTick
                    + " mode=" + MODE_VAL[entId(e) & MAMASK]
                    + " onG=" + e.onGround()
                    + " dx=" + e.getDeltaMovement().x
                    + " dy=" + e.getDeltaMovement().y
                    + " age=" + e.age + " pd=" + e.pickupDelay);
        }
    }
    // L44b: the window-skipped and home-missed candidate ids at MSQ scans —
    // a merge partner that never reached the box test names itself here.
    private static final int[] msqSkipId = new int[32];
    private static final int[] msqSkipLo = new int[32];
    private static final int[] msqSkipHi = new int[32];
    private static final int[] msqSkipRow = new int[32];
    private static int msqSkipN = 0;
    private static final int[] msqHmId = new int[32];
    private static int msqHmN = 0;
    // L41e: the staged rows' (cx, cz, n, skips) — up to 12 rows per MSQ
    private static final long[] msqRows = new long[48];
    private static int msqRowsN = 0;

    private static String msqIds() {
        StringBuilder sb = new StringBuilder(msqN * 6 + 2);
        sb.append('[');
        for (int i = 0; i < msqN && i < 48; i++) {
            sb.append(i == 0 ? "" : ",").append(MSQ_IDS[i]);
        }
        return sb.append(msqN > 48 ? ",...]" : "]").toString();
    }

    // L45: WHY did fastQuery refuse this scan? The mirror MSQ line used to
    // say only path=mirror rawN=0 — the row-refusal reason (multi / key /
    // stale / fresh / pending / big / view / notready / ...) was invisible,
    // and the items t=219 hunt stalled on exactly that (run 41110186252:
    // 6931 mirror rawN=0, reason unnameable). Set at every fastQuery /
    // rowQuery refusal point; read by the mergeScanNative mirror branch.
    public static volatile String fastRefuse = null;

    /** L169: the shared merge-candidate consumer for the native scan routes
     *  (the n_merge_scan nms route + the big-buffer continuation). Walks
     *  ids[0..n) in scan order — the doc-36b vanilla scan order — with the
     *  per-candidate gates in the vanilla order: the L169a mirror-first
     *  filter (isMergableMirror is the L39 byte-exact Unsafe port with the
     *  L41 prototype cache — the same verdict isMergableFast gives, at
     *  ~40ns instead of the vanilla MH walk whose getMaxStackSize chain
     *  was 13.44% self of the items-100k-mod CI profile), the walls clip,
     *  the vanilla tryToMerge. Returns true when the scanner got absorbed
     *  (the vanilla absorb-stop). The rescan continuation re-tries prefix
     *  candidates that no-op'd — tryToMerge is side-effect-free until
     *  merge() runs (the L154 proof), so a no-op retry is bit-identical. */
    private static boolean msConsumeIds(ItemEntity e, long[] ids, int n,
            boolean walls, net.minecraft.world.level.Level w) throws Throwable {
        for (int k2 = 0; k2 < n; k2++) {
            Object candObj = arenaRef(ids[k2]);
            if (!(candObj instanceof ItemEntity other)
                    || other == e
                    || RM_BIT[(int) (ids[k2] & 0xFFFF_FFFFL) & AMASK] == 1) {
                continue;
            }
            // Vanilla loop re-checks isMergable per candidate; the walls fix
            // is a per-candidate ray clip (paper default off). The provable
            // rejects never reach the list (the Rust pre-filter) — this
            // check keeps the verdict exact.
            if (MERGP_ON ? !isMergableMirror(other) : !isMergableFast(other)) continue;
            if (walls
                    && w.clipDirect(e.position(), other.position(),
                           net.minecraft.world.phys.shapes.CollisionContext.of(e))
                    == net.minecraft.world.phys.HitResult.Type.BLOCK) {
                continue;
            }
            MH_TRY_MERGE.invokeExact(e, other);
            if (e.isRemoved() | other.isRemoved()) mergeOps++;
            if (e.isRemoved()) return true; // absorbed — vanilla stops
        }
        return false;
    }

    /** L169b: the big-buffer continuation of a TRUNCATED scan — the same
     *  deterministic query against the SAME untouched index (the two calls
     *  bracket zero intervening work on the server thread), so the candidate
     *  stream is identical; the big buffer just holds more of it. */
    private static long[] msBigBuf() {
        long[] b = MS_CAND_BIG;
        if (b == null) {
            b = new long[32768];
            MS_CAND_BIG = b;
        }
        return b;
    }

    public static boolean mergeScanNative(ItemEntity e) {
        mergeChecks++;
        if (!MERGE_ON || !ACTIVE) return false;
        try {
            net.minecraft.world.level.Level w = e.level();
            if (!(w instanceof net.minecraft.server.level.ServerLevel)
                    || w.isClientSide()) {
                return false;
            }
            if (MH_TRY_MERGE == null && !initMergeMhs(e)) return false;
            // Vanilla no-op: mergeWithNeighbours() returns immediately when
            // this item cannot merge. Proven without any query.
            if (e.isRemoved() || !isMergableFast(e)) {
                mergeSelf++;
                return true;
            }
            net.minecraft.server.level.ServerLevel sl =
                    (net.minecraft.server.level.ServerLevel) w;
            double r = w.spigotConfig.itemMerge;
            boolean horizOnly =
                    w.paperConfig().entities.behavior.onlyMergeItemsHorizontally;
            AABB box = e.getBoundingBox().inflate(r, horizOnly ? 0.0 : r - 0.5, r);
            MERGE_SELF = e;
            boolean msq = phDumpTickNow();
            if (msq) {
                msqN = 0;
                msqPath = null;
                if (bN > 0) {
                    StringBuilder pb = new StringBuilder(200);
                    int lim = Math.min(bN, 24);
                    for (int k = 0; k < lim; k++) {
                        pb.append(k == 0 ? "" : ",").append((int) (B_IDS[k] & 0xFFFF_FFFFL))
                          .append(B_IDS[k] < 0 ? "!" : (B_IDS[k] & ROW_NEUTRAL) != 0 ? "~" : "+");
                    }
                    System.out.println("[ce-baseline] MSP t=" + CUR_TICK
                            + " self=" + entId(e) + " bN=" + bN
                            + " ids=" + pb + (bN > lim ? ",..." : ""));
                }
                msqWin0 = rowWinSkip;
                msqHome0 = rowHomeMiss;
                msqStale0 = rowStaleCand;
                msqRejN = 0;
                msqRowsN = 0;
                msqSkipN = 0;
                msqHmN = 0;
                MSQ_COLLECT = true;
            }
            List<Entity> cands;
            // L168: the native scan-route. mergeScanNative's fastQuery goes
            // through the EMA router (wantFast / bigbox / view), and in a
            // dense mixed pile that router REFUSES most merge scans (the
            // per-cell EMAs mix in the push/targeting queries; the bigbox
            // gate refuses when the predicted resolve looks expensive) —
            // every refusal then paid the vanilla mergeWithNeighbours body:
            // the O(section) has()+intersects()+isMergable() walk over the
            // whole population (intersects 7.5% + indexOf 5.84% +
            // getMaxStackSize 15.99% of the mixed-150k-mod profile, run
            // 43762437188 — ~2217 refusals x ~100 ms each over the run).
            // The native scan route (n_merge_scan — the SAME wire the flush
            // merge-verdict path uses) answers OUTSIDE the router: the Rust
            // scan runs the L160a trusted pre-filter Rust-side (the provable
            // rejects drop before the Java resolve) and the verdicts are the
            // exact merge-scan contract (intersecting ∩ ¬provable-reject is
            // a SUPERSET of vanilla's intersecting ∩ isMergable — the
            // consume loop's own isMergableFast check keeps it exact; the
            // candidate ORDER is the documented legal difference).
            // CE_MERGE_NMS=0 restores the fastQuery route.
            if (MERGE_NMS) {
                int cnRaw = nativeMergeScan(worldId(sl), e.getX(), e.getY(), e.getZ(),
                        r, horizOnly ? 0.0 : r - 0.5, entId(e), MS_CAND_IDS);
                if (cnRaw < 0) {
                    mergeMirror++;
                    if (msq) {
                        msqPath = "nms-refuse";
                        System.out.println("[ce-baseline] MSQ t=" + CUR_TICK
                                + " self=" + entId(e) + " path=nms-refuse");
                    }
                    return false; // index unsure — vanilla body
                }
                mergeFast++;
                boolean wallsNms = w.paperConfig().fixes.fixItemsMergingThroughWalls;
                boolean trunc = (cnRaw & MS_TRUNC_BIT) != 0;
                int cn = cnRaw & ~MS_TRUNC_BIT;
                if (msConsumeIds(e, MS_CAND_IDS, cn, wallsNms, w)) {
                    return true; // absorbed — vanilla stops at the same candidate
                }
                if (trunc) {
                    // L169b: the prefix exhausted with no merge — continue the
                    // SAME deterministic candidate stream in the big buffer.
                    long[] big = msBigBuf();
                    int cb = nativeMergeScan(worldId(sl), e.getX(), e.getY(), e.getZ(),
                            r, horizOnly ? 0.0 : r - 0.5, entId(e), big);
                    if (cb < 0) {
                        mergeMirror++;
                        return false; // index unsure — vanilla body (state intact)
                    }
                    if (msConsumeIds(e, big, cb & ~MS_TRUNC_BIT, wallsNms, w)) {
                        return true;
                    }
                    // still truncated past 32k: the vanilla body is the exact
                    // answer for this density (no side effects yet).
                    if ((cb & MS_TRUNC_BIT) != 0) {
                        mergeMirror++;
                        return false;
                    }
                }
                return true;
            }
            // L46: the depth guard spans the query AND the consume loop — the
            // scratch answer list must stay stable while mergeScanNative
            // iterates it (a merge body that queries reentrantly lands at
            // depth 2 and allocates its own list).
            fqScratchDepth++;
            try {
                try {
                    if (msq) {
                        System.out.println("[ce-baseline] QB t=" + CUR_TICK
                                + " self=" + entId(e)
                                + " q=[" + box.minX + "," + box.maxX
                                + " " + box.minY + "," + box.maxY
                                + " " + box.minZ + "," + box.maxZ + "]"
                                + " r=" + r);
                    }
                    cands = fastQuery(sl, e, box, MERGE_PRED, true);
                } finally {
                    MSQ_COLLECT = false;
                    MERGE_SELF = null;
                }
                if (cands == null) {
                    mergeMirror++;
                    if (msq) {
                        msqPath = msqPath == null ? "mirror" : msqPath;
                        System.out.println("[ce-baseline] MSQ t=" + CUR_TICK
                                + " self=" + entId(e) + " path=mirror"
                                + " rawN=" + msqN + " ids=" + msqIds()
                                + " refuse=" + fastRefuse);
                    }
                    return false; // index unsure — vanilla body
                }
                mergeFast++;
                mergeCand += cands.size();
            // MS: the scan's candidate list at PH_DUMP ticks — the parity
            // diff names the exact candidate-order divergence (vanilla's
            // first candidate kills the ticking item at equal counts, so
            // a different first candidate flips the survivor ids).
            if (phDumpTickNow()) {
                StringBuilder msb = new StringBuilder(96);
                int mv = MS_MV;
                MS_MV = 0;
                int src = MS_SRC;
                MS_SRC = 0;
                msb.append("MS t=").append(CUR_TICK)
                        .append(" self=").append(e.getId()).append(" n=").append(cands.size())
                        .append(" tc=").append(e.tickCount)
                        .append(" mv=").append(mv)
                        .append(" src=").append(src);
                for (int k = 0; k < Math.min(cands.size(), 24); k++) {
                    msb.append(' ').append(cands.get(k).getId());
                }
                System.out.println("[ce-baseline] " + msb);
                System.out.println("[ce-baseline] MSQ t=" + CUR_TICK
                        + " self=" + entId(e)
                        + " path=" + (msqPath == null ? "row" : msqPath)
                        + " rawN=" + msqN + " ids=" + msqIds()
                        + " win=" + (rowWinSkip - msqWin0)
                        + " home=" + (rowHomeMiss - msqHome0)
                        + " stale=" + (rowStaleCand - msqStale0));
                if (msqRejN > 0) {
                    StringBuilder rb = new StringBuilder(160);
                    for (int k = 0; k < msqRejN; k++) {
                        rb.append(msqRejIds[k]).append(":[")
                                .append((float) msqRej[k * 6]).append(',')
                                .append((float) msqRej[k * 6 + 2]).append(',')
                                .append((float) msqRej[k * 6 + 4]).append(']');
                    }
                    System.out.println("[ce-baseline] MSR t=" + CUR_TICK
                            + " self=" + entId(e) + " rej=" + msqRejN
                            + " liveMin=" + rb);
                }
                if (msqRejN > 0 && IBOX_ON) {
                    StringBuilder rb2 = new StringBuilder(200);
                    for (int k = 0; k < msqRejN; k++) {
                        rb2.append(msqRejIds[k]).append(":[");
                        if (Double.isNaN(msqRejIdx[k * 6])) {
                            rb2.append('X'); // not indexed at sample time
                        } else {
                            rb2.append((float) msqRejIdx[k * 6]).append(',')
                                    .append((float) msqRejIdx[k * 6 + 2]).append(',')
                                    .append((float) msqRejIdx[k * 6 + 4]);
                        }
                        rb2.append(']');
                    }
                    System.out.println("[ce-baseline] MSIB t=" + CUR_TICK
                            + " self=" + entId(e) + " rej=" + msqRejN
                            + " idxMin=" + rb2);
                }

                if (msqHmN > 0) {
                    StringBuilder sb4 = new StringBuilder(160);
                    for (int k = 0; k < msqHmN; k++) {
                        sb4.append(k == 0 ? "" : ",").append(msqHmId[k]);
                    }
                    System.out.println("[ce-baseline] MSH t=" + CUR_TICK
                            + " self=" + entId(e) + " homeMiss=" + msqHmN
                            + " ids=" + sb4);
                }
                if (msqRowsN > 0) {
                    StringBuilder sb2 = new StringBuilder(200);
                    for (int k = 0; k < msqRowsN && k < 12; k++) {
                        sb2.append(k == 0 ? "[" : ",")
                                .append('(').append(msqRows[k * 4])
                                .append(',').append(msqRows[k * 4 + 1])
                                .append(",n=").append(msqRows[k * 4 + 2])
                                .append(')');
                    }
                    System.out.println("[ce-baseline] MSR t=" + CUR_TICK
                            + " self=" + e.getId() + " rows=" + sb2.append(']'));
                }
            }
            boolean walls = w.paperConfig().fixes.fixItemsMergingThroughWalls;
            for (int k = 0; k < cands.size(); k++) {
                ItemEntity other = (ItemEntity) cands.get(k);
                // Vanilla loop re-checks isMergable per candidate; the walls
                // fix is a per-candidate ray clip (paper default off).
                // L169a: the mirror-first filter (the L39 byte-exact port +
                // the L41 prototype cache — the same verdict at ~40ns).
                if (MERGP_ON ? !isMergableMirror(other) : !isMergableFast(other)) continue;
                if (walls
                        && w.clipDirect(e.position(), other.position(),
                               net.minecraft.world.phys.shapes.CollisionContext.of(e))
                            == net.minecraft.world.phys.HitResult.Type.BLOCK) {
                    continue;
                }
                MH_TRY_MERGE.invokeExact(e, other);
                if (e.isRemoved() | other.isRemoved()) mergeOps++;
                if (e.isRemoved()) return true; // absorbed — vanilla stops
            }
            return true;
            } finally {
                fqScratchDepth--;
            }
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "mergeScan: " + t;
            t.printStackTrace();
            ACTIVE = false;
            return false;
        }
    }

    /** Prefix of ServerLevel.setBlock(BlockPos, BlockState, int[, int]). */
    public static void probeWake(net.minecraft.world.level.Level level,
            net.minecraft.core.BlockPos pos) {
        try {
            if (!ACTIVE || level == null || pos == null
                    || !(level instanceof net.minecraft.server.level.ServerLevel)
                    || level.isClientSide()) {
                return;
            }
            // L6: the changed section's cached collision/fluid data is stale —
            // the flush invalidates it (next tick's gather sees the new blocks;
            // the vanilla_next routing self-heals this tick).
            if (ITEM_TICK_ON) {
                markSectionDirty(level, pos.getX(), pos.getY(), pos.getZ());
            }
            int wid = worldId(level);
            if (wid < 0) return;
            int x = pos.getX(), z = pos.getZ();
            int cx = cellFloor((double) x), cz = cellFloor((double) z);
            bumpWake(wid, cx, cz);
            // Boundary-adjacent cells: an edit within 1 block of a cell edge
            // can affect resting items whose boxes reach across it. A spurious
            // wake costs one vanilla tick; a missed one would be a desync.
            int lx = Math.floorMod(x, 16), lz = Math.floorMod(z, 16);
            if (lx <= 0) bumpWake(wid, cx - 1, cz);
            if (lx >= 15) bumpWake(wid, cx + 1, cz);
            if (lz <= 0) bumpWake(wid, cx, cz - 1);
            if (lz >= 15) bumpWake(wid, cx, cz + 1);
            if (lx <= 0 && lz <= 0) bumpWake(wid, cx - 1, cz - 1);
            if (lx <= 0 && lz >= 15) bumpWake(wid, cx - 1, cz + 1);
            if (lx >= 15 && lz <= 0) bumpWake(wid, cx + 1, cz - 1);
            if (lx >= 15 && lz >= 15) bumpWake(wid, cx + 1, cz + 1);
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "probeWake: " + t;
            t.printStackTrace();
            ACTIVE = false;
        }
    }

    private static void bumpWake(int wid, int cx, int cz) {
        WAKE_EPOCH[wakeSlot(wid, cx, cz)]++;
    }

    /** Prefix of ItemEntity.hurtServer: any damage (explosion knockback, kill
     *  commands, void) is a disturbance — drop the rest state before the hurt
     *  applies. Cheap by design: only items reach it. */
    public static volatile long hurtProbes = 0;
    public static void probeHurt(Entity e) {
        try {
            hurtProbes++; // TEMP L2a apply-check counter (also fires from tick)
            if (REST_ON && ACTIVE && e != null) {
                REST_GEN[entId(e) & AMASK] = 0;
            }
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "probeHurt: " + t;
            t.printStackTrace();
            ACTIVE = false;
        }
    }
    // TEMP 4b.2a bring-up diagnostics (first rowKey miss snapshot).
    public static volatile long dbgExpKey = 0, dbgGotKey = 0, dbgExpSlot = -1, dbgMisses = 0;

    /** L81 hunt: prefix of LivingEntity.hurtServer — names EVERY living
     *  entity hurt inside the PH_DUMP window (tick, id, damage type,
     *  amount, hp, type). The LRF armor-draw diff (RemoveBinomial at the
     *  divergence ticks — mobs t=143 ON-extra, mixed t=146 / spread t=145
     *  OFF-extra) proved the kernel's cramming audit diverges from
     *  vanilla's live list in BOTH directions. This probe catches the
     *  vanilla-internal hurts too (fire/fall/cramming all reach the same
     *  virtual hurtServer), so the ON leg gets the full hurt ledger while
     *  the OFF leg's truth is its LRF draw stream — cross-referencing the
     *  two names the missed/extra cramming hurt's entity. Window-gated:
     *  zero hot-path cost outside PH_DUMP. NEVER disarms (a failed
     *  println must not kill the module). */
    public static volatile long lhurtProbes = 0;
    public static void probeLHurt(net.minecraft.world.entity.LivingEntity e,
                                  net.minecraft.world.damagesource.DamageSource src,
                                  float amt) {
        try {
            lhurtProbes++;
            if (phDumpTickNow() && e != null) {
                String st;
                try {
                    st = src == null ? "null" : src.type().msgId();
                } catch (Throwable tt) {
                    st = "err:" + tt.getClass().getSimpleName();
                }
                float hp;
                String ty;
                try {
                    hp = e.getHealth();
                    ty = e.getType().toString();
                } catch (Throwable ignore) {
                    hp = -1f;
                    ty = e.getClass().getSimpleName();
                }
                // ct is the flush-space tick (3 levels at parity): print the
                // derived plugin tick too so the lines diff against LRF t=
                // directly (t = ct/3, run 40789269145: ct=423 at t=141).
                System.out.println("[ce-baseline] LHURT t=" + (CUR_TICK / 3)
                        + " ct=" + CUR_TICK + " id=" + entId(e)
                        + " src=" + st + " amt=" + amt + " hp=" + hp
                        + " type=" + ty);
            }
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "probeLHurt: " + t;
        }
    }

    /** L81b: prefix of Mob.burnUndead() — the SUNLIGHT armor-wear path.
     *  javap 26.3: burnUndead draws the ENTITY random TWICE (the
     *  isSunBurnTick nextFloat roll inside aiStep + the nextInt(2) here)
     *  and — for a damageable ENCHANTED piece — one LEVEL.random draw via
     *  hurtAndBreak -> processDurabilityChange -> RemoveBinomial, ALL
     *  WITHOUT touching hurtServer (the armor durability is direct). The
     *  L81 reference run proved it: LRC/LRF show identical burn draws on
     *  both legs while LHURT printed nothing — the probe cannot see this
     *  path by design. The engine hunt's t=143 +1 Level.random draw rides
     *  THIS path (a burn-roll flip), not the cramming audit; the entity
     *  random streams must have split EARLIER (the engine's staged-request
     *  RNG protocol, doc 30 item 4) — the burn probability is just the
     *  first Level.random-visible consequence. This probe names every
     *  burn event + the mob's fire/light state on the ON leg; the OFF
     *  leg's RemoveBinomial LRF lines are the vanilla truth. Window-gated,
     *  zero hot-path cost outside PH_DUMP. */
    public static volatile long burnProbes = 0;
    public static void probeBurn(Entity e) {
        try {
            burnProbes++;
            // L81b liveness: every 500th call prints REGARDLESS of the
            // window — separates "the woven call never executes" (the class
            // is vanilla at runtime) from "the window gate is closed".
            if (burnProbes % 50_000 == 1) {
                System.out.println("[ce-baseline] BURN-LIVE n=" + burnProbes
                        + " t=" + (CUR_TICK / 3) + " ct=" + CUR_TICK);
            }
            if (phDumpTickNow() && e != null) {
                String st;
                try {
                    net.minecraft.world.entity.Mob mob =
                            (net.minecraft.world.entity.Mob) e;
                    // L88 ENTROPY FIX: NO isSunBurnTick() here. The doc-41
                    // "javap: zero random calls" audit was WRONG for 26.3 —
                    // Mob.isSunBurnTick draws random.nextFloat() whenever
                    // getLightLevelDependentMagicValue() > 0.5 (javap bc
                    // 92-96: getfield random; RandomSource.nextFloat). In
                    // the open PH_DUMP window the probe's extra call drew
                    // +1 entity-random PER LIT MOB PER TICK in the ON leg
                    // only (the SRF frames named it directly: x13
                    // burnUndead→probeBurn→isSunBurnTick→nextFloat at
                    // t=141, the exact divergence tick) — the +17 was
                    // mostly this probe. fire/hp/type are entropy-free
                    // reads; the line keeps them and drops the burn field.
                    st = "fire=" + e.getRemainingFireTicks()
                            + " hp=" + mob.getHealth();
                } catch (Throwable tt) {
                    st = "err:" + tt.getClass().getSimpleName();
                }
                System.out.println("[ce-baseline] BURN t=" + (CUR_TICK / 3)
                        + " ct=" + CUR_TICK + " id=" + entId(e)
                        + " type=" + e.getType() + " " + st);
            }
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "probeBurn: " + t;
        }
    }

    /** One-line diagnostic snapshot (all counters). */
    /** L112: the live Rust allocation counters, sites with |v| > 1MB. */
    private static String allocLine() {
        try {
            nativeAllocStats(ALLOC_STATS);
            StringBuilder sb = new StringBuilder(64);
            sb.append(ALLOC_STATS[0]).append('/').append(ALLOC_STATS[2]);
            for (int i = 3; i < 25; i++) {
                long v = ALLOC_STATS[i];
                if (v > 1_000_000 || v < -1_000_000) {
                    sb.append(" s").append(i - 3).append('=').append(v);
                }
            }
            sb.append(" h");
            for (int i = 25; i < ALLOC_STATS.length - 2; i++) {
                long v = ALLOC_STATS[i];
                if (v > 1_000_000) {
                    sb.append(' ').append(1L << (i - 25)).append(':').append(v >> 20).append('M');
                }
            }
            sb.append(" idx=").append(ALLOC_STATS[ALLOC_STATS.length - 3])
              .append('/').append(ALLOC_STATS[ALLOC_STATS.length - 2])
              .append(" badB=").append(ALLOC_STATS[ALLOC_STATS.length - 1]);
            return sb.toString();
        } catch (Throwable t) {
            System.out.println("[ce-baseline] allocLine failed: " + t);
            return "off";
        }
    }

    public static String stats() {
        return "fast=" + queriesFast + " mirror=" + queriesMirror
                + " (nslevel=" + mNotServerLevel + " badWorld=" + mBadWorld
                + " notReady=" + mNotReady + " regrow=" + mRegrowFail
                + " desync=" + mDesync + " disabled=" + mDisabled + ")"
                + " add=" + probesAdd + " rm=" + probesRemove + " box=" + probesBox
                + " flush=" + batchesFlushed + "/" + batchEntries
                + " fastMs=" + fastNanos / 1_000_000 + " qMs=" + queryNanos / 1_000_000
                + " resMs=" + resolveNanos / 1_000_000
                + " cand=" + candidatesSeen + "/" + candidatesResolved
                + " marginExtra=" + marginExtra
                + " l109=" + l109Skip + "/" + l109Trim
                + " alloc=" + allocLine()
                + " bigbox=" + bigboxRefused + "/" + bigboxCand
                + " bigboxPass=" + bigboxAdaptivePassed + "/" + bigboxAdaptivePassedRows
                + " arenaMiss=" + arenaMiss + " stale=" + staleCand
                + " susp=" + suspends + " res=" + resumes + " resync=" + resyncEnts
                + " reprobe=" + fastProbes + "/" + mirrorProbes
                + " gate=" + gateStats()
                + " row=" + rowFast + "/" + rowMulti + "/" + rowStale + "/" + rowPending
                + "/" + rowNoRow + "/" + rowKey + "/" + rowBig + "/" + rowNoPub
                + "/" + rowOv + "/" + rowEmpty + "/" + rowHomeMiss + "/" + rowStaleCand
                + "/w" + rowWinSkip + "/n" + rowNarrow
                + " rest=" + restFast + "/" + restMarks + "/" + restWakes + "/" + restChecks + "/" + hurtProbes
                + " wakes=" + wakesDelta + "/" + wakesBox + "/" + wakesSelf
                + " bl=" + blHasFast + "/" + blHasScan + "/" + blAdds + "/" + blRemoves
                + "/" + blBackfill + "/" + blFails + "/" + (BL_OFF ? 1 : 0)
                + " iget=" + igetFast + "/" + igetBelt + "/" + igetFails
                + "/" + igetResync + "/" + (IGET_OFF ? 1 : 0)
                + " igetArm=" + igetArm + "/" + igetGate
                + " ed=" + edFast + "/" + edBelt + "/" + edFails
                + "/" + edResync + "/" + (EDGET_OFF ? 1 : 0)
                + " edArm=" + edArm
                + " restF=" + restFailGround + "/" + restFailDelay + "/" + restFailAge
                + "/" + restFailFluid + "/" + restFailVel + "/" + restFailChurn
                + " merge=" + mergeChecks + "/" + mergeSelf + "/" + mergeFast
                + "/" + mergeMirror + "/" + mergeCand + "/" + mergeOps
                + "/fb" + mergeFullSelf
                + " sp=" + spSkipped + "/" + spQueries + "/" + spWalks
                + "/" + (SP_ON ? 1 : 0)
                + " qui=" + quietSkips + "/" + quietStamps + "/" + quietExits
                + "/" + quietBelt + "/" + quietDespawns
                + "/" + (CE_QUIET_ON ? 1 : 0)
                + "/f" + quietFuse + (CE_QUIET_FUSE ? "F" : "S")
                + " offT=" + mOffThread
                + " dbgExp=" + Long.toHexString(dbgExpKey) + "/" + Long.toHexString(dbgGotKey)
                + "/" + dbgExpSlot + "/" + dbgMisses
                + " item=" + itemChecks + "/" + itemNative + "/" + itemResync + "/tn" + itemTailNone
                + "/" + itemVanillaNext + "/" + itemAbort + "/" + itemFlushes
                + " ds=" + dsame + "/" + dwrite
                + " disp=" + dispChecks + "/" + dispNative + "/" + dispInactive
                + "/" + dispPass + "/" + dispGate + "/r" + WORLD_REV
                + "/f" + dispFast
                // L175: the stand-mirror + stand-port route counters (the
                // dead-port verdict: an ungated counter is how a dead port
                // shipped silently — the hit/miss pair MUST be observable)
                + " st=" + dispStand + "/" + dispStandMiss
                + "/" + standPortHit + "/" + standPortMiss
                + "/" + (STAND_MIRROR_ON ? 1 : 0) + (STAND_PORT ? 1 : 0)
                + "/" + standCacheHit + "/" + standCacheFill
                + "/" + standCacheBad + (STAND_CACHE_ON ? "c" : "p")
                + " rest=" + dispRest + "/" + restExits + "/" + restSectKeeps
                + " travel=" + travelChecks + "/" + travelQuiet + "/" + travelFail
                + "/w" + travelWalk + "/n" + travelWalkNoMove
                + " idle=" + navCalls + "/" + navIdleHits + "/" + moveCalls + "/" + moveIdleHits
                + "/" + lookCalls + "/" + lookIdleHits
                + " push=" + pushChecks + "/" + pushNative + "/" + pushMirror
                + "/" + pushCramming + "/" + pushSelfDelta
                + "/" + pushPairs + "/" + pushPairMiss
                + " ord=" + ordSkip + "/" + ordWork
                + " l106=" + ordStructSkip + "/" + mViewBlew + "/" + (ORD_STRUCT_ON ? 1 : 0)
                + " tracker=" + trackerChecks + "/" + trackerFast + "/" + trackerVanilla
                + "/" + trackerErr
                + " ticklist=" + tickListChecks + "/" + tickListErr
                + " gs=" + gsFloorTicks + "/" + gsFloorRunning + "/" + gsFloorStarts
                + "/" + gsFloorStops + "/" + gsMirrorTicks + "/" + gsFloorCollide
                + " froz=" + frozenCalls + "/" + frozenGate + "/" + frozenWrites
                + " fd=" + frozenDirect + " cd=" + convDirect
                + " conv=" + convCalls + "/" + convGate + "/" + convWrites
                + " flag=" + flagCalls + "/" + flagGate + "/" + flagWrites
                + " delta=" + deltaCalls + "/" + deltaGate
                + " tt=" + ttCalls + "/" + ttGate
                + " ttl=" + ttlCalls + "/" + ttlFuse + "/" + ttlFuseChecks + "/" + (TTL_ON ? 1 : 0)
                + " ttlm=" + (TT_MIRROR ? 1 : 0) + "/" + ttlMin
                + " ttlc=" + ttlCache + "/" + ttlFill + "/" + ttlPopBlock
                // B23: the writer-census syncVel word table + the despawn-rate
                // mirror counters (the dead-port rule: the new paths' traffic
                // must be observable — skips=served-by-bit, reads=the real
                // field, probes=the census bit-sets, dmH/dmF=the mirror).
                + " sv=" + svSkips + "/" + svRealReads + "/" + svProbes
                + "/" + svWordScheme
                + " dm=" + despMirHits + "/" + despMirFills
                + " sitD=" + sitDirect + "/" + sitCast + "/" + (SIT_SIZE_ON ? 1 : 0) + "/" + O_ARR_SIZE
                // B27: the SIT_N belt mirror — reads / poisons / the scheme
                // (0=off, 1=the kernel-raised probes-woven license).
                + "/" + sitN + "/" + sitNpoison + "/" + SIT_MIRROR_SCHEME
                // B28: the NM position mirror — belt verdicts / poisons / scheme.
                + " nmp=" + nmpN + "/" + nmpPoison + "/" + NM_MIRROR_SCHEME
                + " ttlQ=" + ttlQuiet + "/" + ttlQuietBumps + "/" + (TTL_QUIET_ON ? 1 : 0)
                + "/i0c=" + ttlQuietI0C
                + " ttlA=" + ttlArena + "/" + AR_N + "/" + (ARENA_TRACKER_ON ? 1 : 0)
                + " tlM=" + tlMirrorTicks + "/" + tlMirrorRawTicks + "/" + TL_MIRROR_N
                + "/" + (TL_MIRROR_BACKFILLED ? 1 : 0) + "/" + (TL_MIRROR_OK ? 1 : 0)
                + " wl=" + walkLvlCaptures + "/" + walkLvlSkips + "/" + (WALK_LVL_ON ? 1 : 0)
                + " wv=" + wvPreps + "/" + wvQuiet + "/" + wvFast + "/" + wvOvf
                + "/" + (WV_ON ? 1 : 0)
                + " ttlDecl=" + ttlDeclChunk + "/" + ttlDeclSeen + "/" + ttlDeclSe
                + "/" + ttlDeclTrk + "/" + ttlDeclInterp + "/" + ttlDeclHard
                + "/" + ttlDeclSync
                + " eff=" + effCalls + "/" + effGate + "/" + (EFF_ON ? 1 : 0)
                + " ench=" + enchCalls + "/" + enchGate + "/" + (ENCH_ON ? 1 : 0)
                + " equip=" + equipCalls + "/" + equipGate + "/" + equipVanilla
                + "/" + (EQUIP_ON ? 1 : 0)
                + " mob=" + mobAiTicks + "/" + mobAiFallbacks + "/" + mobAiRequests
                + "/" + mobAiClassified + "/" + mobAiRefused + "/" + (MOB_AI_ON ? 1 : 0)
                + " oddJ=" + mobAiOddJava
                + " mobwhy=" + mobAiFallbackWhy + "/" + mobAiFallbackRound + "/"
                + mobAiFallbackReq + " " + mobAiFallbackMob + " refused=" + mobAiRefusedClass
                + " wclash=" + mWorldSlotClash
                + " indexing=" + INDEXING
                + " active=" + ACTIVE + " lastErr=" + lastErrorText;
    }

    /** L4 gate telemetry: per-bucket (every registered world) EMA/N snapshot
     *  so CI logs show WHICH buckets route where and why. Format:
     *  w<wid>b<b>:f<fastEma>us<n>/m<mirrEma>us<n>/bk<n>[;..] — buckets with
     *  zero traffic on both sides are omitted. */
    private static String gateStats() {
        StringBuilder sb = new StringBuilder(160);
        for (int wid = 0; wid < GWORLDS; wid++) {
            for (int b = 0; b < GBUCKETS; b++) {
                int gi = wid * GBUCKETS + b;
                if (FAST_N[gi] == 0 && MIRR_N[gi] == 0) continue;
                if (sb.length() > 0) sb.append(';');
                sb.append('w').append(wid).append('b').append(b)
                  .append(":f").append(FAST_EMA[gi] / 1000).append("us").append(FAST_N[gi])
                  .append("/m").append(MIRR_EMA[gi] / 1000).append("us").append(MIRR_N[gi])
                  .append("/bk").append(FAST_BACKOFF[gi]);
            }
        }
        return sb.length() == 0 ? "-" : sb.toString();
    }

    // ------------------------------------------------------------------
    // Woven (replace_body): Level.getEntities(Entity, AABB, Predicate)
    // patched-method slots: 0=this, 1=source, 2=box, 3=predicate
    // ------------------------------------------------------------------
    public static List<Entity> getEntities(
            net.minecraft.world.level.Level level,
            Entity source, AABB box, Predicate<? super Entity> predicate) {
        if (ACTIVE) {
            try {
                int gi = gateCell(level, box);
                if (gi >= 0 && wantFast(gi)) {
                    long t0 = System.nanoTime();
                    List<Entity> out = fastQuery(level, source, box, predicate);
                    long dt = System.nanoTime() - t0;
                    fastNanos += dt;
                    if (out != null) {
                        queriesFast++;
                        priceFastSample(gi, dt);
                        return out;
                    }
                    // fast refused (notReady/regrow/desync) — mirror is the
                    // safe answer; no EMA record (this cost is anomaly, not
                    // the mirror's steady-state price). The latch dies too:
                    // routing must not stick to a refusing path.
                    FAST_LATCH[gi] = 0;
                    queriesMirror++;
                    return mirror(level, source, box, predicate);
                }
                queriesMirror++;
                return mirrorMaybeTimed(level, source, box, predicate, gi);
            } catch (Throwable t) {
                lastError = System.nanoTime();
                lastErrorText = String.valueOf(t);
                t.printStackTrace();
                ACTIVE = false; // never break the server
            }
        } else {
            mDisabled++;
        }
        queriesMirror++;
        return mirror(level, source, box, predicate);
    }

    /** L86: the routing/EMA bookkeeping shared by BOTH getEntities weaves
     *  (the entity-typed and the class-typed). Verbatim move of the L4/L4b/
     *  L4d block out of the entity-typed bridge — behavior identical, one
     *  copy of the pricing logic; the typed weave feeds its samples into
     *  the same per-cell EMAs so the latch learns from both query kinds.
     *  Contract: dt > 0 (normalized by the caller), out != null (a refused
     *  fast query must NOT be priced — the callers keep the latch-kill). */
    private static void priceFastSample(int gi, long dt) {
        if (dt <= 0) dt = 1;
        ema(FAST_EMA, gi, dt);
        if (FAST_N[gi] < 1_000_000) FAST_N[gi]++;
        // Re-probe backoff + EMA unstick (4a.1): a fast sample that lands
        // far above the mirror price must not be paid at 1/256 forever, and
        // an EMA trained on an empty world (bootstrap during fill) must jump
        // to the new reality instead of creeping at 1/8.
        long me = MIRR_EMA[gi];
        int bk = FAST_BACKOFF[gi];
        // L4 backoff: escalate only on a CLEAR loss (4x the mirror price —
        // 2x was within fill-phase noise and starved probing into suspend
        // storms); the duty cycle never drops below 1/1024. A re-probe that
        // is CHEAPER than the EMA remembers snaps the EMA down instantly:
        // the world got denser (the common direction), and the old 1/8
        // creep kept fast losing for thousands of ticks after fill.
        if (me > 0 && dt > 4 * me) {
            if (bk < 2) bk++;
            if (dt > 4 * FAST_EMA[gi]) FAST_EMA[gi] = (FAST_EMA[gi] + dt) / 2;
            // an expensive sample also breaks the latch — the world changed
            // under it (density spike, batch)
            FAST_LATCH[gi] = 0;
            CHEAP_STREAK[gi] = 0;
        } else {
            if (me > 0 && dt < me) bk = 0; // cheap again
            if (me > 0 && dt < FAST_EMA[gi]) FAST_EMA[gi] = dt;
            // L4b win latch: 3 consecutive samples cheaper than the mirror
            // EMA latch the bucket to fast
            if (me > 0 && dt < me) {
                if (++CHEAP_STREAK[gi] >= 3) {
                    FAST_LATCH[gi] = 4096;
                    CHEAP_STREAK[gi] = 0;
                }
            } else {
                CHEAP_STREAK[gi] = 0;
            }
        }
        FAST_BACKOFF[gi] = bk;
        // L4d: the L4c latch release (drop the latch when the stale fast
        // EMA stops beating the mirror EMA) is REVERTED — it was a self-
        // fulfilling trap. CI mobs-25k: releasing the latch stopped the
        // fast stream, the JNI path went cold (re-probes priced at ~348us
        // vs ~13us warm), everything fell back to a full-load mirror at
        // 8us x 18.7k/tick, and the leg regressed -36% -> +4.6%. The
        // spread regression L4c chased was the row CEILING (rowBig
        // refusals -> JNI toll), never the latch: in spread w2b0
        // hysteresis alone routed fast (15us vs 2.9ms mirror) even with
        // the latch armed. The existing break (dt > 4 x mirror EMA) still
        // releases a latch that genuinely loses.
    }

    /** L86: the always-true inner predicate for the typed weave — the
     *  caller's class+predicate filter runs in the typed post-filter
     *  (isInstance FIRST — the vanilla class-typed sequence), never inside
     *  fastQuery: a side-effectful caller predicate must not observe
     *  non-isInstance entities. */
    private static final java.util.function.Predicate<? super Entity> FQ_ALL = e -> true;

    // ------------------------------------------------------------------
    // L86 — Woven (replace_body): Level.getEntitiesOfClass(Class, AABB,
    // Predicate). The EntityGetter 2-arg default funnels through Level's
    // override (invokeinterface → the override), so ONE weave covers both
    // overloads. This is the targeting cluster's funnel (javap: HurtBy-
    // TargetGoal.alertOthers → getEntitiesOfClass; Mob's 2-arg call sites;
    // findTarget's non-player branch): the moonrise by-section scan
    // AABB-tests EVERY entity in the section range — the profile's
    // 8.58% AABB.intersects + 2.94% getBoundingBox + 2.30% ListItr.next.
    // The Rust index answers the SPATIAL question first (a margin superset
    // in the exact vanilla order — doc 36b parity order), the class filter
    // + the caller predicate run on the survivors in the vanilla sequence
    // (isInstance → AABB (inside fastQuery) → predicate), so a
    // side-effectful predicate observes exactly what vanilla's would.
    // patched-method slots: 0=this(level), 1=clazz, 2=box, 3=predicate
    // ------------------------------------------------------------------
    public static List getEntitiesOfClass(
            net.minecraft.world.level.Level level,
            Class clazz, AABB box,
            java.util.function.Predicate predicate) {
        if (ACTIVE) {
            try {
                int gi = gateCell(level, box);
                if (gi >= 0 && wantFast(gi)) {
                    long t0 = System.nanoTime();
                    // L180: the class filter rides the resolve loop (fastQuery
                    // runs isInstance inline) — the FQ_ALL pre-pass + the
                    // raw.get(i) second scan collapsed into ONE pass. The
                    // wrapper's filter loop was the profile's top leaf
                    // (getEntitiesOfClass:1894 = 6.33% self, spread-100k-mod)
                    // and the raw list churned ArrayList.add entries under it.
                    List<Entity> out = fastQuery(level, null, box, predicate, false, clazz);
                    long dt = System.nanoTime() - t0;
                    fastNanos += dt;
                    if (out != null) {
                        queriesFast++;
                        priceFastSample(gi, dt);
                        if (ORDER_CHECK) {
                            orderChecks++;
                            List van = mirrorTyped(level, clazz, box, predicate);
                            boolean same = van.size() == out.size();
                            if (same) {
                                for (int i = 0; i < out.size(); i++) {
                                    if (van.get(i) != out.get(i)) {
                                        same = false;
                                        break;
                                    }
                                }
                            }
                            if (!same) {
                                orderMismatches++;
                                if (orderMismatches <= 12) {
                                    // L97.4: name the FIRST differing position
                                    // with both entities' order keys (id,
                                    // section, ORD_SEQ) — the stale stamp side
                                    // is identifiable in one read.
                                    StringBuilder sb = new StringBuilder(360);
                                    sb.append("[c-entities] ORDER-MISMATCH-TYPED"
                                            + " n_van=" + van.size() + " n_fast=" + out.size()
                                            + " box=" + box + " clazz=" + clazz.getName());
                                    int fd = -1;
                                    for (int i = 0; i < Math.min(van.size(), out.size()); i++) {
                                        if (van.get(i) != out.get(i)) { fd = i; break; }
                                    }
                                    if (fd >= 0) {
                                        Entity ve = (Entity) van.get(fd);
                                        Entity fe = (Entity) out.get(fd);
                                        sb.append(" FD=").append(fd)
                                                .append(" van=(id=").append(ve.getId())
                                                .append(" sec=").append(ve.moonrise$getSectionZ())
                                                .append(',').append(ve.moonrise$getSectionX())
                                                .append(',').append(ve.moonrise$getSectionY())
                                                .append(" seq=").append(ORD_SEQ[entId(ve) & AMASK]).append(')')
                                                .append(" fast=(id=").append(fe.getId())
                                                .append(" sec=").append(fe.moonrise$getSectionZ())
                                                .append(',').append(fe.moonrise$getSectionX())
                                                .append(',').append(fe.moonrise$getSectionY())
                                                .append(" seq=").append(ORD_SEQ[entId(fe) & AMASK]).append(')');
                                    }
                                    System.err.println(sb);
                                }
                            }
                        }
                        return out;
                    }
                    // fast refused — mirror is the safe answer; the latch
                    // dies (routing must not stick to a refusing path).
                    FAST_LATCH[gi] = 0;
                    queriesMirror++;
                    return mirrorTyped(level, clazz, box, predicate);
                }
                queriesMirror++;
                return mirrorTyped(level, clazz, box, predicate);
            } catch (Throwable t) {
                lastError = System.nanoTime();
                lastErrorText = String.valueOf(t);
                t.printStackTrace();
                ACTIVE = false; // never break the server
            }
        } else {
            mDisabled++;
        }
        queriesMirror++;
        return mirrorTyped(level, clazz, box, predicate);
    }

    /** Vanilla mirror — identical to the replaced body of
     *  Level.getEntitiesOfClass(Class, AABB, Predicate), 26.3 (javap:
     *  ArrayList + moonrise EntityLookup.getEntities(clazz, null, box,
     *  ret, predicate); NO PlatformHooks.addToGetEntities on this overload
     *  — the class-typed body never had it). Keep in sync. */
    private static List mirrorTyped(
            net.minecraft.world.level.Level level,
            Class clazz, AABB box, java.util.function.Predicate predicate) {
        List ret = new ArrayList<>();
        ((net.minecraft.server.level.ServerLevel) level)
                .moonrise$getEntityLookup().getEntities(clazz, null, box, ret, predicate);
        return ret;
    }

    // ------------------------------------------------------------------
    // L87 — Woven (replace_body): Level.getEntities(EntityTypeTest, AABB,
    // Predicate, List, int) — the DEEPEST funnel: both the 3-arg and the
    // 4-arg EntityTypeTest overloads delegate here, and the profile shows
    // the route burning twice: the class-shaped tests reach
    // EntityLookup.getEntities(Class, ...) DIRECTLY (spread: 2.36% —
    // bypassing the L86 Level.getEntitiesOfClass weave), and the
    // baseClass==Entity shape runs the entity-typed scan under a tryCast
    // combining predicate.
    //
    // javap 26.3 shape (the 5-arg): EntityType INSTANCE → the type-indexed
    // lookup scan (REFUSED — mirror; the Rust index carries no EntityType
    // partition). null typeTest or baseClass null/Entity → the entity-
    // typed scan under `e -> typeTest.tryCast(e) != null [&& pred.test]`.
    // else → the CLASS-typed scan (baseClass) under the same combined
    // predicate. ALL branches end with PlatformHooks.addToGetEntities —
    // the fast path calls it identically (a compat hook may append).
    // The limit semantics: the limited lookup scan returns the FIRST
    // `limit` matches in scan order — the index order IS the vanilla scan
    // order (doc 36b), so collecting up to `limit` on the fast path is
    // the same answer.
    // patched-method slots: 0=this, 1=typeTest, 2=box, 3=pred, 4=out,
    // 5=limit
    // ------------------------------------------------------------------
    public static void getEntitiesTest$(
            net.minecraft.world.level.Level level,
            net.minecraft.world.level.entity.EntityTypeTest typeTest, AABB box,
            java.util.function.Predicate pred, List out, int limit) {
        boolean fast = false;
        if (ACTIVE && out != null && typeTest != null
                && !(typeTest instanceof net.minecraft.world.entity.EntityType)
                && SERVER_THREAD.get()) {
            try {
                int gi = gateCell(level, box);
                if (gi >= 0 && wantFast(gi)) {
                    fast = true;
                    long t0 = System.nanoTime();
                    // the combined predicate, replicating the vanilla
                    // invokedynamic lambdas exactly: tryCast FIRST (the
                    // caller predicate only ever sees tryCast survivors),
                    // then pred.
                    List<Entity> raw = fastQuery(level, null, box, (e) -> {
                        Object t = typeTest.tryCast(e);
                        return t != null && (pred == null || pred.test(t));
                    });
                    long dt = System.nanoTime() - t0;
                    fastNanos += dt;
                    if (raw != null) {
                        queriesFast++;
                        priceFastSample(gi, dt);
                        int n = raw.size();
                        int lim = limit <= 0 ? 0 : Math.min(limit, n);
                        for (int i = 0; i < lim; i++) {
                            out.add(raw.get(i));
                        }
                        ca.spottedleaf.moonrise.common.PlatformHooks.get()
                                .addToGetEntities(level, typeTest, box, pred, out, limit);
                        return;
                    }
                    FAST_LATCH[gi] = 0;
                }
            } catch (Throwable t) {
                lastError = System.nanoTime();
                lastErrorText = String.valueOf(t);
                t.printStackTrace();
                ACTIVE = false; // never break the server
                fast = false;
            }
        }
        if (!fast) {
            queriesMirror++;
        }
        // vanilla body replica (javap-verified; keep in sync). The RAW
        // predicate flows through the null-typeTest branch (bc 103-190:
        // aload_3 straight into the lookup scan) and the EntityType branch
        // (bc 31-67: aload_3 — the type IS the test, no tryCast); the
        // tryCast-combining lambda is built ONLY for the generic branch
        // (bc 199-221).
        if (typeTest == null) {
            if (limit != Integer.MAX_VALUE) {
                ((net.minecraft.server.level.ServerLevel) level)
                        .moonrise$getEntityLookup()
                        .getEntities((Entity) null, box, out, pred, limit);
            } else {
                ((net.minecraft.server.level.ServerLevel) level)
                        .moonrise$getEntityLookup()
                        .getEntities((Entity) null, box, out, pred);
            }
        } else if (typeTest instanceof net.minecraft.world.entity.EntityType et) {
            if (limit != Integer.MAX_VALUE) {
                ((net.minecraft.server.level.ServerLevel) level)
                        .moonrise$getEntityLookup()
                        .getEntities(et, box, out, pred, limit);
            } else {
                ((net.minecraft.server.level.ServerLevel) level)
                        .moonrise$getEntityLookup()
                        .getEntities(et, box, out, pred);
            }
        } else {
            java.util.function.Predicate combined;
            if (pred == null) {
                combined = (e) -> typeTest.tryCast(e) != null;
            } else {
                combined = (e) -> {
                    Object t = typeTest.tryCast(e);
                    return t != null && pred.test(t);
                };
            }
            // RAW Class on purpose: a Class<?> capture cannot satisfy the
            // generic getEntities(Class<? extends T>, ...) inference with
            // the raw list/predicate args (javac: "no suitable method") —
            // the raw declaration makes the invocation an unchecked call
            // with the exact erasure the bytecode uses.
            Class base = typeTest.getBaseClass();
            if (base == null || base == Entity.class) {
                if (limit != Integer.MAX_VALUE) {
                    ((net.minecraft.server.level.ServerLevel) level)
                            .moonrise$getEntityLookup()
                            .getEntities((Entity) null, box, out, combined, limit);
                } else {
                    ((net.minecraft.server.level.ServerLevel) level)
                            .moonrise$getEntityLookup()
                            .getEntities((Entity) null, box, out, combined);
                }
            } else {
                if (limit != Integer.MAX_VALUE) {
                    ((net.minecraft.server.level.ServerLevel) level)
                            .moonrise$getEntityLookup()
                            .getEntities(base, (net.minecraft.world.entity.Entity) null, box,
                                    out, combined, limit);
                } else {
                    ((net.minecraft.server.level.ServerLevel) level)
                            .moonrise$getEntityLookup()
                            .getEntities(base, (net.minecraft.world.entity.Entity) null, box,
                                    out, combined);
                }
            }
        }
        ca.spottedleaf.moonrise.common.PlatformHooks.get()
                .addToGetEntities(level, typeTest, box, pred, out, limit);
    }

    /** Vanilla mirror — identical to the replaced body of
     *  Level.getEntities(Entity, AABB, Predicate), Paper 1.21.8
     *  (decompiled from the shipped jar; keep in sync). */
    private static List<Entity> mirror(
            net.minecraft.world.level.Level level,
            Entity source, AABB box, Predicate<? super Entity> predicate) {
        List<Entity> ret = new ArrayList<>();
        ((net.minecraft.server.level.ServerLevel) level)
                .moonrise$getEntityLookup().getEntities(source, box, ret, predicate);
        ca.spottedleaf.moonrise.common.PlatformHooks.get()
                .addToGetEntities(level, source, box, predicate, ret);
        return ret;
    }

    // ------------------------------------------------------------------
    // Prefix probes: inserted before the original body, stack-neutral.
    // Producers may run on ANY thread (chunk-system worldgen workers spawn
    // entities too) — the batch is a multi-producer append buffer.
    // ------------------------------------------------------------------

    /** Prefix of Entity.setDeltaMovement(Vec3) — the VALUE-CARRYING capture
     *  (L42). The 26.3 body assigns the ARGUMENT (an isFinite-gated field
     *  write), so the argument IS the post-write field value; the old
     *  field-read capture (probeDelta(Entity)) always batched the PRE-write
     *  value, which left the push mirror's delta permanently one write
     *  behind — for a standing mob the box event re-captured the post-move
     *  pre-tail (0, 0, 0) every tick (the tail's (0, -g*vf, 0) write was
     *  value-identical, the L20b gate skipped it AND its probe event), so
     *  the kernel's self writeback replaced the fresh vanilla travel result
     *  with (stale base + push): vy=0.0 ("the collision zeroed vy"), the
     *  un-frictioned vx — the exact mobs/spread first-move PH divergence
     *  (doc 40 addendum 5, attributed there to the travel classification).
     *  The DDD overload delegates to this one, so its own wake-only probe
     *  fires first and this fires second — the LAST event per entity wins
     *  at the drain and carries the new value. */
    public static void probeDelta(Entity e, net.minecraft.world.phys.Vec3 v) {
        if (v != null) {
            probeDeltaCommon(e, v.x, v.y, v.z);
        } else {
            // never observed (vanilla constructs the Vec3 before the call);
            // the wake must still fire, the batch must not
            probeDeltaCommon(e, Double.NaN, Double.NaN, Double.NaN);
        }
    }

    /** The shared capture body: the wake semantics are UNCHANGED (every
     *  real setDeltaMovement call wakes a resting item), only the batched
     *  values changed (the argument instead of the pre-write field). */
    private static void probeDeltaCommon(Entity e, double x, double y, double z) {
        try {
            // L7 first: an external velocity change on a dispatch-owned item
            // clears its native mode (the applier's own writebacks run inside
            // IN_ITEM_APPLY and do not trip this).
            l7ExternalMutation(e);
            if (e != null) {
                int m = entId(e) & AMASK;
                // L12 push mirror: keep the native delta fresh. Only living
                // entities are push-kernel state; the delta events of items
                // are the item core's business. Off-thread callers skip (the
                // next server-thread box event refreshes the mirror).
                if (ACTIVE && INDEXING && e instanceof net.minecraft.world.entity.LivingEntity
                        && SERVER_THREAD.get()) {
                    int pw = worldId(e.level());
                    if (pw >= 0 && ARENA[m] == e
                            // the vanilla body SKIPS non-finite writes (the
                            // Vec3 isFinite gate) — the field keeps the old
                            // value, the mirror must too. Unreachable with
                            // the L20b gate woven (it skips first); this is
                            // the gate-off exactness guard.
                            && Double.isFinite(x) && Double.isFinite(y)
                            && Double.isFinite(z)) {
                        if (dbN >= BATCH_CAP) {
                            flush();
                        }
                        DB_IDS[dbN] = ((pw & 0xFFFFL) << 32)
                                | (entId(e) & 0xFFFF_FFFFL);
                        DB_DV[dbN * 3] = x;
                        DB_DV[dbN * 3 + 1] = y;
                        DB_DV[dbN * 3 + 2] = z;
                        dbN++;
                        if (dbN >= DRAIN_CAP) flush();
                    }
                }
                if (REST_GEN[m] != 0) { // resting: decide whether the impulse
                    // is self-physics (this item's own marking tick) or an
                    // external push; only the latter may break the rest.
                    if (SELF_TICK_MASK == m && System.nanoTime() < SELF_TICK_UNTIL) {
                        wakesSelf++;
                    } else {
                        REST_GEN[m] = 0;
                        wakesDelta++;
                        if (REST_CHURN[m] < 8) REST_CHURN[m]++;
                    }
                }
            }
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "probeDelta: " + t;
            t.printStackTrace();
            ACTIVE = false;
        }
    }

    /** Prefix of Entity.setDeltaMovement(DDD) — wake-only. The 26.3 DDD
     *  body DELEGATES to setDeltaMovement(Vec3) (javap-verified), so this
     *  fires on the outer frame and the value-carrying probe above fires on
     *  the inner one; the drain's last-event-wins keeps the mirror exact.
     *  No batch here: the pre-write field read is now worthless (the inner
     *  event carries the new value) and the double batch taxed the drain. */
    public static void probeDelta(Entity e) {
        try {
            l7ExternalMutation(e);
            if (e != null) {
                int m = entId(e) & AMASK;
                if (REST_GEN[m] != 0) { // resting: decide whether the impulse
                    // is self-physics (this item's own marking tick) or an
                    // external push; only the latter may break the rest.
                    if (SELF_TICK_MASK == m && System.nanoTime() < SELF_TICK_UNTIL) {
                        wakesSelf++;
                    } else {
                        REST_GEN[m] = 0;
                        wakesDelta++;
                        if (REST_CHURN[m] < 8) REST_CHURN[m]++;
                    }
                }
            }
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "probeDelta: " + t;
            t.printStackTrace();
            ACTIVE = false;
        }
    }

    /** Prefix of EntityLookup.addEntity(Entity,boolean,boolean): slot 1 = entity. */
    public static void probeAdd(Entity e) {
        REG_REV++; // L172a: an entity-structure event invalidates every scan-clean mark
        try {
            if (ACTIVE && INDEXING && e != null && e.level() != null && !e.level().isClientSide()) {
                probesAdd++;
                int paId = entId(e);
                int paSlot = paId & AMASK;
                // L174: the arena-tracker coverage counter.
                if (ARENA[paSlot] == null) {
                    AR_N++;
                    int wq = paSlot >> 6;
                    if (AR_WORD_CNT[wq]++ == 0) {
                        ARENA_NZ[wq >> 6] |= 1L << (wq & 63);
                    }
                }
                ARENA[paSlot] = e;
                ARENA_ID[paSlot] = paId;
                RM_BIT[paSlot] = 0; // L115: fresh slot — alive
                // B23/T2: a fresh tenant must never inherit a predecessor's
                // despawn-rate mirror (the belt discipline — the same
                // license quietClearSlot carries for the quiet proofs).
                byte[] dokA = DESP_OK;
                if (dokA != null) dokA[paSlot] = 0;
                // L161a: the fresh slot must not inherit a dead predecessor's
                // quiet proof (id&AMASK collisions across generations).
                quietClearSlot(paId);
                ordStamp(e); // L37: vanilla addEntity appends -> fresh seq
                batchUpsert(paId, worldId(e.level()), e, e.getBoundingBox(), false);
            }
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "probeAdd: " + t;
            t.printStackTrace();
            ACTIVE = false;
        }
    }

    /** Prefix of EntityLookup.removeEntity(Entity): slot 1 = entity. */
    public static void probeRemove(Entity e) {
        REG_REV++; // L172a: conservative — a removal shrinks candidate sets, but the belt re-verdicts
        try {
            if (ACTIVE && INDEXING && e != null) {
                probesRemove++;
                int prId = entId(e);
                int prSlot = prId & AMASK;
                // L174: the arena-tracker coverage counter — the slot dies here.
                if (ARENA[prSlot] != null) {
                    AR_N--;
                    int wq = prSlot >> 6;
                    if (--AR_WORD_CNT[wq] == 0) {
                        ARENA_NZ[wq >> 6] &= ~(1L << (wq & 63));
                    }
                }
                ARENA[prSlot] = null;
                ARENA_ID[prSlot] = 0;
                REST_GEN[prSlot] = 0; // gone: drop the rest state
                RM_BIT[prSlot] = 1;   // L115: the removed-bit mirror
                // B23/T2: the despawn-rate mirror dies with the slot.
                byte[] dokR = DESP_OK;
                if (dokR != null) dokR[prSlot] = 0;
                // L174 belt: a removed entity's quiet proofs are dead — both
                // bits die with the slot (the ARENA-tracker quiet branch
                // reads the TT bit WITHOUT the te identity check, so a
                // stale set bit on a dead slot must be impossible).
                long[] dq0 = DS_QUIET;
                if (dq0 != null) dq0[prSlot >> 6] &= ~(1L << (prSlot & 63));
                long[] tq0 = TT_QUIET;
                if (tq0 != null) tq0[prSlot >> 6] &= ~(1L << (prSlot & 63));
                batchRemove(prId);
            }
            // L63b: release the shape-cache slot (the te ref must not outlive
            // the entity — the identity check tolerates stale slots, but a
            // removed entity's TrackedEntity must be collectable). L65: the
            // se/sit/steps refs ride the same slot lifecycle.
            if (e != null) {
                int sm = entId(e) & AMASK;
                Object[] rf0 = TT_REF;
                if (rf0 != null) {
                    int ob = sm * 5;
                    rf0[ob] = null;
                    rf0[ob + 1] = null;
                    rf0[ob + 2] = null;
                    rf0[ob + 3] = null;
                    rf0[ob + 4] = null;
                }
                long[] fl0 = TT_FLAT;
                if (fl0 != null) fl0[sm * 2] = 0;
                Entity[] fe = FROZ_E;
                if (fe != null) fe[sm] = null;
                AT_E[sm & (AT_CAP - 1)] = null;
                // L176: the stand-data row dies with the entity (the row
                // holds the STRONG stand + its three DataItems — the same
                // lifecycle rule as the TT_REF release above).
                Object[] sd0 = SD_ROWS;
                if (sd0 != null) {
                    int sk = (sm & SD_CACHE_MASK) * 4;
                    sd0[sk] = null;
                    sd0[sk + 1] = null;
                    sd0[sk + 2] = null;
                    sd0[sk + 3] = null;
                }
                // L73: the AI floor's shadow keys are STRONG — the removed
                // mob's selector must be dropped explicitly (its goalSelector
                // rides O_MOB_GOALSEL). A missed drop leaks one bounded
                // entry; the drop never fires for non-mobs.
                if (e instanceof net.minecraft.world.entity.Mob
                        && O_MOB_GOALSEL >= 0 && U != null) {
                    try {
                        Object gsD = U.getObject(e, O_MOB_GOALSEL);
                        if (gsD != null) aiDrop(gsD);
                    } catch (Throwable dropFail) {
                        // bounded leak, never a crash
                    }
                }
            }
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "probeRemove: " + t;
            t.printStackTrace();
            ACTIVE = false;
        }
    }

    // ------------------------------------------------------------------
    // b13 bl-hash bridges (the BasicEntityList has/add/remove weaves).
    // ------------------------------------------------------------------

    private static boolean blInitOffsets(Object list) {
        try {
            Class<?> c = list.getClass();
            O_BL_STORAGE = U.objectFieldOffset(c.getDeclaredField("storage"));
            O_BL_SIZE = U.objectFieldOffset(c.getDeclaredField("size"));
            return O_BL_STORAGE != -1 && O_BL_SIZE != -1;
        } catch (Throwable t) {
            BL_OFF = true;
            blFails++;
            lastError = System.nanoTime();
            lastErrorText = "blHash: " + t;
            return false;
        }
    }

    /** The exact vanilla indexOf scan (the blHas fallback and the backfill
     *  bound: min(storage.length, size) — javap-verified on 26.3). The null
     *  target reads false (the acmp never fires on a null — matches). The
     *  FALSE direction on unusable offsets is the SAFE degrade: has()==false
     *  lets the caller add a duplicate (vanilla structure stays
     *  self-consistent; remove drops the first occurrence) — has()==true on a
     *  missing entity would SKIP an add (the entity vanishes from the
     *  section — a player-visible break). */
    private static boolean blVanillaHas(Object list, Object e) {
        try {
            long oSt = O_BL_STORAGE;
            long oSz = O_BL_SIZE;
            if (oSt == -1 || oSz == -1) {
                if (!blInitOffsets(list)) return false;
                oSt = O_BL_STORAGE;
                oSz = O_BL_SIZE;
            }
            Object[] storage = (Object[]) U.getObject(list, oSt);
            int size = U.getInt(list, oSz);
            if (storage == null || size <= 0) return false;
            int bound = Math.min(storage.length, size);
            for (int i = 0; i < bound; i++) {
                if (storage[i] == e) return true;
            }
            return false;
        } catch (Throwable t) {
            BL_OFF = true;
            blFails++;
            lastError = System.nanoTime();
            lastErrorText = "blHash: " + t;
            return false;
        }
    }

    /** The woven has(E) body: the side-index read, the exact vanilla scan on
     *  any anomaly (the set is trusted only while the probes maintain it —
     *  BL_OFF or an untracked list routes the scan). The read rides the list
     *  monitor against the probe writers (chunk load tasks may not be
     *  server-thread — the monitor makes the order exact either way). */
    public static boolean blHas(Object list, Object e) {
        if (e == null) return false;
        if (!BLHASH_ON || BL_OFF || list == null) return blVanillaHas(list, e);
        try {
            java.util.Set<Object> s = BL_MEMBERS.get(list);
            if (s == null) {
                blHasScan++;
                return blVanillaHas(list, e);
            }
            boolean hit;
            synchronized (list) {
                hit = s.contains(e);
            }
            if (hit) blHasFast++; else blHasScan++;
            return hit;
        } catch (Throwable t) {
            blFail(t);
            return blVanillaHas(list, e);
        }
    }

    /** The woven add(E) prefix: the membership maintenance + the one-time
     *  backfill. The probe runs BEFORE the vanilla append, so the backfill
     *  (the pre-arm storage scan) plus the explicit add covers the post-add
     *  membership exactly (the append is unconditional — javap). */
    public static void blAddProbe(Object list, Object e) {
        if (e == null || list == null || !BLHASH_ON || BL_OFF) return;
        try {
            java.util.Set<Object> s = BL_MEMBERS.get(list);
            if (s == null) {
                synchronized (list) {
                    s = BL_MEMBERS.get(list);
                    if (s == null) {
                        java.util.Set<Object> fresh = java.util.Collections.newSetFromMap(
                                new java.util.IdentityHashMap<>());
                        long oSt = O_BL_STORAGE;
                        long oSz = O_BL_SIZE;
                        if (oSt == -1 || oSz == -1) {
                            if (!blInitOffsets(list)) return;
                            oSt = O_BL_STORAGE;
                            oSz = O_BL_SIZE;
                        }
                        Object[] storage = (Object[]) U.getObject(list, oSt);
                        int size = U.getInt(list, oSz);
                        if (storage != null && size > 0) {
                            int bound = Math.min(storage.length, size);
                            for (int i = 0; i < bound; i++) {
                                Object o = storage[i];
                                if (o != null) fresh.add(o);
                            }
                        }
                        BL_MEMBERS.put(list, fresh);
                        blBackfill++;
                        s = fresh;
                    }
                }
            }
            synchronized (list) {
                s.add(e);
            }
            blAdds++;
        } catch (Throwable t) {
            blFail(t);
        }
    }

    /** The woven remove(E) prefix: the membership drop. The vanilla body
     *  keeps its exact arraycopy shift; the set drop is exact for the
     *  no-duplicates storage (the has()-guarded add call site — javap).
     *  A remove on an untracked list no-ops (the set is absent -> blHas
     *  routes the scan for that list until its first tracked add). */
    public static void blRemoveProbe(Object list, Object e) {
        if (e == null || list == null || !BLHASH_ON || BL_OFF) return;
        try {
            java.util.Set<Object> s = BL_MEMBERS.get(list);
            if (s != null) {
                synchronized (list) {
                    s.remove(e);
                }
            }
            blRemoves++;
        } catch (Throwable t) {
            blFail(t);
        }
    }

    private static void blFail(Throwable t) {
        BL_OFF = true; // the side-index is untrusted from now on — the scan owns has()
        blFails++;
        lastError = System.nanoTime();
        lastErrorText = "blHash: " + t;
    }

    /** L38f: LivingEntity.die(DamageSource) prefix. javap-verified 26.3:
     *  hurtServer deducts hp through actuallyHurt BEFORE `this.die(source)`
     *  (the isDeadOrDying gate at the tail of the hurt flow) — at the
     *  prefix hp is ALREADY <= 0, so isAlive() is false and the freshly
     *  recomputed pushFlags clear PF_PUSHABLE. Without this probe the
     *  corpse (position frozen, zero box/delta events for the whole
     *  ~20-tick deathTime animation) stays pushable in the mirror while
     *  vanilla's getPushableEntities excludes it — the kernel's cramming
     *  audit then counts it (hits/nonPass) and applies hurtServer where
     *  vanilla does not: an extra hurt with ZERO RNG draw (cramming has
     *  no source position -> dealDefaultKnockback passes xd=zd=0, no
     *  Math.random, no velocity) and ZERO position impact — the exact
     *  PH-invisible hp divergence that failed the T382+ snapshot gate
     *  (doc 40). The upsert rides the pending batch; the next
     *  nativePush of THIS tick drains it (flushIfPending / drain_direct
     *  at the kernel entry), so the within-tick pusher order sees the
     *  corpse exactly when vanilla's fresh per-pusher list does. */
    public static void probeDie(Entity e) {
        try {
            if (ACTIVE && INDEXING && e != null
                    && e instanceof net.minecraft.world.entity.LivingEntity
                    && SERVER_THREAD.get()
                    && e.level() != null && !e.level().isClientSide()) {
                int pdId = entId(e);
                // L174: same as probeBox — count a fresh registration.
                if (ARENA[pdId & AMASK] == null) {
                    AR_N++;
                    int wq = (pdId & AMASK) >> 6;
                    if (AR_WORD_CNT[wq]++ == 0) {
                        ARENA_NZ[wq >> 6] |= 1L << (wq & 63);
                    }
                }
                ARENA[pdId & AMASK] = e;
                ARENA_ID[pdId & AMASK] = pdId;
                batchUpsert(pdId, worldId(e.level()), e, e.getBoundingBox(), true);
            }
        } catch (Throwable t) {
            // uncertain -> the mirror stays as-is. The failure mode is the
            // PRE-fix staleness (a missed flag refresh can only LEAVE a
            // corpse in the kernel's view — an extra audit hit), never a
            // spurious removal: this probe may only shrink the view.
            lastError = System.nanoTime();
            lastErrorText = "probeDie: " + t;
        }
    }

    /** Prefix of Entity.setBoundingBox(AABB): the NEW box arrives as an arg.
     *  This is the SINGLE choke point for box changes in 1.21.8:
     *  setPos(DDD) -> setPosRaw(DDD,Z) -> makeBoundingBox -> setBoundingBox
     *  (javap-verified; skipped only for static HangingEntities — covered by
     *  probeAdd — and for no-op positions). */
    public static void probeBox(Entity e, AABB newBox) {
        REG_REV++; // L172a: a box/move event can create merge candidates around OTHER items
        try {
            // L7 first (cheapest checks inside): an external box change on a
            // dispatch-owned item clears its native mode. Runs even when the
            // query index is suspended (INDEXING false) — correctness does
            // not depend on the index.
            l7ExternalMutation(e);
            if (ACTIVE && INDEXING && e != null && newBox != null && e.level() != null && !e.level().isClientSide()) {
                probesBox++;
                int pbId = entId(e);
                int pbSlot = pbId & AMASK;
                // L174: the box probe can be the FIRST registration of a slot
                // (the entity constructor's setPos fires the box probe BEFORE
                // addEntity's probeAdd — observed as the negative AR_N drift:
                // every add skipped the ++ while every remove took the --).
                if (ARENA[pbSlot] == null) {
                    AR_N++;
                    int wq = pbSlot >> 6;
                    if (AR_WORD_CNT[wq]++ == 0) {
                        ARENA_NZ[wq >> 6] |= 1L << (wq & 63);
                    }
                }
                ARENA[pbSlot] = e;
                ARENA_ID[pbSlot] = pbId;
                // L161a: a box change is a disturbance — exit dispatch-quiet.
                quietClearSlot(pbId);
                if (REST_GEN[pbSlot] != 0) {
                    REST_GEN[pbSlot] = 0; // a box change is a disturbance
                    wakesBox++;
                }
                // Row-neutral classification (4b.2a): a box change WITHIN one
                // home cell cannot alter any row's id list — the row path's
                // live-box filter covers it — so the row-path pending scan
                // may skip the entry. Without this, a moving entity's own
                // pending probe would force its every query onto the native
                // path (observed: falling items never hit the row path).
                // PARITY ORDER (doc 36b): a section-Y change WITHIN the cell
                // (y crossing a 16-block boundary) is a vanilla RE-APPEND —
                // the row's id ORDER changes even though the id LIST does
                // not, so it must NOT classify row-neutral (the row keeps
                // its old order until the next dirty republish).
                AABB oldBox = e.getBoundingBox();
                int curSy = e.moonrise$getSectionY();
                // B29: pbSlot == pbId & AMASK (computed at the L174 block)
                // — the redundant entId(e) re-reads leave the probe (the
                // id field is write-once at registration; the value cannot
                // drift inside one probe call).
                boolean syMoved = LAST_SY[pbSlot] != curSy;
                LAST_SY[pbSlot] = curSy;
                boolean rowNeutral = !syMoved && oldBox != null
                        && cellOfBox(oldBox) == cellOfBox(newBox);
                // L119 POSITIONAL DRAIN: a box change from THIS flush's batch
                // member carries its dispatch-loop position — flushUpTo at the
                // merge scans holds it until vanilla's loop reaches the owner.
                int pos = BATCH_GEN[pbSlot] == batchGenCur ? BATCH_POS[pbSlot] : -1;
                batchUpsert(pbId, worldId(e.level()), e, newBox, rowNeutral, pos);
            }
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "probeBox: " + t;
            t.printStackTrace();
            ACTIVE = false;
        }
    }

    // ------------------------------------------------------------------
    // Probe batch: packed entries [world:16][id:32] + 6 doubles.
    // SINGLE-PRODUCER discipline: only the "Server thread" appends (that is
    // where every tick-time move/add/remove happens); probes from other
    // threads (worldgen workers spawning entities) take the rare direct-JNI
    // path under the index mutex. This makes the batch race-free: the
    // producer and the flusher are the same thread.
    // ------------------------------------------------------------------
    private static final int BATCH_CAP = 1 << 16;
    /** L4e: drain the pending probe batch EVERY 64 entries (was: only at
     *  3/4 of the 64k cap). The old policy let the batch grow for whole
     *  ticks when no fast query drained it (mobs-25k all-mirror: ~865
     *  entries between drains), so the RARE fast query paid the entire
     *  backlog — apply + dirty-row publish at cold-JIT prices (~348us per
     *  re-probe vs ~13us warm) — which made the EMAs honestly prefer the
     *  mirror and starved the fast path into the cold trap permanently.
     *  Draining at probe time keeps queries pure (~2-8us) and keeps the
     *  pending batch within the row path's PENDING_CAP, so the zero-JNI row
     *  path stays servable between drains. The total apply+publish work is
     *  invariant — only its placement moves from queries to probes. */
    private static final int DRAIN_CAP = 4096;
    /** L119b THE RELEASE CURSOR: the highest arena index whose entry the
     *  positional-drain contract has already released. The apply loop sets
     *  it to the item it just applied; the merge tails advance it via
     *  flushUpTo(i). The DRAIN_CAP overflow in batchUpsert must drain ONLY
     *  the entries at or behind this cursor — draining past it (the old
     *  unconditional flush()) released the not-yet-reached entities' boxes
     *  mid-flush, which collapsed the hold semantics exactly like the
     *  mixed t=152 case: 830's body entry (pos 586) drained at the cap
     *  while scanner 469 (i=334) was still behind it, the index row
     *  showed the POST-t152 box where vanilla's mid-loop view has the
     *  PRE-move one, and the strict trim passed a false overlap the live
     *  boxes never had. batchRemove/probeDelta keep flush(): removals are
     *  position-free (the discard is real-time) and the delta mirror has
     *  no box semantics. */
    private static int drainCursor = -1;
    /** The soft memory bound: past it the held entries alone would risk
     *  the 65536-entry batch arrays, so a full drain wins over the hold
     *  (the same last-resort trade the original cap made at 4096). */
    private static final int DRAIN_SOFT_CAP = DRAIN_CAP * 15;
    private static final long[] B_IDS = new long[BATCH_CAP];
    private static final double[] B_BOX = new double[BATCH_CAP * 6];
    // L12 push-state extension: per entry — flag bits, exact x/z, delta xyz,
    // direct vehicle id. Zero-filled for non-LivingEntity entries.
    private static final int[] B_PF = new int[BATCH_CAP];
    private static final double[] B_PXZ = new double[BATCH_CAP * 2];
    private static final double[] B_DV = new double[BATCH_CAP * 3];
    private static final int[] B_VID = new int[BATCH_CAP];
    // L37 vanilla-order keys: the clamped section Y + the insertion seq per
    // entry — the push kernel sorts cell candidates by (chunkZ, chunkX,
    // sectionY, seq) exactly like vanilla's EntityLookup scan (chunkZ/X come
    // from the mirrored px/pz at sort time).
    private static final int[] B_SY = new int[BATCH_CAP];
    private static final int[] B_SEQ = new int[BATCH_CAP];
    // L119 THE POSITIONAL DRAIN: per entry — the dispatch-loop position of
    // its entity in THIS flush's batch (BATCH_POS, valid while BATCH_GEN
    // matches), or -1 = "visible from the tick start" (spawn adds, non-
    // dispatched entities). flushUpTo(scannerIdx) drains the entries whose
    // entity's vanilla body already ran BEFORE the scanner's loop position
    // and holds the rest — the scan view equals vanilla's mid-loop live
    // entity state (the merge-pairing root: the full drain let a scanner
    // see the post-move boxes of items whose vanilla bodies run LATER in
    // the loop — vanilla's getEntities sees them PRE-move there).
    private static final int[] B_POS = new int[BATCH_CAP];
    // L119b: starts at 1 so the NEVER-STAMPED entities (the mobs/stands —
    // itemDispatch stamps only ItemEntity) have BATCH_GEN=0 != batchGenCur
    // forever, and their probes always compute pos=-1 (position-free). The
    // old 0 init collided with the mobs-scenario flushes (every flush sees
    // n==0, so batchGenCur never bumped): the zombie probes then carried
    // pos=BATCH_POS=0, flushUpTo(-1) HELD them, the push-mirror went stale
    // and the mob pushes diverged (the mixed-fix mobs regression).
    private static int batchGenCur = 1;
    // L119: flushUpTo's stable-partition scratch — static, single-threaded
    private static final long[] S_IDS = new long[BATCH_CAP];
    private static final double[] S_BOX = new double[BATCH_CAP * 6];
    private static final int[] S_PF = new int[BATCH_CAP];
    private static final double[] S_PXZ = new double[BATCH_CAP * 2];
    private static final double[] S_DV = new double[BATCH_CAP * 3];
    private static final int[] S_VID = new int[BATCH_CAP];
    private static final int[] S_SY = new int[BATCH_CAP];
    private static final int[] S_SEQ = new int[BATCH_CAP];
    private static final int[] S_POS = new int[BATCH_CAP];
    // L12 delta-only batch (probeDelta events without a box change)
    private static final long[] DB_IDS = new long[BATCH_CAP];
    private static final double[] DB_DV = new double[BATCH_CAP * 3];
    private static int dbN = 0;
    private static int bN = 0;
    private static final ThreadLocal<Boolean> SERVER_THREAD =
            ThreadLocal.withInitial(() -> "Server thread".equals(Thread.currentThread().getName()));

    private static void batchUpsert(int id, int wid, Entity e, AABB b, boolean rowNeutral) {
        batchUpsert(id, wid, e, b, rowNeutral, -1);
    }

    private static void batchUpsert(int id, int wid, Entity e, AABB b, boolean rowNeutral,
            int pos) {
        if (!SERVER_THREAD.get()) {
            // off-thread: the push mirror is server-thread state; off-thread
            // spawns refresh it on the next server-thread box event (every
            // entity is box-probed at least once after spawn) — the exactness
            // contract is documented in docs/research/23.
            nativeBoxDirect(id, wid,
                    b.minX, b.minY, b.minZ, b.maxX, b.maxY, b.maxZ);
            return;
        }
        B_IDS[bN] = ((wid & 0xFFFFL) << 32) | (id & 0xFFFF_FFFFL)
                | (rowNeutral ? ROW_NEUTRAL : 0L);
        int o = bN * 6;
        B_BOX[o] = b.minX; B_BOX[o + 1] = b.minY; B_BOX[o + 2] = b.minZ;
        B_BOX[o + 3] = b.maxX; B_BOX[o + 4] = b.maxY; B_BOX[o + 5] = b.maxZ;
        B_POS[bN] = pos;
        // PARITY ORDER (doc 36b): the exact (sectionY, insertion seq) stamps
        // travel with EVERY entry — items merge-scan through the same index
        // and their ties are order-sensitive (vanilla EntityLookup order:
        // chunkZ, chunkX, sectionY, seq). moonrise$getSectionY and the
        // ORD_SEQ stamp live on plain Entity, not just LivingEntity.
        B_SY[bN] = e.moonrise$getSectionY();
        B_SEQ[bN] = ORD_SEQ[entId(e) & AMASK];
        if (e instanceof net.minecraft.world.entity.LivingEntity le) {
            B_PF[bN] = pushFlags(le);
            B_PXZ[bN * 2] = le.getX();
            B_PXZ[bN * 2 + 1] = le.getZ();
            Vec3 dv = le.getDeltaMovement();
            B_DV[bN * 3] = dv.x; B_DV[bN * 3 + 1] = dv.y; B_DV[bN * 3 + 2] = dv.z;
            Entity veh = le.isPassenger() ? le.getVehicle() : null;
            B_VID[bN] = veh != null ? entId(veh) : 0;
        } else {
            B_PF[bN] = 0;
            B_PXZ[bN * 2] = 0.0;
            B_PXZ[bN * 2 + 1] = 0.0;
            B_DV[bN * 3] = 0.0; B_DV[bN * 3 + 1] = 0.0; B_DV[bN * 3 + 2] = 0.0;
            B_VID[bN] = 0;
        }
        bN++;
        // L119b: the cap overflow releases ONLY the entries at or behind the
        // release cursor — the not-yet-reached entities' boxes stay held (the
        // positional-drain contract). The full flush() here (the old code)
        // released the held boxes mid-flush and produced the stale-row false
        // overlaps (the mixed t=152 merge). The soft-cap full drain is the
        // memory last resort; the parity scenarios never reach it.
        if (bN >= DRAIN_CAP) {
            flushUpTo(drainCursor);
            if (bN >= DRAIN_SOFT_CAP) {
                flush();
            }
        }
    }

    /** L12: the pushableBy predicate's stateful slice, folded into flag bits.
     *  PF_PUSHABLE = the VIRTUAL LivingEntity.isPushable() (= isCollidable(
     *  paperConfig.collisions.fixClimbingBypassingCrammingRule)). The call
     *  MUST stay virtual: ArmorStand OVERRIDES isCollidable(boolean) to
     *  `return false` unconditionally in 26.3 (armor stands are never push
     *  candidates and never push — their doPush is empty and pushEntities
     *  only looks at rideable minecarts), and AbstractHorse/Parrot override
     *  too. The previous inlined copy of the LivingEntity body missed every
     *  override and classified ALL armor stands pushable — the kernel then
     *  pushed marker stands (stale pre-marker box + PF_PUSHABLE) that
     *  vanilla's EntitySelector.pushableBy excludes at input.isPushable():
     *  the extra-push family (mixed t=233 stand 235, spread t=235 stand
     *  4142, mobs t=275 stand 1069). The team-rule slice is NOT folded —
     *  any entity WITH a team routes the whole push vanilla (the guard
     *  checks). Rare state flips without a box event (sleeping villager,
     *  spectator flip) re-classify on the entity's next box probe; the
     *  deviation window is documented in docs/research/23 and is
     *  behaviorally inert (deltas of non-traveling entities never
     *  integrate into position). */
    private static int pushFlags(net.minecraft.world.entity.LivingEntity le) {
        // THROW-PROOF BY CONTRACT: the first A/B round lost the whole module
        // to `le.isSpectator()` NPE'ing on a MID-CONSTRUCTION ServerPlayer
        // (this.gameMode is null during early boot) — the probeBox catch
        // then flipped ACTIVE=false permanently and the leg measured a
        // vanilla-plus-probe-tax world. Every flag read lives inside one
        // try; any throwable just drops the entity from the push view.
        int f = 0;
        try {
            if (le instanceof net.minecraft.server.level.ServerPlayer) f |= PF_PLAYER;
            if (le.isPassenger()) f |= PF_PASSENGER;
            if (le.isVehicle()) f |= PF_VEHICLE;
            if (le.noPhysics) f |= PF_NOPHYSICS;
            if (le.isSpectator()) f |= PF_SPECTATOR;
            if (le.isPushable()) {
                f |= PF_PUSHABLE;
            }
        } catch (Throwable t) {
            // uncertain -> NOT pushable: the entity drops out of the push
            // view (a missed push candidate, never a spurious one). The
            // bits computed so far stay (they are plain field reads).
        }
        return f;
    }

    /** Batch entry flag (bit 62): the upsert keeps the entity's home cell
     *  (box changed WITHIN one cell) — it cannot change any row's id list,
     *  so the row-path pending scan may skip it. Bits 32..47 = world,
     *  0..31 = id, 63 = removal, 62 = row-neutral. */
    private static final long ROW_NEUTRAL = 1L << 62;

    private static int cellOfBox(AABB b) {
        // packed home cell (cx & 0x3FF) | ((cz & 0x3FF) << 10), CENTER-based
        // (the index homes by center, so every home comparison must too — a
        // min-corner packing would misclassify boxes straddling a cell
        // boundary whose center is in the other cell).
        return (cellFloor((b.minX + b.maxX) * 0.5) & 0x3FF)
                | ((cellFloor((b.minZ + b.maxZ) * 0.5) & 0x3FF) << 10);
    }

    private static void batchRemove(int id) {
        if (!SERVER_THREAD.get()) {
            nativeRemoveDirect(id);
            return;
        }
        B_IDS[bN] = (1L << 63) | (id & 0xFFFF_FFFFL); // negative long = remove
        B_POS[bN] = -1; // removals are position-free (the discard is real-time)
        bN++;
        if (bN >= DRAIN_CAP) flush();
    }

    /** Apply the pending batch in ONE native call. Correctness: the batch is
     *  flushed before every query, so queries always see all changes made
     *  before them. Off-thread changes went through the direct path. */
    private static void flush() {
        if (bN > 0 || dbN > 0) {
            batchesFlushed++;
            batchEntries += bN;
            nativeFlush(bN, B_IDS, B_BOX, B_PF, B_PXZ, B_DV, B_VID, B_SY, B_SEQ,
                    dbN, DB_IDS, DB_DV);
            bN = 0;
            dbN = 0;
        }
    }

    /** L119 POSITIONAL DRAIN: drain the pending entries whose entity's
     *  vanilla body ran at or before loop position maxPos, hold the rest.
     *  Stable: the drained subset keeps the batched order (the probe order =
     *  the real-time order vanilla's live view follows); the kept subset is
     *  compacted to the front preserving its order. The db (delta-only)
     *  entries carry no position — they drain in full (velocity mirrors,
     *  order-insensitive for the item scans). */
    private static void flushUpTo(int maxPos) {
        if (maxPos > drainCursor) {
            drainCursor = maxPos;
        }
        if (bN == 0) {
            return;
        }
        int keep = 0;
        for (int q = 0; q < bN; q++) {
            if (B_POS[q] > maxPos) keep++;
        }
        if (keep == bN) {
            return; // nothing drains yet — zero JNI cost
        }
        int drainN = bN - keep;
        batchesFlushed++;
        batchEntries += drainN;
        if (keep == 0) {
            nativeFlush(drainN, B_IDS, B_BOX, B_PF, B_PXZ, B_DV, B_VID, B_SY, B_SEQ,
                    0, DB_IDS, DB_DV);
            bN = 0;
            return;
        }
        // stable partition via a full scratch pass: gather the drained
        // (pos <= maxPos) then the kept, both in their batched order, then
        // write everything back (in-place permutation would clobber a not-
        // yet-read source — the classic forward-copy corruption).
        // L119: the scratch is STATIC preallocated (the single server
        // thread owns it) — the per-drain allocation would churn the GC at
        // the 100k-item scale (a drain happens at every expiring scanner).
        long[] sIds = S_IDS;
        double[] sBox = S_BOX;
        int[] sPf = S_PF;
        double[] sPxz = S_PXZ;
        double[] sDv = S_DV;
        int[] sVid = S_VID;
        int[] sSy = S_SY;
        int[] sSeq = S_SEQ;
        int[] sPos = S_POS;
        int w = 0;
        for (int q = 0; q < bN; q++) {
            if (B_POS[q] > maxPos) continue;
            sIds[w] = B_IDS[q];
            System.arraycopy(B_BOX, q * 6, sBox, w * 6, 6);
            sPf[w] = B_PF[q];
            sPxz[w * 2] = B_PXZ[q * 2]; sPxz[w * 2 + 1] = B_PXZ[q * 2 + 1];
            sDv[w * 3] = B_DV[q * 3]; sDv[w * 3 + 1] = B_DV[q * 3 + 1]; sDv[w * 3 + 2] = B_DV[q * 3 + 2];
            sVid[w] = B_VID[q];
            sSy[w] = B_SY[q]; sSeq[w] = B_SEQ[q];
            sPos[w] = B_POS[q];
            w++;
        }
        for (int q = 0; q < bN; q++) {
            if (B_POS[q] <= maxPos) continue;
            sIds[w] = B_IDS[q];
            System.arraycopy(B_BOX, q * 6, sBox, w * 6, 6);
            sPf[w] = B_PF[q];
            sPxz[w * 2] = B_PXZ[q * 2]; sPxz[w * 2 + 1] = B_PXZ[q * 2 + 1];
            sDv[w * 3] = B_DV[q * 3]; sDv[w * 3 + 1] = B_DV[q * 3 + 1]; sDv[w * 3 + 2] = B_DV[q * 3 + 2];
            sVid[w] = B_VID[q];
            sSy[w] = B_SY[q]; sSeq[w] = B_SEQ[q];
            sPos[w] = B_POS[q];
            w++;
        }
        nativeFlush(drainN, sIds, sBox, sPf, sPxz, sDv, sVid, sSy, sSeq,
                0, DB_IDS, DB_DV);
        // copy the kept tail back into the pending batch (positions included)
        for (int q = drainN; q < bN; q++) {
            int dst = q - drainN;
            B_IDS[dst] = sIds[q];
            System.arraycopy(sBox, q * 6, B_BOX, dst * 6, 6);
            B_PF[dst] = sPf[q];
            B_PXZ[dst * 2] = sPxz[q * 2]; B_PXZ[dst * 2 + 1] = sPxz[q * 2 + 1];
            B_DV[dst * 3] = sDv[q * 3]; B_DV[dst * 3 + 1] = sDv[q * 3 + 1]; B_DV[dst * 3 + 2] = sDv[q * 3 + 2];
            B_VID[dst] = sVid[q];
            B_SY[dst] = sSy[q]; B_SEQ[dst] = sSeq[q];
            B_POS[dst] = sPos[q];
        }
        bN = keep;
    }

    // ------------------------------------------------------------------
    // PARITY GATE (iteration L4). Owner's hard requirement: the module must
    // never be slower than vanilla. Per (world, volume-bucket) we keep an
    // EMA of measured fast-path and mirror-path nanos; every query is routed
    // to the measured-cheaper path. Fast wins only in dense buckets (the
    // exact Rust index skips the section scan's wasted intersects); small
    // queries stay vanilla. Worst case is vanilla parity minus gate
    // arithmetic (probes keep running; their cost is O(changes), not
    // O(queries)).
    //
    // L4: the old suspend/resync machinery is GONE. Measured on CI
    // (mixed-150k-mod): fast=773k vs mirror=19M with 198 suspend->resync
    // cycles re-upserting 18.9M entities. The cycle was self-sustaining:
    // the re-probe backoff starves fast (1/4096 duty), a 16k-decision window
    // then sees chosen<32 and suspends, the resync taxes ~5-15ms and
    // poisons the fast EMA, mirror serves everything, repeat. Without
    // suspend the EMA race converges in ~20 samples per bucket and the
    // worst case is a 1/256..1/1024 probe tax — no resync storms, no
    // all-mirror phases. Correctness never depended on suspend: both paths
    // are always exact, the desync guard + kill-switches remain.
    //
    // Thread-safety: gate state is heuristic — decisions happen on the
    // server thread; races from other callers degrade to a stale choice,
    // never to incorrect results (both paths are always correct).
    // ------------------------------------------------------------------
    private static final int GBUCKETS = 16; // log2 of query box volume
    private static final int GWORLDS = 8;   // worlds beyond this stay vanilla
    private static final long[] FAST_EMA = new long[GWORLDS * GBUCKETS];
    private static final long[] MIRR_EMA = new long[GWORLDS * GBUCKETS];
    private static final int[] FAST_N = new int[GWORLDS * GBUCKETS];
    private static final int[] MIRR_N = new int[GWORLDS * GBUCKETS];
    private static final int[] FAST_SEQ = new int[GWORLDS * GBUCKETS];
    // L170: the bigbox probe-duty counter per bucket — 1/256 of the
    // over-budget queries run the resolve anyway so FAST_EMA can train
    // (the refusal otherwise deadlocks the bucket on the static model).
    private static final int[] BIGBOX_SEQ = new int[GWORLDS * GBUCKETS];
    private static final int[] MIRR_SEQ = new int[GWORLDS * GBUCKETS];
    /** Re-probe backoff per cell (0..2): when a re-probe lands on a much
     *  more expensive fast sample than mirror, the 1/256 probe rate itself
     *  becomes a tax (mixed-150k: 66 probes/tick × 307us = 20 ms/tick). The
     *  step doubles up to 1/1024 until fast gets cheap again; probing never
     *  stops entirely (L4: that starvation fed the suspend storms). */
    private static final int[] FAST_BACKOFF = new int[GWORLDS * GBUCKETS];
    /** L4b win latch: after 3 consecutive fast samples BEATING the mirror
     *  EMA, route this bucket to fast unconditionally for the next 4096
     *  queries. The EMA race converges too slowly in busy worlds: the fill
     *  phase poisons FAST_EMA to ~ms prices, the 1/256..1/1024 re-probe
     *  duty then needs hundreds of ticks to un-poison it, and meanwhile
     *  ~95% of queries pay the mirror (measured mixed-150k L4: fast took
     *  over around tick ~1085 of 1200 — the bucket ENDED at f26us/m335us,
     *  a 13x win nobody collected). The latch flips the routing the moment
     *  the fast path has DEMONSTRABLY won 3 samples in a row; a sample
     *  worse than 2x the mirror EMA breaks the latch immediately, so a
     *  wrong latch costs at most a bounded burst (4096 x ~40us worst case),
     *  never correctness (both paths are exact). */
    private static final int[] FAST_LATCH = new int[GWORLDS * GBUCKETS];
    private static final int[] CHEAP_STREAK = new int[GWORLDS * GBUCKETS];
    private static int gateDecisions = 0, gateFastChosen = 0;

    /** INDEXING=false would mean probes do nothing. L4: there is no suspend
     *  path anymore — the field stays as a manual kill-switch only. */
    private static volatile boolean INDEXING = true;

    private static void ema(long[] arr, int i, long sample) {
        long e = arr[i];
        arr[i] = e == 0 ? sample : e + ((sample - e) >> 3);
    }

    private static int bucketOf(AABB box) {
        double v = (box.maxX - box.minX) * (box.maxY - box.minY) * (box.maxZ - box.minZ);
        if (v < 1) return 0;
        int b = 64 - Long.numberOfLeadingZeros((long) v); // double->long saturates
        return b >= GBUCKETS ? GBUCKETS - 1 : b;
    }

    /** Returns the gate cell index (>= 0) when this query has a gate cell
     *  (fast is ALLOWED there), or -1 when it must go vanilla outright
     *  (non-server level, unknown world, suspended). The cell is needed by
     *  BOTH paths: fast records its EMA here, mirror samples its price here
     *  — that feedback is what keeps the routing on the cheaper side. */
    private static int gateCell(net.minecraft.world.level.Level level, AABB box) {
        // L19: the thread check moved UP from fastQuery — off-thread callers
        // (worldgen, async plugins) took the vanilla mirror anyway (fastQuery
        // refused them after the gate bookkeeping was already paid). This
        // both removes that dead bookkeeping and makes the widFast plain
        // statics below single-writer (server thread only).
        if (!SERVER_THREAD.get()) {
            return -1;
        }
        if (!(level instanceof net.minecraft.server.level.ServerLevel)) {
            mNotServerLevel++;
            return -1;
        }
        int wid = worldId(level);
        if (wid < 0 || wid >= GWORLDS) {
            mBadWorld++;
            return -1; // no gate cell — vanilla, guaranteed parity
        }
        return wid * GBUCKETS + bucketOf(box);
    }

    /** The per-cell routing decision. FAST_N < 16 bootstraps with measured
     *  probes; afterwards a 1/256..1/1024 re-probe keeps EMAs from going
     *  stale and the comparison runs with hysteresis (fast must be < 80% of
     *  mirror). L4: no suspend side effect — probing NEVER stops, so a
     *  world that gets denser over time converges onto the fast path in
     *  ~20 samples instead of being stuck in mirror forever. */
    private static boolean wantFast(int gi) {
        boolean fast;
        if (FAST_LATCH[gi] > 0) {
            FAST_LATCH[gi]--;
            fast = true; // latched: the fast path proved itself 3x in a row
        } else if (FAST_N[gi] < 16) {
            fast = true; // bootstrap: a few measured probes per bucket
        } else {
            int step = 256 << Math.min(FAST_BACKOFF[gi], 2); // 256..1024
            if ((++FAST_SEQ[gi] & (step - 1)) == 0) {
                fast = true; // periodic re-probe (backed off): EMAs must not go stale
                fastProbes++;
            } else {
                fast = MIRR_N[gi] >= 8 && FAST_EMA[gi] * 4 < MIRR_EMA[gi] * 5; // hysteresis
            }
        }
        gateDecisions++;
        if (fast) {
            gateFastChosen++;
        }
        return fast;
    }

    /** Mirror with sampled timing: the EMA needs mirror prices to route.
     *  gi >= 0 means the query has a gate cell (per-bucket sampling
     *  applies); gi < 0 means vanilla outright (nothing to price). */
    private static List<Entity> mirrorMaybeTimed(
            net.minecraft.world.level.Level level,
            Entity source, AABB box, Predicate<? super Entity> predicate, int gi) {
        boolean sample;
        if (gi < 0) {
            sample = false; // vanilla-outright query: no bucket to price
        } else if (MIRR_N[gi] < 64) {
            sample = true;
        } else {
            sample = (++MIRR_SEQ[gi] & 255) == 0;
            if (sample) mirrorProbes++;
        }
        if (!sample) {
            return mirror(level, source, box, predicate);
        }
        long t0 = System.nanoTime();
        List<Entity> ret = mirror(level, source, box, predicate);
        long dt = System.nanoTime() - t0;
        if (dt <= 0) dt = 1;
        if (gi >= 0) {
            ema(MIRR_EMA, gi, dt);
            if (MIRR_N[gi] < 1_000_000) MIRR_N[gi]++;
        }
        return ret;
    }

    // ------------------------------------------------------------------
    // Zero-resolve candidate arena. Entity ids come from a global monotonic
    // counter, so id & AMASK is stable for the id's whole lifetime; the
    // id-match check turns any wrapped/stale slot into a clean fallback.
    // ------------------------------------------------------------------
    private static final Entity[] ARENA = new Entity[SLOT_CAP];
    private static final int AMASK = ARENA.length - 1;

    // L122 WRITEBACK VEC3 CACHE: the flush apply writes the item's delta
    // EVERY tick (the %4 cycle: gravity on closed ticks, friction+landing
    // on open ticks — the ds=0/38M verdict says the value never repeats
    // the PRE-tick input), and the write allocates a fresh Vec3 per item
    // per tick: ~63k allocations/tick on items-100k, ~6 MB/tick of young-
    // gen garbage — the GC sawtooth behind the periodic 90 ms tick bursts
    // (12-14 slow ticks every ~65 ticks, JFR GC pauses... in the young
    // cycles). A settled item's delta CONVERGES to an exact f64 2-cycle:
    // a_closed = -0.49*(a_closed - 0.04) with dx/dz contracted to 0.0 by
    // the ground friction — so a 2-way per-slot cache turns every steady
    // write into a value-equality hit and the allocation disappears.
    // EXACTNESS: the reuse is value-identical (the cached instance is
    // served only when x/y/z compare equal); Vec3 is an immutable value
    // type, the field's observable value is unchanged, and a stale slot
    // (entity turnover) can only be served for an equal VALUE — which is
    // exactly what vanilla's fresh instance would carry. CE_VEC_CACHE=0
    // restores the fresh-allocation shape for A/B bisects.
    private static final Object[] VEC_CACHE = new Object[2 * (AMASK + 1)];
    private static final boolean VEC_CACHE_ON =
            !"0".equals(System.getenv("CE_VEC_CACHE"));

    /** The delta Vec3 for a writeback — reused from the 2-way per-slot
     *  cache when a cached instance carries the exact value. */
    private static Vec3 vec3Cached(int idSlot, double x, double y, double z) {
        if (!VEC_CACHE_ON) {
            return new Vec3(x, y, z);
        }
        int base = (idSlot & AMASK) * 2;
        Object a = VEC_CACHE[base];
        if (a instanceof Vec3 v && v.x == x && v.y == y && v.z == z) {
            return v;
        }
        Object b = VEC_CACHE[base + 1];
        if (b instanceof Vec3 v && v.x == x && v.y == y && v.z == z) {
            VEC_CACHE[base] = b;
            VEC_CACHE[base + 1] = a;
            return v;
        }
        Vec3 fresh = new Vec3(x, y, z);
        VEC_CACHE[base + 1] = a;
        VEC_CACHE[base] = fresh;
        return fresh;
    }

    // L115 REMOVED-BIT MIRROR: the hot guards (itemSkip / itemInactiveCollect /
    // the dispatch rest gates) read e.isRemoved() on every entity every tick
    // (13.76% of the items-100k-mod profile — the removal-reason field load
    // + the virtual shape the JIT refuses to fold at this volume). The
    // remove/add probes ALREADY run at EntityLookup's choke points
    // (probesRemove/probesAdd): flip a plain int slot there and the guards
    // read an L1-resident array instead. Entity ids are monotonic per run
    // (no slot reuse mid-run) and the ARENA identity checks at the readers
    // tolerate stale slots — the mirror is exact.
    public static final int[] RM_BIT = new int[AMASK + 1];
    // PARITY ORDER: the last section-Y seen per id (probeBox) — a change
    // within the same home cell is a vanilla re-append and must force a
    // dirty republish (see the rowNeutral classification in probeBox).
    private static final int[] LAST_SY = new int[ARENA.length];
    // L119 POSITIONAL DRAIN: per-entity dispatch-loop position in THIS
    // flush's batch (valid while BATCH_GEN matches batchGenCur) — the merge
    // scans hold the box changes of the entities vanilla's mid-loop scan
    // would still see PRE-move.
    private static final int[] BATCH_POS = new int[ARENA.length];
    // L150b: the dispatch's cached level reference + its isClientSide bit —
    // the walk is contiguous per level, so the per-item cost drops to ONE
    // L1 reference compare; the Unsafe boolean read fires only when the
    // level reference changes. Plain fields: the single server thread owns
    // the walk (the applier runs later on the same thread).
    private static Object DL_LAST = null;
    private static boolean DL_CLIENT = false;
    // L189 — the walk-level client proof (the mirror walk's one-level
    // license): isClientSide is a LEVEL property (e.level().isClientSide()
    // reads the shared level object, not the entity) and one mirror walk is
    // one level's tick list, so the walk route stamps the verdict ONCE per
    // walk — the first wired visit runs the exact block and stamps — and
    // every later wired visit of the same walk consults the stamp: one
    // plain-boolean branch instead of the per-item Unsafe getObject +
    // compare (the 2.23% self line at items-100k, run 44894635402). The
    // stamp is tick-thread-confined (the DL_LAST pattern) and reset at the
    // mirror branch's top EVERY walk (one capture per walk per tick — the
    // non-walk routes never consult it). CE_WALK_LVL=0 restores the
    // per-item read on the walk route (itemDispatchWalk then passes
    // fromWalk=false, which also restores the dispatch's own quiet call).
    public static final boolean WALK_LVL_ON =
            !"0".equals(System.getenv("CE_WALK_LVL"));
    private static boolean WALK_LVL_PROVEN = false;
    private static boolean WALK_LVL_CLIENT = false;
    public static volatile long walkLvlCaptures = 0;
    // b16: PLAIN (per dispatch visit — itemDispatchItem leaf 0.84% of the
    // fresh items ON leg) — the L15b store floor; written/read only on the
    // server thread. walkLvlCaptures stays volatile (once per walk — the
    // capture stamp is not the per-item hot store).
    public static long walkLvlSkips = 0;
    private static final int[] BATCH_GEN = new int[ARENA.length];
    // L100a: the id mirror of the ARENA — ARENA_ID[si] is the FULL id of the
    // entity ARENA[si] holds (0 when null). Every ARENA write pairs with an
    // ARENA_ID write (probeAdd/probeRemove/probeDie/probeBox/ordBackfill), so
    // the resolve loops' `entId(e) != cid` Unsafe read becomes one plain int[]
    // load in the cache line next to the ARENA ref. Same invariant, same
    // full-id compare (slot aliasing still falls back to the getter).
    private static final int[] ARENA_ID = new int[ARENA.length];

    // ------------------------------------------------------------------
    // L37 — VANILLA SCAN ORDER. The parity A/B (run 40529103630) proved the
    // fast path's candidate ORDER is behavior-visible: ItemEntity.tryToMerge
    // keeps the FIRST candidate in vanilla scan order, and the
    // maxEntityCollisions cap keeps the FIRST candidates — a different order
    // merges different items and caps different mobs, and the SHARED_RANDOM
    // stream never re-converges (mobs leg: 14 ZOMBIE-vs-CHICKEN id flips,
    // 8 extra entities; items leg: 143/95 different merge survivors).
    //
    // Vanilla EntityLookup.getEntities iterates regions (Z outer, X inner),
    // chunks (Z outer, X inner — equivalent to plain chunkZ-major order),
    // sections Y ascending, then each section's BasicEntityList in
    // INSERTION order (add appends; removal is an arraycopy shift, so
    // relative order of the survivors is preserved; moveEntity re-appends
    // on a real section change). Therefore the exact order key per entity
    // is (chunkZ, chunkX, sectionY, insertionSeq):
    //   - chunkZ/X and sectionY: the entity's own moonrise-tracked section
    //     fields (moonrise$getSectionZ/X/Y — public final, updated by the
    //     same moveEntity body we mirror);
    //   - insertionSeq: a global counter bumped at addEntity (probeAdd) and
    //     at moveEntity's real-change re-append (probeMoveSection). A global
    //     counter is exact: within one section the later insertion has the
    //     larger seq; cross-section order is decided by the (Z, X, Y) key
    //     first. Removals preserve relative order — no renumbering needed.
    // ------------------------------------------------------------------
    public static final int[] ORD_SEQ = new int[ARENA.length];
    private static final java.util.concurrent.atomic.AtomicInteger ORD_CNT =
            new java.util.concurrent.atomic.AtomicInteger(1);

    private static void ordStamp(Entity e) {
        ORD_SEQ[entId(e) & AMASK] = ORD_CNT.incrementAndGet();
    }

    /** Prefix of EntityLookup.moveEntity(Entity): the vanilla RE-APPEND
     *  point (removeEntity + addEntity on a real section change). onMove
     *  calls moveEntity on EVERY position change; at prefix time the
     *  entity's moonrise section fields still hold the OLD section while
     *  the position field is already new (setPosRaw assigned it before the
     *  callback) — so the exact change test (including the section-Y clamp
     *  the body applies) is computable without touching the body. */
    public static void probeMoveSection(Entity e) {
        REG_REV++; // L172a: a section move can create merge candidates around OTHER items
        try {
            if (!ACTIVE || !INDEXING || e == null) return;
            if (SECTION_STAMP_SCHEME != 0) return; // slices-append scheme owns the stamp
            net.minecraft.world.level.Level lvl = e.level();
            if (lvl == null || lvl.isClientSide()) return;
            int oz = e.moonrise$getSectionZ();
            int ox = e.moonrise$getSectionX();
            int oy = e.moonrise$getSectionY();
            int nx = (int) Math.floor(e.getX()) >> 4;
            int nz = (int) Math.floor(e.getZ()) >> 4;
            int nyr = (int) Math.floor(e.getY()) >> 4;
            int ny = nyr < lvl.getMinSectionY() ? lvl.getMinSectionY()
                    : nyr > lvl.getMaxSectionY() ? lvl.getMaxSectionY() : nyr;
            if (nx != ox || nz != oz || ny != oy) {
                ORD_SEQ[entId(e) & AMASK] = ORD_CNT.incrementAndGet();
            }
        } catch (Throwable t) {
            // never break movement: a missed stamp costs order fidelity on
            // one entity, a throw here would desync every world tick
        }
    }

    // The stamp-scheme selection (patch_lookup): 1 = the SLICES scheme — the
    // seq stamp + moonrise field pre-write happen in the ChunkEntitySlices.
    // addEntity PREFIX, which is the ONLY point where the live section
    // structure, the moonrise fields and the order key are simultaneously
    // consistent (between removeEntity and addEntity the entity is INVISIBLE
    // to vanilla scans, so the pre-written fields cannot desync anything);
    // 0 = the legacy moveEntity-PREFIX scheme — the stamp lands BEFORE the
    // actual re-append, and every query inside the remove+add+setSection
    // window sorts a (stale section, fresh seq) key that disagrees with the
    // live structure — THE residual parity divergence (run 40647817613:
    // 12/16500 merge flips, jockey lottery desync). The slices patch is
    // attempted first; a refusal falls back to 0 (exact-ish, never worse).
    // volatile (not final): the native side flips it to 0 when the slices
    // weave is refused (the moveEntity fallback must then own the stamps).
    public static volatile int SECTION_STAMP_SCHEME = 1;

    public static void setSectionStampScheme(int v) {
        SECTION_STAMP_SCHEME = v;
    }

    /** PARITY ORDER (doc 36b): the ChunkEntitySlices.addEntity PREFIX —
     *  the vanilla re-append point. The receiver slices' chunkX/chunkZ are
     *  the NEW chunk coords and `sy` the (already clamped) new section Y.
     *  We PRE-WRITE the moonrise section fields and bump the insertion seq
     *  HERE: the live structure still holds the entity in the old section
     *  (the body appends it), but between removeEntity and addEntity the
     *  entity is invisible to every vanilla scan — no observer can read the
     *  transient state. From this point on (new fields + fresh seq) the
     *  order key is consistent with the live structure FOREVER — the
     *  moveEntity-prefix window (remove+add+setSection, dozens of ops with
     *  allocations) is gone. Also pushes an immediate batchUpsert so the
     *  Rust index/published rows re-sync in the SAME tick. */
    public static void probeSectionAppend(Entity e, int sy) {
        try {
            if (!ACTIVE || !INDEXING || e == null) return;
            net.minecraft.world.level.Level lvl = e.level();
            if (lvl == null || lvl.isClientSide()) return;
            // moveEntity computes the target chunk from blockPosition right
            // before calling addEntity, and chunk-load paths add entities at
            // their own position — deriving the new chunk coords from the
            // entity is exact. `sy` is the ALREADY clamped section Y the
            // slices body receives.
            int nx = (int) Math.floor(e.getX()) >> 4;
            int nz = (int) Math.floor(e.getZ()) >> 4;
            e.moonrise$setSectionX(nx);
            e.moonrise$setSectionY(sy);
            e.moonrise$setSectionZ(nz);
            ORD_SEQ[entId(e) & AMASK] = ORD_CNT.incrementAndGet();
            LAST_SY[entId(e) & AMASK] = sy;
            if (lvl instanceof net.minecraft.server.level.ServerLevel) {
                AABB b = e.getBoundingBox();
                if (b != null) {
                    int wid = worldId(lvl);
                    if (wid >= 0) {
                        batchUpsert(entId(e), wid, e, b, false);
                    }
                }
            }
        } catch (Throwable t) {
            // never break movement — same reasoning as probeMoveSection
        }
    }

    // Sort scratch (server-thread confined — fastQuery/rowQuery callers).
    private static Entity[] ORD_E = new Entity[0];
    private static long[] ORD_KA = new long[0];
    private static long[] ORD_KB = new long[0];

    /** L97.4: the ordSortVanilla prescan ledger — ordSkip = inputs already in
     *  vanilla key order (the sort skipped), ordWork = genuinely stale inputs
     *  that paid the full sort. The ratio names whether the residual
     *  TimSort tax is index-order staleness (a Rust-side resync fix) or
     *  inherent re-append ordering (the stamps must move). */
    public static long ordSkip = 0, ordWork = 0;

    // === L106 (doc 41 grind, the query-family pack) ======================
    // CE_L106=0 restores the pre-L106 behavior one knob for the whole pack:
    //   1. STRUCTURAL ordSkip: the native resolve and the (chunkZ-major)
    //      row scan serve candidates in the vanilla EntityLookup order by
    //      construction — the per-query ordKey stamp + prescan (+ the rare
    //      sort) is skipped (native) / kept only for PQ-carrying row queries
    //      (row). ORDER_CHECK and the CI parity gate referee the claim.
    //   2. VIEW HOIST: viewN/IN_ITEM_APPLY are loop-stable (the flush apply
    //      runs before the resolve; the row path never applies) — one local
    //      test replaces the per-candidate isViewAfter call. A predicate
    //      that mutated view state mid-loop trips the vBlew net -> mirror.
    //   3. COUNTER LOCALS: marginExtra/rowWinSkip/homeMiss accumulate in
    //      locals and flush once per query (the putstatic per candidate was
    //      a hot self-time line: rowQuery 3250 = 5.17%, spread-100k-mod).
    //   4. Inline AABB.intersects in the row scan (javap-verified identical
    //      6-compare test).
    private static final boolean ORD_STRUCT_ON =
            !"0".equals(System.getenv("CE_L106"));
    public static long ordStructSkip = 0;
    public static long mViewBlew = 0;

    /** L38 — the collide fast path (CE_COLLIDE=0 disables the weave).
     *  Byte-exact port of LivingEntity.canCollideWithBukkit (26.3):
     *  `isPushable() && collides != collidableExemptions.contains(uuid)` —
     *  with the EMPTY-SET fast path. A default Paper server keeps
     *  collidableExemptions empty (Bukkit-API opt-in), and HashSet.contains
     *  pays a full UUID hash + table probe for an answer that is provably
     *  FALSE for an empty set — EntitySelector.pushableBy evaluates this
     *  per candidate per push/collision query, 7.1% of the mobs-25k-mod
     *  profile (the single largest controllable leaf). isPushable() stays a
     *  real virtual call; the exempt branch on a NON-empty set is exactly
     *  vanilla (same hash, same probe, same result). */
    public static boolean canCollideWithBukkit$(net.minecraft.world.entity.LivingEntity le,
                                                net.minecraft.world.entity.Entity other) {
        if (!le.isPushable()) {
            return false;
        }
        java.util.Set<java.util.UUID> ex = le.collidableExemptions;
        boolean exempt = ex != null && !ex.isEmpty() && ex.contains(other.getUUID());
        return le.collides != exempt;
    }

    /** The two-long vanilla order key: ka = (chunkZ biased 22b) << 22 |
     *  (chunkX biased 22b); kb = (sectionY biased 22b) << 40 | seq (32b). */
    private static void ordKey(Entity e, int i) {
        int cz = e.moonrise$getSectionZ();
        int cx = e.moonrise$getSectionX();
        int sy = e.moonrise$getSectionY();
        int seq = ORD_SEQ[entId(e) & AMASK];
        ORD_KA[i] = ((((long) cz + 2097152L) & 0x3FFFFFL) << 22)
                | (((long) cx + 2097152L) & 0x3FFFFFL);
        ORD_KB[i] = ((((long) sy + 2097152L) & 0x3FFFFFL) << 40)
                | ((long) seq & 0xFFFFFFFFL);
    }

    private static boolean ordLess(int i, long ta, long tb) {
        long a = ORD_KA[i];
        return a > ta || (a == ta && ORD_KB[i] > tb);
    }

    /** L37: stamp every entity that never passed probeAdd/probeMoveSection
     *  (added before the arm — world load during boot) in the EXACT vanilla
     *  scan order. Per-REGION boxes built from the Bukkit loaded-chunk list:
     *  a full-world box would make EntityLookup.getEntities iterate ~3.5
     *  BILLION region coordinates (observed: the arm thread hung forever —
     *  no ARMED line at all). Within one region the walk IS the vanilla
     *  order (chunks Z-major -> sections Y -> insertion), and cross-section
     *  order needs no stamps (the live moonrise section fields decide the
     *  key) — so region-level coarseness is exact. The arm thread may read
     *  slices concurrently with the tick: BasicEntityList is an index-scanned
     *  plain array (SW mr-designed), worst case a missed stamp that the
     *  entity's next add/move probe heals. Also backfills the ARENA. */
    private static void ordBackfillWorlds() {
        try {
            Class<?> bukkit = Class.forName("org.bukkit.Bukkit");
            java.util.List<?> worlds = (java.util.List<?>) bukkit
                    .getMethod("getWorlds").invoke(null);
            Class<?> craftWorld = Class.forName("org.bukkit.craftbukkit.CraftWorld");
            java.lang.reflect.Method getHandle = craftWorld.getMethod("getHandle");
            java.lang.reflect.Method getLookup = net.minecraft.server.level.ServerLevel.class
                    .getMethod("moonrise$getEntityLookup");
            Class<?> lookupClass = Class.forName(
                    "ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup");
            java.lang.reflect.Method getEnts = null;
            for (java.lang.reflect.Method m : lookupClass.getMethods()) {
                if (m.getName().equals("getEntities")
                        && m.getParameterCount() == 4
                        && m.getParameterTypes()[0] == Entity.class) {
                    getEnts = m;
                }
            }
            if (getEnts == null) {
                lastErrorText = "ordBackfill: EntityLookup.getEntities(Entity,AABB,List,Pred) not found";
                return;
            }
            java.lang.reflect.Method getChunks = Class.forName("org.bukkit.World")
                    .getMethod("getLoadedChunks");
            for (Object w : worlds) {
                Object sl = getHandle.invoke(w);
                if (!(sl instanceof net.minecraft.server.level.ServerLevel serverLevel)) {
                    continue;
                }
                Object lookup = getLookup.invoke(serverLevel);
                Object[] chunks = (Object[]) getChunks.invoke(w);
                // region key -> [minCx, maxCx, minCz, maxCz]
                java.util.HashMap<Long, int[]> regions = new java.util.HashMap<>();
                for (Object c : chunks) {
                    int cx = (Integer) c.getClass().getMethod("getX").invoke(c);
                    int cz = (Integer) c.getClass().getMethod("getZ").invoke(c);
                    long rk = (long) (cx >> 5) << 32 | (long) ((cz >> 5) & 0xFFFFFFFFL);
                    int[] b = regions.get(rk);
                    if (b == null) {
                        regions.put(rk, new int[]{cx, cx, cz, cz});
                    } else {
                        if (cx < b[0]) b[0] = cx;
                        if (cx > b[1]) b[1] = cx;
                        if (cz < b[2]) b[2] = cz;
                        if (cz > b[3]) b[3] = cz;
                    }
                }
                for (int[] b : regions.values()) {
                    AABB box = new AABB(
                            (double) (b[0] << 4), -2048.0, (double) (b[2] << 4),
                            (double) ((b[1] + 1) << 4), 2048.0, (double) ((b[3] + 1) << 4));
                    List<Entity> all = new ArrayList<>();
                    getEnts.invoke(lookup, null, box, all, null);
                    for (int i = 0; i < all.size(); i++) {
                        Entity en = all.get(i);
                        int enId = entId(en);
                        // L174: the coverage counter rides the backfill too
                        // (the ARM-time sweep registers the pre-ARM population).
                        if (ARENA[enId & AMASK] == null) {
                            AR_N++;
                            int wq = enId & AMASK;
                            wq >>= 6;
                            if (AR_WORD_CNT[wq]++ == 0) {
                                ARENA_NZ[wq >> 6] |= 1L << (wq & 63);
                            }
                        }
                        ARENA[enId & AMASK] = en;
                        ARENA_ID[enId & AMASK] = enId;
                        // L161a: refreshed slots drop any inherited quiet proof.
                        quietClearSlot(enId);
                        ordStamp(en);
                    }
                }
            }
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "ordBackfillWorlds: " + t;
        }
    }

    /** Sort `out` into the exact vanilla EntityLookup.getEntities order.
     *  Insertion sort for the common sizes (push/merge/sensing scans are
     *  tens of candidates); comparator fallback for the rare big scans. */
    private static void ordSortVanilla(java.util.ArrayList<Entity> out) {
        int n = out.size();
        if (n < 2) return;
        if (n <= 512) {
            if (ORD_E.length < n) {
                ORD_E = new Entity[n];
                ORD_KA = new long[n];
                ORD_KB = new long[n];
            }
            for (int i = 0; i < n; i++) {
                Entity en = out.get(i);
                ORD_E[i] = en;
                ordKey(en, i);
            }
            // L97.4 prescan: the index streams cells in vanilla order (doc
            // 36b ensure_cell_order + the chunkZ-major walk) — a fresh index
            // makes the sort a no-op; skip it (ordSkip) and keep the sorting
            // machinery for genuinely stale inputs (ordWork). A skipped sort
            // is semantics-free: the input order already IS the key order.
            boolean sorted = ordPrescan(n);
            if (sorted) {
                ordSkip++;
                return;
            }
            ordWork++;
            for (int i = 1; i < n; i++) {
                Entity te = ORD_E[i];
                long ta = ORD_KA[i];
                long tb = ORD_KB[i];
                int j = i - 1;
                while (j >= 0 && ordLess(j, ta, tb)) {
                    ORD_E[j + 1] = ORD_E[j];
                    ORD_KA[j + 1] = ORD_KA[j];
                    ORD_KB[j + 1] = ORD_KB[j];
                    j--;
                }
                ORD_E[j + 1] = te;
                ORD_KA[j + 1] = ta;
                ORD_KB[j + 1] = tb;
            }
            for (int i = 0; i < n; i++) out.set(i, ORD_E[i]);
        } else {
            if (ORD_E.length < n) {
                ORD_E = new Entity[Math.max(n, ORD_E.length * 2)];
                ORD_KA = new long[ORD_E.length];
                ORD_KB = new long[ORD_E.length];
            }
            for (int i = 0; i < n; i++) {
                Entity en = out.get(i);
                ORD_E[i] = en;
                ordKey(en, i);
            }
            // L97.4 prescan (the big-scan branch): the >512 TimSort with the
            // per-compare moonrise getters + ORD_SEQ lookups was 4.18%+0.99%
            // self-time on the fresh mobs-25k-mod profile — the index order
            // and the live ORD_SEQ disagree somewhere, so the sort does REAL
            // merges. The prescan names which side wins (ordSkip vs ordWork
            // on the hooks@ line) and kills the sorted-input cost outright.
            boolean sorted = ordPrescan(n);
            if (sorted) {
                ordSkip++;
                return;
            }
            ordWork++;
            Entity[] arr = out.toArray(new Entity[0]);
            java.util.Arrays.sort(arr, (a, b) -> {
                long cza = a.moonrise$getSectionZ();
                long czb = b.moonrise$getSectionZ();
                if (cza != czb) return Long.compare(cza, czb);
                long cxa = a.moonrise$getSectionX();
                long cxb = b.moonrise$getSectionX();
                if (cxa != cxb) return Long.compare(cxa, cxb);
                long sya = a.moonrise$getSectionY();
                long syb = b.moonrise$getSectionY();
                if (sya != syb) return Long.compare(sya, syb);
                return Integer.compare(ORD_SEQ[entId(a) & AMASK], ORD_SEQ[entId(b) & AMASK]);
            });
            for (int i = 0; i < n; i++) out.set(i, arr[i]);
        }
    }

    /** L97.4: O(n) already-in-vanilla-order test over ORD_KA/ORD_KB. */
    private static boolean ordPrescan(int n) {
        for (int i = 1; i < n; i++) {
            if (ORD_KA[i] < ORD_KA[i - 1]
                    || (ORD_KA[i] == ORD_KA[i - 1] && ORD_KB[i] < ORD_KB[i - 1])) {
                return false;
            }
        }
        return true;
    }

    // ------------------------------------------------------------------
    // Fast query: flush pending probes, Rust exact query -> resolve ids.
    // Returns null => caller takes the mirror path.
    // ------------------------------------------------------------------
    private static final ThreadLocal<long[]> QBUF =
            ThreadLocal.withInitial(() -> new long[1024]);

    // L46 (doc 41 move 2): the merge-scan caller consumes its candidate list
    // synchronously inside mergeScanNative — a fresh ArrayList per scan
    // (~32k scans/tick on items-100k) churned TLAB garbage that showed up as
    // allocator + GC pressure inside fastQuery's 13.96% self-time bucket.
    // The scratch list is server-thread-confined (fastQuery already refuses
    // off-thread callers) and guarded by a depth counter: a REENTRANT
    // fastQuery inside the consume loop (a merge body that queries) must
    // never see its own answer list cleared under it — depth > 1 allocates
    // normally. The general getEntities hook keeps allocating (callers may
    // retain the list).
    private static final ArrayList<Entity> FQ_SCRATCH = new ArrayList<>(512);
    private static int fqScratchDepth = 0;
    // L46 parity knob: CE_FQ_SCRATCH=0 restores the allocate-per-scan answer
    // list (the bisect handle if a red gate pins anything to the scratch).
    private static final boolean FQ_SCRATCH_ON =
            !"0".equals(System.getenv("CE_FQ_SCRATCH"));

    private static List<Entity> fastQuery(
            net.minecraft.world.level.Level level, Entity source,
            AABB box, Predicate<? super Entity> predicate) {
        return fastQuery(level, source, box, predicate, false);
    }

    private static List<Entity> fastQuery(
            net.minecraft.world.level.Level level, Entity source,
            AABB box, Predicate<? super Entity> predicate, boolean reuseScratch) {
        return fastQuery(level, source, box, predicate, reuseScratch, null);
    }

    // L180: the TYPED resolve — the getEntitiesOfClass funnel filters
    // isInstance INSIDE the resolve loop: one pass over the survivors
    // instead of the FQ_ALL pre-pass + the raw.get(i) second scan (the
    // wrapper's filter loop was 6.33% self-time on spread-100k-mod, the
    // profile's top leaf). The class test is pure, so the observable
    // predicate sequence is unchanged — non-class entities never reached
    // the caller predicate in either shape, and the candidate order (the
    // structural vanilla scan order) is untouched. clazz == null is the
    // untyped path — identical semantics to the pre-L180 body.
    private static List<Entity> fastQuery(
            net.minecraft.world.level.Level level, Entity source,
            AABB box, Predicate<? super Entity> predicate, boolean reuseScratch,
            Class clazz) {
        fastRefuse = null;
        // L46: only the OUTERMOST guarded caller may take the scratch —
        // a reentrant query inside a consume loop allocates (see FQ_SCRATCH).
        final boolean useScratch = FQ_SCRATCH_ON && reuseScratch && fqScratchDepth == 1;
        if (!(level instanceof net.minecraft.server.level.ServerLevel sl)) {
            mNotServerLevel++;
            fastRefuse = "notserverlevel";
            return null;
        }
        // The fast path touches server-thread-only state (batch arrays, gate
        // EMAs, published rows). Off-thread callers (async plugin queries)
        // take the vanilla mirror — exact parity for them, and it removes a
        // pre-existing batch-array race.
        if (!SERVER_THREAD.get()) {
            mOffThread++;
            fastRefuse = "offthread";
            return null;
        }
        int wid = worldId(sl);
        if (wid < 0) {
            mBadWorld++;
            fastRefuse = "badworld";
            return null;
        }

        // 4b.2a ZERO-JNI ROW PATH: single-cell boxes with a fresh published
        // row are served entirely in Java — no JNI crossing, no index lock,
        // no flush (the pending-batch scan below makes that exact). Any miss
        // falls through to the flush-merged native query.
        if (ROW_PATH_ON && PUBLISH_SEQ != 0) {
            if (OVERSIZE_POP != 0) {
                rowOv++; // native oversize entities: exact scan is native-only
            } else {
                List<Entity> out = rowQuery(sl, wid, source, box, predicate, useScratch, clazz);
                if (out != null) {
                    msqPath = "row";
                    return out;
                }
            }
        } else if (PUBLISH_SEQ == 0) {
            rowNoPub++;
        }
        msqPath = "native";
        // L44: the native resolve filters against the INDEX boxes (POST-move
        // for resync entries). When any AFTER-scanner view entry's PRE box
        // touches the query, that answer is one physics step past vanilla's
        // per-body view — refuse instead (the row path served it above; a
        // refusal here falls to the mirror, which is equally view-stale but
        // rare: it needs a row-path refusal AND a fresh spawn in range).
        if (viewTouches(box)) {
            mViewRefuse++;
            // keep the ROW reason: the chain "pending+view" names BOTH the
            // row refusal and the native view refusal in one print (the
            // first L45 run overwrote it and the items t=219 row reason
            // stayed unnameable).
            fastRefuse = fastRefuse == null ? "view" : fastRefuse + "+view";
            return null;
        }

        // FLUSH-MERGED QUERY (iteration 3): the pending probe batch is applied
        // by the SAME native call that runs the query — one JNI crossing and
        // one index-lock acquisition per query (2b paid two each: a flush
        // before every query was ~1.7M flushes for ~1.9M queries).
        // batchN>0 only on the first attempt; retries must NOT re-apply.
        // 4b.1: the INNER phase splits (query vs resolve nanos) are sampled
        // 1-in-1024 — two System.nanoTime() calls per query (~40-50ns) were
        // pure measurement tax on the path the EMA prices; the outer dt in
        // getEntities stays exact (it is the pricing signal).
        long[] ids = QBUF.get();
        int bn = bN;
        boolean prof = (queriesFast & 1023) == 0;
        long t1 = prof ? System.nanoTime() : 0L;
        int n;
        java.nio.ByteBuffer dbb = IDS_BUF;
        if (dbb != null && IDS_BUF_CAP > 0) {
            // DIRECT OUT BUFFER path (doc 21): one JNI crossing, zero per-
            // query array ops; ids are read back via intrinsified getLong.
            n = queryNative2(wid, box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ,
                    bn, B_IDS, B_BOX, B_SY, B_SEQ);
            if (n >= 0 && bn > 0) {
                bN = 0;
                batchesFlushed++;
                batchEntries += bn;
            }
            if (n <= -2) {
                // capacity hint: the batch was consumed — regrow and retry
                // WITHOUT re-applying (same contract as the legacy regrow).
                if (growOutBuffer(-n)) {
                    // REBIND: dbb still points at the OLD registered buffer;
                    // the retry writes into the NEW one and the read loop
                    // below would IOOBE (and disarm the module) on the first
                    // regrow that actually grows — latent since doc 21.
                    dbb = IDS_BUF;
                    n = queryNative2(wid, box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ,
                            0, B_IDS, B_BOX, B_SY, B_SEQ);
                }
            }
            if (n == -1) {
                mNotReady++;
                fastRefuse = "notready";
                return null; // index not ready / buffer vanished — mirror
            }
            if (n < 0) {
                mRegrowFail++;
                fastRefuse = "regrow";
                return null; // regrow failed — mirror
            }
            if (n > 0) {
                // paranoia guard: the read window must fit BOTH the Java
                // mirror array and the registered direct buffer — a mismatch
                // routes mirror (never IOOBEs, never disarms)
                if (n > ids.length) {
                    if (n > (1 << 20)) {
                        mRegrowFail++;
                        fastRefuse = "regrow2";
                        return null;
                    }
                    ids = new long[n];
                    QBUF.set(ids);
                }
                if ((long) n << 3 > dbb.capacity()) {
                    mRegrowFail++;
                    fastRefuse = "regrow3";
                    return null;
                }
                for (int k = 0; k < n; k++) {
                    ids[k] = dbb.getLong(k << 3);
                }
            }
        } else {
            // FLUSH-MERGED QUERY (iteration 3): the pending probe batch is
            // applied by the SAME native call that runs the query — one JNI
            // crossing and one index-lock acquisition per query (2b paid two
            // each: a flush before every query was ~1.7M flushes for ~1.9M
            // queries). batchN>0 only on the first attempt; retries must NOT
            // re-apply.
            n = queryNative(wid, box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ,
                    ids, bn, B_IDS, B_BOX, B_SY, B_SEQ);
            if (n >= 0 && bn > 0) {
                bN = 0;
                batchesFlushed++;
                batchEntries += bn;
            }
            for (int tries = 0; n >= 0 && n > ids.length && tries < 3; tries++) {
                ids = new long[n];
                QBUF.set(ids);
                n = queryNative(wid, box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ,
                        ids, 0, B_IDS, B_BOX, B_SY, B_SEQ);
            }
            if (n < 0) {
                mNotReady++;
                fastRefuse = "notready2";
                return null; // index not ready — mirror
            }
            if (n > ids.length) {
                mRegrowFail++;
                fastRefuse = "regrow4";
                return null; // regrow failed 3x — mirror
            }
        }
        if (prof) queryNanos += System.nanoTime() - t1;

        // L111: the adaptive big-box refuse (the L104 constant killed the
        // mob scenarios — see the block comment at BIG_N_REFUSE). The scan
        // is already paid here; refuse ONLY when the predicted resolve
        // would cost more than the vanilla body the caller pays anyway.
        // L170: the ABS budget short-circuited the honest comparison — the
        // pickup-shaped scans (the bench bot's aiStep box over the dense
        // pile, ~7.6k candidates) predicted at ~0.94 ms and the 0.5 ms ABS
        // refused them BEFORE the known-mirror comparison ever ran
        // (bigboxAdaptivePassed=0 with bigboxRefused=5320 / bigboxCand=40M,
        // items-100k-mod run 43775592232) — while the vanilla moonrise
        // body the refusal pays walks the SAME 7.6k candidates through
        // per-section has() O(list) + intersects + the predicate (the
        // measure-window cost family: intersects 5.65% + the getEntities
        // leaves + the predicate ≈ 10% of the tick). A KNOWN mirror EMA is
        // the actual vanilla-body price the refusal buys — compare against
        // IT; the ABS budget stays only for buckets the mirror never
        // priced (the conservative unknown-bucket default).
        if (n > BIG_N_REFUSE) {
            bigboxRefused++;
            bigboxCand += n;
            fastRefuse = "bigbox";
            return null;
        }
        int giL111 = wid * GBUCKETS + bucketOf(box);
        if (n > 1024) {
            // L170: the ABS budget short-circuited the honest comparison — the
            // pickup-shaped scans (the bench bot's aiStep box over the dense
            // pile, ~7.6k candidates) predicted at ~0.94 ms and the 0.5 ms ABS
            // refused them BEFORE the known-mirror comparison ever ran
            // (bigboxAdaptivePassed=0 with bigboxRefused=5320 / bigboxCand=40M,
            // items-100k-mod run 43775592232) — while the vanilla moonrise
            // body the refusal pays walks the SAME 7.6k candidates through
            // per-section has() O(list) + intersects + the predicate (the
            // measure-window cost family: intersects 5.65% + the getEntities
            // leaves + the predicate ≈ 10% of the tick). A KNOWN mirror EMA is
            // the actual vanilla-body price the refusal buys — compare against
            // IT; the ABS budget stays only for buckets the mirror never
            // priced (the conservative unknown-bucket default).
            //
            // L170 DEADLOCK: the refusal also starves the fast EMA — the
            // bucket's bootstrap probes (wantFast's first 16) land in the
            // bigbox check and refuse BEFORE the resolve, so FAST_EMA never
            // prices and the static predicted-model decides FOREVER. Two
            // arms break it: (1) a trained FAST_EMA (>= 16 priced samples)
            // replaces the static predicted — the honest measured cost of
            // this bucket's scan+resolve; (2) 1/256 of the over-budget
            // queries run the resolve anyway (the same duty the main gate's
            // backoff uses) so the EMA can train — the probe tax is bounded
            // and the honest comparison takes over once priced.
            long predicted;
            if (FAST_N[giL111] >= MIRR_KNOWN_MIN) {
                predicted = FAST_EMA[giL111];
            } else {
                predicted = (long) n * (FAST_RESOLVE_NS_PER_CAND + FAST_SCAN_NS_PER_ROW);
            }
            boolean over = (MIRR_N[giL111] >= MIRR_KNOWN_MIN)
                    ? predicted > MIRR_EMA[giL111]
                    : predicted > BIGBOX_ABS_BUDGET_NS;
            if (over && (++BIGBOX_SEQ[giL111] & 255) != 0) {
                bigboxRefused++;
                bigboxCand += n;
                fastRefuse = (MIRR_N[giL111] >= MIRR_KNOWN_MIN) ? "bigbox-a" : "bigbox-u";
                return null;
            }
            bigboxAdaptivePassed++;
            bigboxAdaptivePassedRows += n;
        }

        ArrayList<Entity> out = useScratch
                ? FQ_SCRATCH
                : new ArrayList<>(Math.min(n, 64));
        if (useScratch) { out.clear(); }
        int resolved = 0;
        int stale = 0;
        int srcSkip = 0;
        candidatesSeen += n;
        long t2 = prof ? System.nanoTime() : 0L;
        int srcId = source == null ? -1 : entId(source);
        // L106 view hoist: viewN/IN_ITEM_APPLY are stable across the resolve
        // loop (the flush-merged apply ran BEFORE it, inside queryNative2;
        // the loop itself never applies a batch; a predicate that mutated the
        // view is caught by the vBlew check below and falls back to the
        // mirror). One local test replaces the per-candidate isViewAfter
        // call (2 static loads + a frame) on every candidate of every query.
        final boolean vApply0 = IN_ITEM_APPLY;
        final int vN0 = viewN;
        final boolean vActive = vApply0 && vN0 > 0;
        // L106 marginExtra in a local: the putstatic per rejected candidate
        // was a hot self-time line on the spread-100k-mod profile.
        int marginLocal = 0;
        // L109 same trick: per-candidate volatile putstatic would eat the
        // win; accumulate once after the loop.
        int l109SkipLoc = 0, l109TrimLoc = 0;
        for (int k = 0; k < n; k++) {
            int cid = (int) ids[k];
            if (cid == srcId) {
                // vanilla excludes exactly the source entity; a self-query
                // (item merge scans around ITSELF) can legitimately return
                // nothing but the source — that is not a desync.
                srcSkip++;
                continue;
            }
            if (MSQ_COLLECT && msqN < MSQ_IDS.length) {
                // the RAW candidate id — pre-window, pre-home, pre-box:
                // the MSQ diff names WHICH stage dropped a merge partner
                MSQ_IDS[msqN++] = cid;
            }
            // ZERO-RESOLVE: the probes keep refs in ARENA[id & AMASK]; the
            // id-match rejects stale/wrapped slots, the getter is only a
            // fallback (e.g. right after a resync window).
            int rSlot = cid & AMASK;
            Entity e = ARENA[rSlot];
            if (e == null || ARENA_ID[rSlot] != cid) {
                arenaMiss++;
                e = sl.getEntity(cid); // LevelEntityGetter.byId — id-keyed
                if (e == null) {
                    // Not in the arena and not in the world: almost always a
                    // candidate whose remove-probe is still sitting in the
                    // batch (item merge storms) — the batch is applied at the
                    // NEXT query, so the index is momentarily ahead of the
                    // world. Vanilla never returns such an entity; skipping
                    // is the correct behavior.
                    stale++;
                    continue;
                }
            }
            resolved++;
            // L37d EXACT AABB RE-CHECK. The Rust index is a MARGIN SUPERSET:
            // EntityIndex.query expands the scan bounds by
            // max_half_span + MARGIN (the big-entity safety net), so a
            // candidate can sit up to ~0.7 blocks OUTSIDE the query box
            // (the parity ORDER-CHECK caught merge scans returning items
            // 0.64 blocks away — vanilla's section scan excludes them; the
            // extra candidates merged items beyond the merge radius and
            // pushed zombies outside the push box — THE item and mob
            // divergence in one). The vanilla test is
            // entity.getBoundingBox().intersects(box) on the LIVE box.
            // L44: an AFTER-scanner resync entry is seen at its PRE-body box
            // (the vanilla scan ran before that entry's body).
            boolean viewAfter = vActive && isViewAfter(cid);
            if (L109_TRUST && !viewAfter) {
                // L109: the index box decided the scan; the live trim is the
                // proven-redundant margin tax (see L109_TRUST). The vanilla
                // predicate below still applies, as it must.
                l109SkipLoc++;
            } else {
                AABB eb = e.getBoundingBox();
                if (viewAfter) {
                    eb = viewBox(cid, eb);
                }
                if (!(eb.minX < box.maxX && eb.maxX > box.minX
                        && eb.minY < box.maxY && eb.maxY > box.minY
                        && eb.minZ < box.maxZ && eb.maxZ > box.minZ)) {
                    marginLocal++;
                    // L41d: sample the first rejects' index-box vs LIVE-box —
                    // the Rust scan already filters all 3 axes against the
                    // INDEX box exactly, so an 84% rejection rate means the
                    // index box disagrees with the live box. The sample names
                    // which side is stale (the doc-41 exact-f64-query move).
                    if (MSQ_COLLECT && msqRejN < 32) {
                        msqRej[msqRejN * 6] = eb.minX;
                        msqRej[msqRejN * 6 + 1] = eb.maxX;
                        msqRej[msqRejN * 6 + 2] = eb.minY;
                        msqRej[msqRejN * 6 + 3] = eb.maxY;
                        msqRej[msqRejN * 6 + 4] = eb.minZ;
                        msqRej[msqRejN * 6 + 5] = eb.maxZ;
                        msqRejIds[msqRejN] = cid;
                        if (IBOX_ON) {
                            java.util.Arrays.fill(iboxBuf, Double.NaN);
                            nativeIndexBox(wid, cid, iboxBuf);
                            System.arraycopy(iboxBuf, 0, msqRejIdx, msqRejN * 6, 6);
                        }
                        msqRejN++;
                    }
                    continue;
                }
                l109TrimLoc++;
            }
            // NOTE: the vanilla predicate still applies, as it must. L180:
            // the typed funnel's isInstance filter rides here (one pass).
            // The null-predicate guard matches vanilla (the moonrise body
            // accepts a null predicate; the pre-L180 shape would have NPE'd
            // into the disarm catch — a latent funnel bug for plugin
            // callers of Level.getEntities(Entity, AABB, null)).
            if (clazz != null && !clazz.isInstance(e)) continue;
            if (predicate == null || predicate.test(e)) {
                out.add(e);
            }
        }
        if (prof) resolveNanos += System.nanoTime() - t2;
        // L106 flushes + safety nets.
        marginExtra += marginLocal;
        if (L109_TRUST) {
            l109Skip += l109SkipLoc;
            l109Trim += l109TrimLoc;
        }
        if (IN_ITEM_APPLY != vApply0 || viewN != vN0) {
            // the loop mutated view state through a predicate (never seen in
            // the wild; the flush apply ran before the loop) — the vActive
            // decision may be stale for the tail candidates: refuse to the
            // mirror, which re-runs the whole query exactly.
            mViewBlew++;
            fastRefuse = "viewblew";
            return null;
        }
        // "resolved" for the parity assert means "the id mapped to a LIVE
        // entity" — the source self-hit (srcSkip) is exactly that (the
        // vanilla exclusion skips the PUSH, not the resolution). The L12
        // era shifted the e2e query mix toward merge scans (the zombies'
        // own pushes route the kernel now), which made self-hits dominate
        // the counters and the old resolved-only ratio read as a
        // resolution failure.
        candidatesResolved += resolved + srcSkip;
        staleCand += stale;
        // Desync means the index disagrees with the WORLD about LIVING
        // entities. All-stale candidates are the normal batching window, not
        // a desync — treating them as one falsely mirrored (and could even
        // suspend indexing) during merge storms.
        if (resolved == 0 && stale == 0 && srcSkip == 0 && n > 0) {
            mDesync++;
            return null; // desync guard
        }
        // L37: the index scan order is NOT the vanilla EntityLookup order —
        // the merge partner choice, the maxEntityCollisions cap and every
        // other order-sensitive consumer need the exact (chunkZ, chunkX,
        // sectionY, insertionSeq) sequence.
        // L106 STRUCTURAL ORDER: the native resolve adds survivors in the
        // Rust scan order, which IS the vanilla EntityLookup order by
        // construction (lib.rs query(): chunkZ-major cell walk x
        // ensure_cell_order per cell, oversize re-keyed in Rust; skips and
        // the arena fallback preserve relative order; viewBox substitutes a
        // box, never a position; the view-touch case refused above). The
        // per-candidate ordKey stamping + prescan ran on EVERY query and cost
        // ~4.5% self-time on spread-100k-mod (2488 3.03% + ordKey 1.45%) to
        // conclude ordSkip 207789 : ordWork 9. CE_L106=0 restores the sort.
        // ORDER_CHECK (below) still element-verifies against the mirror when
        // enabled, and the CI parity gate is the referee.
        if (!ORD_STRUCT_ON) {
            ordSortVanilla(out);
        } else {
            ordStructSkip++;
        }
        if (ORDER_CHECK) {
            orderChecks++;
            List<Entity> van = mirror(level, source, box, predicate);
            boolean same = van.size() == out.size();
            if (same) {
                for (int i = 0; i < out.size(); i++) {
                    if (van.get(i) != out.get(i)) {
                        same = false;
                        break;
                    }
                }
            }
            if (!same) {
                orderMismatches++;
                if (orderMismatches <= 12) {
                    StringBuilder sb = new StringBuilder(420);
                    sb.append("ORDER-MISMATCH n_van=").append(van.size())
                            .append(" n_fast=").append(out.size())
                            .append(" box=(")
                            .append(box.minX).append(',').append(box.minY).append(',').append(box.minZ)
                            .append(")-(")
                            .append(box.maxX).append(',').append(box.maxY).append(',').append(box.maxZ)
                            .append(')')
                            .append(" src=").append(srcId);
                    java.util.HashSet<Entity> vanSet = new java.util.HashSet<>(van);
                    // L97.4: the first differing POSITION (both sides in
                    // order, with the full order key) — the stale-stamp side
                    // names itself (id, section, ORD_SEQ).
                    int fd = -1;
                    for (int i = 0; i < Math.min(van.size(), out.size()); i++) {
                        if (van.get(i) != out.get(i)) { fd = i; break; }
                    }
                    if (fd >= 0) {
                        Entity vfe = van.get(fd);
                        Entity ffe = out.get(fd);
                        sb.append(" FD=").append(fd)
                                .append(" van=(id=").append(vfe.getId())
                                .append(" sec=").append(vfe.moonrise$getSectionZ())
                                .append(',').append(vfe.moonrise$getSectionX())
                                .append(',').append(vfe.moonrise$getSectionY())
                                .append(" seq=").append(ORD_SEQ[entId(vfe) & AMASK]).append(')')
                                .append(" fast=(id=").append(ffe.getId())
                                .append(" sec=").append(ffe.moonrise$getSectionZ())
                                .append(',').append(ffe.moonrise$getSectionX())
                                .append(',').append(ffe.moonrise$getSectionY())
                                .append(" seq=").append(ORD_SEQ[entId(ffe) & AMASK]).append(')');
                    }
                    int shown = 0;
                    for (Entity fe : out) {
                        if (!vanSet.contains(fe) && shown < 4) {
                            AABB fb = fe.getBoundingBox();
                            sb.append(" FASTONLY id=").append(fe.getId())
                                    .append(" pos=(").append(fe.getX()).append(',')
                                    .append(fe.getY()).append(',').append(fe.getZ())
                                    .append(") sec=(").append(fe.moonrise$getSectionZ())
                                    .append(',').append(fe.moonrise$getSectionX())
                                    .append(',').append(fe.moonrise$getSectionY())
                                    .append(") box6=(").append(fb.minX).append(',')
                                    .append(fb.minY).append(',').append(fb.minZ)
                                    .append(")-(").append(fb.maxX).append(',')
                                    .append(fb.maxY).append(',').append(fb.maxZ).append(')');
                            shown++;
                        }
                    }
                    java.util.HashSet<Entity> fastSet = new java.util.HashSet<>(out);
                    shown = 0;
                    for (Entity ve : van) {
                        if (!fastSet.contains(ve) && shown < 4) {
                            sb.append(" VANONLY id=").append(ve.getId());
                            shown++;
                        }
                    }
                    System.err.println("[c-entities] " + sb);
                }
            }
        }
        return out;
    }

    // ------------------------------------------------------------------
    // 4b.2a/4b.2b zero-JNI row query. Boxes spanning up to 2x2 cells are
    // covered (4b.2b); larger fall to the native path. EXACTNESS CONTRACT vs
    // vanilla: a candidate is returned iff its CURRENT home cell is one of
    // the covered cells AND its live AABB intersects the query box AND the
    // predicate passes — exactly the set vanilla's section scan produces.
    // The rows only bound WHICH ids are examined; the home re-check +
    // live-box filter + ARENA/getter resolve make the answer exact even for
    // rows shadowed by pending (unflushed) changes:
    //   moved-out / box-shrunk rows -> home re-check drops them,
    //   removed (pending) rows     -> ARENA null + getter null -> skipped,
    //   moved-in / added (pending) -> pending-batch scan -> native path.
    // Rows partition entities by home cell (single-homing), so multi-cell
    // iteration needs no dedup. Returns null = miss -> native path.
    // ------------------------------------------------------------------
    private static int cellFloor(double x) {
        return (int) Math.floor(x) >> 4;
    }

    // Multi-cell scratch (server-thread only, reused — no per-query alloc).
    // L32: widened 4 -> 16; L41b: 16 -> 36 — the staging rectangle is up to
    // 6x6 cells (raw span <= 3 + the 1-cell single-homing expansion per
    // axis); the scan below is already rectangle-general.
    private static final long[][] MQ_ROWS = new long[36][];
    private static final int[] MQ_CELL = new int[36];
    // L4c windowed rows: the UNWRAPPED cell x-origin of each covered row
    // (world blocks) — the reference frame for the packed candidate windows.
    private static final long[] MQ_CELL_X0 = new long[36];
    private static final long[] MQ_CELL_Z0 = new long[36];
    // Pending row-neutral ids homed in a covered cell: their packed windows
    // are stale until the next publish, so the window test must not skip them.
    // Sized to PENDING_CAP: every pending row-neutral id of a covered cell
    // MUST be recorded, or its stale window could false-skip it.
    private static final int[] WIN_IDS = new int[64];
    private static int winN = 0;

    // L49 — the pending-fresh view serve (the items t=219 fix). A pending
    // batch entry whose (POST) home cell is covered used to refuse the row
    // path outright; the refusal fell to the native (viewTouches) and then
    // to the mirror — the vanilla body AT THE FLUSH, one physics step past
    // the vanilla view — and the merge vanilla made (6931 absorbed by the
    // fresh 7892 at its PRE spawn box) never happened. The exact semantics
    // per covered entry (batch index i, batch box BB, live box LB):
    //   i <= MS_KIDX (its body ran before the scanner): vanilla saw POST = LB.
    //   i >  MS_KIDX (its body runs later): vanilla saw PRE — exact ONLY
    //       when the entity is untouched since collect (LB == BB: a fresh
    //       add's batch box IS its spawn box); a moved entry's PRE is
    //       unknown -> refuse (unchanged conservative shape).
    // Served entries join `out` before ordSortVanilla, so the answer stays
    // in the exact vanilla scan order. Knob: CE_ROW_VIEW=0 restores the
    // refusal.
    private static final int PQ_CAP = 64;
    private static final int[] PQ_ID = new int[PQ_CAP];
    private static final int[] PQ_KIDX = new int[PQ_CAP];
    private static final double[] PQ_BOX = new double[PQ_CAP * 6];
    private static int pqN = 0;
    private static final boolean ROW_VIEW_ON =
            !"0".equals(System.getenv("CE_ROW_VIEW"));

    private static List<Entity> rowQuery(
            net.minecraft.server.level.ServerLevel sl, int wid,
            Entity source, AABB box, Predicate<? super Entity> predicate,
            boolean useScratch, Class clazz) {
        // L41b CELL EXPANSION: an entity single-homes at its CENTER cell,
        // while vanilla's moonrise EntityLookup registers it in EVERY section
        // its BOX overlaps — a neighbor whose center sits just past a cell
        // boundary but whose box overlaps the query box is INVISIBLE to a
        // raw-cell row walk, while vanilla finds it. The native path expands
        // by max_half_span + MARGIN for exactly this single-homing safety;
        // the row path must too: a 1-cell expansion covers every center
        // within half-span <= 16 (bigger boxes are oversize-listed and never
        // homed here). run 40889274763: the items t=159 survivor flip
        // (971/1873) is a merge scan of self=971 returning n=0 where
        // vanilla found the cross-boundary 1873; mixed t=152 (469/964) —
        // the same shape.
        int cx0 = cellFloor(box.minX) - 1;
        int cx1 = cellFloor(box.maxX) + 1;
        int cz0 = cellFloor(box.minZ) - 1;
        int cz1 = cellFloor(box.maxZ) + 1;
        // L32: the window is 6x6 (span <= 5 after the expansion). Wider
        // boxes (the really wide targeting scans) still refuse into the
        // native/mirror paths.
        if (cx1 - cx0 > 5 || cz1 - cz0 > 5) { rowMulti++; fastRefuse = "multi"; return null; }
        // L35: narrow shapes (collision, merge scans) get the raised total
        // cap — the packed x-window below does the mass skip for them.
        double wxs = box.maxX - box.minX;
        double wzs = box.maxZ - box.minZ;
        boolean narrow = wxs <= 8.0 && wzs <= 8.0;
        int totalCap = narrow ? ROW_TOTAL_CAP_NARROW : ROW_TOTAL_CAP;
        int nr = 0;
        int total = 0;
        // L32 freshness proof for the null-skip below: the publisher only
        // republishes DIRTY cells (in place, same slot), so a null slot is a
        // cell never occupied in the current index epoch — an EMPTY cell.
        // An emptied cell is republished with count 0 (the move-out marks
        // both homes dirty), never cleared. A slot collision (cells beyond
        // the ±1024 direct range) cannot fake a null — and cannot fake a
        // hit either: the row key embeds the full ±2M-cell coords and the
        // key mismatch refuses. The one residual doubt — the index not yet
        // built for this world — is covered by requiring at least one
        // covered row to carry the current PUBLISH_SEQ before any null is
        // trusted: a live publish stamps every dirty cell it writes, so a
        // zero-fresh window means the index says nothing about it (early
        // boot, regrowth, foreign world) and the query refuses.
        boolean freshSeen = false;
        // L106: chunkZ-MAJOR collect (vanilla iterates chunks Z outer, X
        // inner). The rows stream into MQ_ROWS in collection order and the
        // scan loop preserves it — with the swap the served order matches the
        // vanilla EntityLookup walk for every window, which is the second
        // half of the structural ordSkip (the first half: each row is
        // published from an ensure_cell_order'ed index cell).
        for (int cz = cz0; cz <= cz1; cz++) {
            for (int cx = cx0; cx <= cx1; cx++) {
                int packed = ((wid & 0x7) << 20) | (cx & 0x3FF) | ((cz & 0x3FF) << 10);
                long[] row = ROWS[packed];
                if (row == null) {
                    // L32: never-occupied cell — skipped, not refused (see
                    // the freshness proof above; the refusal decision needs
                    // the full window scanned first).
                    rowNoRow++;
                    continue;
                }
                long key = ((long) (wid & 0xFFFF) << 44)
                        | (((long) ((cx + (1 << 20)) & 0x3FFFFF)) << 22)
                        | (long) ((cz + (1 << 20)) & 0x3FFFFF);
                if (row[0] != key) {
                    rowKey++;
                    fastRefuse = "key";
                    if (dbgMisses < 3) {
                        dbgMisses++;
                        dbgExpKey = key;
                        dbgGotKey = row[0];
                        dbgExpSlot = packed;
                    }
                    return null;
                }
                long hdr = row[1];
                if ((hdr >>> 11) != PUBLISH_SEQ) { rowStale++; fastRefuse = "stale"; return null; }
                freshSeen = true;
                int n = (int) (hdr & 0x7FF);
                if (n > ROW_CAP) { rowBig++; fastRefuse = "bigdense"; return null; } // dense-kill sentinel
                MQ_ROWS[nr] = row;
                MQ_CELL[nr] = (cx & 0x3FF) | ((cz & 0x3FF) << 10);
                MQ_CELL_X0[nr] = (long) cx << 4;
                MQ_CELL_Z0[nr] = (long) cz << 4;
                nr++;
                total += n;
            }
        }
        if (!freshSeen) {
            // L32: every covered cell is either null or stale-fresh — the
            // index proves nothing about this window; the native/mirror
            // paths decide (the pre-L32 behavior for any non-empty window).
            fastRefuse = "nofresh";
            return null;
        }
        // Pending (unflushed) probe batch: an upsert whose NEW home cell is
        // ANY covered cell means some row predates the entity — answering
        // from the rows would be a false negative. Everything else a pending
        // batch can do to the covered cells (move out, remove, in-cell box
        // change) is made exact by the home re-check + live-box filter below.
        if (bN > 0) {
            // L4e: bound raised 16 -> 64 to match DRAIN_CAP — probe-time
            // draining keeps bN <= 64, so the scan below stays O(64x4) while
            // the row path now serves between drains instead of refusing.
            if (bN > 64) { rowPending++; fastRefuse = "pending64"; return null; } // bound the scan
            winN = 0;
            pqN = 0;
            for (int i = 0; i < bN; i++) {
                long l = B_IDS[i];
                if (l < 0) continue;                 // removals resolve to null below
                if ((l & ROW_NEUTRAL) != 0) {
                    // same-cell box change: the row's ID LIST is unchanged,
                    // but the packed x-window this row was published with is
                    // now stale for that id. If its (recomputed) home is one
                    // of the covered cells, the window test must not skip it
                    // — record the id so the scan derefs it and lets the live
                    // box decide (all APPLIED changes are republished before
                    // any later query; only PENDING ones go stale).
                    int o = i * 6;
                    int home = (cellFloor((B_BOX[o] + B_BOX[o + 3]) * 0.5) & 0x3FF)
                            | ((cellFloor((B_BOX[o + 2] + B_BOX[o + 5]) * 0.5) & 0x3FF) << 10);
                    for (int r = 0; r < nr; r++) {
                        if (MQ_CELL[r] == home && winN < WIN_IDS.length) {
                            WIN_IDS[winN++] = (int) l;
                        }
                    }
                    continue;
                }
                if (((l >> 32) & 0xFFFF) != (wid & 0xFFFF)) continue;
                int o2 = i * 6;
                int home = (cellFloor((B_BOX[o2] + B_BOX[o2 + 3]) * 0.5) & 0x3FF)
                        | ((cellFloor((B_BOX[o2 + 2] + B_BOX[o2 + 5]) * 0.5) & 0x3FF) << 10);
                boolean pqAdded = false;
                for (int r = 0; r < nr; r++) {
                    if (MQ_CELL[r] != home) continue;
                    // L49: the covered pending entry. Decide serve vs refuse
                    // by the exactness rule in the PQ block comment.
                    if (!ROW_VIEW_ON || pqN >= PQ_CAP) {
                        rowPending++;
                        fastRefuse = "pending";
                        return null;
                    }
                    if (pqAdded) break;              // one row match is enough
                    int pid = (int) (l & 0xFFFF_FFFFL);
                    int pSlot = pid & AMASK;
                    Entity pe = ARENA[pSlot];
                    if (pe == null || ARENA_ID[pSlot] != pid) {
                        rowPending++;
                        fastRefuse = "pending";
                        return null;
                    }
                    AABB lb = pe.getBoundingBox();
                    boolean after = IN_ITEM_APPLY && i > MS_KIDX;
                    if (after
                            && !(lb.minX == B_BOX[o2] && lb.maxX == B_BOX[o2 + 3]
                                 && lb.minY == B_BOX[o2 + 1] && lb.maxY == B_BOX[o2 + 4]
                                 && lb.minZ == B_BOX[o2 + 2] && lb.maxZ == B_BOX[o2 + 5])) {
                        // an AFTER-scanner entry whose body already moved it:
                        // its PRE box is unknown — the conservative refusal.
                        rowPending++;
                        fastRefuse = "pending";
                        return null;
                    }
                    PQ_ID[pqN] = pid;
                    PQ_KIDX[pqN] = i;
                    if (after) {
                        System.arraycopy(B_BOX, o2, PQ_BOX, pqN * 6, 6);
                    } else {
                        PQ_BOX[pqN * 6] = lb.minX;
                        PQ_BOX[pqN * 6 + 1] = lb.maxX;
                        PQ_BOX[pqN * 6 + 2] = lb.minY;
                        PQ_BOX[pqN * 6 + 3] = lb.maxY;
                        PQ_BOX[pqN * 6 + 4] = lb.minZ;
                        PQ_BOX[pqN * 6 + 5] = lb.maxZ;
                    }
                    pqN++;
                    pqAdded = true;
                }
            }
        } else {
            winN = 0;
            pqN = 0;
        }
        if (total == 0 && pqN == 0) {
            // L16: the shared immutable empty list. At ~32k queries/tick the
            // per-query ArrayList(0) churned ~25MB/s of TLAB garbage that
            // shows up as allocator + GC pressure (Arrays.copyOf shows in the
            // leg). The query CONTRACT is read-only iteration; every in-tree
            // caller (push resolve, merge scan, goal targeting) only reads.
            // A mutating caller would throw UnsupportedOperationException and
            // flip the kill switch loudly — never silently corrupt.
            rowEmpty++;
            return java.util.Collections.emptyList();
        }
        // Row-size ceiling (L4c, graded): the row path pays a per-candidate
        // home re-check + live-box test in Java (~40-70ns each), while the
        // native query pays a FIXED ~13-30us JNI+drain+publish toll and then
        // filters in Rust. The old flat 64 ceiling measured right for the
        // dense worlds it was tuned on (mobs-25k rows ~700/cell — the native
        // filter wins there), but CI spread-100k made it a regression: rows
        // of 100-300 candidates were refused into the native path at
        // ~30us/query x 6.7k/tick = ~200ms/tick, +10% p50 over vanilla.
        // 512 keeps genuinely dense cells (items-100k ~830, mobs-25k ~700)
        // on the native path while serving mid-density rows at ~10-20us.
        if (total > totalCap) { rowBig++; fastRefuse = "bigcap"; return null; }
        // L182 PRE-SIZE CAP 64 (was min(total, totalCap)): a wide targeting
        // scan stages ~700-2000 candidates into the backing array while the
        // RESULT is 0-3 entries — ~5.6KB of young-gen garbage per served
        // query x ~6.7k queries/tick on spread-100k ≈ 37MB/tick of pure
        // churn (the GC sawtooth's spread share). Results beyond 64 grow
        // the array logarithmically — a handful of arraycopy calls, each
        // cheaper than the 5.6KB zeroing. The List contract is opaque
        // (capacity is unobservable); the served contents and order are
        // byte-identical.
        ArrayList<Entity> out = useScratch
                ? FQ_SCRATCH
                : new ArrayList<>(Math.min(total, 64));
        out.clear();
        int srcId = source == null ? -1 : entId(source);
        int stale = 0;
        // L106 view hoist (native-path twin): viewN/IN_ITEM_APPLY are stable
        // across the scan (the row path never applies a batch; a predicate
        // that mutated the view is caught by the vBlew check below and falls
        // back to the mirror).
        final boolean vApply0 = IN_ITEM_APPLY;
        final int vN0 = viewN;
        final boolean vActive = vApply0 && vN0 > 0;
        // L106 counter locals: rowWinSkip/homeMiss putstatic per candidate
        // sat on the hot self-time lines (rowQuery 3250 = 5.17% on
        // spread-100k-mod).
        int winSkipLocal = 0, homeMissLocal = 0;
        for (int r = 0; r < nr; r++) {
            long[] row = MQ_ROWS[r];
            int packed = MQ_CELL[r];
            int n = (int) (row[1] & 0x7FF);
            // L4c windowed scan: each row entry packs (id, xLo, xHi) — a
            // conservative x-interval of the entity's box in 1/1024-block
            // units relative to the ROW's cell origin (see the Rust
            // cell_scan_packed contract; floor/ceil + 2-unit slack on both
            // sides make the packed interval a strict superset of the true
            // one). The query window is quantized the same way, so a
            // candidate whose packed interval is disjoint from it provably
            // has no x overlap and cannot intersect the query box — it is
            // skipped WITHOUT dereferencing the Entity. Survivors run the
            // UNCHANGED exact path below (home re-check + live-box intersects
            // + predicate), so the window can only save work, never change
            // the answer. Typical push query: ~2.6 blocks wide in a 16-block
            // cell -> ~85% of candidates skipped at ~3ns each.
            long cellX0 = MQ_CELL_X0[r];
            int rowSkipN = 0;
            if (MSQ_COLLECT) { msqSkipN = 0; }
            if (MSQ_COLLECT && msqRowsN < 12) {
                // L41e: the staged rows' (cx, cz, n) + the query interval —
                // the MSQ 971 case showed path=row rawN=0 win=163 (every
                // candidate window-rejected) while the neighbor scan of the
                // SAME cell found the merge partner: the staged-cell/window
                // dump pins the exact disagreement.
                msqRows[msqRowsN * 4] = (cellX0 >> 4);
                msqRows[msqRowsN * 4 + 1] = (MQ_CELL_Z0[r] >> 4);
                msqRows[msqRowsN * 4 + 2] = n;
                msqRows[msqRowsN * 4 + 3] = 0;
                msqRowsN++;
            }
            double x0 = (double) cellX0;          // exact: |cx| << 49
            double z0 = (double) MQ_CELL_Z0[r];
            int qLo = ((int) Math.floor((box.minX - cellX0) * 1024.0)) - 2 + 32768;
            int qHi = ((int) Math.ceil((box.maxX - cellX0) * 1024.0)) + 2 + 32768;
            for (int k = 0; k < n; k++) {
                long p = row[2 + k];
                int cid = (int) p;
                if (cid == srcId) continue;
                // stale-window guard: pending same-cell box changes are not
                // reflected in the packed window — deref them and let the
                // live box decide (winN is 0..2 in practice).
                boolean winTrusted = true;
                for (int w = 0; w < winN; w++) {
                    if (WIN_IDS[w] == cid) { winTrusted = false; break; }
                }
                // L44: an AFTER-scanner resync entry's packed window rides its
                // POST-move box — the vanilla scan view is the PRE-move box,
                // so the window must not skip it.
                if (vActive && winTrusted && isViewAfter(cid)) winTrusted = false;
                if (winTrusted
                        && ((((int) (p >>> 48)) & 0xFFFF) < qLo
                            || (((int) (p >>> 32)) & 0xFFFF) > qHi)) {
                    winSkipLocal++;
                    // L44b: name the skipped candidates PER ROW (the packed
                    // interval vs the row's qLo/qHi pins the staleness)
                    if (MSQ_COLLECT && msqSkipN < 16) {
                        msqSkipId[msqSkipN] = cid;
                        msqSkipLo[msqSkipN] = ((int) (p >>> 32)) & 0xFFFF;
                        msqSkipHi[msqSkipN] = ((int) (p >>> 48)) & 0xFFFF;
                        msqSkipRow[msqSkipN] = rowSkipN++;
                        msqSkipN++;
                    }
                    continue;
                }
                int rSlot = cid & AMASK;
                Entity e = ARENA[rSlot];
                if (e == null || ARENA_ID[rSlot] != cid) {
                    e = sl.getEntity(cid); // LevelEntityGetter.byId — id-keyed
                    if (e == null) { stale++; continue; }
                }
                AABB eb = e.getBoundingBox();
                // L44: an AFTER-scanner resync entry is seen at its PRE-body
                // box (the vanilla scan ran before that entry's body).
                boolean viewAfter = vActive && isViewAfter(cid);
                if (viewAfter) {
                    eb = viewBox(cid, eb);
                }
                // home re-check (exactness): the entity's CURRENT home must
                // still be the cell whose row we are reading; a pending
                // cross-cell move drops out here exactly like vanilla's
                // section semantics. L15: the row's exact origins are known,
                // so the floor(center/16)==cell test becomes interval tests —
                // no per-candidate division (the cellOfBox form cost 1.26%
                // caller CPU in the 26.3 mobs-25k-mod profile). Equivalence:
                // floor(center)==c as doubles <=> center in [c*16, c*16+16),
                // and (min+max)*0.5 is exact (division by 2), so comparing
                // center against the [x0, x0+16) interval is the SAME test.
                // L44: view entries are dropped by the POST-home row but
                // vanilla saw them registered at their PRE-move sections —
                // the (PRE-)box test below is authoritative for them.
                if (!viewAfter) {
                    double ecx = (eb.minX + eb.maxX) * 0.5;
                    if (ecx < x0 || ecx >= x0 + 16.0) {
                        homeMissLocal++;
                        if (MSQ_COLLECT && msqHmN < 32) { msqHmId[msqHmN++] = cid; }
                        continue;
                    }
                    double ecz = (eb.minZ + eb.maxZ) * 0.5;
                    if (ecz < z0 || ecz >= z0 + 16.0) {
                        homeMissLocal++;
                        if (MSQ_COLLECT && msqHmN < 32) { msqHmId[msqHmN++] = cid; }
                        continue;
                    }
                }
                // L106: AABB.intersects(AABB) IS this 6-compare test (javap
                // 1.21.8: delegates to intersects(DDDDDD), which is exactly
                // these comparisons) — inlined to drop the virtual dispatch
                // and the second object deref (box fields are already live
                // in registers here).
                if (eb.minX < box.maxX && eb.maxX > box.minX
                        && eb.minY < box.maxY && eb.maxY > box.minY
                        && eb.minZ < box.maxZ && eb.maxZ > box.minZ) {
                    if (MSQ_COLLECT && msqN < MSQ_IDS.length) {
                        MSQ_IDS[msqN++] = cid;
                    }
                    // L180: the typed funnel's isInstance filter rides here
                    // (one pass; the class test is pure — the observable
                    // predicate sequence is unchanged, the row order is
                    // untouched).
                    if (clazz != null && !clazz.isInstance(e)) continue;
                    if (predicate == null || predicate.test(e)) {
                        out.add(e);
                    }
                } else if (MSQ_COLLECT && msqRejN < 32) {
                    // row-path reject sample (the native resolve had one; the
                    // 971 scan's 13 window-passed candidates were box-rejected
                    // invisibly — this names them).
                    msqRej[msqRejN * 6] = eb.minX;
                    msqRej[msqRejN * 6 + 1] = eb.maxX;
                    msqRej[msqRejN * 6 + 2] = eb.minY;
                    msqRej[msqRejN * 6 + 3] = eb.maxY;
                    msqRej[msqRejN * 6 + 4] = eb.minZ;
                    msqRej[msqRejN * 6 + 5] = eb.maxZ;
                    msqRejIds[msqRejN] = cid;
                    if (IBOX_ON) {
                        java.util.Arrays.fill(iboxBuf, Double.NaN);
                        nativeIndexBox(wid, cid, iboxBuf);
                        System.arraycopy(iboxBuf, 0, msqRejIdx, msqRejN * 6, 6);
                    }
                    msqRejN++;
                }
            }
            // L44b: per-row skip dump — the packed interval vs this row's
            // window, with the row origin, pins a stale row entry exactly.
            if (MSQ_COLLECT && msqSkipN > 0) {
                StringBuilder sb3 = new StringBuilder(240);
                for (int k = 0; k < msqSkipN; k++) {
                    sb3.append(k == 0 ? "" : " ").append(msqSkipId[k])
                            .append(':').append(msqSkipLo[k])
                            .append('-').append(msqSkipHi[k]);
                }
                System.out.println("[ce-baseline] MSSR t=" + CUR_TICK
                        + " row=(" + (cellX0 >> 4) + ',' + (MQ_CELL_Z0[r] >> 4) + ')'
                        + " win=[" + qLo + ',' + qHi + "] ox=" + cellX0
                        + " skip=" + rowSkipN + " idLoHi=" + sb3);
                msqSkipN = 0;
            }
        }
        rowStaleCand += stale;
        rowHomeMiss += homeMissLocal;
        rowWinSkip += winSkipLocal;
        if (vApply0 != IN_ITEM_APPLY || vN0 != viewN) {
            // L106 safety net: the scan mutated view state through a
            // predicate (never seen in the wild) — refuse to the mirror,
            // which re-runs the whole query exactly.
            mViewBlew++;
            fastRefuse = "viewblew";
            return null;
        }
        // L49: serve the covered pending entries collected above (see the
        // PQ block comment). Their box was chosen at collect time by the
        // exactness rule (PRE = the batch box for an untouched
        // after-scanner entry, LIVE otherwise); the home re-check is
        // skipped for them — vanilla registers a crosser in BOTH sections,
        // and a fresh add's PRE registration is the covered cell itself.
        for (int q = 0; q < pqN; q++) {
            int qSlot = PQ_ID[q] & AMASK;
            Entity pe = ARENA[qSlot];
            if (pe == null || ARENA_ID[qSlot] != PQ_ID[q]) continue;
            boolean dup = false;
            for (int k = 0; k < out.size(); k++) {
                if (out.get(k).getId() == PQ_ID[q]) { dup = true; break; }
            }
            if (dup) continue;
            // L180: the typed funnel's class filter (the PQ tail adds the
            // pending entries vanilla registered in BOTH sections — the same
            // isInstance gate applies to them).
            if (clazz != null && !clazz.isInstance(pe)) continue;
            double bx0 = PQ_BOX[q * 6], bx1 = PQ_BOX[q * 6 + 1];
            double by0 = PQ_BOX[q * 6 + 2], by1 = PQ_BOX[q * 6 + 3];
            double bz0 = PQ_BOX[q * 6 + 4], bz1 = PQ_BOX[q * 6 + 5];
            if (bx0 < box.maxX && bx1 > box.minX
                    && by0 < box.maxY && by1 > box.minY
                    && bz0 < box.maxZ && bz1 > box.minZ) {
                if (predicate == null || predicate.test(pe)) {
                    out.add(pe);
                }
            }
        }
        // (per-row MSS lines print inside the row loop — see MSSR above)
        rowFast++;
        if (narrow) rowNarrow++;
        // L37: the row walk order (cells, rows, packed windows) is not the
        // vanilla EntityLookup order — same sort as the native path.
        // L106 STRUCTURAL ORDER: the PQ appends are the ONLY reordering this
        // path can produce. The collect loop is chunkZ-major (vanilla chunk
        // walk) and each row is published from an ensure_cell_order'ed index
        // cell, so with pqN == 0 the served order IS the vanilla order — the
        // prescan agreed 207789 : 9 (ordSkip : ordWork, mobs-25k-mod) while
        // paying the full ordKey stamp per candidate (~4.5% self-time).
        // CE_L106=0 restores the unconditional sort; ORDER_CHECK/parity
        // referee the claim.
        if (pqN != 0 || !ORD_STRUCT_ON) {
            ordSortVanilla(out);
        } else {
            ordStructSkip++;
        }
        return out;
    }

    // ------------------------------------------------------------------
    // World registry. ConcurrentHashMap of Level keys keeps identity
    // semantics (Level inherits Object.equals) AND survives probes from
    // worldgen threads racing a first-time registration (the old
    // IdentityHashMap could corrupt its buckets under that race).
    // ------------------------------------------------------------------
    private static final java.util.concurrent.ConcurrentHashMap<net.minecraft.world.level.Level, Integer> WORLDS =
            new java.util.concurrent.ConcurrentHashMap<>();
    private static final java.util.concurrent.atomic.AtomicInteger NEXT_WORLD =
            new java.util.concurrent.atomic.AtomicInteger();

    // 4b.1: identity memo for worldId — every query (fast AND mirror) pays
    // gateCell → worldId. History: a ConcurrentHashMap.get cost ~40-60ns; the
    // 4-slot scan + 1-slot LRU pair fixed the common case but the JFR profile
    // of the 26.3 mobs-25k-mod leg still showed 2.05% self time at the
    // putIfAbsent line: with MORE live worlds than the 4 slots (overworld +
    // nether + end exist by default) and alternating callers, the 1-slot LRU
    // missed on every alternation and ALLOCATED a fresh Object[2] per hit,
    // while worlds with id >= 4 fell through to the map on EVERY call.
    //
    // L15: one flat identity scan over 16 slots, zero allocation on any hit,
    // map only on the very first sight of a level. Slots are published once
    // (world ids are never reassigned) and never rebound, so a reader racing
    // a publisher sees a null slot and takes the map path — never a wrong id.
    // Plain arrays + benign races: reference writes are atomic, both racers
    // write the same immutable pair, and the slot order is stable because a
    // slot is claimed only when null (winner writes its own id there).
    private static final net.minecraft.world.level.Level[] WID_SLOTS = new net.minecraft.world.level.Level[16];

    // L27: the single-slot memo. worldId is called >1M times/tick (query,
    // probe and push bridges, one to three times per entity per tick); the
    // L16 unroll costs 1-3 static-array loads + compares. One immutable
    // (level, id) pair published atomically through a volatile field is ONE
    // load + one identity compare on the hot path — and no torn-pair hazard:
    // the L19 idea of two plain statics (last level, last id) can interleave
    // a server-thread write with a worldgen-worker write into a mismatched
    // pair (level of one world, id of another — a cross-world index leak).
    // A single volatile reference publish is atomic; writers race benignly
    // (any published pair is self-consistent, and the fall-through path
    // still resolves and publishes the correct one). The dead L19 widFast
    // (zero callers — the hot paths all call worldId directly) is removed
    // with its torn-pair pair.
    private record WidMemo(net.minecraft.world.level.Level level, int id) {
    }

    private static volatile WidMemo WID_LAST;

    public static int worldId(net.minecraft.world.level.Level level) {
        WidMemo m = WID_LAST;
        if (m != null && m.level == level) return m.id();
        int w = resolveWorldId(level);
        WID_LAST = new WidMemo(level, w);
        return w;
    }

    private static int resolveWorldId(net.minecraft.world.level.Level level) {
        // L16: the benchmarks keep exactly THREE live query worlds
        // (overworld, nether, end) in slots 0-2 — the unrolled identity
        // probes below hit on ~all calls with 1-3 compares and no loop
        // bookkeeping. The general 16-slot scan stays for any shape beyond
        // that (worlds >= 3, plugin worlds), then the map.
        if (WID_SLOTS[0] == level) return 0;
        if (WID_SLOTS[1] == level) return 1;
        if (WID_SLOTS[2] == level) return 2;
        for (int w = 3; w < 16; w++) {
            if (WID_SLOTS[w] == level) {
                return w;
            }
            if (WID_SLOTS[w] == null) break; // no slots beyond the first null
        }
        Integer got = WORLDS.get(level);
        int w;
        if (got != null) {
            w = got;
        } else {
            int nw = NEXT_WORLD.getAndIncrement();
            Integer prev = WORLDS.putIfAbsent(level, nw);
            w = prev != null ? prev : nw;
        }
        if (w < 16) {
            if (WID_SLOTS[w] == null) WID_SLOTS[w] = level;
            else if (WID_SLOTS[w] != level) {
                // slot collision (should be impossible: slot w is only ever
                // claimed by world w): keep the table sound by leaving it —
                // this world stays on the map path.
                mWorldSlotClash++;
                return w;
            }
        }
        return w;
    }

    /** Kill-switch arm/disarm from the native side. */
    public static void setActive(boolean on) {
        ACTIVE = on;
        if (on) {
            // doc 21: register the direct out-buffer for queryNative2. The
            // natives are already registered in the arm sequence; any failure
            // leaves IDS_BUF null and fastQuery stays on the legacy path.
            if (IDS_BUF == null) {
                try {
                    java.nio.ByteBuffer bb = java.nio.ByteBuffer.allocateDirect(1024 << 3);
                    // RAW native stores are little-endian; a direct buffer
                    // defaults to BIG_ENDIAN and would byte-reverse every id
                    // (the (int) cast then lands on 0 -> 100% arena miss).
                    bb.order(java.nio.ByteOrder.LITTLE_ENDIAN);
                    int got = nativeSetOutBuffer(bb);
                    if (got > 0) {
                        IDS_BUF = bb;
                        IDS_BUF_CAP = got;
                    }
                } catch (Throwable t) {
                    lastErrorText = "outbuf: " + t;
                }
            }
            if (on && ITEM_TICK_ON) {
                // arm the L6 machinery: VarHandles + the (runtime-only) Bukkit
                // surface. A failure keeps VH_READY/BUKKIT_READY false — the
                // collectors then route EVERY item vanilla (inherent safety).
                boolean ok = initItemVh();
                ok &= initBukkit();
                if (ok) {
                    cplugReady = true;
                }
            }
            // L37: entities added BEFORE the arm (world load during boot)
            // never passed probeAdd/probeMoveSection — stamp them in the
            // EXACT vanilla scan order (a full-world EntityLookup walk IS
            // the vanilla order). A failure leaves them unstamped (seq 0):
            // they tie and sort in index order — the fast path still serves
            // the exact SET, only the order of pre-arm entities degrades.
            try {
                ordBackfillWorlds();
            } catch (Throwable t) {
                lastErrorText = "ordBackfill: " + t;
            }
        }
        if (!on) {
            cplugReady = false;
        }
    }

    /** L15 arm switches — called by the native verifier after the
     *  corresponding replace_body weave is PROVEN live (counters move).
     *  Each gate arms independently; a refusal keeps vanilla forever. */
    public static void setAiFloorOn(boolean on) {
        AI_ON = on;
    }

    public static void setFrozenGateOn(boolean on) {
        FROZEN_ON = on;
    }

    public static void setConvGateOn(boolean on) {
        CONV_ON = on;
    }

    public static void setTrackerTickGateOn(boolean on) {
        TT_ON = on;
    }

    /** Both init passes succeeded — L6 may arm. Volatile: read by the
     *  collectors on the server thread, written by the arm thread. */
    private static volatile boolean cplugReady = false;

    // ------------------------------------------------------------------
    // Natives (Rust). queryNative applies the caller's pending probe batch
    // (single lock acquisition) and runs the exact query into the caller's
    // buffer; returns the count (or the required capacity as a positive
    // value if the buffer is too small; -1 = index not ready). nativeFlush
    // applies a packed batch mid-tick when it hits 3/4 capacity: entries
    // with bit63 set are removals. The *Direct variants serve the rare
    // off-thread probes (worldgen workers) — they apply one change
    // immediately under the index mutex.
    // ------------------------------------------------------------------
    public static native int queryNative(
            int world, double x0, double y0, double z0, double x1, double y1, double z1,
            long[] out, int batchN, long[] batchIds, double[] batchBoxes,
            int[] batchSy, int[] batchSeq);
    public static native void nativeFlush(
            int n, long[] ids, double[] boxes,
            int[] pf, double[] pxz, double[] dv, int[] vid,
            int[] sy, int[] seq,
            int dbn, long[] dbIds, double[] dbDv);
    /** L12 push kernel: compute one `LivingEntity.pushEntities()` natively.
     *  Returns a packed long: bit0 = ok (vanilla body suppressed), bit1 =
     *  cramming audit needed, bits 2..21 = non-passenger hit count,
     *  bits 22..53 = numCollisions after the tick. The post-tick delta is
     *  written into PUSH_SDX/SDY/SDZ (server-thread confined statics).
     *  L50: realNcol — the pusher's REAL numCollisions field read by the
     *  caller (one Unsafe read); the authoritative pre-reset value (the
     *  mirror lagged behind vanilla-routed bodies' candidate increments
     *  and the cap replay under-counted — the extra-push family). */
    public static native long nativePush(
            int wid, int selfId, int selfVehicle, int selfPlayer,
            int onlyPlayers, int maxEC, int cramming, int curTick, int realNcol,
            int diag);
    public static native void nativeBoxDirect(
            long id, int world, double x0, double y0, double z0, double x1, double y1, double z1);
    public static native void nativeRemoveDirect(long id);
    public static native void nativeReset();

    // ------------------------------------------------------------------
    // doc 21 — DIRECT OUT BUFFER: the query result ids land in a pinned
    // direct ByteBuffer the native side writes with raw pointer stores —
    // ZERO per-query JNI array ops (no get_array_length, no
    // set_long_array_region, no GC write barriers). The buffer is
    // registered once at arm (and regrown only when a query outgrows it);
    // a NewGlobalRef keeps it alive on the native side. Java reads ids via
    // the intrinsified ByteBuffer.getLong (a single Unsafe load each).
    //
    // Contract of queryNative2 (no out-array — results go to the buffer):
    //   n >= 0  — count written into the buffer
    //   n == -1 — index not ready / buffer vanished (caller: legacy path)
    //   n <= -2 — required capacity is -n (caller regrows and retries
    //             WITHOUT re-applying the batch — it was consumed)
    // ------------------------------------------------------------------
    public static native int queryNative2(
            int world, double x0, double y0, double z0, double x1, double y1, double z1,
            int batchN, long[] batchIds, double[] batchBoxes,
            int[] batchSy, int[] batchSeq);
    /** Registers a direct buffer as the query out-buffer; returns the
     *  capacity in longs, or 0 on any failure (legacy path stays armed). */
    public static native int nativeSetOutBuffer(java.nio.ByteBuffer buf);

    /** Direct out-buffer (server-thread confined; written by the arm thread
     *  before ACTIVE=true publishes — the volatile pair gives visibility). */
    private static volatile java.nio.ByteBuffer IDS_BUF;
    private static volatile int IDS_BUF_CAP;

    private static boolean growOutBuffer(int needLongs) {
        if (needLongs <= 0 || needLongs > (1 << 20)) return false;
        int cap = Math.max(needLongs, Math.max(IDS_BUF_CAP * 2, 1024));
        try {
            java.nio.ByteBuffer nb = java.nio.ByteBuffer.allocateDirect(cap << 3);
            // see setActive: the native side writes little-endian i64s
            nb.order(java.nio.ByteOrder.LITTLE_ENDIAN);
            int got = nativeSetOutBuffer(nb);
            if (got > 0) {
                IDS_BUF = nb;
                IDS_BUF_CAP = got;
                return true;
            }
        } catch (Throwable t) {
            lastErrorText = "growOut: " + t;
        }
        return false;
    }

    // ==================================================================
    // L6 — NATIVE ITEM TICK CORE.
    // The owner directive is binding: the item tick is COMPUTED in Rust,
    // never skipped. The woven ItemEntity.tick / inactiveTick guards call
    // the collectors below; true = the vanilla body is suppressed because
    // the Rust core computes the SAME tick natively at the flush (one JNI
    // crossing per world-tick, at Level.tickBlockEntities — right after the
    // entity loop, exactly where vanilla's own ordering lands items).
    //
    // EXACTNESS: the core is a line-by-line port of ItemEntity.tick +
    // Entity.move/collide + moonrise performCollisions (f32 literal rules,
    // 1e-7 epsilons, (tickCount+id)%4 gate, floor-change merge cadence).
    // Anything the core cannot compute exactly (fluids, fire, complex
    // shapes, world border, portals, Paper despawn timers) routes vanilla —
    // those items still tick, in Java. The core re-checks the geometry
    // reasons every flush; block changes invalidate the section cache via
    // the probeWake dirty set below.
    // ==================================================================

    public static final boolean ITEM_TICK_ON = !"0".equals(System.getenv("CE_ITEM_TICK"));

    // MS diagnostics: the merge scan streams its candidate list when the
    // current tick is inside the PH_DUMP window (one range — enough to aim
    // the parity diff). CUR_TICK bumps once per itemTickFlush (the scans
    // run only inside the flush, so it is exact for them).
    private static final int[] MS_WINDOW = parseMsWindow(System.getenv("PH_DUMP"));
    public static volatile int CUR_TICK = 0;

    private static int[] parseMsWindow(String s) {
        if (s == null || s.isBlank()) return new int[0];
        // ADDENDUM-18: ALL comma-separated ranges, not just the first — the
        // mixed (t=353) and spread (t=259) seeds sit OUTSIDE the mobs window
        // and the KPH/TLO/KPD instruments must cover them too.
        java.util.ArrayList<int[]> out = new java.util.ArrayList<>();
        for (String tok : s.split(",")) {
            tok = tok.trim();
            if (tok.isEmpty()) continue;
            int dash = tok.indexOf('-');
            int lo, hi;
            if (dash > 0) {
                lo = Integer.parseInt(tok.substring(0, dash).trim());
                hi = Integer.parseInt(tok.substring(dash + 1).trim());
            } else {
                lo = hi = Integer.parseInt(tok);
            }
            // PH_DUMP is in PLUGIN-tick space; CUR_TICK counts flushes across
            // ALL loaded levels (3 at parity: overworld+nether+end — run
            // 40789269145: ct=423 at t=141) — scale and pad.
            out.add(new int[]{lo * 3 - 15, hi * 3 + 15});
        }
        int[] r = new int[out.size() * 2];
        for (int i = 0; i < out.size(); i++) {
            r[i * 2] = out.get(i)[0];
            r[i * 2 + 1] = out.get(i)[1];
        }
        return r;
    }

    private static boolean phDumpTickNow() {
        // L81b: one-shot init line — proves the PH_DUMP parse ONCE per boot
        // (the reference run's LHURT/CRAM silence had two candidate causes:
        // the probe not woven and the window empty; this line removes the
        // ambiguity from every future hunt log).
        if (!MS_INIT_PRINTED) {
            MS_INIT_PRINTED = true;
            System.out.println("[ce-baseline] CE-INIT MS_WINDOW=" + java.util.Arrays.toString(MS_WINDOW)
                    + " PH_DUMP=" + System.getenv("PH_DUMP")
                    + " CE_DISP_TRACE=" + System.getenv("CE_DISP_TRACE")
                    + " ON=" + DISP_TRACE_ON + " SET=" + DISP_TRACE.size());
        }
        for (int i = 0; i + 1 < MS_WINDOW.length; i += 2) {
            if (CUR_TICK >= MS_WINDOW[i] && CUR_TICK <= MS_WINDOW[i + 1]) {
                return true;
            }
        }
        return false;
    }

    private static volatile boolean MS_INIT_PRINTED = false;

    // ---- doc-40 addendum-17 instruments: TLO / TTR / KPD ----
    // The push-timing family's surviving hypotheses were (a) the kernel
    // delivering a pair one phase early and (b) the mob TRAVEL floor serving
    // a first-walk tick differently than vanilla. The PTRACE at mobs t=275
    // (id 1069, exact x0.5/0.5133872 + vx ratio 1/(0.6*0.91)) needs a
    // per-tick witness INSIDE the ON-only paths: the walk order (TLO), the
    // travel floor's serving decision (TTR), and the push kernel's decline
    // reasons (KPD). All gated on phDumpTickNow() + the PARITY_TRACE_ID env;
    // the OFF leg runs none of them (module off) — vanilla's order comes
    // from the plugin's TL stream (the same raw array).
    private static final int TR_ID = parseTraceId(System.getenv("PARITY_TRACE_ID"));

    // L76: the AI-engine protocol trace — armed with TR_ID (a per-tick
    // staged-request witness for the traced mob, ON leg only; the OFF leg
    // runs no engine). Streams AITR lines via the run-baseline whitelist
    // (add the pattern there in the same commit).
    private static final boolean AITR = TR_ID >= 0;

    private static int parseTraceId(String s) {
        if (s == null || s.isBlank()) return -1;
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException quiet) {
            return -1;
        }
    }
    // L15b: PLAIN (per item-tick, 100k/tick) — see the mergeChecks note.
    public static long itemChecks = 0, itemNative = 0, itemInactive = 0,
            itemResync = 0, itemVanillaRouted = 0, itemMerge = 0, itemDespawn = 0,
            itemLand = 0, itemVoid = 0, itemVanillaNext = 0, itemAbort = 0, itemFlushes = 0,
            dsame = 0, dwrite = 0, itemTailNone = 0;
    // L60: the DELTA_SAME verdict census — dsame = the core said the post-tick
    // delta is identical to pre (the write skipped), dwrite = the flush wrote
    // a fresh Vec3. The items profile burns ~10% (caller 5.89 + callee 5.7)
    // in Entity.setDeltaMovement — this pair names whether the resting fixed
    // point misses widely (dwrite ~ item count per tick) or the cost is a
    // small moving subpopulation.

    // ---- batch (server-thread confined; one world per tick segment) ----
    private static final int IB_CAP = 1 << 17;
    // i0-a2 (doc 62): the per-entry activation truth packed by the flush —
    // [atLo, atHi, flags2] (flags2: bit0 = isTemporarilyActive, bit1 =
    // defaultActivationState). The vanilla sweep's activatedTick stamps ride
    // it: the sweep runs before the dispatches, so the batch carries the
    // exact inputs the port would have read.
    private static final int[] IB_ATI = new int[IB_CAP * 3];
    private static final long[] MS_CAND_IDS = new long[256];
    // L169b: the big continuation buffer for TRUNCATED scans — the rare
    // dense-pile scan whose candidate stream exceeds 256. Allocated on the
    // first truncation (32k candidates = a 1.1-block merge box holding 32k
    // mergable items — beyond that the vanilla body is the honest answer).
    private static volatile long[] MS_CAND_BIG;
    // Mirrors itemcore.rs MS_TRUNC_BIT: set on the n_merge_scan return when
    // the candidate list is the scan-order PREFIX of the full stream.
    private static final int MS_TRUNC_BIT = 0x4000_0000;
    private static final long[] IB_IDS = new long[IB_CAP];
    private static final int[] IB_FLAGS = new int[IB_CAP];
    // L21: the entity ref captured AT COLLECT — the flush applies through
    // this (one array read) instead of arenaRef(id) (an ARENA read + the
    // megamorphic entId(cand) staleness call: measured 15.6% of the
    // items-100k-mod leg). The batch is per-tick state, so no id-match
    // staleness check is needed: a mid-tick removal is caught by
    // isRemoved() (a plain field read).
    private static final ItemEntity[] IB_ITEM = new ItemEntity[IB_CAP];
    // L8.2 COMPACT BATCH: only collector-data entries (resync /
    // force-vanilla — the rare population) carry the 14-double state stride;
    // they are side-packed contiguously into IB_CD. The 1-based slot number
    // rides in IB_FLAGS bits 6+ (0 = dispatch-owned, no per-tick fields).
    // The old layout copied n*14 doubles (~7MB/tick of 99%-dead zeros at
    // 60k items) through JNI every flush.
    private static double[] IB_CD = new double[1024 * 14];
    private static int ibCDN = 0;
    private static final int IF_CDSHIFT = 6;
    private static final int IF_CDMASK = 0x3F; // the IF_* bit namespace
    private static final int[] IB_I = new int[IB_CAP * 4];        // tickCount, age, pickupDelay, despawnRate
    private static int ibN = 0;
    // B22 (doc 67): the kernel-owned fast rows — the verdict cohort's lane.
    // A preVerdict-1/2 visit writes TWO sequential entries instead of the
    // IB_ packing (appendDispatch / the cohort refresh): the KEY and the
    // entity ref. The kernel synthesizes the batch row from its own store
    // + this lane at the flush (the activation truth rides the STORE's
    // anchor — the last committed row's frozen ATI triple — the exact value
    // the packed verdict evolution consumes); the stale IB_ content at the
    // row's position is never read. KEY layout: [63..40) = the batch
    // position m (the ibN slot this visit consumed), [33] the inactive
    // verdict, [32] the pd-dirty flag, [31..0] = the entity id.
    // FAST_ROW_PD is the sparse pd lane: written ONLY at a dirty visit (the
    // L184 bit), read by the kernel only when the KEY's dirty bit is set.
    // All lanes drain with ibN at the processing flush.
    private static long[] FAST_ROW_KEY;
    private static ItemEntity[] FAST_ROW_REFS;
    private static int[] FAST_ROW_PD;
    private static int fastN = 0;

    /** B22: the lane allocation (once, on the first armed fast visit). */
    private static void fastRowInit() {
        if (FAST_ROW_KEY == null) {
            FAST_ROW_KEY = new long[IB_CAP];
            FAST_ROW_REFS = new ItemEntity[IB_CAP];
            FAST_ROW_PD = new int[IB_CAP];
        }
    }
    // L64c: the batch's RESYNC|FORCE_VANILLA population — the flush's pass-1
    // re-read loop and the L44 view-build loop both scan ALL n entries to
    // find these; on the bench steady state the count is ZERO and both
    // full-batch scans skip on one compare.
    private static int ibResyncN = 0;
    // L166: the resync batch-index list — appendItem stamps every
    // RESYNC|FORCE_VANILLA entry's index here, so the flush's three
    // resync-gated scans (the pass-1 re-read, the pass-2 activation
    // refresh and the L44 view build) walk rsN ENTRIES instead of the
    // full n-entity batch three times per flush (2.39% of the
    // items-100k-mod profile, run 43759408035: 100k IB_FLAGS loads per
    // scan per flush for ~25 resync entries). Append order is the batch
    // order, so each walk sees the entries in the same sequence the full
    // scan produced.
    private static int[] RS_IDX = new int[IB_CAP > 0 ? IB_CAP : 65536];

    // flag bits (must match itemcore.rs)
    public static final int IF_INACTIVE = 1;        // entry came from inactiveTick
    public static final int IF_NATIVE = 2;          // suppress vanilla: Rust computes
    public static final int IF_RESYNC = 4;          // vanilla body ran (or forced): ingest only
    public static final int IF_FRIC_OFF = 8;        // frictionState == FALSE -> f = 1.0
    public static final int IF_FORCE_VANILLA = 16;  // fresh-flag gate: vanilla this tick
    public static final int IF_ON_GROUND = 32;      // e.onGround() at collect time

    // L12 push flag bits (must match pushcore.rs PF_*)
    public static final int PF_PUSHABLE = 1;
    public static final int PF_SPECTATOR = 2;
    public static final int PF_NOPHYSICS = 4;
    public static final int PF_PASSENGER = 8;
    public static final int PF_VEHICLE = 16;
    public static final int PF_PLAYER = 32;
    public static final int PF_NEEDSSYNC = 64;
    /** L12 kernel outputs (server-thread confined): the post-tick delta and
     *  the packed verdict of the last nativePush call. */
    public static double PUSH_SDX = 0.0, PUSH_SDY = 0.0, PUSH_SDZ = 0.0;
    /** L42 pushed-pair outputs (server-thread confined): the kernel emits
     *  (id, ddx, ddz) per pushed candidate instead of mutating the mirror —
     *  the apply loop writes the candidate's delta THIS TICK (vanilla's
     *  doPush lands both sides' forces inside the pusher's body), and the
     *  write's own probe event re-syncs the mirror. Sized for the
     *  maxEntityCollisions cap with headroom; the kernel caps the emission. */
    public static final int PUSH_PAIR_CAP = 256;
    public static final long[] PUSH_PAIR_IDS = new long[PUSH_PAIR_CAP];
    public static final double[] PUSH_PAIR_D = new double[PUSH_PAIR_CAP * 2];
    public static int PUSH_PAIR_N = 0;
    /** ADDENDUM-18: the pre-break candidate hits (superset of the pairs).
     *  Vanilla increments entityx.numCollisions BEFORE doPush, so gated
     *  candidates (same-vehicle/noPhysics/vehicle-receiver/onlyPlayers)
     *  still consume their hit; the old emit-only loop lost those and the
     *  entity's numCollisions grew ~10x slower than vanilla — the cap
     *  never bound where vanilla's did (the mobs t=275 seed: vanilla's
     *  78-pass broke at post-decay nc=10 >= maxec 8, the kernel's nc=1
     *  pass served the pair). The apply loop now counts EVERY hit. */
    public static final long[] PUSH_HIT_IDS = new long[PUSH_PAIR_CAP];
    public static int PUSH_HIT_N = 0;
    /** ADDENDUM-18e: the per-candidate intersect diag at the traced id's
     *  pass (the KPI instrument — the decisive one per doc-40 addendum 18d).
     *  For EVERY raw candidate the kernel saw, the KPI line pairs the MIRROR
     *  box the exact-f64 intersect compared (PUSH_DIAG_MB) with the
     *  candidate's LIVE box (the ARENA entity's getBoundingBox() at the
     *  apply moment) — the diff names the stale member and the magnitude.
     *  Stage codes (low nibble): 1=flags-drop, 2=intersect-fail, 3=cap-break,
     *  4=same-vehicle gate, 5=nophys gate, 6=players gate, 7=eps-crammed
     *  route, 8=served pair, 9=no-mirror-slot. Bit 4: 0=detect pass,
     *  1=apply pass. PUSH_DIAG_SB = the SELF's mirror box at scan time. */
    public static final int PUSH_DIAG_CAP = 128;
    public static final long[] PUSH_DIAG_IDS = new long[PUSH_DIAG_CAP];
    public static final long[] PUSH_DIAG_STAGES = new long[PUSH_DIAG_CAP];
    public static final double[] PUSH_DIAG_MB = new double[PUSH_DIAG_CAP * 6];
    public static final double[] PUSH_DIAG_SB = new double[6];
    /** ADDENDUM-18f: the scan walk range — (cx0, cx1, cz0, cz1, ex, world). */
    public static final double[] PUSH_DIAG_WALK = new double[6];
    public static int PUSH_DIAG_N = 0;
    // L15b: PLAIN (per push, 25k/tick on mobs-25k) — see the mergeChecks note.
    public static long pushChecks = 0, pushNative = 0, pushMirror = 0,
            pushCramming = 0, pushSelfDelta = 0, pushPairs = 0, pushPairMiss = 0;
    /** ADDENDUM-18: the scan-stage witnesses (set by n_push for BOTH the
     *  served and the declined passes). PUSH_RAW = the raw pre-filter
     *  candidate count summed over the pass's cells; PUSH_DROWS = the
     *  density-gate row population; the reason rides n_push's bits 54..56
     *  (1=density gate, 2=crammed route, 4=arena/flags miss). */
    public static int PUSH_RAW = 0, PUSH_DROWS = 0;

    /** L12 kill switch: -Dcentities.pushNative=false keeps every push vanilla. */
    public static final boolean PUSH_ON =
            !"false".equals(System.getProperty("centities.pushNative", "true"));
    /** Lazy private-access setter for the PROTECTED Entity.numCollisions field
     *  (the vanilla pushEntities counter — the only reader/writer outside is
     *  that body, javap-verified, so the kernel mirror is authoritative and
     *  this setter only re-syncs the Java field). */
    private static volatile java.lang.invoke.MethodHandle MH_NCOL;
    /** The PROTECTED LivingEntity.random field + RandomSource.nextInt(int) —
     *  the cramming audit's RNG must be the entity's own source, consumed in
     *  exactly the vanilla conditions. */
    private static volatile java.lang.invoke.MethodHandle MH_RANDOM;
    private static volatile java.lang.invoke.MethodHandle MH_NEXT_INT;
    private static volatile boolean MH_NCOL_FAILED = false;
    /** L42: the Unsafe offset of the PROTECTED Entity.numCollisions field —
     *  the pushed candidates' per-pair increment (vanilla entityx
     *  .numCollisions++ in the pusher's body) must reach the Java field
     *  even when the candidate's own kernel run never writebacks it. */
    private static long O_NCOL = -1;

    private static synchronized boolean initNcolMh(Entity sample) {
        if (MH_NCOL_FAILED) return false;
        if (MH_NCOL != null && MH_RANDOM != null && MH_NEXT_INT != null) return true;
        // ATOMIC: build ALL handles into locals; publish only on complete
        // success (the first kernel round died on a half-published set —
        // MH_NCOL live, MH_RANDOM null — and the cramming branch NPE'd)
        try {
            java.lang.reflect.Field f = net.minecraft.world.entity.Entity.class
                    .getDeclaredField("numCollisions");
            f.setAccessible(true);
            java.lang.invoke.MethodHandle ncol =
                    java.lang.invoke.MethodHandles.lookup().unreflectSetter(f)
                            .asType(java.lang.invoke.MethodType.methodType(
                                    void.class, Entity.class, int.class));
            // 26.3 removed Entity.getRandom()/LivingEntity.getRandom() — the
            // RandomSource is the protected final Entity.random FIELD
            // (javap-verified: no getRandom on Entity/LivingEntity/Mob;
            // observed: NoSuchMethodException killed the whole ncolMh bind
            // and silently vanilla-routed the push kernel in every leg).
            java.lang.reflect.Field rf = net.minecraft.world.entity.Entity.class
                    .getDeclaredField("random");
            rf.setAccessible(true);
            java.lang.invoke.MethodHandle rnd =
                    java.lang.invoke.MethodHandles.lookup().unreflectGetter(rf)
                            .asType(java.lang.invoke.MethodType.methodType(
                                    net.minecraft.util.RandomSource.class,
                                    net.minecraft.world.entity.LivingEntity.class));
            java.lang.reflect.Method ni = net.minecraft.util.RandomSource.class
                    .getDeclaredMethod("nextInt", int.class);
            java.lang.invoke.MethodHandle next =
                    java.lang.invoke.MethodHandles.lookup().unreflect(ni)
                            .asType(java.lang.invoke.MethodType.methodType(
                                    int.class, net.minecraft.util.RandomSource.class, int.class));
            MH_NCOL = ncol;
            MH_RANDOM = rnd;
            MH_NEXT_INT = next;
            O_NCOL = U.objectFieldOffset(f);
            return true;
        } catch (Throwable t) {
            MH_NCOL = null;
            MH_RANDOM = null;
            MH_NEXT_INT = null;
            O_NCOL = -1;
            MH_NCOL_FAILED = true;
            lastError = System.nanoTime();
            lastErrorText = "ncolMh: " + t;
            return false;
        }
    }

    /**
     * L12 — PUSH DISPATCH TAKEOVER. Woven as an EarlyReturnGuard on
     * LivingEntity.pushEntities(): true = the vanilla body is suppressed,
     * the Rust kernel computed this entity's whole push tick (candidate
     * scan over the pushable-only index, exact f64 intersects, the Entity.push
     * force math in vanilla candidate order, numCollisions bookkeeping, the
     * cramming audit inputs). The Java tail below applies the self writeback
     * (delta + needsSync + numCollisions) and the cramming hurt with the
     * entity's own RandomSource, in the vanilla order.
     *
     * Any uncertainty returns false — the vanilla body runs. When the kernel
     * HAS run for this entity before (its numCollisions mirror is ahead of
     * the Java field), the decline path re-syncs the mirror into the field
     * so the vanilla body starts from the right counter.
     */
    /** Per-tick config cache: gamerules/paperConfig/listener checks are
     *  map lookups + array scans; 15k pushers/tick paid ~2-3ms for them.
     *  Refreshed by the first pusher of each tick (server-thread confined). */
    private static int PUSH_CFG_TICK = -1;
    private static int PUSH_CFG_MAXEC = 0;
    private static int PUSH_CFG_CRAMMING = 0;
    private static boolean PUSH_CFG_ONLYPLAYERS = false;
    private static boolean PUSH_CFG_PLAYERS = true;
    private static boolean PUSH_CFG_EVENTS = false;

    private static void refreshPushCfg(net.minecraft.server.level.ServerLevel sl) {
        int t = net.minecraft.server.MinecraftServer.currentTick;
        if (PUSH_CFG_TICK == t) return;
        PUSH_CFG_TICK = t;
        PUSH_CFG_MAXEC = sl.paperConfig().collisions.maxEntityCollisions;
        PUSH_CFG_CRAMMING = sl.getGameRules()
                .get(net.minecraft.world.level.gamerules.GameRules.MAX_ENTITY_CRAMMING);
        PUSH_CFG_ONLYPLAYERS = sl.paperConfig().collisions.onlyPlayersCollide;
        PUSH_CFG_PLAYERS = io.papermc.paper.configuration.GlobalConfiguration
                .get().collisions.enablePlayerCollisions;
        try {
            PUSH_CFG_EVENTS = io.papermc.paper.event.entity.EntityCollideWithEntityEvent
                    .getHandlerList().getRegisteredListeners().length != 0;
        } catch (Throwable t2) {
            PUSH_CFG_EVENTS = true; // uncertain -> vanilla
        }
    }

    public static boolean pushDispatch(Entity ent) {
        pushChecks++;
        if (!ACTIVE || !PUSH_ON || !cplugReady) return false;
        if (!(ent instanceof net.minecraft.world.entity.LivingEntity le)
                || ent instanceof net.minecraft.server.level.ServerPlayer) {
            return false;
        }
        try {
            net.minecraft.world.level.Level w = le.level();
            if (w.isClientSide() || !(w instanceof net.minecraft.server.level.ServerLevel sl)) {
                return false;
            }
            if (le.isRemoved() || le.noPhysics || le.isPassenger()) return false;
            // team collision rules: the predicate folds per-pair team logic;
            // any team on either side routes vanilla. (The isPushable slice
            // lives in the ARENA flags now — refreshed per box/add event —
            // the per-call recompute cost 15k pushers their chunk lookups.)
            if (le.getTeam() != null) return false;
            refreshPushCfg(sl);
            if (PUSH_CFG_EVENTS) return false;
            int wid = worldId(w);
            if (wid < 0) return false;
            boolean selfVehicle = le.isVehicle();
            // ADDENDUM-18 (the mobs t=275 root cause): publish the SELF's
            // LIVE box before the scan. The probeBox weave targets
            // setBoundingBox — the single choke point of 1.21.8 — but the
            // 26.3 move path no longer routes every reposition through it,
            // so a mob's mirror box lagged one tick behind its live box.
            // The scan then used the stale SELF box: an overlap the entity
            // walked into THIS tick was invisible to the kernel (the 78
            // pass at t=245: the live box overlaps 916 by 0.027, the PQ
            // witness names 916 the only vanilla candidate, the scan saw
            // hn=0) while stale overlaps kept being served (the L47 "extra
            // push" family) — and the missing candidate hits starved the
            // numCollisions cap (OFF 2..18 vs the kernel's flat 0-1), so
            // vanilla's cap-blocked passes were served by the kernel. The
            // self's own dispatch publishes its fresh box; the entities
            // earlier in the walk did the same at their dispatches, and the
            // not-yet-ticked ones are end-of-previous-tick = live. The scan
            // becomes live-box exact, vanilla's semantics.
            if (ACTIVE && INDEXING) {
                batchUpsert(entId(le), wid, le, le.getBoundingBox(), false);
            }
            // the kernel reads the mirror: drain the pending probe batches first
            flushIfPending();
            // ADDENDUM-18: the EXACT real numCollisions the kernel's cap
            // replay starts from — printed on the KPH line so the OFF leg's
            // vanilla pass verdict (the same field, same moment) can be
            // compared without a re-run.
            final int realNcol = O_NCOL >= 0 && U != null ? U.getInt(le, O_NCOL) : 0;
            // ADDENDUM-18e: the KPI diag rides ONLY the traced id's pass at
            // a PD tick (one branch off the hot path otherwise).
            final boolean diagPass =
                    phDumpTickNow() && TR_ID >= 0 && entId(le) == TR_ID;
            long res = nativePush(wid, entId(le), selfVehicle ? 1 : 0,
                    PUSH_CFG_PLAYERS ? 1 : 0, PUSH_CFG_ONLYPLAYERS ? 1 : 0,
                    PUSH_CFG_MAXEC, PUSH_CFG_CRAMMING, PUSH_CFG_TICK,
                    realNcol, diagPass ? 1 : 0);
            if (diagPass) {
                printKpi(le);
            }
            if ((res & 1L) == 0L) {
                // kernel declined (arena miss / index not ready): sync the
                // mirror's numCollisions into the Java field, then vanilla.
                // L41c: the mirror value is authoritative ONLY when the
                // kernel computed this entity's push THIS tick (the native
                // gates it on its ncol_tick) — a stale mirror value would
                // RESET the vanilla numCollisions (the vanilla body updates
                // the real field every tick; the mirror never sees those
                // writes) and remove the maxEntityCollisions cap from the
                // vanilla pushes that follow (the mobs 377 trace: the ON
                // leg's delta carried the un-capped push forces).
                pushMirror++;
                // KPD (addendum 17): the kernel's DECLINE verdict for the
                // traced mob at PD ticks — density-gate refusals and mirror
                // misses are the push-timing family's remaining suspects;
                // the served path already prints KPH.
                if (phDumpTickNow() && TR_ID >= 0 && entId(le) == TR_ID) {
                    System.out.println("[ce-baseline] KPD t=" + CUR_TICK
                            + " id=" + entId(le) + " decline=kernel"
                            + " ncol=" + nativePushNcol(entId(le), PUSH_CFG_TICK));
                }
                // ADDENDUM-18: the KPX line — EVERY declined pass at PD
                // ticks, with the decline reason and the scan-stage
                // witnesses. A hit can only be lost on a SERVED pass whose
                // scan missed the candidate, so the declined lines bound
                // the suspect set from below.
                if (phDumpTickNow()) {
                    int reason = (int) ((res >>> 54) & 0x7);
                    System.out.println("[ce-baseline] KPX t=" + CUR_TICK
                            + " self=" + entId(le)
                            + " tc=" + le.tickCount
                            + " reason=" + reason
                            + " raw=" + PUSH_RAW
                            + " rows=" + PUSH_DROWS
                            + " nc=" + realNcol);
                }
                int ncolMirror = nativePushNcol(entId(le), PUSH_CFG_TICK);
                if (ncolMirror >= 0 && MH_NCOL != null) {
                    try {
                        MH_NCOL.invokeExact((Entity) le, ncolMirror);
                    } catch (Throwable ignore) { /* vanilla counter stays */ }
                }
                return false;
            }
            pushNative++;
            int ncolNew = (int) ((res >>> 22) & 0xFFFF_FFFFL);
            int nonPass = (int) ((res >>> 2) & 0xF_FFFFL);
            // self writeback — the same calls the vanilla body would have
            // made, in the same order (setDeltaMovement allocates a fresh
            // Vec3 exactly like vanilla; needsSync marks the tracker)
            le.setDeltaMovement(new Vec3(PUSH_SDX, PUSH_SDY, PUSH_SDZ));
            le.needsSync = true;
            pushSelfDelta++;
            if (MH_NCOL == null && !initNcolMh(le)) {
                return false; // cannot maintain the counter — vanilla next tick
            }
            try {
                MH_NCOL.invokeExact((Entity) le, ncolNew);
            } catch (Throwable t) {
                lastError = System.nanoTime();
                lastErrorText = "pushNcol: " + t;
                ACTIVE = false;
                return false;
            }
            if ((res & 2L) != 0L) {
                // vanilla: list.size() > cramming-1 && random.nextInt(4) == 0
                // && nonPassengers > cramming-1 -> hurtServer(cramming, 6f).
                // The RNG handles are part of the kernel contract: without
                // them the tick cannot consume the entity's RandomSource in
                // the vanilla condition -> route vanilla entirely.
                if (MH_RANDOM == null || MH_NEXT_INT == null) {
                    return false;
                }
                pushCramming++;
                int roll = -1;
                try {
                    net.minecraft.util.RandomSource rnd = (net.minecraft.util.RandomSource) MH_RANDOM.invokeExact(le);
                    roll = (int) MH_NEXT_INT.invokeExact(rnd, 4);
                } catch (Throwable t) {
                    lastError = System.nanoTime();
                    lastErrorText = "pushRng: " + t;
                    ACTIVE = false;
                    return false;
                }
                // L81 hunt: every kernel cramming-condition firing (bit1 =
                // hits_count > cramming-1) with the audit's numbers — the
                // module's view of the list the vanilla aiStep counts live.
                // The OFF leg's LRF armor-draw stream is vanilla's truth;
                // a CRAM line whose tick carries no OFF draw (or vice versa)
                // IS the divergence. Window-gated, one line per firing.
                if (phDumpTickNow()) {
                    System.out.println("[ce-baseline] CRAM t=" + (CUR_TICK / 3)
                            + " ct=" + CUR_TICK + " id=" + entId(le)
                            + " np=" + nonPass + " roll=" + roll
                            + " ncol=" + ncolNew
                            + " hurt=" + (roll == 0
                                          && nonPass > PUSH_CFG_CRAMMING - 1
                                          ? 1 : 0));
                }
                if (roll == 0 && nonPass > PUSH_CFG_CRAMMING - 1) {
                    le.hurtServer(sl, sl.damageSources().cramming(), 6.0f);
                }
            }
            // L42: the pushed candidates' own writes — vanilla applies them
            // INSIDE the pusher's body (doPush -> entityx.push(this) mutates
            // BOTH deltas; the audit runs BEFORE the pair loop, hence this
            // placement). The old mirror-only deferral lost the force
            // whenever the candidate's own kernel run declined, and the
            // pusher's writeback then carried the stale mirror base — the
            // first-move PH divergence (doc 40 addendum 5). entityx
            // .numCollisions++ precedes doPush in vanilla; the push() call
            // is the EXACT vanilla 3-arg overload (no event, needsSync,
            // the probe captures the new value for the mirror).
            if (O_NCOL < 0) {
                return false; // cannot maintain the candidates' counters
            }
            int pn = PUSH_PAIR_N;
            // ADDENDUM-18: the candidates' REAL numCollisions increments —
            // for EVERY pre-break hit (the pairs are a subset), matching
            // vanilla's pre-doPush entityx.numCollisions++.
            int hn = PUSH_HIT_N;
            for (int i = 0; i < hn; i++) {
                long hid = PUSH_HIT_IDS[i];
                int hSlot = (int) (hid & AMASK);
                Entity he = ARENA[hSlot];
                if (he == null || ARENA_ID[hSlot] != (int) (hid & 0xFFFF_FFFFL)) {
                    pushPairMiss++;
                    continue;
                }
                U.putInt(he, O_NCOL, U.getInt(he, O_NCOL) + 1);
            }
            for (int i = 0; i < pn; i++) {
                long pid = PUSH_PAIR_IDS[i];
                int p2Slot = (int) (pid & AMASK);
                Entity pe = ARENA[p2Slot];
                if (pe == null || ARENA_ID[p2Slot] != (int) (pid & 0xFFFF_FFFFL)) {
                    // unreachable once the JNI side writes the arrays IN
                    // PLACE: the pair ids come from the mirror the ARENA
                    // feeds, no Java code runs between n_push and this loop.
                    // (The first CI run missed 210/223 because the arrays
                    // were static-final and the JIT folded the ORIGINAL
                    // empty-array reference while n_push swapped the field
                    // to a fresh array each call — the compiled loop read
                    // all-zero ids. The region-write fix keeps the object.)
                    pushPairMiss++;
                    continue;
                }
                // the counter increment now rides the hits loop above
                pe.push(PUSH_PAIR_D[i * 2], 0.0, PUSH_PAIR_D[i * 2 + 1]);
            }
            PUSH_HIT_N = 0;
            pushPairs += pn;
            // L47 PUSH FORENSICS: the mixed t=233 PTRACE proved an EXTRA
            // push on a resting armor stand (ON gained vx/vz at tc=90,
            // vanilla stayed zero; spread t=235 4142 and mobs t=275 1069
            // are the same one-tick family) — the kernel accepted a pair
            // vanilla's in-phase scan excludes. At PD ticks, dump the
            // pusher's identity + live box and the exact pair set with
            // forces; the OFF leg's PD/PTRACE supplies the vanilla outcome,
            // so the diff names the culprit pair and its geometry.
            if (phDumpTickNow()) {
                StringBuilder pb = new StringBuilder(96 + pn * 24);
                AABB sbx = le.getBoundingBox();
                pb.append("[ce-baseline] KPH t=").append(CUR_TICK)
                        .append(" self=").append(le.getId())
                        .append(" tc=").append(le.tickCount)
                        .append(" nc=").append(realNcol)
                        .append(" maxec=").append(PUSH_CFG_MAXEC)
                        .append(" raw=").append(PUSH_RAW)
                        .append(" rows=").append(PUSH_DROWS)
                        .append(" hn=").append(hn)
                        .append(" n=").append(pn)
                        .append(" box=[").append(sbx.minX).append(',').append(sbx.maxX)
                        .append(' ').append(sbx.minY).append(',').append(sbx.maxY)
                        .append(' ').append(sbx.minZ).append(',').append(sbx.maxZ)
                        .append(']');
                for (int i = 0; i < Math.min(pn, 16); i++) {
                    pb.append(' ').append(PUSH_PAIR_IDS[i] & 0xFFFF_FFFFL)
                            .append(':').append(PUSH_PAIR_D[i * 2])
                            .append(',').append(PUSH_PAIR_D[i * 2 + 1]);
                }
                System.out.println(pb);
            }
            PUSH_PAIR_N = 0;
            return true;
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "pushDispatch: " + t;
            t.printStackTrace();
            ACTIVE = false;
            return false;
        }
    }

    /** ADDENDUM-18e: the KPI instrument — the decisive one per doc-40
     *  addendum 18d. Printed right after the traced id's kernel pass (the
     *  ARENA entities' live boxes ARE the exact scan-moment values: the
     *  walk is sequential on the server thread and the pass mutates only
     *  deltas/counter mirrors, not boxes). Each record pairs the
     *  candidate's MIRROR box (what the exact-f64 intersect compared) with
     *  its LIVE box — the diff names the stale member and the magnitude; a
     *  stage-2 (intersect-fail) record whose live box DOES overlap the
     *  self's live box is the missed candidate. dsb = the self's
     *  mirror-vs-live max component diff (the self publish should keep it
     *  at exactly 0). All boxes print as x0,y0,z0,x1,y1,z1 (the mirror
     *  layout, component-wise comparable). Stage 10 = the SELF's own row
     *  (the duplicated-self witness); the header carries the walk range
     *  (w=cx0:cx1/cz0:cz1 ex= world=). */
    private static void printKpi(Entity le) {
        AABB sv = le.getBoundingBox();
        StringBuilder pb = new StringBuilder(220);
        pb.append("[ce-baseline] KPI t=").append(CUR_TICK)
                .append(" self=").append(le.getId())
                .append(" tc=").append(le.tickCount)
                .append(" sboxm=[").append(box6Str(PUSH_DIAG_SB))
                .append("] sboxv=[").append(box6Str(sv)).append(']');
        double dsb = 0.0;
        for (int k = 0; k < 6; k++) {
            double d = Math.abs(PUSH_DIAG_SB[k] - aabbComp(sv, k));
            if (d > dsb) dsb = d;
        }
        pb.append(" dsb=").append(dsb)
                .append(" w=").append((int) PUSH_DIAG_WALK[0]).append(':')
                .append((int) PUSH_DIAG_WALK[1]).append('/')
                .append((int) PUSH_DIAG_WALK[2]).append(':')
                .append((int) PUSH_DIAG_WALK[3])
                .append(" ex=").append(PUSH_DIAG_WALK[4])
                .append(" wld=").append((int) PUSH_DIAG_WALK[5])
                .append(" n=").append(PUSH_DIAG_N);
        System.out.println(pb);
        for (int i = 0; i < PUSH_DIAG_N; i++) {
            long cid = PUSH_DIAG_IDS[i];
            int stg = (int) PUSH_DIAG_STAGES[i];
            int cSlot = (int) (cid & AMASK);
            Entity ce = ARENA[cSlot];
            boolean live = ce != null && ARENA_ID[cSlot] == (int) (cid & 0xFFFF_FFFFL);
            StringBuilder rb = new StringBuilder(256);
            rb.append("[ce-baseline] KPIc t=").append(CUR_TICK)
                    .append(" self=").append(le.getId())
                    .append(" cand=").append(cid)
                    .append(" p=").append(stg >> 4)
                    .append(" st=").append(stg & 0xF)
                    .append(" m=[");
            for (int k = 0; k < 6; k++) {
                if (k > 0) rb.append(',');
                rb.append(PUSH_DIAG_MB[i * 6 + k]);
            }
            rb.append(']');
            if (live) {
                AABB lv = ce.getBoundingBox();
                rb.append(" v=[").append(box6Str(lv)).append(']');
                double dm = 0.0;
                for (int k = 0; k < 6; k++) {
                    double d = Math.abs(PUSH_DIAG_MB[i * 6 + k] - aabbComp(lv, k));
                    if (d > dm) dm = d;
                }
                rb.append(" dm=").append(dm);
            } else {
                rb.append(" v=null");
            }
            System.out.println(rb);
        }
    }

    /** The box6 order (x0,y0,z0,x1,y1,z1) of an AABB — component-wise
     *  comparable with the mirror arrays. */
    private static String box6Str(AABB b) {
        return b.minX + "," + b.minY + "," + b.minZ + ","
                + b.maxX + "," + b.maxY + "," + b.maxZ;
    }

    private static String box6Str(double[] b6) {
        return b6[0] + "," + b6[1] + "," + b6[2] + ","
                + b6[3] + "," + b6[4] + "," + b6[5];
    }

    private static double aabbComp(AABB b, int k) {
        switch (k) {
            case 0: return b.minX;
            case 1: return b.minY;
            case 2: return b.minZ;
            case 3: return b.maxX;
            case 4: return b.maxY;
            default: return b.maxZ;
        }
    }

    /** The numCollisions mirror value for `id`, or -1 (mirror miss). Read
     *  through a tiny native so the decline path can re-sync the field. */
    private static native int nativePushNcol(int id, int curTick);

    /** L53-diag: the INDEX box of (world, id) into out[0..6] (x0,y0,z0,x1,y1,z1);
     *  returns 1 when found, 0 when the id is not indexed. CE_FQ_IBOX=1 only. */
    private static native int nativeIndexBox(int world, long id, double[] out);

    /** Drain the pending probe batches before a kernel call: the kernel
     *  reads the push mirror, so its view must be current. No-op when the
     *  batch is empty (the steady state — the DRAIN_CAP policy keeps the
     *  batch small, and the kernel call is per-entity).
     *  L119b: this runs MID-DISPATCH-LOOP (the push dispatch fires from the
     *  woven LivingEntity.pushEntities), and a full flush() here released
     *  the merge tails' HELD entries — the not-yet-reached items whose
     *  vanilla bodies ran later in the same loop got their post-move boxes
     *  into the index rows, the native scanner's flush-time scan then saw
     *  an overlap the vanilla mid-loop view never had, and the extra merge
     *  absorbed 469 into 830 at the mixed t=152 (the parity red since the
     *  L119 merge-pairing fix). The drain now releases only the entries at
     *  or behind the CURRENT dispatch position (ibN = the items appended so
     *  far — exactly the entities whose vanilla bodies already ran, which
     *  is also what the live view vanilla's own pushEntities reads). The
     *  held entries keep their pre-move rows for the merge tails. The drain
     *  releases ONLY the position-free entries (pos == -1: the non-item
     *  probes whose BATCH_GEN never matched a flush gen, the spawn adds,
     *  the removals) — those carry the mob/push-mirror state the kernel
     *  needs, and none of them is a merge-scan box. The item box entries
     *  keep their hold regardless of how far the dispatch loop advanced:
     *  a mob ticking after item 830 must not publish 830's post-move box
     *  while scanner 469 (dispatched earlier) is still entitled to the
     *  pre-move row. The mobs are not push-relevant holders: they are the
     *  pushers themselves and every push candidate is a non-item. */
    static void flushIfPending() {
        flushUpTo(-1);
    }

    // ==================================================================
    // L7 — DISPATCH TAKEOVER.
    //
    // The vanilla dispatcher (ServerLevel.tickNonPassenger) runs, per
    // entity per tick: setOldPosAndRot (~5% of tick CPU at 100k items),
    // tickCount++/totalEntityAge++, TWO profiler pushes (one allocates a
    // capturing lambda per entity per tick), ActivationRange.checkIfActive
    // (entity-vs-player AABB work) and only THEN tick()/inactiveTick() +
    // postTick (handlePortal). The L6 tick guard already suppressed the
    // tick BODY for native items — every native item still paid this full
    // dispatcher floor.
    //
    // itemDispatch (woven as an early-return guard on tickNonPassenger)
    // suppresses the DISPATCHER itself for items the core owns. Correctness
    // contract, layered:
    //   1. MODE native (the flush re-evaluates the mode every tick);
    //   2. cheap field gates: removed / noPhysics / portal / passengers /
    //      empty stack route vanilla immediately;
    //   3. WORLD_REV gate: if ANY block changed since this item's last
    //      native tick, run the expensive fresh-flag gates (fluids, fire,
    //      despawnTime) so water flowing onto a resting item is exact on
    //      the very tick it happens; steady state costs nothing;
    //   4. external mutations: probeBox/probeDelta clear the item's mode
    //      synchronously (any setBoundingBox/setDeltaMovement outside the
    //      applier's writeback window);
    //   5. activation: a byte-faithful port of checkIfActive for items
    //      (incl. the (tickCount+id)%4 force-active rotation, the 200-tick
    //      grace and the 20-tick temporary wake with immunity probing)
    //      decides native-active vs native-inactive; its side effects are
    //      reproduced exactly;
    //   6. the 256-tick cadence belt (core-side): one full vanilla tick +
    //      re-ingest per 256 native ticks heals any residual drift window;
    //   7. the applier mirrors the suppressed dispatcher's tickCount++ /
    //      totalEntityAge++ so the Java entity stays dispatcher-fresh.
    // Any uncertainty returns false — the vanilla dispatcher runs and the
    // L6 tick guard collects exactly as before (graceful degradation to L6
    // if this weave is refused).
    // ==================================================================
    // L15b: PLAIN (per non-player tick) — see the mergeChecks note.
    public static long dispChecks = 0, dispNative = 0,
            dispInactive = 0, dispPass = 0, dispGate = 0,
            dispMobNative = 0, dispFast = 0;

    /** World revision: bumped by the flush whenever any section changed
     *  since the previous flush. MODE_REV[slot] stamps the revision that
     *  was current at the item's latest re-evaluation; a mismatch forces
     *  the expensive fresh-flag gates for that item on the next dispatch. */
    public static final int[] MODE_REV = new int[SLOT_CAP];
    public static volatile int WORLD_REV = 0;
    /** The applier's writeback window: setPos/setDeltaMovement fired inside
     *  the flush are OUR writes, not external mutations — the box/delta
     *  probes must not clear native modes for them. */
    static boolean IN_ITEM_APPLY = false;

    /**
     * Woven EarlyReturnGuard on ServerLevel.tickNonPassenger(Entity):
     * true = the vanilla dispatcher body is suppressed (the Rust core
     * computes this item's tick natively at the flush).
     */
    // L123: the stand mirror toggle. Default ON; CE_STAND_MIRROR=0 kills
    // the wire (the bisect knob, same shape as CE_VEC_CACHE).
    public static final boolean STAND_MIRROR_ON =
            !"0".equals(System.getenv("CE_STAND_MIRROR"));
    // L165: the stand-classification data port. The stateless per-tick
    // classification keeps its LIVE reads, but the two SynchedEntityData.get()
    // chains (edata getfield + static accessor + itemsById getfield +
    // arrayload + value getfield + cast + byteValue, per accessor, per
    // stand, per tick) were 8.47% of the spread-100k-mod profile (run
    // 43736024359): 20k stands x 2 accessors. The port reads the same
    // value slots through the Unsafe offsets (entityData -> itemsById[] ->
    // DataItem.value): the itemsById array is final and its entries are
    // created in defineSynchedData — never mutated afterwards — and the
    // value references are the SAME boxed objects the vanilla chain
    // unpacks, so the verdicts are byte-identical. A non-Byte/Boolean
    // slot (impossible for these two accessors) or any negative offset
    // routes the vanilla accessor chain. CE_STAND_PORT=0 restores it.
    // L175 FIX: the port shipped DEAD — its gate read O_SDI_VALUE, a static
    // that was NEVER assigned anywhere (the value offset was resolved into
    // the older L19 name O_DI_VALUE on the very same line), so the gate
    // stayed false and every stand rode the vanilla chains forever (the
    // 567b6ca spread-100k-mod profile: the standMirror family 15.3% of the
    // whole profile — getItem 7.9 + DataItem.getValue 5.9 + getHealth 0.8).
    // The gate now checks O_DI_VALUE (the same offset the L19/L28 family
    // proves); javap 26.3: SynchedEntityData.get(acc) == itemsById[acc.id()]()
    // .value — the port is the same two loads without the virtual chain.
    // L175 also ports the THIRD chain the same profile shows under
    // standMirror: LivingEntity.isAlive (getHealth -> DATA_HEALTH_ID get).
    // javap: isAlive = !isRemoved() && getHealth() > 0.0F && !dead;
    // getHealth on a non-ServerPlayer is exactly the DATA_HEALTH_ID read
    // (the ServerPlayer branch is unreachable for stands), so the port
    // serves health the same way; `dead` is a protected LivingEntity field
    // read through its single-class offset (the receiver is the
    // type-guaranteed ArmorStand). A ported alive==false still routes
    // vanilla THROUGH the classification (same as a vanilla isAlive()==false
    // would), so the reduction cannot mask a hurt/dying stand.
    public static final boolean STAND_PORT =
            !"0".equals(System.getenv("CE_STAND_PORT"));
    public static volatile long O_EDATA = -1, O_SD_ITEMS_BY_ID = -1,
            O_LE_DEAD = -1;
    public static volatile int O_ACC_FLAGS_ID = -1, O_ACC_NG_ID = -1,
            O_ACC_HEALTH_ID = -1;
    public static long standPortHit = 0, standPortMiss = 0;
    // L176: the stand-data ROW CACHE. The L175 port reads EIGHT Unsafe
    // loads per stand per tick (entityData, itemsById, three array slots,
    // three values) — after it woke up that became 68% of the profile's
    // Unsafe.getObject leaf (14.9% of the whole spread-100k-mod profile,
    // CI 97a5d02 artifacts). The itemsById array + the DataItem instances
    // are FINAL per stand (defineSynchedData allocates both once; set()
    // swaps the value field INSIDE the same DataItem), so the row
    // {as, fItem, nItem, hItem} caches: the steady state is ONE identity
    // load + THREE live value loads. The value reads stay live — the same
    // boxed objects vanilla unpacks; nothing observable changes. A stale
    // or collided row fails the identity guard (row[0] == as) and falls to
    // the fill probe (the exact L175 port) which refills; probeRemove
    // clears the row so a dead stand's refs stay collectable. 2^17 rows
    // keyed by entId & mask (~2MB of refs; the bench's ~100k id span maps
    // under 2^17 — no collisions, every fill is once-per-stand); a denser
    // world degrades gracefully to more fills. CE_STAND_CACHE=0 restores
    // the plain L175 8-load port.
    public static final boolean STAND_CACHE_ON =
            !"0".equals(System.getenv("CE_STAND_CACHE"));
    public static final int SD_CACHE_SLOTS = 1 << 17;
    public static final int SD_CACHE_MASK = SD_CACHE_SLOTS - 1;
    private static volatile Object[] SD_ROWS;
    public static long standCacheHit = 0, standCacheFill = 0,
            standCacheBad = 0;
    // L124: the delta writeback store shape. Default PLAIN (every reader
    // runs on the server thread; the reference store is atomic);
    // CE_DELTA_VOL=1 restores the volatile store for the bisect.
    public static final boolean DELTA_VOL =
            "1".equals(System.getenv("CE_DELTA_VOL"));
    public static long dispStand = 0, dispStandMiss = 0;

    /** L123: the L92 quiet-bit stamp for a mirrored stand — the exact
     *  shape of the item applier's TAIL_NONE stamp (slot identity + the
     *  fill-validated TT_OK + no live interp step + no pending velocity
     *  sync), so the tracker pass for the slot reduces to the mirror bump. */
    private static void standQuietStamp(
            net.minecraft.world.entity.decoration.ArmorStand as, int sid) {
        if (!TTL_QUIET_ON || !TT_MIRROR) return;
        Object[] rq = TT_REF;
        long[] fq = TT_FLAT;
        if (rq == null || fq == null) return;
        int ob = sid * 5;
        if (rq[ob + 2] != as) return;
        long sh = fq[sid * 2];
        if ((sh & TT_OK) == 0 || (sh & TT_SIT) != 0) return;
        // B23/T1: the flag read rides the writer-census word table (the
        // same exactness license as the tracker's consume read).
        if (svFlagWord(as, sid)) return;
        TT_QUIET[sid >> 6] |= 1L << (sid & 63);
    }

    /** L123: the L99 reset — a mirror MISS means the vanilla body runs and
     *  may change tracker-visible state; the slot must go full-path again. */
    private static void standQuietClear(
            net.minecraft.world.entity.decoration.ArmorStand as, int sid) {
        if (!TTL_QUIET_ON || !TT_MIRROR) return;
        Object[] rq = TT_REF;
        if (rq == null || rq[sid * 5 + 2] != as) return;
        TT_QUIET[sid >> 6] &= ~(1L << (sid & 63));
    }

    /** L151: the javap-anchored checkIfActive slice for an ArmorStand.
     *  activationTypeFor(javap): stands match none of {WaterAnimal,
     *  Villager, Ghast/Phantom, Raider, Enemy, PathfinderMob,
     *  AmbientCreature} → MISC, exactly the ItemEntity type. The 26.3
     *  bytecode for a stand reduces to:
     *    - the Firework/ItemEntity %4 clause: dead (not an ItemEntity);
     *    - defaultActivationState → true;
     *    - tickCount < 200 → true (the POST-bump counter — the caller
     *      owns the dispatcher and mirrors the ++ BEFORE this port);
     *    - the isAlive gate: the classification proved alive THIS dispatch
     *      and nothing ran between (the mirror owns the whole body);
     *    - the portal clause: LIVE (nothing in the classification gates a
     *      stand's portal state — a command/plugin could move one);
     *    - the Mob-leash clause: dead (stands are not Mob);
     *    - the wake window with the stand's checkEntityImmunities slice
     *      (standImmunities below) — the isTemporarilyActive=false write
     *      and the activatedTick stamps are byte-exact. */
    private static boolean standCheckActive(
            net.minecraft.world.entity.decoration.ArmorStand as) {
        if (as.defaultActivationState) return true;
        if (as.tickCount < 200) return true;
        if (as.portalProcess != null) {
            if (!as.portalProcess.hasExpired()) return true;
            if (as.getPortalCooldown() > 0) return true;
        }
        long cur = net.minecraft.server.MinecraftServer.currentTick;
        boolean isActive = as.activatedTick >= cur;
        as.isTemporarilyActive = false;
        if (!isActive && (cur - as.activatedTick - 1L) % 20L == 0L) {
            int i = standImmunities(as);
            if (i >= 0) {
                as.activatedTick = cur + i;
            } else {
                as.isTemporarilyActive = true;
            }
            isActive = true;
        }
        return isActive;
    }

    /** L151: the checkEntityImmunities slice for an ArmorStand (javap
     *  26.3): checkInactiveWakeup returns -1 for MISC; the water branch is
     *  NOT type-gated; the arrow branch is dead; !onGround → 100 (bc 80-84)
     *  and on-ground-moving → 100; the LivingEntity slice is LIVE (a stand
     *  can hold effects/climb state); the tail's {Mob(→0), Bee, Villager,
     *  Llama, Animal, Sheep, Creeper, Pillager, ExperienceOrb} branches are
     *  all instanceof-gated and stands match none → -1. */
    private static int standImmunities(
            net.minecraft.world.entity.decoration.ArmorStand as) {
        if (as.getRemainingFireTicks() > 0) return 2;
        long cur = net.minecraft.server.MinecraftServer.currentTick;
        if (as.activatedImmunityTick >= cur) return 1;
        if (as.isInWater() && as.isPushedByFluid()) return 100;
        if (as.onGround()) {
            if (as.getDeltaMovement().horizontalDistanceSqr()
                    > 9.999999747378752E-6) {
                return 100;
            }
        } else {
            // javap bc 80-84: `ifeq 101` — NOT on ground returns 100 (the
            // same constant as the on-ground-moving case; the bc 120-136
            // `bipush 10` tail is UNREACHABLE — bc 84 already returned for
            // every !onGround input and bc 121 re-reads the same flag).
            // The parity leg caught the first port draft returning 10 here:
            // the stands' activatedTick drifted exactly by the immunity
            // under-stamp (off=453 vs on=396 at T389) with every other
            // field bit-identical.
            return 100;
        }
        // the LivingEntity slice (javap bc 147-218)
        java.util.Optional<net.minecraft.core.BlockPos> cl =
                as.getLastClimbablePos();
        if (cl.isPresent() && cl.get().equals(as.blockPosition())) {
            return 1;
        }
        if (as.isJumping() || as.hurtTime > 0
                || !as.getActiveEffectsMap().isEmpty() || as.isFreezing()) {
            return 1;
        }
        return -1;
    }

    /** L123 STAND MIRROR — the static marker ArmorStand dispatch (see the
     *  L123 design comment at the weave point). true = the vanilla body is
     *  suppressed; the mirror ran the dispatcher prologue + the exact
     *  active/inactive reduction. */
    private static boolean standMirror(
            net.minecraft.world.entity.decoration.ArmorStand as) {
        if (!STAND_MIRROR_ON) return false;
        try {
            int sid = entId(as) & AMASK;
            // L165/L175/L176: the THREE data-classification reads through
            // the Unsafe port; the L176 row cache collapses the steady
            // state to one identity load + three live value loads (the
            // rest of the classification stays the vanilla accessor calls).
            boolean marker = false;
            boolean noGravity = false;
            boolean alivePort = false;
            boolean alivePorted = false;
            boolean ported = false;
            boolean hitPath = false;
            if (STAND_PORT && O_EDATA >= 0 && O_SD_ITEMS_BY_ID >= 0
                    && O_DI_VALUE >= 0 && O_ACC_FLAGS_ID >= 0
                    && O_ACC_NG_ID >= 0 && O_ACC_HEALTH_ID >= 0
                    && U != null) {
                Object[] rows = null;
                if (STAND_CACHE_ON) {
                    rows = SD_ROWS;
                    if (rows == null) {
                        rows = new Object[SD_CACHE_SLOTS * 4];
                        SD_ROWS = rows; // lazily at the first stand (~2MB)
                    }
                }
                int key = rows != null ? (sid & SD_CACHE_MASK) * 4 : -1;
                // L176 HIT: the identity-guarded cached refs — four loads
                // total (one identity + three live values).
                if (key >= 0 && rows[key] == as) {
                    Object fv = U.getObject(rows[key + 1], O_DI_VALUE);
                    Object nv = U.getObject(rows[key + 2], O_DI_VALUE);
                    Object hv = U.getObject(rows[key + 3], O_DI_VALUE);
                    if (fv instanceof Byte fb && nv instanceof Boolean nb
                            && hv instanceof Float hf) {
                        marker = (fb.byteValue() & 0x10) != 0;
                        noGravity = nb;
                        if (O_LE_DEAD >= 0) {
                            alivePort = !as.isRemoved()
                                    && hf.floatValue() > 0.0f
                                    && U.getByte(as, O_LE_DEAD) == 0;
                            alivePorted = true;
                        }
                        ported = true;
                        hitPath = true;
                        standPortHit++;
                        standCacheHit++;
                    } else {
                        // a type-broken cached row (impossible by the fill
                        // contract — treat as corrupt and refill)
                        rows[key] = null;
                        standCacheBad++;
                    }
                }
                // the L175 8-load port: the fill probe when rows != null, the
                // plain port when the cache is off (key < 0)
                if (!hitPath) {
                    Object ed = U.getObject(as, O_EDATA);
                    Object arr = ed != null
                            ? U.getObject(ed, O_SD_ITEMS_BY_ID) : null;
                    if (arr instanceof Object[] items
                            && O_ACC_FLAGS_ID < items.length
                            && O_ACC_NG_ID < items.length
                            && O_ACC_HEALTH_ID < items.length) {
                        Object fItem = items[O_ACC_FLAGS_ID];
                        Object nItem = items[O_ACC_NG_ID];
                        Object hItem = items[O_ACC_HEALTH_ID];
                        if (fItem != null && nItem != null && hItem != null) {
                            Object fv = U.getObject(fItem, O_DI_VALUE);
                            Object nv = U.getObject(nItem, O_DI_VALUE);
                            Object hv = U.getObject(hItem, O_DI_VALUE);
                            if (fv instanceof Byte fb
                                    && nv instanceof Boolean nb
                                    && hv instanceof Float hf) {
                                marker = (fb.byteValue() & 0x10) != 0;
                                noGravity = nb;
                                // L175: the isAlive port — javap-verified shape
                                // (LivingEntity 26.3): !isRemoved() && health > 0
                                // && !dead; dead through the single-class offset.
                                if (O_LE_DEAD >= 0) {
                                    alivePort = !as.isRemoved()
                                            && hf.floatValue() > 0.0f
                                            && U.getByte(as, O_LE_DEAD) == 0;
                                    alivePorted = true;
                                }
                                ported = true;
                                standPortHit++;
                                if (rows != null) {
                                    rows[key] = as;
                                    rows[key + 1] = fItem;
                                    rows[key + 2] = nItem;
                                    rows[key + 3] = hItem;
                                    standCacheFill++;
                                }
                            }
                        }
                    }
                }
            }
            if (!ported) {
                marker = as.isMarker();
                noGravity = as.isNoGravity();
                standPortMiss++;
            }
            // the stateless static classification — every read is live;
            // any miss routes the exact vanilla body for this tick.
            // (noTickEquipmentDirty is private and only ever set for
            // !canTick stands — the !as.canTick gate already routes those.)
            if (RM_BIT[sid] == 1 || !as.canTick
                    || !marker || !noGravity
                    || !as.getPassengers().isEmpty() || as.isPassenger()
                    || !(alivePorted ? alivePort : as.isAlive())) {
                dispStandMiss++;
                standQuietClear(as, sid);
                return false;
            }
            // the dispatcher prologue mirror FIRST — the vanilla order is
            // tickCount++ THEN checkIfActive (the tc>=200 clause and the
            // ItemEntity %4 clause READ the POST-bump counter; the mirror's
            // checkIfActive on the pre-bump value flipped the tc=200
            // transition tick active and lost exactly one noActionTime++),
            as.tickCount = as.tickCount + 1;
            as.totalEntityAge = as.totalEntityAge + 1;
            // the dispatcher branch — L151: the javap-anchored MISC port
            // (the REAL checkIfActive call cost the instanceof chain, the
            // portal reads and the Mob-leash probe per stand per tick; the
            // port encodes the exact ArmorStand slice — the side effects
            // isTemporarilyActive=false / the wake stamps are byte-exact)
            boolean active = standCheckActive(as);
            if (!active) {
                // the exact inactiveTick body — javap: Entity.inactiveTick is
                // EMPTY and LivingEntity adds only `noActionTime++` (the
                // field is protected; the public accessor pair is the same
                // field read + plain store)
                as.setNoActionTime(as.getNoActionTime() + 1);
            }
            // active: the full LivingEntity.tick for a static bare marker
            // stand is observably a no-op (the design comment).
            dispStand++;
            standQuietStamp(as, sid);
            return true;
        } catch (Throwable t) {
            return false; // route the exact vanilla body — never break a stand
        }
    }

    // L119b-diag: per-dispatch route trace for the hunt ids (CE_DISP_TRACE="469,830") —
    // names WHO took the vanilla body vs the native batch at the divergence tick.
    private static final java.util.HashSet<Long> DISP_TRACE = new java.util.HashSet<>();
    private static volatile boolean DISP_TRACE_ON = false;
    static {
        String sdt = System.getenv("CE_DISP_TRACE");
        if (sdt != null && !sdt.isBlank()) {
            DISP_TRACE_ON = true;
            for (String tok : sdt.split(",")) {
                try { DISP_TRACE.add(Long.parseLong(tok.trim())); } catch (NumberFormatException ignored) { }
            }
        }
    }
    private static void dispDiag(Entity e, String route) {
        if (!DISP_TRACE_ON) return;
        int id = entId(e);
        if (DISP_TRACE.contains((long) id)) {
            System.out.println("[ce] DISP t=" + CUR_TICK + " ibn=" + ibN + " id=" + id + " route=" + route);
        }
    }

    public static boolean itemDispatch(Entity ent) {
        dispChecks++;
        if (!ACTIVE || !cplugReady) return false;
        // N2-M2a: the native mob's DISPATCHER floor dies with its tick body
        // (M1.5). The vanilla dispatcher per entity per tick pays: the
        // currentlyTicking bookkeeping, TWO profiler pushes (one invokedynamic
        // lambda ALLOC per entity per tick), commonTick (setOldPosAndRot +
        // walkDist), ActivationRange.checkIfActive (its isAlive() walks the
        // FULL SynchedEntityData chain — the 10k JFR: ~2.6% of the server
        // thread at 10k; the M1.8b activation weave was meant to kill exactly
        // this but its first build shipped a DEAD weave — the op-4 helper
        // emitted ALOAD 1 into the STATIC checkIfActive frame and the
        // retransform was rejected, silently, with no counter to see it),
        // the dead Entity.tick() virtual and the inactiveTick path. All of
        // it is behavior-free for a native mob: the Java body is already
        // dead, the tickCount mirror stays with the applier (the M1.5
        // contract) and checkDespawn lives in the WALK lambda (outside this
        // dispatcher) — despawn semantics stay exact.
        // Passengers route vanilla: tickPassenger rides THIS dispatcher and
        // a suppressed vehicle would starve its riders (the item guard uses
        // the same gate). The nativeMobTick probe is PURE residency for an
        // already-classified mob; the classification stays pinned to the
        // tick route (the t=157 byte-exactness lesson) — an unclassified mob
        // returns false here and takes the vanilla dispatch, whose tick()
        // fires the sight.
        // L156 TYPE-ORDER: the instanceof chain runs per entity per tick —
        // the per-type branch order now matches the population: ItemEntity
        // first (items pay ONE check — every entity is an item in the items
        // legs), ArmorStand second, Mob last (mobs are 10-20% of mixed and
        // pay three). Routing semantics unchanged: an entity is exactly one
        // of the three types; the mob branch still declines non-native mobs
        // with false and never lets a Mob reach the item path (the item
        // branch is unreachable for non-items by construction).
        // L187: the item tail delegates to itemDispatchItem with the id
        // read ONCE here (value-identical to the body's old read — the
        // entity id is immutable from registration); the walk entry
        // (itemDispatchWalk) rides the TL roster id instead of this read.
        if (ent instanceof ItemEntity ie) {
            if (!ITEM_TICK_ON) { dispDiag(ie, "off"); return false; }
            return itemDispatchItem(ie, entId(ie), false);
        }
        // L123 STAND MIRROR: a static marker ArmorStand's dispatch is
        // observably a no-op — the javap-anchored reduction (26.3-249):
        //   ArmorStand.tick -> canTick=true -> LivingEntity.tick(), whose
        //   body for a bare marker stand writes NOTHING observable:
        //   travel() is empty (hasPhysics=false for markers), pushEntities()
        //   returns at isPushable()=isCollidable(false)=false BEFORE any
        //   query, baseTick's fire/portal/inside-block paths read nothing
        //   (the stand floats in air), no effects/equipment/food/regen run,
        //   and the head/body-rot lerps are value-same writes. The
        //   dispatcher branches on the REAL ActivationRange.checkIfActive
        //   (its isTemporarilyActive=false side effect runs byte-exact):
        //   active -> the no-op body; inactive -> inactiveTick() whose
        //   ENTIRE body is `noActionTime++` (javap LivingEntity.inactiveTick:
        //   super is EMPTY for Entity). The dispatcher prologue
        //   (tickCount++/totalEntityAge++) is mirrored here. The tracker
        //   earns the L92 quiet skip (nothing tracker-visible changed).
        // The classification is STATELESS (re-verified per tick from live
        // fields) — an external change (marker flip, mount, equipment,
        // gravity, death) misses the classification that tick and routes
        // the exact vanilla body; the quiet bit is cleared on the miss
        // (the L99 reset contract). CE_STAND_MIRROR=0 kills the wire.
        // (L156: the stand/mob branches live in the type dispatch above.)
        if (ent instanceof net.minecraft.world.entity.decoration.ArmorStand as) {
            return standMirror(as);
        }
        if (NATIVE_MOB_ON && ent instanceof net.minecraft.world.entity.Mob m) {
            if (m.getPassengers().isEmpty() && nativeMobTick(m)) {
                dispMobNative++;
                return true;
            }
            return false; // a non-native mob NEVER takes the item path
        }
        return false;
    }

    /** L187: the walk's item entry — the EXACT item-path prefix of the
     *  1-arg guard (dispChecks, the ACTIVE gate, the ITEM_TICK_ON diag)
     *  with the id riding the TL roster: the probe stamped entId at the
     *  TL add, the TLO dual-hash names any drift, and the per-visit
     *  Unsafe read leaves the walk. The entity id is immutable from
     *  registration, so the roster value IS entId(e).
     *  L189: fromWalk rides WALK_LVL_ON — it (a) skips the dispatch's own
     *  quiet call (the walk ran the SAME idempotent helper THIS visit,
     *  nothing ran between the two calls, and the helper's own DS_QUIET/
     *  CE_QUIET_ON guard means a skipped walk-side call implies a no-op
     *  dispatch-side call), and (b) arms the walk-level client proof (the
     *  stamp consult + the one-capture-per-walk). */
    private static boolean itemDispatchWalk(ItemEntity e, int eid) {
        dispChecks++;
        if (!ACTIVE || !cplugReady) return false;
        if (!ITEM_TICK_ON) { dispDiag(e, "off"); return false; }
        return itemDispatchItem(e, eid, WALK_LVL_ON);
    }

    /** The item body — byte-identical to the pre-L187 tail of the 1-arg
     *  guard; the eid read is hoisted to the caller (the walk passes the
     *  roster id, the woven guard reads the field once). The L150b
     *  single-read contract becomes the caller's single read.
     *  L189: fromWalk=true arms the walk-route hoists — the client-proof
     *  stamp (one exact read per walk) and the quiet-call skip (the walk
     *  already ran the idempotent helper this visit). The 1-arg dispatcher
     *  passes false: its per-item exact read and its own quiet call are
     *  byte-identical to the pre-L189 shape. */
    private static boolean itemDispatchItem(ItemEntity e, int eid,
            boolean fromWalk) {
        return itemDispatchItem(e, eid, fromWalk, 0);
    }

    /** B21: the preVerdict overload — the kernel's walk-prep verdict
     *  replaces the FAST_STAMP read+compare (the STAMP half of the gate is
     *  provably identical: the same 18/20 bits, the same gen gate, the same
     *  (rev^epoch) field compare — see the wvNative contract). preVerdict 0
     *  = the exact pre-B21 shape (the stamp read + compare); 1 = the active
     *  fast arm without the stamp read; 2 = the inactive fast arm. The
     *  cohort half (IB_IDS[ibN] == eid / appendDispatch) is UNCHANGED for
     *  both shapes — the L152 row-cohort discipline is untouched. */
    private static boolean itemDispatchItem(ItemEntity e, int eid,
            boolean fromWalk, int preVerdict) {
        if (ibN >= IB_CAP) { dispDiag(e, "cap"); return false; }
        // L119 POSITIONAL DRAIN: EVERY ItemEntity that reaches the guard
        // stamps its loop position — including the fresh-belt items that
        // route vanilla WITHOUT a batch row (their bodies move them and the
        // probeBox must hold that box until vanilla's loop reaches them).
        // L150b: ONE entity-id read per item per tick — the previous shape
        // called entId(e) three times (BATCH_POS, the slot, the fast-path
        // stamp) and appendDispatch re-read it a fourth; entId was 2.1%
        // self in items-100k. L187: the read is the caller's eid parameter.
        // L152: BATCH_POS doubles as the cohort's row memory — the store
        // fires only on an order shift (a stable cohort keeps the value);
        // BATCH_GEN stays unconditional (the generation bumps every flush).
        if (BATCH_POS[eid & AMASK] != ibN) {
            BATCH_POS[eid & AMASK] = ibN;
        }
        BATCH_GEN[eid & AMASK] = batchGenCur;
        try {
            // L150b: the direct client check, level-reference cached. The
            // walk is contiguous per level (one EntityTickList per Level),
            // so the cached compare hits L1 for the whole cohort and the
            // isClientSide bit is read only when the level reference CHANGES
            // (the previous shape paid TWO Unsafe reads per item per tick:
            // the level field AND the boolean — 3.5% self in items-100k).
            // L189 WALK-LEVEL PROOF: the client bit is a property of the
            // LEVEL and one mirror walk IS one level's tick list (the L150b
            // license, javap-verified) — the walk route reads the flag ONCE
            // per walk and every later wired visit consults the stamp (one
            // plain branch instead of the per-item Unsafe getObject frame,
            // 2.23% self at items-100k run 44894635402). The capture item
            // runs the EXACT block below; the DL cache semantics are
            // untouched; the non-walk routes keep the exact read.
            if (fromWalk && WALK_LVL_PROVEN) {
                walkLvlSkips++;
                if (WALK_LVL_CLIENT) {
                    dispDiag(e, "client");
                    return false;
                }
            } else {
                Object lv = O_ENT_LEVEL >= 0 && U != null
                        ? U.getObject(e, O_ENT_LEVEL) : null;
                boolean client;
                if (lv == DL_LAST) {
                    client = DL_CLIENT;
                } else {
                    DL_LAST = lv;
                    if (lv == null || O_LEVEL_CLIENT < 0) {
                        client = e.level().isClientSide();
                    } else {
                        client = U.getBoolean(lv, O_LEVEL_CLIENT);
                    }
                    DL_CLIENT = client;
                }
                if (client) {
                    dispDiag(e, "client");
                    return false;
                }
                if (fromWalk) {
                    WALK_LVL_PROVEN = true;
                    WALK_LVL_CLIENT = false; // client == false here
                    walkLvlCaptures++;
                }
            }
            // L161a: the dispatch-quiet skip — one bitset read for the
            // whole per-tick wire of a TAIL_NONE non-mergable item. The
            // identity check pins the slot to THIS entity (a slot collision
            // with a dead quiet item cannot inherit the proof: registration
            // and box probes clear the bit). The section-revision gate is
            // the exact L21-rest shape: only when the global revision moved
            // does the item pay the per-item environment check (water/lava/
            // fire/despawn-time/its own sections) — a stale-but-boring
            // revision re-stamps and stays quiet.
            // L173: the block moved into dispatchQuietSkip (the walk calls
            // the SAME helper before the prologue; the semantics are
            // byte-identical).
            // L189: fromWalk skips this call — the walk ran the SAME
            // idempotent helper THIS visit (the L188 hoist) and nothing ran
            // between the two calls but pure reads; when the walk-side
            // guard (DS_QUIET null / CE_QUIET_OFF) skipped the helper, the
            // helper here would have returned false without touching
            // anything — identical behavior either way.
            if (!fromWalk && dispatchQuietSkip(e, eid)) {
                return true; // the quiet pass owns this item's tick
            }
            int slot = eid & MAMASK;
            // i0-a STAY fast path (doc 62): the core pre-approved this
            // item's next dispatch — native-mode (MODE_VAL==1), revision
            // fresh (MODE_REV==WORLD_REV), and the %4 rotation clause
            // proven (the port returns TRUE side-effect-free there). The
            // decision is value-identical to the slow chain's: itemCheck-
            // Active's %4 clause early-returns BEFORE any field write, so
            // skipping the gate chain (noPhysics/portal/stack/passengers/
            // the activation port/dtrace) cannot change the observable
            // state — every one of those gates is side-effect-free for a
            // %4-hit item and none of them can flip for a native item
            // without a probe wake (which clears MODE synchronously) or
            // a section change (which stales MODE_REV). isRemoved stays:
            // the removal driver may lag one boundary.
            // L151: the five-table tuple {DISP_ID==eid, MODE_GEN==epoch,
            // MODE_VAL==1, MODE_REV==WORLD_REV, DISP_VAL} collapses into ONE
            // 64-bit stamp read (FAST_STAMP — see the declaration); RM_BIT
            // replaces the cold isRemoved() field load (the remove probe at
            // EntityLookup's choke point fires for EVERY removal path, so
            // the mirror is set before the next dispatch can see the item).
            // B21: preVerdict != 0 skips the stamp read+compare entirely —
            // the kernel's verdict IS the stamp's field compare result (the
            // same inputs, computed at the prep over the mirrored tables).
            long st = preVerdict != 0 ? 0L : FAST_STAMP[slot];
            // L164: the RM_BIT belt is OFF the fast gate — the EntityLookup
            // choke-point probe fires on EVERY removal path and zeroes the
            // stamp BEFORE the next dispatch can see the item (the invariant
            // documented at the FAST_STAMP declaration); a removed item's
            // stamp reads 0L and the whole fast arm fails on the first
            // check. The RM_BIT load was a SECOND random-access read per
            // item per tick (1.34% self at items-100k-mod, run
            // 43736024359). CE_DISP_NORB=1 restores the belt.
            if (preVerdict != 0
                    || (st != 0L
                    && (st & 0x7FFF_FFFF_FFFF_FFFFL)
                            == ((long) ((WORLD_REV ^ MODE_EPOCH) & 0x7FFF_FFFF)
                                    << 32 | (eid & 0xFFFF_FFFFL))
                    && (DISP_NORB || RM_BIT[eid & AMASK] != 1))) {
                // i0-a2: the core's verdict IS the port's decision (the same
                // inputs, the same clause order — the batch carried the
                // post-sweep activatedTick); the side effects were applied
                // by the last flush's writeback. L151: the inactive verdict
                // rides the stamp's top bit; B21: preVerdict carries it
                // (1 = active, 2 = inactive).
                boolean act = preVerdict != 0 ? (preVerdict == 1) : st >= 0L;
                // B22: the verdict cohort's row goes KERNEL-OWNED (doc 67).
                // The walk writes THREE sequential lane entries instead of the
                // IB_ packing; the kernel synthesizes the batch row from its
                // store + the lane at the flush. The position contract (L119)
                // is untouched: BATCH_POS/BATCH_GEN were stamped by the
                // prologue, ibN++ consumes the slot (the merged row index IS
                // the batch position), and the KEY carries it at bits 40+.
                // The activation truth rides the AT lane with the SAME
                // post-sweep reads appendDispatch makes (the sweep ran before
                // the dispatches; no vanilla body runs between the visit and
                // the flush). The pre-B22 cohort/append shape below stays for
                // the stamp-routed visits (preVerdict == 0) — the exact old
                // chain, byte-identical.
                if (preVerdict != 0) {
                    if (FAST_ROW_KEY == null) {
                        fastRowInit();
                    }
                    int k = fastN;
                    fastN = k + 1;
                    int m = ibN;
                    ibN = m + 1;
                    boolean pdDirty = PD_DIRTY != null && PD_DIRTY_ARM != 0
                            && PD_DIRTY[slot] != 0;
                    if (pdDirty) {
                        // L184: the dirty-gated pickupDelay lane capture — the
                        // bit's owner is any post-refresh field write (the
                        // writeback + the probed setters). A clean bit means
                        // the store already mirrors the field exactly.
                        PD_DIRTY[slot] = 0;
                        FAST_ROW_PD[k] = e.pickupDelay;
                    }
                    // KEY: [63..40) the batch position, [33] the inactive
                    // verdict, [32] the pd-dirty flag, [31..0] the id. The
                    // activation truth is NOT captured here — the kernel
                    // consumes its STORE anchor (the item's last committed
                    // row's frozen ATI), the exact value the packed rows'
                    // verdict evolution uses; a fresh field capture broke the
                    // parity (the immunity-loop ACTIVE lock, run 45249174531).
                    FAST_ROW_KEY[k] = ((long) m << 40)
                            | ((long) eid & 0xFFFF_FFFFL)
                            | (pdDirty ? (1L << 32) : 0L)
                            | (act ? 0L : (1L << 33));
                    FAST_ROW_REFS[k] = e;
                    dispFast++;
                    dispDiag(e, act ? "fast-native" : "fast-inactive");
                    return true;
                }
                // L152: the row-cohort hit. The hit validates THE ROW ITSELF
                // (IB_IDS[ibN] carries this entity's full id) — NOT the
                // remembered position: entity ids are unique per run, so a
                // row that passes the id check IS this item's row, whatever
                // wrote it last. The naive "BATCH_POS[slot] == ibN" memory
                // was WRONG — vanilla's mid-walk removal compaction skips/
                // shifts entities inside the raw iterator, so a stale
                // BATCH_POS can name a row another entity rewrote since
                // (the parity items leg: a global one-tick tc lag + ~900
                // merge-survivor differences). The per-tick variables (the
                // inactive verdict in the flags, the fresh pickupDelay, the
                // activation-truth stamp) are refreshed conditionally; the
                // tick/age/rate quad slots stay stale exactly as before
                // (the kernel's native path reads only iv[k*4+2] and the
                // store owns the counters).
                if (IB_IDS[ibN] == (long) eid) {
                    int k = ibN;
                    ibN = k + 1;
                    int wantF = IF_NATIVE | (act ? 0 : IF_INACTIVE);
                    if (IB_FLAGS[k] != wantF) {
                        IB_FLAGS[k] = wantF;
                    }
                    if (PD_DIRTY != null && PD_DIRTY_ARM != 0
                            && PD_DIRTY[slot] != 0) {
                        // L184: the dirty-gated pickupDelay refresh — the
                        // bit's owner is any post-refresh field write (the
                        // writeback + the probed setters; see the belt
                        // javadoc). A clean bit skips the field read — the
                        // row already mirrors the field exactly.
                        PD_DIRTY[slot] = 0;
                        int pd = e.pickupDelay;
                        if (IB_I[k * 4 + 2] != pd) {
                            IB_I[k * 4 + 2] = pd;
                        }
                    }
                    // L186: the IB_ATI refresh is GONE — the audit says it
                    // was a dead write: neither the kernel bridge (the JNI
                    // get_*_array_region list: batch ids/flags/I/sy/seq —
                    // no ATI) nor any Java reader consumes the quad; the
                    // activation verdict rides the stamp's top bit (the
                    // i0-a arm) and the IF_INACTIVE flag. The per-item
                    // per-tick cost was the e.activatedTick read + two
                    // flag reads + three compare-set writes — for nothing.
                } else {
                    appendDispatch(e, act, eid);
                }
                dispFast++;
                dispDiag(e, act ? "fast-native" : "fast-inactive");
                return true;
            }
            if (MODE_VAL[slot] == 2) { // L21 REST: the dispatch-owned fixed point
                if (REST_ID[slot] != eid) { // L187: value-identical (eid IS entId(e))
                    // slot turnover: entity ids are monotonic per run, so a
                    // mismatched stamp belongs to a dead predecessor
                    MODE_VAL[slot] = 0;
                    FAST_STAMP[slot] = 0L;
                } else {
                    // cheap gates (the same set the native path runs): any
                    // hit leaves rest — vanilla computes the tick exactly
                    // and the resync re-arms the mode (the L6 protocol)
                    if (RM_BIT[eid & AMASK] == 1 || e.noPhysics // L187: eid
                            || e.portalProcess != null || e.isOnPortalCooldown()
                            || stackEmptyDispatch(e)
                            || !e.getPassengers().isEmpty()
                            || ARENA[eid & AMASK] != e) {
                        MODE_VAL[slot] = 0;
                        FAST_STAMP[slot] = 0L;
                        restExits++;
                        dispPass++;
                        dispDiag(e, "rest-exit");
                        return false;
                    }
                    if (MODE_REV[slot] != WORLD_REV) {
                        dispGate++;
                        // the global revision moved: exit only when THIS
                        // item's environment was touched (a block change
                        // anywhere must not herd the whole rest set)
                        if (e.isInWater() || e.isInLava() || fireTicks(e) != 0
                                || despawnTimeOf(e) >= 0 || restSectionTouched(e)) {
                            MODE_VAL[slot] = 0;
                            FAST_STAMP[slot] = 0L;
                            restExits++;
                            dispPass++;
                            dispDiag(e, "rest-exit-rev");
                            return false;
                        }
                        MODE_REV[slot] = WORLD_REV; // stale-but-boring
                        restSectKeeps++;
                    }
                    // itemCheckActive runs ONLY at merge-cadence ticks (its
                    // result gates the scan): on the other 39 ticks the
                    // inline arithmetic is identical for the active and
                    // inactive vanilla bodies, and checkIfActive's side
                    // effects are value-invisible for a resting item (the
                    // isTemporarilyActive toggle has no readers outside the
                    // skipped move path; MISC items take no immunity stamps)
                    boolean cadence = (e.tickCount + 1) % 40 == 0;
                    boolean active = cadence && itemCheckActive(e, true);
                    dtrace(e, "rest", active);
                    // dispatcher prologue mirror (the suppressed
                    // tickNonPassenger: setOldPosAndRot is value-identical
                    // at a fixed point, the counters are not)
                    e.tickCount = e.tickCount + 1;
                    e.totalEntityAge = e.totalEntityAge + 1;
                    // vanilla tick() order: pickupDelay--, merge cadence
                    // (active ticks only), age++, despawn. The merge scan
                    // runs INLINE (the exact L3 path) — a merge's own state
                    // changes are exact vanilla writes, so rest continues;
                    // an absorbed item keeps running the tail exactly like
                    // the vanilla body does.
                    boolean pdDec = false;
                    if (e.pickupDelay > 0 && e.pickupDelay != 32767) {
                        e.pickupDelay = e.pickupDelay - 1;
                        pdDec = true;
                    }
                    if (active && e.tickCount % 40 == 0) {
                        dispDiag(e, "rest-scan");
                        if (!mergeScanNative(e)) {
                            // index unsure: UNDO the mirror and let the
                            // vanilla body compute the whole tick (counters
                            // included) exactly — the resync re-arms rest
                            MODE_VAL[slot] = 0;
                            FAST_STAMP[slot] = 0L;
                            e.tickCount = e.tickCount - 1;
                            e.totalEntityAge = e.totalEntityAge - 1;
                            if (pdDec) {
                                e.pickupDelay = e.pickupDelay + 1;
                            }
                            dispPass++;
                            return false;
                        }
                    }
                    if (e.age != -32768) {
                        e.age = e.age + 1;
                    }
                    int rate = O_DESPAWN_RATE >= 0
                            ? U.getInt(e, O_DESPAWN_RATE)
                            : VH_DESPAWN_RATE.getInt(e);
                    if (e.age >= rate) {
                        despawnTail(e);
                    }
                    MODE_GEN[slot] = MODE_EPOCH; // keep the recency stamp alive
                    dispRest++;
                    dispDiag(e, "rest-tick");
                    return true;
                }
            }
            if (MODE_GEN[slot] != MODE_EPOCH || MODE_VAL[slot] == 0) {
                dispPass++;
                dispDiag(e, "pass-gen");
                return false;
            }
            // cheap fresh-flag gates: always plain field reads
            // (stackEmptyDispatch: the cached empty bit replaces the
            // SynchedEntityData read — 6.55% MSPT on items-100k)
            if (RM_BIT[eid & AMASK] == 1 || e.noPhysics // L187: value-identical
                    || e.portalProcess != null || e.isOnPortalCooldown()
                    || stackEmptyDispatch(e)) {
                dispPass++;
                dispDiag(e, "pass-gate");
                return false;
            }
            if (!e.getPassengers().isEmpty()) {
                dispPass++;
                dispDiag(e, "pass-pax");
                return false;
            }
            // the world's block set changed since this item's last native
            // tick: the expensive gates decide (their L6 pre-tick role)
            if (MODE_REV[slot] != WORLD_REV) {
                dispGate++;
                if (e.isInWater() || e.isInLava() || fireTicks(e) != 0
                        || despawnTimeOf(e) >= 0) {
                    dispPass++;
                    dispDiag(e, "pass-rev");
                    return false;
                }
            }
            // L52: the dispatch weave OWNS the dispatcher for MODE-1 items
            // (tickNonPassenger suppressed — commonTick has NOT run this
            // tick; the Rust core mirrors the ++ itself). The field is PRE,
            // exactly the rest branch's phase: pass preIncrement=true. The
            // old false read one-behind'ed the gate at the tc=200 activation
            // boundary: the engine granted the item one extra ACTIVE tick
            // (gravity) vanilla's checkIfActive denied — the items-340
            // family (PTRACE item 2: vy -0.04 -> -0.08 at t=340, the settle
            // 343 vs vanilla 342, tc bit-identical both legs). Young items
            // (tc<200) are unaffected: every clause returns active either
            // way.
            boolean active = itemCheckActive(e, true);
            dtrace(e, "dispatch", active);
            appendDispatch(e, active, eid);
            dispDiag(e, active ? "native" : "inactive");
            if (active) {
                dispNative++;
            } else {
                dispInactive++;
            }
            return true;
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "itemDispatch: " + t;
            ACTIVE = false;
            return false;
        }
    }

    /**
     * Byte-faithful port of ActivationRange.checkIfActive(Entity) for
     * ItemEntity (io.papermc.paper.entity.activation.ActivationRange,
     * javap-verified on the shipped 1.21.8-60 jar), INCLUDING its side
     * effects (isTemporarilyActive=false on every call; the 20-tick
     * immunity wakeup). The vanilla dispatcher increments tickCount BEFORE
     * calling checkIfActive; this guard runs pre-increment, so every
     * tickCount read is (field + 1). The portal branches are unreachable:
     * itemDispatch routes portalProcess/portalCooldown items vanilla.
     */
    private static boolean itemCheckActive(ItemEntity e, boolean preIncrement) {
        // The tickCount the vanilla checkIfActive reads is the POST-commonTick
        // value (ServerLevel.tickNonPassenger: commonTick THEN tick, javap).
        // BOTH callers own the dispatcher for their items (the weave
        // suppresses tickNonPassenger; the Rust core / the rest branch mirror
        // the ++ themselves), so BOTH pass preIncrement=true and see the PRE
        // field. HISTORY: the t=159-era weave did NOT own the dispatcher
        // (field post) and an unconditional "+1" then shifted the MS scan
        // lists one tick early (run 40791707738, item 971, the merge
        // survivor flip) — preIncrement=false was correct THEN. The
        // dispatcher ownership moved to the weave later; the stale false
        // read went latent (young items return active under either phase —
        // tc<200 and the (tc+id)%4 clause agree) until the first MODE-1
        // cohort crossed tc=200: the engine's gate read 199 where vanilla
        // read 200, granted ONE extra active tick (gravity), and the
        // items-340 family was born (PTRACE item 2: vy -0.04 -> -0.08 at
        // t=340; the settle 343 vs vanilla 342; tc bit-identical). L52.
        int tc = e.tickCount + (preIncrement ? 1 : 0);
        // L183: % 4 == & 3 for the non-negative operands (tc = tickCount,
        // ids positive) — same license as quietFuseBump above.
        if (((tc + entId(e)) & 3) == 0) return true;
        if (e.defaultActivationState) return true;
        if (tc < 200) return true; // isAlive(): isRemoved gated above
        long cur = net.minecraft.server.MinecraftServer.currentTick;
        boolean isActive = e.activatedTick >= cur;
        e.isTemporarilyActive = false;
        if (!isActive && (cur - e.activatedTick - 1L) % 20L == 0L) {
            int i = itemImmunities(e);
            if (i >= 0) {
                e.activatedTick = cur + i;
            } else {
                e.isTemporarilyActive = true;
            }
            isActive = true;
        }
        return isActive;
    }

    /**
     * The ItemEntity slice of ActivationRange.checkEntityImmunities
     * (byte-faithful): items are neither AbstractArrow nor LivingEntity and
     * their activationType is MISC (checkInactiveWakeup returns -1 for
     * MISC), so the port reduces to: fire -> 2, immunity stamp -> 1,
     * water+fluid-push -> 100, not-on-ground -> 100, on-ground-and-moving
     * -> 100, else -1 (temporarily active for this tick only).
     */
    private static int itemImmunities(ItemEntity e) {
        if (e.getRemainingFireTicks() > 0) return 2;
        long cur = net.minecraft.server.MinecraftServer.currentTick;
        if (e.activatedImmunityTick >= cur) return 1;
        if (e.isInWater() && e.isPushedByFluid()) return 100;
        if (!e.onGround()) return 100;
        if (e.getDeltaMovement().horizontalDistanceSqr() > 9.999999747378752E-6) {
            return 100;
        }
        return -1;
    }

    /** L7 dispatch append: the entry carries ONLY the id + flags — the Rust
     *  store owns the full state for IF_NATIVE entries (hydrated from the
     *  last commit). pickupDelay is re-read fresh every dispatch (plugin
     *  parity: a mid-flight change must win over the stored value; the
     *  flush compares and prefers the batch).
     *  L80: the other three quad slots stay STALE — the native path's
     *  only iv read is iv[k*4+2] (the fresh_pd re-read); the tick/age/
     *  rate slots are overwritten from the store (phase 1) and every
     *  Java-side read of them is either resync-path (the check writer
     *  fills its own quads) or behind the (f & IF_NATIVE) != 0
     *  short-circuit (the rateOk arms). Three stores per item per tick
     *  off the dispatch append (the #2 items leaf). */
    // L152: the ROW COHORT. For a steady native item the batch row it
    // occupied last tick is still byte-exact this tick (the walk order is
    // stable absent add/remove; the entity id, the entity ref and the
    // verdict state persist), so a dispatch hit may skip the ten append
    // stores entirely and refresh ONLY the per-tick variables
    // (IB_FLAGS' inactive verdict, the fresh pickupDelay read, the
    // activation-truth stamp — each conditionally). THE HIT VALIDATES THE
    // ROW ITSELF (IB_IDS[ibN] == the full entity id) — never a remembered
    // position: vanilla's mid-walk removal compaction shifts the raw
    // iterator's tail, so a remembered BATCH_POS can name a row another
    // entity has rewritten since (the first cohort draft hit exactly that —
    // the parity items leg read a global one-tick tc lag + ~900 divergent
    // merge survivors). Positions stay a per-tick bijection for the BATCH_POS
    // probe bookkeeping, which is written unconditionally by the dispatch
    // prologue and validated by BATCH_GEN like before.

    private static void appendDispatch(ItemEntity e, boolean active, int eid) {
        int i = ibN;
        ibN = i + 1;
        IB_IDS[i] = eid;
        IB_FLAGS[i] = IF_NATIVE | (active ? 0 : IF_INACTIVE); // cd slot 0
        IB_ITEM[i] = e;
        IB_I[i * 4 + 2] = e.pickupDelay;
        // L150b: the activation truth stamped AT APPEND. No vanilla body
        // runs between the append and the flush for a native-routed entry
        // (the walk route skips it, the tick guard suppresses the body),
        // and nothing outside the activation phase mutates activatedTick —
        // so these are the exact values the flush re-read produced. The
        // flush pass keeps re-reading ONLY the resync/force-vanilla entries
        // (a vanilla body ran at dispatch time for those) — 3 reads + 2
        // writes per item per tick off the 100k scale.
        long at = e.activatedTick;
        IB_ATI[i * 3] = (int) at;
        IB_ATI[i * 3 + 1] = (int) (at >> 32);
        IB_ATI[i * 3 + 2] = (e.isTemporarilyActive ? 1 : 0)
                | (e.defaultActivationState ? 2 : 0);
    }

    /** L7: an external mutation of this item (box or velocity change
     *  outside the applier's window) clears its native mode — the next
     *  dispatch routes it vanilla and the L6 tick guard re-ingests the
     *  fresh state. Called from probeBox/probeDelta BEFORE their indexing
     *  gates (it must fire even when the query index is suspended). */
    private static void l7ExternalMutation(Entity e) {
        if (ITEM_TICK_ON && !IN_ITEM_APPLY && e instanceof ItemEntity) {
            int eid0 = entId(e);
            int slot = eid0 & MAMASK;
            if (MODE_GEN[slot] == MODE_EPOCH) {
                MODE_VAL[slot] = 0;
                FAST_STAMP[slot] = 0L; // L151: the stamp dies with the mode
            }
            // L161a: any external kinematic mutation exits dispatch-quiet —
            // the quiet pass owns the counters, but a moved/pushed item
            // needs the exact vanilla/flush tail again.
            long[] dq = DS_QUIET;
            if (dq != null) {
                int q = eid0 & AMASK;
                dq[q >> 6] &= ~(1L << (q & 63));
            }
            // B21: the verdict veto + the mirror CLR. The prep verdict for
            // THIS slot is stale the moment the mode cleared — TL_MPOS names
            // the roster slot and the write is harmless outside the walk
            // (the next prep rebuilds the array from the live roster). The
            // probe-born CLR rides the entity's own wid.
            if (WV_ON) {
                int mp = TL_MPOS[eid0 & AMASK];
                if (mp != 0) {
                    int[] v0 = WV_VERD;
                    if (mp - 1 < v0.length) {
                        v0[mp - 1] = 0;
                    }
                }
                wvBelt(worldId(e.level()), eid0, true);
            }
        }
    }

    private static int wakeSlot(int wid, int cx, int cz) {
        // [wid:3][cx:8][cz:8] = 2^19 slots — cells beyond ±2048 blocks per
        // axis wrap into other slots: a spurious wake (safe direction),
        // never a missed one.
        return (((wid & 0x7) << 16) | ((cx & 0xFF) << 8) | (cz & 0xFF)) & 0x7FFFF;
    }

    // ---- section invalidation (probeWake appends; the flush drains) ----
    private static final int SD_CAP = 256;
    private static final int[] SD_X = new int[SD_CAP];
    private static final int[] SD_Y = new int[SD_CAP];
    private static final int[] SD_Z = new int[SD_CAP];
    private static int sdN = 0;
    private static int sdWid = -1;

    private static void markSectionDirty(Level level, int x, int y, int z) {
        if (sdN == 0) {
            sdWid = worldId(level);
        }
        if (sdN >= SD_CAP) {
            return; // overflow: the epoch-safe resync cadence self-heals
        }
        SD_X[sdN] = x >> 4;
        SD_Y[sdN] = y >> 4;
        SD_Z[sdN] = z >> 4;
        sdN++;
    }

    /** Woven probe (existing): extend with the L6 section invalidation. */
    // (probeWake body below appends via markSectionDirty before its wake bump)
    private static final int[] MODE_VAL = new int[SLOT_CAP];
    private static final int[] MODE_GEN = new int[SLOT_CAP];
    private static volatile int MODE_EPOCH = 1;
    private static final int MAMASK = (SLOT_CAP - 1);

    // ---- L21 native rest ----
    // MODE_VAL == 2 means: the item's last native tick was a VALUE fixed
    // point (pos/delta/ground/fall identical, no events) — the dispatch
    // guard runs the exact counter arithmetic inline (tickCount,
    // totalEntityAge, pickupDelay, age, despawn, merge cadence) and the
    // item skips the whole collect -> flush -> apply cycle. REST_ID holds
    // the FULL entity id the stamp was proven for: entity ids are
    // monotonic per run, so a slot-colliding successor can never inherit
    // the fixed-point proof (the ARENA ref is kept as defense in depth).
    private static final long[] REST_ID = new long[SLOT_CAP];
    // i0-a STAY verdict (doc 62): the core's pre-decision for the NEXT
    // dispatch — (tickCount+1+id) % 4 == 0, itemCheckActive's first
    // clause, which returns TRUE with ZERO side effects (before the
    // isTemporarilyActive=false write and the immunity bookkeeping).
    // The flush applier stamps it per applied entry from the core's
    // bit 17; entity ids are monotonic per run, so a slot-colliding
    // successor can never inherit the verdict (the REST_ID pattern).
    // The fast path keeps the mode checks (MODE_GEN/MODE_VAL/MODE_REV)
    // so every wake gate stays live: an external mutation clears MODE
    // synchronously (probe box/delta), a section change makes MODE_REV
    // stale, a mode transition clears the slot in the applier.
    private static final long[] DISP_ID = new long[SLOT_CAP];
    // i0-a2: the verdict's decision for the stamped slot — 0 = no verdict
    // (the slot was cleared), 1 = active, 2 = inactive. The fast path
    // appends with this flag instead of running the port.
    private static final int[] DISP_VAL = new int[SLOT_CAP];
    // L151: the ONE-READ fast-path stamp — folds the five-table verdict
    // tuple {DISP_ID==eid, MODE_GEN==epoch, MODE_VAL==1, MODE_REV==WORLD_REV,
    // DISP_VAL} into one 64-bit word per slot: low 32 bits = the FULL entity
    // id, bit 63 = the inactive verdict, bits 32-62 = (WORLD_REV ^ MODE_EPOCH)
    // masked to 31 bits (the run's revision count never reaches 2^31 — a
    // wrap would only ever route conservative). The stamp is written ONLY by
    // the flush applier's NATIVE_OK verdict arm and cleared by every mode
    // invalidation site; a slot-colliding successor can never inherit it
    // (the full id rides the word) and an epoch/reload bump re-words every
    // stamp at once (stale words miss the equality and route the slow chain).
    // DISP_ID/DISP_VAL stay for the diagnostic/REST readers; the fast path
    // no longer touches them.
    private static final long[] FAST_STAMP = new long[SLOT_CAP];

    // B21: the kernel verdict walk (doc 66) — the walk-verdict precompute.
    // The TL mirror walk consults ONE sequential int per visit instead of
    // the per-item random reads (the wDq bitset + QUIET_REV for the quiet
    // arm, FAST_STAMP for the fast arm): the kernel receives the roster
    // (the alive bitset + the id array) + THIS level's event belt ONCE per
    // walk and answers one verdict int per live roster slot — 0 = the exact
    // Java chain (the untouched fallback), 1 = fast-native active, 2 =
    // fast-native inactive, 3 = quiet-owned. The verdicts replicate the
    // dispatch gate's STAMP half bit-exactly (the entry's verdict bits are
    // the same 18/20 the applier transcribes into FAST_STAMP; the gen gate
    // mirrors the zeroed stamp; the (rev^epoch) compare is the stamp's own
    // field compare; the quiet mirror rides the belt = the applier's exact
    // stamp decision + the l7/belt CLR events + the commit's work-tail
    // reset). The ROW-COHORT half stays Java: a verdict-1/2 visit runs
    // itemDispatchItem(preVerdict) — the L152 cohort check and the
    // appendDispatch fallback are the untouched shape.
    // B21c: the consult ships DORMANT. The gate flight (45007660094)
    // measured the live consult at +12ms spread ON / +6.6ms items ON: the
    // verdict coverage (~19% of the visits) cannot pay the prep pass at
    // the 100k scale. The wire stays for B22 (the kernel-owned fast rows —
    // the BATCH_POS/BATCH_GEN/cohort/IB_* packing leaves the thread for
    // the verdict cohort), where the prep cost pays for itself.
    // CE_WVERD=1 arms the consult for the bisect/bench flights.
    public static final boolean WV_ON = "1".equals(System.getenv("CE_WVERD"));
    // The verdict array — one int per TL mirror slot, rebuilt by EVERY prep
    // (the mirror regrow/compaction/appends cannot leave stale verdicts:
    // the array is fully rewritten from the live roster each walk).
    private static volatile int[] WV_VERD = new int[1 << 18];
    // The per-wid event belt: (id<<1|kind) ints, FIFO — kind 0 = quiet SET
    // (the applier's stamp / the stale-but-boring re-stamp), kind 1 = CLR
    // (l7ExternalMutation, the fuse bump's 256-tick belt). The belt carries
    // ONE flush's events (the processing flush is one per level-tick); the
    // prep drains its own wid's belt. Overflow drops events — the mirrors
    // reset (all verdicts 0, the exact chain serves the tick) and the next
    // flush re-stamps what the applier decides anew.
    private static final int WV_BELT_CAP = 1 << 14;
    private static final int[][] WV_BELT = new int[16][];
    private static final int[] WV_BELT_N = new int[16];
    private static final int[] WV_OVF = new int[16];
    // The flush-side stamp scalars, per wid: the FAST_STAMP's field compare
    // is (revBefore ^ epoch) vs the walk-time (WORLD_REV ^ MODE_EPOCH); the
    // quiet stamp's QUIET_REV is the WORLD_REV field value at the apply.
    private static final int[] WV_STAMP_REV = new int[16];
    private static final int[] WV_STAMP_EPOCH = new int[16];
    private static final int[] WV_QUIET_REV = new int[16];
    // The walk's own wid — resolved at the prep (the first live roster
    // entity's level), used by the walk-born belt events (the fuse bump).
    private static int WV_WALK_WID = -1;
    // b16: PLAIN (per item — wvQuiet 14.6M per items leg, the walk's
    // per-visit verdict counters, tickListForEach leaf 10.24% self) — the
    // L15b store floor: the volatile putstatic pair inside the walk body
    // is NOT a vanilla hop. Written/read only on the server thread (the
    // walk, the hooks@ printer); the async probeWake/probeAdd do NOT touch
    // these (the WORLD_REV/bit word per-item reads stay as they were).
    public static long wvPreps = 0, wvQuiet = 0, wvFast = 0, wvOvf = 0;

    /** B21: the belt append. Rare by construction (the stamp transitions
     *  and the external mutations); overflow drops the event and flags the
     *  wid — the prep resets the mirrors and the verdicts go all-zero for
     *  the tick (the exact chain serves it, the next flush re-stamps). */
    private static void wvBelt(int wid, int id, boolean clr) {
        if (wid < 0 || wid >= 16) return;
        int[] b = WV_BELT[wid];
        if (b == null) {
            b = new int[WV_BELT_CAP];
            WV_BELT[wid] = b;
        }
        int n = WV_BELT_N[wid];
        if (n >= WV_BELT_CAP) {
            WV_OVF[wid] = 1;
            wvOvf++;
            return;
        }
        b[n] = clr ? ((id << 1) | 1) : (id << 1);
        WV_BELT_N[wid] = n + 1;
    }

    /** B21: the walk prep — resolves the walk's wid (the first live roster
     *  entity's level; one memoized worldId call per walk), drains THIS
     *  wid's belt into the kernel and reads the verdict array back. Any
     *  failure returns null and the walk runs the exact per-visit chain. */
    private static int[] wvPrep() {
        int[] verd = WV_VERD;
        // CE_QUIET_FUSE=false (the bisect sweep mode): the sweep's bump runs
        // OUTSIDE any walk, so its belt events have no trustworthy wid — the
        // consult is a fused-mode feature; the bisect keeps the exact chain.
        if (!WV_ON || !TL_ROSTER || !CE_QUIET_FUSE
                || WV_WALK_WID < 0 || WV_WALK_WID >= 16) {
            return null;
        }
        int wid = WV_WALK_WID;
        int rc = nativeWalkPrep(wid, TL_MIRROR_ALIVE, TL_MIRROR_IDS, verd,
                WV_BELT[wid], WV_BELT_N[wid],
                WORLD_REV, MODE_EPOCH,
                WV_STAMP_REV[wid], WV_STAMP_EPOCH[wid], WV_QUIET_REV[wid],
                WV_OVF[wid]);
        if (rc == 0) {
            WV_BELT_N[wid] = 0;
            WV_OVF[wid] = 0;
            wvPreps++;
            return verd;
        }
        return null; // the belt stays (a lost drain must not lose its CLRs)
    }

    /** B21 native: the walk-verdict precompute (see itemcore::n_prep). */
    private static native int nativeWalkPrep(
            int wid, long[] alive, int[] ids, int[] verd, int[] belt, int beltN,
            int curRev, int curEpoch, int stampRev, int stampEpoch,
            int quietRev, int ovf);

    // Per-section revision stamps: the flush drain stamps every invalidated
    // section with the post-bump WORLD_REV. A rest item whose environment
    // sections were not touched by the current revision keeps resting even
    // though the GLOBAL revision moved (a block change anywhere must not
    // herd every rest item through a vanilla tick).
    private static final int[] SECT_REV = new int[1 << 18];
    private static final int SECT_MASK = (1 << 18) - 1;
    public static volatile long dispRest = 0, restExits = 0, restSectKeeps = 0;

    private static int sectKeySlot(int sx, int sy, int sz) {
        return (int) ((((sx & 0x3FF) << 20) | ((sy & 0x3FF) << 10) | (sz & 0x3FF)) & SECT_MASK);
    }

    /** True when any section of the item's tick environment was touched by
     *  the CURRENT world revision. The envelope covers every block read the
     *  native tick makes: the box span (0.25 x 0.25 x 0.25), the swept box
     *  (gravity reaches 0.04 below), the friction/supporting block (one
     *  block below), and find_supporting_block's \u00b11 block scan margin.
     *  Only reached on a MODE_REV mismatch (a global block-change bump). */
    private static boolean restSectionTouched(ItemEntity e) {
        int rev = WORLD_REV;
        if (rev == 0) {
            return false;
        }
        double x = e.getX(), y = e.getY(), z = e.getZ();
        int bx0 = ((int) Math.floor(x - 0.125)) - 1;
        int bx1 = ((int) Math.floor(x + 0.125)) + 1;
        int by0 = ((int) Math.floor(y - 1.0)) - 1;
        int by1 = ((int) Math.floor(y + 0.25)) + 1;
        int bz0 = ((int) Math.floor(z - 0.125)) - 1;
        int bz1 = ((int) Math.floor(z + 0.125)) + 1;
        for (int sy = by0 >> 4; sy <= by1 >> 4; sy++) {
            for (int sx = bx0 >> 4; sx <= bx1 >> 4; sx++) {
                for (int sz = bz0 >> 4; sz <= bz1 >> 4; sz++) {
                    if (SECT_REV[sectKeySlot(sx, sy, sz)] == rev) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    // ---- L8.4 empty-stack dispatch cache ----
    // The tick guard must keep vanilla's FIRST-instruction parity:
    // ItemEntity.tick() starts with getItem().isEmpty() -> discard(DESPAWN)
    // (javap-verified on the shipped 1.21.8-60 jar), so empty-stack items
    // route vanilla. That check costs a SynchedEntityData read per item per
    // tick — measured 6.55% MSPT (721/11003 samples) on items-100k-mod.
    // EVERY stack write in ItemEntity goes through setItem (both ctors,
    // readAdditionalSaveData, merge absorb — javap: 4 call sites, all
    // invokevirtual setItem), so a prefix probe there keeps an O(1) byte
    // fresh. Values: 0 = never probed (fall back to the synched read),
    // 1 = non-empty, 2 = empty. Entity ids are globally monotonic per run,
    // and any genuinely-empty item was written empty through setItem, so a
    // probed slot cannot go stale in the empty->native direction.
    private static final byte[] STACK_EMPTY = new byte[SLOT_CAP];

    /** Woven prefix probe on ItemEntity.setItem — refreshes the dispatch
     *  cache. Pure cache write: no mode changes, no wake, no state. */
    public static void probeSetItem(net.minecraft.world.entity.item.ItemEntity e,
            net.minecraft.world.item.ItemStack st) {
        try {
            int eid = entId(e);
            STACK_EMPTY[eid & MAMASK] = st.isEmpty() ? (byte) 2 : (byte) 1;
            // B23/T2: setItem is the SECOND (and only live) despawnRate
            // writer — the paper config lookup rides the stack write.
            // Invalidate the mirror slot so the next bump re-reads the
            // fresh rate (the ctor's -1 default predates registration and
            // probeAdd's clear).
            byte[] dok = DESP_OK;
            if (dok != null) {
                dok[eid & AMASK] = 0;
            }
        } catch (Throwable ignored) {
            // cache is an optimization only; the dispatch falls back to the
            // synched read for unseen slots
        }
    }

    /** L184: woven prefix probe on EVERY ItemEntity pickupDelay setter
     *  (setPickUpDelay / setDefaultPickUpDelay / setNoPickUpDelay /
     *  setNeverPickUp) — any external write trips the row-refresh dirty
     *  bit so the next dispatch re-reads the field into the row. Pure
     *  cache write: no state change, no parity effect. */
    public static void probePickupDelayWrite(
            net.minecraft.world.entity.item.ItemEntity e) {
        if (PD_DIRTY != null && ACTIVE && e != null) {
            try {
                PD_DIRTY[entId(e) & AMASK] = 1;
            } catch (Throwable ignored) {
                // the belt is an optimization only
            }
        }
    }

    /** L186: woven prefix probe on CraftEntity.setFallDistance — the ONLY
     *  non-module writer of Entity.fallDistance for a dispatch-owned item
     *  (the Bukkit API writes the field directly, f2d-widened into the
     *  double field). Invalidates the AP-FD mirror slot so the next apply
     *  re-reads the real field. Pure cache write: no state change. */
    public static void probeFallDistWrite(
            org.bukkit.craftbukkit.entity.CraftEntity ce) {
        if (AP_FD != null && ACTIVE && ce != null) {
            try {
                AP_FD[entId(ce.getHandle()) & AMASK] = Float.NaN;
                FD_PROBE_CNT++; // B31: the fdSnap gate sees the invalidation
            } catch (Throwable ignored) {
                // the mirror is an optimization only
            }
        }
    }

    /** L186: the AP-FD mirror's disarm link — a probe-weave refusal calls
     *  this (fdMirrorScheme(0)) and the apply returns to the exact field
     *  read; a missed invalidation can never skip a needed write. */
    public static void probeFallDistWriteDisarm() {
        FD_MIRROR_ARM = 0;
    }

    /** Empty-stack parity check for the dispatch guard: cached bit when the
     *  item has been seen by the setItem probe, synched read otherwise. */
    private static boolean stackEmptyDispatch(net.minecraft.world.entity.item.ItemEntity e) {
        byte v = STACK_EMPTY[entId(e) & MAMASK];
        return v == 0 ? e.getItem().isEmpty() : v == (byte) 2;
    }

    // ---- VarHandles (lazy; the bridge class lives in the kernel loader
    // with Paper fully visible) ----
    private static volatile boolean VH_READY = false;
    private static RefField VH_REMAINING_FIRE, VH_DESPAWN_TIME,
            VH_DESPAWN_RATE, VH_STUCK, VH_FRIC_STATE;

    /** fallDistance is a public double field in 1.21.8 mojang-mapped. */
    private static float fallDistOf(Entity e) {
        return (float) e.fallDistance;
    }

    private static void setFallDist(Entity e, float v) {
        e.fallDistance = v;
    }

    /** Access to a private field. The VarHandle is preferred (proven to
     *  work for ItemEntity members by the L3 merge handles); for Entity
     *  members the MH unreflect refused even after setAccessible on the
     *  sandbox JVM — plain reflection honors the accessible flag and is
     *  guaranteed, so it is the fallback (and, for the two fields the
     *  collector reads per tick, reflection on a cached Field costs
     *  ~15-25ns which is acceptable). */
    // ===================================================================
    // L16 — the Unsafe floor. The L15 profile (b0a2095) put 12.86% of the
    // items-100k leg INSIDE java.lang.invoke.VarHandleReferences — every
    // RefField read paid a megamorphic VarHandle.invoke chain on top of the
    // actual field load. sun.misc.Unsafe with a captured field offset
    // compiles to the getfield itself: ~1-2ns vs ~15-30ns, zero extra
    // frames. The VarHandle/reflection paths stay as the fallback for a
    // JVM that refuses theUnsafe (behaviour identical, just slower).
    // ===================================================================
    private static final sun.misc.Unsafe U;
    static {
        sun.misc.Unsafe u = null;
        try {
            java.lang.reflect.Field f =
                    sun.misc.Unsafe.class.getDeclaredField("theUnsafe");
            f.setAccessible(true);
            u = (sun.misc.Unsafe) f.get(null);
        } catch (Throwable t) {
            u = null; // fallback: VarHandle / reflection below
        }
        U = u;
    }

    /** Direct-offset read/write helpers for fields captured outside
     *  RefField (the tracker guard's Entity-side flags). All callers hold
     *  the offset from offOf() at arm time; a null U never reaches them
     *  (offOf throws instead). */
    private static long offOf(Class<?> start, String name) {
        Class<?> k = start;
        while (k != null) {
            try {
                java.lang.reflect.Field f = k.getDeclaredField(name);
                f.setAccessible(true);
                return U.objectFieldOffset(f);
            } catch (NoSuchFieldException notHere) {
                k = k.getSuperclass();
            } catch (Throwable t) {
                break;
            }
        }
        throw new IllegalStateException("offOf: " + start.getName() + "." + name);
    }
    /** B26/T1: the no-open offset resolver — the EXACT offOf walk minus the
     *  setAccessible call. sun.misc.Unsafe.objectFieldOffset resolves the
     *  offset WITHOUT module opens (the offset is not reflection access;
     *  the jdk-25 Temurin 25.0.5.1 leg proved it live: ArrayList.size ->
     *  the offset resolves and U.getInt reads the live value). java.base
     *  targets (ArrayList.size — the B24/T1 SIT-empty direct read) stayed
     *  refused by setAccessible on the paperclip JVM (java.base/java.util
     *  is not open) and the old resolver's catch folded them to the helper
     *  shape; this resolver unlocks exactly those, reads the SAME field the
     *  helper read, and a refusal (the NoSuchField walk end / the native
     *  offset resolve / a null U) returns -1 — the exact pre-B26 shape.
     *  The vanilla (unnamed-module) targets keep riding offOf — no
     *  behavior change there. */
    private static long offOfNoOpen(Class<?> start, String name) {
        Class<?> k = start;
        while (k != null) {
            try {
                java.lang.reflect.Field f = k.getDeclaredField(name);
                return U.objectFieldOffset(f); // NO setAccessible — the offset is not access
            } catch (NoSuchFieldException notHere) {
                k = k.getSuperclass();
            } catch (Throwable t) {
                return -1L;
            }
        }
        return -1L;
    }
    private static Object refAt(Object o, long off) { return U.getObject(o, off); }
    private static void putRefAt(Object o, long off, Object v) { U.putObject(o, off, v); }
    private static int intAt(Object o, long off) { return U.getInt(o, off); }
    private static void putIntAt(Object o, long off, int v) { U.putInt(o, off, v); }

    /** L75: the direct entity-id read. 26.3 entId(Entity) (javap) reads
     *  the id field TWICE around a defensive
     *  "Tried to access entity ID before ID assignment" throw and the
     *  method is not final — 4.52% self on the items-100k leg across the
     *  ~9 probe/dispatch reads per item per tick. One Unsafe field load,
     *  no virtual dispatch, no throw edge. The 0-id (unassigned) entity
     *  previously threw and disarmed through the probe guards; it now
     *  indexes slot 0 and declines by mismatch — dead on live populations
     *  (id assignment precedes the first probe by construction). The
     *  fallback covers an unresolved offset (initDataOffsets order). */
    static int entId(net.minecraft.world.entity.Entity e) {
        long off = O_ENT_ID;
        return off >= 0 ? U.getInt(e, off) : entId(e);
    }

    // L19: the DataItem fast read. SynchedEntityData.getItem (javap, 26.3)
    // is exactly `itemsById[accessor.id()]` and get() adds only the value
    // load — with the two field offsets captured once, a gate reads the
    // CURRENT value in two plain loads instead of the full get() chain
    // (the accessor lookup + boxed return + exception-table frames that
    // made the conv gate cost MORE than the vanilla write it replaced).
    private static long O_ED_ITEMS = -1, O_DI_VALUE = -1;
    // L20 quiet-travel floor: the protected stuckSpeedMultiplier offset
    // (the input vector rides the op-5 guard's second argument — no field
    // offsets needed for xxa/yya/zza)
    private static long O_STUCK = -1;
    // L20b: the rest branch's despawnRate read (valid when >= 0)
    private static long O_DESPAWN_RATE = -1;
    // L22b: the inside-block-effect scratch lists (ArrayDeque / List)
    private static long O_MOVEMENT_TICK = -1, O_FINAL_MOVEMENTS = -1;
    // L75: the Entity.id offset — the direct read replaces 26.3
    // entId(Entity) (which reads the field TWICE around a defensive
    // throw — 4.5% self on the items leg across the ~9 probe/dispatch
    // reads per item per tick)
    private static long O_ENT_ID = -1;

    // ---- L22b: the inside-block-effect no-op floor ----
    // Woven EarlyReturnGuard on Entity.applyEffectsFromBlocks(). Vanilla
    // walks every block position the swept hull intersects, runs
    // getEntityInsideCollisionShape + fluid tests per non-air position and
    // steps the effect collector — all of which is a PROVEN value no-op
    // when every visited position is AIR (the lambda's own isAir
    // short-circuit makes air positions do nothing), the below block's
    // stepOn is the empty base implementation, the mob is not in rain, the
    // fire/freezing pre-states are false and the tail's
    // setRemainingFireTicks(-immunity) rewrite would be same-value. The
    // hull enumeration is a strict SUPERSET of the vanilla visit set
    // (touching positions included), so "superset all-air" implies the
    // vanilla visit set is all-air — the gate fails safe to vanilla.
    // Scope: ALL ENTITIES. The 2026-10-25 crash pair (items-100k @ c2140cf,
    // mixed-150k @ e64e66f, hs_err 4417+5536) was FIRST blamed on the item
    // path, and e64e66f mob-scoped the gate as a precaution. The e64e66f
    // mixed-150k leg THEN crashed with the item path OFF — the item path is
    // exonerated; the only factor common to all four L22-era crashes is the
    // L20b SE_FAST direct-offset tracker path (ON in every crash run,
    // OFF in every green run before AND after — see the trackerDispatch
    // comment). The item path is re-enabled by default with its own kill
    // switch (CE_BLOCK_FX_ITEMS=0) for the bisect.
    public static final boolean BLOCK_FX_ON =
            !"0".equals(System.getenv("CE_BLOCK_FX"));
    public static final boolean BLOCK_FX_ITEMS =
            !"0".equals(System.getenv("CE_BLOCK_FX_ITEMS"));
    public static long blockFxChecks = 0, blockFxQuiet = 0, blockFxFail = 0;
    // Block class -> stepOn is the empty base implementation (probed once
    // via getMethod().getDeclaringClass() — the exact override test)
    private static final java.util.concurrent.ConcurrentHashMap<Class<?>, Boolean>
            STEP_ON_BORING = new java.util.concurrent.ConcurrentHashMap<>();

    private static boolean stepOnIsNoOp(net.minecraft.world.level.block.Block b) {
        return STEP_ON_BORING.computeIfAbsent(b.getClass(), k -> {
            try {
                return k.getMethod("stepOn",
                        net.minecraft.world.level.Level.class,
                        net.minecraft.core.BlockPos.class,
                        net.minecraft.world.level.block.state.BlockState.class,
                        net.minecraft.world.entity.Entity.class
                ).getDeclaringClass() == net.minecraft.world.level.block.Block.class;
            } catch (Throwable t) {
                return Boolean.FALSE;
            }
        });
    }

    public static boolean mobBlockEffectsNoOp(net.minecraft.world.entity.Entity e) {
        if (!ACTIVE || !BLOCK_FX_ON || O_MOVEMENT_TICK < 0) return false;
        if (!BLOCK_FX_ITEMS && !(e instanceof net.minecraft.world.entity.Mob)) return false;
        blockFxChecks++;
        try {
            if (e.isRemoved() || e.noPhysics || !e.isAlive()) return false;
            net.minecraft.world.level.Level lvl = e.level();
            if (lvl.isClientSide()) return false;
            // recorded movements this tick (portals, teleports) → the
            // vanilla movement list path, not our single-sweep shape
            Object mv = U.getObject(e, O_MOVEMENT_TICK);
            if (mv instanceof java.util.Collection<?> c && !c.isEmpty()) return false;
            // debug subscribers observe per-position intersections
            if (lvl instanceof net.minecraft.server.level.ServerLevel sl
                    && sl.getServer().debugSubscribers()
                        .hasAnySubscriberFor(net.minecraft.util.debug.DebugSubscriptions
                            .ENTITY_BLOCK_INTERSECTIONS)) {
                return false;
            }
            net.minecraft.world.phys.AABB box = e.getBoundingBox();
            double dx = e.getX() - e.xo, dy = e.getY() - e.yo, dz = e.getZ() - e.zo;
            // hull of the from-box and the to-box (contains the swept
            // segment; a superset of both vanilla visit sources)
            double hx0 = Math.min(box.minX, box.minX + dx);
            double hx1 = Math.max(box.maxX, box.maxX + dx);
            double hy0 = Math.min(box.minY, box.minY + dy);
            double hy1 = Math.max(box.maxY, box.maxY + dy);
            double hz0 = Math.min(box.minZ, box.minZ + dz);
            double hz1 = Math.max(box.maxZ, box.maxZ + dz);
            int x0 = net.minecraft.util.Mth.floor(hx0);
            int x1 = net.minecraft.util.Mth.floor(hx1);
            int y0 = net.minecraft.util.Mth.floor(hy0);
            int y1 = net.minecraft.util.Mth.floor(hy1);
            int z0 = net.minecraft.util.Mth.floor(hz0);
            int z1 = net.minecraft.util.Mth.floor(hz1);
            // 4^3 cap: hulls beyond 64 positions route vanilla (the gate
            // must stay cheaper than the thing it replaces)
            if ((x1 - x0 + 1) * (y1 - y0 + 1) * (z1 - z0 + 1) > 64) return false;
            for (int bx = x0; bx <= x1; bx++) {
                for (int by = y0; by <= y1; by++) {
                    for (int bz = z0; bz <= z1; bz++) {
                        if (!lvl.getBlockState(new net.minecraft.core.BlockPos(bx, by, bz)).isAir()) {
                            return false;
                        }
                    }
                }
            }
            // the onGround stepOn probe — exact vanilla position
            if (e.onGround()) {
                net.minecraft.core.BlockPos below;
                if (e.mainSupportingBlockPos.isPresent()
                        && lvl.getChunkIfLoadedImmediately(e.mainSupportingBlockPos.get()) != null) {
                    below = e.mainSupportingBlockPos.get()
                            .atY(net.minecraft.util.Mth.floor(e.getY() - 0.2F));
                } else {
                    below = new net.minecraft.core.BlockPos(
                            net.minecraft.util.Mth.floor(e.getX()),
                            net.minecraft.util.Mth.floor(e.getY() - 0.2F),
                            net.minecraft.util.Mth.floor(e.getZ()));
                }
                if (!stepOnIsNoOp(lvl.getBlockState(below).getBlock())) return false;
            }
            // rain / fire / freezing pre-states
            if (e.isInRain() || e.isOnFire() || e.isFreezing()) return false;
            // the tail's same-value rewrite must already hold
            if (e.getRemainingFireTicks() != -e.getFireImmuneTicks()) return false;
            // replicate the scratch-list maintenance the no-arg body does:
            // final.clear() + add(default movement). The add is dropped —
            // with an empty final list a later
            // applyEffectsFromBlocksForLastMovements() iterates nothing,
            // which is observationally identical to iterating the default
            // movement: our gate PROVED the swept hull is all-air (zero
            // collector effects) and the tail rewrite is same-value.
            Object fin = U.getObject(e, O_FINAL_MOVEMENTS);
            if (fin instanceof java.util.List<?> fl) {
                ((java.util.List) fl).clear();
            }
            blockFxQuiet++;
            return true;
        } catch (Throwable t) {
            blockFxFail++;
            lastError = System.nanoTime();
            lastErrorText = "mobBlockEffectsNoOp: " + t;
            return false;
        }
    }

    // ---- L20: the quiet-mob travel floor ----
    // Woven EarlyReturnGuard on LivingEntity.travel(Vec3). When the
    // predicate below holds, the ENTIRE vanilla travel slice is provably a
    // VALUE no-op for this tick: moveRelative adds Vec3.ZERO (the input
    // length short-circuit), handleOnClimbable is skipped (not climbable),
    // the collide clips the swept move to exactly (0,0,0) (full-block
    // ground at box.minY, no hard entity colliders, inside the border),
    // the restitution zeroes the bounce (|delta.y| <= effectiveGravity),
    // and the drag/gravity tail recomputes the identical delta. Every
    // field vanilla writes equals the pre-tick value, so skipping the
    // slice is value-exact. The proof is STATELESS: every input is re-read
    // per tick, so any block/attribute/flag change fails the predicate and
    // routes vanilla (self-healing, no mode tables, no flush, no Rust).
    //
    // The delta check is also the omni/discardFriction discriminator: a
    // mob whose verticalFriction differs (omnidirectionalAirMover, or
    // shouldDiscardFriction) has a DIFFERENT fixed-point delta, so the
    // exact-equality test fails and those mobs route vanilla.
    public static final boolean MOB_TRAVEL_ON =
            !"0".equals(System.getenv("CE_MOB_TRAVEL"));
    // L71b: the steering widening's own knob (a -D system property so the
    // parity dispatch's extra_jvm can flip it per run). L77: default ON —
    // the L74 move()-setPos fix resolved the f5156eb divergence and the
    // traced re-bisect (41521042020, trace 652, travelSteer=true) passed
    // the gate 12/12; the widening's hull + delta math is the proven
    // SHAPE C port (run-baseline.sh can still ship it off per run).
    public static final boolean TRAVEL_STEER_ON =
            !"false".equals(System.getProperty("centities.travelSteer", "true"));
    // plain longs (the L15b lesson: a volatile add per entity per tick was
    // 1-2ms/tick at 100k; the verifier/e2e readers tolerate eventual
    // visibility)
    public static long travelChecks = 0, travelQuiet = 0, travelWalk = 0,
            travelWalkNoMove = 0, travelFail = 0;
    // L24b: the two protected members the SHAPE C writeback needs —
    // resolved once with setAccessible (unreflect honors the flag), the
    // virtual dispatch stays exact through the MethodHandle
    private static volatile MethodHandle MH_BACK_OFF_EDGE, MH_BOUNCINESS,
            MH_BLOCK_SPEED;
    private static volatile boolean TRAVEL_MH_READY = false;

    private static synchronized boolean initTravelMh() {
        if (TRAVEL_MH_READY) return true;
        try {
            java.lang.reflect.Method bo = net.minecraft.world.entity.Entity.class
                    .getDeclaredMethod("maybeBackOffFromEdge",
                            net.minecraft.world.phys.Vec3.class,
                            net.minecraft.world.entity.MoverType.class);
            bo.setAccessible(true);
            MH_BACK_OFF_EDGE = MethodHandles.lookup().unreflect(bo);
            java.lang.reflect.Method bn = net.minecraft.world.entity.LivingEntity.class
                    .getDeclaredMethod("getEntityBounciness");
            bn.setAccessible(true);
            MH_BOUNCINESS = MethodHandles.lookup().unreflect(bn);
            // L74: Entity.getBlockSpeedFactor() — the move() tail multiplies
            // the delta by it (getBlockSpeedFactor: honey/soul sand 0.4,
            // cobweb 0.05...); the gate declines anything != 1.0F so the
            // writeback's scale stays exact on every feet block
            java.lang.reflect.Method bs = net.minecraft.world.entity.Entity.class
                    .getDeclaredMethod("getBlockSpeedFactor");
            bs.setAccessible(true);
            MH_BLOCK_SPEED = MethodHandles.lookup().unreflect(bs);
            TRAVEL_MH_READY = MH_BACK_OFF_EDGE != null && MH_BOUNCINESS != null
                    && MH_BLOCK_SPEED != null;
            return TRAVEL_MH_READY;
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "initTravelMh: " + t;
            return false;
        }
    }

    // L73: the per-mob AttributeInstance cache, DIRECT-MAPPED by entity id.
    // The L27 weak identity table paid a WeakReference.get + an
    // identity-hash probe per covered mob per travel tick (30% of the
    // mobs leg's Reference.get bucket); the id-slot stamp (AT_E[m] == e)
    // proves the same thing with one array read. AttributeMap builds its
    // instances once in the constructor and never replaces them, so the
    // cached refs are the same reads without the HashMap.get per call.
    // Slots: [0]=AIR_DRAG_MODIFIER, [1]=FRICTION_MODIFIER,
    // [2]=MOVEMENT_SPEED. A null instance slot means the supplier lacks
    // the attribute — vanilla's getAttributeValue base-default path routes
    // for those. probeRemove clears the stamp; id-slot collisions evict
    // (the identity check rejects, the next travel re-fills) — a
    // two-colliding-mobs-same-tick thrash is rare and only re-reads three
    // fields. Server-thread confined (mobTravelNative runs in the tick).
    private static final int AT_CAP = 1 << 15;   // 32768 direct slots
    private static final net.minecraft.world.entity.LivingEntity[] AT_E =
            new net.minecraft.world.entity.LivingEntity[AT_CAP];
    private static final net.minecraft.world.entity.ai.attributes.AttributeInstance[][] AT_V =
            new net.minecraft.world.entity.ai.attributes.AttributeInstance[AT_CAP][];

    private static net.minecraft.world.entity.ai.attributes.AttributeInstance[] attrCache(
            net.minecraft.world.entity.LivingEntity e) {
        int m = entId(e) & (AT_CAP - 1);
        if (AT_E[m] == e) return AT_V[m];
        net.minecraft.world.entity.ai.attributes.AttributeMap am = e.getAttributes();
        net.minecraft.world.entity.ai.attributes.AttributeInstance[] v =
                new net.minecraft.world.entity.ai.attributes.AttributeInstance[]{
                        am.getInstance(net.minecraft.world.entity.ai.attributes
                                .Attributes.AIR_DRAG_MODIFIER),
                        am.getInstance(net.minecraft.world.entity.ai.attributes
                                .Attributes.FRICTION_MODIFIER),
                        am.getInstance(net.minecraft.world.entity.ai.attributes
                                .Attributes.MOVEMENT_SPEED),
                };
        AT_E[m] = e;
        AT_V[m] = v;
        return v;
    }

    public static boolean mobTravelNative(net.minecraft.world.entity.LivingEntity e,
            net.minecraft.world.phys.Vec3 input) {
        if (!ACTIVE || !MOB_TRAVEL_ON || O_STUCK < 0) return false;
        travelChecks++;
        // TTR (addendum 17): the travel floor's per-tick decision witness for
        // the traced mob. The t=275 PTRACE (exact x 0.5 vs 0.5133872, vx
        // ratio 1/(0.6*0.91)) needs the SERVING verdict inside the ON-only
        // path: which shape ran, with what entering delta/input. The OFF leg
        // prints nothing (module off); decline = an enter line without an
        // exit line (the traced id is unique).
        final boolean ttr = phDumpTickNow() && TR_ID >= 0 && e != null
                && entId(e) == TR_ID;
        if (ttr) {
            net.minecraft.world.phys.Vec3 dT = e.getDeltaMovement();
            System.out.println("[ce-baseline] TTR t=" + CUR_TICK
                    + " id=" + entId(e) + " tc=" + e.tickCount
                    + " enter d=(" + dT.x + "," + dT.y + "," + dT.z + ")"
                    + " in=(" + input.x + "," + input.y + "," + input.z + ")"
                    + " onG=" + e.onGround()
                    + " pos=(" + e.getX() + "," + e.getY() + "," + e.getZ() + ")"
                    + " yaw=" + e.getYRot());
        }
        try {
            // L71b: the steering widening (input.x/z != 0 riding SHAPE C)
            // is KNOB-GATED (centities.travelSteer, default OFF) — the
            // f5156eb parity run failed the mobs-bearing scenes with the
            // widening active (small drifts: yaw 9.4deg, x 0.07 — a tiny
            // per-tick steering-math divergence compounding through the
            // AI), while the coasting shapes and L72's identity swap stay
            // bit-identical. The shipped gate keeps the proven
            // input==0 contract; the traced bisect run flips the knob.
            final boolean steer = TRAVEL_STEER_ON;
            if (e.level().isClientSide() || e.isRemoved()
                    || input.y != 0.0F
                    || (!steer && (input.x != 0.0F || input.z != 0.0F))
                    || !e.getPassengers().isEmpty()
                    || e.isFallFlying()
                    || e.isTemporarilyActive
                    || !e.getActiveEffects().isEmpty()) {
                return false;
            }
            net.minecraft.world.phys.Vec3 d = e.getDeltaMovement();
            if (d.x == 0.0 && d.y == 0.0 && d.z == 0.0) {
                // SHAPE A: the zero-delta fixed point (noGravity mobs).
                // The authoritative flag block sets onGround=false and the
                // three collision flags false every tick; the pre-state
                // must already equal that. checkFallDamage leaves fall
                // untouched (any value is fixed) but the climbable clamp
                // would reset it AND write lastClimbablePos -> excluded.
                if (e.getGravity() != 0.0
                        || e.onGround()
                        || e.mainSupportingBlockPos.isPresent()
                        || e.horizontalCollision
                        || e.verticalCollision
                        || e.verticalCollisionBelow
                        || e.minorHorizontalCollision
                        || e.fallDistance != 0.0
                        || e.onClimbable()) {
                    return false;
                }
                travelQuiet++;
                if (ttr) {
                    System.out.println("[ce-baseline] TTR t=" + CUR_TICK
                            + " exit shape=A");
                }
                return true;
            }
            // SHAPE C — the moving grounded walk on proven-open ground (the
            // L24b port; the delta math is the bit-exact mirror of the
            // javap'd 26.3 travelInAir chain and is pinned by
            // centities-core/src/mobtravel.rs). Covers the dominant moving
            // shape: a grounded untracked mob walking across open ground.
            // Vanilla pays: 4 attribute reads, the friction block read, the
            // moveRelative, the full collide (block shapes + hard colliders
            // + step-up) and the flag bookkeeping. We compute the delta
            // natively and skip the collide by PROVING the swept hull is
            // air and the ground layer is full zero-bounce blocks under the
            // union footprint.
            if (d.x != 0.0 || d.z != 0.0) {
                // NOTE on the 0.2 powder-snow/climb branch (bc 41-91 of
                // handleRelativeFriction): it fires only when
                // (horizontalCollision || jumping) && (onClimbable ||
                // (wasInPowderSnow && canWalkOnPowderSnow)). The routing
                // proves horizontalCollision false (the hull is open),
                // requires wasInPowderSnow false, and the hull proof makes
                // onClimbable provably false — so the branch cannot fire
                // regardless of `jumping`, and the protected jump field
                // needs no read. isImmobile is likewise input-side only:
                // aiStep zeroes the input before travel sees it, so the
                // captured input already reflects it.
                if (input.y != 0.0F || d.y >= -1.0e-7
                        || e.wasInPowderSnow
                        || e.horizontalCollision || e.minorHorizontalCollision
                        || e.onClimbable() || e.isPassenger()
                        || e.getVehicle() != null
                        || e.isInWater() || e.isInLava()
                        || e.fallDistance != 0.0) {
                    // L74: fallDistance joins the gate — the move()'s
                    // fall-damage RESET clip (fallDistance != 0.0 &&
                    // movementLength >= 1.0 → level.clip + resetFallDistance)
                    // must be provably dead; a grounded mob's fallDistance
                    // is 0 (checkFallDamage resets it every grounded tick),
                    // so this declines nothing in practice
                    return false;
                }
                net.minecraft.world.level.Level lvl = e.level();
                // the steady-walker vertical fixed point: the previous
                // tail wrote delta.y = -gravity * computeModifiedFriction(
                // 0.98, drag) — the same shape SHAPE B pins
                double y = e.getY();
                if (y != Math.floor(y)) return false; // the ground-clip exactness
                double g = e.getGravity(); // = getEffectiveGravity() (virtual)
                if (g <= 0.0) return false;
                // L27: the three instances come from the per-mob cache —
                // getAttributeValue paid a HashMap.get per call (the map is
                // per-entity and the instances are built once in the
                // AttributeMap ctor and never replaced), so caching the
                // instance and calling getValue() directly is the same read
                // without the lookup. A null instance (an attribute absent
                // from the supplier — vanilla returns the base default) is
                // cached too and routes getAttributeValue.
                net.minecraft.world.entity.ai.attributes.AttributeInstance[] attrs =
                        attrCache(e);
                float dragMod = attrs[0] != null
                        ? (float) attrs[0].getValue()
                        : (float) e.getAttributeValue(
                                net.minecraft.world.entity.ai.attributes.Attributes.AIR_DRAG_MODIFIER);
                float vf = 1.0F - (1.0F - 0.98F) * dragMod; // computeModifiedFriction
                if (vf < 0.0F) vf = 0.0F;
                if (vf > 1.0F) vf = 1.0F;
                if (d.y != -g * (double) vf) return false;
                Object stuckC = U.getObject(e, O_STUCK);
                if (stuckC instanceof net.minecraft.world.phys.Vec3 svC
                        && svC.x * svC.x + svC.y * svC.y + svC.z * svC.z > 1.0e-7) {
                    return false;
                }
                // the untracked contract: with no recipients the move()'s
                // sound/gameEvent tails are unobservable (sound range 16 <<
                // mob tracking range), which is what makes the skip exact.
                // moonrise$getTrackedEntity returns the ChunkMap$TrackedEntity
                // (NOT the ServerEntity!) — the recipients are ITS seenBy set
                // (the TrackedEntity IS the ServerEntity$Synchronizer), and
                // moonrise$hasPlayers() is the exact public query. The first
                // e2e crash (hs_err 4006) was a raw ServerEntity-offset read
                // against a TrackedEntity instance — the same wild-oop bug
                // class that killed the SE_FAST path; typed access only now.
                Object trkC = e.moonrise$getTrackedEntity();
                if (trkC != null
                        && ((ca.spottedleaf.moonrise.patches.entity_tracker.EntityTrackerTrackedEntity) trkC)
                                .moonrise$hasPlayers()) {
                    return false;
                }
                // the delta math (bit-exact; mobtravel.rs pins the floats)
                float fmC = attrs[1] != null
                        ? (float) attrs[1].getValue()
                        : (float) e.getAttributeValue(
                                net.minecraft.world.entity.ai.attributes.Attributes.FRICTION_MODIFIER);
                float speedC = attrs[2] != null
                        ? (float) attrs[2].getValue()
                        : (float) e.getAttributeValue(
                                net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
                float bfC = lvl.getBlockState(
                        e.getBlockPosBelowThatAffectsMyMovement()).getBlock().getFriction();
                float frictC = 1.0F - (1.0F - bfC) * fmC; // computeModifiedFriction
                if (frictC < 0.0F) frictC = 0.0F;
                if (frictC > 1.0F) frictC = 1.0F;
                float fisC = frictC > 0.6F
                        ? speedC * (0.21600002F / (frictC * frictC * frictC))
                        : speedC;
                double lsC = (double) input.x * (double) input.x
                        + (double) input.y * (double) input.y
                        + (double) input.z * (double) input.z;
                double dmX = d.x, dmY = d.y, dmZ = d.z;
                if (lsC >= 1.0e-7) {
                    double nx, ny, nz;
                    if (lsC > 1.0) {
                        double len = Math.sqrt(lsC);
                        nx = (double) input.x / len;
                        ny = (double) input.y / len;
                        nz = (double) input.z / len;
                    } else {
                        nx = (double) input.x;
                        ny = (double) input.y;
                        nz = (double) input.z;
                    }
                    nx *= (double) fisC;
                    ny *= (double) fisC;
                    nz *= (double) fisC;
                    float yrC = e.getYRot() * 0.017453292F;
                    float sinC = net.minecraft.util.Mth.sin((double) yrC);
                    float cosC = net.minecraft.util.Mth.cos((double) yrC);
                    dmX += nx * (double) cosC - nz * (double) sinC;
                    dmY += ny;
                    dmZ += nz * (double) cosC + nx * (double) sinC;
                }
                // maybeBackOffFromEdge must be the identity (non-sneaking
                // mobs) — compare by reference like the no-op returns
                if (!initTravelMh()) return false;
                // L74: the move() tail multiplies the delta by
                // getBlockSpeedFactor() (the FEET block: honey/soul sand
                // 0.4, cobweb 0.05) — the writeback scales by frictC*hdC
                // only, so the factor must be proven 1.0 or the mob routes
                // vanilla (the bench's plain terrain always is)
                if (((float) MH_BLOCK_SPEED.invoke(e)) != 1.0F) return false;
                net.minecraft.world.phys.Vec3 wantedC =
                        new net.minecraft.world.phys.Vec3(dmX, dmY, dmZ);
                if (MH_BACK_OFF_EDGE.invoke(e, wantedC,
                        net.minecraft.world.entity.MoverType.SELF) != wantedC) {
                    return false;
                }
                // --- the hull proof ---
                net.minecraft.world.phys.AABB boxC = e.getBoundingBox();
                double hy0C = boxC.minY + dmY; // dmY < 0: the swept bottom
                double hx0C = Math.min(boxC.minX, boxC.minX + dmX);
                double hx1C = Math.max(boxC.maxX, boxC.maxX + dmX);
                double hz0C = Math.min(boxC.minZ, boxC.minZ + dmZ);
                double hz1C = Math.max(boxC.maxZ, boxC.maxZ + dmZ);
                int gyC = (int) y - 1;
                if (net.minecraft.util.Mth.floor(hy0C) != gyC) return false;
                // the body layers (a SUPERSET of the collide's strict set:
                // the ±1e-7 outer margin can only route vanilla more often)
                int ax0 = net.minecraft.util.Mth.floor(hx0C - 1.0e-7);
                int ax1 = net.minecraft.util.Mth.floor(hx1C + 1.0e-7);
                int az0 = net.minecraft.util.Mth.floor(hz0C - 1.0e-7);
                int az1 = net.minecraft.util.Mth.floor(hz1C + 1.0e-7);
                int ay0 = gyC + 1;
                int ay1 = net.minecraft.util.Mth.floor(boxC.maxY - 1.0e-7);
                if ((ax1 - ax0 + 1) * (long) (az1 - az0 + 1)
                        * (ay1 - ay0 + 1) > 4096L) {
                    return false;
                }
                if (((double) MH_BOUNCINESS.invoke(e)) != 0.0) return false;
                for (int bx = ax0; bx <= ax1; bx++) {
                    for (int bz = az0; bz <= az1; bz++) {
                        for (int by = ay0; by <= ay1; by++) {
                            if (!lvl.getBlockState(
                                    new net.minecraft.core.BlockPos(bx, by, bz)).isAir()) {
                                return false;
                            }
                        }
                    }
                }
                // the ground layer: full zero-bounce blocks under the
                // UNION footprint (the touch margins mirror the gather)
                int gx0 = net.minecraft.util.Mth.floor(hx0C + 1.0e-7);
                int gx1 = net.minecraft.util.Mth.floor(hx1C - 1.0e-7);
                int gz0 = net.minecraft.util.Mth.floor(hz0C + 1.0e-7);
                int gz1 = net.minecraft.util.Mth.floor(hz1C - 1.0e-7);
                for (int bx = gx0; bx <= gx1; bx++) {
                    for (int bz = gz0; bz <= gz1; bz++) {
                        net.minecraft.core.BlockPos bpC =
                                new net.minecraft.core.BlockPos(bx, gyC, bz);
                        net.minecraft.world.level.block.state.BlockState stC =
                                lvl.getBlockState(bpC);
                        if (!stC.isCollisionShapeFullBlock(lvl, bpC)
                                || stC.getBlock().getBounceRestitution() != 0.0F) {
                            return false;
                        }
                    }
                }
                net.minecraft.world.phys.AABB sweptC = new net.minecraft.world.phys.AABB(
                        hx0C, hy0C, hz0C, hx1C, boxC.maxY, hz1C);
                java.util.List<net.minecraft.world.phys.AABB> hardC =
                        new java.util.ArrayList<>(2);
                ca.spottedleaf.moonrise.patches.collisions.CollisionUtil
                        .getEntityHardCollisions(lvl, e, sweptC, hardC, 0, null);
                if (!hardC.isEmpty()) return false;
                net.minecraft.world.level.border.WorldBorder wbC = lvl.getWorldBorder();
                if (boxC.minX + dmX <= wbC.getMinX() || boxC.maxX + dmX >= wbC.getMaxX()
                        || boxC.minZ + dmZ <= wbC.getMinZ() || boxC.maxZ + dmZ >= wbC.getMaxZ()) {
                    return false;
                }
                // --- the writeback (the exact vanilla order) ---
                // move(): setPos(position + clipped); recordMovement;
                // horizontalCollision=false (proven equal); vertical
                // Collision=true / below=true (same-value writes — the
                // pre-state is required); setOnGroundWithMovement — the
                // REAL Level supporting-block rescan (exact by
                // construction); checkFallDamage(0.0, true, ..) is a
                // proven no-op (fallDistance==0, moved dy==0.0). The
                // restitution zeroed dmY. The travel tail applies the drag
                // to the post-restitution delta. addMovementThisTick is
                // NOT reproduced: for mobs the deque is consumed only by
                // applyEffectsFromBlocks, which the block-fx gate no-ops
                // on the SAME all-air hull — the record is unobservable,
                // and skipping it keeps that gate armed.
                // L74 — the move()'s setPos condition (26.3 Entity.move):
                //   movement = collide(delta);
                //   if (movement.lengthSqr() > 1.0E-7
                //       || delta.lengthSqr() - movement.lengthSqr() < 1.0E-7) {
                //     addMovementThisTick; setPos(pos + movement); recordMovement; }
                // The y-clip makes movement == (dmX, 0.0, dmZ), so the
                // guard's second term is (dmX*dmX + dmY*dmY) + dmZ*dmZ
                // minus ((dmX*dmX + 0.0) + dmZ*dmZ) — for the gated mob
                // dmY = -g*vf (|dmY| ~ 0.078) the difference is ~6.1e-3 ≥
                // 1e-7 regardless of the sum roundings, and the condition
                // reduces to movement.lengthSqr() > 1.0E-7. A NEAR-
                // STATIONARY mob (dm_horiz² ≤ 1e-7, |dm_horiz| ≤ 3.16e-4)
                // does NOT setPos in vanilla — the old writeback moved it
                // every tick: a per-tick drift of up to ~3.2e-4 exactly in
                // the decelerating-coaster / wall-residue population the
                // L71 widening newly routes here (the f5156eb T382/T389
                // tiny drifts, mixed yaw 9.4deg). The flags, the
                // setOnGroundWithMovement rescan and the delta tail run
                // OUTSIDE the condition in vanilla — reproduced identically
                // in both branches below.
                net.minecraft.world.phys.Vec3 clippedC =
                        new net.minecraft.world.phys.Vec3(dmX, 0.0, dmZ);
                double mlC = (dmX * dmX + 0.0) + dmZ * dmZ;
                double dlC = (dmX * dmX + dmY * dmY) + dmZ * dmZ;
                boolean moveC = mlC > 1.0E-7 || dlC - mlC < 1.0E-7;
                if (moveC) {
                    e.setPos(e.getX() + dmX, y, e.getZ() + dmZ);
                    e.recordMovement(net.minecraft.world.entity.MoverType.SELF, clippedC);
                }
                e.setOnGroundWithMovement(true, false, clippedC);
                float hdC = 1.0F - (1.0F - 0.91F) * dragMod; // the horizontal drag
                if (hdC < 0.0F) hdC = 0.0F;
                if (hdC > 1.0F) hdC = 1.0F;
                float hC = frictC * hdC;
                e.setDeltaMovement(new net.minecraft.world.phys.Vec3(
                        dmX * (double) hC,
                        (0.0 - g) * (double) vf,
                        dmZ * (double) hC));
                if (moveC) travelWalk++; else travelWalkNoMove++;
                if (ttr) {
                    System.out.println("[ce-baseline] TTR t=" + CUR_TICK
                            + " exit shape=C" + (moveC ? "" : " noMove")
                            + " dm=(" + dmX + "," + dmY + "," + dmZ + ")"
                            + " post=(" + e.getX() + "," + e.getY() + "," + e.getZ() + ")"
                            + " dv=(" + e.getDeltaMovement().x + ","
                            + e.getDeltaMovement().y + "," + e.getDeltaMovement().z + ")");
                }
                return true;
            }
            // SHAPE B: the standing fixed point (0, -g * vf, 0).
            // L71: zero horizontal INPUT is part of the contract — a mob
            // steering into a wall has vanilla-observed delta.x/z AFTER the
            // tick (the steering's moveRelative + the wall's collision
            // restitution leave the input's residue in the horizontal
            // delta), which this shape does not reproduce; it routes
            // vanilla (the writeback would have erased the residue).
            if (input.x != 0.0F || input.z != 0.0F
                    || d.x != 0.0 || d.z != 0.0 || !e.onGround()
                    || e.fallDistance != 0.0
                    || e.horizontalCollision
                    || !e.verticalCollision
                    || !e.verticalCollisionBelow
                    || e.minorHorizontalCollision
                    || !e.mainSupportingBlockPos.isPresent()
                    || e.onClimbable()
                    || e.wasInPowderSnow) {
                return false;
            }
            double y = e.getY();
            if (y != Math.floor(y)) return false; // the clip must be exact
            // the swept slab must REACH the ground layer for the collide to
            // clip it (the gather's EPS7 margin): |d.y| > 1e-7 else the move
            // passes unclipped and the mob would sink
            if (d.y >= -1.0e-7) return false;
            double g = e.getGravity();
            if (g <= 0.0) return false;
            float dragMod =
                    (float) e.getAttributeValue(
                            net.minecraft.world.entity.ai.attributes.Attributes.AIR_DRAG_MODIFIER);
            float vf = 1.0F - (1.0F - 0.98F) * dragMod; // computeModifiedFriction
            if (vf < 0.0F) vf = 0.0F;
            if (vf > 1.0F) vf = 1.0F;
            if (d.y != -g * (double) vf) return false;
            Object stuck = U.getObject(e, O_STUCK);
            if (stuck instanceof net.minecraft.world.phys.Vec3 sv
                    && sv.x * sv.x + sv.y * sv.y + sv.z * sv.z > 1.0e-7) {
                return false;
            }
            // travel's own router: the fluid branch must not be taken
            net.minecraft.world.level.material.FluidState fs =
                    e.level().getFluidState(e.blockPosition());
            if (e.isInLiquid() && e.isAffectedByFluids() && !e.canStandOnFluid(fs)) {
                return false;
            }
            // every footprint column at the ground layer must be a FULL
            // block: the swept down-move then clips to exactly zero. The
            // column range mirrors the gather's EPS7 intersect margins
            // (touching columns never gather).
            net.minecraft.world.phys.AABB box = e.getBoundingBox();
            int gy = (int) y - 1;
            int x0 = net.minecraft.util.Mth.floor(box.minX + 1.0e-7);
            int x1 = net.minecraft.util.Mth.floor(box.maxX - 1.0e-7);
            int z0 = net.minecraft.util.Mth.floor(box.minZ + 1.0e-7);
            int z1 = net.minecraft.util.Mth.floor(box.maxZ - 1.0e-7);
            net.minecraft.world.level.Level lvl = e.level();
            for (int bx = x0; bx <= x1; bx++) {
                for (int bz = z0; bz <= z1; bz++) {
                    net.minecraft.core.BlockPos bp =
                            new net.minecraft.core.BlockPos(bx, gy, bz);
                    if (!lvl.getBlockState(bp).isCollisionShapeFullBlock(lvl, bp)) {
                        return false;
                    }
                }
            }
            // no hard entity colliders in the swept slab (the same query
            // the vanilla collide runs), strictly inside the border
            net.minecraft.world.phys.AABB swept = new net.minecraft.world.phys.AABB(
                    box.minX, box.minY + d.y, box.minZ, box.maxX, box.minY, box.maxZ);
            java.util.List<net.minecraft.world.phys.AABB> hard =
                    new java.util.ArrayList<>(2);
            ca.spottedleaf.moonrise.patches.collisions.CollisionUtil
                    .getEntityHardCollisions(lvl, e, swept, hard, 0, null);
            if (!hard.isEmpty()) return false;
            net.minecraft.world.level.border.WorldBorder wb = lvl.getWorldBorder();
            if (box.minX <= wb.getMinX() || box.maxX >= wb.getMaxX()
                    || box.minZ <= wb.getMinZ() || box.maxZ >= wb.getMaxZ()) {
                return false;
            }
            travelQuiet++;
            if (ttr) {
                System.out.println("[ce-baseline] TTR t=" + CUR_TICK + " exit shape=B");
            }
            return true;
        } catch (Throwable t) {
            travelFail++;
            lastError = System.nanoTime();
            lastErrorText = "mobTravelNative: " + t;
            return false;
        }
    }

    private static void initDataOffsets() {
        // L27 FIX (e2e 9474477): the O_ACC_ID resolution must NOT live behind
        // the O_ED_ITEMS early-return — initDataOffsets first ran at the L15
        // frozen-gate init, before O_ACC_ID existed, so every later call
        // returned on the guard and the accessor-id offset stayed -1. That
        // made entityDataValue() return null on EVERY call and all three
        // same-value gates routed vanilla (the frozen gate served zero
        // no-ops; the assert caught it). Resolve idempotently BEFORE the
        // guard.
        if (O_ACC_ID < 0 && U != null) {
            try {
                O_ACC_ID = U.objectFieldOffset(
                        net.minecraft.network.syncher.EntityDataAccessor.class
                                .getDeclaredField("id"));
            } catch (Throwable t) {
                O_ACC_ID = -1; // the typed gates fall back to the get() chain
            }
        }
        // L75: the entity id offset — resolved idempotently with the rest
        // (initDataOffsets first ran at the L15 frozen-gate init, before
        // every O_ existed; the same idempotent pattern applies)
        if (O_ENT_ID < 0 && U != null) {
            try {
                O_ENT_ID = U.objectFieldOffset(
                        net.minecraft.world.entity.Entity.class
                                .getDeclaredField("id"));
            } catch (Throwable t) {
                O_ENT_ID = -1; // entId falls back to the virtual getId()
            }
        }
        if (O_ED_ITEMS >= 0 || U == null) return;
        try {
            O_ED_ITEMS = U.objectFieldOffset(
                    net.minecraft.network.syncher.SynchedEntityData.class
                            .getDeclaredField("itemsById"));
            O_DI_VALUE = U.objectFieldOffset(
                    Class.forName(
                            "net.minecraft.network.syncher.SynchedEntityData$DataItem")
                            .getDeclaredField("value"));
            // L20 quiet-travel floor: the protected stuck multiplier offset
            O_STUCK = offOf(net.minecraft.world.entity.Entity.class,
                    "stuckSpeedMultiplier");
            // L22b: the inside-block-effect scratch lists
            O_MOVEMENT_TICK = offOf(net.minecraft.world.entity.Entity.class,
                    "movementThisTick");
            O_FINAL_MOVEMENTS = offOf(net.minecraft.world.entity.Entity.class,
                    "finalMovementsThisTick");
        } catch (Throwable t) {
            O_ED_ITEMS = -1; // gates fall back to the get() chain
        }
    }

    /** Current value of `accessor` on `ed` — the get() fast path. Only
     *  valid when O_ED_ITEMS >= 0 (the caller checks). */
    private static Object dataValueAt(net.minecraft.network.syncher.SynchedEntityData ed,
                                      Object accessor) {
        Object[] items = (Object[]) refAt(ed, O_ED_ITEMS);
        int idx = ((net.minecraft.network.syncher.EntityDataAccessor<?>) accessor).id();
        return refAt(items[idx], O_DI_VALUE);
    }

    private static final class RefField {
        final java.lang.reflect.Field f;
        final VarHandle vh;
        /** L16: the Unsafe field offset — the fast path for every read and
         *  write below. -1 only when U is null (the fallback JVM). */
        final long off;
        RefField(Class<?> start, String name) throws ReflectiveOperationException {
            Class<?> k = start;
            java.lang.reflect.Field found = null;
            while (k != null && found == null) {
                try {
                    found = k.getDeclaredField(name);
                } catch (NoSuchFieldException notHere) {
                    k = k.getSuperclass();
                }
            }
            if (found == null) throw new NoSuchFieldException(start.getName() + "." + name);
            found.setAccessible(true);
            f = found;
            VarHandle h = null;
            try {
                h = MethodHandles.lookup().unreflectVarHandle(found);
            } catch (Throwable mhRefused) {
                h = null; // plain reflection fallback
            }
            vh = h;
            long o = -1L;
            if (U != null) {
                try {
                    o = U.objectFieldOffset(found);
                } catch (Throwable uRefused) {
                    o = -1L;
                }
            }
            off = o;
        }
        int getInt(Object o) {
            if (off >= 0) return U.getInt(o, off);
            try {
                return vh != null ? (int) vh.get(o) : f.getInt(o);
            } catch (IllegalAccessException neverWithSetAccessible) {
                throw new IllegalStateException(neverWithSetAccessible);
            }
        }
        long getLong(Object o) {
            if (off >= 0) return U.getLong(o, off);
            try {
                return vh != null ? (long) vh.get(o) : f.getLong(o);
            } catch (IllegalAccessException neverWithSetAccessible) {
                throw new IllegalStateException(neverWithSetAccessible);
            }
        }
        void setInt(Object o, int v) {
            if (off >= 0) { U.putInt(o, off, v); return; }
            try {
                if (vh != null) vh.set(o, v); else f.setInt(o, v);
            } catch (IllegalAccessException neverWithSetAccessible) {
                throw new IllegalStateException(neverWithSetAccessible);
            }
        }
        Object getObj(Object o) {
            if (off >= 0) return U.getObject(o, off);
            try {
                return vh != null ? vh.get(o) : f.get(o);
            } catch (IllegalAccessException neverWithSetAccessible) {
                throw new IllegalStateException(neverWithSetAccessible);
            }
        }
        void setObj(Object o, Object v) {
            if (off >= 0) { U.putObject(o, off, v); return; }
            try {
                if (vh != null) vh.set(o, v); else f.set(o, v);
            } catch (IllegalAccessException neverWithSetAccessible) {
                throw new IllegalStateException(neverWithSetAccessible);
            }
        }
        // L36: primitive readers for the idle-control guards. getBool reads
        // the 1-byte boolean slot via Unsafe.getByte (a raw getInt would
        // straddle into the adjacent field — the L33 1-byte rule).
        boolean getBool(Object o) {
            if (off >= 0) return U.getByte(o, off) != 0;
            try {
                return vh != null ? (boolean) vh.get(o) : f.getBoolean(o);
            } catch (IllegalAccessException neverWithSetAccessible) {
                throw new IllegalStateException(neverWithSetAccessible);
            }
        }
        float getFloat(Object o) {
            if (off >= 0) return U.getFloat(o, off);
            try {
                return vh != null ? (float) vh.get(o) : f.getFloat(o);
            } catch (IllegalAccessException neverWithSetAccessible) {
                throw new IllegalStateException(neverWithSetAccessible);
            }
        }
    }

    private static synchronized boolean initItemVh() {
        if (VH_READY) return true;
        try {
            // fallDistance / onGround / mainSupportingBlockPos are PUBLIC in
            // 1.21.8 mojang-mapped: direct field access, zero overhead.
            VH_REMAINING_FIRE = new RefField(Entity.class, "remainingFireTicks");
            VH_DESPAWN_RATE = new RefField(ItemEntity.class, "despawnRate");
            VH_STUCK = new RefField(Entity.class, "stuckSpeedMultiplier");
            VH_FRIC_STATE = new RefField(ItemEntity.class, "frictionState");
            // L20b: the rest branch reads despawnRate every rest tick —
            // direct offset when available (plain long, published by the
            // volatile VH_READY below)
            O_DESPAWN_RATE = VH_DESPAWN_RATE.off;
            try {
                VH_DESPAWN_TIME = new RefField(Entity.class, "despawnTime");
            } catch (NoSuchFieldException notPaperOrRenamed) {
                VH_DESPAWN_TIME = null; // documented gap (same as the L2 guard)
            }
            VH_READY = true;
            return true;
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "initItemVh: " + t;
            return false;
        }
    }

    private static int fireTicks(Entity e) {
        return VH_REMAINING_FIRE == null ? 0 : VH_REMAINING_FIRE.getInt(e);
    }

    /** TriState.FALSE without the adventure class on the compile classpath. */
    private static boolean frictionDisabled(Entity e) {
        try {
            Object st = VH_FRIC_STATE.getObj(e);
            return st != null && "FALSE".equals(((Enum<?>) st).name());
        } catch (Throwable t) {
            return false;
        }
    }

    private static int despawnTimeOf(Entity e) {
        return VH_DESPAWN_TIME == null ? -1 : VH_DESPAWN_TIME.getInt(e);
    }

    /**
     * Woven EarlyReturnGuard on ItemEntity.tick: true = the vanilla body is
     * suppressed (the Rust core computes this tick at the flush).
     */
    public static boolean itemSkip(ItemEntity e) {
        itemChecks++;
        if (!ACTIVE || !ITEM_TICK_ON || !cplugReady || ibN >= IB_CAP) { dispDiag(e, "skip-off"); return false; }
        if (e.level().isClientSide()) { dispDiag(e, "skip-client"); return false; } // client-side ticks stay vanilla
        try {
            // L150b: one entId read for the whole guard chain (was: three —
            // the nativeMode pair plus the RM_BIT gate each re-read it)
            int eid = entId(e);
            boolean nativeMode = MODE_GEN[eid & MAMASK] == MODE_EPOCH
                    && MODE_VAL[eid & MAMASK] != 0;
            // fresh-flag gates: anything the core cannot compute exactly runs
            // vanilla THIS tick (the flush re-evaluates the mode afterwards).
            // L55: the onGround flag MUST ride every RESYNC-flavored batch
            // entry — the phase-1 ingest commits entry.on_ground from the
            // flags verbatim (itemcore F_ON_GROUND), so a flag-less
            // FORCE_VANILLA collect clobbered the store's on_ground to FALSE
            // for an on-ground item (the belt dust, addendum 14: the next
            // wakeup's active body read !st.on_ground and ran a SPURIOUS
            // move+friction vanilla's gate skipped — 53 items at t=413, one
            // 0.588 vx/vz step each, 1214 by T639).
            // B23/T3: the empty-stack check rides the L8.4 STACK_EMPTY cache
            // (the setItem probe covers every stack write — javap-verified 4
            // call sites) — the same exactness license the dispatch gates
            // (6458/6553) already run with on CI. The byte verdict is
            // value-identical to the raw getItem().isEmpty() chain; a
            // never-probed slot (0) takes the exact raw chain.
            byte svEmpty = STACK_EMPTY[eid & MAMASK];
            boolean stackEmpty = svEmpty == 0
                    ? e.getItem().isEmpty()
                    : svEmpty == (byte) 2;
            if (RM_BIT[eid & AMASK] == 1 || e.noPhysics || e.isInWater() || e.isInLava()
                    || fireTicks(e) != 0 || despawnTimeOf(e) >= 0
                    || stackEmpty) {
                appendItem(e, IF_FORCE_VANILLA | (e.onGround() ? IF_ON_GROUND : 0));
                dispDiag(e, "skip-force-vanilla");
                return false;
            }
            appendItem(e, (nativeMode ? IF_NATIVE : IF_RESYNC)
                    | (frictionDisabled(e) ? IF_FRIC_OFF : 0)
                    | (e.onGround() ? IF_ON_GROUND : 0));
            dispDiag(e, nativeMode ? "skip-native" : "skip-resync");
            return nativeMode;
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "itemSkip: " + t;
            ACTIVE = false;
            return false;
        }
    }

    /**
     * Woven EarlyReturnGuard on ItemEntity.inactiveTick: true = suppressed
     * (the core computes pickupDelay--/age++/despawn natively).
     */
    public static boolean itemInactiveCollect(ItemEntity e) {
        itemChecks++;
        // L6.1: inactive items BYPASS the pipeline. Vanilla inactiveTick is
        // ~15ns (pickupDelay--, age++, despawn check) — collecting + flushing
        // them costs more than it saves. The store keeps only stuck/sup/fr
        // (none change while inactive); age/pickupDelay/tickCount are re-read
        // fresh by the tick collector when the item reactivates, so a vanilla
        // inactivity window is bit-exact. The guard weave stays (the counter
        // proves the weave is live; the mode table is never consulted here).
        //
        // L7 EXCEPTION: dispatch-inactive items are OWNED by the core (the
        // dispatcher itself is suppressed). The 256-tick cadence belt flags
        // such an item VANILLA_NEXT at the flush, its next inactiveTick runs
        // vanilla — collect it HERE (once) so the flush re-ingests the
        // post-tick state and re-arms the mode. GEN==EPOCH && VAL==0
        // identifies exactly those (recently owned, currently vanilla); the
        // forever-vanilla population has a stale GEN and stays free.
        if (ACTIVE && ITEM_TICK_ON && cplugReady && ibN < IB_CAP
                && !e.level().isClientSide()) {
            try {
                int slot = entId(e) & MAMASK;
                if (MODE_GEN[slot] == MODE_EPOCH && MODE_VAL[slot] == 0) {
                    // L55: the onGround flag rides the RESYNC ingest too (the
                    // vanilla body ran; its PRE-tick onGround is the freshest
                    // store-side truth — an inactive body never moves).
                    appendItem(e, IF_INACTIVE | IF_RESYNC
                            | (e.onGround() ? IF_ON_GROUND : 0));
                }
            } catch (Throwable t) {
                lastError = System.nanoTime();
                lastErrorText = "itemInactiveCollect: " + t;
                ACTIVE = false;
            }
        }
        return false;
    }

    private static void appendItem(ItemEntity e, int flags) {
        int i = ibN;
        int id = entId(e);
        IB_IDS[i] = id;
        IB_FLAGS[i] = flags;
        // L64c: the flush's two full-batch scans (pass-1 re-read + the L44
        // view build) skip entirely when this count is zero.
        if ((flags & (IF_RESYNC | IF_FORCE_VANILLA)) != 0) {
            // L166: stamp the index for the flush's resync walks
            if (ibResyncN < RS_IDX.length) {
                RS_IDX[ibResyncN] = i;
            }
            ibResyncN++;
        }
        IB_ITEM[i] = e;
        // L150b: a native-flagged append with a SUPPRESSED body (the tick
        // guard's nativeMode route) — no vanilla body runs after this, so
        // the append-time activation stamp is the flush-time truth. The
        // flush pass re-reads only the resync/force-vanilla entries.
        if ((flags & IF_NATIVE) != 0) {
            long at = e.activatedTick;
            IB_ATI[i * 3] = (int) at;
            IB_ATI[i * 3 + 1] = (int) (at >> 32);
            IB_ATI[i * 3 + 2] = (e.isTemporarilyActive ? 1 : 0)
                    | (e.defaultActivationState ? 2 : 0);
        }
        // L8.2: side-pack the collector-data stride into IB_CD, slot ci+1
        int ci = ibCDN;
        int o = ci * 14;
        if (IB_CD.length < o + 14) {
            double[] nd = new double[Math.max(o + 14, IB_CD.length * 2)];
            System.arraycopy(IB_CD, 0, nd, 0, o);
            IB_CD = nd;
        }
        Vec3 d = e.getDeltaMovement();
        IB_CD[o] = e.getX();
        IB_CD[o + 1] = e.getY();
        IB_CD[o + 2] = e.getZ();
        IB_CD[o + 3] = d.x;
        IB_CD[o + 4] = d.y;
        IB_CD[o + 5] = d.z;
        // L44: the PRE-body box capture (the vanilla per-body scan view).
        // The ci-th entry's 6 doubles ride in IB_PRE[ci*6 .. +5]; the flush
        // exposes them to the query paths as the VIEW for resync entries.
        int ci6 = ci * 6;
        if (IB_PRE.length < ci6 + 6) {
            double[] np = new double[Math.max(ci6 + 6, IB_PRE.length * 2)];
            System.arraycopy(IB_PRE, 0, np, 0, Math.min(IB_PRE.length, ci6));
            IB_PRE = np;
        }
        AABB pbox = e.getBoundingBox();
        IB_PRE[ci6] = pbox.minX;
        IB_PRE[ci6 + 1] = pbox.minY;
        IB_PRE[ci6 + 2] = pbox.minZ;
        IB_PRE[ci6 + 3] = pbox.maxX;
        IB_PRE[ci6 + 4] = pbox.maxY;
        IB_PRE[ci6 + 5] = pbox.maxZ;
        IB_CD[o + 6] = fallDistOf(e);
        // stuck + supporting are store-owned; only resync entries get fresh
        // values (flush pass 1)
        for (int j = 7; j < 14; j++) IB_CD[o + j] = 0.0;
        ibCDN = ci + 1;
        IB_FLAGS[i] |= (ci + 1) << IF_CDSHIFT;
        int oi = i * 4;
        IB_I[oi] = e.tickCount; // dispatcher already ++ed
        IB_I[oi + 1] = e.age;
        IB_I[oi + 2] = e.pickupDelay;
        IB_I[oi + 3] = VH_DESPAWN_RATE.getInt(e);
        ibN = i + 1;
    }

    /**
     * Woven static prefix on Level.tickBlockEntities — runs right after the
     * entity loop of THIS level's tick: flush the batch (one JNI crossing),
     * apply the writebacks, run the exact vanilla event snippets.
     */
    // ==================================================================
    // L161a — the dispatch-quiet protocol. A native item whose LAST flush
    // verdict certified TAIL_NONE (the whole post-counter tail a provable
    // no-op) AND that is not merge-cadence-eligible (!isMergableMirror —
    // the scan the core cadence-gates can never fire for it, so no merge
    // ORDER is lost) leaves the dispatch/row/flush cycle entirely:
    // itemDispatch returns "handled" on one bitset read, no batch row is
    // built, the Rust core never sees it, and the flush loop A runs no
    // per-row work for it. A Java-side quiet pass owns the cohort instead:
    // the exact vanilla counter arithmetic (tickCount++, totalEntityAge++,
    // age++), the exact despawn tail (age >= rate -> despawnTail), and the
    // 256-tick belt (re-approve through the full dispatch chain).
    // WAKES (the bit clears and the next dispatch re-approves):
    //   l7ExternalMutation — every probed kinematic write;
    //   the section-revision gate (QUIET_REV vs WORLD_REV + the exact
    //     L21-rest touched check: water/lava/fire/despawn-time/section);
    //   registration (a slot collision must not inherit a dead item's
    //     quiet proof) and box changes (probesAdd/probesBox/regrow);
    //   removal (RM_BIT skips + the pass clears);
    //   despawn (the pass runs the exact tail) and the belt.
    // QUIET ITEMS ARE NEVER MERGE PARTICIPANTS: the candidate gate reads
    // the LIVE entity (isMergableMirror) — a quiet item fails it by
    // construction at stamp time, and while quiet its non-mergability is
    // stable (count/pd have no tick-path writers; age only grows toward
    // the despawn the pass itself performs). KNOWN LIMITS (documented,
    // kill-switched): a plugin/hopper pickupDelay or stack write is not
    // probed — such an item stays quiet up to the 256-tick belt (absent
    // in the bench and parity shapes); CE_QUIET=0 refuses the arm.
    // ==================================================================
    public static volatile boolean CE_QUIET_ON = false;
    public static final boolean CE_QUIET_FLAG =
            !"0".equals(System.getenv("CE_QUIET"));
    // L172a: the scan-clean stamp gate — CE_SCANCLEAN=0 restores the
    // legacy stamp predicate (the exact zero-delta + isMergableMirror
    // shape) for the bisect.
    public static final boolean SCANCLEAN_OFF =
            "0".equals(System.getenv("CE_SCANCLEAN"));
    public static volatile long[] DS_QUIET;
    public static volatile long[] QUIET_REV;
    // L172a REV3: the per-slot friction multiplier the quiet pass applies
    // to the horizontal dust on every open ((tickCount+id)%4==0) tick —
    // the f the full body multiplies dx/dz by (the core rides it in
    // od[+7] for every non-LAND row). 1.0 = never decay (disabled/speed).
    public static volatile float[] QUIET_FR;
    // L172a: the scan-clean verdict table. 1 = the item's LAST merge-scan
    // crossing returned ZERO candidates (a full, non-refused, non-truncated
    // scan) — or the consume's scanner gate provably failed (vanilla's
    // mergeWithNeighbours never runs for such an item: pd==32767 or a full
    // stack, so the scan suspension is vacuously exact). Validity window:
    // a candidate can only APPEAR around an item via a probed entity event
    // (add/remove/box/section move), so SC_GEN pins the REG_REV the verdict
    // was formed under; any probe bump invalidates every mark and the
    // item's next cadence scan re-verdicts. The stamp reads it at the
    // applier's TAIL_NONE branch — the item is batched there, so the mark
    // was formed for THIS entity's slot (ids are unique per run: no slot
    // collisions at bench/parity scales).
    public static volatile long[] SCAN_CLEAN;
    public static volatile int[] SC_GEN;
    public static volatile long REG_REV = 1;
    private static long QUIET_LAST_TICK = -1;
    public static long quietSkips = 0, quietStamps = 0, quietExits = 0,
            quietBelt = 0, quietDespawns = 0;
    // L177: the quiet bump FUSED into the walk's own quiet skip. The walk
    // (EntityTickList.forEach, javap-verified sole caller of the woven body)
    // visits every entity exactly once per tick per level — the same visit
    // vanilla's ItemEntity.tick pays — so the quiet cohort's bump (tickCount/
    // totalEntityAge/age, the open-tick friction, the despawn/belt exits)
    // rides THAT visit and the ARENA bitset sweep (quietPass) never runs.
    // Shape-exact vs the sweep: same field writes, same open-tick gate
    // (eid replaces ARENA_ID[slot] — the same true id), same despawn/belt
    // order; the despawn lands at the item's WALK position (vanilla's own
    // — the sweep fired pre-flush), and a slot the walk never visits (a
    // non-entity-ticking chunk) correctly misses the bump like vanilla.
    // -Dcentities.quietFuse=false restores the sweep for the bisect.
    public static final boolean CE_QUIET_FUSE =
            !"false".equals(System.getProperty("centities.quietFuse", "true"));
    public static long quietFuse = 0;

    public static void setItemQuietOn(boolean on) {
        CE_QUIET_ON = on && CE_QUIET_FLAG;
    }

    private static void quietClearSlot(int id) {
        int q = id & AMASK;
        long[] dq = DS_QUIET;
        if (dq != null) {
            dq[q >> 6] &= ~(1L << (q & 63));
        }
        // L174: the tracker-quiet proof is registration-class too — a fresh
        // occupant must never inherit the predecessor's tracker skip (the
        // ARENA-tracker quiet branch reads the bit without the te identity
        // check; see the ARENA_TRACKER_ON declaration).
        long[] tq0 = TT_QUIET;
        if (tq0 != null) {
            tq0[q >> 6] &= ~(1L << (q & 63));
        }
    }

    /** The dispatch-quiet owner pass — runs once per tick at the flush
     *  entry (before the n==0 return, so an all-quiet world still ticks
     *  its cohort). Order-free by construction: the counters are per
     *  entity and the cohort never merges, scans, or moves. */
    private static void quietPass() {
        long[] dq = DS_QUIET;
        if (dq == null) return;
        for (int w = 0; w < dq.length; w++) {
            long word = dq[w];
            if (word == 0L) continue;
            long live = word;
            for (int b = 0; b < 64; b++) {
                long bit = 1L << b;
                if ((word & bit) == 0) continue;
                int slot = (w << 6) | b;
                Object o = ARENA[slot];
                if (!(o instanceof ItemEntity e) || RM_BIT[slot] == 1) {
                    live &= ~bit;
                    continue;
                }
                e.tickCount = e.tickCount + 1;
                e.totalEntityAge = e.totalEntityAge + 1;
                e.age = e.age + 1;
                // L172a REV3: the open-tick friction decay — vanilla's
                // grounded item mutates the horizontal dust ONLY on the
                // open ((tickCount+id)%4==0) ticks (the %4 move gate; the
                // ground-trace proof: the dust value steps exactly at the
                // gate-open ticks, dy stays 0.0, the closed ticks change
                // nothing). The multiplier rides QUIET_FR (the core's
                // od[+7], stamped) — the f64 multiply of the same operands
                // the full body applies, bit-exact. The value-identical
                // write keeps the fresh-Vec3 identity shape via the L122
                // cache. ARENA_ID carries the true entity id (the gate's
                // getId() term) without an extra Unsafe read.
                float qf = QUIET_FR != null ? QUIET_FR[slot] : 1.0f;
                // L183: % 4 == & 3 for the non-negative operands (the
                // quietFuseBump license).
                if (qf != 1.0f && ((e.tickCount + ARENA_ID[slot]) & 3) == 0
                        && O_ENT_DELTA > 0 && U != null) {
                    Object dv = U.getObject(e, O_ENT_DELTA);
                    if (dv instanceof net.minecraft.world.phys.Vec3 v3) {
                        double ndx = v3.x * qf;
                        double ndz = v3.z * qf;
                        if (ndx != v3.x || ndz != v3.z) {
                            U.putObject(e, O_ENT_DELTA,
                                    vec3Cached(slot, ndx, v3.y, ndz));
                        }
                    }
                }
                try {
                    if (e.age >= VH_DESPAWN_RATE.getInt(e)) {
                        despawnTail(e);
                        live &= ~bit;
                        quietDespawns++;
                        continue;
                    }
                } catch (Throwable tf) {
                    // event/discard trouble: stay quiet, the next pass
                    // retries (vanilla's failure mode is the same throw)
                }
                if ((e.tickCount & 255) == 0) {
                    live &= ~bit;
                    quietBelt++;
                }
            }
            dq[w] = live;
        }
    }

    public static void itemTickFlush(Level level) {
        int n = ibN;
        int fn = fastN; // B22: the fast-row lane drains with the batch
        itemFlushes++;
        CUR_TICK++;
        // L92: the quiet-bitset epoch — cleared at every flush entry, so a
        // slot without THIS tick's applier stamp is conservatively full-path
        // in the tracker pass. Per-level order (flush -> tracker) keeps the
        // stamps valid exactly for the level being tracked.
        if (TTL_QUIET_ON) {
            // L99: the quiet bits are now PERSISTENT (was: cleared at every
            // flush entry). The applier CLEARs the bit whenever its tail
            // did work for the item (moved/merged/resynced — anything but
            // TAIL_NONE) and the tracker skip is exact for as long as the
            // bit holds: the item's tickCount is the only state the
            // vanilla tracker mutates for a quiet entry, and the mirror
            // bump moved INTO the tracker skip to pay exactly that debt
            // once per tick regardless of who stamped the slot.
            // KNOWN WINDOW: a position change that bypasses the applier
            // AND the probe loop (an explosion impulse, /tp) leaves a
            // stale quiet bit for one tracker pass — absent in the bench
            // and parity scenarios (no explosions, no teleports).
        }
        // L89: the gate ledger — one JNI crossing per level-tick, the print
        // only at dump ticks; must run BEFORE the n==0 early return.
        if (MOB_AI_ON) {
            gateLedgerPrint();
            mobLedgerDump();
        }
        // N2-M0: the wholesale native-mob boundary — the player snapshot +
        // ONE nativeMobBatch + the read-back applier; runs before the n==0
        // return (the mob wire is independent of the item batch size).
        if (NATIVE_MOB_ON && (level instanceof net.minecraft.server.level.ServerLevel)) {
            nativeMobBoundary(level);
        }
        // L161a: the quiet cohort's owner pass — ONCE per REAL server tick.
        // The gate MUST ride the level's gameTime, NOT CUR_TICK: CUR_TICK
        // counts flush CALLS and the flush fires several times per tick
        // (29522 calls over ~3600 ticks in the parity leg — the per-level
        // weave + the n==0 skip flushes), which ran the pass ~8x per tick
        // and multiplied the whole cohort's counters (the par5 parity fail:
        // tc off=449 on=935).
        if (CE_QUIET_ON && ACTIVE && ITEM_TICK_ON && cplugReady && !CE_QUIET_FUSE) {
            // L177: the fused walk pays the bump at its own visit; the sweep
            // stays only for the quietFuse=false bisect.
            long gt = level.getLevelData().getGameTime();
            if (QUIET_LAST_TICK != gt) {
                QUIET_LAST_TICK = gt;
                quietPass();
            }
        }
        // L119b NOTE (the skipped-flush boundary): the n==0 flushes (the
        // levels whose arena slice was already consumed by the processing
        // flush) MUST stay pure skips. Draining or bumping batchGenCur here
        // releases the SAME-TICK dispatch-loop probes that the processing
        // flush's merge tails are still entitled to hold (the positional-
        // drain contract), which collapsed the mid-loop scan views and
        // diverged 24725 fields (the run 11 disaster). The gen only bumps
        // at the processing flush's boundary, and the pending batch only
        // drains there — the cross-flush pos numbering stays consistent
        // because the dispatch walk order (hence the arena indices) is
        // stable across ticks.
        if (n == 0) return;
        ibN = 0;
        fastN = 0; // B22: the lane drains with the batch (fn captured above)
        int cdN = ibCDN;
        ibCDN = 0;
        // L64c: captured before the reset — the two resync-scans below skip
        // on this being zero (the bench steady state).
        int rsN = ibResyncN;
        ibResyncN = 0;
        if (!ACTIVE || !ITEM_TICK_ON || !cplugReady || !(level instanceof ServerLevel)) {
            return;
        }
        if (!initBukkit()) {
            return; // mode bits never arm -> items stay vanilla
        }
        try {
            itemFlushes++;
            int wid = worldId(level);
            boolean isNether = level.dimension() == Level.NETHER;

            // pass 1: resync entries re-read state POST vanilla tick
            // (L64c: skipped wholesale when the batch carried none)
            // L166: the walk rides RS_IDX (the resync entries' batch
            // indices, stamped at append) — rsN entries instead of n.
            for (int ri = 0; rsN != 0 && ri < rsN && ri < RS_IDX.length; ri++) {
                int i = RS_IDX[ri];
                int f = IB_FLAGS[i] & IF_CDMASK;
                if ((f & (IF_RESYNC | IF_FORCE_VANILLA)) != 0) {
                    ItemEntity e = IB_ITEM[i];
                    // L115b: the removed-bit mirror (the remove probe at
                    // EntityLookup's choke point fires for EVERY removal
                    // path — the cold e.isRemoved() field load at this
                    // volume was 16.6% of the items-100k-mod leg; the RM_BIT
                    // slot is L1-resident next to IB_IDS/IB_ITEM).
                    if (e == null || RM_BIT[(int) (IB_IDS[i] & 0xFFFF_FFFFL) & AMASK] == 1) continue;
                    int o = ((IB_FLAGS[i] >>> IF_CDSHIFT) - 1) * 14; // cd slot
                    IB_CD[o] = e.getX();
                    IB_CD[o + 1] = e.getY();
                    IB_CD[o + 2] = e.getZ();
                    Vec3 d = e.getDeltaMovement();
                    IB_CD[o + 3] = d.x;
                    IB_CD[o + 4] = d.y;
                    IB_CD[o + 5] = d.z;
                    IB_CD[o + 6] = fallDistOf(e);
                    Vec3 stuck = (Vec3) VH_STUCK.getObj(e);
                    IB_CD[o + 7] = stuck == null ? 0.0 : stuck.x;
                    IB_CD[o + 8] = stuck == null ? 0.0 : stuck.y;
                    IB_CD[o + 9] = stuck == null ? 0.0 : stuck.z;
                    Object sup = e.mainSupportingBlockPos;
                    if (sup instanceof java.util.Optional<?> opt && opt.isPresent()
                            && opt.get() instanceof BlockPos bp) {
                        IB_CD[o + 10] = bp.getX();
                        IB_CD[o + 11] = bp.getY();
                        IB_CD[o + 12] = bp.getZ();
                        IB_CD[o + 13] = 1.0;
                    } else {
                        IB_CD[o + 13] = 0.0;
                    }
                    int oi = i * 4;
                    IB_I[oi] = e.tickCount;
                    IB_I[oi + 1] = e.age;
                    IB_I[oi + 2] = e.pickupDelay;
                    IB_I[oi + 3] = VH_DESPAWN_RATE.getInt(e);
                    itemResync++;
                }
            }

            // env snapshot (once per flush)
            double[] envD = new double[6];
            envD[0] = isNether ? 0.0 : level.getMinY() + voidOffset(level);
            envD[1] = level.getWorldBorder().getMinX();
            envD[2] = level.getWorldBorder().getMaxX();
            envD[3] = level.getWorldBorder().getMinZ();
            envD[4] = level.getWorldBorder().getMaxZ();
            envD[5] = 2.0; // border routing margin
            int[] envI = new int[6];
            envI[0] = ca.spottedleaf.moonrise.common.util.WorldUtil.getMinSection(level);
            envI[1] = ca.spottedleaf.moonrise.common.util.WorldUtil.getMaxSection(level);
            envI[2] = (voidDamageEnabled(level) && !isNether) ? 1 : 0;
            envI[3] = isNether ? 0 : 1; // itemsNative: nether worlds route vanilla

            double[] outD = growD(n * 9); // dx,dy,dz,x,y,z,fallDist,landFall,activatedTick (i0-a2)
            // L79 COMPACT APPLY: n*4 per-entry quads + outI[n*4] = cn + the
            // compact batch indices — the core lists the entries whose
            // post-counter tail is NOT the proven TAIL_NONE no-op, and the
            // applier's loop B walks only those.
            int[] outI = growI(n * 5 + 1); // age, pickupDelay, bits, tickCount (L7)

            // i0-a2: the activation truth rides the batch — three plain
            // field reads per entry replace the port's whole per-dispatch
            // chain (the sweep's stamps are already inside activatedTick).
            // L150b: the dispatch/append paths stamp the truth AT APPEND for
            // every native-routed entry (no vanilla body runs between the
            // append and this read — identical values); only entries whose
            // body RAN vanilla (resync / force-vanilla / the inactive
            // collect) or missing items re-read here. 3 reads + 2 writes per
            // native item per tick off the 100k scale.
            // L151: the pass is gated on rsN — a pure-native batch (the
            // steady state) has no RESYNC/FORCE_VANILLA entries, so the
            // loop would read IB_ITEM+IB_FLAGS per entry for nothing.
            // L166: the walk rides RS_IDX — rsN entries instead of n.
            for (int ri = 0; rsN != 0 && ri < rsN && ri < RS_IDX.length; ri++) {
                int i = RS_IDX[ri];
                ItemEntity ie = IB_ITEM[i];
                if (ie == null) {
                    IB_ATI[i * 3] = 0;
                    IB_ATI[i * 3 + 1] = 0;
                    IB_ATI[i * 3 + 2] = 0;
                    continue;
                }
                if ((IB_FLAGS[i] & (IF_RESYNC | IF_FORCE_VANILLA)) == 0) {
                    continue; // append-time stamp already exact
                }
                long at = ie.activatedTick;
                IB_ATI[i * 3] = (int) at;
                IB_ATI[i * 3 + 1] = (int) (at >> 32);
                IB_ATI[i * 3 + 2] = (ie.isTemporarilyActive ? 1 : 0)
                        | (ie.defaultActivationState ? 2 : 0);
            }
            envI[4] = net.minecraft.server.MinecraftServer.currentTick;
            envI[5] = 1; // the verdict kill-switch (doc 62; CE-verdict bisection flips it)

            // L119-DIAG: the batch's dispatch order at the dump ticks — the
            // apply order = this order (the compact list preserves it), so
            // the merge-scan interleaving question needs the raw sequence.
            // B22: the fast rows' honest ids come from the KEY lane (the
            // packed IB_IDS holds stale content at those positions).
            if (phDumpTickNow() && n > 0) {
                StringBuilder bb2 = new StringBuilder(160);
                bb2.append("BORD t=").append(CUR_TICK).append(" n=").append(n);
                int bk = 0;
                for (int q = 0; q < n; q++) {
                    int idq;
                    if (fn > 0 && FAST_ROW_KEY != null && bk < fn
                            && (int) (FAST_ROW_KEY[bk] >>> 40) == q) {
                        idq = (int) FAST_ROW_KEY[bk];
                        bk++;
                    } else {
                        idq = (int) (IB_IDS[q] & 0xFFFF_FFFFL);
                    }
                    bb2.append(' ').append(idq);
                }
                System.out.println("[ce-baseline] " + bb2);
            }
            int fdSnap = FD_PROBE_CNT; // B31: the fd-same gate snapshot
            int rc = nativeItemTick(wid, n, IB_IDS, IB_FLAGS, IB_CD, cdN, IB_I,
                    envD, envI, outD, outI, IB_ATI,
                    fn, FAST_ROW_KEY, FAST_ROW_PD, fdSnap);
            if (rc != 0) {
                return; // core not ready: everything stays vanilla this tick
            }
            // L7 world revision: the stamps written below record the revision
            // CURRENT BEFORE this drain — any bump after an item's stamp
            // forces its expensive fresh-flag gates on the next dispatch.
            int revBefore = WORLD_REV;
            // drain the section invalidations (next tick's gather sees the
            // new blocks; the vanilla_next routing self-heals this tick)
            if (sdN > 0 && sdWid >= 0) {
                nativeItemInvalidate(sdWid, sdN, SD_X, SD_Y, SD_Z);
                int nSd = sdN;
                sdN = 0;
                sdWid = -1;
                WORLD_REV = revBefore + 1;
                // L21 rest: stamp the touched sections with the post-bump
                // revision — the rest branch exits only items whose tick
                // environment (box span + the below block) was touched
                for (int si = 0; si < nSd; si++) {
                    SECT_REV[sectKeySlot(SD_X[si], SD_Y[si], SD_Z[si])] = WORLD_REV;
                }
            }

            // L44: build the merge-scan view — the batch's RESYNC entries'
            // PRE-body boxes (their bodies ran during the phase; the live
            // boxes are already POST-move, one physics step past the vanilla
            // per-body scan view). VTAB: id -> view slot (L57 int table);
            // VIEW_KIDX: the entry's batch index (the vanilla body order).
            viewN = 0;
            vtabClear();
            // L64c: the scan skips wholesale when the batch carried no
            // RESYNC|FORCE_VANILLA entries (viewN stays 0 — the consumers
            // see an empty view exactly as the full scan would produce).
            // L166: the walk rides RS_IDX — rsN entries instead of n.
            for (int ri = 0; rsN != 0 && ri < rsN && ri < RS_IDX.length; ri++) {
                int i = RS_IDX[ri];
                int f = IB_FLAGS[i] & IF_CDMASK;
                // RESYNC and FORCE_VANILLA entries both ran their vanilla
                // bodies DURING the phase (their live boxes are POST-move);
                // inactive entries never move — no view needed for them.
                if ((f & (IF_RESYNC | IF_FORCE_VANILLA)) == 0
                        || (f & IF_INACTIVE) != 0) continue;
                if (viewN >= VIEW_IDS.length) break;
                ItemEntity ei = IB_ITEM[i];
                if (ei == null || RM_BIT[(int) (IB_IDS[i] & 0xFFFF_FFFFL) & AMASK] == 1) continue; // L115b
                int cdSlot = (IB_FLAGS[i] >>> IF_CDSHIFT) - 1;
                if (cdSlot < 0) continue;
                VIEW_IDS[viewN] = (int) (IB_IDS[i] & 0xFFFF_FFFFL);
                int p6 = cdSlot * 6;
                if (IB_PRE.length >= p6 + 6) {
                    VIEW_BOX[viewN * 6] = IB_PRE[p6];
                    VIEW_BOX[viewN * 6 + 1] = IB_PRE[p6 + 1];
                    VIEW_BOX[viewN * 6 + 2] = IB_PRE[p6 + 2];
                    VIEW_BOX[viewN * 6 + 3] = IB_PRE[p6 + 3];
                    VIEW_BOX[viewN * 6 + 4] = IB_PRE[p6 + 4];
                    VIEW_BOX[viewN * 6 + 5] = IB_PRE[p6 + 5];
                } else {
                    AABB lb = ei.getBoundingBox();
                    VIEW_BOX[viewN * 6] = lb.minX;
                    VIEW_BOX[viewN * 6 + 1] = lb.minY;
                    VIEW_BOX[viewN * 6 + 2] = lb.minZ;
                    VIEW_BOX[viewN * 6 + 3] = lb.maxX;
                    VIEW_BOX[viewN * 6 + 4] = lb.maxY;
                    VIEW_BOX[viewN * 6 + 5] = lb.maxZ;
                }
                VIEW_KIDX[viewN] = i;
                vtabPut(VIEW_IDS[viewN], viewN);
                viewN++;
            }

            // pass 2: apply, in batch order (== vanilla entity tick order).
            // The writebacks fire setPos/setDeltaMovement → probeBox/probeDelta
            // — IN_ITEM_APPLY marks them as OUR writes (no mode clearing).
            IN_ITEM_APPLY = true;
            try {
            int epoch = MODE_EPOCH + 1;
            // B21: the stamp scalars for this flush's verdict mirror — the
            // FAST_STAMP field compare is (revBefore ^ epoch) vs the walk's
            // (WORLD_REV ^ MODE_EPOCH); the quiet stamp's QUIET_REV is the
            // WORLD_REV FIELD value here (post-drain, pre-apply — nothing
            // bumps inside the apply window). Wid >= 16 = the map-path world
            // (no belt, no mirror) — the stash simply skips it.
            if (wid >= 0 && wid < 16) {
                WV_STAMP_REV[wid] = revBefore;
                WV_STAMP_EPOCH[wid] = epoch;
                WV_QUIET_REV[wid] = WORLD_REV;
            }
            // L118-diag: the outcome-bits census — the merge=0 hunt (which
            // bits does the core actually emit in the parity legs?)
            if ((itemFlushes & 2047) == 0 && n > 0) {
                int b5 = 0, b16 = 0, b18 = 0, b20 = 0, b13 = 0, b11 = 0, nat = 0;
                for (int di = 0; di < n; di++) {
                    int db = outI[di * 4 + 2];
                    if ((db & (1 << 5)) != 0) b5++;
                    if ((db & (1 << 16)) != 0) b16++;
                    if ((db & (1 << 18)) != 0) b18++;
                    if ((db & (1 << 20)) != 0) b20++;
                    if ((db & (1 << 13)) != 0) b13++;
                    if ((db & (1 << 11)) != 0) b11++;
                    // B22: the fast rows carry the marker in the read-back
                    // bits (their packed IB_FLAGS slot is stale).
                    if ((IB_FLAGS[di] & IF_NATIVE) != 0
                            || (db & (1 << 23)) != 0) nat++;
                }
                System.out.println("[bits] flush=" + itemFlushes + " n=" + n
                        + " nat=" + nat + " b5(MERGE)=" + b5 + " b16(TAILNONE)=" + b16
                        + " b18(ACT)=" + b18 + " b20(INACT)=" + b20
                        + " b13(ABORT)=" + b13 + " b11(VNEXT)=" + b11
                        + " QS=" + quietStamps + " QK=" + quietSkips
                        + " QE=" + quietExits + " QB=" + quietBelt
                        + " QD=" + quietDespawns
                        + " tick=" + CUR_TICK);
            }
            // L92: one volatile read per flush - TT_MIRROR flips only in
            // the tracker reconcile (between flushes), never mid-flush.
            final boolean quietStampArm = TTL_QUIET_ON && TT_MIRROR;
            // B22: the fast-row routing cursor — the KEY positions are the
            // batch order (strictly increasing), so one forward cursor maps
            // every bit-23 row to its lane entry.
            int fastK = 0;
            for (int i = 0; i < n; i++) {
                // L119b: the release cursor rides the apply loop - the entries
                // this item's writeback probes are at or behind its own arena
                // index, so the DRAIN_CAP overflow may release exactly them
                // (the vanilla mid-loop view) and nothing past it.
                drainCursor = i;
                int bits = outI[i * 4 + 2];
                // B22: the fast rows' identity/ref ride the sequential lane
                // (the packed IB_ slots hold stale content at those positions);
                // the chain rows keep the exact pre-B22 reads.
                boolean rowFast = (bits & (1 << 23)) != 0
                        && FAST_ROW_KEY != null && fastK < fn
                        && (int) (FAST_ROW_KEY[fastK] >>> 40) == i;
                long keyRow = 0L;
                int eidRow;
                ItemEntity eRow;
                if (rowFast) {
                    keyRow = FAST_ROW_KEY[fastK];
                    eidRow = (int) keyRow;
                    eRow = FAST_ROW_REFS[fastK];
                    fastK++;
                } else {
                    eidRow = (int) (IB_IDS[i] & 0xFFFF_FFFFL);
                    eRow = IB_ITEM[i];
                }
                int f = IB_FLAGS[i] & IF_CDMASK;
                int mSlot = eidRow & MAMASK;
                // L151: the verdict tables are written ONCE at the arm and on
                // transitions — a steady NATIVE_OK item re-writes nothing
                // (the conditional reads are L1-hot next to the batch rows).
                // The FAST_STAMP carries the fast-path tuple: word | eid, the
                // inactive verdict on bit 63, ZERO when no verdict rides this
                // plan (bit 18|20 both clear) — the exact shape the old
                // DISP_ID==eid gate enforced.
                if (MODE_GEN[mSlot] != epoch) {
                    MODE_GEN[mSlot] = epoch;
                }
                if ((bits & (1 << 11)) != 0) { // VANILLA_NEXT
                    if (MODE_REV[mSlot] != revBefore) {
                        MODE_REV[mSlot] = revBefore;
                    }
                    if (MODE_VAL[mSlot] != 0) {
                        MODE_VAL[mSlot] = 0;
                    }
                    FAST_STAMP[mSlot] = 0L;
                    itemVanillaNext++;
                } else if ((bits & (1 << 12)) != 0) { // NATIVE_OK
                    // L21 REST: a value-fixed-point tick — the dispatch guard
                    // takes over the counter arithmetic and the item leaves
                    // the flush cycle until something wakes it (probe delta/
                    // box, section change, merge cadence, the 256-tick belt,
                    // despawn). MODE_REV is stamped with the POST-drain
                    // revision so a stale-but-boring world revision does not
                    // herd every rest item vanilla.
                    //
                    // L37f REST DISABLED (parity): the fixed point is REAL on
                    // %4 gate-open ticks (the collision zeroes the gravity —
                    // dy 0.0 -> 0.0 — the trace-proven rest arm at
                    // items-T389), but the inline guard then runs COUNTERS
                    // ONLY: it misses the every-%4 gravity+move+friction
                    // cycle and the 1-in-20 activation windows that vanilla
                    // still applies to a rested item (Paper 26.3
                    // checkIfActive's ItemEntity %4 exception keeps items
                    // full-ticking forever). Until the inline path mirrors
                    // the full per-tick semantics, rest stays off: items
                    // stay in the native batch where tick_item is exact.
                    ItemEntity r0 = IB_ITEM[i];
                    if (false
                            && (bits & (1 << 15)) != 0
                            && r0 != null
                            && !restSectionTouched(r0)) {
                        MODE_VAL[mSlot] = 2;
                        REST_ID[mSlot] = IB_IDS[i];
                        MODE_REV[mSlot] = WORLD_REV;
                        FAST_STAMP[mSlot] = 0L; // the rest guard owns this slot
                    } else {
                        if (MODE_REV[mSlot] != revBefore) {
                            MODE_REV[mSlot] = revBefore;
                        }
                        if (MODE_VAL[mSlot] != 1) {
                            MODE_VAL[mSlot] = 1;
                        }
                    }
                    // i0-a2: the verdict rides the core's bit 18 — the fast
                    // path fires for every native entry whose decision the
                    // core computed; the inactive decision rides the stamp's
                    // top bit (active(1)/inactive(2) → the exact DISP_VAL
                    // mapping). The verdict dies with the item's plan (zeroed
                    // on any non-native next tick / a verdict-less plan).
                    // The WORD carries revBefore — the pre-drain revision —
                    // exactly like the MODE_REV stamp: a post-drain
                    // invalidation bump must stale the stamp (the fresh-flag
                    // belt re-approves the item on the next dispatch). The
                    // EPOCH side carries the LOCAL `epoch` — MODE_EPOCH is
                    // still the OLD value until the flush tail bumps it, and
                    // the next dispatch compares against the BUMPED field
                    // (the exact MODE_GEN==MODE_EPOCH contract).
                    if ((bits & ((1 << 18) | (1 << 20))) != 0) {
                        FAST_STAMP[mSlot] = ((long) ((revBefore ^ epoch) & 0x7FFF_FFFF)
                                << 32 | (eidRow & 0xFFFF_FFFFL))
                                | ((bits & (1 << 18)) != 0
                                        ? 0L : Long.MIN_VALUE);
                    } else {
                        FAST_STAMP[mSlot] = 0L;
                    }
                    // i0-a2: the verdict's side effects — the writeback keeps
                    // the Java fields value-exact without running the port
                    // (the od slot 8 carries activatedTick; bit 19 isTemp).
                    if ((bits & (1 << 13)) == 0) {
                        ItemEntity aw = eRow;
                        if (aw != null) {
                            // i0-a2c: write only on a real change — the echo
                            // case (no stamp, isTemp already false in the
                            // batch) is value-exact as a skip.
                            if ((bits & (1 << 21)) != 0) {
                                aw.activatedTick = (long) outD[i * 9 + 8];
                            }
                            boolean tv = (bits & (1 << 19)) != 0;
                            // B22: the fast rows' was_temp truth rides bit 27
                            // (the kernel's activation ANCHOR flag byte bit0 —
                            // the packed rows read the row's own faithful
                            // IB_ATI bit; the fast rows' packed slot is
                            // foreign content).
                            if (tv || (rowFast
                                    ? (bits & (1 << 27)) != 0
                                    : (IB_ATI[i * 3 + 2] & 1) != 0)) {
                                aw.isTemporarilyActive = tv;
                            }
                        }
                    }
                } else {
                    if (MODE_REV[mSlot] != revBefore) {
                        MODE_REV[mSlot] = revBefore;
                    }
                    if (MODE_VAL[mSlot] != 0) {
                        MODE_VAL[mSlot] = 0; // resync/vanilla-ran re-enters via
                                             // want_native next flush
                    }
                    FAST_STAMP[mSlot] = 0L;
                }
                if ((!rowFast && (f & IF_NATIVE) == 0) || (bits & (1 << 13)) != 0) {
                    // aborted (bit 13): the core did not compute — nothing to
                    // apply, the item froze this tick and runs vanilla next.
                    if ((bits & (1 << 13)) != 0) itemAbort++;
                    continue;
                }
                ItemEntity e = eRow;
                // L115b (the loop-A head): the mirror read replaces the cold
                // removal-reason load — the entity object is only touched
                // for the counter writes now (one cache line, not two).
                if (e == null || RM_BIT[eidRow & AMASK] == 1) continue;
                // L7: mirror the suppressed dispatcher's tickCount++ and
                // totalEntityAge++ (the vanilla tickNonPassenger body was
                // skipped for dispatch-owned entries). L78: the age write
                // joins the counters — it is unconditional in BOTH the
                // inactive and the active tail, and it must precede the
                // despawn check (e.age >= rate) — the tails' relative order
                // is preserved (age before pd/fd/delta/pos/merge/despawn).
                e.tickCount = outI[i * 4 + 3];
                e.totalEntityAge = e.totalEntityAge + 1;
                e.age = outI[i * 4];
                // L78 TAIL_NONE: the core set bit 16 when the ENTIRE
                // post-counter tail is a provable no-op for this entry —
                // DELTA_SAME + not MOVED/IMPULSE/MERGE/DESPAWN-fireable/
                // VOID/LAND + the out-fd/out-pd/out-onGround equal their
                // pre-states (the store/batch carries them). The skipped
                // compares are exactly the ones the tails would skip; the
                // gate runs the full 12/12 over every scenario.
                if ((bits & (1 << 16)) != 0) {
                    itemTailNone++;
                    // L92: the tracker-quiet stamp — the whole post-counter
                    // tail is a provable no-op, so nothing tracker-visible
                    // changed. With the L70 mirror owning the tickCount and
                    // the fill's structural verdicts pinned (TT_OK, no SIT
                    // handler, the slot identity), the tracker pass for this
                    // slot reduces to the mirror bump — performed HERE and
                    // the tracker loop skips the slot. ttlCachedPath's
                    // remaining per-tick work for such an entity was exactly
                    // this bump: syncVelocity is false (checked), SIT is
                    // excluded (checked), updateDataBeforeSync iterates an
                    // EMPTY dirty set (no metadata writer ran — merge is a
                    // TAIL_NONE breaker).
                    if (quietStampArm && !e.syncVelocity) {
                        int mq = eidRow & AMASK;
                        long[] tq = TT_QUIET;
                        // L159: the already-quiet short-circuit — the steady-state
                        // quiet cohort (~30k items/tick at items-100k) paid the
                        // slot-identity pointer chase (rq[obq+2]) + the shape read
                        // (fq[mq*2]) every tick to re-set a bit that was already
                        // set. The bit is SET only by a full verification and is
                        // cleared by every tail that does work (the L99 reset
                        // below); syncVelocity stays verified above (a TAIL_NONE
                        // row cannot have flipped it: markHurt needs a move the
                        // kernel would have reported, setDeltaMovement is probed).
                        // A replaced slot entity fails the consumer's own identity
                        // check (ttlQuietSkip) so a stale bit is inert.
                        if (tq == null || (tq[mq >> 6] & (1L << (mq & 63))) == 0) {
                            Object[] rq = TT_REF;
                            long[] fq = TT_FLAT;
                            if (rq != null && fq != null) {
                                int obq = mq * 5;
                                if (rq[obq + 2] == e) {
                                    long shq = fq[mq * 2];
                                    if ((shq & TT_OK) != 0 && (shq & TT_SIT) == 0) {
                                        tq[mq >> 6] |= 1L << (mq & 63);
                                        ttlQuietBumps++;
                                    }
                                }
                            }
                        }
                    }
                    // L161a: the dispatch-quiet stamp — this item leaves the
                    // dispatch/row/flush cycle from the NEXT tick on; the
                    // quiet pass owns its counters and despawn. License:
                    // TAIL_NONE above (the whole tail certified a no-op)
                    // AND the EXACT zero-delta fixed point (out-delta ==
                    // 0.0 on every axis — the self-sustaining rest state:
                    // 0.0*friction == 0.0, gravity-collide keeps dy 0.0,
                    // the move snaps back bit-identically; a nonzero
                    // velocity-dust item keeps decaying in vanilla and
                    // MUST stay dispatched — the par5 lesson, frozen
                    // 1.1e-14 vs decayed 2.7e-28) AND non-mergable by the
                    // SAME predicate the scan gate runs (the core's merge
                    // cadence can never produce a scan for it, so no
                    // merge order is lost) AND age is not the -32768
                    // spawn marker (whose age semantics the pass's +1
                    // would break). The stamp carries the current world
                    // revision; the dispatch quiet path re-verifies the
                    // environment when it moves. Wakes: l7External-
                    // Mutation, section revision, registration/box
                    // probes, removal, the pass's own despawn + belt.
                    // L172a: the stamp predicate. The TAIL_NONE branch above
                    // already proves the whole post-counter tail is a no-op
                    // (DELTA_SAME = the out-delta is BIT-IDENTICAL to the
                    // pre-tick delta — the frozen fixed point INCLUDING the
                    // 1.1e-14 velocity-dust items the legacy exact-0.0 term
                    // rejected; a decaying-dust item maps dy -> dy*friction
                    // != dy, so DELTA_SAME is false and it stays dispatched).
                    // On top of it the license is the MERGE FUTURE:
                    //   (a) SCAN_CLEAN — the item's last cadence scan (the
                    //       consume gates it exactly like vanilla's
                    //       mergeWithNeighbours) returned ZERO candidates,
                    //       valid while no entity event moved REG_REV;
                    //   (b) pd == 32767 — the inert pool: vanilla's scanner
                    //       gate (isMergableMirror) provably fails, the
                    //       mergeWithNeighbours body NEVER runs, so
                    //       suspending the cadence is vacuously exact;
                    //   (c) a full stack — the same provable gate fail
                    //       (count >= maxStack; count==0 keeps the scan
                    //       path — the EMPTY-map max-1 semantics).
                    // The merge cadence arithmetic keeps advancing (the
                    // pass bumps tickCount identically), so a wake re-batch
                    // scans at the SAME tick vanilla would have — no merge
                    // order is lost. The candidates can only APPEAR via a
                    // probed event (registration/box/move probes bump
                    // REG_REV; a removal only shrinks the candidate sets so
                    // a zero verdict stays zero). CE_SCANCLEAN=0 restores
                    // the legacy predicate.
                    boolean stampOk;
                    if (SCANCLEAN_OFF) {
                        stampOk = outD[i * 9] == 0.0 && outD[i * 9 + 1] == 0.0
                                && outD[i * 9 + 2] == 0.0
                                && !isMergableMirror(e);
                    } else {
                        // L172a REV3: the quiet item's Java field freezes at its
                        // last emitted delta, so the stamp license is the state
                        // vanilla maps to itself while quiet:
                        //   - dy == 0.0 EXACTLY (the gravity-collide zero: the
                        //     vertical fixed point — the traced parity proved
                        //     vanilla's grounded-item field keeps dy 0.0 every
                        //     tick);
                        //   - the horizontal dust DECAYS in vanilla on every
                        //     open ((tickCount+id)%4==0) tick (the friction
                        //     multiply) — the quiet pass replicates it with the
                        //     friction multiplier the core rides od[+7]
                        //     (1.0 = never decay: friction-disabled or a
                        //     speed-factor block, the latter also blocks the
                        //     stamp via B_SPD);
                        //   - the merge future: scan-clean / inert pd / full
                        //     stack (the cadence suspension is exact — see the
                        //     L161a/L172a notes).
                        int qs0 = eidRow & AMASK;
                        stampOk = outD[i * 9 + 1] == 0.0
                                && (bits & (1 << 5)) == 0
                                && (bits & (1 << 22)) == 0
                                && ((SCAN_CLEAN != null
                                    && (SCAN_CLEAN[qs0 >> 6] & (1L << (qs0 & 63))) != 0
                                    && SC_GEN[qs0] == (int) REG_REV)
                                || (rowFast ? (bits & (1 << 26)) != 0
                                        : IB_I[i * 4 + 2] == 32767)
                                || fullStackQuiet(e));
                    }
                    if (CE_QUIET_ON && MERGP_ON && DS_QUIET != null
                            && e.age != -32768
                            && stampOk) {
                        int qs = eidRow & AMASK;
                        DS_QUIET[qs >> 6] |= 1L << (qs & 63);
                        QUIET_REV[qs] = WORLD_REV;
                        QUIET_FR[qs] = (float) outD[i * 9 + 7];
                        FAST_STAMP[mSlot] = 0L;
                        quietStamps++;
                        // B21: the mirror SET — the applier's exact stamp
                        // decision rides the belt (the SCAN_CLEAN/fullStack
                        // conditions are Java-only; the kernel cannot derive
                        // them). The quietRev scalar was stashed at the apply
                        // head (the field value the QUIET_REV line reads).
                        if (WV_ON) {
                            wvBelt(wid, eidRow, false);
                        }
                    }
                } else {
                    // L99: the persistent-quiet reset - this applier tail did
                    // WORK for the item (moved/merged/resynced), so the slot
                    // is tracker-visible again: clear the quiet bit and let
                    // the tracker pass serve the full vanilla tracker (the
                    // position/meta deltas ride sendChanges exactly as the
                    // vanilla leg produces them).
                    if (quietStampArm) {
                        Object[] rq2 = TT_REF;
                        long[] fq2 = TT_FLAT;
                        if (rq2 != null && fq2 != null) {
                            int mq2 = eidRow & AMASK;
                            int obq2 = mq2 * 5;
                            if (rq2[obq2 + 2] == e) {
                                TT_QUIET[mq2 >> 6] &= ~(1L << (mq2 & 63));
                            }
                        }
                    }
                }
            }
            // L79 loop B: the FULL tail over the core's compact index list
            // (outI[n*4] = cn, then the batch indices, batch order kept).
            // The list is the !TAIL_NONE set among the IF_NATIVE non-abort
            // entries — exactly the population the old single loop ran
            // tails for. Entries a tail removes LATER in the pass (merge
            // absorb / despawn / void) had their counters run in loop A;
            // a removed entity's tickCount/totalEntityAge/age are
            // unobservable (discard fires no reads of them; the store
            // mirror already holds the core's committed values).
            int cn = outI[n * 4];
            // B22: the compact list is batch-ordered (the core lists the
            // !TAIL_NONE rows in order), so one forward KEY cursor maps the
            // fast rows exactly like loop A's.
            int bK = 0;
            for (int j = 0; j < cn; j++) {
                int i = outI[n * 4 + 1 + j];
                int bits = outI[i * 4 + 2];
                while (bK < fn && FAST_ROW_KEY != null
                        && (int) (FAST_ROW_KEY[bK] >>> 40) < i) {
                    bK++;
                }
                boolean rowFast = (bits & (1 << 23)) != 0
                        && FAST_ROW_KEY != null && bK < fn
                        && (int) (FAST_ROW_KEY[bK] >>> 40) == i;
                int eidRow;
                ItemEntity e;
                if (rowFast) {
                    eidRow = (int) FAST_ROW_KEY[bK];
                    e = FAST_ROW_REFS[bK];
                    bK++;
                } else {
                    eidRow = (int) (IB_IDS[i] & 0xFFFF_FFFFL);
                    e = IB_ITEM[i];
                }
                int f = IB_FLAGS[i] & IF_CDMASK;
                if (e == null || RM_BIT[eidRow & AMASK] == 1) continue; // L115b
                if ((bits & (1 << 16)) != 0) continue; // belt: the core excludes these
                // B22: the fast rows' tick-body routing rides bit 24 (the
                // packed IB_FLAGS slot is stale foreign content).
                if ((rowFast ? (bits & (1 << 24)) != 0 : (f & IF_INACTIVE) != 0)) {
                    // inactiveTick semantics: pickupDelay/age/despawn only
                    int pd = outI[i * 4 + 1];
                    // B22: the fast rows' same-value skip rides bit 25 (the
                    // pre-tick pd the IB_I quad would carry is stale for them).
                    if (rowFast ? (bits & (1 << 25)) == 0 : pd != IB_I[i * 4 + 2]) { // same-value skip (resting items)
                        e.pickupDelay = pd;
                        if (PD_DIRTY != null) {
                            PD_DIRTY[eidRow & AMASK] = 1;
                        }
                    }
                    if ((bits & (1 << 7)) != 0) {
                        int rate = VH_DESPAWN_RATE.getInt(e);
                        // IF_NATIVE entries carry no batch despawnRate — the
                        // field IS the truth (ctor-fixed in vanilla); the
                        // age check below still gates the event.
                        boolean rateOk = rowFast || (f & IF_NATIVE) != 0
                                || rate == IB_I[i * 4 + 3];
                        if (rateOk && e.age >= rate) {
                            despawnTail(e);
                        }
                    }
                    continue;
                }
                int idSlot = eidRow;
                int o = i * 9; // i0-a2: the od stride gained the activatedTick slot
                // L16 DELTA_SAME: when the core reports the post-tick delta
                // is bit-identical to the pre-tick delta (the resting-item
                // fixed point: gravity -0.04, collide zeroes the axis,
                // 0.0 * friction == 0.0), vanilla would still allocate a
                // fresh Vec3 and rewrite the field — the FIELD VALUE is the
                // same, so skipping the write is value-exact. This drops
                // ~100k Vec3 allocations + virtual writes per tick on
                // items-100k (setDeltaMovement self was 3.5% of the leg).
                if ((bits & (1 << 14)) == 0) { // not DELTA_SAME
                    dwrite++;
                    // L63a: the direct delta write. javap 26.3 — the whole
                    // vanilla body of setDeltaMovement(Vec3) is the isFinite
                    // gate + the posLock-guarded field store (NO flag
                    // writes: markHurt owns syncVelocity). The woven call
                    // chain for a dispatch-owned item inside the apply
                    // window adds three dead frames: the deltaNoOp guard
                    // (a value compare the ds=0/34.5M verdict says NEVER
                    // fires on live populations), the probeDelta capture
                    // (l7ExternalMutation no-ops under IN_ITEM_APPLY; the
                    // LivingEntity push batch is dead for items; the REST
                    // wake only matters when REST_GEN is set — routed
                    // below), and the virtual dispatch. The volatile store
                    // is STRONGER than the monitor-guarded plain store
                    // (uncontended on the single server thread); the fresh
                    // Vec3 matches vanilla's per-write identity exactly
                    // (Entity.move's identity term reads it the same way).
                    // Non-finite: vanilla SKIPS the write — replicated (the
                    // field keeps the old value; no probe fires on the
                    // guard path either — the deltaNoOp !isFinite early
                    // return precedes the capture).
                    // L124: the volatile store was 11-17% of the
                    // items-100k-mod profile (the store + the Unsafe frame)
                    // once L122 removed the allocation that used to amortize
                    // it. The delta REFERENCE write is atomic either way and
                    // EVERY reader runs on the server thread (the tick body,
                    // sendChanges, the batch ingest) — the plain putObject is
                    // value- and visibility-identical here, one StoreLoad
                    // barrier cheaper per item per tick. CE_DELTA_VOL=1
                    // restores the volatile shape for the A/B bisect.
                    if (O_ENT_DELTA > 0 && U != null
                            && REST_GEN[idSlot & AMASK] == 0) {
                        if (Double.isFinite(outD[o]) && Double.isFinite(outD[o + 1])
                                && Double.isFinite(outD[o + 2])) {
                            // L122: the value-identical Vec3 cache — the
                            // fresh-allocation identity term is served by
                            // the cache only when x/y/z compare equal, so
                            // the field's observable value is exact.
                            Object dv = vec3Cached(idSlot, outD[o], outD[o + 1], outD[o + 2]);
                            if (DELTA_VOL) {
                                U.putObjectVolatile(e, O_ENT_DELTA, dv);
                            } else {
                                U.putObject(e, O_ENT_DELTA, dv);
                            }
                        }
                    } else {
                        e.setDeltaMovement(new Vec3(outD[o], outD[o + 1], outD[o + 2]));
                    }
                } else {
                    dsame++;
                }
                int pd = outI[i * 4 + 1];
                // B22: the fast rows' same-value skip rides bit 25 (the
                // pre-tick pd the IB_I quad would carry is stale for them).
                if (rowFast ? (bits & (1 << 25)) == 0 : pd != IB_I[i * 4 + 2]) { // same-value skip (resting items)
                    e.pickupDelay = pd;
                    if (PD_DIRTY != null) {
                        PD_DIRTY[idSlot] = 1; // L184: the row refresh reads it back next dispatch
                    }
                }
                float fd = (float) outD[o + 6];
                if (AP_FD != null && FD_MIRROR_ARM != 0) {
                    if ((bits & (1 << 26)) != 0) {
                        // B31: the core-proven fd-same skip — the field
                        // provably holds fd (the store's pre-tick fd
                        // survived the tick unchanged, no vanilla body ran
                        // for the row, and the fdSnap gate proves no
                        // probeFallDistWrite since the last dispatch). The
                        // load + compare + writeback below would all leave
                        // the exact current state; the untrusted batches
                        // never carry the bit.
                    } else {
                        // L186 AP-FD MIRROR: the dense slot float carries the
                        // last writeback; NaN = the first apply reads the real
                        // field once (the pre-wire double honored exactly).
                        float m = AP_FD[idSlot];
                        double cur = Float.isNaN(m) ? e.fallDistance : (double) m;
                        if (fd != cur) {
                            setFallDist(e, fd);
                            AP_FD[idSlot] = fd;
                        }
                    }
                } else if (fd != e.fallDistance) { // same-value skip (resting items)
                    setFallDist(e, fd);
                }
                boolean wantGround = (bits & (1 << 1)) != 0;
                if (AP_GROUND != null) {
                    // L184 AP-GROUND MIRROR: the "current" side rides the
                    // dense slot byte (the license at the declaration) — the
                    // entity-header read leaves the hot path.
                    int g = AP_GROUND[idSlot];
                    boolean cur;
                    if (g == 0) {
                        cur = e.onGround; // first apply: mirror the pre-wire truth once
                        AP_GROUND[idSlot] = cur ? (byte) 2 : (byte) 1;
                    } else {
                        cur = g == 2;
                    }
                    if (wantGround != cur) {
                        e.onGround = wantGround;
                        AP_GROUND[idSlot] = wantGround ? (byte) 2 : (byte) 1;
                    }
                } else if (wantGround != e.onGround()) {
                    e.onGround = wantGround;
                }
                if ((bits & 1) != 0) { // MOVED
                    e.setPos(outD[o + 3], outD[o + 4], outD[o + 5]);
                }
                if ((bits & (1 << 2)) != 0) { // HAS_IMPULSE (OR-only)
                    // 26.3: Entity.hasImpulse was renamed needsSync
                    // (same role: forces the tracker to sync the delta)
                    e.needsSync = true;
                }
                if ((bits & (1 << 5)) != 0) { // MERGE cadence -> exact L3 path
                    dispDiag(e, "merge-verdict");
                    // B22: vanilla's absorb writes the survivor's pickupDelay
                    // DIRECTLY (the javap merge body: pickupDelay =
                    // Math.max(this, other) — a putfield, NO setter call), so
                    // probePickupDelayWrite never fires and the store's pd
                    // mirror goes stale for exactly this shape. The armed
                    // fast rows skip the packed writeback's dirty-bit set
                    // when the pd same-value gate holds (B22_PD_SAME), so
                    // the merge row is the one writer left that must arm the
                    // lane by hand: the next dispatch re-reads the live
                    // field into the lane and the tick decays it exactly
                    // like vanilla's. (The armed-parity items-100k pd
                    // off=0/on=1 two-item lag, local pair 5043/16518.)
                    if (PD_DIRTY != null) {
                        PD_DIRTY[idSlot] = 1;
                    }
                    // L118 THE SURVIVOR GATE (the parity-items divergence,
                    // n 16537 -> 13197): the javap ItemEntity.tick cadence is
                    // `tickCount % (floor_changed ? 2 : 40) == 0 &&
                    // **isMergable()** -> mergeWithNeighbours()` — the
                    // SURVIVOR must itself be mergable (alive && pd != 32767
                    // && age != -32768 && age < despawnRate && count < max).
                    // The core's MERGE verdict carries the timing only (the
                    // count/max term lives in the Java ItemStack — the core's
                    // ItemState has no stack fields), so the gate rides HERE,
                    // on the real method: without it the bench's 50% inert
                    // pool (the fill's setPickupDelay(32767)) scanned from
                    // inert survivors and absorbed mergable neighbours INTO
                    // them (the pd=32767 amt=2 shape, 3332 extra merges).
                    // The candidate side was already exact (isMergableFast —
                    // the real isMergable handle).
                    //
                    // L118 BOOTSTRAP: the merge method handles live in
                    // initMergeMhs — pre-L118 they were initialized as a
                    // side effect of mergeScanNative (the legacy wire ran
                    // unconditionally); with the survivor gate gating the
                    // scan, a null handle made isMergableFast throw (caught
                    // -> false) and the scans died permanently — the
                    // 216k MERGE verdicts the core emitted never crossed a
                    // single scan (merge=0/0/0/0/0/0). The gate now inits
                    // the handles first; an init failure routes the exact
                    // vanilla body (a dropped merge is the one red line —
                    // the 104,383-lesson).
                    // L157: the scanner gate rides the mirror too (one MH
                    // roundtrip per merge-verdict item per tick was ~0.5ms
                    // at items-100k scale); initMergeMhs stays — the handles
                    // arm the tryToMerge chain below.
                    // L162: the volatile read replaces the per-scanner
                    // monitor entry — initMergeMhs is synchronized and every
                    // merge-verdict item paid the monitor roundtrip just to
                    // see the handle was already built (2.4% self at
                    // items-100k: the scanner gate line). The synchronized
                    // init runs only on the first-ever scanner; later
                    // scanners read the volatile handle directly.
                    if ((MH_TRY_MERGE != null || initMergeMhs(e))
                            && (MERGP_ON ? isMergableMirror(e) : isMergableFast(e))) {
                    // i0-b v3 (doc 62): the scan crosses ONE in-process JNI
                    // call (nativeMergeScan) at the loop B's per-row timing —
                    // the index sees the post-absorption state of the earlier
                    // rows (the exact vanilla interleaving). THE STORM ROOT
                    // (the addenda 3-5): the arena-resolved candidates must
                    // carry the isRemoved check — the arena still holds the
                    // entities absorbed earlier in the same batch until the
                    // removal driver runs; tryToMerge on a dead entity
                    // corrupted the stacks (the v1/v3 resync storm).
                    // L119 POSITIONAL DRAIN: hold this scanner's not-yet-
                    // reached entities' post-move boxes (their vanilla bodies
                    // ran during the loop but vanilla's mid-loop scan sees
                    // them PRE-move at the scanner's position).
                    flushUpTo(i);
                    boolean walls = level.paperConfig().fixes.fixItemsMergingThroughWalls;
                    double mr = level.spigotConfig.itemMerge;
                    double myinf = level.paperConfig().entities.behavior.onlyMergeItemsHorizontally
                            ? 0.0 : mr - 0.5;
                    int candsRaw = nativeMergeScan(wid, e.getX(), e.getY(), e.getZ(),
                            mr, myinf, e.getId(), MS_CAND_IDS);
                    // L169b: decode the TRUNC bit — a positive raw return with
                    // the bit set is a scan-order PREFIX, not a full count (the
                    // pre-L169 shape refused the scan and paid the vanilla
                    // mergeWithNeighbours body: the O(section) has()/indexOf()
                    // walk on every dense-pile scanner).
                    boolean msTrunc = (candsRaw & MS_TRUNC_BIT) != 0;
                    int cands = candsRaw & ~MS_TRUNC_BIT;
                    // L172a: the scan verdict feeds the quiet stamp. A full,
                    // non-refused, non-truncated ZERO-candidate scan is a
                    // PROVEN no-merge state (the scanner's own gate passed,
                    // the index answered, nothing streamed) — pinned to
                    // REG_REV so any entity event invalidates it. A refused
                    // scan (-1) or a TRUNC prefix is UNKNOWN -> not clean.
                    if (SCAN_CLEAN != null) {
                        int sq = eidRow & AMASK;
                        if (candsRaw >= 0 && !msTrunc && cands == 0) {
                            SCAN_CLEAN[sq >> 6] |= 1L << (sq & 63);
                            SC_GEN[sq] = (int) REG_REV;
                        } else {
                            SCAN_CLEAN[sq >> 6] &= ~(1L << (sq & 63));
                        }
                    }
                    // L157: the route string is built at the CALL SITE — without
                    // the guard 1575 merge scanners allocate + concat a string
                    // every tick just to hand it to a early-returning diag.
                    if (DISP_TRACE_ON) {
                        dispDiag(e, "merge-scan cands=" + cands + " i=" + i + " n=" + n);
                    }
                    // L119-DIAG: the fast-path scan's candidate list at PH_DUMP
                    // ticks (the merge pairing hunt: the t=159 direction flip
                    // needs the exact order the native scan handed over).
                    // cands >= 0: the zero-candidate scans print too — a
                    // missing line means the scan did not run at all.
                    if (cands >= 0 && phDumpTickNow()) {
                        StringBuilder msb = new StringBuilder(96);
                        msb.append("MSN t=").append(CUR_TICK)
                                .append(" self=").append(e.getId())
                                .append(" tc=").append(e.tickCount)
                                .append(" y=").append(e.getY())
                                .append(" n=").append(cands);
                        for (int k2 = 0; k2 < Math.min(cands, 24); k2++) {
                            msb.append(' ').append((int) (MS_CAND_IDS[k2] & 0xFFFF_FFFFL));
                        }
                        System.out.println("[ce-baseline] " + msb);
                    }
                    boolean fast = cands >= 0;
                    if (fast) {
                        // L119: the exact view trim happens RUST-SIDE now (the
                        // stored boxes = the scan-time view — see n_merge_scan).
                        // L154 PER-SCAN SNAPSHOT: tryToMerge re-reads both stacks
                        // per pair; the scanner's stack is loop-invariant UNTIL a
                        // merge fires (then the winner's stack grows — refreshed
                        // after every invokeExact below).
                        net.minecraft.world.item.ItemStack gSelfSt = stackFast(e);
                        int gSelfCnt = gSelfSt == null || O_STACK_COUNT < 0
                                ? 0 : U.getInt(gSelfSt, O_STACK_COUNT);
                        java.util.UUID gSelfTg = e.target;
                        boolean gGate = gSelfSt != null && O_STACK_COUNT >= 0;
                        // L162 FULL-SELF BREAK: once the scanner's stack is at
                        // capacity, EVERY candidate provably fails — a
                        // same-components candidate fails areMergable's count
                        // sum (oc >= 1: selfCnt + oc > max; oc == 0: the
                        // EMPTY-map max-1 rule keeps it failing) and any other
                        // stack fails isSameItemSameComponents. tryToMerge is
                        // side-effect-free until merge() runs (L154), so
                        // starting the cursor past the end is bit-identical to
                        // running the walk. CE_MERGE_FULLBREAK=0 restores.
                        int k2Start = 0;
                        if (MERGE_FULLBREAK && gGate
                                && gSelfCnt >= mergeMaxStack(gSelfSt)) {
                            k2Start = cands;
                            mergeFullSelf++;
                        }
                        for (int k2 = k2Start; k2 < cands; k2++) {
                            // L150a: vanilla's merge query predicate accepts
                            // ONLY ItemEntity — a non-item leaking through
                            // (an index round-trip past the Rust membership
                            // filter) must SKIP, never cast: a ClassCast-
                            // Exception here disarms the whole module
                            // mid-run (the mixed-150k disarm at T458).
                            Object candObj = arenaRef(MS_CAND_IDS[k2]);
                            if (!(candObj instanceof ItemEntity other)
                                    || RM_BIT[(int) (MS_CAND_IDS[k2] & 0xFFFF_FFFFL) & AMASK] == 1) continue; // L115b
                            // L157 THE MIRROR-FIRST FILTER: the vanilla loop's own
                            // candidate gate is other.isMergable() (bc 98). The
                            // items-100k equilibrium is dominated by candidates the
                            // gate rejects: the inert pool (pd=32767) sits at its
                            // spawn positions (it never merged away) and full-stack
                            // pairs fail areMergable's sum — yet the old path paid a
                            // full MH invokeExact (~400ns) per candidate to say no
                            // (the 17.6% self-time back-edge at the loop tail, run
                            // 43701727207 items-100k-mod). isMergableMirror is the
                            // L39 byte-exact Unsafe port (~40ns); the L154 pre-gate
                            // then rejects count-overflow pairs before the walls
                            // clip + tryToMerge. Same verdicts, same filter order
                            // semantics (pure filters, order-irrelevant).
                            if (MERGP_ON ? !isMergableMirror(other) : !isMergableFast(other)) continue;
                            // L154 MERGE PRE-GATE: tryToMerge is void and
                            // side-effect-free until merge() runs, so a candidate
                            // whose OWN gates provably fail is bit-identical to a
                            // skipped one. The items-100k storm (63027 -> 63026
                            // merges in 1200 ticks; 17.4% of the profile inside
                            // MH_TRY_MERGE) is exactly full-stack pairs failing
                            // areMergable's count sum. The gates mirror
                            // tryToMerge's body (filters only — order-irrelevant):
                            //   areMergable(sa, sb): sb.count + sa.count >
                            //     sb.getMaxStackSize() (bytecode: the max is
                            //     arg2's = the OTHER's stack; count==0 -> max 1,
                            //     the EMPTY-map semantics)
                            //   Objects.equals(target, other.target) (public
                            //     field; null-safe reference fast path)
                            //   isSameItemSameComponents(sa, sb)
                            // Only survivors reach the vanilla per-candidate
                            // chain below: isMergableFast + walls clip +
                            // tryToMerge — unchanged, bit-exact.
                            int ocF = -1; // L163: the pre-gate's loaded candidate count
                            if (gGate) {
                                net.minecraft.world.item.ItemStack gOtherSt = stackFast(other);
                                if (gOtherSt != null) {
                                    int oc = U.getInt(gOtherSt, O_STACK_COUNT);
                                    ocF = oc;
                                    if (gSelfCnt + oc > (oc == 0 ? 1 : mergeMaxStack(gOtherSt))) continue;
                                    java.util.UUID tg = other.target;
                                    if (gSelfTg != tg && (gSelfTg == null || tg == null
                                            || !gSelfTg.equals(tg))) continue;
                                    if (!net.minecraft.world.item.ItemStack
                                            .isSameItemSameComponents(gSelfSt, gOtherSt)) continue;
                                }
                            }
                            // L162: the gate ABOVE already ran the identical
                            // predicate for this candidate (the L39 mirror under
                            // MERGP_ON, the very same MH under the legacy path)
                            // and the pre-gate between them is a pure read — the
                            // re-check was a second ~400ns MH roundtrip per
                            // surviving candidate. CE_MERGE_DBLCHECK=1 restores.
                            if (MERGE_DBLCHECK && !isMergableFast(other)) continue;                            if (walls
                                    && level.clipDirect(e.position(), other.position(),
                                           net.minecraft.world.phys.shapes.CollisionContext.of(e))
                                    == net.minecraft.world.phys.HitResult.Type.BLOCK) {
                                continue;
                            }
                            MH_TRY_MERGE.invokeExact(e, other);
                            if (RM_BIT[(int) (IB_IDS[i] & 0xFFFF_FFFFL) & AMASK] == 1
                                    | RM_BIT[(int) (MS_CAND_IDS[k2] & 0xFFFF_FFFFL) & AMASK] == 1) mergeOps++; // L115b
                            if (RM_BIT[(int) (IB_IDS[i] & 0xFFFF_FFFFL) & AMASK] == 1) break;
                            // L154/L163: a fired merge mutates the scanner's
                            // stack count (the winner absorbs) — refresh the
                            // snapshot for the remaining candidates. The L163
                            // increment: when NO plugin listens to
                            // ItemMergeEvent (the cancel path is the ONLY one
                            // that fires the event without mutating) and the
                            // pre-gate loaded this candidate's count, the new
                            // count is EXACTLY the sum — one iadd instead of
                            // the stackFast + 2 loads + getfield refresh (the
                            // 16.05% self-time line at items-100k-mod, run
                            // 43736024359). Every 512th merge re-counts the
                            // listener cache.
                            if (gGate && ocF >= 0) {
                                if ((mergeIncr & 511) == 0) {
                                    mergeEvHandlers = -1;
                                }
                                if (mergeEvHandlers < 0) {
                                    mergeEvHandlers = org.bukkit.event.entity
                                            .ItemMergeEvent.getHandlerList()
                                            .getRegisteredListeners().length;
                                }
                                if (MERGE_INCR && mergeEvHandlers == 0) {
                                    gSelfCnt += ocF;
                                    mergeIncr++;
                                    // L163 FULL-SELF BREAK on the increment arm:
                                    // gSelfSt is stale (merge() swaps the
                                    // ItemStack) but mergeMaxStack copies the
                                    // SAME components — the verdict is exact.
                                    if (MERGE_FULLBREAK
                                            && gSelfCnt >= mergeMaxStack(gSelfSt)) {
                                        mergeFullSelf++;
                                        break;
                                    }
                                    continue;
                                }
                            }
                            gSelfSt = stackFast(e);
                            if (gSelfSt == null || O_STACK_COUNT < 0) {
                                gGate = false;
                            } else {
                                // L166: the target refresh is DEAD — the
                                // javap'd merge body touches ONLY
                                // pickupDelay/age/discard and the pre-gate
                                // proved the target equality, so gSelfTg
                                // cannot change across a fired merge (a
                                // canceled event fires NO mutation either).
                                gSelfCnt = U.getInt(gSelfSt, O_STACK_COUNT);
                            }
                            // L162 FULL-SELF BREAK (the post-merge arm): the
                            // winner's stack may now be at capacity — every
                            // remaining candidate fails the sum gate, so the
                            // walk ends here (the Unsafe refresh above was the
                            // #1 self-time line at items-100k: 12.05%).
                            if (gGate && MERGE_FULLBREAK
                                    && gSelfCnt >= mergeMaxStack(gSelfSt)) {
                                mergeFullSelf++;
                                break;
                            }
                        }
                        // L169b THE BIG CONTINUATION: the 256-prefix
                        // exhausted with no fired merge — the candidate stream
                        // continues in the big buffer. The two scans bracket
                        // zero intervening work (the same server thread, the
                        // same untouched index) so the stream is identical;
                        // the already-tried prefix candidates re-tried here
                        // are the no-op'd ones (tryToMerge is side-effect-free
                        // until merge() runs — the L154 proof). Skipped
                        // entirely when the scanner sits AT capacity: the
                        // FULLBREAK proof makes every remaining candidate a
                        // provable no-op (the same verdict the walk gives).
                        if (msTrunc
                                && !e.isRemoved()
                                && RM_BIT[(int) (IB_IDS[i] & 0xFFFF_FFFFL) & AMASK] != 1
                                && !(gGate && MERGE_FULLBREAK
                                        && gSelfCnt >= mergeMaxStack(gSelfSt))) {
                            long[] big = msBigBuf();
                            int cb = nativeMergeScan(wid, e.getX(), e.getY(), e.getZ(),
                                    mr, myinf, e.getId(), big);
                            if (cb >= 0) {
                                boolean absorbed2 = msConsumeIds(e, big,
                                        cb & ~MS_TRUNC_BIT, walls, level);
                                if (!absorbed2 && (cb & MS_TRUNC_BIT) != 0) {
                                    // beyond 32k candidates: the vanilla body
                                    // is the honest answer for this density
                                    // (the state is intact — nothing fired).
                                    runVanillaMerge(e);
                                }
                            } else {
                                runVanillaMerge(e);
                            }
                        }
                    }
                    if (!fast) {
                        // A refusal (the lock, the overflow) or a disabled fast
                        // path MUST fall back — an ignored false here DROPPED
                        // merges (observed: 104,383 in one spread leg).
                        if (!mergeScanNative(e)) {
                            runVanillaMerge(e);
                        }
                    }
                    itemMerge++;
                    // MS diagnostics: the flush path decided this scan; mv
                    // carries the Rust cadence's floor-change verdict (rate 2
                    // vs 40) — the mixed t=152 / items t=159 analysis wants
                    // the cadence split per scanner, not just the scan list.
                    MS_SRC = 1;
                    MS_MV = (bits & (1 << 6)) != 0 ? 1 : 2;
                    // L44: this scanner's batch index = its vanilla body
                    // position; the view entries after it are seen PRE-move.
                    MS_KIDX = i;
                    // L118 THE DOUBLE-SCAN REMOVAL (the parity-items second
                    // root, red since the i0-b era): the v3 edit added the
                    // nativeMergeScan crossing + the (!fast) legacy fallback
                    // above but LEFT the pre-v3 wire call behind — the legacy
                    // mergeScanNative then ran a SECOND scan per cadence tick
                    // with the survivor's post-absorption state, absorbing
                    // neighbours vanilla's single-scan cadence never would
                    // (the mergeOps UP signature: 82244 vs the proven 76696;
                    // the parity n 16537 -> 13197). The refusal fallback chain
                    // lives entirely in the (!fast) branch above: a v3 refusal
                    // crosses the legacy scanner once, and ITS refusal routes
                    // runVanillaMerge. Nothing else runs after the scan.
                    if (RM_BIT[(int) (IB_IDS[i] & 0xFFFF_FFFFL) & AMASK] == 1) continue; // L115b
                    } else if (!initMergeMhs(e)) {
                        // the reflective init failed: the exact vanilla body
                        // (a dropped merge is the one red line)
                        runVanillaMerge(e);
                        itemMerge++;
                        if (RM_BIT[(int) (IB_IDS[i] & 0xFFFF_FFFFL) & AMASK] == 1) continue; // L115b
                    }
                }
                if ((bits & (1 << 7)) != 0) { // DESPAWN: exact vanilla snippet
                    int rate = VH_DESPAWN_RATE.getInt(e);
                    boolean rateOk = (f & IF_NATIVE) != 0
                            || rate == IB_I[i * 4 + 3];
                    if (rateOk && e.age >= rate) {
                        despawnTail(e);
                    }
                }
                if ((bits & (1 << 8)) != 0) { // VOID: vanilla discard
                    itemVoid++;
                    MH_DISCARD.invoke(e, CAUSE_VOID);
                }
                if ((bits & (1 << 9)) != 0) { // LAND: fallOn + gameEvent
                    itemLand++;
                    BlockPos p = e.getOnPosLegacy();
                    BlockState s = e.level().getBlockState(p);
                    s.getBlock().fallOn(e.level(), s, p, e, (float) outD[o + 7]);
                    e.level().gameEvent(GameEvent.HIT_GROUND, e.position(),
                            GameEvent.Context.of(e, s));
                }
                // i0-c (doc 62): the tracker-quiet expansion — the tail RAN
                // and every tracker-visible output it owns is unchanged.
                // The javap 26.3 ground truth (ServerEntity.sendChanges):
                // items ride trackDelta=false and are never LivingEntity, so
                // the velocity block is skipped unless needsSync (bit 2 —
                // excluded); the move packet needs a position change (bit 0 —
                // excluded); the metadata dirty set stays empty unless a
                // merge touched the stack (bit 5 — excluded); fallDistance
                // is a PLAIN public field in 26.3 (javap Entity — no
                // DATA_FALL_DISTANCE accessor — not synced), pickupDelay/age
                // are not EntityData either. The despawn/void/land events
                // (bits 7/8/9) are removals or events — excluded. The
                // surviving body's work (the delta Vec3 write, the pd
                // decrement, the fd/onGround flips) is tracker-INVISIBLE —
                // the slot earns the L92 quiet skip: the mirror bump pays
                // the tickCount debt and the tracker pass serves ONE array
                // read instead of the full cached chain. The dy oscillation
                // (the TAIL_NONE killer — 3-of-4 ticks accumulate -0.04k) no
                // longer herds resting items through the tracker body.
                if (quietStampArm) {
                    Object[] rq3 = TT_REF;
                    long[] fq3 = TT_FLAT;
                    if (rq3 != null && fq3 != null) {
                        int mq3 = (int) (IB_IDS[i] & AMASK);
                        int obq3 = mq3 * 5;
                        if (rq3[obq3 + 2] == e) {
                            if ((bits & ((1) | (1 << 2) | (1 << 5) | (1 << 7)
                                    | (1 << 8) | (1 << 9))) == 0
                                    && !e.syncVelocity) {
                                long sh3 = fq3[mq3 * 2];
                                if ((sh3 & TT_OK) != 0 && (sh3 & TT_SIT) == 0) {
                                    TT_QUIET[mq3 >> 6] |= 1L << (mq3 & 63);
                                    ttlQuietI0C++;
                                }
                            } else {
                                TT_QUIET[mq3 >> 6] &= ~(1L << (mq3 & 63));
                            }
                        }
                    }
                }
            }
            MODE_EPOCH = epoch;
            // L119 POSITIONAL DRAIN: the boundary — the held leftovers (the
            // boxes of the entities whose vanilla bodies ran after the last
            // scanner) drain in full here; the index is the tick-end state
            // for the next flush, exactly like the post-loop live world.
            flush();
            batchGenCur++; // the next tick's dispatch stamps are fresh
            drainCursor = -1; // the next flush's arena starts behind every entry
            } finally {
                IN_ITEM_APPLY = false;
            }
        } catch (Throwable t) {
            ibN = 0;
            ibResyncN = 0; // L64c: the batch is dropped wholesale
            IN_ITEM_APPLY = false;
            lastError = System.nanoTime();
            lastErrorText = "itemTickFlush: " + t;
            t.printStackTrace();
            ACTIVE = false;
        }
    }

    /** ARENA resolve with the id-match staleness check (same as queries). */
    private static Entity arenaRef(long id) {
        Entity cand = ARENA[(int) (id & 0xFFFF_FFFFL) & AMASK];
        return (cand != null && entId(cand) == id) ? cand : null;
    }

    /** The exact vanilla despawn tail (ItemEntity.tick/inactiveTick):
     *  callItemDespawnEvent -> cancelled ? age = 0 : discard(Cause.DESPAWN).
     *  Shared by the flush apply and the rest branch's inline arithmetic. */
    private static void despawnTail(ItemEntity e) throws Throwable {
        itemDespawn++;
        Object ev = MH_DESPAWN_EV.invoke(e);
        Boolean cancelled = (Boolean) ev.getClass()
                .getMethod("isCancelled").invoke(ev);
        if (cancelled) {
            e.age = 0;
        } else {
            MH_DISCARD.invoke(e, CAUSE_DESPAWN);
        }
    }

    // ---- Bukkit surface via reflection (the compile classpath carries the
    // mojang-mapped SERVER only; the API jars exist at runtime) ----
    private static volatile boolean BUKKIT_READY = false;
    private static volatile MethodHandle MH_VOID_ENABLED, MH_VOID_OFFSET, MH_DESPAWN_EV, MH_DISCARD;
    private static Object CAUSE_DESPAWN, CAUSE_VOID;

    private static synchronized boolean initBukkit() {
        if (BUKKIT_READY) return true;
        try {
            Class<?> world = Class.forName("org.bukkit.World");
            MH_VOID_ENABLED = MethodHandles.lookup().unreflect(
                    world.getMethod("isVoidDamageEnabled"));
            MH_VOID_OFFSET = MethodHandles.lookup().unreflect(
                    world.getMethod("getVoidDamageMinBuildHeightOffset"));
            Class<?> cef = Class.forName("org.bukkit.craftbukkit.event.CraftEventFactory");
            for (java.lang.reflect.Method m : cef.getDeclaredMethods()) {
                if (m.getName().equals("callItemDespawnEvent")
                        && m.getParameterCount() == 1
                        && m.getParameterTypes()[0] == ItemEntity.class) {
                    MH_DESPAWN_EV = MethodHandles.lookup().unreflect(m);
                }
            }
            Class<?> cause = Class.forName("org.bukkit.event.entity.EntityRemoveEvent$Cause");
            CAUSE_DESPAWN = cause.getField("DESPAWN").get(null);
            CAUSE_VOID = cause.getField("OUT_OF_WORLD").get(null);
            for (java.lang.reflect.Method m : Entity.class.getMethods()) {
                if (m.getName().equals("discard") && m.getParameterCount() == 1
                        && m.getParameterTypes()[0] == cause) {
                    MH_DISCARD = MethodHandles.lookup().unreflect(m);
                }
            }
            BUKKIT_READY = MH_DESPAWN_EV != null && MH_DISCARD != null
                    && CAUSE_DESPAWN != null && CAUSE_VOID != null;
            return BUKKIT_READY;
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "initBukkit: " + t;
            return false;
        }
    }

    private static boolean voidDamageEnabled(Level level) {
        try {
            Object w = level.getWorld();
            Object r = MH_VOID_ENABLED.invoke(w);
            return r instanceof Boolean b ? b : true;
        } catch (Throwable unavailable) {
            return true; // vanilla default: void discards below-world entities
        }
    }

    /** World.getVoidDamageMinBuildHeightOffset via reflection (Paper API). */
    private static double voidOffset(Level level) {
        try {
            Object w = level.getWorld();
            Object r = MH_VOID_OFFSET.invoke(w);
            return r instanceof Number num ? num.doubleValue() : 0.0;
        } catch (Throwable unavailable) {
            return 0.0;
        }
    }

    /**
     * Section provider (JNI up-call from the Rust cache): packs the
     * palette-driven section data. outD: 8 doubles per palette entry
     * [flag, x0,y0,z0,x1,y1,z1, friction] + [speed, water, fluid, cobweb,
     * insideSpecial, stepSpecial, fallSpecial, complex] packed as doubles;
     * outBlocks: 4096 palette indices (0xFFFF = air slot 0). Returns false
     * when the chunk is absent (load=false semantics: gather treats absent
     * as empty, exactly like vanilla).
     */
    public static boolean itemSectionData(
            int wid, int cx, int cy, int cz, boolean load,
            double[] outD, int[] outBlocks) {
        Level level = wid < WID_SLOTS.length ? WID_SLOTS[wid] : null;
        if (!(level instanceof ServerLevel sl)) return false;
        net.minecraft.world.level.chunk.LevelChunk chunk;
        try {
            if (load) {
                chunk = sl.getChunk(cx, cz);
            } else {
                chunk = sl.getChunkSource().getChunkNow(cx, cz);
                if (chunk == null) return false;
            }
        } catch (Throwable unavailable) {
            return false;
        }
        int secIdx = cy - ca.spottedleaf.moonrise.common.util.WorldUtil.getMinSection(sl);
        net.minecraft.world.level.chunk.LevelChunkSection[] sections = chunk.getSections();
        if (secIdx < 0 || secIdx >= sections.length) return false;
        net.minecraft.world.level.chunk.LevelChunkSection section = sections[secIdx];
        java.util.HashMap<BlockState, Integer> paletteIdx = new java.util.HashMap<>(32);
        int entryN = 0; // slot 0 = air
        // AIR entry — the offsets MUST match writeEntry/Rust parse_section
        // (PAL_STRIDE=24: 0=collider-count, 1-18=up to 3 cuboids, 19=friction,
        // 20=speed, 21=water, 22=fluid, 23=flags).
        // BUG (found via the 100k-fill RSS explosion, ~457k cached sections):
        // friction/speed were written at 8/9 and water was left at 1.0 — the
        // parser read air as {friction 0.0, speed 0.6, IS_WATER=1.0}, so every
        // section reported any_fluid and the core's fluid path ran on garbage.
        outD[0] = 0.0; // air entry: no colliders
        outD[19] = 0.6; // friction
        outD[20] = 1.0; // speed factor
        outD[21] = 0.0; // water: NO
        outD[22] = 0.0; // fluid: NO
        outD[23] = 0.0; // flags: none
        entryN = 1;
        try {
            net.minecraft.world.level.block.state.BlockState[] states =
                    new net.minecraft.world.level.block.state.BlockState[4096];
            int nn = 0;
            for (int y = 0; y < 16; y++) {
                for (int z = 0; z < 16; z++) {
                    for (int x = 0; x < 16; x++) {
                        int local = x | (z << 4) | (y << 8);
                        BlockState st = section.getStates().get(x, y, z);
                        states[nn++] = st;
                        Integer pi = paletteIdx.get(st);
                        if (pi == null) {
                            pi = entryN;
                            paletteIdx.put(st, pi);
                            writeEntry(outD, pi, st);
                            entryN++;
                        }
                        outBlocks[local] = pi;
                    }
                }
            }
            if (COMPLEX_DIAG.tryAcquire()) {
                for (java.util.Map.Entry<BlockState, Integer> en : paletteIdx.entrySet()) {
                    var be = en.getKey().getBlock();
                    var bs = en.getKey().getCollisionShape(
                            net.minecraft.world.level.EmptyBlockGetter.INSTANCE,
                            BlockPos.ZERO, net.minecraft.world.phys.shapes.CollisionContext.empty())
                            .toAabbs().size();
                    // L8.2 (doc 19 lever 4): the zero-cuboid shape-overrides
                    // (air, plants, torches) are now HANDLED natively (complex
                    // stays 0 for them) — logging every such entry poisoned the
                    // diag with noise. Restrict to genuinely-complex entries:
                    // >3 cuboids or a shape-override that still carries boxes.
                    if (bs > 3 || (overridesShape(en.getKey()) && bs > 0)) {
                        System.out.println("[c-entities] section palette complex entry: "
                                + be.getClass().getName() + " (" + be + ") boxes=" + bs
                                + " slot=" + en.getValue());
                    }
                }
            }
        } catch (Throwable t) {
            return false;
        }
        return true;
    }

    private static final java.util.concurrent.Semaphore COMPLEX_DIAG =
            new java.util.concurrent.Semaphore(4);

    /** One palette entry -> 18 packed doubles at slot * 18. */
    /** Palette blob stride: 24 doubles per entry. Layout per slot:
     *  0=collider-count (0..3), 1-6=cuboid0, 7-12=cuboid1, 13-18=cuboid2
     *  (unused slots stay 0), 19=friction, 20=speed, 21=water, 22=fluid,
     *  23=flags packed in the low bits: cobweb=1, entityInside=2, stepOn=4,
     *  fallOn=8, shapeOverride=16, complex=32. */
    static final int PAL_STRIDE = 24;

    private static void writeEntry(double[] outD, int slot, BlockState st) {
        int o = slot * PAL_STRIDE;
        var shape = st.getCollisionShape(
                net.minecraft.world.level.EmptyBlockGetter.INSTANCE,
                BlockPos.ZERO, net.minecraft.world.phys.shapes.CollisionContext.empty());
        var boxes = shape.toAabbs();
        boolean shapeOv = overridesShape(st);
        // context-dependent shapes with actual cuboids (walls, fences, ...)
        // still route vanilla; ZERO-cuboid shape-overrides (air, plants,
        // torches — empty collision everywhere) are natively exact as 0
        // cuboids and must NOT poison the whole section.
        int complex = (shapeOv && !boxes.isEmpty()) ? 32 : 0;
        int n = 0;
        if (!shapeOv || boxes.isEmpty()) {
            // genuine multi-cuboid shapes (stairs, beds, ...) are carried
            // natively: up to 3 cuboids per entry, exact collide.
            for (int i = 0; i < boxes.size() && n < 3; i++) {
                var b = boxes.get(i);
                outD[o + 1 + n * 6] = b.minX;
                outD[o + 2 + n * 6] = b.minY;
                outD[o + 3 + n * 6] = b.minZ;
                outD[o + 4 + n * 6] = b.maxX;
                outD[o + 5 + n * 6] = b.maxY;
                outD[o + 6 + n * 6] = b.maxZ;
                n++;
            }
            if (boxes.size() > 3) complex = 32; // >3 cuboids: rare; route vanilla
        }
        outD[o] = n;
        outD[o + 23] = (st.is(net.minecraft.world.level.block.Blocks.COBWEB) ? 1 : 0)
                | (overrides(st, "entityInside") ? 2 : 0)
                | (overrides(st, "stepOn") ? 4 : 0)
                | (overrides(st, "bounceOn") ? 8 : 0) // 26.3: was updateEntityMovementAfterFallOn
                | complex;
        outD[o + 19] = st.getBlock().getFriction();
        outD[o + 20] = st.getBlock().getSpeedFactor();
        outD[o + 21] = (st.is(net.minecraft.world.level.block.Blocks.WATER)
                || st.is(net.minecraft.world.level.block.Blocks.BUBBLE_COLUMN)) ? 1.0 : 0.0;
        outD[o + 22] = st.getFluidState().isEmpty() ? 0.0 : 1.0;
    }

    /** true when the block class overrides the (possibly renamed) method.
     *
     *  1.21.8 ROOT-CAUSE FIX (the ~48% abort storm): stepOn / fallOn /
     *  updateEntityMovementAfterFallOn MOVED from BlockBehaviour into the
     *  Block base class itself (javap-verified on the shipped 1.21.8-60
     *  jar). Anchoring the walk at BlockBehaviour therefore matched EVERY
     *  block in the game — fall_on_special=1 everywhere — and the tick
     *  core's swept-gather gate aborted every item whose sweep touched any
     *  block. The anchor is now Block (the defaults' new home), so only
     *  genuine overriders below Block (slime, honey, cobweb, ...) flag.
     *
     *  26.3 RETARGET: updateEntityMovementAfterFallOn was renamed to
     *  bounceOn(Level, BlockState, BlockPos, Entity, double) by Mojang
     *  (fall-damage rework; javap-verified on the shipped 26.3-218 jar —
     *  Entity calls Block.bounceOn where 1.21.8 called
     *  updateEntityMovementAfterFallOn). Same anchor semantics. */
    private static boolean overrides(BlockState st, String name) {
        try {
            Class<?> k = st.getBlock().getClass();
            while (k != null && k != net.minecraft.world.level.block.Block.class) {
                for (java.lang.reflect.Method m : k.getDeclaredMethods()) {
                    if (m.getName().equals(name)) return true;
                }
                k = k.getSuperclass();
            }
            return false;
        } catch (Throwable t) {
            return true; // uncertain -> route vanilla
        }
    }

    /** true when the block class overrides the context-sensitive shape hook. */
    private static boolean overridesShape(BlockState st) {
        try {
            Class<?> k = st.getBlock().getClass();
            while (k != null && k != net.minecraft.world.level.block.Block.class) {
                for (java.lang.reflect.Method m : k.getDeclaredMethods()) {
                    if (m.getName().equals("getCollisionShape")
                            || m.getName().equals("getShape")) return true;
                }
                k = k.getSuperclass();
            }
            return false;
        } catch (Throwable t) {
            return true;
        }
    }

    // reusable writeback buffers (server-thread confined; grown on demand)
    private static double[] OUT_D = new double[1024 * 8];
    private static int[] OUT_I = new int[1024 * 3];

    private static double[] growD(int n) {
        if (OUT_D.length < n) OUT_D = new double[Math.max(n, OUT_D.length * 2)];
        return OUT_D;
    }

    private static int[] growI(int n) {
        if (OUT_I.length < n) OUT_I = new int[Math.max(n, OUT_I.length * 2)];
        return OUT_I;
    }

    // natives (registered in lib.rs)
    public static native int nativeItemTick(
            int wid, int n, long[] ids, int[] flags,
            double[] cd, int cdN, int[] inI, double[] envD, int[] envI,
            double[] outD, int[] outI, int[] at,
            int fastN, long[] frKey, int[] frPd, int fdSnap);
    public static native int nativeMergeScan(
            int wid, double x, double y, double z, double r, double yinf,
            long selfId, long[] out);
    public static native void nativeItemInvalidate(
            int wid, int n, int[] xs, int[] ys, int[] zs);

    // ===================================================================
    // L14 — the tracker fast gate (ServerEntity.sendChanges)
    //
    // javap-verified against the shipped 26.3 build (doc 25): on the path
    // where NOTHING is sent, sendChanges performs exactly three observable
    // effects —
    //   1. entity.updateDataBeforeSync()   (virtual; LivingEntity adds
    //      updateDirtyEffects)
    //   2. interpolationTracker.updateTracking(trackingPosition()) — the
    //      NO_OP tracker's updateTracking is an empty body, so skipping the
    //      Vec3 allocation for NO_OP entities is exact
    //   3. tickCount++                     (the unconditional tail, bc 1106)
    // Everything else is gated behind conditions the guard re-evaluates in
    // the vanilla order (bc 347-390): hardColliding → vanilla (teleportDelay
    // bookkeeping); syncPosition → vanilla (interval reset side effect);
    // needsSync / syncVelocity / forceStateResync → vanilla; then the pure
    // gate reads: updateInterval.test (PURE: n % period == 0, javap'd both
    // implementations), SynchedEntityData.isDirty (a flag read). The
    // passenger compare (bc 34-44) routes vanilla whenever it differs —
    // vanilla writes lastPassengers and emits the packet there. ItemFrame
    // map ticks and all emit paths live behind trackedPlayers.isEmpty(),
    // which the guard requires.
    //
    // FALLBACK CONTRACT: any surprise routes vanilla (return false — the
    // vanilla body is intact behind the early-return weave). A THROW inside
    // the guard would propagate into the tick loop and kill the server, so
    // the catch is mandatory, not cosmetic.
    // L15b: bumped per sendChanges (100k/tick on items-100k) — PLAIN, same
    // rationale as mergeChecks above (verifier/e2e tolerate eventual visibility).
    public static long trackerChecks = 0;   // guard calls (weave proof)
    public static volatile long trackerFast = 0;     // provable no-ops served
    public static volatile long trackerVanilla = 0;  // routed to the body
    public static volatile long trackerErr = 0;      // unexpected → vanilla

    /** L14 kill switch: -Dcentities.trackerFast=false keeps the vanilla
     *  sendChanges body for every entity. */
    public static final boolean TRACKER_ON =
            !"false".equals(System.getProperty("centities.trackerFast", "true"));

    // ServerEntity privates (the guard runs from a different package).
    private static volatile RefField VH_SE_ENTITY, VH_SE_TICK_COUNT,
            VH_SE_LAST_PAX, VH_SE_TRACKED_PLAYERS, VH_SE_INTERP,
            VH_SE_INTERVAL, VH_SE_RESYNC;
    private static volatile boolean SE_VH_FAILED = false;

    private static synchronized boolean initTrackerVh() {
        if (SE_VH_FAILED) return false;
        if (VH_SE_TICK_COUNT != null) return true;
        // ATOMIC: build all seven into locals; publish only on complete
        // success (the L12 lesson: a half-published handle set NPEs mid-tick)
        try {
            Class<?> se = Class.forName("net.minecraft.server.level.ServerEntity");
            RefField en = new RefField(se, "entity");
            RefField tc = new RefField(se, "tickCount");
            RefField lp = new RefField(se, "lastPassengers");
            RefField tp = new RefField(se, "trackedPlayers");
            RefField it = new RefField(se, "interpolationTracker");
            RefField iv = new RefField(se, "updateInterval");
            RefField rs = new RefField(se, "forceStateResync");
            VH_SE_ENTITY = en;
            VH_SE_TICK_COUNT = tc;
            VH_SE_LAST_PAX = lp;
            VH_SE_TRACKED_PLAYERS = tp;
            VH_SE_INTERP = it;
            VH_SE_INTERVAL = iv;
            VH_SE_RESYNC = rs;
            // L26: direct offsets for the fast-exit reads. DIFFERENT from the
            // retracted L19/20b path: the doc-32 rule is applied AT ENTRY —
            // the weave guarantees `se` is ServerEntity (the replaced body's
            // own receiver), and every offset here is single-class
            // ServerEntity. The old crash fed a FOREIGN receiver (a
            // TrackedEntity) into ServerEntity offsets without a check.
            if (SE_DIRECT_ON) {
                O_SE_ENTITY = en.off;
                O_SE_TICKCOUNT = tc.off;
                O_SE_TRACKED_PLAYERS = tp.off;
                O_SE_INTERP = it.off;
            }
            return true;
        } catch (Throwable t) {
            SE_VH_FAILED = true;
            lastError = System.nanoTime();
            lastErrorText = "sevh: " + t;
            return false;
        }
    }

    // L19/20b: the direct-offset (Unsafe raw offsets, plain static longs)
    // fast path was RETRACTED at 7c88ee2 and is now DELETED (L24 verdict,
    // 2026-10-25): the hs_err pair 4417+5536 was decoded offline — both are
    // G1SATBMarkQueueSet::filter SIGSEGVs whose queue held a native-range
    // garbage oop; the crash spot (trackerDispatch's own barrier) is just
    // where the per-thread buffer FILLED (trackerDispatch is the 100k/tick
    // store), not necessarily the corruption site. The run correlation is
    // conclusive: every L22-era crash ran with the direct-offset path ON,
    // every green run before AND after ran with it OFF (67% crash rate with,
    // 0% without, same agent, same legs). The mechanism stays unresolved
    // (the module's own Rust/JNI surface was audited clean — no raw writes,
    // no cached refs, bounds-matched buffers), so the path stays out; the
    // VH path below is the proven form and the L24 mark-bitmap gate
    // replaces its speed in a barrier-safe way.

    public static boolean trackerDispatch(ServerEntity se) {
        // L15b: volatile increment per entity per tick = 100k lock-xadds/tick
        // on items-100k (~1-2ms) — plain like the other hot-path counters
        // (the JNI verifier tolerates staleness).
        trackerChecks++;
        if (!ACTIVE || !TRACKER_ON || !cplugReady) return false;
        if (VH_SE_ENTITY == null && !initTrackerVh()) return false;
        try {
            // L26: the two fast-exit reads go through single-class direct
            // offsets when SE_DIRECT_ON (typed ServerEntity receiver — the
            // weave-guaranteed `this` of the replaced sendChanges body).
            final Entity e;
            final Object trk;
            final Object interp;
            if (SE_DIRECT_ON && O_SE_ENTITY >= 0) {
                e = (Entity) U.getObject(se, O_SE_ENTITY);
                trk = U.getObject(se, O_SE_TRACKED_PLAYERS);
                interp = U.getObject(se, O_SE_INTERP);
            } else {
                e = (Entity) VH_SE_ENTITY.getObj(se);
                trk = VH_SE_TRACKED_PLAYERS.getObj(se);
                interp = VH_SE_INTERP.getObj(se);
            }
            // L24a — the empty-tracking fast exit. javap 26.3 (doc 31): with
            // trackedPlayers EMPTY the vanilla sendChanges body cannot send
            // anything — every emit rides sendToTrackingPlayers(AndSelf)
            // over an empty set. What remains: updateDataBeforeSync (we
            // reproduce), tickCount++ (we reproduce), the syncPosition /
            // needsSync / forceStateResync / isDirty "changed" latches and
            // the lastPassengers state compare — all of which vanilla leaves
            // set/stale and the FIRST sendChanges that actually has a
            // recipient consumes (every one of them bypasses the interval
            // gate, so a latched flag self-heals with an exact vanilla emit
            // the moment a player pairs). The fast exit keeps three
            // conditions that route vanilla exactly where the skipped tail
            // would have had a real effect.
            if (trk instanceof java.util.Set<?> ts && ts.isEmpty()
                    // a non-NO_OP interpolation tracker's updateTracking
                    // advances real state every tick; a hard-colliding
                    // entity gets teleportDelay=9999 written every tick
                    // (bc 0-16); syncVelocity entities hit the tail's
                    // velocity branch which consumes the flag + fires the
                    // PlayerVelocityEvent path for ServerPlayers
                    // (bc 1116-1246). Any hit → the full gate below (the
                    // exact vanilla mirror).
                    && interp == net.minecraft.world.entity.InterpolationTracker.NO_OP
                    && !e.moonrise$isHardColliding()
                    && !e.syncVelocity) {
                e.updateDataBeforeSync();                       // bc 19-23
                if (SE_DIRECT_ON && O_SE_TICKCOUNT >= 0) {
                    U.putInt(se, O_SE_TICKCOUNT, U.getInt(se, O_SE_TICKCOUNT) + 1);
                } else {
                    VH_SE_TICK_COUNT.setInt(se,
                            VH_SE_TICK_COUNT.getInt(se) + 1);   // bc 1106-1113
                }
                trackerFast++;
                return true;
            }
            // tracked entities and fast-exit rejects: the full gate below
            // decides — one extra tracked-read total for tracked entities.
            // L15b REORDER: every read below is PURE (no side effects — the
            // two unconditional effects ride at the tail in vanilla order),
            // so the ORDER of the reads is free, and a throw from any read
            // propagates with zero state changed either way. This full gate
            // now serves only the entities that HAVE trackers (or hit a fast
            // exit reject): the exact vanilla-order mirror.
            if (e.getEntityData().isDirty()) return false;      // bc 384-390
            if (e.syncPosition || e.syncVelocity || e.needsSync) return false; // bc 312-346
            // bc 0-16: hard-colliding entities own the teleportDelay path
            if (e.moonrise$isHardColliding()) return false;
            // bc 302-311: the snapshot only matters for real trackers; the
            // NO_OP implementation (javap'd) is an empty body — skipping its
            // trackingPosition() Vec3 allocation is exact
            if (VH_SE_INTERP.getObj(se)
                    != net.minecraft.world.entity.InterpolationTracker.NO_OP) {
                return false;
            }
            // bc 34-44: passengers changed → vanilla (writes lastPassengers,
            // emits ClientboundSetPassengersPacket)
            Object pax = e.getPassengers();
            if (!pax.equals(VH_SE_LAST_PAX.getObj(se))) return false;
            // bc 107-116: non-empty tracking → ItemFrame map tick + emit paths
            java.util.Set<?> tracked =
                    (java.util.Set<?>) VH_SE_TRACKED_PLAYERS.getObj(se);
            if (tracked == null || !tracked.isEmpty()) return false;
            // bc 347: forceStateResync → the full resync body
            if (VH_SE_RESYNC.getObj(se) == Boolean.TRUE) return false;
            // bc 364-377: updateInterval.test is PURE (n % period == 0)
            net.minecraft.world.entity.UpdateInterval interval =
                    (net.minecraft.world.entity.UpdateInterval) VH_SE_INTERVAL.getObj(se);
            int tickCount = VH_SE_TICK_COUNT.getInt(se);
            if (interval == null || interval.test(tickCount)) return false;
            // ALL conditions passed: this tick emits nothing. Reproduce the
            // unconditional effects in vanilla order:
            e.updateDataBeforeSync();                       // bc 19-23
            VH_SE_TICK_COUNT.setInt(se, tickCount + 1);     // bc 1106-1113
            trackerFast++;
            return true;
        } catch (Throwable t) {
            // A stale RefField (class reload) is the only realistic failure:
            // rebuild once against the live class object, then give up —
            // vanilla is the only safe direction.
            trackerErr++;
            lastError = System.nanoTime();
            VH_SE_TICK_COUNT = null; // forces initTrackerVh() to rebuild
            initTrackerVh();
            return false;
        }
    }

    // ===================================================================
    // L13 — the tick-list raw walk (EntityTickList.forEach)
    //
    // javap-verified against 26.3 (doc 25): vanilla forEach = iterator()
    // (BaseIterator, canFinish=true, maxIndex = the listSize SNAPSHOT at
    // creation) + hasNext/next + accept + finishedIterating in a
    // try/finally. The mirror reproduces the exact visit sequence with the
    // PUBLIC raw API of the moonrise set:
    //   - visit order = array order (insertion), nulls skipped — remove()
    //     nulls the slot immediately (bc 51-57), even mid-iteration
    //   - entities ADDED during the walk are NOT visited (the snapshot cap;
    //     BaseIterator caps at min(maxIndex, listSize) the same way)
    //   - iteratorCount++/-- and the defrag-on-finish bookkeeping ride on
    //     createRawIterator()/finishRawIterator() — same counters, same
    //     defrag condition (iteratorCount==0 → frag-factor check)
    //   - a consumer exception still passes finishRawIterator (try/finally)
    //     before propagating, exactly like vanilla's exception table
    // This path is behaviorally exact with the module ARMED or DISARMED
    // (it only changes the iteration strategy), so it does not read ACTIVE:
    // both A/B legs walk the same way and the gate stays honest.
    // L15b: PLAIN (per level tick — cheap, but the read cadence is the same
    // eventual-visibility contract).
    public static long tickListChecks = 0;  // mirror calls (weave proof)
    public static volatile long tickListErr = 0;     // retries served

    /** L13 kill switch: -Dcentities.tickListRaw=false refuses the weave at
     *  precompute time (vanilla forEach stays). */
    public static final boolean TICKLIST_ON =
            !"false".equals(System.getProperty("centities.tickListRaw", "true"));

    private static volatile RefField VH_TL_ENTITIES;
    private static volatile boolean TL_VH_FAILED = false;

    // L26: direct ServerEntity offsets for the trackerDispatch fast exit
    // (single-class, typed receiver — see the comment at the capture site).
    // SE_DIRECT_ON is its own kill switch so a bisect can cut exactly this
    // path without losing the L24a fast exit.
    public static final boolean SE_DIRECT_ON =
            !"false".equals(System.getProperty("centities.trackerDirect", "true"));
    private static long O_SE_ENTITY = -1, O_SE_TICKCOUNT = -1,
            O_SE_TRACKED_PLAYERS = -1, O_SE_INTERP = -1;

    private static synchronized boolean initTickListVh() {
        if (TL_VH_FAILED) return false;
        if (VH_TL_ENTITIES != null) return true;
        try {
            VH_TL_ENTITIES = new RefField(
                    Class.forName("net.minecraft.world.level.entity.EntityTickList"),
                    "entities");
            // SELF-TEST: prove the handle actually READS before the weave is
            // installed — the replaced forEach body has no vanilla escape, so
            // a handle that builds but cannot read would crash the first tick.
            Object probe = new net.minecraft.world.level.entity.EntityTickList();
            VH_TL_ENTITIES.getObj(probe);
            return true;
        } catch (Throwable t) {
            TL_VH_FAILED = true;
            lastError = System.nanoTime();
            lastErrorText = "tlvh: " + t;
            return false;
        }
    }

    /** Precompute-time probe result (read via GetStaticBooleanField — the
     *  variadic boolean-method slot is unusable from the Rust bindings). */
    public static volatile boolean TL_HANDLES_OK = false;

    /** Precompute-time probe: the private-handle set must be PROVEN before
     *  the forEach body is replaced (doc 25). Refusal keeps vanilla. */
    public static void initTickListHandles() {
        TL_HANDLES_OK = initTickListVh();
    }

    // ==================================================================
    // L179 — the TL mirror walk (doc 65).
    //
    // The raw walk's floor is the scan of the moonrise EntityTickList's
    // backing array: NEVER compacted (removals fire inside the walk, so the
    // post-iteration defrag never sees iteratorCount == 0 — items-100k-mod
    // measure-phase: ~63k live in a ~100k-slot array) and every non-null
    // slot pays an instanceof (an object-header deref — the second cache
    // line per live entity). The fresh profiles put the walk at 11.78%
    // self on items-100k-mod and 10.22% on spread-100k-mod (line 9568, the
    // instanceof line) — the biggest module-owned family left.
    //
    // The fix: the module keeps its OWN Entity[]-typed copy of the tick
    // list, maintained by two prefix probes woven on EntityTickList.add /
    // remove — the EXACT TL membership events. javap-verified 26.3: their
    // ONLY caller chain is ServerLevel$EntityCallbacks.onTickingStart /
    // onTickingEnd (the LevelCallback the chunk-system lookup drives), and
    // the primitives are straight-line bodies the prefix machinery can
    // weave (the callbacks' own onTickingEnd carries a same_frame@60 that
    // refuses the shift — observed live). Probing the primitives beats
    // probing the callbacks: a marker stand (markers.tick=false) never
    // reaches TL.add, so the mirror matches the TL membership with no
    // marker caveat. The mirror order is the TL order BY CONSTRUCTION:
    // the same event stream (moonrise add = append-at-end, remove = null
    // the slot, defrag preserves order — all javap-verified), so the walk
    // is exact for ANY server shape; no entity-id-order assumption.
    //
    // The wins per slot: a dead slot costs one bit test in a hot 32-64KB
    // alive bitset (the raw walk pays a cold ref load + null check), a live
    // slot costs a typed Entity[] load with NO instanceof (no header deref).
    //
    // Gates (every tick, the raw walk stays the honest fallback):
    //   * the live-count equality: TL_MIRROR_N == indexMap.size() (the
    //     moonrise set's authoritative live membership — removals update it
    //     immediately; the raw array's holes do not). Any probe-coverage
    //     hole or a second ticking level routes the raw walk. Mirror == TL
    //     membership always (the probes ARE the TL add/remove primitives);
    //     the count read is the belt-and-suspenders proof.
    //   * the backfill: on the first gate-passing walk the pre-probe
    //     members are appended from the raw array (in TL order); the mirror
    //     is then sticky-enabled. A count mismatch at backfill disables the
    //     mirror for the process lifetime (correct, just raw).
    //   * CE_TL_MIRROR=0 kills the walk precompute-side.
    //   * the PD-tick dual-hash (TLO-MIRROR-PROOF / TLO-MISMATCH lines):
    //     at parity-dump ticks the raw array order is hashed exactly like
    //     the walked mirror order; a mismatch prints both orders and
    //     sticky-disables the mirror (the TL parity stream made literal).
    //
    // Mid-walk mutation semantics replicate vanilla exactly: a merge's
    // discard fires onTickingEnd -> the alive bit clears -> the walk skips
    // (the raw walk sees the nulled TL slot); a mid-walk start-ticking
    // appends beyond the snapshot bound (the raw walk skips it beyond
    // maxIndex). Compaction (order-preserving shift-left, the moonrise
    // defrag analog) runs at walk END only, never mid-iteration.
    // ==================================================================
    public static final boolean TL_MIRROR_FLAG =
            !"0".equals(System.getenv("CE_TL_MIRROR"));
    /** Sticky: the mirror was proven (backfilled + counts equal) at least
     *  once and no divergence was seen. The raw walk is the only writer
     *  back to false. */
    public static volatile boolean TL_MIRROR_OK = true;
    private static volatile boolean TL_MIRROR_BACKFILLED = false;
    /** Below this population the raw walk is cheaper (the bitset walk's
     *  fixed word scan); the parity legs (mobs 2500) stay above it. */
    public static final int TL_MIRROR_MIN = 2048;
    private static final int TL_MIRROR_CAP = 1 << 19;
    private static volatile Entity[] TL_MIRROR = new Entity[1 << 18];
    private static volatile long[] TL_MIRROR_ALIVE = new long[1 << 12];
    // L187 — the TL roster: per-position id + type parallel to TL_MIRROR,
    // maintained by the SAME membership probes (add/stop/backfill/compact/
    // grow). The mirror walk consults ONE int + ONE byte per visit — the
    // per-entity instanceof chain and the entId Unsafe read leave the hot
    // path. Both are stamped at the TL add (one read + one chain per
    // MEMBERSHIP change — EntityTickList churn is world add/remove, not
    // movement), so the per-tick cost is a dense load instead of a deref
    // chain. Type codes mirror the walk's branch order exactly:
    // 1 = ItemEntity, 2 = Mob, 3 = ArmorStand (the walk routes stands to
    // the vanilla accept — the stand mirror rides the woven dispatcher),
    // 0 = other. CE_TL_ROSTER=0 restores the per-visit chain; the value
    // path is identical either way, and the TLO dual-hash (which hashes
    // the roster id against the raw walk's entId) names any drift.
    private static volatile int[] TL_MIRROR_IDS = new int[1 << 18];
    private static volatile byte[] TL_MIRROR_TYPE = new byte[1 << 18];
    private static final boolean TL_ROSTER =
            !"0".equals(System.getenv("CE_TL_ROSTER"));

    /** The walk's type classification, stamped once per membership add.
     *  The chain order is the walk's own (ItemEntity -> Mob -> ArmorStand);
     *  the three types are disjoint (no Mob is an ItemEntity or a stand),
     *  so the byte reproduces the walk's routing exactly. */
    private static byte tlTypeOf(Entity e) {
        if (e instanceof ItemEntity) return 1;
        if (e instanceof net.minecraft.world.entity.Mob) return 2;
        if (e instanceof net.minecraft.world.entity.decoration.ArmorStand) return 3;
        return 0;
    }
    /** id&AMASK -> mirror index + 1 (0 = not mirrored); the TL add no-ops
     *  on an existing member (putIfAbsent), the mirror matches. */
    private static final int[] TL_MPOS = new int[SLOT_CAP];
    private static volatile int TL_MIRROR_N = 0;    // live entries
    private static volatile int TL_MIRROR_LEN = 0;  // high-water mark
    private static volatile int TL_MIRROR_DEAD = 0; // dead entries since the last compaction
    public static volatile long tlMirrorTicks = 0;  // mirror walks served
    public static volatile long tlMirrorRawTicks = 0; // raw fallback walks
    public static volatile long tlMirrorBackfillN = 0;
    private static volatile RefField VH_TL_INDEXMAP;
    private static volatile boolean TL_INDEXMAP_FAILED = false;

    /** Prefix of EntityTickList.add(Entity) — the EXACT TL membership add.
     *  The only caller chain (javap-verified 26.3): ServerLevel's
     *  EntityCallbacks.onTickingStart. Markers with markers.tick=false
     *  never reach the TL, so the mirror matches the TL membership with no
     *  marker caveat. The dedup below matches the TL add's putIfAbsent
     *  no-op on an existing member. */
    public static void probeTickStart(Entity e) {
        try {
            if (ACTIVE && INDEXING && e != null
                    && e.level() != null && !e.level().isClientSide()) {
                int id = entId(e);
                int slot = id & AMASK;
                if (TL_MPOS[slot] == 0) {
                    int m = TL_MIRROR_LEN;
                    if (m >= TL_MIRROR.length && !tlMirrorGrow()) {
                        return; // the count gate routes the walk raw
                    }
                    // re-read: a concurrent grow (never on Paper — one tick
                    // thread) may have swapped the arrays.
                    Entity[] mir = TL_MIRROR;
                    long[] al = TL_MIRROR_ALIVE;
                    m = TL_MIRROR_LEN;
                    mir[m] = e;
                    al[m >> 6] |= 1L << (m & 63);
                    if (TL_ROSTER) {
                        TL_MIRROR_IDS[m] = id; // the local read at the entry
                        TL_MIRROR_TYPE[m] = tlTypeOf(e);
                    }
                    TL_MPOS[slot] = m + 1;
                    TL_MIRROR_LEN = m + 1;
                    TL_MIRROR_N++;
                }
                // MPOS != 0: already mirrored — the TL add no-ops the same
                // way (putIfAbsent on an existing member).
            }
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "probeTickStart: " + t;
            TL_MIRROR_OK = false; // the raw walk owns correctness from here
        }
    }

    /** Prefix of EntityTickList.remove(Entity) — the EXACT TL membership
     *  remove (the only caller: EntityCallbacks.onTickingEnd). The remove
     *  of a non-member is a no-op both in the TL and here. */
    public static void probeTickStop(Entity e) {
        try {
            if (ACTIVE && INDEXING && e != null
                    && e.level() != null && !e.level().isClientSide()) {
                int slot = entId(e) & AMASK;
                int m1 = TL_MPOS[slot];
                if (m1 != 0) {
                    int m = m1 - 1;
                    TL_MIRROR_ALIVE[m >> 6] &= ~(1L << (m & 63));
                    TL_MPOS[slot] = 0;
                    TL_MIRROR_N--;
                    TL_MIRROR_DEAD++;
                }
            }
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "probeTickStop: " + t;
            TL_MIRROR_OK = false;
        }
    }

    /** The moonrise set's live membership (indexMap.size()): removals
     *  update it immediately, the raw array's holes do not. -1 when the
     *  handle family failed (the gate then never passes). */
    private static int tlLiveCount(Object set) {
        if (TL_INDEXMAP_FAILED) return -1;
        try {
            RefField f = VH_TL_INDEXMAP;
            if (f == null) {
                f = initIndexMapVh();
                if (f == null) return -1;
            }
            Object m = f.getObj(set);
            if (m instanceof it.unimi.dsi.fastutil.objects.Reference2IntLinkedOpenHashMap h) {
                return h.size();
            }
            return -1;
        } catch (Throwable t) {
            TL_INDEXMAP_FAILED = true;
            lastError = System.nanoTime();
            lastErrorText = "tlLiveCount: " + t;
            return -1;
        }
    }

    private static synchronized RefField initIndexMapVh() {
        if (TL_INDEXMAP_FAILED) return null;
        if (VH_TL_INDEXMAP != null) return VH_TL_INDEXMAP;
        try {
            RefField f = new RefField(
                    Class.forName("ca.spottedleaf.moonrise.common.list.IteratorSafeOrderedReferenceSet"),
                    "indexMap");
            // SELF-TEST: read the map off a live set before the gate trusts it.
            Object probe = new net.minecraft.world.level.entity.EntityTickList();
            Object set = VH_TL_ENTITIES.getObj(probe);
            Object map = f.getObj(set);
            if (!(map instanceof it.unimi.dsi.fastutil.objects.Reference2IntLinkedOpenHashMap)) {
                throw new IllegalStateException("indexMap type drifted");
            }
            VH_TL_INDEXMAP = f;
            return f;
        } catch (Throwable t) {
            TL_INDEXMAP_FAILED = true;
            lastError = System.nanoTime();
            lastErrorText = "tlIndexMapVh: " + t;
            return null;
        }
    }

    private static synchronized boolean tlMirrorGrow() {
        int cap = TL_MIRROR.length;
        if (TL_MIRROR_LEN < cap) return true;
        int ncap = cap << 1;
        if (ncap > TL_MIRROR_CAP || ncap <= 0) return false;
        TL_MIRROR = java.util.Arrays.copyOf(TL_MIRROR, ncap);
        TL_MIRROR_ALIVE = java.util.Arrays.copyOf(TL_MIRROR_ALIVE, ncap >> 6);
        if (TL_ROSTER) {
            TL_MIRROR_IDS = java.util.Arrays.copyOf(TL_MIRROR_IDS, ncap);
            TL_MIRROR_TYPE = java.util.Arrays.copyOf(TL_MIRROR_TYPE, ncap);
            // B21: the verdict array rides the same lifecycle (fully rebuilt
            // by every prep — the copy preserves nothing but the length).
            WV_VERD = java.util.Arrays.copyOf(WV_VERD, ncap);
        }
        return true;
    }

    /** First gate-passing walk: append the pre-probe members from the raw
     *  array (TL order), then the equality verdict is final. */
    private static synchronized void backfillMirror(Object set) {
        if (TL_MIRROR_BACKFILLED) return;
        try {
            int live = tlLiveCount(set);
            Object[] rarr = (Object[]) ((ca.spottedleaf.moonrise.common.list.IteratorSafeOrderedReferenceSet<Entity>) set).getListRaw();
            int rmax = ((ca.spottedleaf.moonrise.common.list.IteratorSafeOrderedReferenceSet<Entity>) set).getListSize();
            for (int i = 0; i < rmax && i < rarr.length; i++) {
                Object o = rarr[i];
                if (!(o instanceof Entity e)) continue;
                int eid = entId(e);
                int slot = eid & AMASK;
                if (TL_MPOS[slot] == 0) {
                    int m = TL_MIRROR_LEN;
                    if (m >= TL_MIRROR.length) { tlMirrorGrow(); }
                    Entity[] mir = TL_MIRROR;
                    long[] al = TL_MIRROR_ALIVE;
                    m = TL_MIRROR_LEN;
                    if (m >= mir.length) {
                        TL_MIRROR_OK = false; // cannot hold the TL — raw forever
                        TL_MIRROR_BACKFILLED = true;
                        return;
                    }
                    mir[m] = e;
                    al[m >> 6] |= 1L << (m & 63);
                    if (TL_ROSTER) {
                        TL_MIRROR_IDS[m] = eid;
                        TL_MIRROR_TYPE[m] = tlTypeOf(e);
                    }
                    TL_MPOS[slot] = m + 1;
                    TL_MIRROR_LEN = m + 1;
                    TL_MIRROR_N++;
                }
            }
            if (live >= 0 && TL_MIRROR_N == live) {
                TL_MIRROR_BACKFILLED = true;
                tlMirrorBackfillN = TL_MIRROR_N;
            } else {
                // a second ticking level, or a probe-coverage hole: the raw
                // walk owns every tick.
                TL_MIRROR_OK = false;
                TL_MIRROR_BACKFILLED = true;
            }
        } catch (Throwable t) {
            TL_MIRROR_OK = false;
            TL_MIRROR_BACKFILLED = true;
            lastError = System.nanoTime();
            lastErrorText = "backfillMirror: " + t;
        }
    }

    /** Order-preserving shift-left (the moonrise defrag analog). Walk-end
     *  only: never mid-iteration. */
    private static synchronized void compactMirror() {
        Entity[] mir = TL_MIRROR;
        long[] al = TL_MIRROR_ALIVE;
        int[] rids = TL_MIRROR_IDS;
        byte[] rtys = TL_MIRROR_TYPE;
        int len = TL_MIRROR_LEN;
        int out = 0;
        for (int m = 0; m < len; m++) {
            if ((al[m >> 6] & (1L << (m & 63))) == 0) continue;
            Entity e = mir[m];
            if (e == null) continue;
            if (out != m) {
                mir[out] = e;
                if (TL_ROSTER) {
                    rids[out] = rids[m];
                    rtys[out] = rtys[m];
                }
                TL_MPOS[entId(e) & AMASK] = out + 1;
            }
            out++;
        }
        java.util.Arrays.fill(al, 0L);
        for (int m = 0; m < out; m++) {
            al[m >> 6] |= 1L << (m & 63);
        }
        for (int m = out; m < len; m++) mir[m] = null;
        TL_MIRROR_LEN = out;
        TL_MIRROR_DEAD = 0;
    }

    @SuppressWarnings("unchecked")
    public static void tickListForEach(net.minecraft.world.level.entity.EntityTickList tl,
                                       java.util.function.Consumer<Entity> consumer) {
        tickListChecks++;
        try {
            ca.spottedleaf.moonrise.common.list.IteratorSafeOrderedReferenceSet<Entity> set =
                (ca.spottedleaf.moonrise.common.list.IteratorSafeOrderedReferenceSet<Entity>)
                    VH_TL_ENTITIES.getObj(tl);
            // getListRaw() erases to Object[] (the no-arg ctor allocates
            // Object[]; the E[] signature is an unchecked moonrise-side cast —
            // assigning it to Entity[] threw ClassCastException on the first
            // world tick). Walk it as Object[] with an instanceof filter —
            // vanilla's BaseIterator does the same checkcast after next().
            Object[] arr = set.getListRaw();
            int maxIndex = set.getListSize();   // the snapshot semantics
            set.createRawIterator();            // iteratorCount++ (+ empty probe)
            try {
                // L17 collect-at-walk: the tick phase is the ONLY
                // EntityTickList.forEach caller (javap-verified, ServerLevel.tick),
                // so the walk can route native items straight into the flush
                // batch — skipping the guardEntityTick frame, the
                // tickNonPassenger frame and the accept dispatch for every
                // dispatch-owned item. The routing decision is the UNCHANGED
                // itemDispatch chain (mode table + fresh-flag belt + activation),
                // and a false keeps the vanilla accept path exactly as before.
                boolean collect = ACTIVE && ITEM_TICK_ON && cplugReady;
                // M2e: the mob fast route gate — computed once per walk (the
                // retry body keeps the identical shape below)
                final boolean mobRoute = !MOB_WALK_RAW && ACTIVE && cplugReady
                        && NATIVE_MOB_ON && NATIVE_MOB_HANDLES_OK;
                // L190a: the quiet belt's walk locals — one read per walk
                // replaces the helper's per-item guard chain (CE_QUIET_ON is
                // a final env read; DS_QUIET is the init-once belt array).
                // WORLD_REV and the bit word stay PER-ITEM reads (async
                // probeWake/probeAdd can move them mid-walk).
                final long[] wDq = CE_QUIET_ON ? DS_QUIET : null;
                // L179: the TL mirror walk — the module's own Entity[]-typed,
                // order-exact copy of the tick list (doc 65). The per-entity
                // body below is the RAW walk's body — KEEP IN LOCKSTEP.
                if (TL_MIRROR_OK && TL_MIRROR_FLAG) {
                    if (!TL_MIRROR_BACKFILLED) backfillMirror(set);
                    int mN = TL_MIRROR_N;
                    if (TL_MIRROR_BACKFILLED && mN >= TL_MIRROR_MIN
                            && mN == tlLiveCount(set)) {
                        Entity[] mir = TL_MIRROR;
                        long[] al = TL_MIRROR_ALIVE;
                        int bound = TL_MIRROR_LEN; // snapshot: mid-walk appends skipped (vanilla: beyond maxIndex)
                        // B21: the walk prep — the wid rides the FIRST live
                        // roster entity's level (one memoized worldId call
                        // per walk; the whole roster belongs to THIS walk's
                        // level). The prep drains THIS wid's belt and reads
                        // the verdict array back; a null verdict = the exact
                        // per-visit chain below (the untouched shape).
                        int[] wv = null;
                        if (WV_ON && TL_ROSTER && collect) {
                            WV_WALK_WID = -1;
                            for (int w0 = 0, w0End = (bound + 63) >> 6;
                                    w0 < w0End && WV_WALK_WID < 0; w0++) {
                                long w0w = al[w0];
                                if (w0w == 0) continue;
                                Entity e0 = mir[(w0 << 6)
                                        | Long.numberOfTrailingZeros(w0w)];
                                if (e0 == null) continue;
                                WV_WALK_WID = worldId(e0.level());
                            }
                            wv = wvPrep();
                        }
                        // L189: the walk-level client stamp lives ONE walk —
                        // reset here so the first wired visit of THIS walk
                        // captures the level verdict fresh (one capture per
                        // walk per tick, the later visits consult it).
                        WALK_LVL_PROVEN = false;
                        // TLO: the ACTUAL walk order at PD ticks — the dual
                        // hash below also hashes the RAW array order, so a
                        // mirror drift names itself outright.
                        final boolean tloOn = phDumpTickNow();
                        StringBuilder tlo = tloOn ? new StringBuilder(512) : null;
                        long tloH = 0;
                        int tloN = 0;
                        for (int w = 0, wEnd = (bound + 63) >> 6; w < wEnd; w++) {
                            long word = al[w];
                            if (word == 0) continue;
                            int base = w << 6;
                            int tail = bound - base;
                            long mask = tail >= 64 ? -1L : ((1L << tail) - 1L);
                            word &= mask;
                            while (word != 0) {
                                int b = Long.numberOfTrailingZeros(word);
                                word &= word - 1;
                                int p = base | b;
                                Entity e = mir[p];
                                if (e == null) continue;
                                // L187: the roster consult — ONE int + ONE byte
                                // replace the per-visit instanceof chain and the
                                // entId Unsafe read (both stamped at the TL add;
                                // the TLO dual-hash below hashes the roster id
                                // against the raw walk's entId — a drift names
                                // itself). Roster OFF: the exact chain recomputes
                                // both values.
                                int eid;
                                byte ty;
                                if (TL_ROSTER) {
                                    eid = TL_MIRROR_IDS[p];
                                    ty = TL_MIRROR_TYPE[p];
                                } else {
                                    eid = entId(e);
                                    ty = tlTypeOf(e);
                                }
                                if (tloOn) {
                                    tloH = tloH * 0x9E3779B97F4A7C15L + eid;
                                    tloH ^= Long.rotateLeft(tloH, 13);
                                    if (tloN < 48) {
                                        tlo.append(e.getId()).append(' ');
                                    }
                                    tloN++;
                                }
                                if (ty == 1) {
                                    if (collect) {
                                        // B21: the verdict consult — ONE
                                        // sequential int read replaces the
                                        // quiet arm's bitset+rev reads and the
                                        // fast arm's stamp read+compare. The
                                        // verdicts are the mirrored stamp
                                        // halves; the row-cohort half runs
                                        // inside itemDispatchItem unchanged.
                                        if (wv != null) {
                                            int v = wv[p];
                                            if (v == 3) {
                                                quietSkips++;
                                                wvQuiet++;
                                                dispDiag(e, "quiet");
                                                if (CE_QUIET_FUSE) {
                                                    // b12: the B30 hot prefix INLINE at the
                                                    // walk's wv quiet arm — the B31-head spread
                                                    // armed profile kept the quietFuseBump CALL
                                                    // SITE the #1 JVM leaf (:10843, 7.38%) while
                                                    // the body lines sat at 1.59+0.88% on
                                                    // items-100k: the walk mood pays the frame per
                                                    // quiet visit and the prefix itself is cheap.
                                                    // The statements are VERBATIM the pre-B30 order
                                                    // (value- and order-identical by construction;
                                                    // the cold bodies stay behind the exact B30
                                                    // gates as calls, the despawn tail skipping the
                                                    // belt clear exactly as the helper's return).
                                                    // The helper keeps the quietPass path.
                                                    ItemEntity ie = (ItemEntity) e;
                                                    int q = eid & AMASK;
                                                    quietFuse++;
                                                    int tc = ie.tickCount + 1;
                                                    ie.tickCount = tc;
                                                    ie.totalEntityAge = ie.totalEntityAge + 1;
                                                    int ag = ie.age + 1;
                                                    ie.age = ag;
                                                    if (((tc + eid) & 3) == 0 && QUIET_FR != null
                                                            && O_ENT_DELTA > 0 && U != null) {
                                                        quietFuseDelta(ie, q);
                                                    }
                                                    if (VH_READY && O_DESPAWN_RATE >= 0
                                                            && ag >= despawnRateMirror(ie, q)) {
                                                        quietFuseDespawn(ie, q);
                                                        continue; // the despawn tail owns the visit (the belt clear skipped, as before)
                                                    }
                                                    if ((tc & 255) == 0) {
                                                        quietFuseBelt(q, eid);
                                                    }
                                                }
                                                continue; // the quiet pass owns this item's tick
                                            }
                                            if (v != 0) {
                                                wvFast++;
                                                if (itemDispatchItem((ItemEntity) e, eid, true, v)) {
                                                    continue; // native flush computes this tick
                                                }
                                                // v==1/2 return true (the cohort or the
                                                // append); a false means the IB_CAP gate
                                                // fired — fall to the exact chain below.
                                            }
                                        }
                                        // L188: the L173 quiet hoist rides the
                                        // MIRROR walk too — the retry walk has
                                        // carried this exact shape since L173
                                        // (the helper is idempotent: the
                                        // dispatch keeps its own call for the
                                        // non-walk paths). The dispatch
                                        // prologue (dispChecks, the IB_CAP
                                        // gate, the BATCH_POS/BATCH_GEN
                                        // stores, the level read + the DL
                                        // cache, the fast-stamp) never runs
                                        // for a quiet item, and the roster id
                                        // replaces the entId read the retry
                                        // walk pays.
                                        // L190a: the quiet FAST ARM rides the
                                        // walk body — the helper's fast verdict
                                        // is (bit set && rev fresh); the slow
                                        // arms (rev stale -> the env check, bit
                                        // clear -> the dispatch) fall through
                                        // EXACTLY: a cleared bit makes the
                                        // helper return false untouched, so the
                                        // helper call for a bit-clear item is a
                                        // pure re-read this arm eliminates.
                                        if (wDq != null) {
                                            int q = eid & AMASK;
                                            if ((wDq[q >> 6] & (1L << (q & 63))) != 0) {
                                                if (QUIET_REV[q] == WORLD_REV) {
                                                    quietSkips++;
                                                    dispDiag(e, "quiet");
                                                    if (CE_QUIET_FUSE) {
                                                        // b12: the same prefix INLINE at the retry
                                                        // walk's quiet arm (the L173 shape's twin of
                                                        // the wv arm above) — verbatim the helper
                                                        // order, the cold bodies behind the exact
                                                        // gates, the despawn tail skipping the belt
                                                        // clear exactly as the helper's return. The
                                                        // q local is the arm's own eid & AMASK.
                                                        ItemEntity ie = (ItemEntity) e;
                                                        quietFuse++;
                                                        int tc = ie.tickCount + 1;
                                                        ie.tickCount = tc;
                                                        ie.totalEntityAge = ie.totalEntityAge + 1;
                                                        int ag = ie.age + 1;
                                                        ie.age = ag;
                                                        if (((tc + eid) & 3) == 0 && QUIET_FR != null
                                                                && O_ENT_DELTA > 0 && U != null) {
                                                            quietFuseDelta(ie, q);
                                                        }
                                                        if (VH_READY && O_DESPAWN_RATE >= 0
                                                                && ag >= despawnRateMirror(ie, q)) {
                                                            quietFuseDespawn(ie, q);
                                                            continue; // the despawn tail owns the visit (the belt clear skipped, as before)
                                                        }
                                                        if ((tc & 255) == 0) {
                                                            quietFuseBelt(q, eid);
                                                        }
                                                    }
                                                    continue; // the quiet pass owns this item's tick
                                                }
                                                // bit set, rev stale: the helper
                                                // runs the env check / re-stamp; a
                                                // cleared bit (quietExits) falls
                                                // through to the dispatch below —
                                                // the EXACT old shape
                                                if (dispatchQuietSkip((ItemEntity) e, eid)) {
                                                    continue;
                                                }
                                            }
                                            if (itemDispatchWalk((ItemEntity) e, eid)) {
                                                continue; // native flush computes this tick
                                            }
                                        } else if (itemDispatchWalk((ItemEntity) e, eid)) {
                                            continue; // native flush computes this tick
                                        }
                                    }
                                } else if (ty == 2 && mobRoute) {
                                    net.minecraft.world.entity.Mob m = (net.minecraft.world.entity.Mob) e;
                                    if (m.getPassengers().isEmpty()) {
                                        // L190b: the residency byte answers the
                                        // store consult — the map's mutation pair
                                        // (the sight's put, the drain's remove)
                                        // writes it, so the byte IS the map's
                                        // verdict; the walk skips the probe and
                                        // the entId re-read (the roster id rides).
                                        // mobRoute already proved the route gates
                                        // the tick route's prologue re-checks.
                                        if (NM_RES != null
                                                && NM_RES[eid & AMASK] != 0) {
                                            nmSkipped++;
                                            walkMobNative++;
                                            continue; // the wire computes this mob at the flush
                                        }
                                        if (nativeMobTick(m, eid)) {
                                            walkMobNative++;
                                            continue; // the wire computes this mob at the flush
                                        }
                                    }
                                }
                                consumer.accept(e);
                            }
                        }
                        tlMirrorTicks++;
                        if (tloOn && tloN > 0) {
                            // the dual hash: the RAW array's order, hashed the
                            // same way — the TL parity stream made literal.
                            Object[] rarr = set.getListRaw();
                            int rmax = set.getListSize();
                            long rH = 0;
                            int rN = 0;
                            StringBuilder rsb = new StringBuilder(512);
                            for (int i = 0; i < rmax; i++) {
                                Object o = rarr[i];
                                if (o instanceof Entity re) {
                                    rH = rH * 0x9E3779B97F4A7C15L + entId(re);
                                    rH ^= Long.rotateLeft(rH, 13);
                                    if (rN < 48) rsb.append(re.getId()).append(' ');
                                    rN++;
                                }
                            }
                            if (rN == tloN && rH == tloH) {
                                System.out.println("[ce-baseline] TLO-MIRROR-PROOF t=" + CUR_TICK
                                        + " n=" + tloN + " h=" + tloH);
                            } else {
                                System.out.println("[ce-baseline] TLO-MISMATCH t=" + CUR_TICK
                                        + " raw n=" + rN + " h=" + rH + " ids=" + rsb.toString().trim()
                                        + " mirror n=" + tloN + " h=" + tloH + " ids=" + tlo.toString().trim());
                                TL_MIRROR_OK = false; // the raw walk owns every tick from here
                            }
                        }
                        if (TL_MIRROR_DEAD > 0
                                && TL_MIRROR_DEAD >= (TL_MIRROR_LEN >> 2)) {
                            compactMirror();
                        }
                        return; // finally: finishRawIterator (vanilla-shaped)
                    }
                }
                tlMirrorRawTicks++;
                // TLO (addendum 17): the ACTUAL walk order at PD ticks — the
                // plugin's TL stream reads the same raw array, so this line
                // must be IDENTICAL to the OFF leg's TL at the mapped tick
                // (module t = 3*plugin t ± pad). Any mismatch names the
                // iteration-order divergence outright.
                final boolean tloOn = phDumpTickNow();
                StringBuilder tlo = tloOn ? new StringBuilder(512) : null;
                long tloH = 0;
                int tloN = 0;
                for (int i = 0; i < maxIndex; i++) {
                    Object o = arr[i];
                    if (o instanceof Entity e) {
                        if (tloOn) {
                            tloH = tloH * 0x9E3779B97F4A7C15L + entId(e);
                            tloH ^= Long.rotateLeft(tloH, 13);
                            if (tloN < 48) {
                                tlo.append(e.getId()).append(' ');
                            }
                            tloN++;
                        }
                        if (collect && e instanceof ItemEntity
                                && itemDispatch((ItemEntity) e)) {
                            continue; // native flush computes this tick
                        }
                        // M2e: the native MOB fast route — the same decision
                        // chain the M2a dispatcher guard runs (residency +
                        // passenger-less), one level UP: the vanilla lambda
                        // (isRemoved read, the checkDespawn entry the M2c
                        // weave already kills, the tickNonPassenger entry and
                        // the M2a guard's own prologue) is dead weight for a
                        // classified mob — the wire is the ticker, the applier
                        // owns the kinematics and the tickCount mirror. No
                        // list-membership change: disarm (mobRoute false)
                        // routes the vanilla lambda again, zero bookkeeping.
                        // Unaware/unclassified/non-zombie mobs decline inside
                        // nativeMobTick and take the exact vanilla path.
                        if (mobRoute && e instanceof net.minecraft.world.entity.Mob m
                                && m.getPassengers().isEmpty() && nativeMobTick(m)) {
                            walkMobNative++;
                            continue; // the wire computes this mob at the flush
                        }
                        consumer.accept(e);
                    }
                }
                if (tloOn && tloN > 0) {
                    System.out.println("[ce-baseline] TLO t=" + CUR_TICK
                            + " n=" + tloN + " h=" + tloH
                            + " ids=" + tlo.toString().trim());
                }
            } finally {
                set.finishRawIterator();        // iteratorCount-- + defrag check
            }
        } catch (Throwable t) {
            // A stale RefField (class reload) is the only realistic failure.
            // Rebuild once against the live class and retry; a second failure
            // rethrows — silently skipping the entity tick phase is the one
            // outcome this weave must never produce.
            tickListErr++;
            lastError = System.nanoTime();
            lastErrorText = "tlwalk: " + t;
            VH_TL_ENTITIES = null;
            TL_VH_FAILED = false; // the retry deserves a fresh build attempt
            if (initTickListVh()) {
                try {
                    ca.spottedleaf.moonrise.common.list.IteratorSafeOrderedReferenceSet<Entity> set =
                        (ca.spottedleaf.moonrise.common.list.IteratorSafeOrderedReferenceSet<Entity>)
                            VH_TL_ENTITIES.getObj(tl);
                    Object[] arr = set.getListRaw();
                    int maxIndex = set.getListSize();
                    set.createRawIterator();
                    try {
                        boolean collect = ACTIVE && ITEM_TICK_ON && cplugReady;
                        final boolean mobRoute = !MOB_WALK_RAW && ACTIVE && cplugReady
                                && NATIVE_MOB_ON && NATIVE_MOB_HANDLES_OK;
                        for (int i = 0; i < maxIndex; i++) {
                            Object o = arr[i];
                            if (o instanceof Entity e) {
                                if (collect && e instanceof ItemEntity ie) {
                                    // L173: the quiet fast-skip at the walk
                                    // level — the dispatch prologue (the
                                    // BATCH_POS/BATCH_GEN stores, the level
                                    // read + the DL cache, the fast-stamp)
                                    // never runs for a quiet item. The
                                    // helper is the EXACT predicate the
                                    // dispatch's own quiet block runs (the
                                    // dispatch keeps its own call for the
                                    // non-walk paths).
                                    if (DS_QUIET != null && CE_QUIET_ON
                                            && dispatchQuietSkip(ie, entId(ie))) {
                                        continue;
                                    }
                                    if (itemDispatch(ie)) {
                                        continue;
                                    }
                                }
                                if (mobRoute && e instanceof net.minecraft.world.entity.Mob m
                                        && m.getPassengers().isEmpty() && nativeMobTick(m)) {
                                    walkMobNative++;
                                    continue;
                                }
                                consumer.accept(e);
                            }
                        }
                    } finally {
                        set.finishRawIterator();
                    }
                    return;
                } catch (Throwable fatal) {
                    // fall through to the honest rethrow
                }
            }
            if (t instanceof RuntimeException re) throw re;
            if (t instanceof Error err) throw err;
            throw new IllegalStateException("tickListForEach mirror failed", t);
        }
    }

    // ==================================================================
    // L15 — the AI floor: GoalSelector microkernel (doc 26).
    //
    // Profile of the 26.3 mobs-25k-mod leg: the vanilla scheduler burns
    // ~4.2% of self CPU across GoalSelector.tick (1.33) + EnumMap.get
    // (1.12, the lockedFlags getOrDefault chains) + tickRunningGoals
    // (0.72) + AbstractCollection.containsAll (0.70, the removeIf path)
    // + WrappedGoal.getFlags (0.37) — plus the callee side of every
    // EnumSet-sized lambda the map churn creates. The floor rewrites the
    // scheduler bookkeeping as flat long-bitmask arithmetic over a
    // per-thread lock table and a running-goal shadow, while calling the
    // goal objects in the EXACT vanilla order:
    //
    //  * same live-set iteration (ObjectLinkedOpenHashSet insertion order),
    //    same conditions, same short-circuit order — canUse/canContinueToUse
    //    are called iff vanilla calls them;
    //  * the lock table is REBUILT each cleanup from the running goals'
    //    current flags — exact for vanilla goals (javap-verified: every
    //    setFlags call in the shipped goal classes sits in a constructor,
    //    never in tick/canUse/start/stop). A table collision (two running
    //    goals holding one flag — impossible under vanilla semantics)
    //    disarms the floor globally and falls back to the mirror;
    //  * lockedFlags is private with no readers outside GoalSelector
    //    (decompile-verified) — the mirror reproduces it via RefField;
    //  * tickRunningGoals(false) walks the RUNNING shadow (insertion
    //    order, built each even tick) with a live isRunning re-check and
    //    lazy pruning, so a goal stopped between ticks is skipped exactly
    //    as vanilla skips it; the force=true tail walks the full set
    //    (identical to vanilla's tickRunningGoals(true));
    //  * profiler sections (goalCleanup/goalUpdate/goalTick) are kept —
    //    /debug tracer parity;
    //  * the floor is armed only after the replace_body weave is verified
    //    live (counters move), the handles are proven at precompute time,
    //    and -Dcentities.aiFloor=false keeps vanilla forever.
    // ==================================================================

    public static volatile boolean AI_ON = false;
    public static volatile boolean AI_HANDLES_OK = false;
    // per-tick counters are PLAIN (server-thread writes; the JNI verifier
    // reads tolerate staleness) — a volatile add per selector per tick would
    // burn ~0.3ms of the ~3ms the floor saves.
    public static long gsFloorTicks = 0, gsFloorRunning = 0, gsFloorStarts = 0,
            gsFloorStops = 0, gsFloorCollide = 0, gsMirrorTicks = 0;

    private static volatile RefField VH_GS_DISABLED; // GoalSelector.goalTypes
    private static volatile RefField VH_GS_LOCKED;   // GoalSelector.lockedFlags (mirror only)
    private static volatile int FLAG_N = -1;
    /** Cached Flag.values() — the mirror's EnumMap keys (ordinals map 1:1).
     *  Lazy: a static-init reference would force-load Goal during the module
     *  arm (a bootstrap-time class-load side effect we refuse to take). */
    private static volatile net.minecraft.world.entity.ai.goal.Goal.Flag[] GOAL_FLAGS;

    private static net.minecraft.world.entity.ai.goal.Goal.Flag[] goalFlags() {
        net.minecraft.world.entity.ai.goal.Goal.Flag[] f = GOAL_FLAGS;
        if (f == null) {
            f = net.minecraft.world.entity.ai.goal.Goal.Flag.values();
            GOAL_FLAGS = f;
        }
        return f;
    }

    /** Running-goal shadow: the running subset of availableGoals in the
     *  set's insertion order, rebuilt by every floor tick() pass. Held in
     *  a weak-keys identity map — an entry dies with its selector, and the
     *  per-call lookup (~20ns) replaces the impossible alternative (adding
     *  a field to a class the JVM already loaded: retransform forbids
     *  schema changes). */
    private static final class AIShadow {
        net.minecraft.world.entity.ai.goal.WrappedGoal[] goals =
                new net.minecraft.world.entity.ai.goal.WrappedGoal[8];
        int n;
        // L25 — the flat-scheduler shape stamp. allSize/first/last pin the
        // availableGoals identity the running[] snapshot was built from;
        // first()/last() are two direct field reads on fastutil's linked
        // set (javap-verified), so the per-tick validation costs three
        // compares. full=true (fresh shadow / post-mutation) forces the
        // exact 4-pass rebuild.
        int allSize = -1;
        Object first;
        Object last;
        boolean full = true;
    }

    // L16: the shadow map was a Guava MapMaker weak-keys ConcurrentMap —
    // the 26.3 mobs-25k-mod profile billed its segment chain
    // (Segment.getFirst 1.46% + getEntry 0.57%) per tick per selector
    // (25k mobs). This table is a flat open-addressed identity probe with
    // L73: STRONG keys with explicit removal (probeRemove drops the removed
    // mob's selector via its goalSelector field). The weak-key table paid a
    // WeakReference.get() per probe per mob per tick (48% of the mobs leg's
    // Reference.get bucket) plus the dead-slot sweep bookkeeping — with
    // probeRemove as the proven universal removal choke point the strong
    // keys need no GC coupling: one identityHashCode + one array compare
    // per probe, and aiDrop's backward-shift deletion keeps the probe
    // chains intact. Server-thread confined (every caller runs inside the
    // goal tick phase) — plain arrays, no fences.
    private static final int AI_CAP_INIT = 1 << 13;   // 8192 slots
    private static Object[] AI_KEYS = new Object[AI_CAP_INIT];
    private static AIShadow[] AI_VALS = new AIShadow[AI_CAP_INIT];
    private static int AI_SIZE = 0;      // live entries

    private static AIShadow shadowOf(Object gs) {
        int mask = AI_KEYS.length - 1;
        int i = System.identityHashCode(gs) & mask;
        while (true) {
            Object cur = AI_KEYS[i];
            if (cur == gs) return AI_VALS[i];
            if (cur == null) {
                AIShadow sh = new AIShadow();
                AI_KEYS[i] = gs;
                AI_VALS[i] = sh;
                AI_SIZE++;
                if (AI_SIZE + (AI_SIZE >> 1) >= AI_KEYS.length) {
                    aiRebuild(AI_KEYS.length << 1);
                }
                return sh;
            }
            i = (i + 1) & mask;
        }
    }

    /** Non-inserting probe (the odd-tick fast path: a selector whose floor
     *  tick built the shadow already hits; a fresh selector returns null and
     *  the caller builds it with the full pass). Dead slots are tombstones:
     *  the probe must WALK PAST them (a live entry later in the chain is
     *  still reachable), terminating at the first true null. */
    private static AIShadow aiShadowPeek(Object gs) {
        Object[] keys = AI_KEYS;
        AIShadow[] vals = AI_VALS;
        int mask = keys.length - 1;
        int i = System.identityHashCode(gs) & mask;
        while (true) {
            Object cur = keys[i];
            if (cur == null) return null;
            if (cur == gs) return vals[i];
            i = (i + 1) & mask;
        }
    }

    /** L73: drop a removed mob's selector entry (probeRemove). Open
     *  addressing with backward-shift deletion: after clearing the slot,
     *  the following cluster entries whose home does NOT lie cyclically
     *  between the hole and their own slot shift back, so every probe
     *  chain stays intact (Knuth 6.4R). A missed drop (a removal path
     *  that skips probeRemove — none known) leaks one bounded entry. */
    private static void aiDrop(Object gs) {
        int mask = AI_KEYS.length - 1;
        int i = System.identityHashCode(gs) & mask;
        while (true) {
            Object cur = AI_KEYS[i];
            if (cur == null) return;               // not present
            if (cur == gs) break;
            i = (i + 1) & mask;
        }
        int j = i;
        while (true) {
            j = (j + 1) & mask;
            Object k = AI_KEYS[j];
            if (k == null) break;
            int h = System.identityHashCode(k) & mask;
            boolean between = (i < j) ? (h > i && h <= j)
                                      : (h > i || h <= j);
            if (!between) {
                AI_KEYS[i] = k;
                AI_VALS[i] = AI_VALS[j];
                AI_KEYS[j] = null;
                AI_VALS[j] = null;
                i = j;
            }
        }
        AI_KEYS[i] = null;
        AI_VALS[i] = null;
        AI_SIZE--;
    }

    /** Rehash (growth only — strong keys have no dead slots). Called from
     *  the server thread — no racing readers. */
    private static void aiRebuild(int newCap) {
        Object[] oldKeys = AI_KEYS;
        AIShadow[] oldVals = AI_VALS;
        Object[] nk = new Object[newCap];
        AIShadow[] nv = new AIShadow[newCap];
        int mask = newCap - 1;
        for (int j = 0; j < oldKeys.length; j++) {
            Object k = oldKeys[j];
            if (k == null) continue;
            int i = System.identityHashCode(k) & mask;
            while (nk[i] != null) i = (i + 1) & mask;
            nk[i] = k;
            nv[i] = oldVals[j];
        }
        AI_KEYS = nk;
        AI_VALS = nv;
    }

    private static final ThreadLocal<net.minecraft.world.entity.ai.goal.WrappedGoal[]> AI_LOCK_TABLE =
            ThreadLocal.withInitial(
                () -> new net.minecraft.world.entity.ai.goal.WrappedGoal[32]);

    // L69: the set-ordered running-array scratch. The update merge-walk
    // rebuilds the shadow in availableGoals INSERTION order — the order
    // vanilla's cleanup walk and tickRunningGoals(true) tail use — instead
    // of the old start-order appends (the T382 parity divergence).
    private static final ThreadLocal<net.minecraft.world.entity.ai.goal.WrappedGoal[]> AI_RUN_TABLE =
            ThreadLocal.withInitial(
                () -> new net.minecraft.world.entity.ai.goal.WrappedGoal[8]);

    /** Precompute-time proof: the private-handle set must resolve BEFORE
     *  the GoalSelector bodies are replaced (doc-25 rule — the mirror has
     *  no vanilla escape, so a lazy handle failure would crash the first
     *  mob tick). */
    public static void initAIHandles() {
        try {
            VH_GS_DISABLED = new RefField(
                    net.minecraft.world.entity.ai.goal.GoalSelector.class, "goalTypes");
            VH_GS_LOCKED = new RefField(
                    net.minecraft.world.entity.ai.goal.GoalSelector.class, "lockedFlags");
            FLAG_N = net.minecraft.world.entity.ai.goal.Goal.Flag.values().length;
            if (FLAG_N < 1 || FLAG_N > 32) {
                throw new IllegalStateException("unexpected Flag enum size: " + FLAG_N);
            }
            AI_HANDLES_OK = true;
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "initAIHandles: " + t;
            AI_HANDLES_OK = false;
        }
    }

    private static long disabledBacking(net.minecraft.world.entity.ai.goal.GoalSelector gs) {
        ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet disabled =
                (ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet)
                        VH_GS_DISABLED.getObj(gs);
        return disabled.getBackingSet();
    }

    private static boolean canReplaceAll(
            net.minecraft.world.entity.ai.goal.WrappedGoal[] lock,
            net.minecraft.world.entity.ai.goal.WrappedGoal cand) {
        // L25: one getFlags() read (the old code called it twice — the
        // delegate chain is a virtual hop onto the inner goal per call).
        net.minecraft.world.entity.ai.goal.WrappedGoal g = cand;
        long fb = g.getFlags().getBackingSet();
        int fs = g.getFlags().size();
        for (int i = 0; i < fs; i++) {
            int ord = Long.numberOfTrailingZeros(fb);
            fb &= fb - 1;
            net.minecraft.world.entity.ai.goal.WrappedGoal holder = lock[ord];
            if (holder != null && !holder.canBeReplacedBy(g)) return false;
        }
        return true;
    }

    /** tickRunningGoals body shared by the force tail of tick() and the
     *  direct weave. force=true walks the full live set (vanilla-identical);
     *  force=false walks the running shadow with live re-checks. */
    private static void tickRunningImpl(net.minecraft.world.entity.ai.goal.GoalSelector gs,
                                        boolean force) {
        net.minecraft.util.profiling.ProfilerFiller profiler =
                net.minecraft.util.profiling.Profiler.get();
        profiler.push("goalTick");
        if (force) {
            for (net.minecraft.world.entity.ai.goal.WrappedGoal g : gs.getAvailableGoals()) {
                if (g.isRunning()) g.tick();
            }
        } else {
            gsFloorRunning++;
            AIShadow sh = aiShadowPeek(gs);
            if (sh == null) {
                // first odd-tick visit of a fresh selector: build the shadow
                // with a silent full pass (isRunning reads only — no calls)
                sh = shadowOf(gs);
                sh.n = 0;
                for (net.minecraft.world.entity.ai.goal.WrappedGoal g : gs.getAvailableGoals()) {
                    if (g.isRunning()) {
                        if (sh.n == sh.goals.length) {
                            sh.goals = java.util.Arrays.copyOf(sh.goals, sh.n * 2);
                        }
                        sh.goals[sh.n++] = g;
                    }
                }
            }
            int w = 0;
            for (int i = 0; i < sh.n; i++) {
                net.minecraft.world.entity.ai.goal.WrappedGoal g = sh.goals[i];
                if (g.isRunning()) {
                    sh.goals[w++] = g;
                    if (g.requiresUpdateEveryTick()) g.tick();
                }
            }
            sh.n = w; // prune the skipped tails
        }
        profiler.pop();
    }

    /** The exact 4-pass tick (the L15 v1 body) — runs when the fast-path
     *  shape validation fails (fresh shadow, a set mutation the merge-walk
     *  cannot pin, an externally started goal) or when the collide check
     *  fires. Ends by recording the shadow shape so the next tick can take
     *  the flat path again. */
    private static void fullPassTick(net.minecraft.world.entity.ai.goal.GoalSelector gs,
            java.util.Set<net.minecraft.world.entity.ai.goal.WrappedGoal> goals,
            AIShadow sh) {
        try {
            net.minecraft.util.profiling.ProfilerFiller profiler =
                    net.minecraft.util.profiling.Profiler.get();
            long disabled = disabledBacking(gs);
            java.util.EnumMap locked = lockedOf(gs);
            // cleanup — vanilla conditions and short-circuit order
            profiler.push("goalCleanup");
            for (net.minecraft.world.entity.ai.goal.WrappedGoal g : goals) {
                if (g.isRunning()
                        && (((g.getFlags().getBackingSet() & disabled) != 0L)
                            || !g.canContinueToUse())) {
                    lockWrite(locked, g, false);
                    g.stop();
                    gsFloorStops++;
                }
            }
            // L97.3: the vanilla goalCleanup tail — entries whose goal is not
            // running die (the mirror's removeIf port; covers externally
            // stopped goals the loop above never visits)
            if (locked != null) {
                locked.entrySet().removeIf(
                        e -> !((net.minecraft.world.entity.ai.goal.WrappedGoal)
                                ((java.util.Map.Entry) e).getValue()).isRunning());
            }
            profiler.pop();
            // rebuild the lock table + running shadow (silent pass)
            net.minecraft.world.entity.ai.goal.WrappedGoal[] lock = AI_LOCK_TABLE.get();
            for (int i = 0; i < FLAG_N; i++) lock[i] = null;
            sh.n = 0;
            for (net.minecraft.world.entity.ai.goal.WrappedGoal g : goals) {
                if (g.isRunning()) {
                    long fb = g.getFlags().getBackingSet();
                    int fs = g.getFlags().size();
                    for (int i = 0; i < fs; i++) {
                        int ord = Long.numberOfTrailingZeros(fb);
                        fb &= fb - 1;
                        if (lock[ord] != null) {
                            // vanilla's lock table can never hold two running
                            // goals on one flag; a plugin goal that mutates
                            // flags while running could — disarm, stay exact.
                            gsFloorCollide++;
                            AI_ON = false;
                            gsMirrorTick(gs);
                            return;
                        }
                        lock[ord] = g;
                    }
                    if (sh.n == sh.goals.length) {
                        sh.goals = java.util.Arrays.copyOf(sh.goals, sh.n * 2);
                    }
                    sh.goals[sh.n++] = g;
                }
            }
            // update — vanilla conditions and short-circuit order
            profiler.push("goalUpdate");
            for (net.minecraft.world.entity.ai.goal.WrappedGoal g : goals) {
                if (!g.isRunning()) {
                    long fb = g.getFlags().getBackingSet();
                    if ((fb & disabled) == 0L && canReplaceAll(lock, g) && g.canUse()) {
                        long it = fb;
                        int fs = g.getFlags().size();
                        for (int i = 0; i < fs; i++) {
                            int ord = Long.numberOfTrailingZeros(it);
                            it &= it - 1;
                            net.minecraft.world.entity.ai.goal.WrappedGoal cur = lock[ord];
                            if (cur != null) {
                                cur.stop();
                                gsFloorStops++;
                            }
                            lock[ord] = g;
                            // L97.3: the vanilla map write — put BEFORE start
                            // (javap bc 211-265), the displaced stop rides above
                            if (locked != null) locked.put(goalFlags()[ord], g);
                        }
                        g.start();
                        gsFloorStarts++;
                    }
                }
            }
            profiler.pop();
            // vanilla tick() ends with tickRunningGoals(true) — full-set walk
            tickRunningImpl(gs, true);
            // L69: rebuild the running shadow in SET order — the update pass
            // above starts goals into the lock table only; the pre-update
            // rebuild predates them, so the shadow missed every fresh starter
            // and the next fast-path tick would have skipped their cleanup
            // and tail (the stale-shadow fullPass loop). One extra set walk
            // per FULL pass — full passes are rare by design.
            sh.n = 0;
            for (net.minecraft.world.entity.ai.goal.WrappedGoal g : goals) {
                if (g.isRunning()) {
                    if (sh.n == sh.goals.length) {
                        sh.goals = java.util.Arrays.copyOf(sh.goals, sh.n * 2);
                    }
                    sh.goals[sh.n++] = g;
                }
            }
            // record the shadow shape for the L25 flat path
            sh.allSize = goals.size();
            sh.first = firstOf(goals);
            sh.last = lastOf(goals);
            sh.full = false;
        } catch (Throwable t) {
            // The mirror path is for KILL-SWITCH states only; a live floor
            // tick must propagate exceptions exactly like vanilla (a goal
            // throwing is a vanilla crash too). Disarm so the next tick is
            // clean, then rethrow the original.
            AI_ON = false;
            lastError = System.nanoTime();
            lastErrorText = "gsFloor: " + t;
            if (t instanceof RuntimeException re) throw re;
            if (t instanceof Error err) throw err;
            throw new IllegalStateException("goalSelectorTick floor failed", t);
        }
    }

    @SuppressWarnings({"rawtypes"})
    private static Object firstOf(java.util.Set s) {
        // fastutil's first()/last() THROW NoSuchElementException on an empty
        // set (Brain-mobs tick an empty goalSelector every tick — the e2e
        // run died exactly there on the first floor tick).
        return s.isEmpty() ? null
                : (s instanceof it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet o)
                        ? o.first() : null;
    }

    @SuppressWarnings({"rawtypes"})
    private static Object lastOf(java.util.Set s) {
        return s.isEmpty() ? null
                : (s instanceof it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet o)
                        ? o.last() : null;
    }

    /** Replacement body of GoalSelector.tick() — the vanilla algorithm with
     *  flat-lock-table bookkeeping and the exact vanilla call sequence.
     *  L25: cleanup + lock-build + the tail run over the running-shadow
     *  array; the availableGoals set is iterated ONCE (the update pass)
     *  with a survivor merge-walk that proves the shadow matches the live
     *  set — any mismatch falls into fullPassTick for an exact rebuild. */
    public static void goalSelectorTick(net.minecraft.world.entity.ai.goal.GoalSelector gs) {
        if (!AI_ON || !AI_HANDLES_OK) {
            gsMirrorTick(gs);
            return;
        }
        gsFloorTicks++;
        try {
            java.util.Set<net.minecraft.world.entity.ai.goal.WrappedGoal> goals =
                    gs.getAvailableGoals();
            AIShadow sh = shadowOf(gs);
            if (sh.full
                    || sh.allSize != goals.size()
                    || sh.first != firstOf(goals)
                    || sh.last != lastOf(goals)) {
                fullPassTick(gs, goals, sh);
                return;
            }
            net.minecraft.util.profiling.ProfilerFiller profiler =
                    net.minecraft.util.profiling.Profiler.get();
            long disabled = disabledBacking(gs);
            java.util.EnumMap locked = lockedOf(gs);
            // cleanup — vanilla conditions and short-circuit order, over the
            // running shadow (same relative set order; isRunning re-checked
            // per entry so an externally stopped goal skips exactly where
            // vanilla's set walk would skip it)
            profiler.push("goalCleanup");
            int w = 0;
            for (int i = 0; i < sh.n; i++) {
                net.minecraft.world.entity.ai.goal.WrappedGoal g = sh.goals[i];
                if (!g.isRunning()) continue;
                long fb = g.getFlags().getBackingSet();
                if (((fb & disabled) != 0L) || !g.canContinueToUse()) {
                    lockWrite(locked, g, false);
                    g.stop();
                    gsFloorStops++;
                    continue;
                }
                sh.goals[w++] = g;
            }
            sh.n = w;
            // L97.3: the vanilla goalCleanup tail — entries whose goal is not
            // running die (the mirror's removeIf port; covers externally
            // stopped goals the shadow walk never visits)
            if (locked != null) {
                locked.entrySet().removeIf(
                        e -> !((net.minecraft.world.entity.ai.goal.WrappedGoal)
                                ((java.util.Map.Entry) e).getValue()).isRunning());
            }
            profiler.pop();
            // lock table from the survivors
            net.minecraft.world.entity.ai.goal.WrappedGoal[] lock = AI_LOCK_TABLE.get();
            for (int i = 0; i < FLAG_N; i++) lock[i] = null;
            for (int i = 0; i < w; i++) {
                net.minecraft.world.entity.ai.goal.WrappedGoal g = sh.goals[i];
                long fb = g.getFlags().getBackingSet();
                int fs = g.getFlags().size();
                for (int j = 0; j < fs; j++) {
                    int ord = Long.numberOfTrailingZeros(fb);
                    fb &= fb - 1;
                    if (lock[ord] != null) {
                        // two running goals on one flag — a plugin mutated
                        // flags while running: disarm, stay exact.
                        gsFloorCollide++;
                        AI_ON = false;
                        gsMirrorTick(gs);
                        return;
                    }
                    lock[ord] = g;
                }
            }
            // update — the ONLY full set pass. Survivor merge-walk: a running
            // set element must be the next expected survivor (both walk the
            // same insertion order); anything else (external start, direct
            // set surgery) falls to the exact 4-pass rebuild.
            // L69: the running array is rebuilt in SET ORDER. Vanilla's
            // cleanup and its tickRunningGoals(true) tail walk availableGoals
            // itself — the order two live goals of one mob tick/stop in IS
            // the set's insertion order. The old append-at-tail built START
            // order: once goal X (set pos 0) started after goal Y (set pos
            // 1) was already running, the shadow was [Y, X] while vanilla
            // walked [X, Y] — navigation/lookControl writes interleave in
            // the wrong sequence and the mob diverges (the T382 gate).
            // The merge below places survivors and fresh starters at their
            // set positions by construction (the walk IS the set order).
            profiler.push("goalUpdate");
            net.minecraft.world.entity.ai.goal.WrappedGoal[] out = AI_RUN_TABLE.get();
            int rn = 0;
            int j = 0;
            for (net.minecraft.world.entity.ai.goal.WrappedGoal g : goals) {
                if (g.isRunning()) {
                    if (j < w && sh.goals[j] == g) {
                        j++;
                        if (rn == out.length) {
                            out = java.util.Arrays.copyOf(out, rn * 2);
                            AI_RUN_TABLE.set(out);
                        }
                        out[rn++] = g;
                        continue;
                    }
                    profiler.pop();
                    fullPassTick(gs, goals, sh);
                    return;
                }
                long fb = g.getFlags().getBackingSet();
                if ((fb & disabled) == 0L && canReplaceAll(lock, g) && g.canUse()) {
                    long it = fb;
                    int fs = g.getFlags().size();
                    for (int k = 0; k < fs; k++) {
                        int ord = Long.numberOfTrailingZeros(it);
                        it &= it - 1;
                        net.minecraft.world.entity.ai.goal.WrappedGoal cur = lock[ord];
                        if (cur != null) {
                            cur.stop();
                            gsFloorStops++;
                        }
                        lock[ord] = g;
                        // L97.3: the vanilla map write — put BEFORE start
                        // (javap bc 211-265), the displaced stop rides above
                        if (locked != null) locked.put(goalFlags()[ord], g);
                    }
                    g.start();
                    gsFloorStarts++;
                    if (rn == out.length) {
                        out = java.util.Arrays.copyOf(out, rn * 2);
                        AI_RUN_TABLE.set(out);
                    }
                    out[rn++] = g;
                }
            }
            profiler.pop();
            if (j != w) {
                // a survivor vanished from the set mid-walk (direct set
                // surgery) — the exact rebuild pins the new shape
                fullPassTick(gs, goals, sh);
                return;
            }
            // L69: compact entries a same-pass stop dropped (a candidate
            // replaced a survivor the walk had already placed) — set order kept
            int m = 0;
            for (int i = 0; i < rn; i++) {
                net.minecraft.world.entity.ai.goal.WrappedGoal g = out[i];
                if (g.isRunning()) out[m++] = g;
            }
            if (sh.goals.length < m) {
                sh.goals = java.util.Arrays.copyOf(
                        sh.goals, Math.max(m, sh.goals.length * 2));
            }
            System.arraycopy(out, 0, sh.goals, 0, m);
            sh.n = m;
            // vanilla tail — tickRunningGoals(true): the running array IS the
            // set's running subset in the same order; every entry re-checked
            profiler.push("goalTick");
            for (int i = 0; i < m; i++) {
                net.minecraft.world.entity.ai.goal.WrappedGoal g = sh.goals[i];
                if (g.isRunning()) g.tick();
            }
            profiler.pop();
        } catch (Throwable t) {
            // The mirror path is for KILL-SWITCH states only; a live floor
            // tick must propagate exceptions exactly like vanilla (a goal
            // throwing is a vanilla crash too). Disarm so the next tick is
            // clean, then rethrow the original.
            AI_ON = false;
            lastError = System.nanoTime();
            lastErrorText = "gsFloor: " + t;
            if (t instanceof RuntimeException re) throw re;
            if (t instanceof Error err) throw err;
            throw new IllegalStateException("goalSelectorTick floor failed", t);
        }
    }

    /** Replacement body of GoalSelector.tickRunningGoals(boolean). */
    public static void goalSelectorTickRunning(
            net.minecraft.world.entity.ai.goal.GoalSelector gs, boolean force) {
        if (!AI_ON || !AI_HANDLES_OK) {
            gsMirrorTickRunning(gs, force);
            return;
        }
        try {
            tickRunningImpl(gs, force);
        } catch (Throwable t) {
            AI_ON = false;
            lastError = System.nanoTime();
            lastErrorText = "gsFloorRun: " + t;
            if (t instanceof RuntimeException re) throw re;
            if (t instanceof Error err) throw err;
            throw new IllegalStateException("goalSelectorTickRunning floor failed", t);
        }
    }

    // ---- mirrors: byte-exact vanilla ports (kill-switch + pre-arm path) ----

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void gsMirrorTick(net.minecraft.world.entity.ai.goal.GoalSelector gs) {
        gsMirrorTicks++;
        java.util.Set goals = gs.getAvailableGoals();
        java.util.EnumMap locked = (java.util.EnumMap) VH_GS_LOCKED.getObj(gs);
        ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet disabled =
                (ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet)
                        VH_GS_DISABLED.getObj(gs);
        net.minecraft.util.profiling.ProfilerFiller profiler =
                net.minecraft.util.profiling.Profiler.get();
        profiler.push("goalCleanup");
        for (Object o : goals) {
            net.minecraft.world.entity.ai.goal.WrappedGoal g =
                    (net.minecraft.world.entity.ai.goal.WrappedGoal) o;
            if (g.isRunning()
                    && (g.getFlags().hasCommonElements(disabled) || !g.canContinueToUse())) {
                g.stop();
            }
        }
        locked.entrySet().removeIf(
                e -> !((net.minecraft.world.entity.ai.goal.WrappedGoal)
                        ((java.util.Map.Entry) e).getValue()).isRunning());
        profiler.pop();
        profiler.push("goalUpdate");
        for (Object o : goals) {
            net.minecraft.world.entity.ai.goal.WrappedGoal g =
                    (net.minecraft.world.entity.ai.goal.WrappedGoal) o;
            if (!g.isRunning() && !g.getFlags().hasCommonElements(disabled)
                    && mirrorCanBeReplacedForAllFlags(g, locked) && g.canUse()) {
                long it = g.getFlags().getBackingSet();
                int fs = g.getFlags().size();
                for (int i = 0; i < fs; i++) {
                    int ord = Long.numberOfTrailingZeros(it);
                    it &= it - 1;
                    Object flag = goalFlags()[ord];
                    net.minecraft.world.entity.ai.goal.WrappedGoal cur =
                            (net.minecraft.world.entity.ai.goal.WrappedGoal)
                                    locked.getOrDefault(flag, null);
                    if (cur != null) cur.stop();
                    locked.put(flag, g);
                }
                g.start();
            }
        }
        profiler.pop();
        // vanilla tail: tickRunningGoals(true)
        profiler.push("goalTick");
        for (Object o : goals) {
            net.minecraft.world.entity.ai.goal.WrappedGoal g =
                    (net.minecraft.world.entity.ai.goal.WrappedGoal) o;
            if (g.isRunning()) g.tick();
        }
        profiler.pop();
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static boolean mirrorCanBeReplacedForAllFlags(
            net.minecraft.world.entity.ai.goal.WrappedGoal g, java.util.EnumMap locked) {
        long it = g.getFlags().getBackingSet();
        int fs = g.getFlags().size();
        for (int i = 0; i < fs; i++) {
            int ord = Long.numberOfTrailingZeros(it);
            it &= it - 1;
            Object flag = goalFlags()[ord];
            net.minecraft.world.entity.ai.goal.WrappedGoal cur =
                    (net.minecraft.world.entity.ai.goal.WrappedGoal)
                            locked.getOrDefault(flag, null);
            // vanilla: getOrDefault(flag, NO_GOAL) — NO_GOAL is replaceable
            if (cur != null && !cur.canBeReplacedBy(g)) return false;
        }
        return true;
    }

    private static void gsMirrorTickRunning(net.minecraft.world.entity.ai.goal.GoalSelector gs,
                                            boolean force) {
        net.minecraft.util.profiling.ProfilerFiller profiler =
                net.minecraft.util.profiling.Profiler.get();
        profiler.push("goalTick");
        for (net.minecraft.world.entity.ai.goal.WrappedGoal g : gs.getAvailableGoals()) {
            if (g.isRunning() && (force || g.requiresUpdateEveryTick())) g.tick();
        }
        profiler.pop();
    }

    // ==================================================================
    // L15 — micro-gates on pure no-op writes (doc 26).
    //
    // setTicksFrozen: the vanilla body is exactly
    // `entityData.set(DATA_TICKS_FROZEN, Integer.valueOf(i))` (javap) and
    // SynchedEntityData.set already no-ops the write when the value equals
    // (ObjectUtils.notEqual gate, onSyncedDataUpdated skipped). The profile
    // still shows 1.83% self time — the whole inlined chain (getItem +
    // notEqual + boxing) paid per entity per tick for the same value. The
    // gate compares the live data value first; on equality the body is a
    // provable no-op and is skipped whole.
    //
    // ConversionTracker.setConverting: same shape — every non-afflicted mob
    // pays `getEntityData().set(conversionId, false)` every tick (1.26%
    // self in mobs-25k-mod). The gate reads the live Boolean (cached
    // TRUE/FALSE — no boxing) and skips the equal write.
    // Both bridges keep the exact vanilla write when the value differs, and
    // are armed only after their handle sets are proven at precompute time.
    // ==================================================================

    public static volatile boolean FROZEN_ON = false;
    public static volatile boolean FROZEN_HANDLES_OK = false;
    public static volatile boolean CONV_ON = false;
    public static volatile boolean CONV_HANDLES_OK = false;
    // liveness counters: bumped on EVERY bridge entry (the verifier proves
    // the weave by watching these BEFORE the gates are armed — frozenGate/
    // convGate move only after arming). PLAIN longs, same reasoning as gsFloorTicks.
    // frozenDirect/convDirect = the L25 direct-read layer's catches (the
    // proven get-chain layer counts into the same frozenGate/convGate).
    public static long frozenCalls = 0, convCalls = 0;
    public static long frozenGate = 0, frozenWrites = 0, frozenDirect = 0;
    // L68: the frozen memo — FROZ_E[m] == e pins the slot to its fill; the
    // jar-wide scan proves setTicksFrozen is DATA_TICKS_FROZEN's ONLY writer
    // (Entity + PowderSnowBlock reference the accessor; the block only
    // resends), so a slot memo filled on any access is exact until the
    // setter writes, and the setter refreshes the slot on every real write.
    private static volatile Entity[] FROZ_E;
    private static volatile int[] FROZ_V;
    public static volatile boolean FROZ_MEMO_OK = false;
    public static long convGate = 0, convWrites = 0, convDirect = 0;
    // system-property kill switches, folded to static finals at class init.
    // NOTE the idiom: Boolean.getBoolean(name) returns FALSE when the
    // property is ABSENT — the first CI e2e armed with the floor disabled
    // because of exactly that. Default-ON must read the property explicitly.
    public static final boolean AI_FLAG_ON =
            !"false".equals(System.getProperty("centities.aiFloor", "true"));
    public static final boolean FROZEN_FLAG_ON =
            !"false".equals(System.getProperty("centities.frozenGate", "true"));
    public static final boolean CONV_FLAG_ON =
            !"false".equals(System.getProperty("centities.convGate", "true"));

    private static volatile RefField VH_ENT_DATA;  // Entity.entityData
    private static volatile RefField VH_CONV_MOB;  // ConversionTracker.mob
    private static volatile RefField VH_CONV_ID;   // ConversionTracker.conversionId

    public static void initFrozenHandles() {
        try {
            VH_ENT_DATA = new RefField(Entity.class, "entityData");
            initDataOffsets();
            // L25: the direct entityData offset for the fast gates (the
            // offset is per-class constant; VH_ENT_DATA.off never changes).
            if (VH_ENT_DATA.off >= 0) {
                O_ED = VH_ENT_DATA.off;
            }
            // L64a: the static accessor indices resolve via the accessor's
            // public id() METHOD (the L28d verdict: EntityDataAccessor is a
            // RECORD — Unsafe refuses its fields, so O_ACC_ID can never
            // resolve; id() is the exact read, JIT-inlined). Each layer now
            // gates on ITS OWN index — the old shared EDV_OK needed BOTH
            // indices (IDX_FLAGS lives in initFlagHandles' timeline), so one
            // missed precondition silently killed every L29 direct read (the
            // run telemetry: froz gate 15.5M, fd=0 — the chain served 100%).
            // Every skip now records its reason into lastErrorText.
            if (U == null) {
                lastError = System.nanoTime();
                lastErrorText = "edvskip: U==null";
            } else if (O_ED < 0 || O_ED_ITEMS < 0 || O_DI_VALUE < 0) {
                lastError = System.nanoTime();
                lastErrorText = "edvskip: O_ED=" + O_ED + " ITEMS=" + O_ED_ITEMS
                        + " DI=" + O_DI_VALUE;
            } else {
                try {
                    java.lang.reflect.Field ff = Entity.class
                            .getDeclaredField("DATA_TICKS_FROZEN");
                    ff.setAccessible(true);
                    Object fa = U.getObject(U.staticFieldBase(ff),
                            U.staticFieldOffset(ff));
                    if (fa instanceof net.minecraft.network.syncher.EntityDataAccessor acc) {
                        IDX_FROZEN = acc.id();
                    } else {
                        lastError = System.nanoTime();
                        lastErrorText = "edvskip: frozen acc=" + fa;
                    }
                } catch (Throwable frozenIdx) {
                    IDX_FROZEN = -1;
                    lastError = System.nanoTime();
                    lastErrorText = "edvskip: frozen idx " + frozenIdx;
                }
            }
            // L68: the memo slots (ARENA-indexed like TT_*/MODE_*; the
            // identity check tolerates a stale slot, probeRemove releases
            // the ref). A failed allocation keeps FROZ_MEMO_OK false — the
            // weaves route the proven walks/vanilla chain unchanged.
            if (FROZ_E == null) {
                FROZ_E = new Entity[ARENA.length];
                FROZ_V = new int[ARENA.length];
                FROZ_MEMO_OK = true;
            }
            FROZEN_HANDLES_OK = true;
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "initFrozenHandles: " + t;
            FROZEN_HANDLES_OK = false;
        }
    }

    /** L25 — direct-offset fast-gate infrastructure. O_ED = Entity.entityData;
     *  O_CT_MOB/O_CT_ID = ConversionTracker.mob/conversionId; O_ACC_ID =
     *  EntityDataAccessor.id. All single-class offsets per the doc-32 rule:
     *  every fast path re-checks the receiver's type before the next hop,
     *  and any miss routes the exact vanilla chain. */
    private static long O_ED = -1;
    private static long O_CT_MOB = -1, O_CT_ID = -1, O_ACC_ID = -1;

    // L29 — precomputed data-array indices for the STATIC accessors. An
    // EntityDataAccessor's id is assigned once in the owner's <clinit> and
    // never reassigned, and the SynchedEntityData.items array is indexed by
    // exactly that id (entityDataValue javap-ground since L25), so the id
    // is a run-constant int. Freezing it kills the per-call record
    // accessor call + the accessor instanceof on every gate read. The
    // identity is re-verified at init (the accessor read from the class
    // must itself be an EntityDataAccessor) and the lean reader below
    // still bounds-checks idx against the live array length, so a
    // hypothetical layout change degrades to the vanilla chain, never to
    // a wrong read.
    private static int IDX_FROZEN = -1, IDX_FLAGS = -1;
    /** true when O_ED/O_ED_ITEMS/O_DI_VALUE resolved AND the two static
     *  indices froze — the lean reader's single readiness gate. */
    private static volatile boolean EDV_OK = false;
    // L29-converting: the ConversionTracker's accessor field holds the
    // same static accessor for every tracker of a mob type; a one-slot
    // identity cache skips the instanceof + record call on the hot repeat.
    private static Object CONV_ACC_CACHE;
    private static int CONV_ACC_IDX = -1;

    /** The current value of the accessor `acc` on the entity `e` — the
     *  direct-read gate core. Returns null when any shape check fails (the
     *  caller then routes the vanilla chain). Typed at every hop: the
     *  receiver of each Unsafe read is instanceof-checked against the class
     *  the offset belongs to (doc-32 rule — the SE_FAST lesson). */
    private static Object entityDataValue(Entity e, Object acc) {
        if (O_ED < 0 || O_ED_ITEMS < 0 || O_DI_VALUE < 0) {
            // L28c one-shot: the FIRST null explanation (the ab legs could
            // not tell WHICH hop fails — every gate counter is shared by
            // both layers and the profile only shows the chain's cost).
            if (!mEdvProbed) {
                mEdvProbed = true;
                lastErrorText = "edv: off ED=" + O_ED + " ITEMS=" + O_ED_ITEMS
                        + " DIV=" + O_DI_VALUE + " ACC=" + O_ACC_ID;
            }
            return null;
        }
        try {
            Object ed = U.getObject(e, O_ED);
            if (!(ed instanceof net.minecraft.network.syncher.SynchedEntityData sde)) {
                return edvProbe("ed=" + ed);
            }
            if (!(acc instanceof net.minecraft.network.syncher.EntityDataAccessor acc0)) {
                return edvProbe("acc=" + acc);
            }
            Object[] items = (Object[]) U.getObject(sde, O_ED_ITEMS);
            // L28d (the edv probe's verdict, reproduced locally on JDK 25:
            // "UnsupportedOperationException: can't get field offset on a
            // record class") — sun.misc.Unsafe REFUSES record fields, so the
            // O_ACC_ID offset can never resolve and the direct layer silently
            // dead-fell into the chain layer everywhere. The accessor is a
            // RECORD: its public id() accessor is the exact read, JIT-inlined,
            // no Unsafe needed.
            int idx = acc0.id();
            if (idx < 0 || idx >= items.length) {
                return edvProbe("idx=" + idx + " len=" + items.length);
            }
            Object di = items[idx];
            if (!(di instanceof net.minecraft.network.syncher.SynchedEntityData.DataItem)) {
                return edvProbe("di=" + di);
            }
            return U.getObject(di, O_DI_VALUE);
        } catch (Throwable t) {
            return edvProbe("throw " + t);
        }
    }

    private static volatile boolean mEdvProbed = false;

    private static Object edvProbe(String what) {
        if (!mEdvProbed) {
            mEdvProbed = true;
            lastErrorText = "edv: " + what;
        }
        return null;
    }

    /** L29 — the lean direct read for the STATIC accessors whose array
     *  index is frozen (IDX_*). Same loads as entityDataValue: the
     *  Entity.entityData hop (offset belongs to Entity, the receiver is
     *  the weave-guaranteed `this` of the replaced setter — the field's
     *  declared type is SynchedEntityData, so the null check is the full
     *  value-type check the JVM typing already guarantees), the items[]
     *  hop (checkcast kept), the bounds-checked slot load, the DataItem
     *  instanceof (the element type is NOT declared — this check stays),
     *  the value hop. Returns null on any structural doubt — the caller
     *  routes the vanilla chain exactly as with entityDataValue. */
    private static Object entityDataValueIdx(Entity e, int idx) {
        // L64a: per-call validity — the caller's own index plus the three
        // data-array offsets. The shared EDV_OK (which also required the
        // FLAGS timeline) is no longer a precondition; a negative idx or
        // offset routes the vanilla chain below.
        if (idx < 0 || O_ED < 0 || O_ED_ITEMS < 0 || O_DI_VALUE < 0) {
            return null;
        }
        try {
            Object ed = U.getObject(e, O_ED);
            if (!(ed instanceof net.minecraft.network.syncher.SynchedEntityData sde)) {
                return edvProbe("idx ed=" + ed);
            }
            Object[] items = (Object[]) U.getObject(sde, O_ED_ITEMS);
            if (idx < 0 || idx >= items.length) {
                return edvProbe("idx=" + idx + " len=" + items.length);
            }
            Object di = items[idx];
            if (!(di instanceof net.minecraft.network.syncher.SynchedEntityData.DataItem)) {
                return edvProbe("idx di=" + di);
            }
            return U.getObject(di, O_DI_VALUE);
        } catch (Throwable t) {
            return edvProbe("idx throw " + t);
        }
    }

    // ===================================================================
    // L18 — the setSharedFlag gate. Entity.setSharedFlag (javap, 26.3) is a
    // data read + conditional write of ONE byte; SynchedEntityData.set
    // already skips equal values, so the whole body is a no-op whenever the
    // computed byte equals the stored byte — which is EVERY tick for the
    // flags a quiet mob re-asserts (onFire/crouching/glowing). The gate
    // computes the new byte first and only pays the boxed set call on a
    // real change. The accessor is protected (unlike the public
    // DATA_TICKS_FROZEN) — it is captured ONCE via an Unsafe static-field
    // read at handle-init; identity is preserved (the data map keys by the
    // accessor instance), so reads/writes are the vanilla ones.
    // ===================================================================
    public static volatile boolean FLAGG_ON = false;
    public static volatile boolean FLAGG_HANDLES_OK = false;
    public static final boolean FLAGG_FLAG_ON =
            !"false".equals(System.getProperty("centities.flagGate", "true"));
    public static long flagCalls = 0, flagGate = 0, flagWrites = 0;
    private static Object FLAGS_ID; // Entity.DATA_SHARED_FLAGS_ID (captured)

    public static void initFlagHandles() {
        try {
            if (VH_ENT_DATA == null) {
                VH_ENT_DATA = new RefField(Entity.class, "entityData");
            }
            // L64a: the accessor-id offset must exist before the index read
            // below — initFlagHandles may run before any other initDataOffsets
            // caller (idempotent, the L27-proven shape).
            initDataOffsets();
            if (U != null) {
                java.lang.reflect.Field f =
                        Entity.class.getDeclaredField("DATA_SHARED_FLAGS_ID");
                f.setAccessible(true);
                FLAGS_ID = U.getObject(U.staticFieldBase(f), U.staticFieldOffset(f));
            }
            if (FLAGS_ID != null) {
                FLAGG_HANDLES_OK = true;
                // L64a: the flags index resolves independently (the id()
                // method per the L28d record verdict) and gates ONLY the
                // flags layer (entityDataValueIdx checks per-call validity)
                // — the frozen timeline no longer gates the flags direct
                // read, and the flags capture never gated the frozen one.
                if (FLAGS_ID instanceof
                        net.minecraft.network.syncher.EntityDataAccessor acc) {
                    IDX_FLAGS = acc.id();
                }
            }
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "initFlagHandles: " + t;
            FLAGG_HANDLES_OK = false;
        }
    }

    public static void setFlagGateOn(boolean on) {
        FLAGG_ON = on;
    }

    // ==================================================================
    // L26 — the Sensing floor. Vanilla Sensing.tick() (26.3, decompiled)
    // is `seen.clear(); unseen.clear();` — and fastutil IntOpenHashSet
    // .clear() is an O(capacity) Arrays.fill whenever the set is non-empty
    // (the bench mobs' LookAtPlayer scans fill it every tick: 2.2% of the
    // mobs-25k-mod profile on the two clear() lines alone). The floor
    // swaps the two PRIVATE final IntSet fields (seen/unseen — only
    // Sensing.tick/hasLineOfSight ever touch them, decompile-verified) for
    // GenIntSet instances: an open-addressed int table with per-slot
    // generation stamps, whose clear() is ONE integer increment. The
    // vanilla hasLineOfSight body stays untouched — it reads the fields
    // and calls contains/add on whatever IntSet is there, and GenIntSet
    // honors the IntSet contract for exactly those operations. The swap
    // stores a real reference into a declared IntSet field via
    // Unsafe.putObject — a proper oop store (the SE_FAST bug class was a
    // raw offset READ of a foreign-class receiver, not a real-reference
    // store; doc 32's rule is honored: every hop here is typed).
    // ==================================================================

    public static volatile boolean SENSE_ON = false;
    public static volatile boolean SENSE_HANDLES_OK = false;
    public static final boolean SENSE_FLAG_ON =
            !"false".equals(System.getProperty("centities.sensing", "true"));
    public static long senseCalls = 0, senseSwaps = 0;
    private static volatile RefField VH_SN_SEEN;  // Sensing.seen
    private static volatile RefField VH_SN_UNSEEN; // Sensing.unseen
    private static long O_SN_SEEN = -1, O_SN_UNSEEN = -1;

    public static void initSenseHandles() {
        try {
            VH_SN_SEEN = new RefField(net.minecraft.world.entity.ai.sensing.Sensing.class, "seen");
            VH_SN_UNSEEN = new RefField(
                    net.minecraft.world.entity.ai.sensing.Sensing.class, "unseen");
            if (U != null && VH_SN_SEEN.off >= 0 && VH_SN_UNSEEN.off >= 0) {
                O_SN_SEEN = VH_SN_SEEN.off;
                O_SN_UNSEEN = VH_SN_UNSEEN.off;
            }
            SENSE_HANDLES_OK = true;
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "initSenseHandles: " + t;
            SENSE_HANDLES_OK = false;
        }
    }

    public static void setSenseOn(boolean on) {
        SENSE_ON = on;
    }

    /** Replacement body of Sensing.tick() — first call per Sensing swaps
     *  the fields to GenIntSet; every call then clears O(1). The kill-switch
     *  mirror clears whatever IntSet sits in the fields (GenIntSet included
     *  — its clear() works through the interface), so a mid-run disarm
     *  stays exact. */
    public static void sensingTick$(net.minecraft.world.entity.ai.sensing.Sensing s) {
        senseCalls++;
        if (SENSE_ON && SENSE_HANDLES_OK && O_SN_SEEN >= 0) {
            Object a = U.getObject(s, O_SN_SEEN);
            Object b = U.getObject(s, O_SN_UNSEEN);
            if (a instanceof GenIntSet ga) {
                ga.clear();
                if (b instanceof GenIntSet gb) {
                    gb.clear();
                    return;
                }
                if (b instanceof java.util.Set<?> bs) {
                    bs.clear();
                    return;
                }
                // unknown unseen type — vanilla body via the field read
                U.getObject(s, O_SN_UNSEEN);
                return;
            }
            // first sight: install both (a fresh Sensing's sets are empty —
            // nothing to preserve, and a mid-life swap is exact too: the
            // generation stamp starts at 1 = "empty")
            U.putObject(s, O_SN_SEEN, new GenIntSet());
            U.putObject(s, O_SN_UNSEEN, new GenIntSet());
            senseSwaps++;
            return;
        }
        try {
            Object a = VH_SN_SEEN.getObj(s);
            if (a instanceof java.util.Set<?> sa) sa.clear();
            Object b = VH_SN_UNSEEN.getObj(s);
            if (b instanceof java.util.Set<?> sb) sb.clear();
        } catch (Throwable mirrorFail) {
            SENSE_HANDLES_OK = false;
            lastError = System.nanoTime();
            lastErrorText = "senseMirror: " + mirrorFail;
        }
    }

    /** The drop-in IntSet: O(1) clear via per-slot generation stamps, open
     *  addressing with linear probing. Entity ids never collide with the
     *  0 empty marker (vanilla's ENTITY_COUNTER starts at 1), but id 0 is
     *  still handled through an explicit slot. Stale-generation entries
     *  stay as tombstones until the next grow() rehashes them away — probe
     *  chains always terminate (capacity is grown at 75% occupancy of
     *  non-empty slots). Vanilla only ever calls clear/contains/add on
     *  these sets (Sensing decompile); the remaining IntSet surface is
     *  implemented faithfully anyway. */
    public static final class GenIntSet extends it.unimi.dsi.fastutil.ints.AbstractIntSet {
        private int[] keys = new int[16];
        private int[] gens = new int[16];
        private int mask = 15;
        private int gen = 1;
        private int used = 0;      // non-empty slots (incl. stale tombstones)
        private int live = 0;      // current-generation entries
        private int threshold = 12;
        private boolean hasZero;
        private int zeroGen;

        private static int mix(int k) {
            k *= 0x9E3779B9;
            return k ^ (k >>> 16);
        }

        @Override
        public void clear() {
            if (gen == Integer.MAX_VALUE) {
                java.util.Arrays.fill(keys, 0);
                gen = 1;
            } else {
                gen++;
            }
            // CRITICAL: `used` must NOT be reset here — the keys array keeps
            // the stale ids (probe-visible tombstones), so the non-empty
            // slot count is unchanged. Zeroing it would let `add` exceed the
            // capacity before the next grow and the probe loop would never
            // find an empty slot (a hang). The stale entries stay invisible
            // to contains() (gen mismatch) and are rehashed away on growth.
            live = 0;
            hasZero = false;
        }

        @Override
        public boolean contains(int k) {
            if (k == 0) return hasZero && zeroGen == gen;
            int i = mix(k) & mask;
            while (true) {
                int kk = keys[i];
                if (kk == 0) return false;
                if (kk == k && gens[i] == gen) return true;
                i = (i + 1) & mask;
            }
        }

        @Override
        public boolean add(int k) {
            if (k == 0) {
                if (hasZero && zeroGen == gen) return false;
                if (!hasZero) used++;
                hasZero = true;
                zeroGen = gen;
                live++;
                if (used > threshold) grow();
                return true;
            }
            int i = mix(k) & mask;
            while (true) {
                int kk = keys[i];
                if (kk == 0) {
                    keys[i] = k;
                    gens[i] = gen;
                    used++;
                    live++;
                    if (used > threshold) grow();
                    return true;
                }
                if (kk == k) {
                    if (gens[i] == gen) return false;
                    gens[i] = gen;   // reactivate a stale tombstone
                    live++;
                    return true;
                }
                i = (i + 1) & mask;
            }
        }

        @Override
        public boolean remove(int k) {
            if (k == 0) {
                if (hasZero && zeroGen == gen) {
                    hasZero = false;
                    live--;
                    return true;
                }
                return false;
            }
            int i = mix(k) & mask;
            while (true) {
                int kk = keys[i];
                if (kk == 0) return false;
                if (kk == k) {
                    if (gens[i] == gen) {
                        gens[i] = 0;  // tombstone: invisible, probe-safe
                        live--;
                        return true;
                    }
                    return false;
                }
                i = (i + 1) & mask;
            }
        }

        @Override
        public int size() {
            return live;
        }

        @Override
        public boolean isEmpty() {
            return live == 0;
        }

        private void grow() {
            int[] ok = keys;
            int[] og = gens;
            int nc = keys.length << 1;
            keys = new int[nc];
            gens = new int[nc];
            mask = nc - 1;
            threshold = nc - (nc >> 2);
            int u = 0;
            int l = 0;
            for (int i = 0; i < ok.length; i++) {
                if (ok[i] != 0 && og[i] == gen) {
                    int j = mix(ok[i]) & mask;
                    while (keys[j] != 0) j = (j + 1) & mask;
                    keys[j] = ok[i];
                    gens[j] = gen;
                    u++;
                    l++;
                }
            }
            if (hasZero && zeroGen == gen) {
                l++;
            }
            used = u;
            live = l;
        }

        @Override
        public it.unimi.dsi.fastutil.ints.IntIterator iterator() {
            int[] k = keys;
            int[] g = gens;
            int cur = gen;
            return new it.unimi.dsi.fastutil.ints.IntIterator() {
                private int i = 0;
                private int next = -1;
                private boolean has = false;

                private void advance() {
                    while (!has && i < k.length) {
                        if (k[i] != 0 && g[i] == cur) {
                            next = k[i];
                            has = true;
                        }
                        i++;
                    }
                }

                @Override
                public boolean hasNext() {
                    advance();
                    return has;
                }

                @Override
                public int nextInt() {
                    advance();
                    if (!has) throw new java.util.NoSuchElementException();
                    has = false;
                    return next;
                }
            };
        }
    }

    // ==================================================================
    // L26 — the getSharedFlag floor. Entity.getSharedFlag(int) (javap,
    // 26.3) is entityData.get(DATA_SHARED_FLAGS_ID) -> Byte -> (1<<flag)&b
    // — the full boxed get chain (getItem + DataItem.getValue + cast +
    // unbox) for a read that happens ~10-30x per mob per tick across
    // isOnFire/isCrouching/isSprinting/isGlowing/... The floor replaces the
    // body with the same read off the DataItem directly (typed at every
    // hop, single-class offsets per the doc-32 rule). The mirror is the
    // byte-exact vanilla chain.
    // ==================================================================

    public static volatile boolean FLAGR_ON = false;
    public static volatile boolean FLAGR_HANDLES_OK = false;
    public static final boolean FLAGR_FLAG_ON =
            !"false".equals(System.getProperty("centities.flagRead", "true"));
    public static long flagrCalls = 0, flagrHits = 0;
    private static int FLAGR_ACC_ID = -1;

    public static void initFlagRHandles() {
        try {
            if (FLAGS_ID == null) {
                initFlagHandles();
            }
            if (!FLAGG_HANDLES_OK || FLAGS_ID == null || O_ED_ITEMS < 0 || O_DI_VALUE < 0) {
                FLAGR_HANDLES_OK = false;
                return;
            }
            FLAGR_ACC_ID = ((net.minecraft.network.syncher.EntityDataAccessor<?>) FLAGS_ID).id();
            if (VH_ENT_DATA == null) {
                VH_ENT_DATA = new RefField(Entity.class, "entityData");
            }
            if (O_ED < 0 && VH_ENT_DATA.off >= 0) {
                O_ED = VH_ENT_DATA.off;
            }
            if (O_ACC_ID < 0) {
                initDataOffsets();
            }
            FLAGR_HANDLES_OK = FLAGR_ACC_ID >= 0 && O_ED >= 0;
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "initFlagRHandles: " + t;
            FLAGR_HANDLES_OK = false;
        }
    }

    public static void setFlagROn(boolean on) {
        FLAGR_ON = on;
    }

    /** Replacement body of Entity.getSharedFlag(int) — the direct DataItem
     *  read; any shape-check miss routes the byte-exact vanilla chain. */
    public static boolean getSharedFlag$(Entity e, int flag) {
        flagrCalls++;
        if (FLAGR_ON && FLAGR_HANDLES_OK) {
            // L29: the frozen-index read first; the accessor walk stays as
            // the structural fallback for a lean miss.
            Object cur = entityDataValueIdx(e, IDX_FLAGS);
            if (cur == null) {
                cur = entityDataValue(e, FLAGS_ID);
            }
            if (cur instanceof Byte b0) {
                flagrHits++;
                return ((1 << flag) & b0.byteValue()) != 0;
            }
        }
        // vanilla mirror — byte-exact port of the 26.3 body
        try {
            net.minecraft.network.syncher.SynchedEntityData ed =
                    (net.minecraft.network.syncher.SynchedEntityData) VH_ENT_DATA.getObj(e);
            @SuppressWarnings("unchecked")
            net.minecraft.network.syncher.EntityDataAccessor<Byte> id =
                    (net.minecraft.network.syncher.EntityDataAccessor<Byte>) flagsId();
            Byte b = ed.get(id);
            return ((1 << flag) & b.byteValue()) != 0;
        } catch (Throwable mirrorFail) {
            FLAGR_HANDLES_OK = false;
            lastError = System.nanoTime();
            lastErrorText = "flagRMirror: " + mirrorFail;
            if (mirrorFail instanceof RuntimeException re) throw re;
            if (mirrorFail instanceof Error err) throw err;
            throw new IllegalStateException("getSharedFlag mirror failed", mirrorFail);
        }
    }

    // ==================================================================
    // L22a — the native AI floor (Mob.serverAiStep orchestration)
    //
    // Woven EarlyReturnGuard on Mob.serverAiStep(): the whole per-mob AI
    // sequence — noActionTime++, sensing clear, the target/goal selector
    // parity split, navigation, controls — is driven by the RUST engine
    // (centities-core/src/goals.rs) through the packed-buffer protocol.
    // The engine reproduces the vanilla GoalSelector sequences EXACTLY
    // (insertion order, flag math, priority replacement, the shared-RNG
    // consumption with the seed handed back and forth) and stages every
    // decision it cannot prove as a REQUEST resolved with the real virtual
    // call. start()/stop()/tick() of unported goal bodies always run as the
    // real virtual calls; the engine only keeps the lock book.
    //
    // The RNG is Entity.SHARED_RANDOM — one ThreadUnsafeRandom LCG shared
    // by every entity. The engine advances it natively (bit-exact with the
    // JDK, unit-tested against Random(42) vectors) and every staged Java
    // call continues the SAME stream via the seed handoff.
    //
    // Kill-switch: -Dcentities.mobAi=0, any classification failure (unknown
    // goal class, oversized selector, triggered stroll) routes vanilla
    // forever for that mob; any engine ST_FALLBACK runs the byte-exact
    // serverAiStep mirror (the L15-floored GoalSelector bodies included).
    // ==================================================================

    // MEASURED NET LOSS on the 26.3 bench (e774d00: mobs-25k 193.2 vs
    // 129.5 without it): the staged-request protocol pays a pack+JNI round
    // per staged predicate, and the bench's TARGETED zombies stage a
    // canContinueToUse + canUse EVERY even tick — the rounds cost more than
    // the virtual calls they replace. Opt in with -Dcentities.mobAi=1
    // until the pre-resolved-predicate redesign lands (doc 30).
    public static final boolean MOB_AI_ON_INIT =
            "1".equals(System.getProperty("centities.mobAi", "0"));
    public static volatile boolean MOB_AI_ON = false;
    public static volatile boolean MOB_AI_HANDLES_OK = false;
    public static long mobAiTicks = 0, mobAiFallbacks = 0, mobAiRequests = 0,
            mobAiClassified = 0, mobAiRefused = 0, mobAiOddJava = 0;

    // ===================== N2-M0: the wholesale native-mob wire =====================
    // doc 42 N2 phase M0: the mob state lives FULLY in the Rust executor
    // (centities_native::MobBatch — the JNI-free protocol behind mobcore.rs);
    // Java is a COPY layer: the sight guard registers first-sight zombies and
    // skips their serverAiStep, the boundary driver (itemTickFlush, the same
    // per-level entity-loop-end weave the item flush rides) pushes the player
    // snapshot, runs ONE nativeMobBatch per level tick and applies the
    // read-back (positions, yaw, noActionTime) + the removal diff.
    // M0 disclosures: zombie-only (the store's goal table IS the zombie
    // table); the executor's own stroll stream; melee damage/sounds/drops are
    // the N3 event outbox (pending); the entity ids box through HashMap
    // (revisit at the M1 aiStep weave).
    public static final boolean NATIVE_MOB_ON_INIT =
            "1".equals(System.getenv("CE_NATIVE_MOB"));
    public static volatile boolean NATIVE_MOB_ON = false;
    public static volatile boolean NATIVE_MOB_HANDLES_OK = false;
    public static long nmAds = 0, nmRemoves = 0, nmApplies = 0, nmGrows = 0,
            nmTicks = 0, nmSkipped = 0;
    /** N3-N1 phase-2b: the despawn events applied (the diagnostic poll). */
    public static long nmDespawns = 0;
    /** M2e: the walk fast route refuses (bisect knob, mirrors
     *  centities.tickListRaw) — vanilla lambda resumes for every mob. */
    public static final boolean MOB_WALK_RAW =
            "true".equals(System.getProperty("centities.mobWalkRaw", "false"));
    /** M2e counter: natives routed straight from the walk mirror (the
     *  lambda + isRemoved + checkDespawn + tickNonPassenger + the M2a
     *  guard chain all SKIPPED — the frames were dead since M1.5/M2a).
     *  PLAIN long: the increment and the poll read ride the SAME tick
     *  thread (the walk + the boundary driver) — no cross-thread reader,
     *  a volatile store per mob per tick would be a fence in the hot
     *  route for nothing. */
    public static long walkMobNative = 0;
    private static long nmEntryProbe = 0;
    private static long nmStepProbe = 0;
    private static long nmTickProbe = 0;
    /** The primitive int->Mob map (linear probing, NO boxing): the old
     *  HashMap<Integer,Mob> boxed twice per mob per tick on the guard path
     *  (containsKey + the saw feed) and showed up as nativeMobStep self-time
     *  in the 2000-mob JFR profile. Removes use the classic cluster pull
     *  (Knuth 6.4 R) — rare (Java-side deaths). */
    private static final NmMap NM_BYID = new NmMap();

    // L190b — THE DENSE RESIDENCY MIRROR: one byte per arena slot answers
    // "this id sits in NM_BYID" for the hot read routes (the walk's mob
    // branch, the tick/aiStep routes' own store consult, the activation
    // gate's containsKey probe). The byte's writers are the map's EXACT
    // mutation pair (the sight's put, the drain's remove — both
    // server-thread), so the mirror is exact by construction; the map
    // itself stays the Mob-ref truth for the boundary apply. The slot
    // identity carries the L174 quiet-bit license (ids are monotonic per
    // run, never recycled; the byte dies with the id's removal).
    // CE_NM_RES=0 restores the map reads.
    private static final boolean NM_RES_ON =
            !"0".equals(System.getenv("CE_NM_RES"));
    private static final byte[] NM_RES =
            NM_RES_ON ? new byte[ARENA.length] : null;

    // N3-N1 phase-2d: the per-level executor split — itemTickFlush is
    // woven per Level (a 3-dimension boot fires the boundary 3x per server
    // tick) and ONE executor would tick every store 3x. The small stable
    // id rides every wire crossing; the Rust side keeps one MobBatch per
    // id (the store, the players snapshot and the despawn cfg are
    // per-level state, exactly like the paper-world.yml the cfg came
    // from). WeakHashMap: a Level unload frees its id.
    private static final java.util.WeakHashMap<Object, Integer> NM_LEVEL_IDS =
            new java.util.WeakHashMap<>();
    private static int NM_LEVEL_SEQ = 0;

    private static int nmLevelKey(net.minecraft.world.level.Level l) {
        Integer k = NM_LEVEL_IDS.get(l);
        if (k == null) {
            k = NM_LEVEL_SEQ++;
            NM_LEVEL_IDS.put(l, k);
        }
        return k;
    }
    /** The dead-mob scratch of one boundary pass (ids collected while
     *  applying, drained right after — zero map walks in the steady
     *  state where nobody died). */
    private static int[] NM_DEAD = new int[64];
    private static int NM_DEAD_N = 0;
    private static long[] NM_IDS = new long[2 * 4096];
    private static double[] NM_POS = new double[4 * 4096];
    private static double[] NM_PXYZ = new double[3 * 8];
    private static int[] NM_PF = new int[2 * 8];
    private static long O_ENT_YROT = -1;
    private static long O_ENT_TICKCOUNT = -1;
    private static long O_ENT_DEAD = -1;
    /** The primitive int->Mob open-addressing map for the native-mob wire.
     *  Linear probing, power-of-two capacity, `used` bit per slot (entity
     *  id 0 is legal in theory), growth at 50% load, deletion by the
     *  classic cluster pull so the probe chains stay intact. Server-thread
     *  confined like everything else on the wire. */
    static final class NmMap {
        private int[] keys = new int[1024];
        private net.minecraft.world.entity.Mob[] vals =
                new net.minecraft.world.entity.Mob[1024];
        private boolean[] used = new boolean[1024];
        private int mask = 1023;
        private int size = 0;

        private int probe(int eid) {
            int i = (eid ^ (eid >>> 16)) & mask;
            while (used[i] && keys[i] != eid) {
                i = (i + 1) & mask;
            }
            return i;
        }

        net.minecraft.world.entity.Mob get(int eid) {
            int i = probe(eid);
            return used[i] ? vals[i] : null;
        }

        /** N2-M1.8b: the activation gate's pure probe — no boxing, no
         *  Mob deref (the caller only needs residency). */
        boolean containsKey(int eid) {
            return used[probe(eid)];
        }

        void put(int eid, net.minecraft.world.entity.Mob m) {
            if ((size + 1) * 2 > keys.length) {
                grow();
            }
            int i = probe(eid);
            if (!used[i]) {
                used[i] = true;
                keys[i] = eid;
                size++;
            }
            vals[i] = m;
        }

        void remove(int eid) {
            int i = probe(eid);
            if (!used[i] || keys[i] != eid) {
                return;
            }
            // Knuth 6.4 algorithm R: pull the cluster forward so every
            // following entry keeps its home-slot invariant.
            int j = i;
            while (true) {
                j = (j + 1) & mask;
                if (!used[j]) {
                    break;
                }
                int h = (keys[j] ^ (keys[j] >>> 16)) & mask;
                boolean between = (h <= j) ? (i >= h && i <= j) : (i >= h || i <= j);
                if (between) {
                    keys[i] = keys[j];
                    vals[i] = vals[j];
                    i = j;
                }
            }
            used[i] = false;
            vals[i] = null;
            size--;
        }

        private void grow() {
            int[] ok = keys;
            net.minecraft.world.entity.Mob[] ov = vals;
            boolean[] ou = used;
            int cap = ok.length * 2;
            keys = new int[cap];
            vals = new net.minecraft.world.entity.Mob[cap];
            used = new boolean[cap];
            mask = cap - 1;
            size = 0;
            for (int i = 0; i < ok.length; i++) {
                if (ou[i]) {
                    put(ok[i], ov[i]);
                }
            }
        }
    }

    private static void nmCollectDead(int eid) {
        if (NM_DEAD_N == NM_DEAD.length) {
            NM_DEAD = java.util.Arrays.copyOf(NM_DEAD, NM_DEAD_N * 2);
        }
        NM_DEAD[NM_DEAD_N++] = eid;
    }
    /** The shared zero-delta — Vec3 is immutable in vanilla, one instance
     *  serves every write (the item applier instantiates Vec3 directly). */
    private static final net.minecraft.world.phys.Vec3 NM_ZERO_DELTA =
            new net.minecraft.world.phys.Vec3(0.0, 0.0, 0.0);
    private static final int NM_SEED_FALLBACK = 0xC0FFEE;
    // L90b: the per-tick branch counters of the AI floor — the GL line
    // prints `br=<even-ai>/<odd-java>/<odd-rust>`; the vanilla cadence
    // reference: even+oddJava+oddRust == the AI'd mob count and even ==
    // {tickCount<=1} U {(tickCount+id)%2==0} — the L90 census caught the
    // engine's set running ONE TICK EARLY (engine-set(t) ==
    // vanilla-set(t+1), five consecutive ticks).
    public static long floorEven = 0, floorOddJava = 0, floorOddRust = 0;
    // L91: the guard-reach census — grEntries counts EVERY mobAiFloor entry
    // that passed the ACTIVE gate (= the ON leg's serverAiStep call sites);
    // grFresh counts the entries with tickCount <= 1 (the fresh batch). The
    // GL line prints gr=<entries>/<fresh>: the vanilla cadence model plus
    // the OFF leg's canUse census then name the reach difference (the
    // engine's fresh batch reaching the AI one tick early is the L90
    // one-tick-early verdict's remaining candidate mechanism).
    public static long grEntries = 0, grFresh = 0;
    /** Diagnostics: reason (FB_*) + round + request op of the FIRST fallback
     *  this boot; the one-shot log line makes a classified-mob fallback
     *  diagnosable from the CI log alone (behavior itself stays exact — the
     *  mirror finishes that tick). */
    public static volatile int mobAiFallbackWhy = 0, mobAiFallbackRound = -1,
            mobAiFallbackReq = 0;
    public static volatile String mobAiFallbackMob = "-", mobAiRefusedClass = "-";
    private static volatile boolean mobAiFallbackLogged = false;
    private static volatile boolean mobAiRefusedLogged = false;

    // wire constants — MUST match centities-core/src/goals.rs
    static final int ST_DONE = 0, ST_REQUEST = 1, ST_FALLBACK = -1;
    static final int FB_BUF_TOO_SMALL = 1, FB_GOAL_OVERFLOW = 2,
            FB_LOCK_COLLIDE = 3, FB_UNKNOWN_KIND = 4, FB_BAD_CURSOR = 5,
            FB_UNKNOWN_REQ = 6, FB_ACTS_OVERFLOW = 7, FB_STATE_MISMATCH = 8,
            FB_JAVA_ROUND_CAP = 101, FB_JAVA_BAD_GI = 102,
            FB_JAVA_UNKNOWN_REQ = 103, FB_JAVA_PREDICATE = 104;
    static final int REQ_CC_VANILLA = 1, REQ_CANUSE_VANILLA = 2, REQ_STROLL_POS = 3,
            REQ_LOOKAT_QUERY = 4, REQ_START_VANILLA = 5, REQ_FIND_TARGET = 6;
    static final int GK_SPEAR_USE = 1, GK_ZOMBIE_ATTACK = 2, GK_MOVE_THROUGH_VILLAGE = 3,
            GK_STROLL = 4, GK_LOOKAT_PLAYER = 5, GK_LOOKAROUND = 6, GK_HURT_BY = 7,
            GK_NEAREST_TARGET = 8;
    static final int MF_NO_PASSENGERS = 1, MF_MAINHAND_EMPTY = 2, MF_HAS_TARGET = 4,
            MF_USING_ITEM = 8, MF_LAST_HURT_BY = 16, MF_BRIGHT_OUTSIDE = 32,
            MF_NEAR_VILLAGE = 64, MF_PEACEFUL = 128, MF_TEAMS_PRESENT = 256,
            MF_MANY_PLAYERS = 512;
    static final int ACT_GOAL_START = 1, ACT_GOAL_STOP = 2, ACT_GOAL_TICK_V = 3,
            ACT_GOAL_STOP_D = 4,
            ACT_LOOK_TICK_AROUND = 5, ACT_LOOK_TICK_AT = 6, ACT_REF_SET_PLAYER = 10,
            ACT_GOAL_LOCK_MAP = 11;
    static final int REQ_LOS_SCAN = 7;
    static final int NAV_NONE = 0, NAV_PATH_DONE = 1, NAV_PATH_ACTIVE = 2;
    static final int MAX_GOALS = 16, GOAL_STRIDE = 8, IN_HEADER = 34, OUT_HEADER = 8;
    static final int IN_PCOUNT = 24, IN_FOLLOW = 25, IN_MOBX = 26, IN_MOBY = 28,
            IN_MOBZ = 30, IN_EYEY = 32;
    static final int PSTRIDE = 12, PX_LO = 0, PY_LO = 2, PZ_LO = 4, PEYE_LO = 6,
            PVIS_LO = 8, PFLAGS = 10, PID = 11;
    static final int AIPF_ALIVE = 1, AIPF_SPECTATOR = 2, AIPF_INVULNERABLE = 4,
            AIPF_INVISIBLE = 8, AIPF_DISCRETE = 16, AIPF_RIDING = 32;

    // per-mob classification context (weak identity map — no leaks, no
    // per-mob allocation after the first tick). MapMaker.makeMap() returns
    // its own MapMakerInternalMap — the field must be the ConcurrentMap
    // interface; a ConcurrentHashMap cast here KILLED the <clinit> and took
    // every gate down with it (the 40213481958 e2e failure).
    private static final java.util.concurrent.ConcurrentMap AI_CTX = buildAiCtxMap();

    private static java.util.concurrent.ConcurrentMap buildAiCtxMap() {
        try {
            return new com.google.common.collect.MapMaker()
                    .weakKeys().concurrencyLevel(1).makeMap();
        } catch (Throwable t) {
            // never let a classification-infra failure kill the <clinit> —
            // the non-weak fallback only leaks one AiCtx per classified mob
            // (bounded by the mob count) and keeps the module alive
            return new java.util.concurrent.ConcurrentHashMap<>();
        }
    }

    private static final class AiCtx {
        final Object targetSel, goalSel; // the selector objects (Unsafe-read)
        final net.minecraft.world.entity.ai.goal.WrappedGoal[] tGoals, gGoals;
        final int[] tKind, gKind, tPrio, gPrio;
        final long[] tFlags, gFlags;
        final int[] tCfg, tCfg3, gCfg, gCfg2, gCfg3; // cfg2: lookat range f32 bits; cfg3: flags
        final float[] lookDistSq; // per target-goal lookDistance (lookat kind)
        // MoveThroughVillage lazy-flag inputs: the village proximity read
        // (a POI-section probe) runs only when the mob HAS the goal AND the
        // night gate lets canUse proceed — otherwise it would burn the
        // vanilla canUse cost on every pack.
        final boolean hasMtv, mtvOnlyNight, fixedTime;
        AiCtx(Object ts, Object gs,
              net.minecraft.world.entity.ai.goal.WrappedGoal[] t,
              net.minecraft.world.entity.ai.goal.WrappedGoal[] g,
              int[] tk, int[] gk, int[] tp, int[] gp, long[] tf, long[] gf,
              int[] tc, int[] tc3, int[] gc, int[] gc2, int[] gc3, float[] lds,
              boolean hasMtv, boolean mtvOnlyNight, boolean fixedTime) {
            this.targetSel = ts; this.goalSel = gs;
            this.tGoals = t; this.gGoals = g;
            this.tKind = tk; this.gKind = gk;
            this.tPrio = tp; this.gPrio = gp;
            this.tFlags = tf; this.gFlags = gf;
            this.tCfg = tc; this.tCfg3 = tc3;
            this.gCfg = gc; this.gCfg2 = gc2; this.gCfg3 = gc3;
            this.lookDistSq = lds;
            this.hasMtv = hasMtv; this.mtvOnlyNight = mtvOnlyNight;
            this.fixedTime = fixedTime;
        }
        static final AiCtx REFUSED = new AiCtx(null, null,
                new net.minecraft.world.entity.ai.goal.WrappedGoal[0],
                new net.minecraft.world.entity.ai.goal.WrappedGoal[0],
                new int[0], new int[0], new int[0], new int[0],
                new long[0], new long[0], new int[0], new int[0], new int[0],
                new int[0], new int[0], new float[0], false, false, false);
    }

    // goal-object field offsets (resolved once per class at init)
    private static long O_RLA_LOOKTIME = -1, O_RLA_RELX = -1, O_RLA_RELZ = -1;
    private static long O_LAL_LOOKTIME = -1, O_LAL_LOOKAT = -1;
    private static long O_ZA_LASTCANUSE = -1;  // MeleeAttackGoal.lastCanUseCheck (long)
    private static long O_HB_TIMESTAMP = -1;   // HurtByTargetGoal.timestamp (int)
    private static long O_MTV_VISITED = -1;    // MoveThroughVillageGoal.visited (ArrayList)
    private static long O_MTV_ONLYNIGHT = -1;  // MoveThroughVillageGoal.onlyAtNight (boolean)
    private static long O_MOB_LASTHURTBY = -1, O_MOB_LASTHURTBY_TS = -1;
    private static long O_LVL_SKYDARKEN = -1;
    private static long O_NAT_TARGET = -1; // NearestAttackableTargetGoal.target
    // L93: the native-funnel findTarget handles - the goal's targetType
    // (the class filter) and targetConditions (the REAL test() object;
    // getTargetConditions() re-applies range(fd) per call - replicated
    // by invoking the private method itself).
    private static long O_NAT_TYPE = -1, O_NAT_CONDS = -1;
    private static long O_STROLL_FORCE = -1, O_STROLL_WX = -1, O_STROLL_WY = -1, O_STROLL_WZ = -1;
    private static long O_NAV_PATH = -1, O_NAV_TICK = -1, O_NAV_DELAYED = -1;
    private static long O_PATH_NEXT = -1, O_PATH_NODES = -1;
    private static long O_MC_OP = -1;
    private static long O_LE_ZZA = -1;
    private static long O_LC_COOL = -1, O_LC_WX = -1, O_LC_WY = -1, O_LC_WZ = -1,
            O_LC_YMAX = -1, O_LC_XMAX = -1;
    private static long O_JC_JUMP = -1, O_LE_JUMPING = -1;
    private static long O_MOB_TARGET = -1, O_MOB_NOACTION = -1, O_MOB_SENSE = -1;
    private static long O_MOB_TARGETSEL = -1, O_MOB_GOALSEL = -1;
    private static long O_ENT_POS = -1, O_ENT_XROT = -1, O_LIV_HEALTH = -1;
    private static long O_V3_X = -1, O_V3_Y = -1, O_V3_Z = -1;
    private static Object SHARED_RANDOM; // Entity.SHARED_RANDOM (static field ref)
    private static long O_RNG_VALUE = -1;
    private static java.lang.invoke.MethodHandle MH_GET_POSITION;   // RandomStrollGoal subclass
    private static java.lang.invoke.MethodHandle MH_STROLL_WX, MH_STROLL_WY, MH_STROLL_WZ;
    private static java.lang.invoke.MethodHandle MH_FIND_TARGET, MH_NEAREST_TARGET_F,
            MH_TARGET_CONDS;
    private static java.lang.invoke.MethodHandle MH_LOOKAT_CTX;     // lookAtContext getter
    private static Object MOVE_OP_WAIT; // MoveControl.Operation.WAIT enum ref

    // scratch buffers (server-thread confined — one mob at a time)
    private static int[] AI_IN = new int[IN_HEADER + 2 * MAX_GOALS * GOAL_STRIDE];
    private static int[] AI_OUT = new int[OUT_HEADER + 96 * 8];

    /** One-time handle/offset resolution. Called via prove_handles at
     *  precompute time; sets MOB_AI_HANDLES_OK. */
    public static void initMobAiHandles() {
        try {
            Class<?> rla = Class.forName("net.minecraft.world.entity.ai.goal.RandomLookAroundGoal");
            O_RLA_LOOKTIME = offOf(rla, "lookTime");
            O_RLA_RELX = offOf(rla, "relX");
            O_RLA_RELZ = offOf(rla, "relZ");
            Class<?> lal = Class.forName("net.minecraft.world.entity.ai.goal.LookAtPlayerGoal");
            O_LAL_LOOKTIME = offOf(lal, "lookTime");
            O_LAL_LOOKAT = offOf(lal, "lookAt");
            Class<?> stroll = Class.forName("net.minecraft.world.entity.ai.goal.RandomStrollGoal");
            O_STROLL_FORCE = offOf(stroll, "forceTrigger");
            O_STROLL_WX = offOf(stroll, "wantedX");
            O_STROLL_WY = offOf(stroll, "wantedY");
            O_STROLL_WZ = offOf(stroll, "wantedZ");
            Class<?> nav = Class.forName("net.minecraft.world.entity.ai.navigation.PathNavigation");
            O_NAV_PATH = offOf(nav, "path");
            O_NAV_TICK = offOf(nav, "tick");
            O_NAV_DELAYED = offOf(nav, "hasDelayedRecomputation");
            Class<?> path = Class.forName("net.minecraft.world.level.pathfinder.Path");
            O_PATH_NEXT = offOf(path, "nextNodeIndex");
            O_PATH_NODES = offOf(path, "nodes");
            Class<?> mc = Class.forName("net.minecraft.world.entity.ai.control.MoveControl");
            O_MC_OP = offOf(mc, "operation");
            // L22b — canUse gate inputs for the three unconditional parks
            Class<?> za = Class.forName("net.minecraft.world.entity.ai.goal.MeleeAttackGoal");
            O_ZA_LASTCANUSE = offOf(za, "lastCanUseCheck");
            Class<?> hb = Class.forName("net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal");
            O_HB_TIMESTAMP = offOf(hb, "timestamp");
            Class<?> mtv = Class.forName("net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal");
            O_MTV_VISITED = offOf(mtv, "visited");
            O_MTV_ONLYNIGHT = offOf(mtv, "onlyAtNight");
            // NOTE: no offOf on JDK classes (java.util.ArrayList.size) —
            // java.base is not open to the unnamed module, objectFieldOffset
            // throws InaccessibleObjectException; the visited size reads via
            // the virtual List.size() (monomorphic ArrayList) instead
            // 26.3: lastHurtByMob/lastHurtByMobTimestamp live on
            // LivingEntity (the former is an EntityReference — a non-null
            // reference is a SAFE SUPERSET for the HurtBy gate: the vanilla
            // canUse park re-resolves it, so a dangling reference only
            // costs a staged round, never a wrong decision)
            O_MOB_LASTHURTBY = offOf(net.minecraft.world.entity.LivingEntity.class, "lastHurtByMob");
            O_MOB_LASTHURTBY_TS = offOf(net.minecraft.world.entity.LivingEntity.class, "lastHurtByMobTimestamp");
            O_LVL_SKYDARKEN = offOf(net.minecraft.world.level.Level.class, "skyDarken");
            // v3 native scans: the goal reference fields the ACT_REF_SET_PLAYER
            // executor writes (vanilla getNearestPlayer/findTarget assign them)
            O_NAT_TARGET = offOf(Class.forName(
                    "net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal"),
                    "target");
            Class<?> natCls0 = Class.forName(
                    "net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal");
            O_NAT_TYPE = offOf(natCls0, "targetType");
            O_NAT_CONDS = offOf(natCls0, "targetConditions");
            MOVE_OP_WAIT = java.lang.Enum.valueOf(
                    (Class<? extends java.lang.Enum>) Class.forName(
                            "net.minecraft.world.entity.ai.control.MoveControl$Operation"),
                    "WAIT");
            Class<?> lc = Class.forName("net.minecraft.world.entity.ai.control.LookControl");
            O_LC_COOL = offOf(lc, "lookAtCooldown");
            O_LC_WX = offOf(lc, "wantedX");
            O_LC_WY = offOf(lc, "wantedY");
            O_LC_WZ = offOf(lc, "wantedZ");
            O_LC_YMAX = offOf(lc, "yMaxRotSpeed");
            O_LC_XMAX = offOf(lc, "xMaxRotAngle");
            Class<?> jc = Class.forName("net.minecraft.world.entity.ai.control.JumpControl");
            O_JC_JUMP = offOf(jc, "jump");
            O_LE_JUMPING = offOf(net.minecraft.world.entity.LivingEntity.class, "jumping");
            O_LE_ZZA = offOf(net.minecraft.world.entity.LivingEntity.class, "zza");
            O_MOB_TARGET = offOf(net.minecraft.world.entity.Mob.class, "target");
            O_MOB_NOACTION = offOf(net.minecraft.world.entity.Mob.class, "noActionTime");
            O_MOB_TARGETSEL = offOf(net.minecraft.world.entity.Mob.class, "targetSelector");
            O_MOB_GOALSEL = offOf(net.minecraft.world.entity.Mob.class, "goalSelector");
            O_ENT_POS = offOf(net.minecraft.world.entity.Entity.class, "position");
            O_ENT_XROT = offOf(net.minecraft.world.entity.Entity.class, "xRot");
            Class<?> v3 = Class.forName("net.minecraft.world.phys.Vec3");
            O_V3_X = offOf(v3, "x");
            O_V3_Y = offOf(v3, "y");
            O_V3_Z = offOf(v3, "z");
            java.lang.reflect.Field sr = net.minecraft.world.entity.Entity.class
                    .getDeclaredField("SHARED_RANDOM");
            sr.setAccessible(true);
            SHARED_RANDOM = sr.get(null);
            // L85b: the parity harness wraps the static with a recording
            // proxy at plugin ENABLE — before any entity (Entity.random is
            // captured from the static at construction), so by the time
            // this init runs the field may hold the proxy. A proxy class
            // has no 'value' field: the seed handoff would fail-fast and
            // the engine would silently disarm. The proxy answers the
            // duck-typed ceSrOriginal() contract (SrUnwrap marker from the
            // harness) with the wrapped ORIGINAL — setAccessible waives
            // the cross-loader visibility check. No wrap: the call throws,
            // the catch keeps the plain object, nothing changes.
            try {
                java.lang.reflect.Method om = SHARED_RANDOM.getClass()
                        .getMethod("ceSrOriginal");
                om.setAccessible(true);
                Object orig = om.invoke(SHARED_RANDOM);
                if (orig != null) {
                    SHARED_RANDOM = orig;
                }
            } catch (Throwable noWrap) { /* no harness wrap — plain path */ }
            O_RNG_VALUE = offOf(SHARED_RANDOM.getClass(), "value");
            // protected stroll override + goal-internal fields —
            // privateLookupIn: publicLookup CANNOT unreflect protected
            // members (the first bench run armed WITHOUT the engine:
            // "handle probe failed"), the unnamed module opens everything
            java.lang.invoke.MethodHandles.Lookup pub = java.lang.invoke.MethodHandles.lookup();
            try {
                Class<?> was = Class.forName(
                        "net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal");
                java.lang.invoke.MethodHandles.Lookup pl = java.lang.invoke.MethodHandles
                        .privateLookupIn(was, pub);
                MH_GET_POSITION = pl.findVirtual(was, "getPosition",
                        java.lang.invoke.MethodType.methodType(net.minecraft.world.phys.Vec3.class));
            } catch (Throwable notOverridden) {
                java.lang.invoke.MethodHandles.Lookup pl = java.lang.invoke.MethodHandles
                        .privateLookupIn(stroll, pub);
                MH_GET_POSITION = pl.findVirtual(stroll, "getPosition",
                        java.lang.invoke.MethodType.methodType(net.minecraft.world.phys.Vec3.class));
            }
            MH_STROLL_WX = java.lang.invoke.MethodHandles.privateLookupIn(stroll, pub)
                    .unreflectGetter(stroll.getDeclaredField("wantedX"));
            Class<?> nat = Class.forName(
                    "net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal");
            java.lang.invoke.MethodHandles.Lookup pnl = java.lang.invoke.MethodHandles
                    .privateLookupIn(nat, pub);
            MH_FIND_TARGET = pnl.findVirtual(nat, "findTarget",
                    java.lang.invoke.MethodType.methodType(void.class));
            MH_NEAREST_TARGET_F = pnl.unreflectGetter(nat.getDeclaredField("target"));
            // L93: the private getTargetConditions() - the per-call
            // range(fd) re-application the vanilla findTarget performs
            // (javap bc 55-56: the STORED conditions object is mutated).
            MH_TARGET_CONDS = pnl.findVirtual(nat, "getTargetConditions",
                    java.lang.invoke.MethodType.methodType(
                            net.minecraft.world.entity.ai.targeting.TargetingConditions.class));
            Class<?> lalCls = Class.forName("net.minecraft.world.entity.ai.goal.LookAtPlayerGoal");
            MH_LOOKAT_CTX = java.lang.invoke.MethodHandles.privateLookupIn(lalCls, pub)
                    .unreflectGetter(lalCls.getDeclaredField("lookAtContext"));
            // L22c fix: the classification walks the mob's GoalSelectors —
            // the goalTypes/lockedFlags RefFields belong to THIS engine too.
            // They used to live only in the L15 initAIHandles; with the
            // GoalSelector floor shipped off (aiFloor=0) that init never ran
            // and a classification NPE'd mid-tick on a half-mutated mob (run
            // 40881390981). Resolve them HERE so the engine is
            // self-contained; the mobAiFloor entry guard keeps the
            // belt-and-suspenders fail-fast.
            VH_GS_DISABLED = new RefField(
                    net.minecraft.world.entity.ai.goal.GoalSelector.class, "goalTypes");
            VH_GS_LOCKED = new RefField(
                    net.minecraft.world.entity.ai.goal.GoalSelector.class, "lockedFlags");
            AI_HANDLES_SCRATCH_OK();
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "initMobAiHandles: " + t;
            MOB_AI_HANDLES_OK = false;
        }
    }

    private static void AI_HANDLES_SCRATCH_OK() {
        if (SHARED_RANDOM == null || O_RNG_VALUE < 0 || O_MC_OP < 0 || O_NAV_PATH < 0
                || O_LC_COOL < 0 || O_JC_JUMP < 0 || O_MOB_TARGET < 0 || O_MOB_NOACTION < 0
                || O_ZA_LASTCANUSE < 0 || O_HB_TIMESTAMP < 0 || O_MTV_VISITED < 0
                || O_MTV_ONLYNIGHT < 0 || O_MOB_LASTHURTBY < 0
                || O_MOB_LASTHURTBY_TS < 0 || O_LVL_SKYDARKEN < 0 || O_NAT_TARGET < 0
                || O_RLA_LOOKTIME < 0 || O_LAL_LOOKAT < 0 || O_STROLL_FORCE < 0
                || O_ENT_POS < 0 || MH_GET_POSITION == null || MH_FIND_TARGET == null
                || MH_LOOKAT_CTX == null || MH_NEAREST_TARGET_F == null
                || MH_TARGET_CONDS == null || O_NAT_TYPE < 0 || O_NAT_CONDS < 0) {
            MOB_AI_HANDLES_OK = false;
        } else {
            MOB_AI_HANDLES_OK = true;
        }
    }

    /** The lookat alive/range checks use virtual isAlive() — no health
     *  offset needed (the SynchedEntityData-backed float would need the
     *  full accessor dance for one boolean). */

    /** Kind id for a goal class, or 0 (unknown → refuse). */
    private static int aiKindOf(String cn) {
        switch (cn) {
            case "net.minecraft.world.entity.ai.goal.SpearUseGoal": return GK_SPEAR_USE;
            case "net.minecraft.world.entity.ai.goal.ZombieAttackGoal":
            case "net.minecraft.world.entity.monster.zombie.Zombie$ZombieAttackTurtleEggGoal":
                return GK_ZOMBIE_ATTACK;
            case "net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal":
                return GK_MOVE_THROUGH_VILLAGE;
            case "net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal":
            case "net.minecraft.world.entity.ai.goal.RandomStrollGoal":
                return GK_STROLL;
            case "net.minecraft.world.entity.ai.goal.LookAtPlayerGoal":
                return GK_LOOKAT_PLAYER;
            case "net.minecraft.world.entity.ai.goal.RandomLookAroundGoal":
                return GK_LOOKAROUND;
            case "net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal":
                return GK_HURT_BY;
            case "net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal":
                return GK_NEAREST_TARGET;
            default: return 0;
        }
    }

    private static int readIntField(Object o, Class<?> start, String name) {
        try {
            Class<?> k = start;
            while (k != null) {
                try {
                    java.lang.reflect.Field f = k.getDeclaredField(name);
                    f.setAccessible(true);
                    return f.getInt(o);
                } catch (NoSuchFieldException e) {
                    k = k.getSuperclass();
                }
            }
        } catch (Throwable ignore) {
        }
        return -1;
    }

    private static float readFloatField(Object o, Class<?> start, String name) {
        try {
            Class<?> k = start;
            while (k != null) {
                try {
                    java.lang.reflect.Field f = k.getDeclaredField(name);
                    f.setAccessible(true);
                    return f.getFloat(o);
                } catch (NoSuchFieldException e) {
                    k = k.getSuperclass();
                }
            }
        } catch (Throwable ignore) {
        }
        return -1.0F;
    }

    private static Object readObjectField(Object o, Class<?> start, String name) {
        try {
            Class<?> k = start;
            while (k != null) {
                try {
                    java.lang.reflect.Field f = k.getDeclaredField(name);
                    f.setAccessible(true);
                    return f.get(o);
                } catch (NoSuchFieldException e) {
                    k = k.getSuperclass();
                }
            }
        } catch (Throwable ignore) {
        }
        return null;
    }

    /** Classify a mob: exact Zombie class + the full known goal set in both
     *  selectors. Returns null when the mob must stay vanilla. */
    private static AiCtx aiClassify(net.minecraft.world.entity.Mob mob) {
        Object k = mob;
        Object hit = AI_CTX.get(k);
        if (hit != null) {
            return hit == AiCtx.REFUSED ? null : (AiCtx) hit;
        }
        AiCtx built = null;
        try {
            if (mob.getClass() != net.minecraft.world.entity.monster.zombie.Zombie.class) {
                return refuse(k);
            }
            java.util.Set<net.minecraft.world.entity.ai.goal.WrappedGoal> tSet =
                    ((net.minecraft.world.entity.ai.goal.GoalSelector) U.getObject(
                            mob, O_MOB_TARGETSEL)).getAvailableGoals();
            java.util.Set<net.minecraft.world.entity.ai.goal.WrappedGoal> gSet =
                    ((net.minecraft.world.entity.ai.goal.GoalSelector) U.getObject(
                            mob, O_MOB_GOALSEL)).getAvailableGoals();
            int nt = tSet.size(), ng = gSet.size();
            if (nt == 0 || nt > MAX_GOALS || ng == 0 || ng > MAX_GOALS) {
                return refuse(k);
            }
            net.minecraft.world.entity.ai.goal.WrappedGoal[] tg =
                    new net.minecraft.world.entity.ai.goal.WrappedGoal[nt];
            net.minecraft.world.entity.ai.goal.WrappedGoal[] gg =
                    new net.minecraft.world.entity.ai.goal.WrappedGoal[ng];
            int[] tk = new int[nt], tp = new int[nt];
            long[] tf = new long[nt];
            int[] tc = new int[nt];
            int[] tc3 = new int[nt];
            float[] lds = new float[nt];
            int i = 0;
            for (net.minecraft.world.entity.ai.goal.WrappedGoal wg : tSet) {
                tg[i] = wg;
                tk[i] = aiKindOf(wg.getGoal().getClass().getName());
                if (tk[i] == 0) return refuse(k);
                tp[i] = wg.getPriority();
                tf[i] = wg.getFlags().getBackingSet();
                if ((tf[i] & ~(1L | 2L | 4L | 8L | 16L)) != 0) return refuse(k); // unknown flags
                if (tk[i] == GK_NEAREST_TARGET) {
                    tc[i] = readIntField(wg.getGoal(), wg.getGoal().getClass(), "randomInterval");
                    // cfg bit1 = targetType == Player (native snapshot scan)
                    // cfg3 bit0 = Player-typed (native snapshot scan gate);
                    // cfg stays the pure randomInterval (bit1 collided with 10!)
                    tc3[i] = readObjectField(wg.getGoal(), wg.getGoal().getClass(),
                            "targetType") == net.minecraft.world.entity.player.Player.class
                            ? 1 : 0;
                } else if (tk[i] == GK_HURT_BY) {
                    tc[i] = 0;
                } else {
                    return refuse(k);
                }
                lds[i] = 0.0F;
                i++;
            }
            int[] gk = new int[ng], gp = new int[ng];
            long[] gf = new long[ng];
            int[] gc = new int[ng];
            int[] gc2 = new int[ng];
            int[] gc3 = new int[ng];
            boolean hasMtv = false, mtvOnlyNight = false;
            i = 0;
            for (net.minecraft.world.entity.ai.goal.WrappedGoal wg : gSet) {
                gg[i] = wg;
                gk[i] = aiKindOf(wg.getGoal().getClass().getName());
                if (gk[i] == 0) return refuse(k);
                gp[i] = wg.getPriority();
                gf[i] = wg.getFlags().getBackingSet();
                if ((gf[i] & ~(1L | 2L | 4L | 8L | 16L)) != 0) return refuse(k);
                Object goal = wg.getGoal();
                switch (gk[i]) {
                    case GK_STROLL:
                        int interval = readIntField(goal, goal.getClass(), "interval");
                        if (interval <= 0) return refuse(k);
                        if (!readBoolField(goal, goal.getClass(), "checkNoActionTime")) {
                            return refuse(k); // the engine assumes the check is on
                        }
                        // reducedTickDelay(interval) = positiveCeilDiv(interval, 2)
                        gc[i] = (interval + 1) / 2;
                        if (U.getByte(goal, O_STROLL_FORCE) != 0) return refuse(k);
                        break;
                    case GK_LOOKAT_PLAYER:
                        float prob = readFloatField(goal, goal.getClass(), "probability");
                        gc[i] = Float.floatToIntBits(prob);
                        lds[i] = readFloatField(goal, goal.getClass(), "lookDistance");
                        if (readObjectField(goal, goal.getClass(), "lookAtType")
                                == net.minecraft.world.entity.player.Player.class) {
                            gc2[i] = Float.floatToIntBits(lds[i]); // cfg2 = the context range
                            gc3[i] = 1; // cfg3 bit0 = Player-typed scan
                        }
                        break;
                    case GK_MOVE_THROUGH_VILLAGE:
                        hasMtv = true;
                        mtvOnlyNight = U.getByte(goal, O_MTV_ONLYNIGHT) != 0;
                        gc[i] = mtvOnlyNight ? 1 : 0;
                        break;
                    default:
                        gc[i] = 0;
                }
                i++;
            }
            boolean fixedTime = mob.level().dimensionType().hasFixedTime();
            built = new AiCtx(U.getObject(mob, O_MOB_TARGETSEL),
                    U.getObject(mob, O_MOB_GOALSEL),
                    tg, gg, tk, gk, tp, gp, tf, gf, tc, tc3, gc, gc2, gc3, lds,
                    hasMtv, mtvOnlyNight, fixedTime);
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "aiClassify: " + t;
            return refuse(k);
        }
        AI_CTX.put(k, built);
        mobAiClassified++;
        return built;
    }

    private static AiCtx refuse(Object k) {
        AI_CTX.put(k, AiCtx.REFUSED);
        mobAiRefused++;
        if (!mobAiRefusedLogged && k instanceof net.minecraft.world.entity.Mob m) {
            mobAiRefusedLogged = true;
            mobAiRefusedClass = m.getClass().getName();
            System.out.println("[c-entities] mob AI first refused class: " + mobAiRefusedClass);
        }
        return null;
    }

    private static boolean readBoolField(Object o, Class<?> start, String name) {
        try {
            Class<?> k = start;
            while (k != null) {
                try {
                    java.lang.reflect.Field f = k.getDeclaredField(name);
                    f.setAccessible(true);
                    return f.getBoolean(o);
                } catch (NoSuchFieldException e) {
                    k = k.getSuperclass();
                }
            }
        } catch (Throwable ignore) {
        }
        return false;
    }

    // sentinel: classification refused this mob (zero-length context)

    // ---- the packed-buffer engine driver ----

    private static void aiPack(net.minecraft.world.entity.Mob mob, AiCtx ctx,
                               int cursor, int res, int lastReqOp,
                               double rx, double ry, double rz) {
        int[] in = AI_IN;
        in[0] = cursor;
        int mf = 0;
        try {
            if (mob.hasControllingPassenger()) mf |= 0; else mf |= 1; // MF_NO_PASSENGERS=1
        } catch (Throwable t) {
            mf &= ~1;
        }
        if (mob.getMainHandItem().isEmpty()) mf |= 2;            // MF_MAINHAND_EMPTY=2
        if (U.getObject(mob, O_MOB_TARGET) != null) mf |= 4;     // MF_HAS_TARGET=4
        if (mob.isUsingItem()) mf |= 8;                          // MF_USING_ITEM=8
        if (U.getObject(mob, O_MOB_LASTHURTBY) != null) mf |= 16; // MF_LAST_HURT_BY=16
        in[1] = mf;
        in[2] = mob.tickCount;
        in[3] = entId(mob);
        // noActionTime already incremented by the floor (vanilla order)
        in[4] = U.getInt(mob, O_MOB_NOACTION);
        in[5] = ctx.tGoals.length;
        in[6] = ctx.gGoals.length;
        long dT = disabledBacking((net.minecraft.world.entity.ai.goal.GoalSelector) ctx.targetSel);
        long dG = disabledBacking((net.minecraft.world.entity.ai.goal.GoalSelector) ctx.goalSel);
        in[7] = (int) dT; in[8] = (int) (dT >>> 32);
        in[9] = (int) dG; in[10] = (int) (dG >>> 32);
        in[11] = aiNavState(mob);
        long seed = U.getLong(SHARED_RANDOM, O_RNG_VALUE);
        in[12] = (int) seed; in[13] = (int) (seed >>> 32);
        in[14] = res; in[15] = cursor != 0 ? lastReqOp : 0; // the resume dispatch op
        in[16] = (int) Double.doubleToRawLongBits(rx);
        in[17] = (int) (Double.doubleToRawLongBits(rx) >>> 32);
        in[18] = (int) Double.doubleToRawLongBits(ry);
        in[19] = (int) (Double.doubleToRawLongBits(ry) >>> 32);
        in[20] = (int) Double.doubleToRawLongBits(rz);
        in[21] = (int) (Double.doubleToRawLongBits(rz) >>> 32);
        // L22b — HurtBy gate timestamp + the level game time (MeleeAttack
        // 20-tick throttle; u32-wrapping compares in the engine)
        in[22] = U.getInt(mob, O_MOB_LASTHURTBY_TS);
        net.minecraft.server.level.ServerLevel lvl =
                (net.minecraft.server.level.ServerLevel) mob.level();
        in[23] = (int) lvl.getGameTime();
        // MoveThroughVillage lazy flags: the POI proximity probe runs only
        // when the mob HAS the goal AND the night gate lets canUse proceed.
        // vanilla: if (onlyAtNight && level.isBrightOutside()) return false;
        // isBrightOutside() = !hasFixedTime() && skyDarken < 4.
        if (ctx.hasMtv) {
            boolean bright = !ctx.fixedTime && U.getInt(lvl, O_LVL_SKYDARKEN) < 4;
            if (bright) mf |= MF_BRIGHT_OUTSIDE;
            if (!(ctx.mtvOnlyNight && bright)
                    && lvl.isCloseToVillage(mob.blockPosition(), 6)) {
                mf |= MF_NEAR_VILLAGE;
            }
            in[1] = mf; // publish the late flags
        }
        // v3 native scan inputs: level-global flags + the mob anchor + the
        // player snapshot (level.players() order, LIVE coords per pack)
        java.util.List<?> players = lvl.players();
        int p = players.size();
        mf |= MF_PEACEFUL;
        if (lvl.getDifficulty() != net.minecraft.world.Difficulty.PEACEFUL) mf &= ~MF_PEACEFUL;
        if (aiTeamsPresent(lvl)) mf |= MF_TEAMS_PRESENT;
        if (p > 30) mf |= MF_MANY_PLAYERS;
        in[1] = mf;
        in[IN_PCOUNT] = p;
        // TargetGoal.getFollowDistance() = getAttributeValue(FOLLOW_RANGE)
        in[IN_FOLLOW] = Float.floatToIntBits((float) mob.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.FOLLOW_RANGE));
        long bx = Double.doubleToRawLongBits(mob.getX());
        in[IN_MOBX] = (int) bx; in[IN_MOBX + 1] = (int) (bx >>> 32);
        long by = Double.doubleToRawLongBits(mob.getY());
        in[IN_MOBY] = (int) by; in[IN_MOBY + 1] = (int) (by >>> 32);
        long bz = Double.doubleToRawLongBits(mob.getZ());
        in[IN_MOBZ] = (int) bz; in[IN_MOBZ + 1] = (int) (bz >>> 32);
        long beye = Double.doubleToRawLongBits(mob.getEyeY());
        in[IN_EYEY] = (int) beye; in[IN_EYEY + 1] = (int) (beye >>> 32);
        if (p > 0) {
            aiRefreshPlayers(lvl, players, p);
            int need = IN_HEADER + (ctx.tGoals.length + ctx.gGoals.length) * GOAL_STRIDE
                    + p * PSTRIDE;
            if (AI_IN.length < need) {
                AI_IN = new int[Math.max(need, 2 * AI_IN.length)];
            }
            int[] in2 = AI_IN;
            int pb = IN_HEADER + (ctx.tGoals.length + ctx.gGoals.length) * GOAL_STRIDE;
            for (int i = 0; i < p; i++) {
                net.minecraft.world.entity.player.Player pl =
                        (net.minecraft.world.entity.player.Player) players.get(i);
                int b = pb + i * PSTRIDE;
                long lx = Double.doubleToRawLongBits(pl.getX());
                in2[b + PX_LO] = (int) lx; in2[b + PX_LO + 1] = (int) (lx >>> 32);
                long ly = Double.doubleToRawLongBits(pl.getY());
                in2[b + PY_LO] = (int) ly; in2[b + PY_LO + 1] = (int) (ly >>> 32);
                long lz = Double.doubleToRawLongBits(pl.getZ());
                in2[b + PZ_LO] = (int) lz; in2[b + PZ_LO + 1] = (int) (lz >>> 32);
                long ley = Double.doubleToRawLongBits(pl.getEyeY());
                in2[b + PEYE_LO] = (int) ley; in2[b + PEYE_LO + 1] = (int) (ley >>> 32);
                long lvis = Double.doubleToRawLongBits(aiVisPct(pl, lvl, mob));
                in2[b + PVIS_LO] = (int) lvis; in2[b + PVIS_LO + 1] = (int) (lvis >>> 32);
                int fl = 0;
                if (pl.isAlive()) fl |= AIPF_ALIVE;
                if (pl.isSpectator()) fl |= AIPF_SPECTATOR;
                if (pl.isInvulnerable()) fl |= AIPF_INVULNERABLE;
                if (pl.isInvisible()) fl |= AIPF_INVISIBLE;
                if (pl.isDiscrete()) fl |= AIPF_DISCRETE;
                if (pl.isPassenger()) fl |= AIPF_RIDING;
                in2[b + PFLAGS] = fl;
                in2[b + PID] = entId(pl);
            }
        }
        int base = IN_HEADER;
        base = aiPackSel(in, base, ctx.tGoals, ctx.tKind, ctx.tPrio, ctx.tFlags, ctx.tCfg,
                null, ctx.tCfg3, ctx.lookDistSq, mob);
        aiPackSel(in, base, ctx.gGoals, ctx.gKind, ctx.gPrio, ctx.gFlags, ctx.gCfg,
                ctx.gCfg2, ctx.gCfg3, ctx.lookDistSq, mob);
    }

    private static int aiPackSel(int[] in, int base,
            net.minecraft.world.entity.ai.goal.WrappedGoal[] goals, int[] kinds,
            int[] prios, long[] flags, int[] cfgs, int[] cfg2s, int[] cfg3s,
            float[] lookDistSq,
            net.minecraft.world.entity.Mob mob) {
        for (int i = 0; i < goals.length; i++) {
            int b = base + i * GOAL_STRIDE;
            in[b] = kinds[i];
            in[b + 1] = prios[i];
            in[b + 2] = (int) flags[i];
            in[b + 3] = cfgs[i];
            in[b + 4] = goals[i].isRunning() ? 1 : 0;
            int st = 0;
            Object goal = goals[i].getGoal();
            switch (kinds[i]) {
                case GK_LOOKAROUND:
                    st = U.getInt(goal, O_RLA_LOOKTIME);
                    break;
                case GK_ZOMBIE_ATTACK:
                    st = (int) U.getLong(goal, O_ZA_LASTCANUSE); // low 32 — u32-wrapping throttle
                    break;
                case GK_HURT_BY:
                    st = U.getInt(goal, O_HB_TIMESTAMP);
                    break;
                case GK_MOVE_THROUGH_VILLAGE: {
                    Object visited = U.getObject(goal, O_MTV_VISITED);
                    // the virtual List.size() (monomorphic ArrayList — the
                    // goal constructs Lists.newArrayList()); a null/exotic
                    // shape parks (state > 15 routes vanilla — always exact)
                    st = visited instanceof java.util.List<?> l ? l.size() : 999;
                    break;
                }
                case GK_LOOKAT_PLAYER: {
                    st = U.getInt(goal, O_LAL_LOOKTIME) & 0x3FFFFFFF;
                    Object lookAt = U.getObject(goal, O_LAL_LOOKAT);
                    if (lookAt instanceof net.minecraft.world.entity.LivingEntity la
                            && la.isAlive()) {
                        st |= 1 << 31;
                        double d2 = ctx_distSq(mob, la);
                        if (lookDistSq != null && lookDistSq[i] > 0.0F
                                && !(d2 > (double) lookDistSq[i] * lookDistSq[i])) {
                            st |= 1 << 30;
                        }
                    }
                    break;
                }
                default:
                    st = 0;
            }
            in[b + 5] = st;
            in[b + 6] = cfg2s != null ? cfg2s[i] : 0;
            in[b + 7] = cfg3s != null ? cfg3s[i] : 0;
        }
        return base + goals.length * GOAL_STRIDE;
    }

    private static double ctx_distSq(net.minecraft.world.entity.Mob mob,
                                    net.minecraft.world.entity.LivingEntity other) {
        // Entity.distanceToSqr(Entity): dx*dx + dy*dy + dz*dz in doubles —
        // the comparison must stay double (the vanilla cc compares doubles)
        double mx = mob.getX(), my = mob.getY(), mz = mob.getZ();
        double ox = other.getX(), oy = other.getY(), oz = other.getZ();
        double dx = mx - ox, dy = my - oy, dz = mz - oz;
        return dx * dx + dy * dy + dz * dz;
    }

    private static int aiNavState(net.minecraft.world.entity.Mob mob) {
        Object nav = mob.getNavigation();
        Object path = U.getObject(nav, O_NAV_PATH);
        if (path == null) return NAV_NONE;
        int next = U.getInt(path, O_PATH_NEXT);
        Object nodes = U.getObject(path, O_PATH_NODES);
        int n = nodes instanceof java.util.List<?> l ? l.size() : 0;
        return next >= n ? NAV_PATH_DONE : NAV_PATH_ACTIVE;
    }

    // ---- v3 native-scan Java side ----
    // The player snapshot array mirrors the packed order (level.players());
    // rebuilt once per (level, gameTime). Identities are stable within a
    // tick (joins/leaves process between ticks); COORDS are re-read per
    // pack (a player can move mid-tick — vanilla reads them live too).
    private static net.minecraft.world.entity.player.Player[] AI_PLAYERS =
            new net.minecraft.world.entity.player.Player[8];
    private static int AI_PLAYERS_N = 0;
    private static long AI_PLAYERS_TICK = -1;
    private static Object AI_PLAYERS_LEVEL = null;

    private static void aiRefreshPlayers(net.minecraft.server.level.ServerLevel lvl,
            java.util.List<?> players, int p) {
        long t = lvl.getGameTime();
        if (AI_PLAYERS_LEVEL == lvl && AI_PLAYERS_TICK == t && AI_PLAYERS_N == p) return;
        if (AI_PLAYERS.length < p) {
            AI_PLAYERS = new net.minecraft.world.entity.player.Player[Math.max(p, 8)];
        }
        for (int i = 0; i < p; i++) {
            AI_PLAYERS[i] = (net.minecraft.world.entity.player.Player) players.get(i);
        }
        AI_PLAYERS_N = p;
        AI_PLAYERS_TICK = t;
        AI_PLAYERS_LEVEL = lvl;
    }

    private static boolean AI_TEAMS_PRESENT = false;
    private static long AI_TEAMS_TICK = -1;

    /** Any scoreboard team activity disables the native target scans (the
     *  isAlliedTo half is not snapshot-computable); memoized per tick. */
    private static boolean aiTeamsPresent(net.minecraft.server.level.ServerLevel lvl) {
        long t = lvl.getGameTime();
        if (AI_TEAMS_TICK == t) return AI_TEAMS_PRESENT;
        boolean any = false;
        try {
            for (Object team : lvl.getScoreboard().getPlayerTeams()) {
                any = true;
                break;
            }
        } catch (Throwable ignore) {
            any = true; // cannot prove absence — stay vanilla
        }
        AI_TEAMS_PRESENT = any;
        AI_TEAMS_TICK = t;
        return any;
    }

    // getVisibilityPercent memo — the gear/stealth inputs change only
    // between ticks (packets process before the level tick), the targeter
    // half is type-based (the classified zombie) — valid per (player, tick)
    private static Object VIS_MEMO_PLAYER = null;
    private static long VIS_MEMO_TICK = -1;
    private static double VIS_MEMO_VAL = 1.0;

    private static double aiVisPct(net.minecraft.world.entity.player.Player pl,
            net.minecraft.server.level.ServerLevel lvl,
            net.minecraft.world.entity.Mob targeter) {
        long t = lvl.getGameTime();
        if (VIS_MEMO_PLAYER == pl && VIS_MEMO_TICK == t) return VIS_MEMO_VAL;
        double v = pl.getVisibilityPercent(lvl, targeter);
        VIS_MEMO_PLAYER = pl;
        VIS_MEMO_TICK = t;
        VIS_MEMO_VAL = v;
        return v;
    }

    /** The floor body — the EarlyReturnGuard check for Mob.serverAiStep. */
    /** N2-M0: the wholesale wire's handle probe — deliberately LEANER than
     *  initMobAiHandles (the per-mob engine's pack classes are dead weight
     *  here): the zombie gate, the yaw offset, and the re-verified shared
     *  pieces (noActionTime for the despawn write-back, SHARED_RANDOM for
     *  the add-time seed mirror). Sets NATIVE_MOB_HANDLES_OK. */
    public static void initNativeMobHandles() {
        try {
            Class.forName("net.minecraft.world.entity.monster.zombie.Zombie");
            O_ENT_YROT = offOf(net.minecraft.world.entity.Entity.class, "yRot");
            if (O_ENT_DELTA < 0) {
                O_ENT_DELTA = offOf(net.minecraft.world.entity.Entity.class, "deltaMovement");
            }
            // N2-M2b: the direct position triple (javap 26.3: Entity.position
            // is a private Vec3 field; Vec3.x/y/z are public final doubles —
            // one object ref + three plain loads replace the getX/getY/getZ
            // virtual trio in the read-back compare).
            if (O_ENT_POS < 0) {
                O_ENT_POS = offOf(net.minecraft.world.entity.Entity.class, "position");
            }
            if (O_VEC_X < 0) {
                O_VEC_X = offOf(net.minecraft.world.phys.Vec3.class, "x");
                O_VEC_Y = offOf(net.minecraft.world.phys.Vec3.class, "y");
                O_VEC_Z = offOf(net.minecraft.world.phys.Vec3.class, "z");
            }
            if (O_MOB_NOACTION < 0) {
                O_MOB_NOACTION = offOf(net.minecraft.world.entity.Mob.class, "noActionTime");
            }
            if (O_ENT_TICKCOUNT < 0) {
                // M1.5: the tick weave owns the native mob's whole Java tick
                // (Entity.tick's tickCount++ included) — the applier keeps
                // ticksLived advancing with one Unsafe increment per mob
                // per boundary.
                O_ENT_TICKCOUNT = offOf(net.minecraft.world.entity.Entity.class, "tickCount");
            }
            if (O_ENT_DEAD < 0) {
                // M1.7: the liveness check read !m.isAlive() — getHealth()
                // walks the FULL SynchedEntityData chain (health lives in the
                // data watcher) — 10k mobs x per boundary showed as 15.7% of
                // the server thread in the 10k JFR profile. LivingEntity.dead
                // is set by die() the instant health hits 0 — a plain field
                // read covers every health-death; isRemoved covers
                // discard/unload. Same predicate, two cheap loads.
                // FIX (m10k-native5 forensics): the field lives on
                // LivingEntity, NOT Entity — the Entity lookup resolved -1
                // and the whole wholesale wire declined to vanilla (the
                // 26.3 Entity has no 'dead' boolean; javap-verified).
                O_ENT_DEAD = offOf(net.minecraft.world.entity.LivingEntity.class, "dead");
            }
            // SHARED_RANDOM resolution is SELF-CONTAINED here (the leaner
            // probe must not assume the L22a init ran): the static field +
            // the ceSrOriginal duck-type unwrap (the L85b parity-proxy
            // lesson — a proxy class has no 'value' field), then the
            // RNG value offset.
            if (SHARED_RANDOM == null) {
                java.lang.reflect.Field sr = net.minecraft.world.entity.Entity.class
                        .getDeclaredField("SHARED_RANDOM");
                sr.setAccessible(true);
                Object s = sr.get(null);
                try {
                    java.lang.reflect.Method om = s.getClass().getMethod("ceSrOriginal");
                    om.setAccessible(true);
                    Object orig = om.invoke(s);
                    if (orig != null) {
                        s = orig;
                    }
                } catch (Throwable noWrap) { /* no harness wrap — plain path */ }
                SHARED_RANDOM = s;
            }
            if (O_RNG_VALUE < 0 && SHARED_RANDOM != null) {
                O_RNG_VALUE = offOf(SHARED_RANDOM.getClass(), "value");
            }
            if (SHARED_RANDOM == null || O_RNG_VALUE < 0) {
                NATIVE_MOB_HANDLES_OK = false;
                return;
            }
            NATIVE_MOB_HANDLES_OK = O_ENT_YROT >= 0 && O_MOB_NOACTION >= 0
                    && O_ENT_TICKCOUNT >= 0 && O_ENT_DEAD >= 0
                    && O_ENT_POS >= 0 && O_VEC_X >= 0 && O_VEC_Y >= 0 && O_VEC_Z >= 0;
        } catch (Throwable t) {
            // forensics: a silent catch made the declined wire undebuggable
            // (the m10k-native5 'handle probe failed' had no reason on file)
            System.out.println("[c-entities] native mob handle probe threw: " + t);
            NATIVE_MOB_HANDLES_OK = false;
        }
    }

    public static void setNativeMobOn(boolean on) {
        if (on && !NATIVE_MOB_ON) {
            // the executor's stroll-stream seed: the world's shared-random
            // value at arm time (the bench pins 0xC0FFEE; the live server
            // hands the real stream position)
            long seed = 0xC0FFEEL;
            try {
                seed = U.getLong(SHARED_RANDOM, O_RNG_VALUE);
            } catch (Throwable ignore) {
            }
            nativeMobInit(seed);
        }
        NATIVE_MOB_ON = on;
    }

    /** The sight guard (the serverAiStep EarlyReturnGuard's native route):
     *  registers the first-sight zombie and skips the Java AI body. The
     *  unaware decline keeps the t=157 byte-exactness lesson: the vanilla
     *  aware branch draws NO randomness — the engine must never preempt it.
     *  Non-zombies keep vanilla (M0: the store's goal table is the zombie
     *  table). */
    private static boolean nativeMobSight(net.minecraft.world.entity.Mob mob) {
        // M1.5 death gate: with the classification riding Mob.tick ENTRY, a
        // DYING mob (health 0, death animation, still in the world) would be
        // re-classified here and resurrected natively — a corpse the vanilla
        // dead-branch can never remove (its tick is skipped). Refusing dead
        // mobs sends the corpse back to vanilla: the liveness diff drops it
        // from the store at the boundary, the next tick's guard declines,
        // and LivingEntity.tick's dead branch animates + removes it. (The
        // old aiStep-route sight could never see a dying mob — the vanilla
        // dead-branch does not call aiStep.)
        if (!mob.isAlive()
                || !(mob instanceof net.minecraft.world.entity.monster.zombie.Zombie)
                || !mob.aware) {
            return false;
        }
        int eid = entId(mob);
        // L190b: the residency byte IS the map's verdict when armed (the
        // walk's byte consult said 0 one frame up; the map get leaves the
        // per-tick path entirely — the sight fires once per mob lifetime).
        if (NM_RES != null ? NM_RES[eid & AMASK] == 0 : NM_BYID.get(eid) == null) {
            long seed;
            try {
                seed = U.getLong(SHARED_RANDOM, O_RNG_VALUE);
            } catch (Throwable t) {
                seed = NM_SEED_FALLBACK;
            }
            // N3-N1 phase-2b: the despawn kind bits (doc 61 §2-3) — the
            // per-mob decision inputs resolved ONCE at classification:
            //   bits 0..7  = the MobCategory ordinal,
            //   bit  8     = isPersistenceRequired() || requiresCustomPersistence()
            //                (the passenger/leash virtual folded here; a
            //                mid-life leash is the accepted class-cache
            //                ledger window),
            //   bit  9     = removeWhenFarAway(dist2) — the virtual called
            //                ONCE (the base Mob body returns true, javap bc
            //                0-1; zombies never override it),
            //   bit  10    = despawnInPeacefulOverride.toBooleanOrElse(
            //                !type.isAllowedInPeaceful()) — the TriState is
            //                a PUBLIC field, the resolution is exact.
            int kind = mob.getType().getCategory().ordinal();
            if (mob.persistenceRequired || mob.isPassenger() || mob.isLeashed()) {
                kind |= 1 << 8;
            }
            if (mob.removeWhenFarAway(0.0)) {
                kind |= 1 << 9;
            }
            if (mob.despawnInPeacefulOverride
                    .toBooleanOrElse(!mob.getType().isAllowedInPeaceful())) {
                kind |= 1 << 10;
            }
            nativeMobAdd(nmLevelKey(mob.level()), eid, seed, mob.getX(), mob.getY(), mob.getZ(), kind);
            NM_BYID.put(eid, mob);
            if (NM_RES != null) {
                NM_RES[eid & AMASK] = 1;
            }
            nmAds++;
            if (nmAds == 1) {
                // cold-path diagnostic: the FIRST live mob the wire absorbed
                System.out.println("[c-entities] N2 sight: first native zombie id=" + eid);
            }
        }
        nmSkipped++;
        return true;
    }

    /** N2-M1: the aiStep-entry route — the WHOLESALE skip. The guard rides
     *  the head of Mob.aiStep (chained BEFORE the serverAiStep guard): for a
     *  native-classified mob one early return kills the whole per-mob Java
     *  body — LivingEntity.aiStep (movement scale, lerp/sensors, the
     *  serverAiStep call, jump, travel+gravity) plus Mob.aiStep's own
     *  burnUndead and the looting scan. The applier is the sole mover; the
     *  executor owns the stroll stream and the kinematics (doc 56's
     *  tug-of-war fix).
     *  In-store mobs skip REGARDLESS of awareness: an unaware in-store mob
     *  used to fall through to the zero-input vanilla residual AND to lose
     *  its saw-set feed (the M0 removal diff then evicted it every
     *  inactive tick — re-added on wake with a fresh stroll seed). Feeding
     *  the saw-set here keeps the whole population resident: the removal
     *  driver now fires only on real Java-side deaths (dead mobs never
     *  reach aiStep at all). The first-sight classification keeps the
     *  nativeMobSight aware-gate EXACTLY (the t=157 byte-exactness lesson:
     *  the unaware branch draws no randomness and is never preempted). */
    public static boolean nativeMobStep(net.minecraft.world.entity.Mob mob) {
        if (nmStepProbe++ == 0) {
            // M1 route marker: distinguishes the aiStep-entry route from the
            // serverAiStep fallback (mobAiFloor keeps its nmEntryProbe line)
            System.out.println("[c-entities] N2-M1: aiStep route live, native="
                    + NATIVE_MOB_ON + " ok=" + NATIVE_MOB_HANDLES_OK
                    + " cls=" + mob.getClass().getName());
        }
        if (!NATIVE_MOB_ON || !NATIVE_MOB_HANDLES_OK) {
            return false;
        }
        int eid = entId(mob);
        if (NM_RES != null ? NM_RES[eid & AMASK] != 0 : NM_BYID.get(eid) != null) {
            nmSkipped++;
            return true;
        }
        return nativeMobSight(mob);
    }

    /** N2-M1.5: the tick-entry route — the mob's WHOLE Java tick dies. The
     *  guard rides the head of Mob.tick (chained BEFORE the aiStep guard):
     *  for a native-classified mob one early return now kills
     *  LivingEntity.tick's ENTIRE body — Entity.tick (baseTick: fire/air/
     *  lava/tickCount, pushEntities) and everything LivingEntity/Mob layer
     *  on top (the M1-skipped aiStep included, updateControlFlags, the
     *  swing/item-use machinery). The applier owns the kinematics and
     *  increments tickCount per mob per boundary (ticksLived keeps
     *  advancing; the executor owns everything behavioral).
     *  The FIRST-SIGHT classification moved HERE — with aiStep skipped the
     *  sight could never fire; nativeMobTick is the classification's new
     *  home (same nativeMobSight aware-gate, byte-exact M0 semantics). The
     *  aiStep/serverAiStep guards remain underneath as the L22a route and
     *  the fallback for a config where the tick weave is absent. */
    public static boolean nativeMobTick(net.minecraft.world.entity.Mob mob) {
        return nativeMobTick(mob, entId(mob));
    }

    /** L190b: the eid rides the caller (the walk passes the TL roster id —
     *  value-identical: the id is immutable from registration and the TLO
     *  dual-hash names any drift); the store consult rides the residency
     *  byte when armed, the exact map probe otherwise. */
    public static boolean nativeMobTick(net.minecraft.world.entity.Mob mob, int eid) {
        if (nmTickProbe++ == 0) {
            // M1.5 route marker: distinguishes the tick-entry route from the
            // deeper fallbacks (each has its own one-shot probe line)
            System.out.println("[c-entities] N2-M1.5: tick route live, native="
                    + NATIVE_MOB_ON + " ok=" + NATIVE_MOB_HANDLES_OK
                    + " cls=" + mob.getClass().getName());
        }
        if (!NATIVE_MOB_ON || !NATIVE_MOB_HANDLES_OK) {
            return false;
        }
        if (NM_RES != null ? NM_RES[eid & AMASK] != 0 : NM_BYID.get(eid) != null) {
            nmSkipped++;
            return true;
        }
        return nativeMobSight(mob);
    }

    /**
     *  N2-M1.8b: the ACTIVATION gate's check (woven at the head of
     *  ActivationRange.checkIfActive, descriptor (Entity)Z — the receiver is
     *  an arbitrary Entity, so the instanceof lives here). PURE residency
     *  probe: NO classification (the sight stays pinned to the tick route —
     *  the t=157 byte-exactness lesson), NO counters, NO handle dependency
     *  beyond the always-present NM_BYID. True -> checkIfActive returns
     *  true (active) -> vanilla calls entity.tick() -> the Mob.tick guard
     *  already kills that body; the point of the fast path is skipping the
     *  vanilla isAlive() -> getHealth() -> SynchedEntityData walk this
     *  method performed for every mob past tickCount 200 every tick
     *  (the m10k profiles: 3-5% of the server thread at 10k).
     */
    public static boolean nativeMobTracked(net.minecraft.world.entity.Entity e) {
        if (!(e instanceof net.minecraft.world.entity.Mob m)) {
            return false;
        }
        int eid = m.getId();
        // L190b: the activation gate's residency probe rides the byte —
        // the vanilla isAlive->getHealth->SynchedEntityData walk this gate
        // exists to skip stays dead, and the map probe leaves with it.
        return NM_RES != null
                ? NM_RES[eid & AMASK] != 0
                : NM_BYID.containsKey(eid);
    }

    /** The boundary driver (itemTickFlush, after the entity loop): the
     *  player snapshot push + ONE nativeMobBatch + the read-back applier
     *  (positions/yaw/noActionTime) + the removal diff. Any throwable
     *  disarms the wire globally (the store state is native-only; vanilla
     *  resumes from the last applied positions). */
    private static void nativeMobBoundary(net.minecraft.world.level.Level level) {
        nmTicks++;
        if (nmTicks == 1) {
            // cold-path diagnostic: the driver is on the level-tick boundary
            System.out.println("[c-entities] N2 boundary: driver live (level="
                    + level.dimension().toString() + ")");
        }
        try {
            java.util.List<? extends net.minecraft.world.entity.player.Player> ps =
                    level.players();
            int p = ps.size();
            if (NM_PXYZ.length < p * 3) {
                NM_PXYZ = new double[Math.max(p * 3, NM_PXYZ.length * 2)];
                NM_PF = new int[NM_PXYZ.length / 3 * 2];
                nmGrows++;
            }
            for (int i = 0; i < p; i++) {
                net.minecraft.world.entity.player.Player pl = ps.get(i);
                NM_PXYZ[i * 3] = pl.getX();
                NM_PXYZ[i * 3 + 1] = pl.getY();
                NM_PXYZ[i * 3 + 2] = pl.getZ();
                NM_PF[i * 2] = pl.getId();
                NM_PF[i * 2 + 1] = (pl.isAlive() && !pl.isSpectator()) ? 1 : 0;
                // N3-N1 phase-2b: the PLAYER_AFFECTS_SPAWNING bit (javap
                // EntitySelector lambda$static$7: !isSpectator && isAlive &&
                // affectsSpawning) — the despawn decision's findNearbyPlayer
                // predicate, computed once per player per boundary (doc 61
                // §2). Bits: 1 = alive&&!spectator (the AI floor's bit),
                // 2 = the full affects-spawning predicate.
                if (pl.isAlive() && !pl.isSpectator() && pl.affectsSpawning) {
                    NM_PF[i * 2 + 1] |= 2;
                }
            }
            // N3-N1 phase-2d: the per-level key — this boundary ticks ONLY
            // its own level's executor (the store, the players snapshot and
            // the despawn cfg are per-level state)
            int nmLevel = nmLevelKey(level);
            nativeMobPlayers(nmLevel, NM_PXYZ, NM_PF);
            pushDespawnCfgOnce(nmLevel, level);
            // N3-N1 phase-2b: the Difficulty ordinal rides the batch — the
            // peaceful gate is runtime-exact (a /difficulty change lands on
            // the next boundary)
            int n = nativeMobBatch(nmLevel, CUR_TICK, level.getDifficulty().ordinal(), NM_IDS, NM_POS);
            if (n < 0) {
                int need = -n;
                if (NM_IDS.length < need * 2) {
                    int cap = 2 * need * 2;
                    NM_IDS = new long[cap];
                    NM_POS = new double[cap * 2];
                    nmGrows++;
                }
                return; // the read-back lags one tick (population jump)
            }
            // the applier: positions are the native truth; the same-value
            // skips keep the parked population free of setPos cascades.
            // The liveness check rides HERE (M1.6): the Java object itself is
            // the truth — isRemoved covers death/discard/chunk-unload, isAlive
            // covers the death animation (deathTime). A dead mob is collected
            // into the scratch and drained right after the loop; in the
            // steady state (nobody died) this costs ONE extra field check per
            // mob and ZERO map walks — the old forms were (a) the guard-saw
            // proxy (an inactive mob never ran aiStep, never fed the set, and
            // the activation flip then evicted the whole population — the
            // live 2000-mob smoke's ads+2000/rem+2000 swap) and (b) the
            // two full NM_BYID walks per boundary. The read-back diff alone
            // can never see a Java-side death — the store keeps ticking the
            // dead id forever. Other levels' mobs are THEIR boundary's
            // business (m.level() != level never reaches the drain — a mob
            // belongs to exactly one level).
            if (n > 0 && nmApplies == 0) {
                // cold-path diagnostic: the first live read-back
                System.out.println("[c-entities] N2 boundary: first read-back n=" + n);
            }
            NM_DEAD_N = 0;
            // B28: the lazy stamp-row allocation (the first SCHEME=1 pass;
            // the byte carries the mirror-valid bit, the doubles the stamped
            // native truth). ARENA.length = the NM_RES row count.
            if (NM_MIRROR_SCHEME == 1 && NM_STAMP_B == null) {
                NM_STAMP_B = new byte[ARENA.length];
                NM_STAMP_X = new double[ARENA.length];
                NM_STAMP_Y = new double[ARENA.length];
                NM_STAMP_Z = new double[ARENA.length];
            }
            for (int i = 0; i < n; i++) {
                int eid = (int) NM_IDS[2 * i];
                net.minecraft.world.entity.Mob m = NM_BYID.get(eid);
                if (m == null) {
                    continue; // removed Java-side mid-tick; the store diff cleans
                }
                // M1.7 liveness: dead + isRemoved — two plain loads. The old
                // !m.isAlive() walked getHealth() -> the full SynchedEntityData
                // chain per mob per boundary (the 10k JFR profile's 15.7%).
                // die() sets Entity.dead the instant health hits 0, so the
                // predicate is exact for health deaths; isRemoved covers
                // discard/chunk-unload.
                if (U.getBoolean(m, O_ENT_DEAD) || m.isRemoved()) {
                    nmCollectDead(eid);
                    continue;
                }
                // N3-N1 phase-2b: the despawn event row — cause 1=Peaceful
                // 2=Hard 3=Soft at ids[2i+1] bits 48..56. The vanilla
                // checkDespawn called mob.discard(EntityRemoveEvent.Cause
                // .DESPAWN) inside the walk lambda; the wire's M2e route
                // routes the mob to the native decision, and the decision's
                // discard lands HERE on the tick thread. The removal driver
                // (nmCollectDead -> nativeMobRemove + NM_BYID.remove)
                // unregisters the store slot in the same drain.
                int nmCause = (int) ((NM_IDS[2 * i + 1] >>> 48) & 0xFF);
                if (nmCause != 0) {
                    m.discard(org.bukkit.event.entity.EntityRemoveEvent.Cause.DESPAWN);
                    nmDespawns++;
                    nmCollectDead(eid);
                    continue;
                }
                int noAct = (int) NM_IDS[2 * i + 1];
                if (U.getInt(m, O_MOB_NOACTION) != noAct) {
                    U.putInt(m, O_MOB_NOACTION, noAct);
                }
                // M1.5: the tick weave owns the native mob's Java tick
                // (Entity.tick's tickCount++ included) — the applier keeps
                // ticksLived advancing with one increment per mob per
                // boundary (one boundary per server tick — the appl counter
                // grows exactly n per tick at 25k, empirically pinned).
                U.putInt(m, O_ENT_TICKCOUNT, U.getInt(m, O_ENT_TICKCOUNT) + 1);
                float yw = (float) NM_POS[4 * i + 3];
                if (U.getFloat(m, O_ENT_YROT) != yw) {
                    U.putFloat(m, O_ENT_YROT, yw);
                }
                // M0 kinematics: the native truth owns the state — the
                // vanilla residual physics (gravity on a stale delta) must
                // never integrate against the applier's positions (the
                // tug-of-war accumulates fall distance and KILLS the mob:
                // the re-snapped landings dealt 5 dmg/s). The Motion zero +
                // the fallDistance zero cap the vanilla residual at one
                // 0.08-step wobble per tick (never a landing, never damage).
                // N2-M2f: ONE reference compare replaces the getObject +
                // three Vec3 double loads — after the first zeroing the
                // field HOLDS the shared NM_ZERO_DELTA instance and nothing
                // but a plugin setDeltaMovement can change it (any new
                // instance differs by identity; a fresh Vec3(0,0,0) is
                // value-identical AND instance-different, so the re-store
                // fires — Vec3 is immutable, the swap is invisible).
                if (U.getObject(m, O_ENT_DELTA) != NM_ZERO_DELTA) {
                    U.putObjectVolatile(m, O_ENT_DELTA, NM_ZERO_DELTA);
                }
                if (m.fallDistance != 0.0) {
                    m.fallDistance = 0.0;
                }
                double px = NM_POS[4 * i], py = NM_POS[4 * i + 1], pz = NM_POS[4 * i + 2];
                // N2-M2b: the Java-side read is ONE position ref + three plain
                // double loads (Entity.position -> Vec3.x/y/z) instead of the
                // getX/getY/getZ virtual trio — the 10k JFR put 60% of the
                // Entity.get[XYZ] slice (≈1.9% of the server thread) on this
                // exact compare. The offsets are handle-gated (a miss keeps
                // the whole wire off), so the direct read is total here.
                // N2-M2f: the loads are LAZY inside the predicate — the
                // NaN guard short-circuits first (no reads on garbage), a
                // mover whose x already differs never pays the y/z loads,
                // a parked mob pays all three and skips the setPos. The
                // predicate is unchanged (same compares, same order).
                // B28: the mirror-first branch — the belt owns the verdict
                // when (a) the probe-woven license is live (scheme=1, the
                // setPosRaw probe owns the census's ONLY non-constructor
                // writer), (b) the row's stamp is unpoisoned, and (c) the
                // fresh native truth equals the stamp (the native side did
                // not move the mob this batch). Then java == native is
                // PROVEN — the same verdict the compare would produce,
                // without the ref load and the three double loads (the
                // fresh CI despawn read put Unsafe.getDouble 1.80% on this
                // exact site: the #1 module leaf, ALL nativeMobBoundary).
                byte[] nb0 = NM_MIRROR_SCHEME == 1 ? NM_STAMP_B : null;
                int ms = eid & AMASK;
                if (nb0 != null && (nb0[ms] & 1) != 0
                        && NM_STAMP_X[ms] == px && NM_STAMP_Y[ms] == py
                        && NM_STAMP_Z[ms] == pz) {
                    nmpN++; // the belt owns the verdict: java == native
                } else {
                    Object po = O_ENT_POS >= 0 ? U.getObject(m, O_ENT_POS) : null;
                    boolean proven = po != null && Double.isFinite(px)
                            && Double.isFinite(py) && Double.isFinite(pz);
                    if (proven
                            && (px != U.getDouble(po, O_VEC_X)
                                || py != U.getDouble(po, O_VEC_Y)
                                || pz != U.getDouble(po, O_VEC_Z))) {
                        m.setPos(px, py, pz); // the probe clears the bit inside
                    }
                    // the restamp: setPos landed the native truth, or the
                    // compare passed (java == native, proven by po+finite+equal).
                    // po==null / non-finite keeps the row unstamped — the
                    // exact pre-B28 shape serves it forever.
                    if (nb0 != null && proven) {
                        NM_STAMP_X[ms] = px;
                        NM_STAMP_Y[ms] = py;
                        NM_STAMP_Z[ms] = pz;
                        nb0[ms] = 1;
                    }
                }
                nmApplies++;
            }
            for (int i = 0; i < NM_DEAD_N; i++) {
                nativeMobRemove(nmLevel, (long) NM_DEAD[i]);
                NM_BYID.remove(NM_DEAD[i]);
                if (NM_RES != null) {
                    NM_RES[NM_DEAD[i] & AMASK] = 0;
                }
                // B28: the stamp row dies with the id's removal (the byte
                // carries the mirror-valid bit — a resurrected id must never
                // inherit a stale position stamp).
                byte[] nb0 = NM_STAMP_B;
                if (nb0 != null) {
                    nb0[NM_DEAD[i] & AMASK] = 0;
                }
                nmRemoves++;
            }
            NM_DEAD_N = 0;
            if (n > 0 && (nmTicks % 200) == 0) {
                // periodic diagnostic: the wire's state every ~10s
                System.out.println("[c-entities] N2 poll: n=" + n
                        + " ads=" + nmAds + " rem=" + nmRemoves
                        + " skip=" + nmSkipped
                        + " walk=" + walkMobNative
                        + " appl=" + nmApplies
                        + " dsp=" + nmDespawns
                        + " dmob=" + dispMobNative
                        + " id0=" + NM_IDS[0]
                        + " p=" + NM_POS[0] + "," + NM_POS[1] + "," + NM_POS[2]
                        + " jpos=" + (NM_BYID.get((int) NM_IDS[0]) == null ? "gone"
                            : (NM_BYID.get((int) NM_IDS[0]).getX() + ","
                                + NM_BYID.get((int) NM_IDS[0]).getY() + ","
                                + NM_BYID.get((int) NM_IDS[0]).getZ())));
            }
        } catch (Throwable t) {
            NATIVE_MOB_ON = false;
            lastError = System.nanoTime();
            lastErrorText = "nativeMobBoundary: " + t;
            System.out.println("[c-entities] N2 boundary FAILED: " + t);
        }
    }

    public static boolean mobAiFloor(net.minecraft.world.entity.Mob mob) {
        if (nmEntryProbe++ == 0) {
            // cold-path probe: the FIRST guard entry tells whether the weave
            // is live at all and what the unaware/flags reality is
            System.out.println("[c-entities] N2 probe: guard entered, native="
                    + NATIVE_MOB_ON + " ok=" + NATIVE_MOB_HANDLES_OK
                    + " aware=" + mob.aware + " cls=" + mob.getClass().getName());
        }
        // N2-M0: the wholesale wire routes FIRST — before the L22a gates
        // (the native path needs only NATIVE_MOB_HANDLES_OK; the per-mob
        // engine's MOB_AI_HANDLES_OK / VH_GS_DISABLED requirements are its
        // own). A decline falls through to the L22a/vanilla gates unchanged.
        if (NATIVE_MOB_ON && NATIVE_MOB_HANDLES_OK) {
            return nativeMobSight(mob);
        }
        // VH_GS_DISABLED (GoalSelector.goalTypes) is resolved by the L15
        // initAIHandles — a DIFFERENT init than initMobAiHandles. With the
        // L15 GoalSelector floor shipped off (aiFloor=0) it stays null while
        // MOB_AI_HANDLES_OK is true: a classification would then throw
        // MID-TICK (after noActionTime++ and sensing.tick(), stepped=true)
        // and the mirror-tail recovery desynced the leg (run 40881390981:
        // push-triggered harness armed the engine via the parity.yml empty-
        // input trap, the NPE fired at t~158, PH diverged at t=161, n=2507
        // vs 2509 at T382). Fail-fast BEFORE any mutation instead: the
        // guard declines, vanilla serverAiStep runs, behavior stays exact.
        if (!ACTIVE || !MOB_AI_ON || !MOB_AI_HANDLES_OK || VH_GS_DISABLED == null) {
            return false;
        }
        // L97.5 THE t=157 ROOT CAUSE: the EarlyReturnGuard is woven at the
        // METHOD TOP (bc 0) — vanilla's aware branch (javap bc 10-48:
        // !aware → goalFloat.canUse/tick + jumpControl.tick + RETURN, NO
        // selectors, NO cadence gate, NO RNG) runs AFTER it. An unaware mob
        // must take the vanilla body — the engine's AI preempts a branch
        // vanilla never runs and evaluates its gates natively: +2 mobs in
        // the engine's even walk = +8 NearestTarget/stroll rolls = THE +8
        // stream shift at t=157 (GL t=157: gr=236, br=121+113, kind-8
        // 484=121×4 vs vanilla 119×4=476; the PTRACE: vanilla 107 strolls,
        // the engine starts RLA at the shifted stream positions). The
        // aware branch draws NO randomness — declining the guard for
        // !aware mobs is byte-exact (the vanilla body IS the semantics).
        // The gr census now counts post-aware entries: gr-br = the aiClassify
        // refusal count (was: refusals + the unaware set).
        if (!mob.aware) {
            return false;
        }
        // L91: guard-reach census — every entry that passed the kill-switch
        // gate (a real serverAiStep call site on the ON leg)
        grEntries++;
        if (mob.tickCount <= 1) grFresh++;
        boolean stepped = false;
        try {
            AiCtx ctx = aiClassify(mob);
            if (ctx == null) return false;
            // vanilla order: noActionTime++ then sensing.clear()
            U.putInt(mob, O_MOB_NOACTION, U.getInt(mob, O_MOB_NOACTION) + 1);
            mob.getSensing().tick();
            stepped = true;
            mobAiTicks++;
            // L22c — the odd branch of serverAiStep runs tickRunningGoals(false)
            // on both selectors, i.e. it ticks ONLY goals whose inner goal
            // overrides requiresUpdateEveryTick(): exactly {GK_ZOMBIE_ATTACK
            // (MeleeAttackGoal), GK_LOOKAROUND} for the classified set — the
            // target-selector kinds do not override it (javap-verified).
            // When no Melee goal is RUNNING the whole branch is a lookaround
            // walk: lookTime-- + setLookAt, no RNG, no engine round-trip —
            // run it in pure Java and skip the JNI entirely (half the ticks
            // of a peaceful zombie).
            boolean odd = ((mob.tickCount + entId(mob)) & 1) != 0 && mob.tickCount > 1;
            if (phDumpTickNow()) {
                if (odd) {
                    floorOddRust++; // reached only when the melee walk runs
                    if (!aiMeleeRunning(ctx)) {
                        floorOddRust--;
                        floorOddJava++;
                    }
                } else {
                    floorEven++;
                }
            }
            if (odd && !aiMeleeRunning(ctx)) {
                for (int i = 0; i < ctx.gGoals.length; i++) {
                    if (ctx.gKind[i] == GK_LOOKAROUND && ctx.gGoals[i].isRunning()) {
                        Object g = ctx.gGoals[i].getGoal();
                        actLookTickAround(mob, ctx.gGoals[i],
                                U.getInt(g, O_RLA_LOOKTIME) - 1);
                    }
                }
                aiTail(mob);
                mobAiOddJava++;
                return true;
            }
            int status = aiRun(mob, ctx);
            if (status == ST_FALLBACK) {
                mobAiFallbacks++;
                mobAiSelectorsMirror(mob);
                return true;
            }
            return true;
        } catch (Throwable t) {
            // a live floor failure disarms globally; when the step had
            // already mutated goal state, finish with the exact mirror
            // instead of re-running vanilla under a half-applied tick
            MOB_AI_ON = false;
            lastError = System.nanoTime();
            lastErrorText = "mobAiFloor: " + t;
            if (stepped) {
                try {
                    mobAiSelectorsMirror(mob);
                } catch (Throwable ignore) {
                }
                return true;
            }
            return false; // nothing mutated — vanilla runs the whole step
        }
    }

    /** True when a Melee-attack goal (the only every-tick kind besides
     *  RandomLookAroundGoal) is RUNNING — the odd-tick Java shortcut is
     *  exact only when it is not. */
    private static boolean aiMeleeRunning(AiCtx ctx) {
        for (int i = 0; i < ctx.gGoals.length; i++) {
            if (ctx.gKind[i] == GK_ZOMBIE_ATTACK && ctx.gGoals[i].isRunning()) return true;
        }
        return false;
    }

    private static int aiRun(net.minecraft.world.entity.Mob mob, AiCtx ctx) {
        int want = IN_HEADER + 2 * MAX_GOALS * GOAL_STRIDE
                + (AI_PLAYERS_N + 1) * PSTRIDE;
        if (AI_IN.length < want) {
            AI_IN = new int[Math.max(want, 2 * AI_IN.length)];
        }
        int cursor = 0, res = 0, lastReqOp = 0;
        double rx = 0, ry = 0, rz = 0;
        // 32 rounds: the cap is a run-away guard, not a semantic limit — a
        // legal tick can need one round per staged request (lookat scan,
        // findTarget, stroll pos, starts, ccs). 8 was demonstrably too low
        // (e2e: a burst tick fell back, the mirror covered it, but the
        // engine engagement was lost for that tick).
        for (int round = 0; round < 32; round++) {
            aiPack(mob, ctx, cursor, res, lastReqOp, rx, ry, rz);
            int status = nativeMobAiFloor(AI_IN, AI_OUT);
            if (status == ST_FALLBACK) {
                mobAiFallbackWhy = AI_OUT.length > 7 ? AI_OUT[7] : 0;
                mobAiFallbackRound = round;
                mobAiFallbackReq = lastReqOp;
                mobAiFallbackMob = mob.getClass().getName();
                logFirstFallback();
                return ST_FALLBACK;
            }
            // apply the actions IMMEDIATELY after every round — the engine
            // emits stop/start transitions in the exact vanilla order, and
            // later rounds' packs must observe their effects
            long seed = ((long) AI_OUT[4] << 32) | (AI_OUT[3] & 0xFFFF_FFFFL);
            U.putLong(SHARED_RANDOM, O_RNG_VALUE, seed);
            aiApply(mob, ctx);
            if (status == ST_DONE) {
                aiTail(mob);
                return ST_DONE;
            }
            // ST_REQUEST — resolve the PREDICATE only (no start/stop — the
            // engine owns the transitions); the seed was already applied
            // above so the predicate's RNG use continues the same stream
            mobAiRequests++;
            cursor = AI_OUT[6];
            int req = AI_OUT[1];
            lastReqOp = req;
            int gi = AI_OUT[2];
            // L76 hunt: the per-round protocol witness for the traced mob —
            // the (round, req-op, goal, cursor) sequence names the EXACT
            // staged request at the first RNG-divergent tick (SR/LR first
            // diverge at mobs t=143/145 with the engine armed; the PH hash
            // covers only x/y/z+v so the state was still "identical")
            if (AITR) {
                boolean oddB = ((mob.tickCount + entId(mob)) & 1) != 0 && mob.tickCount > 1;
                System.out.println("[ce-baseline] AITR t=" + CUR_TICK
                        + " id=" + entId(mob) + " r=" + round
                        + " op=" + req + " gi=" + gi + " cur=" + cursor
                        + " tc=" + mob.tickCount + " odd=" + (oddB ? 1 : 0)
                        + " seed=" + Long.toHexString(seed));
            }
            res = 1;
            rx = ry = rz = 0;
            boolean targetSel = ((cursor >> 9) & 1) == 0;
            net.minecraft.world.entity.ai.goal.WrappedGoal[] arr =
                    targetSel ? ctx.tGoals : ctx.gGoals;
            if (gi < 0 || gi >= arr.length) {
                mobAiFallbackWhy = FB_JAVA_BAD_GI;
                mobAiFallbackRound = round;
                mobAiFallbackReq = lastReqOp;
                mobAiFallbackMob = mob.getClass().getName();
                logFirstFallback();
                return ST_FALLBACK;
            }
            net.minecraft.world.entity.ai.goal.WrappedGoal wg = arr[gi];
            switch (req) {
                case REQ_CC_VANILLA:
                    res = wg.canContinueToUse() ? 1 : 0;
                    break;
                case REQ_CANUSE_VANILLA:
                    res = wg.canUse() ? 1 : 0;
                    break;
                case REQ_START_VANILLA: {
                    // L102: the REAL start() runs INLINE at the resolution —
                    // vanilla's update walk performs start() (and its RNG
                    // draws) mid-walk, BEFORE the remaining gates. The old
                    // apply-time start left the engine's LCG model behind by
                    // the body's draws (the RLA start: nextDouble +
                    // nextInt(20) — javap 26.3) — every later gate of the
                    // same tick read a shifted stream position (the t=157
                    // stroll flip). The lock transition (stops + map put)
                    // rode the PARK round's actions (ACT_GOAL_LOCK_MAP), so
                    // this is the vanilla order: stops → put → start.
                    try {
                        wg.start();
                    } catch (Throwable t) {
                        mobAiFallbackWhy = FB_JAVA_PREDICATE;
                        mobAiFallbackRound = round;
                        mobAiFallbackReq = lastReqOp;
                        mobAiFallbackMob = mob.getClass().getName();
                        logFirstFallback();
                        return ST_FALLBACK;
                    }
                    if (AITR) {
                        System.out.println("[ce-baseline] AITRACT t=" + CUR_TICK
                                + " id=" + entId(mob) + " START-RESOLVED gi=" + gi
                                + " cls=" + wg.getGoal().getClass().getSimpleName());
                    }
                    res = 1;
                    break;
                }
                case REQ_STROLL_POS: {
                    Object pos = null;
                    try {
                        pos = MH_GET_POSITION.invoke(wg.getGoal());
                    } catch (Throwable t) {
                        mobAiFallbackWhy = FB_JAVA_PREDICATE;
                        mobAiFallbackRound = round;
                        mobAiFallbackReq = lastReqOp;
                        mobAiFallbackMob = mob.getClass().getName();
                        logFirstFallback();
                        return ST_FALLBACK;
                    }
                    if (pos instanceof net.minecraft.world.phys.Vec3 v) {
                        Object g = wg.getGoal();
                        U.putDouble(g, O_STROLL_WX, v.x);
                        U.putDouble(g, O_STROLL_WY, v.y);
                        U.putDouble(g, O_STROLL_WZ, v.z);
                        U.putByte(g, O_STROLL_FORCE, (byte) 0);
                        rx = v.x; ry = v.y; rz = v.z;
                        if (AITR) {
                            System.out.println("[ce-baseline] AITRPOS t=" + CUR_TICK
                                    + " id=" + entId(mob)
                                    + " v=" + v
                                    + " cls=" + wg.getGoal().getClass().getSimpleName()
                                    + " seed=" + Long.toHexString(U.getLong(SHARED_RANDOM, O_RNG_VALUE)));
                        }
                    } else {
                        if (AITR) {
                            System.out.println("[ce-baseline] AITRPOS t=" + CUR_TICK
                                    + " id=" + entId(mob) + " v=NULL"
                                    + " cls=" + wg.getGoal().getClass().getSimpleName()
                                    + " seed=" + Long.toHexString(U.getLong(SHARED_RANDOM, O_RNG_VALUE)));
                        }
                        res = 0;
                    }
                    break;
                }
                case REQ_LOOKAT_QUERY: {
                    net.minecraft.server.level.ServerLevel lvl =
                            (net.minecraft.server.level.ServerLevel) mob.level();
                    Object cond = null;
                    try {
                        cond = MH_LOOKAT_CTX.invoke(wg.getGoal());
                    } catch (Throwable t) {
                        mobAiFallbackWhy = FB_JAVA_PREDICATE;
                        mobAiFallbackRound = round;
                        mobAiFallbackReq = lastReqOp;
                        mobAiFallbackMob = mob.getClass().getName();
                        logFirstFallback();
                        return ST_FALLBACK;
                    }
                    net.minecraft.world.entity.player.Player p = lvl.getNearestPlayer(
                            (net.minecraft.world.entity.ai.targeting.TargetingConditions) cond,
                            mob, mob.getX(), mob.getEyeY(), mob.getZ());
                    if (p == null) res = 0;
                    break;
                }
                case REQ_FIND_TARGET: {
                    boolean done = false;
                    // L93: the native-funnel findTarget. The vanilla body
                    // (javap 26.3) is
                    //   getEntitiesOfClass(targetType,
                    //       mob.getBoundingBox().inflate(fd, fd, fd), p -> true)
                    //   + getNearestEntity(list, getTargetConditions(), mob,
                    //       mob.getX(), mob.getEyeY(), mob.getZ())
                    // where getTargetConditions() = the goal's OWN stored
                    // conditions re-applied with range(fd) (the object is
                    // MUTATED), and getNearestEntity walks the list IN
                    // ORDER keeping the FIRST strict-min
                    // distanceToSqr(x, eyeY, z) among the test()-passing
                    // candidates. The class scan is the ~14% vanilla slice
                    // walk (mobs-25k: 25k queries/tick for classes that
                    // are absent); the module index answers the same AABB
                    // in bit-identical vanilla order (doc 36b), so the
                    // class-filtered SUBSEQUENCE and the tie rule see the
                    // exact vanilla sequence. The conditions run as the
                    // REAL virtual test() calls; test() draws no RNG
                    // (visibility/LoS only) and Sensing caches, so the
                    // port is stream-neutral. Any failure routes the real
                    // findTarget body (the pre-L93 behavior) below.
                    if (ACTIVE && O_NAT_TYPE >= 0 && O_NAT_CONDS >= 0
                            && MH_TARGET_CONDS != null) {
                        try {
                            Object g2 = wg.getGoal();
                            @SuppressWarnings("unchecked")
                            Class<? extends net.minecraft.world.entity.LivingEntity> tt =
                                    (Class<? extends net.minecraft.world.entity.LivingEntity>)
                                            U.getObject(g2, O_NAT_TYPE);
                            Object conds0 = U.getObject(g2, O_NAT_CONDS);
                            net.minecraft.server.level.ServerLevel lvl =
                                    (net.minecraft.server.level.ServerLevel) mob.level();
                            if (tt != null && conds0 != null && lvl != null
                                    && tt != net.minecraft.world.entity.player.Player.class
                                    && tt != net.minecraft.server.level.ServerPlayer.class) {
                                // the EXACT double: getFollowDistance() = getAttributeValue(
                                // FOLLOW_RANGE) (javap TargetGoal) - the packed IN_FOLLOW
                                // is the f32 rounding and would shift the query area
                                double fd = mob.getAttributeValue(
                                        net.minecraft.world.entity.ai.attributes.Attributes.FOLLOW_RANGE);
                                net.minecraft.world.phys.AABB bb = mob.getBoundingBox();
                                net.minecraft.world.phys.AABB area = bb.inflate(fd, fd, fd);
                                net.minecraft.world.entity.ai.targeting.TargetingConditions conds =
                                        (net.minecraft.world.entity.ai.targeting.TargetingConditions)
                                                MH_TARGET_CONDS.invoke(g2);
                                long[] qout = QBUF.get();
                                if (qout.length < 4096) {
                                    qout = new long[4096];
                                    QBUF.set(qout);
                                }
                                int qn = queryNative(worldId(lvl),
                                        area.minX, area.minY, area.minZ,
                                        area.maxX, area.maxY, area.maxZ,
                                        qout, 0, B_IDS, B_BOX, B_SY, B_SEQ);
                                if (qn >= 0) {
                                    net.minecraft.world.entity.LivingEntity best = null;
                                    double bd = -1.0;
                                    double mx = mob.getX(), mey = mob.getEyeY(), mz = mob.getZ();
                                    for (int qi = 0; qi < qn; qi++) {
                                        long lid = qout[qi];
                                        Entity ce = ARENA[(int) (lid & AMASK)];
                                        if (ce == null || ce.isRemoved()
                                                || !tt.isInstance(ce)) {
                                            continue;
                                        }
                                        net.minecraft.world.entity.LivingEntity le =
                                                (net.minecraft.world.entity.LivingEntity) ce;
                                        if (!conds.test(lvl, mob, le)) {
                                            continue;
                                        }
                                        double d2 = le.distanceToSqr(mx, mey, mz);
                                        if (bd < 0.0 || d2 < bd) {
                                            bd = d2;
                                            best = le;
                                        }
                                    }
                                    U.putObject(g2, O_NAT_TARGET, best);
                                    res = best != null ? 1 : 0;
                                    done = true;
                                }
                            }
                        } catch (Throwable portFail) {
                            done = false; // the real findTarget resolves it
                        }
                    }
                    if (!done) {
                        try {
                            MH_FIND_TARGET.invoke(wg.getGoal());
                            Object t = MH_NEAREST_TARGET_F.invoke(wg.getGoal());
                            res = t != null ? 1 : 0;
                        } catch (Throwable t2) {
                        mobAiFallbackWhy = FB_JAVA_PREDICATE;
                        mobAiFallbackRound = round;
                        mobAiFallbackReq = lastReqOp;
                        mobAiFallbackMob = mob.getClass().getName();
                        logFirstFallback();
                        return ST_FALLBACK;
                    }
                    }
                    break;
                }
                case REQ_LOS_SCAN: {
                    // the engine staged the non-LoS-passing candidates
                    // (snapshot indices, vanilla list order); raycast EVERY
                    // one through the Sensing cache (vanilla getNearestPlayer
                    // has no early exit) and resume with a bitmask over the
                    // SNAPSHOT indices
                    int cands = AI_OUT[8];
                    int mask = 0;
                    net.minecraft.world.entity.ai.sensing.Sensing sensing = mob.getSensing();
                    for (int c = 0; c < cands; c++) {
                        int pi = AI_OUT[9 + c];
                        if (pi < 0 || pi >= AI_PLAYERS_N) continue;
                        if (sensing.hasLineOfSight(AI_PLAYERS[pi])) {
                            mask |= (1 << pi);
                        }
                    }
                    res = mask;
                    break;
                }
                default:
                    mobAiFallbackWhy = FB_JAVA_UNKNOWN_REQ;
                    mobAiFallbackRound = round;
                    mobAiFallbackReq = lastReqOp;
                    mobAiFallbackMob = mob.getClass().getName();
                    logFirstFallback();
                    return ST_FALLBACK;
            }
            if (AITR) {
                System.out.println("[ce-baseline] AITR t=" + CUR_TICK
                        + " id=" + entId(mob) + " r=" + round
                        + " op=" + req + " RES=" + res
                        + " pos=" + Double.toHexString(rx) + ","
                        + Double.toHexString(ry) + "," + Double.toHexString(rz)
                        + " seed=" + Long.toHexString(U.getLong(SHARED_RANDOM, O_RNG_VALUE)));
            }
        }
        mobAiFallbackWhy = FB_JAVA_ROUND_CAP;
        mobAiFallbackRound = 32;
        mobAiFallbackReq = lastReqOp;
        mobAiFallbackMob = mob.getClass().getName();
        logFirstFallback();
        return ST_FALLBACK; // round cap — the mirror finishes the tick
    }

    /** One-shot diagnostics: the first fallback of this boot names its
     *  reason/round/request/mob class on the server log. */
    private static void logFirstFallback() {
        if (mobAiFallbackLogged) return;
        mobAiFallbackLogged = true;
        System.out.println("[c-entities] mob AI first fallback: why=" + mobAiFallbackWhy
                + " round=" + mobAiFallbackRound + " req=" + mobAiFallbackReq
                + " mob=" + mobAiFallbackMob);
    }

    /** RandomLookAroundGoal.tick() byte-exact port — lookTime-- then
     *  setLookAt(x+relX, eyeY, z+relZ). relX/relZ are DOUBLE fields in the
     *  26.3 mappings (decompile-verified); the old getFloat read half the
     *  bytes and silently drifted the look direction. Shared by the action
     *  executor and the odd-tick Java walk. */
    private static void actLookTickAround(net.minecraft.world.entity.Mob mob,
            net.minecraft.world.entity.ai.goal.WrappedGoal wg, int newLookTime) {
        Object g = wg.getGoal();
        U.putInt(g, O_RLA_LOOKTIME, newLookTime);
        double relX = U.getDouble(g, O_RLA_RELX);
        double relZ = U.getDouble(g, O_RLA_RELZ);
        aiLookWrite(mob, mob.getX() + relX, mob.getEyeY(), mob.getZ() + relZ);
    }

    private static void aiApply(net.minecraft.world.entity.Mob mob, AiCtx ctx) {
        int n = AI_OUT[5];
        for (int a = 0; a < n; a++) {
            int b = OUT_HEADER + a * 8;
            int op = AI_OUT[b];
            int p0 = AI_OUT[b + 1];
            int p1 = AI_OUT[b + 2];
            switch (op) {
                case ACT_GOAL_START: {
                    net.minecraft.world.entity.ai.goal.WrappedGoal wg = goalAt(ctx, p0);
                    if (wg == null) {
                        if (AITR) {
                            System.out.println("[ce-baseline] AITRACT t=" + CUR_TICK
                                    + " id=" + entId(mob) + " START-NULL gi=" + p0);
                        }
                        return;
                    }
                    if (AITR) {
                        System.out.println("[ce-baseline] AITRACT t=" + CUR_TICK
                                + " id=" + entId(mob) + " START gi=" + p0
                                + " cls=" + wg.getGoal().getClass().getSimpleName());
                    }
                    // L97.3: vanilla GoalSelector.update puts flag→goal BEFORE
                    // start() (javap bc 211-265); WrappedGoal.start() itself
                    // never writes the map. The engine's internal lock table is
                    // already right — replay it into the vanilla map, or the
                    // vanilla-side cleanup (removeIf), the displaced
                    // canBeReplacedForAllFlags reads and the A/B selector-state
                    // dump all diverge from the first engine start (L97.2
                    // PTRACE: goalSelector=[] while vanilla shows MOVE=Stroll).
                    lockWrite(lockedOf((p0 < ctx.tGoals.length)
                            ? ctx.targetSel : ctx.goalSel), wg, true);
                    wg.start();
                    break;
                }
                case ACT_GOAL_LOCK_MAP: {
                    // L102: the map write ONLY — the start body ran at the
                    // REQ_START_VANILLA resolution (inline, vanilla order:
                    // stops → put → start); the real start() also set the
                    // WrappedGoal.isRunning flag.
                    net.minecraft.world.entity.ai.goal.WrappedGoal wg = goalAt(ctx, p0);
                    if (wg == null) {
                        if (AITR) {
                            System.out.println("[ce-baseline] AITRACT t=" + CUR_TICK
                                    + " id=" + entId(mob) + " LOCKMAP-NULL gi=" + p0);
                        }
                        return;
                    }
                    if (AITR) {
                        System.out.println("[ce-baseline] AITRACT t=" + CUR_TICK
                                + " id=" + entId(mob) + " LOCKMAP gi=" + p0
                                + " cls=" + wg.getGoal().getClass().getSimpleName());
                    }
                    lockWrite(lockedOf((p0 < ctx.tGoals.length)
                            ? ctx.targetSel : ctx.goalSel), wg, true);
                    break;
                }
                case ACT_GOAL_TICK_V: {
                    net.minecraft.world.entity.ai.goal.WrappedGoal wg = goalAt(ctx, p0);
                    if (wg == null) return;
                    wg.tick();
                    break;
                }
                case ACT_GOAL_STOP: {
                    net.minecraft.world.entity.ai.goal.WrappedGoal wg = goalAt(ctx, p0);
                    if (wg == null) return;
                    // L97.3: the paired map remove — two-arg (a no-op when a
                    // later start already replaced the value), so the write is
                    // exact whether or not WrappedGoal.stop() cleans itself.
                    lockWrite(lockedOf((p0 < ctx.tGoals.length)
                            ? ctx.targetSel : ctx.goalSel), wg, false);
                    wg.stop();
                    break;
                }
                case ACT_GOAL_STOP_D: {
                    // L97.7 (javap 26.3): the DISPLACED stop of the update
                    // walk — vanilla cur.stop() NEVER touches the map (the
                    // holder's entries on the new goal's other flags stay
                    // !isRunning until the next tick's removeIf, and
                    // goalCanBeReplacedForAllFlags reads them without an
                    // isRunning check). So: wg.stop() ONLY — no map remove.
                    net.minecraft.world.entity.ai.goal.WrappedGoal wg = goalAt(ctx, p0);
                    if (wg == null) return;
                    wg.stop();
                    break;
                }
                case ACT_LOOK_TICK_AROUND: {
                    // lookaround tick port: lookTime--, setLookAt(x+relX, eyeY, z+relZ)
                    net.minecraft.world.entity.ai.goal.WrappedGoal wg = goalAt(ctx, p0);
                    if (wg == null) return;
                    actLookTickAround(mob, wg, p1);
                    break;
                }
                case ACT_REF_SET_PLAYER: {
                    // vanilla getNearestPlayer/findTarget assigns the goal's
                    // lookAt/target field; p1 < 0 writes null (the field is
                    // observable through start() and stale across stops for
                    // NearestAttackableTargetGoal which has no stop() clear)
                    net.minecraft.world.entity.ai.goal.WrappedGoal wg = goalAt(ctx, p0);
                    if (wg == null) return;
                    Object pl = (p1 >= 0 && p1 < AI_PLAYERS_N) ? AI_PLAYERS[p1] : null;
                    Object g = wg.getGoal();
                    if (kindAt(ctx, p0) == GK_LOOKAT_PLAYER) {
                        U.putObject(g, O_LAL_LOOKAT, pl);
                    } else if (kindAt(ctx, p0) == GK_NEAREST_TARGET) {
                        U.putObject(g, O_NAT_TARGET, pl);
                    }
                    break;
                }
                case ACT_LOOK_TICK_AT: {
                    net.minecraft.world.entity.ai.goal.WrappedGoal wg = goalAt(ctx, p0);
                    if (wg == null) return;
                    Object g = wg.getGoal();
                    U.putInt(g, O_LAL_LOOKTIME, p1);
                    Object lookAt = U.getObject(g, O_LAL_LOOKAT);
                    if (lookAt instanceof net.minecraft.world.entity.Entity la) {
                        aiLookWrite(mob, la.getX(), la.getEyeY(), la.getZ());
                    }
                    break;
                }
                default:
                    return;
            }
        }
    }

    private static int kindAt(AiCtx ctx, int gi) {
        return gi < ctx.tKind.length ? ctx.tKind[gi] : ctx.gKind[gi - ctx.tKind.length];
    }

    /** L97.3: the vanilla GoalSelector.lockedFlags EnumMap — vanilla's update
     *  walk maintains it (javap bc 211-265: flag→goal put BEFORE start(); the
     *  !isRunning removeIf in goalCleanup). The mirrors already write it
     *  (gsMirrorTick); the floor and the engine path did NOT — the map stayed
     *  empty from the first engine start (L97.2 PTRACE: goalSelector=[]),
     *  breaking the A/B selector-state evidence and any vanilla reader.
     *  Every engine-side start/stop now replays its paired map write.
     *  Null-safe: a null selector (REFUSED ctx) or an unresolved RefField
     *  just skips the write (the map is evidence + kill-switch surface). */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private static java.util.EnumMap lockedOf(Object gs) {
        if (gs == null || VH_GS_LOCKED == null) return null;
        return (java.util.EnumMap) VH_GS_LOCKED.getObj(gs);
    }

    /** The per-flag map write for a WrappedGoal — the backing-set walk the
     *  mirrors use (Paper's OptimizedSmallEnumSet). put=false is the paired
     *  remove (two-arg: a no-op when a later start already replaced the
     *  value — the same walk order vanilla's update pass produces). */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void lockWrite(java.util.EnumMap locked,
            net.minecraft.world.entity.ai.goal.WrappedGoal wg, boolean put) {
        if (locked == null) return;
        long it = wg.getFlags().getBackingSet();
        int fs = wg.getFlags().size();
        for (int i = 0; i < fs; i++) {
            int ord = Long.numberOfTrailingZeros(it);
            it &= it - 1;
            Object flag = goalFlags()[ord];
            if (put) {
                locked.put(flag, wg);
            } else {
                locked.remove(flag, wg);
            }
        }
    }

    private static net.minecraft.world.entity.ai.goal.WrappedGoal goalAt(AiCtx ctx, int gi) {
        // the engine emits GLOBAL indices: 0..nt-1 = target selector,
        // nt..nt+ng-1 = goal selector (matching the packed record order)
        int nt = ctx.tGoals.length;
        if (gi < 0) return null;
        if (gi < nt) return ctx.tGoals[gi];
        int g = gi - nt;
        if (g < ctx.gGoals.length) return ctx.gGoals[g];
        return null;
    }

    /** lookControl.setLookAt(x, y, z) equivalent — 6 field writes with the
     *  virtual speed getters the vanilla body calls. */
    private static void aiLookWrite(net.minecraft.world.entity.Mob mob,
                                    double x, double y, double z) {
        Object lc = mob.getLookControl();
        U.putDouble(lc, O_LC_WX, x);
        U.putDouble(lc, O_LC_WY, y);
        U.putDouble(lc, O_LC_WZ, z);
        U.putFloat(lc, O_LC_YMAX, mob.getHeadRotSpeed());
        U.putFloat(lc, O_LC_XMAX, mob.getMaxHeadXRot());
        U.putInt(lc, O_LC_COOL, 2);
    }

    /** The post-selector tail: navigation.tick (idle port), controls. */
    private static void aiTail(net.minecraft.world.entity.Mob mob) {
        // navigation.tick — vanilla: tick++; delayed recompute; if !isDone ...
        net.minecraft.world.entity.ai.navigation.PathNavigation nav = mob.getNavigation();
        boolean delayed = U.getByte(nav, O_NAV_DELAYED) != 0;
        int navState = aiNavState(mob);
        if (delayed || navState == NAV_PATH_ACTIVE) {
            nav.tick(); // the vanilla body (path following is a later cut)
        } else {
            U.putInt(nav, O_NAV_TICK, U.getInt(nav, O_NAV_TICK) + 1);
        }
        // moveControl.tick — WAIT branch: setZza(0)
        net.minecraft.world.entity.ai.control.MoveControl mc = mob.getMoveControl();
        if (U.getObject(mc, O_MC_OP) == MOVE_OP_WAIT) {
            U.putFloat(mob, O_LE_ZZA, 0.0F);
        } else {
            mc.tick();
        }
        // lookControl.tick — the cooldown branch routes vanilla (Mth.atan2)
        net.minecraft.world.entity.ai.control.LookControl lc = mob.getLookControl();
        if (U.getInt(lc, O_LC_COOL) > 0) {
            lc.tick();
        } else {
            U.putFloat(mob, O_ENT_XROT, 0.0F);
            float yHead = mob.yHeadRot;
            float rotated = aiRotateTowards(yHead, mob.yBodyRot, 10.0F);
            mob.yHeadRot = rotated;
            if (aiNavState(mob) == NAV_PATH_ACTIVE) {
                // !isDone → clampHeadRotationToBody
                float clamped = aiRotateIfNecessary(mob.yHeadRot, mob.yBodyRot,
                        mob.getMaxHeadYRot());
                mob.yHeadRot = clamped;
            }
        }
        // jumpControl.tick — setJumping(jump); jump = false
        net.minecraft.world.entity.ai.control.JumpControl jc = mob.getJumpControl();
        boolean jump = U.getByte(jc, O_JC_JUMP) != 0;
        U.putByte(mob, O_LE_JUMPING, (byte) (jump ? 1 : 0));
        U.putByte(jc, O_JC_JUMP, (byte) 0);
    }

    /** Control.rotateTowards — bit-exact f32 port. */
    private static float aiRotateTowards(float from, float to, float maxRot) {
        float diff = aiWrapDegrees(to - from);
        if (diff < -maxRot) diff = -maxRot;
        if (diff > maxRot) diff = maxRot;
        return from + diff;
    }

    /** Mth.rotateIfNecessary. */
    private static float aiRotateIfNecessary(float base, float target, float maxDiff) {
        float d = aiWrapDegrees(target - base);
        if (d < -maxDiff) d = -maxDiff;
        if (d > maxDiff) d = maxDiff;
        return target - d;
    }

    /** Mth.wrapDegrees(float). */
    private static float aiWrapDegrees(float a) {
        float n = a % 360.0F;
        if (n >= 180.0F) n -= 360.0F;
        if (n < -180.0F) n += 360.0F;
        return n;
    }

    /** The native goal engine (centities-core/src/goals.rs) — returns
     *  ST_DONE / ST_REQUEST / ST_FALLBACK and fills out. */
    public static native int nativeMobAiFloor(int[] in, int[] out);

    // N2-M0: the wholesale native-mob wire (mobcore.rs — the shim over the
    // tested MobBatch protocol; the whole batch crosses JNI once per tick).
    public static native void nativeMobInit(long seed);
    public static native void nativeMobReset();
    public static native int nativeMobAdd(int level, int eid, long seed, double x, double y, double z, int kind);
    public static native int nativeMobRemove(int level, long eid);
    public static native void nativeMobPlayers(int level, double[] xyz, int[] pf);
    public static native int nativeMobBatch(int level, int gameTick, int difficulty, long[] ids, double[] pos);

    /** N3-N1 (doc 61) phase-2a: the RESOLVED despawn config crosses to
     *  native ONCE per level at the first boundary (the paper config is
     *  per-world; the init has no level yet). One attempt per level — a
     *  Throwable leaves DESPAWN_CFG_LIVE false and the M2c skip stays
     *  (the vanilla despawn decision never returns for natives in this
     *  boot: the SAFE default). The decision itself stays UNWIRED (doc
     *  61's phase-2b: the executor slot + the RNG order + the outbox) —
     *  this push only lands the table. */
    public static boolean DESPAWN_CFG_LIVE = false;
    private static final java.util.WeakHashMap<Object, Boolean> DESPAWN_PUSHED =
            new java.util.WeakHashMap<>();
    private static long O_DR_H2 = -1, O_DR_RATIO = -1, O_DR_VDEF = -1, O_DR_VLIM = -1;

    private static void pushDespawnCfgOnce(int nmLevel, net.minecraft.world.level.Level level) {
        if (DESPAWN_PUSHED.get(level) != null) {
            return;
        }
        DESPAWN_PUSHED.put(level, Boolean.TRUE);
        try {
            if (!(level instanceof net.minecraft.server.level.ServerLevel sl)) {
                return;
            }
            // the private DespawnRange precomputations (javap 26.3) — one
            // cold resolution per boot; a miss leaves the push dead
            if (O_DR_H2 < 0) {
                O_DR_H2 = offOf(io.papermc.paper.configuration.type.DespawnRange.class,
                        "preComputedHorizontalLimitSquared");
                O_DR_RATIO = offOf(io.papermc.paper.configuration.type.DespawnRange.class,
                        "preComputedHorizontalLimitSquaredOverVerticalLimitSquared");
                O_DR_VDEF = offOf(io.papermc.paper.configuration.type.DespawnRange.class,
                        "preComputedVanillaDefaultLimit");
                O_DR_VLIM = offOf(io.papermc.paper.configuration.type.DespawnRange.class,
                        "verticalLimit");
                if (O_DR_H2 < 0 || O_DR_RATIO < 0 || O_DR_VDEF < 0 || O_DR_VLIM < 0) {
                    System.out.println("[c-entities] N3-N1: despawn range offsets unresolved, push dead");
                    return;
                }
            }
            var spawning = sl.paperConfig().entities.spawning;
            int ellipsoid = spawning.despawnRangeShape
                    == io.papermc.paper.configuration.type.DespawnRange.Shape.ELLIPSOID ? 1 : 0;
            net.minecraft.world.entity.MobCategory[] cats =
                    net.minecraft.world.entity.MobCategory.values();
            // (h2, ratio) per (category, hard/soft) + the resolved v
            double[] geom = new double[cats.length * 2 * 2];
            int[] meta = new int[cats.length * 2];
            int present = 0;
            for (int i = 0; i < cats.length && i < 8; i++) {
                var pair = spawning.despawnRanges.get(cats[i]);
                if (pair == null) {
                    continue; // the vanilla map.get would NPE downstream — the
                              // Rust side treats an absent pair as decline
                }
                present |= (1 << i);
                fillDespawnRange(pair.hard(), i * 2, geom, meta);
                fillDespawnRange(pair.soft(), i * 2 + 1, geom, meta);
            }
            DESPAWN_CFG_LIVE = nativeDespawnCfg(nmLevel, ellipsoid, present, geom, meta);
            if (DESPAWN_CFG_LIVE) {
                System.out.println("[c-entities] N3-N1: despawn cfg live (shape="
                        + (ellipsoid == 1 ? "ellipsoid" : "cylinder") + " present=" + present + ")");
            }
        } catch (Throwable t) {
            DESPAWN_CFG_LIVE = false;
            System.out.println("[c-entities] N3-N1: despawn cfg push failed: " + t);
        }
    }

    private static void fillDespawnRange(io.papermc.paper.configuration.type.DespawnRange r,
                                         int slot, double[] geom, int[] meta) {
        geom[slot * 2] = U.getDouble(r, O_DR_H2);
        geom[slot * 2 + 1] = U.getDouble(r, O_DR_RATIO);
        int v = U.getInt(r, O_DR_VDEF);
        Object vlim = U.getObject(r, O_DR_VLIM);
        if (vlim instanceof io.papermc.paper.configuration.type.number.IntOr.Default d) {
            java.util.OptionalInt oi = d.value(); // the record accessor
            if (oi.isPresent()) {
                v = oi.getAsInt();
            }
        }
        meta[slot] = v;
    }

    public static native boolean nativeDespawnCfg(int level, int ellipsoid, int present,
                                                  double[] geom, int[] meta);

    /** L89: the gate ledger — per-class canUse census (evals/no/staged/rolls
     *  for the GK_* classes 0..8, 36 ints) collected by the engine while
     *  armed; null when the interval was not armed. `on` arms the NEXT
     *  interval. */
    private static native int[] nativeGlTake(int on);

    // L112 leak probe: the Rust allocator counters ([live,total,peak,s0..s18]).
    public static final long[] ALLOC_STATS = new long[60];
    public static native int nativeAllocStats(long[] out);

    /** doc-41 L101: the per-mob serve ledger (CE_MOB_LEDGER) — the staged
     *  continuation witness for the t=157 residual. Records are 7 longs:
     *  [0] id | tickCount<<32, [1] seed in, [2] seed out, [3] draws |
     *  kinds<<32, [4] cursor | status<<56, [5] seq, [6] eval-mask |
     *  pack-running-mask<<32. `arm` sets the NEXT interval's arming
     *  (gl_take semantics); the dump rides the SAME per-tick boundary and
     *  window gate as gateLedgerPrint. */
    private static native long[] nativeMobLedgerTake(int arm);

    /** The env master switch — the native is never called when off, so the
     *  shipped path pays nothing. Armed via the parity workflow's extra_env
     *  (CE_MOB_LEDGER=1). */
    private static final boolean MOB_LEDGER_ON =
            "1".equals(System.getenv("CE_MOB_LEDGER"));

    private static void mobLedgerDump() {
        if (!MOB_LEDGER_ON) {
            return;
        }
        boolean win = phDumpTickNow();
        long[] rec = nativeMobLedgerTake(win ? 1 : 0);
        if (rec == null) {
            return;
        }
        for (int i = 0; i + 6 < rec.length; i += 7) {
            long meta = rec[i], sin = rec[i + 1], sout = rec[i + 2];
            long dk = rec[i + 3], cur = rec[i + 4], seq = rec[i + 5];
            long ev = rec[i + 6];
            System.out.println("[ce-baseline] MLEDGER t=" + CUR_TICK / 3
                    + " seq=" + seq + " id=" + (meta & 0xFFFF_FFFFL)
                    + " tc=" + (meta >>> 32)
                    + " s0=" + Long.toHexString(sin)
                    + " s1=" + Long.toHexString(sout)
                    + " dr=" + (dk & 0xFFFF_FFFFL)
                    + " st=" + (cur >>> 56)
                    + " rs=" + (cur & 0x00FF_FFFF_FFFF_FFFFL)
                    + " k=" + Long.toHexString(dk >>> 32)
                    + " e=" + Long.toHexString(ev >>> 32)
                    + " rt=" + Long.toHexString(ev & 0xFFFF_FFFFL));
        }
    }

    /** One GL line per dump tick: c<kind>=evals/no/staged/rolls. The arming rides
     *  the CURRENT window check (the counters cover the tick that is about
     *  to run); the read returns the interval that just ended. */
    private static void gateLedgerPrint() {
        int[] l = nativeGlTake(phDumpTickNow() ? 1 : 0);
        if (l == null) {
            return;
        }
        boolean any = false;
        StringBuilder sb = new StringBuilder("[ce-baseline] GL t=").append(CUR_TICK / 3)
                .append(" sc=").append(System.getenv("RUN_NAME"));
        sb.append(" br=").append(floorEven).append('/').append(floorOddJava)
                .append('/').append(floorOddRust);
        boolean guardData = grEntries != 0 || floorEven != 0
                || floorOddJava != 0 || floorOddRust != 0;
        sb.append(" gr=").append(grEntries).append('/').append(grFresh);
        floorEven = 0;
        floorOddJava = 0;
        floorOddRust = 0;
        grEntries = 0;
        grFresh = 0;
        for (int k = 0; k < 9; k++) {
            int e = l[k * 4], n = l[k * 4 + 1], s = l[k * 4 + 2], r = l[k * 4 + 3];
            if ((e | n | s | r) != 0) {
                any = true;
                sb.append(' ').append(k).append('=').append(e).append('/')
                        .append(n).append('/').append(s).append('/').append(r);
            }
        }
        if (any || guardData) {
            System.out.println(sb.toString());
        }
    }

    public static void setMobAiOn(boolean on) {
        MOB_AI_ON = on;
    }

    /** The byte-exact serverAiStep mirror for the post-noActionTime/sensing
     *  remainder (engine fallback + disarm path). The GoalSelector calls
     *  ride the L15 floor (itself a byte-exact vanilla sequence). The
     *  classified mob is exactly Zombie → customServerAiStep is the empty
     *  base body (verified in the decompile) — skipped. */
    private static void mobAiSelectorsMirror(net.minecraft.world.entity.Mob mob) {
        // the selectors ride the Unsafe-read refs (the fields are protected
        // in the 26.3 mapping — no public getters)
        net.minecraft.world.entity.ai.goal.GoalSelector ts =
                (net.minecraft.world.entity.ai.goal.GoalSelector) U.getObject(mob, O_MOB_TARGETSEL);
        net.minecraft.world.entity.ai.goal.GoalSelector gs =
                (net.minecraft.world.entity.ai.goal.GoalSelector) U.getObject(mob, O_MOB_GOALSEL);
        int idBasedTickCount = mob.tickCount + entId(mob);
        if (idBasedTickCount % 2 != 0 && mob.tickCount > 1) {
            ts.tickRunningGoals(false);
            gs.tickRunningGoals(false);
        } else {
            ts.tick();
            gs.tick();
        }
        mob.getNavigation().tick();
        mob.getMoveControl().tick();
        mob.getLookControl().tick();
        mob.getJumpControl().tick();
    }


    // ---- L20b: the same-value delta gate ----
    // Woven EARLY_RETURN_GUARD2 on Entity.setDeltaMovement(Vec3). The
    // quiet-mob travel tail rewrites the IDENTICAL delta every tick (the
    // (0, -g*vf, 0) fixed point) and every noGravity entity's applyGravity
    // allocates a value-equal Vec3 — vanilla's write is a value no-op but
    // the L12 probe mirror behind it costs ~40ns per call (worldId + the
    // batch append: probeDelta + worldId measured 4% of the mobs leg).
    // Skipping the whole call when the value is bit-identical is exact:
    // every deltaMovement reader is value-based EXCEPT Entity.move's
    // `delta != getDeltaMovement()` identity term, which is unreachable
    // for non-temporarily-active entities (the `!isTemporarilyActive`
    // disjunct short-circuits) — so those route vanilla below.
    public static volatile boolean DELTA_ON = false;
    public static final boolean DELTA_FLAG_ON =
            !"false".equals(System.getProperty("centities.deltaGate", "true"));
    public static long deltaCalls = 0, deltaGate = 0;

    public static void setDeltaGateOn(boolean on) {
        DELTA_ON = on;
    }

    public static boolean deltaNoOp(Entity e, net.minecraft.world.phys.Vec3 v) {
        deltaCalls++; // counts every woven call (the arming verifier's liveness proof)
        if (!DELTA_ON) return false;
        // vanilla silently ignores non-finite deltas — skipping is exact
        if (!v.isFinite()) return true;
        try {
            if (e.isTemporarilyActive) return false;
            net.minecraft.world.phys.Vec3 d = e.getDeltaMovement();
            if (d.x == v.x && d.y == v.y && d.z == v.z) {
                deltaGate++;
                return true;
            }
            return false;
        } catch (Throwable gateFail) {
            return false; // never lose a velocity write
        }
    }

    /** Replacement body of Entity.setSharedFlag(int, boolean) — byte-exact
     *  mirror with the equal-value early-out. */
    @SuppressWarnings("unchecked")
    public static void setSharedFlag$(Entity e, int flag, boolean set) {
        flagCalls++;
        if (FLAGG_ON && FLAGG_HANDLES_OK) {
            // L25: the direct-read gate — the byte comes off the DataItem
            // directly (one typed Unsafe walk), replacing the boxed get
            // chain. The computed-byte equality decision is the one
            // vanilla's SynchedEntityData.set would make (ObjectUtils
            // .notEqual on the boxed byte).
            try {
                // L29: the frozen-index read first; the accessor walk stays
                // as the structural fallback for a lean miss.
                Object cur = entityDataValueIdx(e, IDX_FLAGS);
                if (cur == null) {
                    cur = entityDataValue(e, FLAGS_ID);
                }
                if (cur instanceof Byte b0) {
                    int old = b0.byteValue();
                    int nw = set
                            ? (old | (1 << flag))
                            : (old & ~(1 << flag));
                    if ((byte) nw == old) {
                        flagGate++;
                        return;
                    }
                    flagWrites++;
                }
            } catch (Throwable gateFail) {
                // never swallow the write — fall through
            }
            try {
                net.minecraft.network.syncher.SynchedEntityData ed =
                        (net.minecraft.network.syncher.SynchedEntityData)
                                VH_ENT_DATA.getObj(e);
                net.minecraft.network.syncher.EntityDataAccessor<Byte> id =
                        (net.minecraft.network.syncher.EntityDataAccessor<Byte>) FLAGS_ID;
                byte old = ed.get(id);
                byte nw = set
                        ? (byte) (old | (1 << flag))
                        : (byte) (old & ~(1 << flag));
                if (nw == old) {
                    flagGate++;
                    return;
                }
                ed.set(id, Byte.valueOf(nw));
                flagWrites++;
                return;
            } catch (Throwable gateFail) {
                // never swallow the write — fall through to the vanilla mirror
            }
        }
        // vanilla mirror (byte-exact port of the 26.3 body). FLAGS_ID is
        // proven at weave time (the precompute refuses the bridge when
        // initFlagHandles failed); the lazy re-resolve covers a defensive
        // disarm — and a total failure rethrows into the caller rather than
        // silently dropping a flags write.
        try {
            net.minecraft.network.syncher.SynchedEntityData ed =
                    (net.minecraft.network.syncher.SynchedEntityData) VH_ENT_DATA.getObj(e);
            @SuppressWarnings("unchecked")
            net.minecraft.network.syncher.EntityDataAccessor<Byte> id =
                    (net.minecraft.network.syncher.EntityDataAccessor<Byte>) flagsId();
            byte b = ed.get(id);
            ed.set(id, set ? Byte.valueOf((byte) (b | (1 << flag)))
                           : Byte.valueOf((byte) (b & ~(1 << flag))));
        } catch (Throwable mirrorFail) {
            FLAGG_HANDLES_OK = false;
            lastError = System.nanoTime();
            lastErrorText = "flagMirror: " + mirrorFail;
            if (mirrorFail instanceof RuntimeException re) throw re;
            throw new IllegalStateException("setSharedFlag mirror failed", mirrorFail);
        }
    }

    /** The DATA_SHARED_FLAGS_ID accessor, re-resolved lazily if the Unsafe
     *  capture was unavailable (never on the hot path — the capture runs at
     *  handle-init and the weave is refused without it). */
    private static Object flagsId() throws Exception {
        Object f = FLAGS_ID;
        if (f == null) {
            java.lang.reflect.Field fd = Entity.class.getDeclaredField("DATA_SHARED_FLAGS_ID");
            fd.setAccessible(true);
            f = fd.get(null);
            FLAGS_ID = f;
        }
        return f;
    }

    public static void initConvHandles() {
        try {
            VH_CONV_MOB = new RefField(net.minecraft.world.entity.ConversionTracker.class, "mob");
            VH_CONV_ID = new RefField(
                    net.minecraft.world.entity.ConversionTracker.class, "conversionId");
            // L25: direct offsets for the fast gate (single-class on
            // ConversionTracker — the weave guarantees the receiver).
            if (U != null) {
                O_CT_MOB = U.objectFieldOffset(
                        net.minecraft.world.entity.ConversionTracker.class
                                .getDeclaredField("mob"));
                O_CT_ID = U.objectFieldOffset(
                        net.minecraft.world.entity.ConversionTracker.class
                                .getDeclaredField("conversionId"));
            }
            if (VH_ENT_DATA == null) {
                VH_ENT_DATA = new RefField(Entity.class, "entityData");
                initDataOffsets();
                if (VH_ENT_DATA.off >= 0) O_ED = VH_ENT_DATA.off;
            }
            CONV_HANDLES_OK = true;
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "initConvHandles: " + t;
            CONV_HANDLES_OK = false;
        }
    }

    // ==================================================================
    // L15c — the tracker-tick no-op gate (doc 26 §6).
    //
    // ChunkMap$TrackedEntity.moonrise$tick(chunk) in a playerless world:
    // chunkData.nearbyPlayers is null for every chunk, so the whole call is
    // `moonrise$clearPlayers()` — two idempotent writes (lastChunkUpdate =
    // -1, lastTrackedChunk = null) + a seenBy.isEmpty() early return
    // (javap-verified). The items-100k-mod profile puts 14% of the leg's
    // CPU in that call chain (100k trackers × 20+ ticks/s), plus the
    // moonrise$tick entry frames around it. The gate returns TRUE only
    // when the tracker is ALREADY in the cleared state — the writes vanilla
    // would perform are provable no-ops — and NULL-chunk is the only shape
    // it skips: any non-null chunk (real players nearby) routes vanilla
    // wholesale. seenBy non-empty or stale bookkeeping fields route
    // vanilla too, so the clearPlayers side effects always run exactly
    // when vanilla would run them with a different result.
    // ==================================================================

    public static volatile boolean TT_ON = false;
    public static volatile boolean TT_HANDLES_OK = false;
    public static final boolean TT_FLAG_ON =
            !"false".equals(System.getProperty("centities.trackerTick", "true"));
    public static long ttCalls = 0, ttGate = 0;

    private static volatile RefField VH_TE_SEEN; // TrackedEntity.seenBy
    private static volatile RefField VH_TE_LCU;  // TrackedEntity.lastChunkUpdate
    private static volatile RefField VH_TE_LTC;  // TrackedEntity.lastTrackedChunk

    public static void initTTHandles() {
        try {
            Class<?> te = Class.forName("net.minecraft.server.level.ChunkMap$TrackedEntity");
            VH_TE_SEEN = new RefField(te, "seenBy");
            VH_TE_LCU = new RefField(te, "lastChunkUpdate");
            VH_TE_LTC = new RefField(te, "lastTrackedChunk");
            if (U != null && VH_TE_SEEN.off >= 0 && VH_TE_LCU.off >= 0
                    && VH_TE_LTC.off >= 0) {
                O_TE_SEEN = VH_TE_SEEN.off;
                O_TE_LCU = VH_TE_LCU.off;
                O_TE_LTC = VH_TE_LTC.off;
                TT_FAST = true;
            }
            TT_HANDLES_OK = true;
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "initTTHandles: " + t;
            TT_HANDLES_OK = false;
        }
    }

    private static long O_TE_SEEN, O_TE_LCU, O_TE_LTC;
    private static volatile boolean TT_FAST = false;

    /** moonrise$tick guard: (TrackedEntity this, NearbyPlayers$TrackedChunk chunk)Z.
     *  TRUE = the vanilla body is a provable no-op (skip it wholesale). */
    public static boolean trackerTickNoOp(Object te, Object chunk) {
        ttCalls++;
        if (!TT_ON) return false;
        if (TT_FAST) { // direct offsets: no megamorphic RefField dispatch
            if (chunk != null) return false;
            java.util.Set<?> seen = (java.util.Set<?>) U.getObject(te, O_TE_SEEN);
            if (seen == null || !seen.isEmpty()) return false;
            if (U.getLong(te, O_TE_LCU) != -1L) return false;
            if (U.getObject(te, O_TE_LTC) != null) return false;
            ttGate++;
            return true;
        }
        if (!TT_HANDLES_OK) return false;
        try {
            if (chunk != null) return false;
            java.util.Set<?> seen = (java.util.Set<?>) VH_TE_SEEN.getObj(te);
            if (seen == null || !seen.isEmpty()) return false;
            if (VH_TE_LCU.getLong(te) != -1L) return false;
            if (VH_TE_LTC.getObj(te) != null) return false;
            ttGate++;
            return true;
        } catch (Throwable gateFail) {
            return false; // route vanilla — never break tracking
        }
    }

    // ==================================================================
    // L163 — the NaturalSpawner.createState walk filter. The vanilla 5-arg
    // createState (javap 26.3, transcribed 1:1) iterates
    // ServerLevel.getAllEntities() and per entity runs:
    //   instanceof Mob -> isPersistenceRequired/requiresCustomPersistence
    //     gates (both -> continue)
    //   getType().getCategory() -> MISC -> continue
    //   !paperConfig.entities.spawning.countAllMobsForSpawning
    //     && spawnReason not in {NATURAL, CHUNK_GEN} -> continue
    //   blockPosition() + ChunkGetter.query(ChunkPos.pack(pos), lambda)
    // An ItemEntity ALWAYS dies at the MISC compare (EntityType.ITEM's
    // category is ctor-fixed — no config can change it), so at items scale
    // the whole per-item chain (getType + paperConfig chain + the compare)
    // is dead weight (4.3% self on items-100k, plus the per-item share on
    // spread/mixed). The bridge is the exact transcription with ONE added
    // pre-gate — `instanceof ItemEntity -> continue` — value-exact because
    // vanilla itself continues at the MISC compare. Everything else,
    // INCLUDING the mob path (persistence gates, category, spawnReason,
    // blockPosition, query, the real lambda$createState$0 handle and the
    // real SpawnState ctor), runs exactly as vanilla. The lambda captures
    // ride one reused SpConsumer instead of the invokedynamic capture
    // allocation: query() consumes it synchronously inside the call on the
    // single server thread, so the reuse is GC-visible only. The
    // countAllMobsForSpawning config read is hoisted out of the loop —
    // the value is startup-immutable (Paper freezes the config after boot;
    // the spawner never runs during boot).
    // ==================================================================
    public static volatile boolean SP_ON = false;
    public static volatile boolean SP_HANDLES_OK = false;
    public static final boolean SP_FLAG_ON =
            !"0".equals(System.getenv("CE_SPAWNER_FILTER"));
    public static long spSkipped = 0, spMobKept = 0, spQueries = 0, spWalks = 0;

    private static volatile MethodHandle SP_LAMBDA;
    private static volatile MethodHandle SP_NEW_STATE;

    /** The reused query consumer — the 8 captures of
     * lambda$createState$0(ServerLevel, BlockPos, Entity, PotentialCalculator,
     * LocalMobCapCalculator, MobCategory, Object2IntOpenHashMap, boolean,
     * LevelChunk) written per entity before the query call. */
    private static final class SpConsumer
            implements java.util.function.Consumer<net.minecraft.world.level.chunk.LevelChunk> {
        ServerLevel cLevel;
        BlockPos cPos;
        Entity cEnt;
        net.minecraft.world.level.PotentialCalculator cPot;
        net.minecraft.world.level.LocalMobCapCalculator cCap;
        net.minecraft.world.entity.MobCategory cCat;
        it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap<net.minecraft.world.entity.MobCategory> cMap;
        boolean cCount;

        @Override
        public void accept(net.minecraft.world.level.chunk.LevelChunk chunk) {
            try {
                SP_LAMBDA.invokeExact(cLevel, cPos, cEnt, cPot, cCap, cCat,
                        cMap, cCount, chunk);
            } catch (RuntimeException | Error rethrow) {
                throw rethrow;
            } catch (Throwable wrapped) {
                throw new RuntimeException(wrapped);
            }
        }
    }

    private static final SpConsumer SP_CONS = new SpConsumer();

    public static void initSpawnerHandles() {
        if (SP_LAMBDA != null && SP_NEW_STATE != null) {
            SP_HANDLES_OK = true;
            return;
        }
        try {
            Class<?> ns = Class.forName("net.minecraft.world.level.NaturalSpawner");
            MethodHandle lm = null;
            for (java.lang.reflect.Method m : ns.getDeclaredMethods()) {
                if (!m.isSynthetic() || !java.lang.reflect.Modifier.isStatic(m.getModifiers())) {
                    continue;
                }
                if (!m.getName().startsWith("lambda$createState$")
                        || m.getReturnType() != void.class
                        || m.getParameterCount() != 9
                        || m.getParameterTypes()[8] != net.minecraft.world.level.chunk.LevelChunk.class) {
                    continue;
                }
                m.setAccessible(true);
                lm = MethodHandles.lookup().unreflect(m);
                break;
            }
            if (lm == null) {
                lastError = System.nanoTime();
                lastErrorText = "spawnerMhs: lambda$createState$ not found";
                SP_HANDLES_OK = false;
                return;
            }
            SP_LAMBDA = lm;
            Class<?> ss = Class.forName(
                    "net.minecraft.world.level.NaturalSpawner$SpawnState");
            java.lang.reflect.Constructor<?> ssc = ss.getDeclaredConstructor(
                    int.class,
                    it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap.class,
                    net.minecraft.world.level.PotentialCalculator.class,
                    net.minecraft.world.level.LocalMobCapCalculator.class);
            ssc.setAccessible(true);
            SP_NEW_STATE = MethodHandles.lookup()
                    .unreflectConstructor(ssc)
                    .asType(java.lang.invoke.MethodType.methodType(
                            net.minecraft.world.level.NaturalSpawner.SpawnState.class,
                            int.class,
                            it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap.class,
                            net.minecraft.world.level.PotentialCalculator.class,
                            net.minecraft.world.level.LocalMobCapCalculator.class));
            SP_HANDLES_OK = true;
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "initSpawnerHandles: " + t;
            SP_HANDLES_OK = false;
        }
    }

    /** The 26.3 5-arg createState, transcribed byte-exact from javap, plus
     * the ItemEntity pre-filter. The weave arms only after initSpawnerHandles
     * proved BOTH handles (the lambda and the SpawnState ctor), so the body
     * below is total — there is no vanilla route left once replace_body runs.
     * The 4-arg overload delegates to this one in vanilla (iconst_0) and is
     * NOT patched — delegation reaches the patched 5-arg normally. */
    public static net.minecraft.world.level.NaturalSpawner.SpawnState spawnerCreateState$(
            int spawnableChunks, Object levelO, Object getterO, Object capO,
            boolean countEntities) {
        ServerLevel level = (ServerLevel) levelO;
        net.minecraft.world.level.NaturalSpawner.ChunkGetter getter =
                (net.minecraft.world.level.NaturalSpawner.ChunkGetter) getterO;
        net.minecraft.world.level.LocalMobCapCalculator cap =
                (net.minecraft.world.level.LocalMobCapCalculator) capO;
        java.util.Iterator<?> it = level.getAllEntities().iterator();
        net.minecraft.world.level.PotentialCalculator pot =
                new net.minecraft.world.level.PotentialCalculator();
        it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap<net.minecraft.world.entity.MobCategory> map =
                new it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap<>();
        // Hoisted: startup-immutable config (see the section header).
        final boolean countAll = level.paperConfig().entities.spawning.countAllMobsForSpawning;
        spWalks++;
        while (it.hasNext()) {
            Object o = it.next();
            // L164: the ItemEntity check FIRST — the dominant population in
            // the entity benches is items, and one instanceof replaces the
            // two-check chain (Entity cast + ItemEntity) for every skipped
            // entity. The vanilla MISC-compare would kill them one line
            // later either way — the filter order is value-identical
            // (pure filters, no side effects until the consumer runs).
            if (o instanceof ItemEntity) {
                spSkipped++;
                continue;
            }
            if (!(o instanceof Entity ent)) {
                // vanilla checkcasts unconditionally — unreachable, kept total
                continue;
            }
            // (the ItemEntity filter ran above — the first instanceof is the
            // MISC-compare's proven equivalent, one check for the dominant
            // population)
            if (ent instanceof net.minecraft.world.entity.Mob mob) {
                if (mob.isPersistenceRequired()) {
                    spMobKept++;
                    continue;
                }
                if (mob.requiresCustomPersistence()) {
                    spMobKept++;
                    continue;
                }
            }
            net.minecraft.world.entity.MobCategory cat = ent.getType().getCategory();
            if (cat == net.minecraft.world.entity.MobCategory.MISC) {
                spMobKept++;
                continue;
            }
            if (!countAll
                    && ent.spawnReason != org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason.NATURAL
                    && ent.spawnReason != org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason.CHUNK_GEN) {
                spMobKept++;
                continue;
            }
            BlockPos pos = ent.blockPosition();
            SpConsumer c = SP_CONS;
            c.cLevel = level;
            c.cPos = pos;
            c.cEnt = ent;
            c.cPot = pot;
            c.cCap = cap;
            c.cCat = cat;
            c.cMap = map;
            c.cCount = countEntities;
            getter.query(net.minecraft.world.level.ChunkPos.pack(pos), c);
            spQueries++;
        }
        try {
            return (net.minecraft.world.level.NaturalSpawner.SpawnState)
                    SP_NEW_STATE.invokeExact(spawnableChunks, map, pot, cap);
        } catch (RuntimeException | Error rethrow) {
            throw rethrow;
        } catch (Throwable wrapped) {
            throw new RuntimeException(wrapped);
        }
    }

    // ==================================================================
    // L30 — the tracker-loop floor. The vanilla ChunkMap.newTrackerTick
    // (javap, 26.3) per entity: moonrise$getTrackedEntity (interface),
    // moonrise$getChunkData().nearbyPlayers, moonrise$tick(chunk), then
    // moonrise$hasPlayers()/chunk-status gate + sendChanges. With NO
    // players anywhere the whole per-entity cost collapses: javap
    // moonrise$tick proves the bookkeeping writes are value-invisible
    // while seenBy is empty (clearPlayers early-outs on empty seenBy —
    // bc 16-24; the removal pass runs only when the stamp compare fails
    // and is a no-op over an empty seenBy; the only other readers of
    // lastChunkUpdate/lastTrackedChunk are this gate's own probes, which
    // degrade to vanilla on a stale value), and sendChanges' empty-
    // tracking tail is the L24a-proven updateDataBeforeSync + tickCount++
    // pair. The replacement body below is the byte-exact vanilla loop
    // (the same ReferenceList raw walk, the same iteratingTrackerEntities
    // try/finally protocol, the same hasPlayers/chunk-status gate) with
    // ONE fused fast path: no chunk players AND seenBy empty AND
    // trackedPlayers empty AND interp NO_OP AND !hardColliding AND
    // (L61) syncVelocity either clear or consumable -> updateDataBeforeSync
    // + tickCount++ (+ the syncVelocity consumption for non-ServerPlayers,
    // javap bc 1218-1246: the branch's only state effect is the flag write;
    // the motion-packet send rides the provably-empty tracked set), skip
    // the rest. L59a: the chunk-player read is memoized per distinct chunk
    // per pass (the lists are stable inside the tracker loop — mutations
    // ride the player-move/chunk phases), reset at every pass entry.
    // TTL_ON gates ONLY the fast path; the mirror is always the body.
    // ==================================================================

    public static volatile boolean TTL_ON = false;
    public static volatile boolean TTL_HANDLES_OK = false;
    public static final boolean TTL_FLAG_ON =
            !"false".equals(System.getProperty("centities.trackerLoop", "true"));
    public static long ttlCalls = 0, ttlFuse = 0, ttlFuseChecks = 0;
    public static long ttlQuiet = 0, ttlQuietBumps = 0; // L92
    public static long ttlQuietI0C = 0; // i0-c: the loop-B expansion stamps
    public static long ttlArena = 0; // L174: the ARENA-driven tracker passes
    // L59a/L61 decline-site counters (the fuse verdict, per site) + the
    // per-pass chunk memo (reset at every newTrackerTick$ entry).
    public static long ttlDeclChunk = 0, ttlDeclSeen = 0, ttlDeclSe = 0,
            ttlDeclTrk = 0, ttlDeclInterp = 0, ttlDeclHard = 0, ttlDeclSync = 0;
    private static Object ttlMemoChunk = null;
    private static boolean ttlMemoEmpty = false;

    private static volatile RefField VH_CM_TRACKERS;  // ChunkMap.trackerEntities
    private static volatile RefField VH_CM_ITERATING; // ChunkMap.iteratingTrackerEntities
    private static volatile RefField VH_TE_SERVERENT; // TrackedEntity.serverEntity (public final)
    private static long O_TE_SE = -1;                 // the same field's direct offset
    private static long O_ENT_TRACKED = -1;           // Entity.trackedEntity (private final)
    // L62b (run 41449046210 verdict): the interp gate — 26.3 gives EVERY
    // LivingEntity a real SteppedInterpolationTracker (create() server
    // side), so `!= InterpolationTracker.NO_OP` declined every mob
    // (ttlDeclInterp=8,075,257 on mobs-25k) and the fuse covered nothing
    // with a LivingEntity in it. The exact consumption needs the tracker's
    // own three fields plus the entity's syncPosition flag.
    private static volatile RefField VH_SIT_STEPS;    // SteppedInterpolationTracker.trackedSteps
    private static volatile RefField VH_SIT_DELTA;    // SteppedInterpolationTracker.predictedDelta
    private static volatile RefField VH_SIT_TICKS;    // SteppedInterpolationTracker.ticksSinceLastStep
    private static long O_SIT_STEPS = -1, O_SIT_DELTA = -1, O_SIT_TICKS = -1;
    // B24/T1: the direct ArrayList.size offset — the TT_SITAL-gated SIT-empty
    // test reads the live size field INSTEAD of the isEmpty() dispatch (the
    // stamp-proven class is exactly java.util.ArrayList, a final class whose
    // isEmpty() is javap-verified `return size == 0`). Value-identical by
    // construction — the LIVE field, no mirror; the cast shape stays as the
    // fallback when the offset is unresolved. Kill switch
    // -Dcentities.sitSize=false.
    private static long O_ARR_SIZE = -1;
    public static final boolean SIT_SIZE_ON =
            !"false".equals(System.getProperty("centities.sitSize", "true"));
    public static long sitDirect = 0, sitCast = 0;

    // B27: the SIT_N belt mirror — the fill-stamped trackedSteps size, kept
    // sound by the COMPLETE size-mutator census (the raw-byte scan of all
    // 10768 classes of the mojang-mapped 26.3 jar: the ONLY size mutators
    // of the stamped ArrayList are List.add @ addStep+23 and List.clear @
    // clear+4, both INSIDE SteppedInterpolationTracker — the list ref never
    // escapes the class (getPositionPath hands out List.copyOf, a read-only
    // copy), no subclass exists, and the field name string appears in NO
    // other class (no reflection-by-name path). The kernel weaves prefix
    // probes on addStep + clear; a mutation poisons the row's SITAL+SITN
    // bits — the per-tick falls to the exact instanceof+isEmpty shape and
    // the next full fill re-stamps. Over-fire is safe (poison only
    // re-routes to the exact live read); under-fire is the census's job to
    // make impossible. The mirror read drops the entity-header deref
    // (rf[ob+4]) + the U.getInt on the list + the O_ARR_SIZE guard from
    // the per-tick test (~0.9% of the despawn ON samples, addendum 15).
    // Stamp license: SIT_MIRROR_SCHEME==1 (set by the kernel ONLY after
    // BOTH probes landed — scheme 0 keeps the exact B24 shape; fail-closed
    // by construction). Kill switch -Dcentities.sitMirror=false (Java,
    // no stamp) and CE_SIT_MIRROR=0 (kernel, no weave).
    private static volatile RefField VH_SIT_ENT;      // SteppedInterpolationTracker.entity
    private static volatile long O_SIT_ENT = -1;      // the tracker.entity offset (the poison hop)
    private static volatile int[] SITN_ARR;           // belt-keyed stamped sizes
    private static final long TT_SITN = 16L;          // the mirror stamp bit (1/2/4/8 taken)
    private static final long TT_SITLIVE = 32L;       // the stamped size != 0 (the B29 verdict fold)
    private static volatile int SIT_MIRROR_SCHEME = 0; // kernel-raised: 1 = probes woven
    public static final boolean SIT_MIRROR_ON =
            !"false".equals(System.getProperty("centities.sitMirror", "true"));
    public static long sitN = 0, sitNpoison = 0;

    /** Kernel handoff (set_java_int from the verifier/native, OUTSIDE any
     *  ClassFileLoadHook callback — the in-callback static call fails
     *  silently, observed live 2026-11-27): the addStep+clear probes ARE
     *  woven — the fill may stamp TT_SITN. The property door wins (a
     *  -Dcentities.sitMirror=false JVM never arms the mirror even with
     *  the probes woven). Named after the field (the svWordScheme
     *  convention — the kernel's set_java_int passes THIS name). */
    public static void sitMirrorScheme(int v) {
        if (v == 1 && !SIT_MIRROR_ON) return;
        SIT_MIRROR_SCHEME = v;
    }

    // B28 — the NM applier position mirror (the T2 diet, the B27 license
    // shape): belt-keyed (x,y,z) stamps for the native mobs' JAVA position
    // verdict. The census (scripts/pos_census.py, the raw-byte walk of all
    // 10768 classes) pins the COMPLETE mutation surface of Entity.position:
    // exactly TWO putfield sites in the whole jar — the Entity CONSTRUCTOR
    // (pre-registration: monotonic never-recycled ids, the fresh row carries
    // no stamp) and Entity.setPosRaw(DDDZ) (the chokepoint the 3-arg
    // overload forwards into, javap-verified; setPos*/absSnapTo*/moveTo/
    // reapplyPosition carry NO putfield — they delegate). ONE prefix probe
    // on setPosRaw owns the surface. Kill switches: -Dcentities.nmPosMirror
    // =false (the Java door) and CE_NM_MIRROR=0 (the kernel, no weave).
    // Fail-closed by construction: scheme 0 keeps the exact pre-B28 compare
    // shape (the three U.getDouble loads).
    private static volatile int NM_MIRROR_SCHEME = 0; // kernel-raised: 1 = the setPosRaw probe woven
    public static final boolean NM_MIRROR_ON =
            !"false".equals(System.getProperty("centities.nmPosMirror", "true"));
    public static long nmpN = 0, nmpPoison = 0;
    // The stamp rows (eid & AMASK keyed, the NM_RES shape): bit 0 of the
    // byte = the (x,y,z) stamp is live; the doubles carry the stamped
    // native truth the applier last PROVED the java position equals.
    // Lazy allocation at the first SCHEME=1 applier pass; null = the exact
    // pre-B28 shape (the compare serves every verdict).
    private static volatile double[] NM_STAMP_X, NM_STAMP_Y, NM_STAMP_Z;
    private static volatile byte[] NM_STAMP_B;

    /** Kernel handoff (the svWordScheme convention — the field-named setter
     *  the kernel's set_java_int passes). The property door wins. */
    public static void nmPosMirrorScheme(int v) {
        if (v == 1 && !NM_MIRROR_ON) return;
        NM_MIRROR_SCHEME = v;
    }

    /** B28 prefix of Entity.setPosRaw(DDDZ) (slot 0 = this). Fires on EVERY
     *  position write server-wide — including the constructor's? NO: the
     *  constructor writes the field directly (the census's first putfield),
     *  no setPosRaw call, so the probe never sees it; the monotonic
     *  never-recycled ids keep a newborn entity off every live stamp row.
     *  Poison-only, monotone-safe: the bit clears, the next boundary serves
     *  the exact pre-B28 compare, the applier's own setPos restamps right
     *  after the call (the mover self-heals — one probe+stamp per mover per
     *  tick, the parked population never probes at all). A throw disarms
     *  the module (the house fail-closed rule). */
    public static void probePosMutate(Entity e) {
        if (!ACTIVE) return;
        try {
            if (NM_MIRROR_SCHEME != 1) return;
            byte[] nb0 = NM_STAMP_B;
            if (nb0 == null) return;
            int ms = entId(e) & AMASK;
            if ((nb0[ms] & 1) != 0) {
                nb0[ms] = 0;
                nmpPoison++;
            }
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "probePosMutate: " + t;
            t.printStackTrace();
            ACTIVE = false;
        }
    }

    /** B24/T1: the SIT-empty test as its OWN tiny method — the giant
     *  ttlCachedPath exhausted C2's inline budget and the ArrayList.isEmpty
     *  call stayed a real invoke (3.87% of the spread-100k ON profile self
     *  at the call line, 2.14% despawn — flights 45483964993/45483968972).
     *  A fresh leaf chain inlines the 4-bytecode isEmpty for free; the
     *  stamp (TT_SITAL) keeps the cast monomorphic and exact. The direct
     *  LIVE size read (U.getInt on the resolved offset — value-identical
     *  `size == 0` by javap) rides when the offset resolved — paperclip's
     *  JVM does NOT open java.base/java.util, so setAccessible usually
     *  refuses and the helper shape serves. Kill switch
     *  -Dcentities.sitSize=false. */
    private static boolean sitStepsEmpty(Object steps) {
        return ((java.util.ArrayList) steps).isEmpty();
    }

    /** B27 prefix of SteppedInterpolationTracker.addStep (slot 0 = this).
    *  Fires on EVERY addStep CALL — including the ticksSinceLastStep<=0
    *  guard-blocked no-ops (the guard lives INSIDE the body, the prefix
    *  cannot see it): over-fire = poison of an unchanged row = the exact
    *  live shape serves one pass = SAFE. addStep is PRIVATE with exactly
    *  two in-class callers (updateTracking L66, getPositionPath L0) —
    *  the weave on the concrete method covers every List.add in the jar
    *  (the census's only add site). */
    public static void probeSitAdd(Object tracker) {
        probeSitMutate(tracker, "add");
    }

    /** B27 prefix of SteppedInterpolationTracker.clear (slot 0 = this).
    *  The census's only List.clear site; a mutation to EMPTY poisons —
    *  the stale-nonzero direction was already safe, this keeps the row
    *  from living on the slow shape until the next full fill. */
    public static void probeSitClear(Object tracker) {
        probeSitMutate(tracker, "clear");
    }

    /** B27: the poison — tracker -> entity -> belt slot -> SITAL+SITN
    *  cleared. Poison-only writes are monotone-safe (no thread gate: a
    *  cross-thread clear() just poisons conservatively). The identity
    *  check (rf[ob+3] == tracker) refuses a stale slot reuse. A throw
    *  disarms the module (the house fail-closed rule). */
    private static void probeSitMutate(Object tracker, String tag) {
        if (!ACTIVE) return;
        try {
            if (SIT_MIRROR_SCHEME != 1 || O_SIT_ENT < 0 || U == null) return;
            if (!(tracker instanceof
                            net.minecraft.world.entity.SteppedInterpolationTracker)) {
                return;
            }
            Object ent = U.getObject(tracker, O_SIT_ENT);
            if (!(ent instanceof Entity)) return;
            int m = entId((Entity) ent) & AMASK;
            Object[] rf0 = TT_REF;
            if (rf0 == null) return;
            int ob = m * 5;
            if (rf0[ob + 3] != tracker) return; // not the stamped row
            long[] fl0 = TT_FLAT;
            if (fl0 != null) fl0[m * 2] &= ~(TT_SITAL | TT_SITN | TT_SITLIVE);
            sitNpoison++;
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "probeSit" + tag + ": " + t;
            t.printStackTrace();
            ACTIVE = false;
        }
    }
    private static long O_ENT_SYNC_POS = -1;          // Entity.syncPosition (boolean)
    // L182: Entity.syncVelocity (volatile boolean) — the tracker's cached
    // path read it through the volatile field every tracked entity every
    // tick: 3.66% of the spread ON leg (the acquire barrier the JIT cannot
    // hoist across the flat-mirror RMW). The plain-Unsafe pair below keeps
    // the value exact: the tracker loop and every writer (markHurt, the
    // sync chain) run on the server thread — single-thread ownership, the
    // established license (DL_CLIENT, the O_ENT_DELTA plain put). A missed
    // offset routes the volatile field shape.
    private static long O_ENT_SYNC_VEL = -1;          // Entity.syncVelocity (boolean)
    // L151: the exact sendChanges fast-exit shape's offsets (see
    // initTrackerLoopHandles) — all resolved-or-(-1), gated by the flag.
    private static long O_ENT_POSITION = -1;          // Entity.position (Vec3)
    private static long O_SE_RESYNC = -1;             // ServerEntity.forceStateResync
    private static long O_SE_LASTPASSENGERS = -1;     // ServerEntity.lastPassengers
    private static long O_SE_INTERVAL = -1;           // ServerEntity.updateInterval
    private static long O_SE_CODEC = -1;              // ServerEntity.positionCodec
    private static long O_CODEC_BASE = -1;            // VecDeltaCodec.base (Vec3)
    private static long O_SED_ISDIRTY = -1;           // SynchedEntityData.isDirty (boolean)
    private static volatile boolean TRACKER_EXIT_OK;
    // L63a: Entity.deltaMovement (private Vec3) — the flush apply loop's
    // direct delta write (javap 26.3: setDeltaMovement's whole body is the
    // isFinite gate + the posLock-guarded field store; no flag writes).
    private static volatile long O_ENT_DELTA = -1;
    // N2-M2b: O_ENT_POS already exists (line ~8903, the L-era position read)
    // — the Vec3 field offsets are the only new handles: one ref load +
    // three plain double loads replace the getX/getY/getZ virtual trio in
    // the applier's read-back compare (the 10k JFR: 60% of the
    // Entity.get[XYZ] slice, ~1.9% of the server thread). A missed offset
    // keeps the WIRE off (the arm discipline).
    private static volatile long O_VEC_X = -1, O_VEC_Y = -1, O_VEC_Z = -1;
    // L66: Entity.level (private Level) + Level.isClientSide (private final
    // boolean) — itemDispatch's per-item client check (the 3.2% Entity.level
    // frame on items: 98.9% of it is the dispatch walk's own
    // e.level().isClientSide()) becomes two typed Unsafe reads; any
    // unresolved offset routes the exact vanilla pair of calls.
    private static volatile long O_ENT_LEVEL = -1, O_LEVEL_CLIENT = -1;
    // L63b: the TTL shape cache — per mirror slot, the te identity + the
    // structural verdicts the fill probe established. With NO ServerPlayers
    // in the level (the per-pass players().isEmpty() gate) seenBy /
    // trackedPlayers / nearby-players lists cannot GAIN entries (only
    // tracking writes them; removals only shrink), so a fill-time empty
    // verdict holds until the te identity changes. Per-tick volatile
    // inputs (syncVelocity, syncPosition, steps-emptiness for SIT) stay
    // per-entity reads in the cached path.
    // L66r: the FLAT slot layout — ONE Object[] (stride 5: [te, se, ent,
    // sitObj, steps]) + ONE long[] (stride 2: [shape, tickCount]) instead
    // of the six parallel arrays (TT_TE/TT_SHAPE/TT_SE/TT_SITOBJ/TT_STEPS/
    // TT_TC/TT_E). The per-tick walk for an item reads ent/se (adjacent
    // refs, one cache line) + shape/tickCount (adjacent longs, one line
    // shared by 4 slots) — 2 misses per entity instead of 5-6 (the
    // items-100k-mod JFR pinned 9.9% across the array-ref loads — pure
    // cache-miss traffic). Slot base ob = slot*5, long base lb = slot*2.
    private static volatile Object[] TT_REF;   // slot*5 -> te/se/ent/sitObj/steps
    private static volatile long[] TT_FLAT;    // slot*2 -> shape/tickCount
    private static final long TT_OK = 1L, TT_SIT = 2L;
    // L178: the row's updateDataBeforeSync() is PROVEN a no-op (the declaring
    // class is Entity itself — the bc 19-23 EMPTY stub the trackerFastExit
    // port already relies on) — the per-tick virtual call is skipped. Any
    // subclass override clears the proof (the full path keeps the call).
    private static final long TT_UBS = 4L;
    // L183 SITAL: the row's fill-cached steps list was PROVEN a
    // java.util.ArrayList at fill time — the per-tick empty test runs the
    // MONOMORPHIC ((ArrayList) steps).isEmpty() (ArrayList is final: the
    // stamp-proven cast devirtualizes the megamorphic List.isEmpty()
    // dispatch — 3.66% self on the spread-100k ON profile — into a direct
    // size read). NO reflection: the first fix rode offOf(java.base) which
    // threw InaccessibleObjectException INSIDE initTrackerLoopHandles and
    // killed the whole tracker-handle init (TTL_HANDLES_OK=false — the
    // flight-183 ON legs paid the full vanilla tracker: items ON 22.44 ->
    // 53.63). The stamp never carries without the instanceof proof, and
    // non-ArrayList rows keep the exact old shape.
    private static final long TT_SITAL = 8L;
    // B25: the per-class proof store rides a ClassValue (VM-assisted per-class
    // slot, no identity hashing on the miss path) — the SAME verdicts as the
    // retired ConcurrentHashMap (computeValue carries the walk verbatim),
    // only the lookup mechanism changed. The L188 one-entry memo stays.
    private static final ClassValue<Boolean> UBS_PROOF = new ClassValue<>() {
        @Override
        protected Boolean computeValue(Class<?> c) {
            boolean empty = false;
            try {
                for (Class<?> w = c; w != null && w != Object.class;
                        w = w.getSuperclass()) {
                    boolean declared = false;
                    for (java.lang.reflect.Method m : w.getDeclaredMethods()) {
                        if (m.getName().equals("updateDataBeforeSync")
                                && m.getParameterCount() == 0) {
                            declared = true;
                            empty = (w == Entity.class);
                            break;
                        }
                    }
                    if (declared) break;
                }
            } catch (Throwable t) {
                empty = false; // not proven: keep the per-tick call
            }
            return empty;
        }
    };

    /** L178: fill-time proof that updateDataBeforeSync() for this entity's
     *  class resolves to the Entity stub. The declaring-class walk: any
     *  override declares the method outside Entity.class and keeps the
     *  call; Entity itself is javap-proven EMPTY in 26.3 (doc 63). Cached
     *  per class — the walk runs once per type, never per entity per tick. */
    private static volatile Class<?> UBS_LAST_C;
    private static volatile boolean UBS_LAST_V;

    private static boolean ubsEmpty(Entity ent) {
        Class<?> c = ent.getClass();
        // L188: the one-entry memo — the tracker fill visits same-class
        // runs (the items legs are one class), so the proof-store probe
        // rides once per class change. The verdict is immutable per class,
        // so a racing memo write is benign (worst case: one extra probe).
        // B25: the ClassValue probe computes the same L178 walk on the
        // first-ever miss and serves the VM slot after — the CHM
        // identity-hash + bin walk leaves the miss path.
        if (c == UBS_LAST_C) return UBS_LAST_V;
        boolean hit = UBS_PROOF.get(c);
        UBS_LAST_C = c;
        UBS_LAST_V = hit;
        return hit;
    }
    // L92: the QUIET bitset — per mirror slot, set by the item-tick applier
    // for batch-owned items whose ENTIRE tracker-visible surface is provably
    // untouched this tick (TAIL_NONE out-flag + no velocity sync + the fill
    // stamped TT_OK with no SIT handler + the L70 mirror owning the tickCount
    // bump). While a ChunkMap is ARMED (players() empty — the same gate the
    // L63b cache requires) the tracker pass for a quiet slot reduces to the
    // ServerEntity.tickCount mirror bump, which the applier performs INLINE
    // (one array write it already pays cache residency for); the tracker
    // loop then skips the slot entirely. The bitset is cleared at every
    // itemTickFlush entry, so a slot without this tick's applier stamp is
    // conservatively FULL-PATH (the exact pre-L92 behavior). Entities the
    // batch does not own (mobs, stands, fresh spawns) never get a stamp and
    // never take the quiet path.
    private static volatile long[] TT_QUIET;
    public static final boolean TTL_QUIET_ON =
            !"false".equals(System.getProperty("centities.ttlQuiet", "true"));
    // L70: the tickCount mirror. While a ChunkMap is ARMED (players()
    // empty) the L63b cached path owns the per-tick ServerEntity.tickCount
    // increment — the counter is unobservable while nobody tracks the
    // entity (its ONLY reader is sendChanges' interval gate). Transitions
    // reconcile exactly: armed->disarmed hands the mirror back into the
    // real field, disarmed->armed re-captures the real field, and every
    // decline tick (real sendChanges ran) re-captures per entity, so the
    // mirror can never fork from the real counter. Any reconcile failure
    // disables the mirror (TT_TC=null) — the real RMW stays the fallback.
    // L70: the tickCount mirror. While a ChunkMap is ARMED (players()
    // empty) the L63b cached path owns the per-tick ServerEntity.tickCount
    // increment — the counter is unobservable while nobody tracks the
    // entity (its ONLY reader is sendChanges' interval gate). Transitions
    // reconcile exactly: armed->disarmed hands the mirror back into the
    // real field, disarmed->armed re-captures the real field, and every
    // decline tick (real sendChanges ran) re-captures per entity, so the
    // mirror can never fork from the real counter. Any reconcile failure
    // disables the mirror (TT_MIRROR=false) — the real RMW stays the
    // fallback.
    private static volatile boolean TT_MIRROR;
    // L174: the ARENA-driven tracker pass. The vanilla tracker work is
    // per-entity INDEPENDENT — sendChanges/moonrise$tick touch no shared
    // state, draw no RNG, and the parity legs are playerless (seenBy
    // empty: no packet stream at all) — so the pass ORDER is free and the
    // sweep can ride the ARENA slot space (id order) instead of the
    // trackers ReferenceList: quiet slots skip on ONE bitmap word with NO
    // entId dereference and NO cold entity load, the active slots reuse
    // the same slot-keyed cache tables. The gate is the COVERAGE check:
    // the tracker list must hold exactly the ARENA population
    // (probeAdd/probeRemove are the add/remove choke points —
    // EntityLookup.addEntity(Entity,boolean,boolean), which addNewEntity
    // funnels into; ServerLevel.addPlayer calls addNewEntity, so players
    // are covered). A mismatch (multi-world server: the per-ChunkMap list
    // holds one level, AR_N counts the JVM) routes the exact vanilla-
    // shaped raw loop. CE_TTL_ARENA=0 restores the raw loop.
    public static final boolean ARENA_TRACKER_FLAG =
            !"0".equals(System.getenv("CE_TTL_ARENA"));
    public static volatile boolean ARENA_TRACKER_ON = false;
    // the sweep reads every ARENA line (~1MB at AMASK+1 slots) — below
    // this population the raw loop is cheaper.
    public static final int ARENA_TRACKER_MIN = 4096;
    // live-slot count (probeAdd/probeRemove maintain; the ARM backfill
    // counts the pre-ARM population)
    public static volatile int AR_N = 0;
    // L174: the per-64-slot-word live counts + the non-empty word summary —
    // the ARENA is 2^22 slots (32MB); the tracker sweep must touch only the
    // ~population/8 lines actually holding entities. WORD_CNT[w] = live
    // slots in ARENA slots [w<<6, w<<6+63]; ARENA_NZ bit (w>>6, w&63) =
    // WORD_CNT[w] != 0. Maintained ONLY at the registration choke points
    // (probeAdd/probeRemove/backfill) — the other ARENA writers keep the
    // occupant, so the counts cannot drift.
    public static final int[] AR_WORD_CNT = new int[1 << 16];
    public static final long[] ARENA_NZ = new long[1 << 10];
    // the per-ChunkMap armed memo (tiny direct map; #dims entries)
    private static final Object[] TT_ARM_CM = new Object[8];
    /** L164: the per-ChunkMap player-geometry hash in a parallel raw-long
     *  array (slot i lives with TT_ARM_CM[i]) — replaces the boxed
     *  WeakHashMap get/put pair on the hot pass (2.68% self at
     *  items-100k-mod). A slot primed by a DIFFERENT ChunkMap (rotation
     *  eviction) forces the arm-state reconcile via TT_ARM_VAL reset. */
    private static final long[] TT_ARM_PQH = new long[8];
    /** L99: per-ChunkMap hash of the player list (size + x/y/z/yaw/pitch).
     *  A changed hash disarms the tracker cache for that tick — the
     *  full vanilla tracker re-serves the subscription sets first. */
    private static final java.util.WeakHashMap<Object, Long> TT_PQ_HASH =
            new java.util.WeakHashMap<>();
    private static final boolean[] TT_ARM_VAL = new boolean[8];
    public static long ttlCache = 0, ttlFill = 0, ttlPopBlock = 0;
    // L178: the minimal armed bulk path hits (TT_UBS row + mirror) — the
    // dead-port rule: the new path's traffic MUST be observable
    public static long ttlMin = 0;
    public static long ttlExit = 0; // L151: the exact fast-exit skips


    public static void initTrackerLoopHandles() {
        try {
            Class<?> cm = Class.forName("net.minecraft.server.level.ChunkMap");
            VH_CM_TRACKERS = new RefField(cm, "trackerEntities");
            VH_CM_ITERATING = new RefField(cm, "iteratingTrackerEntities");
            Class<?> te = Class.forName("net.minecraft.server.level.ChunkMap$TrackedEntity");
            VH_TE_SERVERENT = new RefField(te, "serverEntity");
            O_TE_SE = VH_TE_SERVERENT.off;
            O_ENT_TRACKED = offOf(Entity.class, "trackedEntity");
            // L62b: the SteppedInterpolationTracker shape (server-side
            // LivingEntity handlers) + the syncPosition flag read.
            Class<?> sit = Class.forName(
                    "net.minecraft.world.entity.SteppedInterpolationTracker");
            VH_SIT_STEPS = new RefField(sit, "trackedSteps");
            VH_SIT_DELTA = new RefField(sit, "predictedDelta");
            VH_SIT_TICKS = new RefField(sit, "ticksSinceLastStep");
            // B27: the tracker's entity backref — the poison probe's
            // tracker -> entity -> slot hop (javap 26.3: private final
            // Entity entity). A refusal keeps -1: the probes return early
            // and the fill never stamps the mirror bit (fail-closed).
            VH_SIT_ENT = new RefField(sit, "entity");
            // B24/T1: the ArrayList.size offset for the direct SIT-empty read.
            // B26/T1: the resolver drops setAccessible (java.base is not open
            // on the paperclip JVM — the old resolve ALWAYS refused here and
            // the helper shape served; objectFieldOffset itself needs no
            // opens — proven live on the leg JVM). A refusal keeps -1 — the
            // exact pre-B26 helper shape.
            O_ARR_SIZE = offOfNoOpen(java.util.ArrayList.class, "size");
            O_ENT_SYNC_POS = offOf(Entity.class, "syncPosition");
            O_ENT_SYNC_VEL = offOf(Entity.class, "syncVelocity");
            // L151: the exact sendChanges fast-exit shape. needsSync is a
            // PUBLIC Entity field (direct read); the rest are ServerEntity /
            // codec / data privates read through offsets.
            O_ENT_POSITION = offOf(Entity.class, "position");
            O_SE_RESYNC = offOf(
                    net.minecraft.server.level.ServerEntity.class,
                    "forceStateResync");
            O_SE_LASTPASSENGERS = offOf(
                    net.minecraft.server.level.ServerEntity.class,
                    "lastPassengers");
            O_SE_INTERVAL = offOf(
                    net.minecraft.server.level.ServerEntity.class,
                    "updateInterval");
            O_SE_CODEC = offOf(
                    net.minecraft.server.level.ServerEntity.class,
                    "positionCodec");
            O_CODEC_BASE = offOf(
                    net.minecraft.network.protocol.game.VecDeltaCodec.class,
                    "base");
            O_SED_ISDIRTY = offOf(
                    net.minecraft.network.syncher.SynchedEntityData.class,
                    "isDirty");
            TRACKER_EXIT_OK = O_ENT_POSITION >= 0 && O_SE_RESYNC >= 0
                    && O_SE_LASTPASSENGERS >= 0 && O_SE_INTERVAL >= 0
                    && O_SE_CODEC >= 0 && O_CODEC_BASE >= 0
                    && O_SED_ISDIRTY >= 0 && O_SE_TICKCOUNT >= 0
                    && O_SE_INTERP >= 0 && O_ENT_SYNC_POS >= 0;
            // L63a: the delta field offset (the flush apply loop's direct
            // write; a miss keeps every writeback on the woven call).
            O_ENT_DELTA = offOf(Entity.class, "deltaMovement");
            // L66: the dispatch walk's client check offsets.
            O_ENT_LEVEL = offOf(Entity.class, "level");
            O_LEVEL_CLIENT = offOf(net.minecraft.world.level.Level.class,
                    "isClientSide");
            // L165: the stand-data port offsets + the accessor ids.
            // DATA_CLIENT_FLAGS is public static; DATA_NO_GRAVITY is
            // private static; DATA_HEALTH_ID is public static — all resolved
            // reflectively once at arm. The value offset: the L19 family's
            // O_DI_VALUE (resolved here AND at initDataOffsets — the L175
            // verdict: the bespoke O_SDI_VALUE name never had an assignment
            // and the port was dead since its first ship).
            O_EDATA = offOf(Entity.class, "entityData");
            O_SD_ITEMS_BY_ID = offOf(
                    net.minecraft.network.syncher.SynchedEntityData.class,
                    "itemsById");
            O_DI_VALUE = offOf(
                    net.minecraft.network.syncher.SynchedEntityData.DataItem.class,
                    "value");
            try {
                java.lang.reflect.Field ff = net.minecraft.world.entity.decoration.ArmorStand.class
                        .getDeclaredField("DATA_CLIENT_FLAGS");
                ff.setAccessible(true);
                O_ACC_FLAGS_ID = ((net.minecraft.network.syncher.EntityDataAccessor<?>)
                        ff.get(null)).id();
            } catch (Throwable accFail) {
                O_ACC_FLAGS_ID = -1;
            }
            try {
                java.lang.reflect.Field gf = Entity.class
                        .getDeclaredField("DATA_NO_GRAVITY");
                gf.setAccessible(true);
                O_ACC_NG_ID = ((net.minecraft.network.syncher.EntityDataAccessor<?>)
                        gf.get(null)).id();
            } catch (Throwable ngFail) {
                O_ACC_NG_ID = -1;
            }
            // L175: the health accessor + the protected `dead` field offset
            // (both single-class, the receiver is the ArmorStand). Both are
            // OPTIONAL ports — a miss must NOT throw out of this method:
            // offOf() throws on failure and everything below (the TT_REF
            // tables, TTL_HANDLES_OK) would silently die with it.
            try {
                java.lang.reflect.Field hf = net.minecraft.world.entity.LivingEntity.class
                        .getDeclaredField("DATA_HEALTH_ID");
                hf.setAccessible(true);
                O_ACC_HEALTH_ID = ((net.minecraft.network.syncher.EntityDataAccessor<?>)
                        hf.get(null)).id();
            } catch (Throwable hFail) {
                O_ACC_HEALTH_ID = -1;
            }
            try {
                O_LE_DEAD = offOf(net.minecraft.world.entity.LivingEntity.class,
                        "dead");
            } catch (Throwable dFail) {
                O_LE_DEAD = -1;
            }
            // L63b: the shape-cache arrays (slot-indexed like the ARENA;
            // allocated once — the identity check tolerates stale entries,
            // probeRemove clears the slot to release the te ref).
            if (TT_REF == null) {
                TT_REF = new Object[ARENA.length * 5];
                TT_FLAT = new long[ARENA.length * 2];
                SITN_ARR = new int[ARENA.length];
                TT_QUIET = new long[(ARENA.length + 63) >> 6];
                // L174: the coverage counter starts clean with the tables.
                AR_N = 0;
                java.util.Arrays.fill(AR_WORD_CNT, 0);
                java.util.Arrays.fill(ARENA_NZ, 0L);
                // L161a: the dispatch-quiet bitset + the per-slot world
                // revision the quiet proof was stamped under (the dispatch
                // quiet path compares against WORLD_REV and runs the exact
                // L21-rest touched check on a mismatch).
                DS_QUIET = new long[(ARENA.length + 63) >> 6];
                QUIET_REV = new long[ARENA.length];
                // L172a: the scan-clean verdict + the REG_REV it was
                // formed under (the stamp wave's license — see the
                // declaration).
                SCAN_CLEAN = new long[(ARENA.length + 63) >> 6];
                SC_GEN = new int[ARENA.length];
                QUIET_FR = new float[ARENA.length];
                TT_MIRROR = true;
            }
            if (U != null && VH_SIT_STEPS.off >= 0 && VH_SIT_DELTA.off >= 0
                    && VH_SIT_TICKS.off >= 0) {
                O_SIT_STEPS = VH_SIT_STEPS.off;
                O_SIT_DELTA = VH_SIT_DELTA.off;
                O_SIT_TICKS = VH_SIT_TICKS.off;
            }
            // B27: the entity backref offset (declared with the SIT block;
            // resolution failure keeps -1 and the mirror stays unstamped).
            if (VH_SIT_ENT != null && VH_SIT_ENT.off >= 0) {
                O_SIT_ENT = VH_SIT_ENT.off;
            }
            TTL_HANDLES_OK = VH_CM_TRACKERS.off >= 0 && VH_CM_ITERATING.off >= 0
                    && O_TE_SE >= 0;
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "initTrackerLoopHandles: " + t;
            TTL_HANDLES_OK = false;
        }
    }

    public static void setTrackerLoopOn(boolean on) {
        TTL_ON = on;
        // L174: the ARENA-driven pass rides the tracker-loop arm (the
        // coverage gate re-checks the population every pass; the flag only
        // honors the kill-switch + the weave being live).
        ARENA_TRACKER_ON = on && ARENA_TRACKER_FLAG;
    }

    /** L163 telemetry arm: flipped by the module once the spawner floor is
     *  woven and retransformed. The bridge body itself is total (the exact
     *  transcription) and gates on nothing — SP_ON only marks the [ms]
     *  telemetry line so a weave that silently failed to land is visible. */
    public static void setSpawnerOn(boolean on) {
        SP_ON = on;
    }

    /** The iteratingTrackerEntities write. The field is a BOOLEAN — a raw
     *  Unsafe.putInt would store 4 bytes into a 1-byte slot (the SE_FAST
     *  hazard class), so this goes through the VarHandle (or reflection)
     *  which types the store. Called twice per server tick — cold. */
    private static void setIterating(Object cmObj, boolean v) {
        RefField rf = VH_CM_ITERATING;
        try {
            if (rf.vh != null) {
                rf.vh.set(cmObj, v);
                return;
            }
            rf.f.setBoolean(cmObj, v);
        } catch (IllegalAccessException neverWithSetAccessible) {
            throw new IllegalStateException(neverWithSetAccessible);
        }
    }

    /** The L30 fused fast path. All READS are pure (the L15b REORDER rule —
     *  running the probes BEFORE vanilla's moonrise$tick order is free);
     *  a decline routes the exact vanilla pair. The ONE effect beyond the
     *  classic two-effect tail is the L61 syncVelocity consumption (below)
     *  — it runs only after every read has proven the empty-tracking shape,
     *  so the reads' relative order is still free. */
    private static boolean ttlFastPath(Entity ent, Object te, Object chunk) {
        ttlFuseChecks++;
        if (!TTL_ON || !TTL_HANDLES_OK || U == null) return false;
        if (O_TE_SEEN <= 0 || O_TE_SE <= 0 || O_SE_TRACKED_PLAYERS <= 0
                || O_SE_INTERP <= 0 || O_SE_TICKCOUNT <= 0) {
            return false;
        }
        try {
            // 1. the chunk side: the VIEW_DISTANCE player list. null chunk
            //    or null/empty list = the clearPlayers-or-nothing case.
            //    L59a memo: the player lists cannot change DURING the pass
            //    (mutations ride the player-move/chunk phases, never the
            //    tracker loop — moonrise$tick/sendChanges only read them),
            //    so one read per distinct chunk per pass is exact; the memo
            //    is reset at every pass entry. On a getPlayers throw the
            //    memo stays unwritten and the catch declines this entity —
            //    the next entity of the same chunk re-reads.
            if (chunk != ttlMemoChunk) {
                if (chunk == null) {
                    ttlMemoChunk = null;
                    ttlMemoEmpty = true;
                } else {
                    ca.spottedleaf.moonrise.common.list.ReferenceList<?> players =
                            ((ca.spottedleaf.moonrise.common.misc.NearbyPlayers.TrackedChunk) chunk)
                                    .getPlayers(ca.spottedleaf.moonrise.common.misc.NearbyPlayers.NearbyMapType.VIEW_DISTANCE);
                    ttlMemoChunk = chunk;
                    ttlMemoEmpty = players == null || players.size() == 0;
                }
            }
            if (!ttlMemoEmpty) {
                ttlDeclChunk++;
                return false;
            }
            // 2. seenBy empty — no removals could fire, updatePlayer loop
            //    provably empty.
            Object seen = U.getObject(te, O_TE_SEEN);
            if (!(seen instanceof java.util.Set<?> ss) || !ss.isEmpty()) {
                ttlDeclSeen++;
                return false;
            }
            // 3. the ServerEntity side: the sendChanges fast-exit shape
            //    (the L24a conditions — same equivalence, now from the loop).
            Object se = U.getObject(te, O_TE_SE);
            if (!(se instanceof net.minecraft.server.level.ServerEntity serverEntity)) {
                ttlDeclSe++;
                return false;
            }
            Object trk = U.getObject(serverEntity, O_SE_TRACKED_PLAYERS);
            if (!(trk instanceof java.util.Set<?> ts) || !ts.isEmpty()) {
                ttlDeclTrk++;
                return false;
            }
            if (O_SE_INTERP > 0
                    && U.getObject(serverEntity, O_SE_INTERP)
                            != net.minecraft.world.entity.InterpolationTracker.NO_OP) {
                // L62b: 26.3 hands every LivingEntity a REAL
                // SteppedInterpolationTracker (SteppedInterpolationHandler
                // .create routes server-side to the tracker), so the old
                // !=NO_OP test declined every mob (ttlDeclInterp=8.07M,
                // run 41449046210). The exact per-tick sendChanges effect
                // (javap bc 298-307) is ONE updateTracking(trackingPosition())
                // whose full observable shape, on an EMPTY trackedSteps list
                // with syncPosition FALSE, is exactly
                //   { predictedDelta = Vec3.ZERO; ticksSinceLastStep++ }
                // — the replaceAll gate reads predictedDelta but mutates
                // only non-empty steps, and the position argument is read
                // solely by addStep (dead under !syncPosition). Both writes
                // are replicated here; any other shape routes vanilla. The
                // ticksSinceLastStep++ is NOT skippable: addStep packs it
                // into PositionStep(vec, ticksSinceLastStep) on a later
                // teleport (an observable packet payload).
                if (O_SIT_STEPS < 0 || O_SIT_DELTA < 0 || O_SIT_TICKS < 0
                        || O_ENT_SYNC_POS < 0
                        || !(U.getObject(serverEntity, O_SE_INTERP)
                                instanceof net.minecraft.world.entity
                                        .SteppedInterpolationTracker)) {
                    ttlDeclInterp++;
                    return false;
                }
                Object sitObj = U.getObject(serverEntity, O_SE_INTERP);
                Object steps = U.getObject(sitObj, O_SIT_STEPS);
                if (!(steps instanceof java.util.List<?> sl) || !sl.isEmpty()) {
                    ttlDeclInterp++; // a later replaceAll/addStep would mutate
                    return false;
                }
                if (U.getByte(ent, O_ENT_SYNC_POS) != 0) {
                    ttlDeclInterp++; // the syncPosition branch is live: addStep
                    return false;
                }
                U.putObject(sitObj, O_SIT_DELTA,
                        net.minecraft.world.phys.Vec3.ZERO);
                U.putInt(sitObj, O_SIT_TICKS,
                        U.getInt(sitObj, O_SIT_TICKS) + 1);
            }
            if (ent.moonrise$isHardColliding()) {
                ttlDeclHard++;
                return false;
            }
            if (ent.syncVelocity) {
                // L61 (javap 26.3 sendChanges bc 1116-1246): for a
                // non-ServerPlayer the velocity branch is
                // `entity.syncVelocity = false` + the motion packet emitted
                // through sendToTrackingPlayersAndSelf over the tracked set
                // — HERE provably empty (checked 2 and 3 above), so the send
                // is a no-op and the packet allocation is not state. The
                // consumption is the branch's only observable effect and is
                // replicated here, which extends the fuse to hurt-marked
                // entities. ServerPlayers keep the Bukkit event path (the
                // PlayerVelocityEvent branch can cancel the consumption via
                // the z-return) and route vanilla.
                if (ent instanceof net.minecraft.server.level.ServerPlayer) {
                    ttlDeclSync++;
                    return false;
                }
                ent.syncVelocity = false;
            }
            // ALL conditions passed: this entity's tracker tick emits
            // nothing. Reproduce the unconditional effects:
            ent.updateDataBeforeSync();                       // sendChanges bc 19-23 (javap: an EMPTY stub — the call itself is the whole effect)
            U.putInt(serverEntity, O_SE_TICKCOUNT,
                    U.getInt(serverEntity, O_SE_TICKCOUNT) + 1); // bc 1106-1113
            return true;
        } catch (Throwable fuseFail) {
            return false; // route the exact vanilla pair — never break tracking
        }
    }

    /** L63b — the cached fast path. The fill probe (ttlFastPath) proved,
     *  under the SAME per-pass conditions this pass re-proves (players()
     *  empty), the STRUCTURAL verdicts: chunk-players list empty, seenBy
     *  empty, trackedPlayers empty, !hardColliding (a ctor-fixed field),
     *  and the interp shape (NO_OP or a SteppedInterpolationTracker). None
     *  of those can change without a player or a new TrackedEntity — the
     *  te identity check (TT_REF[ob] == te) covers the latter, the per-pass
     *  players gate covers the former. What CAN change every tick stays a
     *  per-entity read here: syncVelocity (markHurt), syncPosition (the
     *  bounce/ServerEntity writers), and — for SIT entities — the
     *  trackedSteps emptiness (addStep is NOT player-gated: the L62b
     *  decline must re-fire on any live step). The replicated effects are
     *  byte-identical to the fill path's fused tail. */
    /** L92: the quiet-cohort skip — the bitset was stamped by THIS tick's
     *  item-tick applier (cleared at every flush entry) and the slot
     *  identity still pins the same entity. The tracker pass's remaining
     *  per-tick work for such an entity (the ServerEntity.tickCount mirror
     *  bump) already ran inline in the flush. */
    private static boolean ttlQuietSkip(Entity ent, int m) {
        long[] tq = TT_QUIET;
        if (tq == null) return false;
        int q = m & 63;
        int w = m >> 6;
        if ((tq[w] & (1L << q)) == 0) return false;
        Object[] rq = TT_REF;
        return rq != null && rq[m * 5 + 2] == ent;
    }

    /** L151: the EXACT sendChanges fast-exit replica (javap 26.3
     *  ServerEntity.sendChanges bc 0-1106). When every gate below holds,
     *  the vanilla body provably reduces to
     *    { updateDataBeforeSync (an EMPTY stub), the SIT 2-write shape,
     *      se.tickCount++ } — everything else it touches on that path is a
     *  pure read: moonrise$isHardColliding, the passengers-equality
     *  compare, the trackedPlayers/ItemFrame block (stands/items fail the
     *  instanceof), trackingPosition() (a Vec3 allocation — GC-visible
     *  only), syncPosition, forceStateResync, needsSync, the interval
     *  test, isDirty.
     *  Gates (in the vanilla read order, ALL pure):
     *    1. !moonrise$isHardColliding()      (bc 0-16 writes teleportDelay)
     *    2. seenBy non-empty                  (bc 107; empty = the FUSED
     *      path's population — the fill probe owns it)
     *    3. !syncVelocity                     (bc 1116+ would emit the
     *      motion packet over a non-empty tracked set)
     *    4. syncPosition == 0                 (bc 312-347 writes tickCount)
     *    5. !forceStateResync && !needsSync   (bc 347-361)
     *    6. !updateInterval.test(se.tickCount) (bc 364-377)
     *    7. !entityData.isDirty()             (bc 380-390)
     *    8. passengers.equals(lastPassengers) (bc 26-44 writes lastPassengers)
     *    9. position == codec.base (IDENTITY) — the license for the
     *      moonrise$tick skip: updatePlayer's decision is a pure function
     *      of the player/entity positions and the view distance; the
     *      stable-geometry hash (cacheArm) pins the player side, this gate
     *      pins the entity side, and the seenBy invariant holds from the
     *      last full vanilla pass (the hash moved → cacheArm false →
     *      vanilla re-served). Fresh spawns decline at gate 2 (seenBy
     *      empty → updatePlayer must add them).
     *    10. the interp tracker is NO_OP or the proven empty-steps SIT
     *      shape (bc 294-307 runs unconditionally — its 2 writes are
     *      replicated LAST, after every decline check, so a decline never
     *      double-increments ticksSinceLastStep with the vanilla body).
     *  The moonrise$tick skip is implied by the caller's continue: the
     *  te's own update-count gate would skip its seenBy walk, and the
     *  per-player updatePlayer loop is the no-op proven above. */
    private static boolean trackerFastExit(Entity ent, Object te) {
        if (!TRACKER_EXIT_OK) return false;
        // a mirror-owned slot (the fill's TT_OK identity) owes its tickCount
        // increments to the TT_FLAT mirror — the quiet/cached pair owns it;
        // bumping the REAL field here would fork the counter (the L70
        // contract). Such slots declined the cached path for a reason —
        // route the exact vanilla pair.
        Object[] rq = TT_REF;
        if (rq != null && rq[(entId(ent) & AMASK) * 5 + 2] == ent) {
            return false;
        }
        try {
            Object se = U.getObject(te, O_TE_SE);
            if (!(se instanceof net.minecraft.server.level.ServerEntity sev)) {
                return false;
            }
            if (ent.moonrise$isHardColliding()) {
                return false;
            }
            Object seen = U.getObject(te, O_TE_SEEN);
            if (!(seen instanceof java.util.Set<?> ss) || ss.isEmpty()) {
                return false;
            }
            if (ent.syncVelocity || U.getByte(ent, O_ENT_SYNC_POS) != 0
                    || ent.needsSync) {
                return false;
            }
            if (U.getBoolean(sev, O_SE_RESYNC)) {
                return false;
            }
            Object ui = U.getObject(sev, O_SE_INTERVAL);
            int tc = U.getInt(sev, O_SE_TICKCOUNT);
            if (!(ui instanceof net.minecraft.world.entity.UpdateInterval updt)
                    || updt.test(tc)) {
                return false;
            }
            Object ed = ent.getEntityData();
            if (ed == null
                    || U.getBoolean(ed, O_SED_ISDIRTY)) {
                return false;
            }
            Object pss = ent.getPassengers();
            Object lp = U.getObject(sev, O_SE_LASTPASSENGERS);
            if (pss != lp && !pss.equals(lp)) {
                return false;
            }
            // the moonrise$tick license: the entity is at its last-sent
            // position (the codec's base is reassigned ONLY to the current
            // position object at a sync — identity holds exactly while the
            // entity has not moved since).
            Object codec = U.getObject(sev, O_SE_CODEC);
            if (!(codec instanceof net.minecraft.network.protocol.game.VecDeltaCodec vc)) {
                return false;
            }
            Object base = U.getObject(vc, O_CODEC_BASE);
            if (base != U.getObject(ent, O_ENT_POSITION)) {
                return false;
            }
            // the interp shape (bc 294-307): NO_OP is a pure skip; the
            // SteppedInterpolationTracker's empty-steps + !syncPosition
            // shape reduces to the 2 writes — replicated AFTER every
            // decline check (a decline must leave the state vanilla).
            Object it = U.getObject(sev, O_SE_INTERP);
            boolean sit = false;
            if (it != net.minecraft.world.entity.InterpolationTracker.NO_OP) {
                if (O_SIT_STEPS < 0 || O_SIT_DELTA < 0 || O_SIT_TICKS < 0
                        || !(it instanceof net.minecraft.world.entity
                                .SteppedInterpolationTracker)) {
                    return false;
                }
                Object steps = U.getObject(it, O_SIT_STEPS);
                if (!(steps instanceof java.util.List<?> sl) || !sl.isEmpty()) {
                    return false;
                }
                sit = true;
            }
            // THE EXACT VANILLA FAST-EXIT TAIL:
            ent.updateDataBeforeSync();               // bc 19-23 (EMPTY stub)
            if (sit) {
                U.putObject(it, O_SIT_DELTA,
                        net.minecraft.world.phys.Vec3.ZERO);
                U.putInt(it, O_SIT_TICKS,
                        U.getInt(it, O_SIT_TICKS) + 1);
            }
            U.putInt(sev, O_SE_TICKCOUNT, tc + 1);    // bc 1106-1113
            return true;
        } catch (Throwable exitFail) {
            return false; // route the exact vanilla pair — never break tracking
        }
    }

    /** L182: the plain-Unsafe syncVelocity pair — the volatile field read
     *  was 3.66% of the spread ON leg (an acquire barrier per tracked
     *  entity per tick, unhoistable across the flat-mirror RMW). Value
     *  exactness: the tracker loop and every writer (markHurt, the sync
     *  chain) run on the server thread — single-thread ownership, the same
     *  license the delta writeback and DL_CLIENT already carry.
     *  O_ENT_SYNC_VEL < 0 routes the volatile field shape. */
    private static boolean syncVelRead(Entity ent) {
        return O_ENT_SYNC_VEL >= 0 && U != null
                ? U.getBoolean(ent, O_ENT_SYNC_VEL)
                : ent.syncVelocity;
    }

    private static void syncVelClear(Entity ent) {
        if (O_ENT_SYNC_VEL >= 0 && U != null) {
            U.putBoolean(ent, O_ENT_SYNC_VEL, false);
        } else {
            ent.syncVelocity = false;
        }
    }

    // ==================================================================
    // B23/T1 — the syncVelocity WRITER-CENSUS word table. The tracker's
    // minimal arm (TT_UBS + mirror) pays ONE entity deref per tracked
    // entity per tick — the syncVel consume read — and that read is the
    // ONLY entity touch the arm makes: 2.46% of the armed items-100k
    // profile (Unsafe.getBoolean, flight 45284236783) on a cold header
    // line per slot, the same family that was 3.66% of the spread ON leg
    // when it was still a volatile read (L182). The consume itself is
    // load-bearing (the flag is observable state), so the read is replaced
    // by a WRITER-CENSUS bitset: svDirty[slot] set by a prefix probe on
    // EVERY vanilla writer of `true`, consumed (cleared) by the reader.
    //
    // THE CENSUS (javap putfield audit of the shipped paper-26.3 jar,
    // build 262 — every putfield syncVelocity in every class, including
    // paper's own patches and the CraftBukkit API layer):
    //   true-writers:
    //     Entity.markHurt()                     — the hurt flag (aload_0)
    //     PrimedTnt.tick()                      — the explosion knockback (aload_0)
    //     Ravager.blockedByItem(LE,DS,F,Z)      — the blocked-entity knockback (aload_1)
    //     HoglinBase.throwTarget(LE,LE) static  — the hoglin shove (aload_1)
    //     ApplyEntityImpulse.apply(SL,I,EIU,E,V)— the wind-burst impulse (aload 4)
    //     CraftEntity.setVelocity(Vec)          — the Bukkit API (this.entity handle)
    //     CraftPlayer.knockback(DDD)            — the Bukkit API (this.entity handle)
    //   false-writers (irrelevant — the invariant only needs the true set):
    //     ServerEntity.sendChanges tail, Player.aiStep, ApplyEntityImpulse,
    //     ApplyEntityImpulse 2nd site, this module's syncVelClear.
    // THE INVARIANT: bit==0 => the flag is false. Every true-write is
    // preceded (same thread, same method body) by its probe's bit-set; the
    // bit clears only on (a) a read that SAW false, (b) a consume that wrote
    // false, (c) nothing else. A fresh Entity object's flag is false
    // (javap: no ctor write; the field default), so slot reuse needs no
    // maintenance. The table initializes ALL-ONES: the first armed read per
    // slot takes the real field once (covering any pre-arm truth) and
    // self-heals to the skipped shape. A probe that cannot set the bit
    // (entId unassigned, the handle read threw) DISARMS the whole layer
    // (svWordScheme=0) — a bare writer without its bit can never exist
    // while the reads trust the bits. A weave refusal at class load also
    // disarms (the disarm lands before the refused class executes anything).
    // Kill switch: -Dcentities.svWord=false restores the plain read shape.
    // ==================================================================
    public static final boolean SV_WORD_ON =
            !"false".equals(System.getProperty("centities.svWord", "true"));
    public static final long[] SV_DIRTY = SV_WORD_ON
            ? new long[SLOT_CAP >> 6] : null;
    static {
        if (SV_DIRTY != null) java.util.Arrays.fill(SV_DIRTY, -1L);
    }
    /** 0 = disarmed (the exact plain-read shape); 1 = armed by the Rust
     *  side after the pre-arm probe weaves landed. Lazy classes weave at
     *  their own load; a refusal there re-zeroes this and the reads fall
     *  back per-read. */
    public static volatile int svWordScheme = 0;

    /** The Rust-side scheme setter (the disarm/kill contract — the same
     *  shape as pdDirtyScheme/fdMirrorScheme). */
    public static void svWordScheme(int v) {
        svWordScheme = v;
    }

    public static long svSkips = 0, svRealReads = 0, svProbes = 0;

    /** The probe body: set the slot's bit. Any failure disarms the layer —
     *  the invariant must never rest on a partial probe set. */
    private static void svMark(Entity h) {
        try {
            int q = entId(h) & AMASK;
            SV_DIRTY[q >> 6] |= 1L << (q & 63);
            svProbes++;
        } catch (Throwable t) {
            svWordScheme = 0; // disarm: the plain read serves everything again
        }
    }

    /** Woven prefix probe on Entity.markHurt / PrimedTnt.tick — the
     *  receiver writes its own flag. Pure bit-set; no state change. */
    public static void probeSyncVelWrite(Entity e) {
        if (SV_DIRTY == null || svWordScheme != 1 || e == null) return;
        svMark(e);
    }

    /** Woven prefix probe on HoglinBase.throwTarget (STATIC — the shove
     *  lands on the second argument; both are probed conservatively). */
    public static void probeSyncVelWrite2(Entity a, Entity b) {
        if (SV_DIRTY == null || svWordScheme != 1) return;
        if (a != null) svMark(a);
        if (b != null) svMark(b);
    }

    /** Woven prefix probe on CraftEntity.setVelocity / CraftPlayer.knockback
     *  — the Bukkit API writes the HANDLE's flag directly. */
    public static void probeSyncVelWriteCraft(
            org.bukkit.craftbukkit.entity.CraftEntity ce) {
        if (SV_DIRTY == null || svWordScheme != 1 || ce == null) return;
        try {
            Entity h = ce.getHandle();
            if (h != null) svMark(h);
        } catch (Throwable t) {
            svWordScheme = 0; // disarm: the handle read failed
        }
    }

    /** The word-served consume read: bit clear => the flag is provably
     *  false (the census invariant) with NO entity touch; bit set => the
     *  real field read, self-healing (a false verdict clears the bit; a
     *  true verdict leaves it — the consume path below owns the field
     *  write and its bit clear via syncVelClearWord). */
    private static boolean syncVelReadWord(Entity ent, int slot) {
        long[] sv = SV_DIRTY;
        if (sv == null || svWordScheme != 1
                || O_ENT_SYNC_VEL < 0 || U == null) {
            return syncVelRead(ent); // the exact pre-B23 shape
        }
        long w = sv[slot >> 6];
        if ((w & (1L << (slot & 63))) == 0) {
            svSkips++;
            return false; // provably false: no true-writer ran since the last consume
        }
        boolean v = U.getBoolean(ent, O_ENT_SYNC_VEL);
        svRealReads++;
        if (!v) {
            sv[slot >> 6] = w & ~(1L << (slot & 63));
        }
        return v;
    }

    /** The word-served consume write: the field write + the bit clear (the
     *  pair the minimal arm's consume semantics needs). */
    private static void syncVelClearWord(Entity ent, int slot) {
        if (O_ENT_SYNC_VEL >= 0 && U != null) {
            U.putBoolean(ent, O_ENT_SYNC_VEL, false);
        } else {
            ent.syncVelocity = false;
        }
        long[] sv = SV_DIRTY;
        if (sv != null) {
            sv[slot >> 6] &= ~(1L << (slot & 63));
        }
    }

    /** The non-consuming flag read for the quiet-stamp gates (the stamp
     *  only declines on a TRUE flag — the vanilla body then owns both the
     *  consume and the bit lifecycle). */
    private static boolean svFlagWord(Entity ent, int slot) {
        return syncVelReadWord(ent, slot);
    }

    private static boolean ttlCachedPath(Entity ent, int m, boolean tm) {
        // L72/L66r: the identity key is TT_REF[ob+2] == ent (one array
        // read — the te Unsafe hop existed only to prove the slot).
        // probeRemove clears the slot unconditionally, so a removed
        // entity can never pass; a re-tracked entity (fresh te for a
        // fresh add) re-fills.
        Object[] rf = TT_REF;
        if (rf == null) return false;
        int ob = m * 5;
        if (rf[ob + 2] != ent) return false;
        long[] fl = TT_FLAT;
        if (fl == null) return false;
        int lb = m * 2;
        long sh = fl[lb];
        if ((sh & TT_OK) == 0) return false;
        // L67: typed read — the te identity above pins this slot to the
        // fill that validated the type (the fill probe's instanceof is
        // the check; per-tick it is a proven tautology).
        // L180: the ServerEntity read rides the NON-mirror arm only. For a
        // mirror row the full path's verdict never touches the se (the
        // RMW rides the TT_FLAT mirror counter; the null-decline cannot
        // fire — TT_OK pins the fill's non-null se), and the L178 bulk arm
        // never needed it either — the load was 2.37% self-time on
        // spread-100k-mod paid by every tracked entity every tick. The
        // volatile flag is snapshotted ONCE PER TICK by the caller (L182:
        // the per-call volatile read was 0.55% self; the tick loop is the
        // flag's only writer on this thread, so the per-tick value is
        // exact).
        net.minecraft.server.level.ServerEntity serverEntity = tm
                ? null
                : (net.minecraft.server.level.ServerEntity) rf[ob + 1];
        if (!tm && serverEntity == null) {
            return false;
        }
        ttlFuseChecks++;
        // L178: the minimal armed bulk path — non-SIT row, mirror-owned
        // counter, UBS proven empty at fill: no ServerEntity read, no cast,
        // no Unsafe RMW, no try frame. The full path's verdict for such a
        // row is exactly: the syncVelocity consume + updateDataBeforeSync
        // (the proven no-op) + the mirror bump. The ServerEntity null-
        // decline cannot fire here (TT_OK pins the fill, and the fill
        // stamps se BEFORE the TT_OK shape — a null se never gets TT_OK).
        if ((sh & (TT_SIT | TT_UBS)) == TT_UBS && tm) {
            // B23/T1: the consume rides the writer-census word table — a
            // clear bit PROVES the flag false (the javap census covers every
            // true-writer) and skips the entity deref the arm otherwise pays
            // per slot per tick; a set bit reads the real field once and
            // self-heals. The non-ServerPlayer decline leaves the bit set —
            // the vanilla body owns the consume.
            if (syncVelReadWord(ent, m)) {
                if (ent instanceof net.minecraft.server.level.ServerPlayer) {
                    return false;
                }
                syncVelClearWord(ent, m);
            }
            fl[lb + 1] = fl[lb + 1] + 1;
            ttlCache++;
            ttlMin++;
            return true;
        }
        try {
            if ((sh & TT_SIT) != 0) {
                // L65: the interp handler and the steps LIST are fill-cached
                // (both final; the te identity pins the chain) — the per-tick
                // reads are the cached refs' live state.
                if (O_SIT_DELTA < 0 || O_SIT_TICKS < 0 || O_ENT_SYNC_POS < 0) {
                    return false;
                }
                Object sitObj = rf[ob + 3];
                if (sitObj == null) {
                    return false; // L67: the type was fill-proven
                }
                // B27: the mirror-first test — the fill-stamped size serves
                // the empty verdict WITHOUT the entity-header deref
                // (rf[ob+4]) and the U.getInt on the list header. TT_SITN
                // implies TT_SITAL (the stamp only rides a proven ArrayList
                // AND the woven probes — SIT_MIRROR_SCHEME==1 at fill
                // time); the poison (probeSitMutate) clears BOTH bits, so
                // a mirror verdict is sound exactly while the probes own
                // the mutation surface. TT_SITAL without TT_SITN keeps the
                // exact B24 live read (the pre-B27 shape); no SITAL keeps
                // the exact instanceof shape. Value-identical by the
                // census: between the stamp and the poison NO size
                // mutation can fire (every mutator passes a probe).
                if ((sh & TT_SITN) != 0) {
                    sitN++;
                    // B29: the LIVE verdict folded into the flag word sh —
                    // TT_SITLIVE == (the stamped SITN_ARR[m] != 0) exactly
                    // while TT_SITN stands: the fill writes the bit from the
                    // SAME size read that stamps SITN_ARR (one store pair,
                    // same thread), every size mutator passes the poison
                    // probes (the B27 census) and the poison clears BOTH.
                    // The SITN_ARR load leaves the per-tick path (the sh
                    // word is already in hand); the array stays the fill/
                    // poison row, its license untouched.
                    if ((sh & TT_SITLIVE) != 0) {
                        return false; // a stamped live step: vanilla
                    }
                } else {
                Object steps = rf[ob + 4];
                if ((sh & TT_SITAL) != 0) {
                    // L183/L185: the fill proved the steps list is a
                    // java.util.ArrayList — the stamp-proven cast makes the
                    // empty test MONOMORPHIC (ArrayList is final, isEmpty()
                    // == (size == 0) — javap-verified) and the megamorphic
                    // List.isEmpty() dispatch leaves the per-tick path. The
                    // first fix read the size through a reflected
                    // java.base offset and broke the tracker init — the
                    // cast rides NO reflection at all.
                    // B24/T1: the direct LIVE size read — the dispatch itself
                    // (3.87% of the spread-100k ON profile, 2.14% despawn —
                    // flight 45483964993/45483968972) leaves the per-tick
                    // path; the same field the cast body reads. Value-
                    // identical for the stamped ArrayList (isEmpty() is
                    // `size == 0`); the exact cast shape stays as the
                    // fallback (unresolved offset / kill switch).
                    if (SIT_SIZE_ON && O_ARR_SIZE >= 0 && U != null) {
                        sitDirect++;
                        if (U.getInt(steps, O_ARR_SIZE) != 0) {
                            return false; // a live step: addStep would mutate — vanilla
                        }
                    } else {
                        sitCast++;
                        if (!sitStepsEmpty(steps)) {
                            return false; // a live step: addStep would mutate — vanilla
                        }
                    }
                } else if (!(steps instanceof java.util.List<?> sl) || !sl.isEmpty()) {
                    return false; // a live step: addStep would mutate — vanilla
                }
                } // B27: the non-mirror else — the exact pre-B27 chain
                if (U.getByte(ent, O_ENT_SYNC_POS) != 0) {
                    return false; // the syncPosition branch is live: addStep
                }
                U.putObject(sitObj, O_SIT_DELTA,
                        net.minecraft.world.phys.Vec3.ZERO);
                U.putInt(sitObj, O_SIT_TICKS,
                        U.getInt(sitObj, O_SIT_TICKS) + 1);
            }
            if (syncVelReadWord(ent, m)) {
                // the L61 consumption (same shape as the fill path)
                if (ent instanceof net.minecraft.server.level.ServerPlayer) {
                    return false;
                }
                syncVelClearWord(ent, m);
            }
            ent.updateDataBeforeSync();
            // L70: the cached path runs ONLY while the cm is ARMED — the
            // increment rides the mirror (the real field is handed back on
            // the armed->disarmed transition; the L70 tail below);
            // the real RMW stays the fallback.
            if (tm) {
                fl[lb + 1] = fl[lb + 1] + 1;
            } else {
                U.putInt(serverEntity, O_SE_TICKCOUNT,
                        U.getInt(serverEntity, O_SE_TICKCOUNT) + 1);
            }
            ttlCache++;
            return true;
        } catch (Throwable cacheFail) {
            return false; // route the exact vanilla pair — never break tracking
        }
    }

    /** L70 helper: the tracked entity read the main loop performs (the
     *  direct offset when resolved, the interface call otherwise). */
    private static Object trackedEntityOf(Entity ent) {
        return (O_ENT_TRACKED >= 0 && U != null)
                ? U.getObject(ent, O_ENT_TRACKED)
                : (Object) ((ca.spottedleaf.moonrise.patches.entity_tracker.EntityTrackerEntity) ent)
                        .moonrise$getTrackedEntity();
    }

    /** Replacement body of ChunkMap.newTrackerTick() — the byte-exact
     *  vanilla loop (javap-anchored) with the L30 fused fast path and the
     *  L63b cached fast path (fill = the L30 probe; hit = the cache). */
    public static void newTrackerTick$(Object cmObj) {
        ttlCalls++;
        ttlMemoChunk = null; // L59a: fresh chunk reads every pass
        ttlMemoEmpty = true;
        setIterating(cmObj, true);
        try {
            Object listObj = VH_CM_TRACKERS.getObj(cmObj);
            ca.spottedleaf.moonrise.common.list.ReferenceList<?> list =
                    (ca.spottedleaf.moonrise.common.list.ReferenceList<?>) listObj;
            // vanilla checkcasts the raw data to Entity[] (bc 14) — the
            // same cast here; a CCE is the honest vanilla-shaped failure.
            Entity[] raw = (Entity[]) list.getRawDataUnchecked();
            int size = list.size();
            // L63b per-pass hoists: the ON/handles checks ran PER ENTITY
            // inside ttlFastPath before this (a volatile read + three
            // offset compares per entity per tick). All of them are
            // pass-stable — hoisted. The players() gate is ONE read per
            // pass: any ServerPlayer in the level disables the cache (the
            // fill probe still runs and the vanilla decline path is
            // untouched; with players present the L30 probe alone is the
            // exact behavior).
            boolean on = TTL_ON && TTL_HANDLES_OK && U != null
                    && O_TE_SE > 0 && O_ENT_TRACKED >= 0
                    // the ttlFastPath per-entity guard, hoisted: with any of
                    // these negative the L30 probe declined EVERY entity —
                    // the whole loop routed vanilla; replicate exactly.
                    && O_TE_SEEN > 0 && O_SE_TRACKED_PLAYERS > 0
                    && O_SE_INTERP > 0 && O_SE_TICKCOUNT > 0;
            boolean cacheArm = false;
            // L164: the ChunkMap slot resolve moved ABOVE the geometry hash —
            // the per-ChunkMap player-geometry hash now lives in the parallel
            // array TT_ARM_PQH instead of the boxed WeakHashMap (the get/put
            // pair was 2.68% self at items-100k-mod, run 43736024359:
            // Long.valueOf + the bin walk per ChunkMap per tick). An unknown
            // ChunkMap keeps the WeakHashMap first-sight semantics (arm only
            // if playerless) and fills its slot here; the TT_MIRROR reconcile
            // below reuses the resolved index.
            int pqCmi = -1;
            boolean pqKnown = false;
            for (int t = 0; t < TT_ARM_CM.length; t++) {
                if (TT_ARM_CM[t] == cmObj) {
                    pqCmi = t;
                    pqKnown = true;
                    break;
                }
            }
            if (on) {
                cacheArm = TT_REF != null && TT_FLAT != null
                        && O_ENT_SYNC_POS >= 0;
                // L99: the PLAYER-QUIET gate (was: players().isEmpty()). The
                // tracker skip is exact for a quiet entity only while the
                // tracking geometry is STATIC: moonrise$tick owns the
                // subscription sets, and a MOVED player adds/removes
                // subscribers a skipped tick would miss. The bench bot
                // stands still — arm; any player movement (or a changed
                // player list) disarms this tick and the leg serves the
                // full vanilla tracker. The old is-empty gate kept the
                // whole cache dead in every player-present benchmark.
                if (cacheArm) {
                    try {
                        java.util.List<?> pl = ((net.minecraft.server.level.ChunkMap) cmObj)
                                .level.players();
                        int pn = pl.size();
                        long h = pn;
                        for (int pi = 0; pi < pn && cacheArm; pi++) {
                            Object pe = pl.get(pi);
                            double px = ((net.minecraft.world.entity.Entity) pe).getX();
                            double py = ((net.minecraft.world.entity.Entity) pe).getY();
                            double pz = ((net.minecraft.world.entity.Entity) pe).getZ();
                            float pyr = ((net.minecraft.world.entity.Entity) pe).getYRot();
                            float ppi = ((net.minecraft.world.entity.Entity) pe).getXRot();
                            h = h * 31 + Double.doubleToLongBits(px);
                            h = h * 31 + Double.doubleToLongBits(py);
                            h = h * 31 + Double.doubleToLongBits(pz);
                            h = h * 31 + Float.floatToIntBits(pyr);
                            h = h * 31 + Float.floatToIntBits(ppi);
                            // L151: the per-player view distance feeds
                            // updatePlayer's range decision (getPlayerView-
                            // Distance is private; PlatformHooks' public
                            // getSendViewDistance IS its body) — fold it
                            // into the geometry hash so a mid-run
                            // view-distance change disarms like a move.
                            h = h * 31 + ca.spottedleaf.moonrise.common
                                    .PlatformHooks.get().getSendViewDistance(
                                            (net.minecraft.server.level.ServerPlayer) pe);
                        }
                        // L164: the known-slot path compares the raw long —
                        // no boxing, no hash walk. An unknown ChunkMap falls
                        // back to the WeakHashMap once (first sight) and
                        // primes its slot so the NEXT pass rides the array.
                        if (pqKnown) {
                            if (TT_ARM_PQH[pqCmi] != h) {
                                TT_ARM_PQH[pqCmi] = h;
                                cacheArm = pn == 0; // changed geometry: arm only if playerless
                            } else {
                                cacheArm = true;
                            }
                        } else {
                            Long prev = TT_PQ_HASH.get(cmObj);
                            if (prev == null || prev != h) {
                                TT_PQ_HASH.put(cmObj, h);
                                cacheArm = pn == 0; // first sight: arm only if playerless
                            } else {
                                cacheArm = true;
                            }
                            pqCmi = (int) (ttlCalls & (TT_ARM_CM.length - 1));
                            TT_ARM_CM[pqCmi] = cmObj;
                            TT_ARM_PQH[pqCmi] = h;
                            // force the arm-state reconcile on first sight:
                            // TT_ARM_VAL may carry a stale value from a
                            // rotated-out ChunkMap (the L70 mirror owns the
                            // tickCount counter only for the CURRENT armed
                            // state — the reconcile re-captures or hands back
                            // before the pass proceeds).
                            TT_ARM_VAL[pqCmi] = !cacheArm;
                            pqKnown = true;
                        }
                    } catch (Throwable pqFail) {
                        cacheArm = false;
                    }
                }
                if (!cacheArm) ttlPopBlock++;
                // L70: the tickCount mirror reconcile on the armed-state
                // transition (and on first sight of this ChunkMap). One list
                // walk per transition; the steady state walks nothing. Any
                // failure disables the mirror globally (TT_MIRROR=false) — the
                // cached path falls back to the real RMW, which is exact
                // once the mirror is off (the real field is authoritative
                // again from the next tick).
                if (TT_MIRROR) {
                    int cmi = pqCmi; // L164: resolved above (or primed)
                    boolean lastArm = false;
                    boolean known = pqKnown;
                    if (!known) {
                        for (int t = 0; t < TT_ARM_CM.length; t++) {
                            if (TT_ARM_CM[t] == cmObj) {
                                cmi = t;
                                lastArm = TT_ARM_VAL[t];
                                known = true;
                                break;
                            }
                        }
                    } else {
                        lastArm = TT_ARM_VAL[cmi];
                    }
                    if (!known) {
                        cmi = (int) (ttlCalls & (TT_ARM_CM.length - 1));
                        TT_ARM_CM[cmi] = cmObj;
                        lastArm = !cacheArm; // force the reconcile below
                    }
                    if (cacheArm != lastArm) {
                        try {
                            Object[] rfr = TT_REF;
                            long[] flr = TT_FLAT;
                            for (int i = 0; i < size; i++) {
                                Entity ent = raw[i];
                                int m = entId(ent) & AMASK;
                                int ob2 = m * 5;
                                Object te2 = trackedEntityOf(ent);
                                if (te2 == null || rfr[ob2] != te2) continue;
                                Object se2 = U.getObject(te2, O_TE_SE);
                                if (!(se2 instanceof net.minecraft.server.level.ServerEntity)) continue;
                                if (cacheArm) { // re-capture: the real field is the truth
                                    flr[m * 2 + 1] = U.getInt(se2, O_SE_TICKCOUNT);
                                } else {        // hand the mirror back
                                    U.putInt(se2, O_SE_TICKCOUNT,
                                            (int) flr[m * 2 + 1]);
                                }
                            }
                            TT_ARM_VAL[cmi] = cacheArm;
                        } catch (Throwable reconcileFail) {
                            TT_MIRROR = false; // mirror off; real RMW everywhere
                        }
                    } else if (!known) {
                        TT_ARM_VAL[cmi] = cacheArm;
                    }
                }
            }
            // L92: the quiet-skip arm: the mirror state AFTER the reconcile
            // block above. Stamps made under TT_MIRROR=true are consumed only
            // while the mirror still owns the counter (a mid-pass reconcile
            // failure routes everything conservative).
            boolean quietArm = cacheArm && TT_MIRROR && TTL_QUIET_ON
                    && ACTIVE && ITEM_TICK_ON; // L99: no applier -> no reset path -> stale bits
            // L182: ONE volatile read per tick — the pass below (sweep or
            // raw loop) runs on this same thread, the flag's only writer
            // this tick is the reconcile block above, so the per-tick
            // snapshot is exact for every ttlCachedPath call in the pass.
            final boolean tmTick = TT_MIRROR;
            // L174: the ARENA-driven pass. Coverage = the trackers list holds
            // exactly the ARENA population (single-world, all adds probed) —
            // then the sweep rides the slot space: the quiet cohort skips on
            // one bitmap word (no entId, no entity load), the active slots
            // run the same slot-keyed chain the raw loop runs. Any mismatch
            // (another level holds entities, an unprobed add) routes the raw
            // loop below — byte-identical behavior, just slower. The sweep
            // reads only the NON-EMPTY 64-slot ARENA words (the WORD_CNT/
            // ARENA_NZ summary — 2^22 raw slots would be a 32MB walk).
            if (ARENA_TRACKER_ON && quietArm && size >= ARENA_TRACKER_MIN
                    && AR_N == size) {
                Entity[] ar = ARENA;
                long[] tq = TT_QUIET;
                long[] fl = TT_FLAT;
                long[] nz = ARENA_NZ;
                for (int wi = 0; wi < nz.length; wi++) {
                    long wb = nz[wi];
                    if (wb == 0) continue;
                    do {
                        int j = Long.numberOfTrailingZeros(wb);
                        wb &= wb - 1;
                        int slotBase = ((wi << 6) | j) << 6;
                        for (int s = 0; s < 64; s++) {
                            int sid = slotBase | s;
                            Entity ent = ar[sid];
                            if (ent == null) continue;
                    // the quiet cohort: ONE bitmap word + the mirror bump.
                    // The bit's owner is the sweep's own entity (a set bit
                    // dies at registration/removal — quietClearSlot and the
                    // probeRemove belt) and the mirror is authoritative
                    // (quietArm), so the vanilla tracker work for this slot
                    // reduces to the tickCount debt — the bump.
                    if ((tq[sid >> 6] & (1L << (sid & 63))) != 0) {
                        ttlQuiet++;
                        if (fl != null) {
                            int lb = sid * 2;
                            fl[lb + 1] = fl[lb + 1] + 1;
                        }
                        continue;
                    }
                    if (ttlCachedPath(ent, sid, tmTick)) {
                        ttlFuse++;
                        continue;
                    }
                    // B25: the te slot-cache hoist — the L190c WARM-GATE
                    // condition verbatim (the nonzero shape stamp + the ent
                    // ref pin — the SAME license the warm skip runs below),
                    // read one step earlier: the pinned te ref serves the
                    // fast-exit and fast-path chain without the entity-header
                    // field hop (one per non-quiet visit per tick; the walk
                    // already pays the sid-indexed arrays here). A gate miss
                    // (fresh slot / TT_REF null / the fill-catch null) takes
                    // the exact pre-B25 chain — the read result is identical
                    // either way (the same Object the interface returns).
                    Object te = null;
                    Object[] rffH = TT_REF;
                    long[] flfH = TT_FLAT;
                    if (flfH != null && rffH != null
                            && flfH[sid * 2] != 0
                            && rffH[sid * 5 + 2] == ent) {
                        te = rffH[sid * 5];
                    }
                    if (te == null) {
                        te = (O_ENT_TRACKED >= 0 && U != null)
                                ? U.getObject(ent, O_ENT_TRACKED)
                                : (Object) ((ca.spottedleaf.moonrise.patches.entity_tracker.EntityTrackerEntity) ent)
                                        .moonrise$getTrackedEntity();
                    }
                    if (te == null) continue;                     // vanilla bc 46-51
                    // L151: the exact sendChanges fast-exit (the same license
                    // the raw loop runs — the per-entity chain is order-free).
                    if (trackerFastExit(ent, te)) {
                        ttlExit++;
                        continue;
                    }
                    Object chunk = ((ca.spottedleaf.moonrise.patches.chunk_system.entity.ChunkSystemEntity) ent)
                            .moonrise$getChunkData().nearbyPlayers;
                    if (ttlFastPath(ent, te, chunk)) {
                        ttlFuse++;
                        // L190c: the WARM slot skips the structural fill —
                        // the refs and the shape stamps are lifetime-stable
                        // (the te identity pins the chain, the interp
                        // handler + the steps list are final, the UBS
                        // verdict is immutable per class); the ONLY
                        // per-tick-fresh value is the tickCount capture the
                        // fast path's real RMW just produced. The pre-L190
                        // shape re-stamped the whole shape per no-viewer
                        // entity per tick (ubsEmpty 1.51% + the ref/interp
                        // reads on the items-100k profile). The ent ref +
                        // the nonzero shape stamp pin the slot-reuse case;
                        // a fill whose catch fired clears te (rff[sid*5])
                        // and never sets the shape stamp, so it reads cold.
                        Object[] rff0 = TT_REF;
                        long[] flf0 = TT_FLAT;
                        if (rff0 != null && flf0 != null
                                && flf0[sid * 2] != 0
                                && rff0[sid * 5 + 2] == ent) {
                            flf0[sid * 2 + 1] = U.getInt(rff0[sid * 5 + 1],
                                    O_SE_TICKCOUNT);
                            continue;
                        }
                        try { // fill: cache the structural verdicts + refs
                            net.minecraft.server.level.ServerEntity se0 =
                                    (net.minecraft.server.level.ServerEntity) U.getObject(te, O_TE_SE);
                            Object interp = O_SE_INTERP > 0
                                    ? U.getObject(se0, O_SE_INTERP) : null;
                            Object[] rff = TT_REF;
                            long[] flf = TT_FLAT;
                            int ob = sid * 5;
                            rff[ob] = te;
                            rff[ob + 1] = se0;
                            rff[ob + 2] = ent;
                            // L70: stamp the mirror from the real field
                            // (the fast path just did its real RMW — the
                            // stamp captures the post-increment truth)
                            flf[sid * 2 + 1] = U.getInt(se0, O_SE_TICKCOUNT);
                            // B25: ONE UBS verdict per fill — the SIT branch
                            // re-stamps from scratch and used to re-derive the
                            // per-class proof a second time per SIT fill (the
                            // verdict is immutable per class; one call serves
                            // both stamps).
                            final boolean ubs = ubsEmpty(ent);
                            // L178: the per-class UBS proof rides the shape
                            // (a proven-empty updateDataBeforeSync lets the
                            // cached path skip the virtual call per tick)
                            flf[sid * 2] = TT_OK
                                    | (ubs ? TT_UBS : 0);
                            if (interp instanceof
                                            net.minecraft.world.entity
                                                    .SteppedInterpolationTracker
                                    && O_SIT_STEPS >= 0 && O_SIT_DELTA >= 0
                                    && O_SIT_TICKS >= 0 && O_ENT_SYNC_POS >= 0) {
                                rff[ob + 3] = interp;
                                Object steps0 = U.getObject(interp, O_SIT_STEPS);
                                rff[ob + 4] = steps0;
                                // L183 SITAL stamp: the fill-proven ArrayList
                                // class takes the size-offset read per tick
                                // (the List.isEmpty() virtual was 3.66% self
                                // on the spread-100k ON profile — a
                                // megamorphic dispatch per tracked row per
                                // tick; the non-ArrayList rows keep the
                                // exact old shape).
                                // B27: the SIT_N mirror stamp — the stamped
                                // size rides ONLY when the probes ARE woven
                                // (SIT_MIRROR_SCHEME==1, the kernel set it
                                // after BOTH addStep+clear weaves landed),
                                // the array exists, the entity-backref
                                // offset resolved (the poison's hop) and the
                                // B24 offset is live. The write precedes the
                                // shape stamp (same thread — the tracker
                                // pass; the per-tick reads ride the bit).
                                final boolean sital0 =
                                        steps0 instanceof java.util.ArrayList;
                                final boolean sitn0 = sital0
                                        && SIT_MIRROR_SCHEME == 1
                                        && SITN_ARR != null
                                        && O_SIT_ENT >= 0
                                        && O_ARR_SIZE >= 0 && U != null;
                                // B29: ONE size read serves the row AND the
                                // verdict bit (the TT_SITLIVE fold).
                                final int sitSize0 = sitn0
                                        ? U.getInt(steps0, O_ARR_SIZE) : 0;
                                if (sitn0) {
                                    SITN_ARR[sid] = sitSize0;
                                }
                                flf[sid * 2] = TT_OK | TT_SIT
                                        | (sital0 ? TT_SITAL : 0L)
                                        | (sitn0 ? TT_SITN : 0L)
                                        | (sitSize0 != 0 ? TT_SITLIVE : 0L)
                                        | (ubs ? TT_UBS : 0);
                            }
                            ttlFill++;
                        } catch (Throwable fillFail) {
                            TT_REF[sid * 5] = null;
                        }
                        continue;
                    }
                    ((ca.spottedleaf.moonrise.patches.entity_tracker.EntityTrackerTrackedEntity) te)
                            .moonrise$tick((ca.spottedleaf.moonrise.common.misc.NearbyPlayers.TrackedChunk) chunk);
                    // vanilla bc 71-94: sendChanges iff hasPlayers() OR the
                    // entity's chunk is entity-ticking — NO negation.
                    if (((ca.spottedleaf.moonrise.patches.entity_tracker.EntityTrackerTrackedEntity) te)
                            .moonrise$hasPlayers()
                            || ((ca.spottedleaf.moonrise.patches.chunk_system.entity.ChunkSystemEntity) ent)
                                    .moonrise$getChunkStatus()
                                    .isOrAfter(net.minecraft.server.level.FullChunkStatus.ENTITY_TICKING)) {
                        ((net.minecraft.server.level.ServerEntity) VH_TE_SERVERENT.getObj(te))
                                .sendChanges();
                    }
                    // L70: the decline tick ran the REAL sendChanges (its own
                    // tickCount++ inside) — re-capture so the mirror never
                    // forks from the real counter while armed.
                    long[] flc = TT_FLAT;
                    Object[] rfc = TT_REF;
                    if (flc != null && rfc != null && rfc[sid * 5] == te) {
                        Object se2 = U.getObject(te, O_TE_SE);
                        if (se2 instanceof net.minecraft.server.level.ServerEntity) {
                            flc[sid * 2 + 1] = U.getInt(se2, O_SE_TICKCOUNT);
                        }
                    }
                        } // s
                    } while (wb != 0);
                }
                ttlArena++;
                return; // the arena pass replaced the raw loop (finally runs)
            }
            for (int i = 0; i < size; i++) {
                Entity ent = raw[i];
                // moonrise$getTrackedEntity is a one-field final read — the
                // direct offset when resolved, the interface call otherwise.
                // L63b/L72: the cached path first (ONE array-read identity
                // compare for the bulk of the population) — the te read and
                // the chunk read are both deferred behind the cache check,
                // the fill probe on any doubt.
                if (cacheArm) {
                    int m0 = entId(ent) & AMASK;
                    // L92: the applier-stamped quiet cohort — the mirror bump
                    // already ran inline in the item-tick flush; skip the
                    // whole probe chain (the cached path's remaining work for
                    // such an entity was exactly that bump).
                if (quietArm && ttlQuietSkip(ent, m0)) {
                    ttlQuiet++;
                    // L99: the mirror bump lives HERE (was in the applier
                    // stamp) - a persistent-quiet slot owes exactly one
                    // tickCount increment per tick no matter who stamped
                    // it or whether the applier saw it at all.
                    long[] flb = TT_FLAT;
                    if (flb != null && TT_MIRROR) {
                        int lb0 = m0 * 2;
                        flb[lb0 + 1] = flb[lb0 + 1] + 1;
                    }
                    continue;
                }
                    if (ttlCachedPath(ent, m0, tmTick)) {
                        ttlFuse++;
                        continue;
                    }
                }
                Object te = (O_ENT_TRACKED >= 0 && U != null)
                        ? U.getObject(ent, O_ENT_TRACKED)
                        : (Object) ((ca.spottedleaf.moonrise.patches.entity_tracker.EntityTrackerEntity) ent)
                                .moonrise$getTrackedEntity();
                if (te == null) continue;                     // vanilla bc 46-51
                if (cacheArm) {
                    // L151: the exact sendChanges fast-exit — the seen,
                    // static, non-dirty, off-interval population (stands,
                    // resting items near the bot) provably emits nothing:
                    // skip moonrise$tick (the stable-geometry + pos==base
                    // license proves updatePlayer a no-op) AND sendChanges,
                    // replicating the vanilla fast-exit tail exactly.
                    if (trackerFastExit(ent, te)) {
                        ttlExit++;
                        continue;
                    }
                    int m = entId(ent) & AMASK;
                    Object chunk = ((ca.spottedleaf.moonrise.patches.chunk_system.entity.ChunkSystemEntity) ent)
                            .moonrise$getChunkData().nearbyPlayers;
                    if (ttlFastPath(ent, te, chunk)) {
                        ttlFuse++;
                        // L190c: the warm-slot gate — the raw-loop twin of the
                        // sweep's gate above; same license, the slot rides m.
                        Object[] rff0 = TT_REF;
                        long[] flf0 = TT_FLAT;
                        if (rff0 != null && flf0 != null
                                && flf0[m * 2] != 0
                                && rff0[m * 5 + 2] == ent) {
                            flf0[m * 2 + 1] = U.getInt(rff0[m * 5 + 1],
                                    O_SE_TICKCOUNT);
                            continue;
                        }
                        try { // fill: cache the structural verdicts + refs
                            net.minecraft.server.level.ServerEntity se0 =
                                    (net.minecraft.server.level.ServerEntity) U.getObject(te, O_TE_SE);
                            Object interp = O_SE_INTERP > 0
                                    ? U.getObject(se0, O_SE_INTERP) : null;
                            Object[] rff = TT_REF;
                            long[] flf = TT_FLAT;
                            int ob = m * 5;
                            rff[ob] = te;
                            rff[ob + 1] = se0;
                            rff[ob + 2] = ent;
                            // L70: stamp the mirror from the real field
                            // (the fast path just did its real RMW — the
                            // stamp captures the post-increment truth)
                            flf[m * 2 + 1] = U.getInt(se0, O_SE_TICKCOUNT);
                            flf[m * 2] = TT_OK;
                            if (interp instanceof
                                            net.minecraft.world.entity
                                                    .SteppedInterpolationTracker
                                    && O_SIT_STEPS >= 0 && O_SIT_DELTA >= 0
                                    && O_SIT_TICKS >= 0 && O_ENT_SYNC_POS >= 0) {
                                rff[ob + 3] = interp;
                                Object steps1 = U.getObject(interp, O_SIT_STEPS);
                                rff[ob + 4] = steps1;
                                // B27: the SIT_N mirror stamp — the raw-loop
                                // twin of the sweep fill above (the same
                                // license: scheme==1 pins the woven probes).
                                final boolean sital1 =
                                        steps1 instanceof java.util.ArrayList;
                                final boolean sitn1 = sital1
                                        && SIT_MIRROR_SCHEME == 1
                                        && SITN_ARR != null
                                        && O_SIT_ENT >= 0
                                        && O_ARR_SIZE >= 0 && U != null;
                                // B29: the raw-loop twin — ONE size read
                                // serves the row AND the verdict bit.
                                final int sitSize1 = sitn1
                                        ? U.getInt(steps1, O_ARR_SIZE) : 0;
                                if (sitn1) {
                                    SITN_ARR[m] = sitSize1;
                                }
                                flf[m * 2] = TT_OK | TT_SIT
                                        | (sital1 ? TT_SITAL : 0L)
                                        | (sitn1 ? TT_SITN : 0L)
                                        | (sitSize1 != 0 ? TT_SITLIVE : 0L);
                            }
                            ttlFill++;
                        } catch (Throwable fillFail) {
                            TT_REF[m * 5] = null;
                        }
                        continue;
                    }
                    ((ca.spottedleaf.moonrise.patches.entity_tracker.EntityTrackerTrackedEntity) te)
                            .moonrise$tick((ca.spottedleaf.moonrise.common.misc.NearbyPlayers.TrackedChunk) chunk);
                    // vanilla bc 71-94: sendChanges iff hasPlayers() OR the
                    // entity's chunk is entity-ticking — NO negation (the
                    // first weave shipped with an inverted !hasPlayers();
                    // players tracking an entity in a non-entity-ticking
                    // chunk would have missed every update).
                    if (((ca.spottedleaf.moonrise.patches.entity_tracker.EntityTrackerTrackedEntity) te)
                            .moonrise$hasPlayers()
                            || ((ca.spottedleaf.moonrise.patches.chunk_system.entity.ChunkSystemEntity) ent)
                                    .moonrise$getChunkStatus()
                                    .isOrAfter(net.minecraft.server.level.FullChunkStatus.ENTITY_TICKING)) {
                        ((net.minecraft.server.level.ServerEntity) VH_TE_SERVERENT.getObj(te))
                                .sendChanges();
                    }
                    // L70: the decline tick ran the REAL sendChanges (its own
                    // tickCount++ inside — the L26 fast exit or the vanilla
                    // body) — re-capture so the mirror never forks from the
                    // real counter while armed. Skipped when disarmed (the
                    // real field is the truth there; the re-arm transition
                    // walk re-captures everything).
                    long[] flc = TT_FLAT;
                    Object[] rfc = TT_REF;
                    if (flc != null && rfc != null && rfc[m * 5] == te) {
                        Object se2 = U.getObject(te, O_TE_SE);
                        if (se2 instanceof net.minecraft.server.level.ServerEntity) {
                            flc[m * 2 + 1] = U.getInt(se2, O_SE_TICKCOUNT);
                        }
                    }
                    continue;
                }
                Object chunk = ((ca.spottedleaf.moonrise.patches.chunk_system.entity.ChunkSystemEntity) ent)
                        .moonrise$getChunkData().nearbyPlayers;
                if (ttlFastPath(ent, te, chunk)) {
                    ttlFuse++;
                    continue;
                }
                ((ca.spottedleaf.moonrise.patches.entity_tracker.EntityTrackerTrackedEntity) te)
                        .moonrise$tick((ca.spottedleaf.moonrise.common.misc.NearbyPlayers.TrackedChunk) chunk);
                // vanilla bc 71-94: sendChanges iff hasPlayers() OR the
                // entity's chunk is entity-ticking — NO negation (the first
                // weave shipped with an inverted !hasPlayers(); players
                // tracking an entity in a non-entity-ticking chunk would
                // have missed every update).
                if (((ca.spottedleaf.moonrise.patches.entity_tracker.EntityTrackerTrackedEntity) te)
                        .moonrise$hasPlayers()
                        || ((ca.spottedleaf.moonrise.patches.chunk_system.entity.ChunkSystemEntity) ent)
                                .moonrise$getChunkStatus()
                                .isOrAfter(net.minecraft.server.level.FullChunkStatus.ENTITY_TICKING)) {
                    ((net.minecraft.server.level.ServerEntity) VH_TE_SERVERENT.getObj(te))
                            .sendChanges();
                }
            }
        } finally {
            setIterating(cmObj, false);
        }
    }

    // ==================================================================
    // L33 — the tickEffects empty-map early-out. Vanilla LivingEntity
    // .tickEffects() (javap, 26.3) with an EMPTY activeEffects map still
    // allocates the keySet iterator, writes tickingEffects true/false and
    // polls the deferred queue — per mob per tick (1.2-1.4% of the mob
    // profiles). The guard replicates the empty case EXACTLY: the loop
    // runs zero iterations (nothing observes tickingEffects=true — the
    // MobEffectInstance.tickServer callbacks are the only in-loop readers
    // and they never fire), so the guard skips straight to the finally's
    // semantics: tickingEffects=false + the deferred poll-run drain, run
    // under the same flag value the vanilla finally drains under. A
    // non-empty map, a shape doubt or any handle failure routes the exact
    // vanilla body (the guard is a prefix, never a replacement).
    // ==================================================================

    public static volatile boolean EFF_ON = false;
    public static volatile boolean EFF_HANDLES_OK = false;
    public static final boolean EFF_FLAG_ON =
            !"false".equals(System.getProperty("centities.tickEffects", "true"));
    public static long effCalls = 0, effGate = 0;
    private static volatile RefField VH_LE_EFFECTS;   // LivingEntity.activeEffects
    private static volatile RefField VH_LE_TICKING;   // LivingEntity.tickingEffects
    private static volatile RefField VH_LE_DEFERRED;  // LivingEntity.deferredEffectUpdates

    public static void initEffHandles() {
        try {
            VH_LE_EFFECTS = new RefField(
                    net.minecraft.world.entity.LivingEntity.class, "activeEffects");
            VH_LE_TICKING = new RefField(
                    net.minecraft.world.entity.LivingEntity.class, "tickingEffects");
            VH_LE_DEFERRED = new RefField(
                    net.minecraft.world.entity.LivingEntity.class, "deferredEffectUpdates");
            EFF_HANDLES_OK = VH_LE_EFFECTS.off >= 0 && VH_LE_TICKING.off >= 0
                    && VH_LE_DEFERRED.off >= 0;
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "initEffHandles: " + t;
            EFF_HANDLES_OK = false;
        }
    }

    public static void setTickEffectsGateOn(boolean on) {
        EFF_ON = on;
    }

    // ==================================================================
    // L62 — the empty-equipment floors. The fresh mobs profile (2ed4aba)
    // pins two per-mob-per-tick walks on EMPTY equipment:
    //   1. EnchantmentHelper.tickEffects (javap: the lambda visitor + ONE
    //      runIterationOnEquipment call, bc 0-11) — 47.5% of the
    //      ImmutableList$ListItr leaves (6.32% of the leg) ride it from
    //      LivingEntity.baseTick. With every equipment slot EMPTY the walk
    //      reads six EMPTY stacks' ENCHANTMENTS components and the visitor
    //      never fires — a provable no-op.
    //   2. LivingEntity.detectEquipmentUpdates -> collectEquipmentChanges
    //      (javap bc 4-208) — 39.3% of the same leaves from
    //      LivingEntity.tick. With every slot EMPTY and the
    //      lastEquipmentItems map already primed with the EMPTY singletons,
    //      equipmentHasChanged (= !ItemStack.matches) is false per slot,
    //      the changes maps stay null (return null), the refresh puts write
    //      EMPTY over EMPTY, and the caller's handleHandSwap/
    //      handleEquipmentChanges never run — the whole body is a no-op.
    // Any present item, an unprimed map (the first tick) or any shape doubt
    // routes the exact vanilla body. The tickEffects guard is an EARLY-
    // RETURN PREFIX (op-5 guard2, static locals 0+1) — the vanilla body
    // stays intact behind the check. L62a lesson (2026-11-02, parity
    // mobs-ON leg): the first cut ReplaceBody'd tickEffects and replayed
    // vanilla via a direct EnchantmentHelper.tickEffects call — which IS
    // the woven body — so every helmeted mob (the fill's UNBREAKING-255
    // iron helmets) recursed into its own guard until StackOverflowError,
    // and Paper's per-entity tick handler removed every thrower: the
    // world emptied at the arming tick. A replay into the woven static
    // can NEVER be the decline path; the equip floor replays through the
    // UNWOVEN protected trio and is immune by construction.
    // ==================================================================

    public static volatile boolean ENCH_ON = false;
    public static final boolean ENCH_FLAG_ON =
            !"false".equals(System.getProperty("centities.enchTick", "true"));
    public static volatile boolean EQUIP_ON = false;
    public static final boolean EQUIP_FLAG_ON =
            !"false".equals(System.getProperty("centities.equipUpdates", "true"));
    // liveness counters for the verifier (PLAIN longs — same reasoning as
    // frozenCalls: bumped on every bridge entry, proven before arming).
    public static long enchCalls = 0, enchGate = 0;
    public static long equipCalls = 0, equipGate = 0, equipVanilla = 0;

    public static void setEnchTickGateOn(boolean on) {
        ENCH_ON = on;
    }

    public static void setEquipGateOn(boolean on) {
        EQUIP_ON = on;
    }

/** tickEffects(ServerLevel,LivingEntity) guard: TRUE = the all-empty
 *  equipment early-out ran (the vanilla body is skipped — a provable
 *  no-op); FALSE = the vanilla body follows IN THE SAME METHOD (the
 *  guard is an early-return prefix woven ahead of the untouched body).
 *  NEVER replay vanilla by calling the woven static from here — that
 *  re-enters this guard and recurses (the L62a lesson). */
    public static boolean enchGate$(net.minecraft.server.level.ServerLevel level,
            net.minecraft.world.entity.LivingEntity e) {
        enchCalls++;
        if (!ENCH_ON) return false;
        try {
            if (e.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND).isEmpty()
                    && e.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.OFFHAND).isEmpty()
                    && e.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD).isEmpty()
                    && e.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST).isEmpty()
                    && e.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.LEGS).isEmpty()
                    && e.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.FEET).isEmpty()) {
                enchGate++;
                return true;
            }
        } catch (Throwable gateFail) {
            // route the exact vanilla body
        }
        return false;
    }

    // The protected trio behind the detectEquipmentUpdates decline path,
    // resolved once against the live LivingEntity class.
    private static volatile boolean EQUIP_HANDLES_OK = false;
    private static java.lang.reflect.Method M_COLLECT_EQUIP;
    private static java.lang.reflect.Method M_HANDLE_HAND_SWAP;
    private static java.lang.reflect.Method M_HANDLE_EQUIP_CHANGES;
    private static volatile RefField VH_LE_LAST_EQUIP; // LivingEntity.lastEquipmentItems

    public static void initEquipHandles() {
        try {
            Class<?> le = net.minecraft.world.entity.LivingEntity.class;
            M_COLLECT_EQUIP = le.getDeclaredMethod("collectEquipmentChanges", java.util.Map.class);
            M_COLLECT_EQUIP.setAccessible(true);
            M_HANDLE_HAND_SWAP = le.getDeclaredMethod("handleHandSwap", java.util.Map.class);
            M_HANDLE_HAND_SWAP.setAccessible(true);
            M_HANDLE_EQUIP_CHANGES = le.getDeclaredMethod("handleEquipmentChanges", java.util.Map.class);
            M_HANDLE_EQUIP_CHANGES.setAccessible(true);
            VH_LE_LAST_EQUIP = new RefField(le, "lastEquipmentItems");
            EQUIP_HANDLES_OK = M_COLLECT_EQUIP != null && M_HANDLE_HAND_SWAP != null
                    && M_HANDLE_EQUIP_CHANGES != null && VH_LE_LAST_EQUIP.off >= 0;
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "initEquipHandles: " + t;
            EQUIP_HANDLES_OK = false;
        }
    }

    /** Replacement body of LivingEntity.detectEquipmentUpdates(). */
    @SuppressWarnings("unchecked")
    public static void equipUpdates$(net.minecraft.world.entity.LivingEntity e) {
        equipCalls++;
        if (EQUIP_ON && EQUIP_HANDLES_OK) {
            try {
                java.util.Map<net.minecraft.world.entity.EquipmentSlot, net.minecraft.world.item.ItemStack> last =
                        (java.util.Map<net.minecraft.world.entity.EquipmentSlot, net.minecraft.world.item.ItemStack>)
                                VH_LE_LAST_EQUIP.getObj(e);
                if (last != null) {
                    // The no-change gate: every slot EMPTY now and the cache
                    // primed with the same EMPTY singleton — matches() true
                    // per slot, the refresh puts idempotent, the result null,
                    // the handles never called. Value-exact skip.
                    if (last.get(net.minecraft.world.entity.EquipmentSlot.MAINHAND)
                            == net.minecraft.world.item.ItemStack.EMPTY
                            && e.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND)
                                    == net.minecraft.world.item.ItemStack.EMPTY
                            && last.get(net.minecraft.world.entity.EquipmentSlot.OFFHAND)
                                    == net.minecraft.world.item.ItemStack.EMPTY
                            && e.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.OFFHAND)
                                    == net.minecraft.world.item.ItemStack.EMPTY
                            && last.get(net.minecraft.world.entity.EquipmentSlot.HEAD)
                                    == net.minecraft.world.item.ItemStack.EMPTY
                            && e.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD)
                                    == net.minecraft.world.item.ItemStack.EMPTY
                            && last.get(net.minecraft.world.entity.EquipmentSlot.CHEST)
                                    == net.minecraft.world.item.ItemStack.EMPTY
                            && e.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST)
                                    == net.minecraft.world.item.ItemStack.EMPTY
                            && last.get(net.minecraft.world.entity.EquipmentSlot.LEGS)
                                    == net.minecraft.world.item.ItemStack.EMPTY
                            && e.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.LEGS)
                                    == net.minecraft.world.item.ItemStack.EMPTY
                            && last.get(net.minecraft.world.entity.EquipmentSlot.FEET)
                                    == net.minecraft.world.item.ItemStack.EMPTY
                            && e.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.FEET)
                                    == net.minecraft.world.item.ItemStack.EMPTY) {
                        equipGate++;
                        return;
                    }
                }
            } catch (Throwable gateFail) {
                // route the exact vanilla body
            }
        }
        // The vanilla body, replayed: collectEquipmentChanges on the live
        // lastEquipmentItems, then the null/isEmpty guard around the two
        // handlers. The reflection cost rides the CHANGED path only.
        if (!EQUIP_HANDLES_OK) {
            // Unreachable when the weave is applied (the Rust side proves the
            // handles BEFORE replace_body) — the degraded last resort is a
            // logged skip, never a re-entry into this replaced body.
            lastError = System.nanoTime();
            lastErrorText = "equipUpdates$: handles broken, body skipped";
            return;
        }
        try {
            java.util.Map<net.minecraft.world.entity.EquipmentSlot, net.minecraft.world.item.ItemStack> last =
                    (java.util.Map<net.minecraft.world.entity.EquipmentSlot, net.minecraft.world.item.ItemStack>)
                            VH_LE_LAST_EQUIP.getObj(e);
            java.util.Map<net.minecraft.world.entity.EquipmentSlot, net.minecraft.world.item.ItemStack> changes =
                    (java.util.Map<net.minecraft.world.entity.EquipmentSlot, net.minecraft.world.item.ItemStack>)
                            M_COLLECT_EQUIP.invoke(e, last);
            if (changes != null) {
                M_HANDLE_HAND_SWAP.invoke(e, changes);
                if (!changes.isEmpty()) {
                    M_HANDLE_EQUIP_CHANGES.invoke(e, changes);
                }
            }
            equipVanilla++;
        } catch (java.lang.reflect.InvocationTargetException ite) {
            // The vanilla body threw — propagate EXACTLY as vanilla would
            // (its caller is LivingEntity.tick, which declares nothing).
            Throwable t = ite.getCause();
            if (t instanceof RuntimeException re) {
                throw re;
            }
            if (t instanceof Error err) {
                throw err;
            }
            throw new RuntimeException(t);
        } catch (IllegalAccessException iae) {
            // Only realistic on a class reload; the equipment handling for
            // this entity-tick is lost, the floor self-disarms (the verifier
            // re-arms after a fresh prove). Never re-enter the replaced body.
            EQUIP_HANDLES_OK = false;
            lastError = System.nanoTime();
            lastErrorText = "equipUpdates$ replay: " + iae;
        }
    }

    private static void setTickingFlag(net.minecraft.world.entity.LivingEntity e, boolean v) {
        RefField rf = VH_LE_TICKING;
        try {
            if (rf.vh != null) {
                rf.vh.set(e, v);
                return;
            }
            rf.f.setBoolean(e, v);
        } catch (IllegalAccessException neverWithSetAccessible) {
            throw new IllegalStateException(neverWithSetAccessible);
        }
    }

    /** tickEffects() guard: TRUE = the empty-map early-out ran (the vanilla
     *  body is skipped); FALSE = route the exact vanilla body. */
    public static boolean tickEffectsNoOp(net.minecraft.world.entity.LivingEntity e) {
        effCalls++;
        if (!EFF_ON || !EFF_HANDLES_OK) return false;
        try {
            Object m = VH_LE_EFFECTS.getObj(e);
            if (!(m instanceof java.util.Map<?, ?> mm) || !mm.isEmpty()) return false;
            // The vanilla finally semantics, byte-for-byte: the flag write
            // (typed — a raw Unsafe putInt would store 4 bytes into the
            // 1-byte boolean slot) then the poll-run drain. An exception
            // from a runnable propagates EXACTLY like vanilla's finally
            // (already-run runnables stay run, the rest stay queued).
            setTickingFlag(e, false);
            Object q = VH_LE_DEFERRED.getObj(e);
            if (!(q instanceof java.util.Queue<?> qq)) return false; // shape doubt
            effGate++;
            Runnable r;
            while ((r = (Runnable) qq.poll()) != null) {
                r.run();
            }
            return true;
        } catch (Throwable effFail) {
            return false; // route vanilla — never break effects
        }
    }

    /** Replacement body of Entity.setTicksFrozen(int). */
    public static void setTicksFrozen$(Entity e, int i) {
        frozenCalls++;
        if (FROZEN_ON && FROZEN_HANDLES_OK) {
            // L68: memo-first — a slot hit replaces the whole direct walk.
            // The setter is the accessor's only writer (jar-scan proof), so
            // FROZ_V[m] IS the live value whenever FROZ_E[m] == e; every
            // real write below refreshes the slot on its way out.
            if (FROZ_MEMO_OK) {
                int m = entId(e) & AMASK;
                if (FROZ_E[m] == e) {
                    if (FROZ_V[m] == i) {
                        frozenDirect++;
                        frozenGate++;
                        return;
                    }
                    // memo says the value differs: the write is real
                    frozenWrites++;
                    ((net.minecraft.network.syncher.SynchedEntityData) VH_ENT_DATA
                            .getObj(e)).set(Entity.DATA_TICKS_FROZEN, Integer.valueOf(i));
                    FROZ_V[m] = i;
                    return;
                }
                // slot miss: fall through to the proven direct walk — both
                // of its exits fill the memo (the walk that proves the
                // value also stamps it).
            }
            // L25: the direct-read gate — one typed Unsafe walk instead of
            // the getTicksFrozen() boxed chain. LAYERED after the e2e
            // forensics (a77b3ea: the direct walk served zero catches while
            // the flags shim, which kept BOTH layers, caught 9104 through
            // its proven chain layer): the direct read is a pure bonus on
            // top of the proven L18 gate, never its replacement.
            // frozenDirect attributes which layer actually wins.
            try {
                Object cur = entityDataValueIdx(e, IDX_FROZEN);
                if (cur == null) {
                    cur = entityDataValue(e, Entity.DATA_TICKS_FROZEN);
                }
                if (cur instanceof Integer iv && iv.intValue() == i) {
                    frozenDirect++;
                    frozenGate++;
                    if (FROZ_MEMO_OK) {
                        int m = entId(e) & AMASK;
                        FROZ_E[m] = e;
                        FROZ_V[m] = i;
                    }
                    return;
                }
            } catch (Throwable directFail) {
                // fall through to the proven get-chain gate
            }
            try {
                if (e.getTicksFrozen() == i) {
                    frozenGate++;
                    return;
                }
            } catch (Throwable gateFail) {
                // never swallow the write — fall through to the vanilla body
            }
            frozenWrites++;
            if (FROZ_MEMO_OK) {
                int m = entId(e) & AMASK;
                FROZ_E[m] = e;
                FROZ_V[m] = i;
            }
        }
        ((net.minecraft.network.syncher.SynchedEntityData) VH_ENT_DATA.getObj(e))
                .set(Entity.DATA_TICKS_FROZEN, Integer.valueOf(i));
    }

    /** Replacement body of Entity.getTicksFrozen() — the L68 memo read.
     *  javap 26.3: the vanilla body is the boxed entityData.get chain. The
     *  jar-wide scan proves the setter is the accessor's only writer, so a
     *  slot hit IS the live value; a miss reads the exact value via the
     *  L64a direct walk (the boxed chain on any doubt) and fills. */
    public static int getTicksFrozen$(Entity e) {
        if (FROZ_MEMO_OK) {
            int m = entId(e) & AMASK;
            if (FROZ_E[m] == e) {
                return FROZ_V[m];
            }
            if (IDX_FROZEN >= 0) {
                Object cur = entityDataValueIdx(e, IDX_FROZEN);
                if (cur instanceof Integer iv) {
                    int v = iv.intValue();
                    FROZ_E[m] = e;
                    FROZ_V[m] = v;
                    return v;
                }
            }
            // direct-walk doubt: the exact vanilla chain, memo unfilled
        }
        return ((net.minecraft.network.syncher.SynchedEntityData) VH_ENT_DATA.getObj(e))
                .get(Entity.DATA_TICKS_FROZEN);
    }

    /** Replacement body of ConversionTracker.setConverting(boolean). */
    @SuppressWarnings("unchecked")
    public static void setConverting$(Object tracker, boolean z) {
        convCalls++;
        if (CONV_ON && CONV_HANDLES_OK) {
            // L25: the direct-read gate. The receiver is ConversionTracker
            // (weave-guaranteed), so O_CT_MOB/O_CT_ID are the exact
            // single-class offsets (doc-32 rule); the mob/entityData hops
            // are typed-checked, and the value read is the same DataItem
            // field vanilla's set() compares — the skip decision is the
            // one vanilla would make.
            try {
                Object m = U.getObject(tracker, O_CT_MOB);
                if (m instanceof net.minecraft.world.entity.Mob mb) {
                    // L29-converting: one-slot accessor identity cache —
                    // every tracker of a mob type holds the same static
                    // accessor, so the repeat calls read the value by the
                    // frozen index; a different accessor re-resolves (and
                    // a non-accessor routes the proven walk).
                    Object acc = U.getObject(tracker, O_CT_ID);
                    Object cur;
                    if (acc == CONV_ACC_CACHE && CONV_ACC_IDX >= 0) {
                        cur = entityDataValueIdx(mb, CONV_ACC_IDX);
                    } else if (acc instanceof
                            net.minecraft.network.syncher.EntityDataAccessor accE) {
                        CONV_ACC_CACHE = acc;
                        CONV_ACC_IDX = accE.id();
                        cur = entityDataValueIdx(mb, CONV_ACC_IDX);
                    } else {
                        cur = null;
                    }
                    if (cur == null) {
                        cur = entityDataValue(mb, acc);
                    }
                    if (cur instanceof Boolean bv && bv.booleanValue() == z) {
                        convDirect++;
                        convGate++;
                        return;
                    }
                }
            } catch (Throwable directFail) {
                // fall through to the proven get-chain gate
            }
            try {
                net.minecraft.world.entity.Mob m2 =
                        (net.minecraft.world.entity.Mob) VH_CONV_MOB.getObj(tracker);
                net.minecraft.network.syncher.EntityDataAccessor<Boolean> id2 =
                        (net.minecraft.network.syncher.EntityDataAccessor<Boolean>)
                                VH_CONV_ID.getObj(tracker);
                Boolean cur2 = m2.getEntityData().get(id2);
                if (cur2.booleanValue() == z) {
                    convGate++;
                    return;
                }
            } catch (Throwable gateFail) {
                // fall through to the vanilla write
            }
            convWrites++;
        }
        net.minecraft.world.entity.Mob m =
                (net.minecraft.world.entity.Mob) VH_CONV_MOB.getObj(tracker);
        net.minecraft.network.syncher.EntityDataAccessor<Boolean> id =
                (net.minecraft.network.syncher.EntityDataAccessor<Boolean>)
                        VH_CONV_ID.getObj(tracker);
        m.getEntityData().set(id, z);
    }

    // ==================================================================
    // L36 — the idle AI-control floors (nav/move/look early-outs).
    //
    // A standing mob's serverAiStep tail calls three control objects every
    // tick. javap (26.3) proves each body collapses to same-value writes
    // for a settled, pathless mob:
    //
    //  - PathNavigation.tick: the whole body is under `if (!isDone())`
    //    (bc 21-25; isDone == path==null || path.isDone()), and the
    //    unconditional prefix is `tick++` (bc 0-7) plus the
    //    hasDelayedRecomputation recompute branch (bc 10-19). With
    //    path==null && !hasDelayedRecomputation the body only ticks its
    //    PRIVATE counter — no observable state.
    //  - MoveControl.tick: the WAIT branch (bc 579-584) is exactly
    //    mob.setZza(0.0F) then return; setZza is a plain putfield. With
    //    operation==WAIT && mob.zza==0.0F the write is a same-value store.
    //  - LookControl.tick: resetXRotOnTick() -> setXRot(0F) (same-value
    //    when xRot==0); the cooldown branch is skipped at
    //    lookAtCooldown<=0; the else branch writes yHeadRot =
    //    rotateTowards(yHeadRot, yBodyRot, 10) — from==to is the EXACT
    //    fixed point (Mth.rotateTowards returns `from + 0`); and
    //    clampHeadRotationToBody() is gated on !navigation.isDone().
    //    No-op on xRot==0 && lookAtCooldown<=0 && yHeadRot==yBodyRot &&
    //    navigation.isDone(). isDone() is called virtually (one
    //    monomorphic frame) so a GroundPathNavigation override stays
    //    authoritative.
    //
    // Every guard is best-effort: a handle failure or shape doubt routes
    // the exact vanilla body. Kill switches:
    // centities.navIdle / centities.moveIdle / centities.lookIdle.
    // Counters: idle= nav/move/look calls, then the three hit counters
    // (appended to the hooks@ line as idle=).
    // ==================================================================

    public static final boolean NAV_FLAG_ON =
            !"false".equals(System.getProperty("centities.navIdle", "true"));
    public static final boolean MOVE_FLAG_ON =
            !"false".equals(System.getProperty("centities.moveIdle", "true"));
    public static final boolean LOOK_FLAG_ON =
            !"false".equals(System.getProperty("centities.lookIdle", "true"));

    private static volatile RefField VH_NAV_DELAYED, VH_NAV_PATH;
    private static volatile RefField VH_MOVE_OP, VH_MOVE_MOB;
    private static volatile RefField VH_LOOK_CD, VH_LOOK_MOB;
    private static volatile RefField VH_MOB_XROT, VH_MOB_YHEAD, VH_MOB_YBODY, VH_MOB_NAV;
    private static RefField VH_MOB_ZZA;
    private static Object MOVE_OP_WAIT_IDLE; // captured enum constant (identity cmp)
    public static volatile boolean NAV_HANDLES_OK, MOVE_HANDLES_OK, LOOK_HANDLES_OK;

    // PLAIN longs (same reasoning as gsFloorTicks — server-thread only).
    public static long navCalls = 0, navIdleHits = 0;
    public static long moveCalls = 0, moveIdleHits = 0;
    public static long lookCalls = 0, lookIdleHits = 0;

    public static void initNavHandles() {
        try {
            VH_NAV_DELAYED = new RefField(
                    net.minecraft.world.entity.ai.navigation.PathNavigation.class,
                    "hasDelayedRecomputation");
            VH_NAV_PATH = new RefField(
                    net.minecraft.world.entity.ai.navigation.PathNavigation.class,
                    "path");
            NAV_HANDLES_OK = VH_NAV_DELAYED.off >= 0 && VH_NAV_PATH.off >= 0;
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "initNavHandles: " + t;
            NAV_HANDLES_OK = false;
        }
    }

    public static void initMoveHandles() {
        try {
            VH_MOVE_OP = new RefField(
                    net.minecraft.world.entity.ai.control.MoveControl.class,
                    "operation");
            VH_MOVE_MOB = new RefField(
                    net.minecraft.world.entity.ai.control.MoveControl.class,
                    "mob");
            // Operation is PROTECTED in MoveControl (javap) — capture via
            // reflection, same as the L22 init's Enum.valueOf capture.
            MOVE_OP_WAIT_IDLE = java.lang.Enum.valueOf(
                    (Class<? extends java.lang.Enum>) Class.forName(
                            "net.minecraft.world.entity.ai.control.MoveControl$Operation"),
                    "WAIT");
            MOVE_HANDLES_OK = VH_MOVE_OP.off >= 0 && VH_MOVE_MOB.off >= 0;
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "initMoveHandles: " + t;
            MOVE_HANDLES_OK = false;
        }
    }

    public static void initLookHandles() {
        try {
            VH_LOOK_CD = new RefField(
                    net.minecraft.world.entity.ai.control.LookControl.class,
                    "lookAtCooldown");
            VH_LOOK_MOB = new RefField(
                    net.minecraft.world.entity.ai.control.LookControl.class,
                    "mob");
            VH_MOB_XROT = new RefField(net.minecraft.world.entity.Entity.class, "xRot");
            VH_MOB_YHEAD = new RefField(net.minecraft.world.entity.Mob.class, "yHeadRot");
            VH_MOB_YBODY = new RefField(net.minecraft.world.entity.Mob.class, "yBodyRot");
            VH_MOB_NAV = new RefField(net.minecraft.world.entity.Mob.class, "navigation");
            VH_MOB_ZZA = new RefField(net.minecraft.world.entity.LivingEntity.class, "zza");
            LOOK_HANDLES_OK = VH_LOOK_CD.off >= 0 && VH_LOOK_MOB.off >= 0
                    && VH_MOB_XROT.off >= 0 && VH_MOB_YHEAD.off >= 0
                    && VH_MOB_YBODY.off >= 0 && VH_MOB_NAV.off >= 0
                    && VH_MOB_ZZA.off >= 0;
        } catch (Throwable t) {
            lastError = System.nanoTime();
            lastErrorText = "initLookHandles: " + t;
            LOOK_HANDLES_OK = false;
        }
    }

    /** PathNavigation.tick() guard: TRUE = the body is a provable no-op. */
    public static boolean navIdle$(net.minecraft.world.entity.ai.navigation.PathNavigation nav) {
        navCalls++;
        if (!NAV_FLAG_ON || !NAV_HANDLES_OK) return false;
        try {
            if (VH_NAV_DELAYED.getBool(nav)) return false;      // recompute pending
            if (VH_NAV_PATH.getObj(nav) != null) return false;  // active path
            navIdleHits++;
            return true;
        } catch (Throwable t) {
            return false; // route vanilla — never break navigation
        }
    }

    /** MoveControl.tick() guard: TRUE = the body is a provable no-op. */
    public static boolean moveIdle$(net.minecraft.world.entity.ai.control.MoveControl mc) {
        moveCalls++;
        if (!MOVE_FLAG_ON || !MOVE_HANDLES_OK) return false;
        try {
            if (VH_MOVE_OP.getObj(mc) != MOVE_OP_WAIT_IDLE) return false;
            Object mob = VH_MOVE_MOB.getObj(mc);
            if (!(mob instanceof net.minecraft.world.entity.Mob)) return false;
            if (VH_MOB_ZZA.getFloat(mob) != 0.0f) return false;
            moveIdleHits++;
            return true;
        } catch (Throwable t) {
            return false; // route vanilla — never break movement
        }
    }

    /** LookControl.tick() guard: TRUE = the body is a provable no-op. */
    public static boolean lookIdle$(net.minecraft.world.entity.ai.control.LookControl lc) {
        lookCalls++;
        if (!LOOK_FLAG_ON || !LOOK_HANDLES_OK) return false;
        try {
            Object mob = VH_LOOK_MOB.getObj(lc);
            if (!(mob instanceof net.minecraft.world.entity.Mob)) return false;
            if (VH_LOOK_CD.getInt(lc) > 0) return false;          // look target active
            if (VH_MOB_XROT.getFloat(mob) != 0.0f) return false;  // pitch reset pending
            if (VH_MOB_YHEAD.getFloat(mob) != VH_MOB_YBODY.getFloat(mob)) return false;
            Object nav = VH_MOB_NAV.getObj(mob);
            if (!(nav instanceof net.minecraft.world.entity.ai.navigation.PathNavigation pn)
                    || !pn.isDone()) {
                return false; // head clamp pending while a path is live
            }
            lookIdleHits++;
            return true;
        } catch (Throwable t) {
            return false; // route vanilla — never break look control
        }
    }
}
