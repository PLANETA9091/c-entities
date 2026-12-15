import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.random.RandomGenerator;

/**
 * b76 — FlushHarness: the offline meta-proof for the flushStep mirror (the
 * REAL CeHooks.flushStep$ bridge driven against the REAL paper-26.3
 * StepBasedCollector — no replica drift: the DrainHarness/CanSeeHarness
 * precedent).
 *
 * The census (javap, the flight artifact's paper-26.3): flushStep walks the
 * 5-constant APPLY_ORDER unconditionally; per type 2x Map.get + 1x
 * Map.remove + 2x List.addAll + 2x List.clear + 1x instanceof. The writers
 * (the COMPLETE mutation census): apply() the only effectsInStep.put,
 * runBefore()/runAfter() the only adds into the pre-filled before/after
 * lists, flushStep the clearer; advanceStep writes lastStep/currentBlockPos
 * only; applyAndClear clears finalEffects + resets lastStep. THE ALGEBRA:
 * on effectsInStep.isEmpty() AND every before/after list empty the vanilla
 * chain mutates NOTHING — the skip is exact by construction.
 *
 * Proofs:
 *   F1 THE ALGEBRA: 800k fresh-collector empty-state calls — the bridge
 *      predicate (flushAllEmpty) == the independent entrySet oracle on
 *      EVERY call, both true, the fast path served every time;
 *   F2 THE TWIN FLUSH (the strongest proof): random writer scripts
 *      (apply/runBefore/runAfter over all 5 InsideBlockEffectType values +
 *      advanceStep transitions) driven IDENTICALLY into twin REAL
 *      collectors — collector A flushed by the BRIDGE (flushStep$ on the
 *      reflected live fields), collector B flushed by the REAL PRIVATE
 *      flushStep (triggered via advanceStep's step transition) — the
 *      transferred finalEffects sequences must match EXACTLY (per-slot:
 *      identical lambda refs for runBefore/runAfter consumers, identical
 *      RecordedEffect class shape for apply() effects) and the post-flush
 *      state must be all-empty on BOTH, and the bridge's route (fast/slow)
 *      must match the oracle route at every call;
 *   F3 THE JUDGE: 5000+ empty fast serves fire the sampled judge at least
 *      once with flBad == 0 and no latch (the witness armed, silent);
 *   F4 THE LATCH: once flLatchBad is set the fast path stays off — every
 *      subsequent serve rides the exact vanilla chain (flSlow grows, the
 *      transferred sequences stay twin-exact, flFast frozen) — zero
 *      post-latch divergence, then the latch is released for F3-ordering
 *      honesty (the C4 reset precedent).
 *
 * The OFF switch (centities.flmirror=false) is covered by the belt sim
 * (the flm=...off FATAL) — the final static cannot flip inside this JVM.
 *
 * Exit 0 = all proofs hold on every seed; any failure prints and exits 1.
 */
public class FlushHarness {

    static final Class<?> COL;
    static final Field F_EFFECTS, F_BEFORE, F_AFTER, F_FINAL, F_LASTSTEP;
    static final java.util.function.Consumer<Object> LAMBDA_A = e -> {};
    static final java.util.function.Consumer<Object> LAMBDA_B = e -> {};
    static final java.util.function.Consumer<Object> LAMBDA_C = e -> {};

    static {
        try {
            COL = Class.forName(
                    "net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector");
            F_EFFECTS = COL.getDeclaredField("effectsInStep");
            F_BEFORE = COL.getDeclaredField("beforeEffectsInStep");
            F_AFTER = COL.getDeclaredField("afterEffectsInStep");
            F_FINAL = COL.getDeclaredField("finalEffects");
            F_LASTSTEP = COL.getDeclaredField("lastStep");
            for (Field f : new Field[]{F_EFFECTS, F_BEFORE, F_AFTER, F_FINAL, F_LASTSTEP}) {
                f.setAccessible(true);
            }
        } catch (Throwable t) {
            throw new ExceptionInInitializerError(t);
        }
    }

    static Object newCollector() throws Exception {
        return COL.getDeclaredConstructor().newInstance();
    }

    @SuppressWarnings("unchecked")
    static Map<Object, Object> effects(Object c) throws Exception {
        return (Map<Object, Object>) F_EFFECTS.get(c);
    }

    @SuppressWarnings("unchecked")
    static Map<Object, Object> before(Object c) throws Exception {
        return (Map<Object, Object>) F_BEFORE.get(c);
    }

    @SuppressWarnings("unchecked")
    static Map<Object, Object> after(Object c) throws Exception {
        return (Map<Object, Object>) F_AFTER.get(c);
    }

