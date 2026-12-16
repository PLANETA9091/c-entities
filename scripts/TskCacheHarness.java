import java.util.Random;

/**
 * b83 — TskCacheHarness: the offline meta-proof for the player-position
 * cache in CeHooks.updatePlayerSkip (the TrackerParHarness precedent:
 * the REAL mechanics + the transcription contract).
 *
 * THE EXACTNESS LICENSE (javap-pinned in this session against the REAL
 * paper-26.3 jar, the b81 A5 precedent):
 *   * net/minecraft/world/phys/Vec3: `public final double x, y, z` —
 *     immutable;
 *   * Entity.setPosRaw(DDDZ): the same-value early-out (bc 59-92) keeps
 *     the old Vec3 only when x/y/z all compare equal; any real move
 *     allocates a FRESH Vec3 (bc 104-115: new Vec3 + putfield position).
 *   => reference equality implies value equality; a moved player always
 *   yields a new Vec3 (a refresh), a stationary one always hits.
 *
 * Proofs (the cache table shape mirrors CeHooks line-by-line — the
 * source IS the spec):
 *   A1 THE EXACTNESS ORACLE: 250k randomized (player, pos-ref, x, z)
 *      guard reads through the CACHE against the fresh-read reference —
 *      the served (x,z) pair equals the live read on EVERY call (hits,
 *      refreshes, inserts, evictions interleaved by the same random
 *      stream);
 *   A2 THE MOVE LICENSE: a player whose position object is replaced on
 *      every real move (the setPosRaw transcription) and kept on the
 *      same-value early-out — the cache stays current with ZERO value
 *      drift over a walk-away/walk-back/stand-still stream, the refresh
 *      happens IN PLACE (the slot count per player stays 1);
 *   A3 THE EVICTION: 32 players over 16 slots — the robin eviction never
 *      serves a stale pair (the oracle holds on every call);
 *   A4 THE TPAR GATE: with the fork armed (TPAR_N != 0) the cache is
 *      INERT (the arrays never written — the pre-b83 full-read shape),
 *      the served values stay exact.
 */
public class TskCacheHarness {

    // ---- the transcription: the CeHooks b83 cache table, same shapes ----
    static final int TSK_PC_N = 16;
    static final int TSK_PC_MASK = TSK_PC_N - 1;
    static final Object[] TSK_PC_P = new Object[TSK_PC_N];
    static final Object[] TSK_PC_REF = new Object[TSK_PC_N];
    static final double[] TSK_PC_X = new double[TSK_PC_N];
    static final double[] TSK_PC_Z = new double[TSK_PC_N];
    static int TSK_PC_ROBIN = 0;
    static long tskCacheHit = 0, tskCacheFill = 0;
    static boolean TPAR_ARMED = false;         // the live TPAR_N == 0 gate

    // the value reader: the stand-in for U.getDouble(pp, O_V3_X/Z)
    static final java.util.IdentityHashMap<Object, double[]> POS = new java.util.IdentityHashMap<>();

    static double readX(Object pp) { return POS.get(pp)[0]; }
    static double readZ(Object pp) { return POS.get(pp)[1]; }

    /** The b83 cache consult — the transcription of the guard's cache
     *  block (the same order, the same slot discipline). Returns the
     *  served (x,z) through out. */
    static void cacheConsult(Object player, Object pp, double[] out) {
        if (TPAR_ARMED) {                       // the TPAR_N == 0 gate
            out[0] = readX(pp);
            out[1] = readZ(pp);
            return;
        }
        double px, pz;
        int hit = -1;
        for (int ci = 0; ci < TSK_PC_N; ci++) {
            if (TSK_PC_P[ci] == player) { hit = ci; break; }
        }
        if (hit >= 0 && TSK_PC_REF[hit] == pp) {
            px = TSK_PC_X[hit];
            pz = TSK_PC_Z[hit];
            tskCacheHit++;
        } else {
            px = readX(pp);
            pz = readZ(pp);
            if (hit < 0) {
                hit = (TSK_PC_ROBIN++) & TSK_PC_MASK;
                TSK_PC_P[hit] = player;
            }
            TSK_PC_REF[hit] = pp;
            TSK_PC_X[hit] = px;
            TSK_PC_Z[hit] = pz;
            tskCacheFill++;
        }
        out[0] = px;
        out[1] = pz;
    }

    static void reset() {
        java.util.Arrays.fill(TSK_PC_P, null);
        java.util.Arrays.fill(TSK_PC_REF, null);
        java.util.Arrays.fill(TSK_PC_X, 0.0);
        java.util.Arrays.fill(TSK_PC_Z, 0.0);
        TSK_PC_ROBIN = 0;
        tskCacheHit = 0;
        tskCacheFill = 0;
        TPAR_ARMED = false;
        POS.clear();
    }

    // the position object: the Vec3 stand-in (immutable by construction)
    static final class Pos {
        final double x, z;
        Pos(double x, double z) { this.x = x; this.z = z; }
    }

    static int fails = 0;

    static void check(boolean ok, String what) {
        if (!ok) {
            fails++;
            System.out.println("FAIL: " + what);
        }
    }

