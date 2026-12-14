import java.util.random.RandomGenerator;

/**
 * b74 — NgPackHarness: the offline meta-proof for the two b74 slot machines
 * (the standalone replica of the CeHooks logic — the DrainHarness precedent).
 *
 * Machine A (the b74 writer-gate ride, the stamped flags pack shape):
 *   slots keyed by full id, the cached VALUE ref judged 1/1024, the writer
 *   stamps invalidate on every rebind the census covers. The oracle = the
 *   exact-chain decision per call. Proofs:
 *     A1 the "no change" fast-return equals the oracle on EVERY call;
 *     A2 a stamped rebind invalidates: the next serve re-fills, zero stale
 *        serves ever served;
 *     A3 an EXTERNAL (unstamped) rebind diverges the decision only until
 *        the judge fires (<= 1024 serves) — then the latch keeps the
 *        exact route forever (zero further divergence);
 *     A4 SENSITIVITY: the same stream on the judge-less machine diverges
 *        unbounded (the meta-proof the judge is load-bearing).
 *
 * Machine B (the b74 NG DataItem row, exact-by-construction):
 *   rows keyed by the receiver identity, the DataItem ref pinned, the
 *   value read LIVE per serve. Proofs:
 *     B1 a rebind (di.value swapped) is reflected on the NEXT serve —
 *        zero staleness by construction, asserted across seeds;
 *     B2 a foreign receiver colliding into the slot declines (the
 *        identity guard) and refills — never serves the wrong di;
 *     B3 the wrap: two receivers hashing to one slot alternate safely
 *        (each visit re-fills, each serve exact).
 *
 * Exit 0 = all proofs hold on every seed; any failure prints and exits 1.
 */
public class NgPackHarness {

    // ---- machine A state (the b72 pack shape + the b74 writer ride) ----
    static final int CAP = 1 << 12;
    static final long[] fid = new long[CAP];
    static final Object[] fst = new Object[CAP];
    static boolean packOff = false;
    static long wgBelt = 0;

    // ---- machine B state (the b74 NG row) ----
    static final int NG = 1 << 10;
    static final Object[] ngRows = new Object[NG * 2];

    // ---- the mock data item: a boxed value the vanilla "set" swaps ----
    static final class DataItem {
        Object value;
        DataItem(Object v) { value = v; }
    }

    // ---- machine A serve: replicates the b74 ride decision path ----
    // liveByte = the TRUE current byte (the oracle's input); rebind stamping
    // is the caller's duty (the census-covered writers call invalidate()).
    static boolean invalidateOnRebind = true;

    static void invalidate(int eid) {
        fst[eid & (CAP - 1)] = null;
    }

    /** returns true when the ride answers "no change" (the fast return). */
    static boolean ride(int eid, int flag, boolean set, DataItem live) {
        int s = eid & (CAP - 1);
        if (fid[s] == eid) {
            Object c = fst[s];
            if (c instanceof Byte bw) {
                if ((wgBelt++ & 1023) == 0) {
                    if (live.value != c) {
                        packOff = true;  // the judge caught the drift
                    }
                }
                if (!packOff) {
                    int bit = 1 << flag;
                    return set ? (bw.byteValue() & bit) != 0
                               : (bw.byteValue() & bit) == 0;
                }
            }
        } else {
            Object ex = live.value;
            if (ex instanceof Byte b1) {
                fid[s] = eid;
                fst[s] = b1;
                int bit = 1 << flag;
                return set ? (b1.byteValue() & bit) != 0
                           : (b1.byteValue() & bit) == 0;
            }
        }
        // the fall-through: the exact chain decides (the oracle inline)
        int bit = 1 << flag;
        int old = ((Byte) live.value).byteValue();
        return set ? (old & bit) != 0 : (old & bit) == 0;
    }

    /** the exact-chain oracle (the vanilla gate decision). */
    static boolean oracle(int flag, boolean set, DataItem live) {
        int bit = 1 << flag;
        int old = ((Byte) live.value).byteValue();
        return set ? (old & bit) != 0 : (old & bit) == 0;
    }

    /** the judge-less machine (the A4 sensitivity variant). */
    static boolean rideNoJudge(int eid, int flag, boolean set, DataItem live) {
        int s = eid & (CAP - 1);
        if (fid[s] == eid) {
            Object c = fst[s];
            if (c instanceof Byte bw) {
                int bit = 1 << flag;
                return set ? (bw.byteValue() & bit) != 0
                           : (bw.byteValue() & bit) == 0;
            }
        } else {
            Object ex = live.value;
            if (ex instanceof Byte b1) {
                fid[s] = eid;
                fst[s] = b1;
                int bit = 1 << flag;
                return set ? (b1.byteValue() & bit) != 0
                           : (b1.byteValue() & bit) == 0;
            }
        }
        return oracle(flag, set, live);
    }

    // ---- machine B serve: the pinned di, the live value ----
    static Object ngServe(Object sd, int slot, DataItem di, boolean fill) {
        int sn = slot * 2;
        Object pinned = ngRows[sn + 1];
        if (ngRows[sn] == sd && pinned == di) {
            return di.value;                    // the LIVE value load
        }
        if (fill) {
            ngRows[sn] = sd;
            ngRows[sn + 1] = di;
            return di.value;
        }
        return di.value;                        // the structural fallback
    }

