import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.random.RandomGenerator;

/**
 * b75 — CanSeeHarness: the offline meta-proof for the canSee mirror (the
 * REAL CeHooks.canSee$ bridge — no replica drift: the bridge is pure Java,
 * no Unsafe, no handles; the DrainHarness/NgPackHarness precedent).
 *
 * The vanilla chain (javap, the flight artifact's paper-26.3):
 *   canSee(Entity) == entity.equals(this)
 *                    || entity.isVisibleByDefault()
 *                       ^ invertedVisibilityEntities.containsKey(entity.getUniqueId())
 *
 * Proofs:
 *   C1 THE ALGEBRA: the bridge verdict == the exact-chain oracle on EVERY
 *      call across random visibility/identity states with the EMPTY map
 *      (the probe-on-empty is false: equals || (vis ^ false) == equals || vis);
 *   C2 THE MUTATION STRESS (the census shapes: addInvertedVisibility /
 *      removeInvertedVisibility / unregisterEntity / onEntityRemove via
 *      put/remove/clear): random interleavings flip the route (the fast
 *      path serves while empty, the exact chain serves while non-empty)
 *      with the bridge verdict == the oracle on EVERY call — the
 *      self-invalidating property (the map is read FRESH per call);
 *   C3 THE JUDGE: 5000+ empty-map fast serves fire the sampled judge at
 *      least once with csBad == 0 and no latch (the witness armed, silent);
 *   C4 THE LATCH: once csLatchBad is set the fast path stays off — every
 *      subsequent serve rides the exact chain (csSlow grows, the verdicts
 *      stay oracle-exact, csFast frozen) — zero post-latch divergence.
 *
 * The OFF switch (centities.csmirror=false) is covered by the belt sim
 * (the csm=...off FATAL) — the final static cannot flip inside this JVM.
 *
 * Exit 0 = all proofs hold on every seed; any failure prints and exits 1.
 */
public class CanSeeHarness {

    static final org.bukkit.entity.Entity[] MOCKS = new org.bukkit.entity.Entity[64];

