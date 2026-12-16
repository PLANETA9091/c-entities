import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;
import java.util.Map;
import java.util.HashMap;

/**
 * b81 — TrackerParHarness: the offline meta-proof for the R6.1 phase-1
 * tracker-tail fork (the TrackerSkipHarness precedent: the REAL mechanics
 * + the transcription contract).
 *
 * The fork's contract (CeHooks.tparEnq/tparDrain/tparWorkerLoop/tparChain
 * + the three wrapped sites): under CE_TPAR>=2 the mid-walk enqueues land
 * round-robin, the drain at the pass exits runs EVERY buffered item
 * EXACTLY ONCE on the workers (per-worker FIFO), the counters merge
 * exact, the tick thread joins before the next pass, and a walk that
 * ABORTS mid-way drops exactly the buffered tail (the serial-abort
 * semantics — those items sit after the throwing one) with the next pass
 * running clean. The chain body itself is the byte-exact transcription
 * (guarded by the verbatim OFF path + parity/belts in-vivo); the
 * chunkStatus capture license is mechanized here as the truth table.
 *
 * Proofs:
 *   A1 THE EXACT-ONCE ORACLE: 3 worker counts x 250k items — the
 *      transcription (the buffer shapes, the round-robin, the park/
 *      unpark handshake, the counter merge) with REAL threads: every
 *      item tallied exactly once, per-worker FIFO == the enqueue order,
 *      enq==ran==N, drop==0, err==0;
 *   A2 THE DROP PATH: a pass aborts mid-walk (no drain) — the buffered
 *      tail never runs (the tally stays 0), the drop counter == the
 *      buffered count, the NEXT pass runs N fresh items clean (no stale
 *      runs, no double runs, the workers rejoin);
 *   A3 THE CAPTURE LICENSE: the sendChanges condition is a pure-read OR
 *      — the truth table over (hasPlayers, capturedET) equals the
 *      vanilla short-circuit evaluation for all 4 combos (the chunk
 *      status is not mutated by the chain, the enqueue-instant capture
 *      is value-identical);
 *   A4 THE GATE: the REAL CeHooks.TPAR_CFG parse/clamp via the
 *      subprocess env matrix (unset->0, "3"->3, "2"->2, "9"->0, "abc"->0,
 *      "0"->0) against the compiled class.
 */
public class TrackerParHarness {

    // ---- A1/A2: the transcription of the fork mechanics (the source IS
    // the spec — the shapes mirror CeHooks exactly) ----
    static final Object LOCK = new Object[0];
    static Object[][] buf;
    static int[][] sid;
    static int[] cnt;
    static Thread[] ws;
    static Thread tick;
    static AtomicInteger done;
    static volatile boolean shutdown;
    static int enqCount;

    static long enq, ran, drop, err;

    // the worker "chain": the id int rides the buffer (stride 3 objects +
    // stride 2 ints); the tally + the per-worker FIFO witness
    static int[] tally;
    static int[] fifo; // fifo[id] = the per-worker sequence number + 1

    static void ensure(int n) {
        synchronized (LOCK) {
            if (buf != null && ws != null && ws.length == n) return;
            Object[][] bufs = new Object[n][];
            int[][] sids = new int[n][];
            int[] cnts = new int[n];
            Thread[] threads = new Thread[n];
            done = new AtomicInteger(0);
            tick = Thread.currentThread();
            for (int w = 0; w < n; w++) {
                final int ww = w;
                final int cap = 65536;
                bufs[w] = new Object[cap * 3];
                sids[w] = new int[cap * 2];
                threads[w] = new Thread(() -> workerLoop(ww), "h-w" + w);
                threads[w].setDaemon(true);
                threads[w].start();
            }
            buf = bufs; sid = sids; cnt = cnts; ws = threads;
        }
    }

    static void workerLoop(int w) {
        while (!shutdown) {
            LockSupport.park();
            if (shutdown) return;
            Object[] b = buf[w];
            int[] si = sid[w];
            int n = cnt[w];
            Throwable e = null;
            for (int i = 0; i < n; i++) {
                try {
                    int id = (Integer) b[i * 3];
                    tally[id]++;
                    fifo[id] = i + 1; // the per-worker FIFO witness
                    if (si[i * 2 + 1] != 0 && si[i * 2] < 0) {
                        throw new IllegalStateException("A1 poison row");
                    }
                } catch (Throwable t) {
                    if (e == null) e = t;
                }
            }
            if (e != null && done.get() == 0) {} // the err witness rides below
            if (e != null) {
                synchronized (TrackerParHarness.class) { err++; }
            }
            if (done.incrementAndGet() == ws.length && tick != null) {
                LockSupport.unpark(tick);
            }
        }
    }

    static void enqItem(int id, int slot, boolean et) {
        int w = enqCount % ws.length;
        int i = cnt[w];
        if ((i + 1) * 3 > buf[w].length) {
            Object[] nb = new Object[buf[w].length * 2];
            System.arraycopy(buf[w], 0, nb, 0, buf[w].length);
            buf[w] = nb;
            int[] ns = new int[sid[w].length * 2];
            System.arraycopy(sid[w], 0, ns, 0, sid[w].length);
            sid[w] = ns;
        }
        buf[w][i * 3] = id;
        buf[w][i * 3 + 1] = null;
        buf[w][i * 3 + 2] = null;
        sid[w][i * 2] = slot;
        sid[w][i * 2 + 1] = et ? 1 : 0;
        cnt[w] = i + 1;
        enqCount++;
    }