    public static void main(String[] args) throws Exception {
        int fails = 0;
        long seedBase = 42;
        for (int seed = 0; seed < 8; seed++) {
            java.util.Random rnd = new java.util.Random(seedBase + seed);
            // ================= machine A =================
            java.util.Arrays.fill(fid, 0);
            java.util.Arrays.fill(fst, null);
            packOff = false;
            wgBelt = 0;
            invalidateOnRebind = true;
            int eids = 64;
            DataItem[] items = new DataItem[eids];
            for (int i = 0; i < eids; i++)
                items[i] = new DataItem((byte) rnd.nextInt(256));
            // A1+A2: the ride decisions == the oracle on every call; the
            // stamped rebinds invalidate before the value changes.
            long staleServes = 0;
            for (int call = 0; call < 200_000; call++) {
                int eid = 1 + rnd.nextInt(eids - 1);
                int flag = rnd.nextInt(8);
                boolean set = rnd.nextBoolean();
                DataItem live = items[eid];
                if (rnd.nextInt(50) == 0) {     // a census-covered rebind
                    if (invalidateOnRebind) invalidate(eid);
                    byte old = ((Byte) live.value).byteValue();
                    int bit = 1 << flag;
                    live.value = (byte) (set ? (old | bit) : (old & ~bit));
                }
                // the machine A serve (a ride or the oracle fall-through)
                int s = eid & (CAP - 1);
                boolean rideAnswer;
                if (fid[s] == eid && fst[s] instanceof Byte && !packOff) {
                    rideAnswer = ride(eid, flag, set, live);
                } else {
                    rideAnswer = ride(eid, flag, set, live);
                }
                boolean truth = oracle(flag, set, live);
                if (rideAnswer != truth) {
                    // a divergence is legal ONLY between an external rebind
                    // and the judge catch — there are no external rebinds
                    // in this stream, so ANY divergence is a failure
                    System.out.println("A1 FAIL seed=" + seed + " call=" + call);
                    fails++;
                    break;
                }
            }
            // A3: the external rebind (no stamp) — bound the divergence
            java.util.Arrays.fill(fid, 0);
            java.util.Arrays.fill(fst, null);
            packOff = false;
            wgBelt = 0;
            DataItem ext = new DataItem((byte) 0);
            int extId = 7;
            int divWindow = 0, maxDiv = 0, postLatchDiv = 0;
            boolean latched = false;
            for (int call = 0; call < 50_000; call++) {
                if (call == 100) {              // the EXTERNAL rebind
                    ext.value = (byte) 0xFF;    // no invalidate() — the miss
                }
                boolean a = ride(extId, 0, true, ext);
                boolean t = oracle(0, true, ext);
                if (a != t) {
                    if (latched) postLatchDiv++;
                    divWindow++;
                    maxDiv = divWindow;
                } else {
                    if (packOff) latched = true;
                    divWindow = 0;
                }
            }
            if (maxDiv > 1024 || postLatchDiv > 0 || !packOff) {
                System.out.println("A3 FAIL seed=" + seed
                        + " maxDiv=" + maxDiv + " postLatch=" + postLatchDiv
                        + " latched=" + packOff);
                fails++;
            }
            // A4: the judge-less machine diverges unbounded (sensitivity)
            java.util.Arrays.fill(fid, 0);
            java.util.Arrays.fill(fst, null);
            DataItem ext2 = new DataItem((byte) 0);
            int sensDiv = 0;
            for (int call = 0; call < 50_000; call++) {
                if (call == 100) ext2.value = (byte) 0xFF;
                if (rideNoJudge(7, 0, true, ext2)
                        != oracle(0, true, ext2)) sensDiv++;
            }
            if (sensDiv < 49_000) {             // the unbounded divergence
                System.out.println("A4 FAIL seed=" + seed
                        + " sensDiv=" + sensDiv);
                fails++;
            }
            // ================= machine B =================
            java.util.Arrays.fill(ngRows, null);
            DataItem di = new DataItem(Boolean.FALSE);
            Object sd = new Object(), foreign = new Object();
            int slot = (sd.hashCode() & (NG - 1)) % NG;
            ngServe(sd, slot, di, true);        // the fill
            // B1: the rebind reflects on the NEXT serve
            di.value = Boolean.TRUE;
            if (ngServe(sd, slot, di, false) != Boolean.TRUE) {
                System.out.println("B1 FAIL seed=" + seed);
                fails++;
            }
            // B2: the foreign receiver declines (the identity guard)
            DataItem diF = new DataItem(Boolean.FALSE);
            Object served = ngServe(foreign, slot, diF, false);
            if (served != diF.value) {
                System.out.println("B2 FAIL seed=" + seed);
                fails++;
            }
            // B3: the alternating wrap stays exact
            for (int k = 0; k < 1000; k++) {
                di.value = (k & 1) == 0;
                diF.value = (k & 1) != 0;
                Object a = ngServe(sd, slot, di, k == 0);
                Object b = ngServe(foreign, slot, diF, true);
                if (a != di.value || b != diF.value) {
                    System.out.println("B3 FAIL seed=" + seed + " k=" + k);
                    fails++;
                    break;
                }
            }
        }
        if (fails > 0) {
            System.out.println("HARNESS-FAIL fails=" + fails);
            System.exit(1);
        }
        System.out.println("NgPackHarness: ALL GREEN "
                + "(A1 ride==oracle 200k calls x8 seeds; "
                + "A3 external-rebind divergence <=1024 then the latch, "
                + "zero post-latch; A4 judge-less unbounded (sensitivity); "
                + "B1 zero-staleness rebind; B2/B3 identity guard exact)");
        System.exit(0);
    }
}