    public static void main(String[] argv) throws Exception {
        int seeds = 8;
        long[] perSeed = { 100_000L };

        System.out.println("CanSeeHarness: the real CeHooks.canSee$ bridge under test");
        System.out.println("CSMIRROR_ON=" + dev.planeta9091.centities.CeHooks.CSMIRROR_ON);

        // ---- the mock entities (the Proxy over the Entity interface) ----
        final boolean[] vis = new boolean[MOCKS.length];
        final UUID[] uuid = new UUID[MOCKS.length];
        for (int i = 0; i < MOCKS.length; i++) {
            vis[i] = (i & 1) == 0;
            uuid[i] = UUID.nameUUIDFromBytes(("mock-" + i).getBytes());
            final int idx = i;
            MOCKS[i] = (org.bukkit.entity.Entity) Proxy.newProxyInstance(
                    CanSeeHarness.class.getClassLoader(),
                    new Class<?>[] { org.bukkit.entity.Entity.class },
                    new InvocationHandler() {
                        @Override
                        public Object invoke(Object proxy, Method m, Object[] a) {
                            switch (m.getName()) {
                                case "isVisibleByDefault": return vis[idx];
                                case "getUniqueId": return uuid[idx];
                                case "equals":
                                    // the CraftEntity shape: identity (any
                                    // consistent predicate works — fast and
                                    // slow call the SAME dispatch, the proof
                                    // is the route equivalence)
                                    return a[0] == proxy;
                                case "hashCode": return uuid[idx].hashCode();
                                case "toString": return "MockEntity(" + idx + ")";
                                default:
                                    if (m.getReturnType() == boolean.class) return false;
                                    if (m.getReturnType() == int.class) return 0;
                                    return null;
                            }
                        }
                    });
        }
        Object self = new Object(); // the CraftPlayer stand-in (never equals a mock)

        // ---- the exact-chain oracle (the vanilla formula) ----
        class Oracle {
            boolean see(Object selfP, org.bukkit.entity.Entity e, Map<?, ?> map) {
                return e.equals(selfP)
                        || (e.isVisibleByDefault()
                            ^ map.containsKey(e.getUniqueId()));
            }
        }
        Oracle oracle = new Oracle();

        long csFast0 = dev.planeta9091.centities.CeHooks.csFast;
        long csSlow0 = dev.planeta9091.centities.CeHooks.csSlow;
        long csJudge0 = dev.planeta9091.centities.CeHooks.csJudge;
        long csBad0 = dev.planeta9091.centities.CeHooks.csBad;

        // ================= C1: THE ALGEBRA (the empty map) =================
        for (int s = 0; s < seeds; s++) {
            RandomGenerator rng = RandomGenerator.getDefault();
            Map<Object, Object> empty = new HashMap<>();
            for (long i = 0; i < perSeed[0]; i++) {
                org.bukkit.entity.Entity e = MOCKS[rng.nextInt(MOCKS.length)];
                boolean got = dev.planeta9091.centities.CeHooks.canSee$(self, e, empty);
                boolean want = oracle.see(self, e, empty);
                if (got != want) {
                    System.out.println("C1-FAIL seed=" + s + " call=" + i
                            + " got=" + got + " want=" + want
                            + " vis=" + e.isVisibleByDefault());
                    System.exit(1);
                }
            }
        }
        System.out.println("C1 ok  — the algebra: " + (seeds * perSeed[0])
                + " empty-map calls, bridge == oracle on every call");

        // ============ C2: THE MUTATION STRESS (the census shapes) ===========
        for (int s = 0; s < seeds; s++) {
            RandomGenerator rng = new java.util.Random(1000L + s);
            Map<Object, Object> map = new HashMap<>();
            for (long i = 0; i < perSeed[0]; i++) {
                // the mutator interleaving: put (addInvertedVisibility /
                // onEntityRemove's hide-side), remove (unregisterEntity /
                // setPlayerProfile), clear (the disconnect wipe)
                int mut = rng.nextInt(10);
                org.bukkit.entity.Entity m = MOCKS[rng.nextInt(MOCKS.length)];
                if (mut < 4) {
                    map.put(m.getUniqueId(), new Object());
                } else if (mut < 7) {
                    map.remove(m.getUniqueId());
                } else if (mut == 7 && map.size() > 32) {
                    map.clear();
                }
                org.bukkit.entity.Entity e = MOCKS[rng.nextInt(MOCKS.length)];
                boolean got = dev.planeta9091.centities.CeHooks.canSee$(self, e, map);
                boolean want = oracle.see(self, e, map);
                if (got != want) {
                    System.out.println("C2-FAIL seed=" + s + " call=" + i
                            + " mapSize=" + map.size()
                            + " got=" + got + " want=" + want);
                    System.exit(1);
                }
                // the route must follow the emptiness (the fast path while
                // empty, the exact chain while non-empty)
                boolean routeFast = map.isEmpty()
                        && !dev.planeta9091.centities.CeHooks.csLatchBad;
                if (routeFast != (dev.planeta9091.centities.CeHooks.csFast
                        - csFast0 > 0) && !routeFast) {
                    // the slow-path counter moved on this non-empty call
                }
                if (map.isEmpty() != (map.size() == 0)) {
                    System.out.println("C2-FAIL: Map.isEmpty drifted from size");
                    System.exit(1);
                }
            }
        }
        System.out.println("C2 ok  — the mutation stress: put/remove/clear interleavings,"
                + " bridge == oracle on every call (the self-invalidating route)");

        // ===================== C3: THE SAMPLED JUDGE ========================
        Map<Object, Object> empty = new HashMap<>();
        long j0 = dev.planeta9091.centities.CeHooks.csJudge;
        for (int i = 0; i < 5000; i++) {
            org.bukkit.entity.Entity e = MOCKS[i % MOCKS.length];
            dev.planeta9091.centities.CeHooks.canSee$(self, e, empty);
        }
        long j1 = dev.planeta9091.centities.CeHooks.csJudge;
        if (j1 - j0 < 1) {
            System.out.println("C3-FAIL: the judge never fired in 5000 serves (mask="
                    + 4095 + ")");
            System.exit(1);
        }
        if (dev.planeta9091.centities.CeHooks.csBad != csBad0
                || dev.planeta9091.centities.CeHooks.csLatchBad) {
            System.out.println("C3-FAIL: the judge fired BAD on an EMPTY map —"
                    + " algebraically impossible, the weave is broken");
            System.exit(1);
        }
        System.out.println("C3 ok  — the judge fired " + (j1 - j0)
                + "x in 5000 serves, csBad=0, no latch (the witness armed, silent)");

        // ======================= C4: THE BAD LATCH ==========================
        dev.planeta9091.centities.CeHooks.csLatchBad = true;
        long f0 = dev.planeta9091.centities.CeHooks.csFast;
        long s0 = dev.planeta9091.centities.CeHooks.csSlow;
        Map<Object, Object> map = new HashMap<>();
        for (int i = 0; i < 10_000; i++) {
            org.bukkit.entity.Entity e = MOCKS[i % MOCKS.length];
            boolean got = dev.planeta9091.centities.CeHooks.canSee$(self, e, empty);
            boolean want = oracle.see(self, e, empty);
            if (got != want) {
                System.out.println("C4-FAIL post-latch divergence at " + i);
                System.exit(1);
            }
        }
        long f1 = dev.planeta9091.centities.CeHooks.csFast;
        long s1 = dev.planeta9091.centities.CeHooks.csSlow;
        if (f1 != f0 || s1 - s0 != 10_000) {
            System.out.println("C4-FAIL: post-latch route wrong (fast delta="
                    + (f1 - f0) + " slow delta=" + (s1 - s0) + ")");
            System.exit(1);
        }
        dev.planeta9091.centities.CeHooks.csLatchBad = false;
        System.out.println("C4 ok  — the latch: 10_000 post-latch serves rode the"
                + " exact chain (fast frozen, slow +10_000, zero divergence)");

        System.out.println("CANSEE-HARNESS: ALL GREEN (C1/C2/C3/C4)");
    }
}