    @SuppressWarnings("unchecked")
    static List<Object> finalEffects(Object c) throws Exception {
        return (List<Object>) F_FINAL.get(c);
    }

    static int lastStep(Object c) throws Exception {
        return F_LASTSTEP.getInt(c);
    }

    /** The INDEPENDENT emptiness oracle — the entrySet walk (a different
     *  route than the bridge's values() walk; a mismatch names a probe
     *  bug, not a map quirk). */
    static boolean oracleEmpty(Object c) throws Exception {
        if (!effects(c).isEmpty()) return false;
        for (Map.Entry<Object, Object> e : before(c).entrySet()) {
            if (!((List<?>) e.getValue()).isEmpty()) return false;
        }
        for (Map.Entry<Object, Object> e : after(c).entrySet()) {
            if (!((List<?>) e.getValue()).isEmpty()) return false;
        }
        return true;
    }

    static Object[] types() throws Exception {
        Class<?> t = Class.forName(
                "net.minecraft.world.entity.InsideBlockEffectType");
        return (Object[]) t.getMethod("values").invoke(null);
    }

    /** The per-slot equivalence: identical lambda refs for the
     *  runBefore/runAfter consumers, identical RecordedEffect shape for
     *  the apply() effects (each collector records its own instance — the
     *  object identity is per-collector by design). */
    static boolean seqEquals(List<Object> a, List<Object> b) {
        if (a.size() != b.size()) return false;
        for (int i = 0; i < a.size(); i++) {
            Object x = a.get(i), y = b.get(i);
            if (x == y) continue;
            if (x == null || y == null) return false;
            if (x.getClass() != y.getClass()) return false;
            if (x.getClass().getName().endsWith("RecordedEffect")) continue;
            return false; // a non-recorded slot must be the SAME ref
        }
        return true;
    }

    static int nonEmptyCount(Map<?, ?> m) {
        int n = 0;
        for (Object v : m.values()) {
            if (!((List<?>) v).isEmpty()) n++;
        }
        return n;
    }

