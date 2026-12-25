#!/usr/bin/env python3
"""b139: apply the VLSN census edits to CeHooks.java deterministically.

The MultiEdit anchors proved fragile (an anchor string that also appears
inside the inserted text); this script inserts by line numbers with
assertions, idempotent (a second run is a no-op).
"""
import sys

PATH = 'crates/centities-module/sources/java/CeHooks.java'

src = open(PATH, encoding='utf-8').read()
if 'VLSN_ON' in src:
    print('VLSN block already present — no-op')
    sys.exit(0)

lines = src.splitlines(keepends=True)

def find_one(needle, start=0):
    hits = [i for i, l in enumerate(lines) if needle in l]
    assert len(hits) == 1, f'anchor {needle!r}: {len(hits)} hits'
    assert hits[0] >= start, f'anchor {needle!r} before {start}'
    return hits[0]

# ---- edit 1: the VLSN block after the b137 v3 witness declarations ----
i_decl = find_one('public static volatile long cadkMvFilled = 0, cadkMvFilledTracked = 0,')
assert 'cadkTcFork = 0;' in lines[i_decl + 1]
BLOCK = '''
    // ==================================================================
    // b139 — THE VANILLA-BODY SERVING CENSUS (CE_VLSN, queue-175 (1)).
    // THE W6 BLINDNESS: the CADK_LSN ledger is stamped by the transcriber
    // (the module's own serve path) — on the family-off shapes
    // (-Dcentities.trackerLoop=false, the b138 differential) the tracker
    // pass rides the EXACT vanilla body (moonrise$tick + sendChanges
    // through the ring) and the per-entity serving cadence of that body is
    // UNOBSERVABLE. THE BRICK: the LSN stamp AT the vanilla body's own
    // base-stamp — two needles woven into the real ServerEntity bytes
    // (javap 26.3 ground truth, scripts-verified on the mapped jar):
    //   * censusVBase — a stack-neutral `aload_0; invokestatic` probe
    //     spliced IMMEDIATELY BEFORE each VecDeltaCodec.setBase
    //     invokevirtual inside sendChanges (the javap send lane: the move
    //     send + the stamps — hasPosition -> codec.setBase; TWO sites,
    //     bc 503 and bc 983). The base advance = the client-visible
    //     position send: the LSN stamp keyed exactly on the vanilla body's
    //     own serving;
    //   * censusVGate — the createMovePacket PREFIX (the gate conjunction
    //     passed; the build begins). Companion: VBUILD fresh while VBASE
    //     stale = the gate fires but the base never advances for the mover
    //     (the client-invisible serving class at the vanilla body).
    // THE LEDGER (per slot, the ARENA keyspace entId & AMASK; the cohort
    // theorem — one row per entity per tick, the per-slot writes disjoint
    // on every execution thread: the tick thread, the TPAR ring workers,
    // the RV fork workers, the bounce tail):
    //   CADK_VBASE[slot] = the census tick of the entity's last VANILLA-BODY
    //     position send (the base advance);
    //   CADK_VGATE[slot] = the census tick of the entity's last move-gate
    //     pass (the build attempt);
    //   CADK_VGAP[slot]  = the entity's last vanilla inter-send gap (the
    //     per-slot cell; the hist buckets ride the applier thread — the
    //     single-writer discipline, no shared-counter races).
    // THE WITNESS (at the applier's MOVED rows — the W6 analog for the
    // family-off shapes): the tracked mover whose vanilla-body position
    // send is > 6 ticks stale while the applier keeps moving it = the
    // serving/build stop PROVEN AT THE VANILLA MOTION SOURCE. The tracked
    // read rides the census's OWN handles (independent of the tracker-loop
    // handles — the family-off shapes never resolve those). Reads may lag
    // the writes by ~a tick (no explicit happens-before across the pass
    // threads — the b137 ledger license); the staleness noise (<=1 tick)
    // is immaterial against the >6-tick threshold.
    // COST: one predictable branch + one Unsafe read + two plain long
    // stores per real position send (~15.6k/tick at the goal scale per the
    // b119 envelope; the fast-exit rows never reach the stamps). CE_VLSN
    // unset/0 = the exact pre-b139 bytes (the needles never weave — the
    // precompute checks the flag BEFORE any patch; the parity flights
    // never set it — bit-identical). The needle arm state rides the
    // vlsnScheme kernel handoff (the sitMirrorScheme form): bit0 = the
    // base needle landed, bit1 = the gate needle landed.
    // ==================================================================
    public static final boolean VLSN_ON =
            "1".equals(System.getenv("CE_VLSN"));
    private static long[] CADK_VBASE, CADK_VGATE, CADK_VGAP;
    private static volatile RefField VH_V_SE_ENT, VH_V_TE_SE, VH_V_SE_TRK;
    private static volatile long O_V_SE_ENT = -1, O_V_TE_SE = -1,
            O_V_ENT_TRACKED = -1, O_V_SE_TRK = -1;
    private static volatile boolean VLSN_VH_FAILED = false;
    public static volatile int VLSN_SCHEME = -1;
    public static volatile long vBad = 0;
    // the witness counters (ALL single-writer: the applier thread only)
    public static volatile long cadkVMvTracked = 0, cadkVFrozen = 0,
            cadkVGhost = 0;
    public static volatile long cadkVg1 = 0, cadkVg2 = 0, cadkVg3 = 0,
            cadkVg4 = 0, cadkVg5_8 = 0, cadkVg9_16 = 0, cadkVg17p = 0;
    public static volatile long cadkVfz7_10 = 0, cadkVfz11_16 = 0,
            cadkVfz17_32 = 0, cadkVfz33_64 = 0, cadkVfz65p = 0;

    /** b139: the kernel handoff — the needle arm state from the precompute
     *  (the sitMirrorScheme form; OUTSIDE any ClassFileLoadHook callback). */
    public static void vlsnScheme(int v) {
        VLSN_SCHEME = v;
    }

    /** b139: the census's own handle init (independent of the tracker-loop
     *  handles — the family-off shapes never resolve those). ATOMIC
     *  publish (the L12 lesson): the offsets go live only after all three
     *  resolve. A refusal keeps -1 — the witness stays silent, the hooks
     *  keep stamping (the ledger needs only O_V_SE_ENT). */
    private static synchronized boolean initVlsnVh() {
        if (VLSN_VH_FAILED) return false;
        if (VH_V_SE_ENT != null) return true;
        try {
            Class<?> se = Class.forName("net.minecraft.server.level.ServerEntity");
            Class<?> te = Class.forName("net.minecraft.server.level.ChunkMap$TrackedEntity");
            RefField en = new RefField(se, "entity");
            RefField ts = new RefField(te, "serverEntity");
            RefField tp = new RefField(se, "trackedPlayers");
            long oet = offOf(Entity.class, "trackedEntity");
            VH_V_SE_ENT = en;
            VH_V_TE_SE = ts;
            VH_V_SE_TRK = tp;
            O_V_SE_ENT = en.off;
            O_V_TE_SE = ts.off;
            O_V_SE_TRK = tp.off;
            O_V_ENT_TRACKED = oet;
            return true;
        } catch (Throwable t) {
            VLSN_VH_FAILED = true;
            lastError = System.nanoTime();
            lastErrorText = "vlsnvh: " + t;
            return false;
        }
    }

    /** b139: the lazy per-slot ledger alloc (the AMASK lazy-alloc lesson;
     *  the synchronized alloc must happen once). */
    private static boolean initVlsnCensus() {
        if (CADK_VBASE != null) return true;
        synchronized (CeHooks.class) {
            if (CADK_VBASE != null) return true;
            if (!initVlsnVh()) return false;
            CADK_VBASE = new long[ARENA.length];
            CADK_VGATE = new long[ARENA.length];
            CADK_VGAP = new long[ARENA.length];
        }
        return true;
    }

    /** b139: the vanilla body's BASE-STAMP probe — woven inside
     *  ServerEntity.sendChanges immediately before the VecDeltaCodec.setBase
     *  invokevirtual (TWO sites, javap 26.3 bc 503/983). Pure side effect:
     *  the per-slot ledger write + the per-slot gap cell. The vanilla
     *  body's execution threads are per-entity disjoint (the cohort
     *  theorem), so the per-slot writes never race. The diagnostic swallow
     *  keeps the vanilla body exact — this hook MUST never throw out. */
    public static void censusVBase(net.minecraft.server.level.ServerEntity se) {
        if (!VLSN_ON) return;
        if (CADK_VBASE == null && !initVlsnCensus()) return;
        try {
            Entity e = (Entity) U.getObject(se, O_V_SE_ENT);
            if (e == null) return;
            int slot = e.getId() & AMASK;
            if (ARENA[slot] != e) return; // the identity gate
            long t = cadkTick;
            long prev = CADK_VBASE[slot];
            CADK_VBASE[slot] = t;
            if (prev != 0 && t > prev) CADK_VGAP[slot] = t - prev;
        } catch (Throwable vbFail) {
            vBad++; // racy undercount acceptable — the swallow is the alarm
        }
    }

    /** b139: the vanilla body's MOVE-GATE probe — the createMovePacket
     *  prefix (the gate conjunction passed; the build begins). Companion
     *  witness: VBUILD fresh while VBASE stale = the gate fires but the
     *  base never advances for the mover (the client-invisible serving
     *  class at the vanilla body). Same swallow discipline. */
    public static void censusVGate(net.minecraft.server.level.ServerEntity se) {
        if (!VLSN_ON) return;
        if (CADK_VGATE == null && !initVlsnCensus()) return;
        try {
            Entity e = (Entity) U.getObject(se, O_V_SE_ENT);
            if (e == null) return;
            int slot = e.getId() & AMASK;
            if (ARENA[slot] != e) return; // the identity gate
            CADK_VGATE[slot] = cadkTick;
        } catch (Throwable vgFail) {
            vBad++; // racy undercount acceptable — the swallow is the alarm
        }
    }
'''
insert_pos = i_decl + 2  # after 'cadkTcFork = 0;'
lines.insert(insert_pos, BLOCK)