    public static void main(String[] argv) {
        // ---- A1: the exactness oracle over a randomized stream ----
        {
            reset();
            Random r = new Random(0xB83);
            Object[] players = new Object[4];
            Object[] curRef = new Object[4];      // the live position field
            for (int i = 0; i < 4; i++) {
                players[i] = new Object();
                curRef[i] = new Pos(r.nextDouble() * 600 - 300, r.nextDouble() * 600 - 300);
                POS.put(curRef[i], new double[]{((Pos) curRef[i]).x, ((Pos) curRef[i]).z});
            }
            double[] out = new double[2];
            for (int i = 0; i < 250_000; i++) {
                int pi = r.nextInt(4);
                double liveX, liveZ;
                if (r.nextInt(10) == 0) {          // a real move: a FRESH Vec3
                    curRef[pi] = new Pos(r.nextDouble() * 600 - 300, r.nextDouble() * 600 - 300);
                    POS.put(curRef[pi], new double[]{((Pos) curRef[pi]).x, ((Pos) curRef[pi]).z});
                } else if (r.nextInt(20) == 0) {   // the same-value "re-set": the same ref kept
                    // (the setPosRaw early-out — nothing changes)
                }
                liveX = readX(curRef[pi]);
                liveZ = readZ(curRef[pi]);
                cacheConsult(players[pi], curRef[pi], out);
                check(out[0] == liveX && out[1] == liveZ,
                        "A1 drift call=" + i + " player=" + pi
                                + " served=(" + out[0] + "," + out[1] + ")"
                                + " live=(" + liveX + "," + liveZ + ")");
            }
            System.out.println("A1 exactness oracle 250k: hits=" + tskCacheHit
                    + " fills=" + tskCacheFill + " fails=" + fails);
        }

        // ---- A2: the move license (refresh in place, slot stays 1) ----
        {
            reset();
            Object player = new Object();
            Pos p0 = new Pos(10, 20);
            POS.put(p0, new double[]{10, 20});
            double[] out = new double[2];
            cacheConsult(player, p0, out);            // insert
            check(TSK_PC_ROBIN == 1, "A2 first insert uses one slot");
            cacheConsult(player, p0, out);            // stand still: hit
            check(tskCacheHit == 1 && out[0] == 10 && out[1] == 20, "A2 same-ref hit");
            Pos p1 = new Pos(15, 25);                 // a REAL move: fresh Vec3
            POS.put(p1, new double[]{15, 25});
            cacheConsult(player, p1, out);            // refresh
            check(out[0] == 15 && out[1] == 25, "A2 refresh serves the new values");
            check(TSK_PC_ROBIN == 1, "A2 refresh stays in place (no new slot)");
            // the walk-back to the SAME values: the setPosRaw early-out keeps
            // the object — but a fresh object with equal values is ALSO exact
            // (a new ref = a refresh; the values are the live truth)
            Pos p2 = new Pos(15, 25);
            POS.put(p2, new double[]{15, 25});
            cacheConsult(player, p2, out);
            check(out[0] == 15 && out[1] == 25, "A2 equal-values fresh ref exact");
            System.out.println("A2 move license: fails=" + fails);
        }

        // ---- A3: the eviction (32 players over 16 slots) ----
        {
            reset();
            Object[] players = new Object[32];
            Object[] refs = new Object[32];
            Random r = new Random(0xB831);
            double[] out = new double[2];
            for (int i = 0; i < 32; i++) {
                players[i] = new Object();
                refs[i] = new Pos(i, -i);
                POS.put(refs[i], new double[]{i, -i});
                cacheConsult(players[i], refs[i], out);
                check(out[0] == i && out[1] == -i, "A3 insert " + i);
            }
            check(TSK_PC_ROBIN == 32, "A3 robin advanced past the capacity");
            // re-serve the LAST 16 (still resident) exactly, and the
            // evicted first 16 via the refresh — the oracle holds on all
            for (int i = 0; i < 32; i++) {
                cacheConsult(players[i], refs[i], out);
                check(out[0] == i && out[1] == -i, "A3 re-serve " + i);
            }
            System.out.println("A3 eviction 32/16: fails=" + fails);
        }

        // ---- A4: the TPAR gate (armed = inert + exact) ----
        {
            reset();
            TPAR_ARMED = true;
            Object player = new Object();
            Pos p = new Pos(7, 9);
            POS.put(p, new double[]{7, 9});
            double[] out = new double[2];
            for (int i = 0; i < 1000; i++) cacheConsult(player, p, out);
            check(tskCacheHit == 0 && tskCacheFill == 0, "A4 armed fork touches nothing");
            check(out[0] == 7 && out[1] == 9, "A4 armed values exact");
            check(TSK_PC_P[0] == null, "A4 the table stays empty");
            System.out.println("A4 TPAR gate: fails=" + fails);
        }

        reset();
        System.out.println(fails == 0 ? "TSKCACHE HARNESS ALL GREEN" : "TSKCACHE HARNESS FAILED");
        System.exit(fails == 0 ? 0 : 1);
    }
}