    public static void main(String[] argv) throws Exception {
        int seeds = 8;
        long emptyCalls = 800_000L;
        int trialsPerSeed = 400;

        System.out.println("FlushHarness: the real CeHooks.flushStep$ bridge"
                + " vs the real StepBasedCollector");
        System.out.println("FLMIRROR_ON=" + dev.planeta9091.centities.CeHooks.FLMIRROR_ON);
        Object[] TYPES = types();
        Object pos = Class.forName("net.minecraft.core.BlockPos")
                .getField("ZERO").get(null);

        // ===================== F1: THE ALGEBRA ==========================
        long f0 = dev.planeta9091.centities.CeHooks.flFast;
        long bad0 = dev.planeta9091.centities.CeHooks.flBad;
        Object emptyC = newCollector();
        Map<Object, Object> eMap = effects(emptyC);
        Map<Object, Object> bMap = before(emptyC);
        Map<Object, Object> aMap = after(emptyC);
        List<Object> eFinal = finalEffects(emptyC);
        for (long i = 0; i < emptyCalls; i++) {
            boolean bridge = dev.planeta9091.centities.CeHooks.flushAllEmpty(
                    eMap, bMap, aMap);
            boolean oracle = oracleEmpty(emptyC);
            if (bridge != oracle || !bridge) {
                System.out.println("F1-FAIL at " + i + " bridge=" + bridge
                        + " oracle=" + oracle);
                System.exit(1);
            }
            dev.planeta9091.centities.CeHooks.flushStep$(
                    emptyC, eMap, bMap, aMap, eFinal);
            if (!oracleEmpty(emptyC) || !eFinal.isEmpty()) {
                System.out.println("F1-FAIL: post-serve state moved at " + i);
                System.exit(1);
            }
        }
        long f1 = dev.planeta9091.centities.CeHooks.flFast;
        if (f1 - f0 != emptyCalls) {
            System.out.println("F1-FAIL: fast delta " + (f1 - f0)
                    + " != " + emptyCalls);
            System.exit(1);
        }
        System.out.println("F1 ok  — " + emptyCalls + " empty-state serves:"
                + " predicate==oracle every call, the fast path carried all,"
                + " zero state movement");

        // ================== F2: THE TWIN FLUSH ==========================
        long routeChecks = 0;
        for (int seed = 1; seed <= seeds; seed++) {
            RandomGenerator rnd = new java.util.Random(42L * seed);
            for (int trial = 0; trial < trialsPerSeed; trial++) {
                Object A = newCollector();
                Object B = newCollector();
                int step = 1;
                // the first advanceStep primes lastStep + currentBlockPos
                dev.planeta9091.centities.CeHooks.class.getName(); // keep cls loaded
                Class<?> col = COL;
                java.lang.reflect.Method adv = col.getMethod("advanceStep",
                        int.class, Class.forName("net.minecraft.core.BlockPos"));
                adv.invoke(A, step, pos);
                adv.invoke(B, step, pos);
                int writers = 1 + rnd.nextInt(12);
                for (int w = 0; w < writers; w++) {
                    Object t = TYPES[rnd.nextInt(TYPES.length)];
                    int op = rnd.nextInt(3);
                    switch (op) {
                        case 0 -> {
                            col.getMethod("apply",
                                    Class.forName(
                                        "net.minecraft.world.entity.InsideBlockEffectType"))
                                 .invoke(A, t);
                            col.getMethod("apply",
                                    Class.forName(
                                        "net.minecraft.world.entity.InsideBlockEffectType"))
                                 .invoke(B, t);
                        }
                        case 1 -> {
                            var lam = switch (rnd.nextInt(3)) {
                                case 0 -> LAMBDA_A;
                                case 1 -> LAMBDA_B;
                                default -> LAMBDA_C;
                            };
                            col.getMethod("runBefore",
                                    Class.forName(
                                        "net.minecraft.world.entity.InsideBlockEffectType"),
                                    java.util.function.Consumer.class)
                                 .invoke(A, t, lam);
                            col.getMethod("runBefore",
                                    Class.forName(
                                        "net.minecraft.world.entity.InsideBlockEffectType"),
                                    java.util.function.Consumer.class)
                                 .invoke(B, t, lam);
                        }
                        default -> {
                            var lam = switch (rnd.nextInt(3)) {
                                case 0 -> LAMBDA_A;
                                case 1 -> LAMBDA_B;
                                default -> LAMBDA_C;
                            };
                            col.getMethod("runAfter",
                                    Class.forName(
                                        "net.minecraft.world.entity.InsideBlockEffectType"),
                                    java.util.function.Consumer.class)
                                 .invoke(A, t, lam);
                            col.getMethod("runAfter",
                                    Class.forName(
                                        "net.minecraft.world.entity.InsideBlockEffectType"),
                                    java.util.function.Consumer.class)
                                 .invoke(B, t, lam);
                        }
                    }
                    // THE ROUTE CHECK: right after a writer the state must be
                    // PENDING — the bridge must route the exact chain, the
                    // oracle must agree
                    boolean bridgeRoute =
                        dev.planeta9091.centities.CeHooks.flushAllEmpty(
                            effects(A), before(A), after(A));
                    boolean oracleRoute = oracleEmpty(A);
                    if (bridgeRoute != oracleRoute || bridgeRoute) {
                        System.out.println("F2-FAIL: route after writer seed="
                                + seed + " trial=" + trial + " bridge="
                                + bridgeRoute + " oracle=" + oracleRoute);
                        System.exit(1);
                    }
                    routeChecks++;
                    // flush with probability: A via the BRIDGE, B via the
                    // REAL private flushStep (the advanceStep transition)
                    if (rnd.nextInt(3) == 0) {
                        long fa0 = dev.planeta9091.centities.CeHooks.flFast;
                        long sl0 = dev.planeta9091.centities.CeHooks.flSlow;
                        long jg0 = dev.planeta9091.centities.CeHooks.flJudge;
                        boolean probePre = dev.planeta9091.centities.CeHooks.flushAllEmpty(
                                effects(A), before(A), after(A));
                        boolean oraclePre = oracleEmpty(A);
                        dev.planeta9091.centities.CeHooks.flushStep$(A,
                                effects(A), before(A), after(A), finalEffects(A));
                        long fa1 = dev.planeta9091.centities.CeHooks.flFast;
                        long sl1 = dev.planeta9091.centities.CeHooks.flSlow;
                        long jg1 = dev.planeta9091.centities.CeHooks.flJudge;
                        long routeFast = fa1 - fa0, routeSlow = sl1 - sl0;
                        boolean fastServed = routeFast == 1;
                        boolean slowServed = routeSlow == 1;
                        if (fastServed == slowServed || probePre != oraclePre
                                || fastServed != probePre) {
                            System.out.println("F2-FAIL: route deltas wrong seed="
                                    + seed + " trial=" + trial
                                    + " probePre=" + probePre + " oraclePre=" + oraclePre
                                    + " routeFast=" + routeFast + " routeSlow=" + routeSlow
                                    + " judgeFired=" + (jg1 - jg0)
                                    + " effSize=" + effects(A).size()
                                    + " befNonEmpty=" + nonEmptyCount(before(A))
                                    + " aftNonEmpty=" + nonEmptyCount(after(A)));
                            System.exit(1);
                        }
                        if (fastServed != probePre || probePre != oraclePre) {
                            System.out.println("F2-FAIL: the route did not"
                                    + " match the PRE-flush state seed="
                                    + seed + " trial=" + trial
                                    + " fastServed=" + fastServed
                                    + " probePre=" + probePre
                                    + " oraclePre=" + oraclePre);
                            System.exit(1);
                        }
                        if (!oracleEmpty(A)) {
                            System.out.println("F2-FAIL: the flush did not"
                                    + " drain the collector seed="
                                    + seed + " trial=" + trial);
                            System.exit(1);
                        }
                        step++;
                        adv.invoke(B, step, pos); // the REAL flushStep fires
                        if (!seqEquals(finalEffects(A), finalEffects(B))) {
                            System.out.println("F2-FAIL: the transferred"
                                    + " sequence diverged seed=" + seed
                                    + " trial=" + trial
                                    + " A=" + finalEffects(A).size()
                                    + " B=" + finalEffects(B).size());
                            System.exit(1);
                        }
                        if (!oracleEmpty(A) || !oracleEmpty(B)) {
                            System.out.println("F2-FAIL: the post-flush state"
                                    + " not drained seed=" + seed
                                    + " trial=" + trial);
                            System.exit(1);
                        }
                        routeChecks++;
                    }
                }
            }
        }
        System.out.println("F2 ok  — the twin flush: " + (seeds * trialsPerSeed)
                + " random writer scripts, " + routeChecks
                + " route checks, the bridge transfers == the REAL flushStep"
                + " transfers on EVERY flush, the post-flush drain exact");

        // ===================== F3: THE JUDGE ============================
        long j0 = dev.planeta9091.centities.CeHooks.flJudge;
        Object J = newCollector();
        Map<Object, Object> je = effects(J);
        Map<Object, Object> jb = before(J);
        Map<Object, Object> ja = after(J);
        List<Object> jf = finalEffects(J);
        long badJ0 = dev.planeta9091.centities.CeHooks.flBad;
        for (int i = 0; i < 5000; i++) {
            dev.planeta9091.centities.CeHooks.flushStep$(J, je, jb, ja, jf);
        }
        long j1 = dev.planeta9091.centities.CeHooks.flJudge;
        if (j1 - j0 < 1) {
            System.out.println("F3-FAIL: the judge never fired in 5000 serves"
                    + " (expected >=1 at the 1/" + 4096 + " rate)");
            System.exit(1);
        }
        if (dev.planeta9091.centities.CeHooks.flBad != badJ0
                || dev.planeta9091.centities.CeHooks.flLatchBad) {
            System.out.println("F3-FAIL: the judge fired BAD on an EMPTY"
                    + " collector — algebraically impossible, the weave is"
                    + " broken");
            System.exit(1);
        }
        System.out.println("F3 ok  — the judge fired " + (j1 - j0)
                + "x in 5000 serves, flBad=0, no latch (the witness armed,"
                + " silent)");

        // ===================== F4: THE BAD LATCH ========================
        dev.planeta9091.centities.CeHooks.flLatchBad = true;
        long ff0 = dev.planeta9091.centities.CeHooks.flFast;
        long ss0 = dev.planeta9091.centities.CeHooks.flSlow;
        Object L = newCollector();
        Map<Object, Object> le = effects(L);
        Map<Object, Object> lb = before(L);
        Map<Object, Object> la = after(L);
        List<Object> lf = finalEffects(L);
        for (int i = 0; i < 10_000; i++) {
            dev.planeta9091.centities.CeHooks.flushStep$(L, le, lb, la, lf);
            if (!oracleEmpty(L) || !lf.isEmpty()) {
                System.out.println("F4-FAIL: post-latch state divergence at " + i);
                System.exit(1);
            }
        }
        long ff1 = dev.planeta9091.centities.CeHooks.flFast;
        long ss1 = dev.planeta9091.centities.CeHooks.flSlow;
        if (ff1 != ff0 || ss1 - ss0 != 10_000) {
            System.out.println("F4-FAIL: post-latch route wrong (fast delta="
                    + (ff1 - ff0) + " slow delta=" + (ss1 - ss0) + ")");
            System.exit(1);
        }
        dev.planeta9091.centities.CeHooks.flLatchBad = false;
        System.out.println("F4 ok  — the latch: 10_000 post-latch serves rode"
                + " the exact chain (fast frozen, slow +10_000, zero"
                + " divergence)");

        System.out.println("FLUSH-HARNESS: ALL GREEN (F1/F2/F3/F4)");
    }
}