# ---- edit 2: the applier witness inside cadkMovedStamp ----
# anchor: the W6 try/catch close + the method close (unique 4-line shape)
def find_block(needle_lines, start=0):
    for i in range(start, len(lines) - len(needle_lines)):
        if all(needle_lines[k] in lines[i + k] for k in range(len(needle_lines))):
            return i
    raise AssertionError('witness anchor not found')

i_w = find_block([
    '} catch (Throwable w6fail) {',
    'the witness is diagnostic-only',
    "applier's writeback exact (the census never mutates)",
    '            }',
    '        }',
    '    }',
], insert_pos)
WITNESS = '''        // b139: THE VANILLA-BODY SERVING WITNESS (the W6 analog for the
        // family-off shapes). Reads the vanilla body's own base-advance
        // ledger (censusVBase) + the move-gate ledger (censusVGate) at the
        // SAME MOVED rows the module-side W6 reads. The tracked read rides
        // the census's OWN handles — independent of the tracker-loop
        // handles (O_ENT_TRACKED/O_TE_SE/O_SE_TRACKED_PLAYERS may be -1 on
        // the family-off shapes).
        if (VLSN_ON && CADK_VBASE != null && O_V_ENT_TRACKED >= 0
                && O_V_TE_SE >= 0 && O_V_SE_TRK >= 0) {
            try {
                Object teV = U.getObject(e, O_V_ENT_TRACKED);
                if (teV != null) {
                    Object seV = U.getObject(teV, O_V_TE_SE);
                    if (seV instanceof net.minecraft.server.level.ServerEntity) {
                        Object trkV = U.getObject(seV, O_V_SE_TRK);
                        if (trkV instanceof java.util.Set<?> tsV && !tsV.isEmpty()) {
                            cadkVMvTracked++;
                            long vb = CADK_VBASE[idSlot];
                            long vg = CADK_VGATE[idSlot];
                            if (vb != 0) {
                                long vAge = t - vb;
                                if (vAge > 6) {
                                    cadkVFrozen++; // the W6 analog: the serving stop at the vanilla source
                                    if (vAge <= 10) cadkVfz7_10++;
                                    else if (vAge <= 16) cadkVfz11_16++;
                                    else if (vAge <= 32) cadkVfz17_32++;
                                    else if (vAge <= 64) cadkVfz33_64++;
                                    else cadkVfz65p++;
                                }
                            }
                            if (vg != 0 && (t - vg) <= 2 && vb != 0
                                    && (t - vb) > 6) {
                                // the gate fires but the base never advances
                                // for this mover — the client-invisible class
                                cadkVGhost++;
                            }
                            long vgp = CADK_VGAP[idSlot];
                            if (vgp > 0) {
                                if (vgp <= 1) cadkVg1++;
                                else if (vgp == 2) cadkVg2++;
                                else if (vgp == 3) cadkVg3++;
                                else if (vgp == 4) cadkVg4++;
                                else if (vgp <= 8) cadkVg5_8++;
                                else if (vgp <= 16) cadkVg9_16++;
                                else cadkVg17p++;
                            }
                        }
                    }
                }
            } catch (Throwable vFail) {
                // the witness is diagnostic-only — the swallow keeps the
                // applier's writeback exact
            }
        }
'''
lines.insert(i_w + 5, WITNESS)