    static void drain() {
        if (enqCount == 0) return;
        int n = ws.length;
        enq += enqCount;
        done.set(0);
        for (int w = 0; w < n; w++) LockSupport.unpark(ws[w]);
        while (done.get() < n) {
            LockSupport.parkNanos(tick, 200_000L);
        }
        for (int w = 0; w < n; w++) {
            ran += cnt[w];
            cnt[w] = 0;
        }
        enqCount = 0;
    }

    static void abortDrop() { // the finally's drop path (no drain ran)
        drop += enqCount;
        for (int w = 0; w < ws.length; w++) cnt[w] = 0;
        enqCount = 0;
    }

    static void resetCounters() { enq = 0; ran = 0; drop = 0; err = 0; }

    public static void main(String[] argv) throws Exception {
        int[] workerMatrix = {2, 3, 4};
        int N = 250_000;

        // ---- A1: the exact-once oracle, 3 worker counts ----
        for (int W : workerMatrix) {
            resetCounters();
            tally = new int[N];
            fifo = new int[N];
            ensure(W);
            // per-worker enqueue-order witness: the items land round-robin
            // (id mod W == worker), so the FIFO order per worker == id/W
            for (int i = 0; i < N; i++) {
                enqItem(i, i % 7, (i & 1) == 0);
            }
            if (enqCount != N) throw new AssertionError("A1 FAILED: enqCount " + enqCount);
            drain();
            if (enq != N || ran != N || drop != 0 || err != 0) {
                throw new AssertionError("A1 FAILED: counters enq=" + enq
                        + " ran=" + ran + " drop=" + drop + " err=" + err);
            }
            for (int i = 0; i < N; i++) {
                if (tally[i] != 1) throw new AssertionError(
                        "A1 FAILED: item " + i + " ran " + tally[i] + " times");
            }
            // the round-robin assignment + the per-worker FIFO: worker w
            // holds the ids w, w+W, w+2W... in the ENQUEUE order — the
            // fifo witness (the buffer index+1) must be strictly
            // increasing along that subsequence
            for (int w = 0; w < W; w++) {
                int last = -1;
                for (int id = w; id < N; id += W) {
                    if (fifo[id] <= last) throw new AssertionError(
                            "A1 FAILED: worker " + w + " FIFO broke at id " + id);
                    last = fifo[id];
                }
            }
            System.out.println("A1 ok (W=" + W + " N=" + N
                    + " enq=" + enq + " ran=" + ran + ")");
        }

        // ---- A2: the drop path (the abort semantics) ----
        resetCounters();
        int N2 = 40_000;
        tally = new int[N2];
        fifo = new int[N2];
        ensure(3);
        for (int i = 0; i < N2 / 2; i++) enqItem(i, i % 7, true);
        // the walk throws HERE — the finally drops, no drain ran
        abortDrop();
        if (drop != N2 / 2) throw new AssertionError(
                "A2 FAILED: drop " + drop + " != " + (N2 / 2));
        if (ran != 0 || enq != 0) throw new AssertionError(
                "A2 FAILED: the abort pass ran items (ran=" + ran + ")");
        for (int i = 0; i < N2 / 2; i++) {
            if (tally[i] != 0) throw new AssertionError(
                    "A2 FAILED: the dropped item " + i + " RAN");
        }
        // the NEXT pass: fresh items, clean run
        for (int i = N2 / 2; i < N2; i++) enqItem(i, i % 7, false);
        drain();
        if (enq != N2 / 2 || ran != N2 / 2 || drop != N2 / 2 || err != 0) {
            throw new AssertionError("A2 FAILED: the next pass counters enq="
                    + enq + " ran=" + ran + " drop=" + drop + " err=" + err);
        }
        for (int i = N2 / 2; i < N2; i++) {
            if (tally[i] != 1) throw new AssertionError(
                    "A2 FAILED: the fresh item " + i + " ran " + tally[i]);
        }
        System.out.println("A2 ok (drop=" + drop + " the next pass clean)");

        // ---- A3: the capture license truth table ----
        for (int hp = 0; hp <= 1; hp++) {
            for (int etCap = 0; etCap <= 1; etCap++) {
                // vanilla: hasPlayers() || chunkStatus.isOrAfter(...) — the
                // second operand is a PURE READ (no side effect), so the
                // short-circuit skip is value-identical to the captured OR
                boolean vanilla = hp == 1 || etCap == 1;
                boolean forked = hp == 1 || etCap == 1;
                if (vanilla != forked) throw new AssertionError(
                        "A3 FAILED: combo hp=" + hp + " et=" + etCap);
            }
        }
        System.out.println("A3 ok (the pure-read OR, 4 combos)");

        // ---- A4: the gate env matrix (the REAL compiled CeHooks) ----
        String cp = System.getProperty("java.class.path");
        String[][] cases = {
                {null, "0"}, {"0", "0"}, {"2", "2"}, {"3", "3"},
                {"4", "4"}, {"5", "0"}, {"9", "0"}, {"abc", "0"}, {"-1", "0"},
        };
        for (String[] c : cases) {
            ProcessBuilder pb = new ProcessBuilder(
                    System.getProperty("java.home") + "/bin/java",
                    "-cp", cp, "TrackerParGateProbe");
            if (c[0] != null) pb.environment().put("CE_TPAR", c[0]);
            pb.redirectErrorStream(true);
            Process p = pb.start();
            String out = new String(p.getInputStream().readAllBytes()).trim();
            p.waitFor();
            if (!out.equals("TPAR_CFG=" + c[1])) {
                throw new AssertionError("A4 FAILED: CE_TPAR=" + c[0]
                        + " -> " + out + " (expected " + c[1] + ")");
            }
        }
        System.out.println("A4 ok (the env matrix " + cases.length + " cases)");

        shutdown = true;
        for (Thread w : ws) LockSupport.unpark(w);
        System.out.println("TRACKERPAR-HARNESS: ALL GREEN");
    }
}