# ---- edit 3: the flush tick latch (CADK or VLSN) ----
i_f = find_one('private static void cadkFlushTick(Level level) {', insert_pos)
assert '!CADK_ON' in lines[i_f + 1]
lines[i_f + 1] = lines[i_f + 1].replace(
    'if (!CADK_ON) return;', 'if (!CADK_ON && !VLSN_ON) return;')
# the VLSN lazy alloc after the CADK_LMV alloc block
i_alloc = find_block([
    'if (CADK_LMV == null) {',
    'CADK_LMV = new long[ARENA.length];',
    'CADK_LSN = new long[ARENA.length];',
    '}',
], i_f)
lines.insert(i_alloc + 4, '''        if (VLSN_ON && CADK_VBASE == null) {
            initVlsnCensus();
        }
''')

# ---- edit 4: the flush-tick caller ----
i_c = find_one('if (CADK_ON) cadkFlushTick(level);', 0)
lines[i_c] = lines[i_c].replace(
    'if (CADK_ON) cadkFlushTick(level); // b137: the census tick (the gameTime latch)',
    'if (CADK_ON || VLSN_ON) cadkFlushTick(level); // b137/b139: the census tick (the gameTime latch)')

# ---- edit 5: the belt tokens after cadkw2 ----
i_b = find_one('+ " cadkw2=" + cadkMvFilled + "/" + cadkMvFilledTracked + "/"', 0)
assert 'cadkTcFork' in lines[i_b + 1]
BELT = '''                // b139: THE VANILLA-BODY SERVING CENSUS token —
                // vTrk/vFrozen/vGhost/vBad/arm-state (ok = both needles
                // woven + live; p1/p2 = a partial needle arm; refused = the
                // splicer refused on the real bytes; arm = the flag on, the
                // handoff not seen; off = CE_VLSN unset). cadkvg= the
                // mover-cohort vanilla inter-send gap hist (the vanilla
                // body's own cadence for MOVERS); cadkvf= the frozen-age
                // hist (the W6 analog on the family-off shapes). Passive:
                // the counters never move without CE_VLSN=1 (the b85
                // passive-token contract) — and the needles never weave
                // without it (the exact pre-b139 bytes).
                + " cadkv=" + (VLSN_ON
                        ? (cadkVMvTracked + "/" + cadkVFrozen + "/"
                           + cadkVGhost + "/" + vBad + "/"
                           + (VLSN_SCHEME == 3 ? "ok"
                              : VLSN_SCHEME == 2 ? "p2"
                              : VLSN_SCHEME == 1 ? "p1"
                              : VLSN_SCHEME == 0 ? "refused"
                              : "arm"))
                        : "off")
                + " cadkvg=" + (VLSN_ON
                        ? cadkVg1 + "/" + cadkVg2 + "/" + cadkVg3 + "/"
                          + cadkVg4 + "/" + cadkVg5_8 + "/" + cadkVg9_16
                          + "/" + cadkVg17p
                        : "off")
                + " cadkvf=" + (VLSN_ON
                        ? cadkVfz7_10 + "/" + cadkVfz11_16 + "/"
                          + cadkVfz17_32 + "/" + cadkVfz33_64 + "/"
                          + cadkVfz65p
                        : "off")
'''
lines.insert(i_b + 2, BELT)

open(PATH, 'w', encoding='utf-8').write(''.join(lines))
print('VLSN block applied:',
      sum('VLSN' in l for l in lines), 'VLSN lines;',
      len(lines), 'total lines')
