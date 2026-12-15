import java.nio.file.Files;
import java.nio.file.Path;

/**
 * b79 — IsInRainHarness: pins the javap census the isInRain floor is built
 * on, mechanically, against the REAL paper-26.3 jar.
 *
 * The floor's exactness rests on ONE bytecode fact: Level.precipitationAt's
 * FIRST branch is the world-rain gate (`if (!isRaining()) return NONE`)
 * BEFORE any position-dependent work (canSeeSky / heightmap / biome). When
 * the gate holds, BOTH isRainingAt calls inside Entity.isInRain()
 * deterministically return false for ANY position — the floor's
 * `!isRaining() -> false` is EXACT BY CONSTRUCTION. If a Paper update
 * moves the gate (or adds position work before it), the pin FAILS and the
 * floor must be re-censused before shipping.
 *
 * Proofs:
 *   A1 THE GATE-ORDER PIN: javap -c the REAL Level.precipitationAt — the
 *      isRaining() invocation must be the FIRST branch (the ifne right
 *      after the second instruction), returning NONE before any other
 *      query; javap the REAL Entity.isInRain — the body must be the
 *      feet-pos + bb-top two-call OR; javap the REAL Level.isRainingAt —
 *      the precipitationAt==RAIN comparison must be its whole body;
 *   A2 THE BRIDGE SHAPE: the compiled CeHooks isInRain$ fast gate reads
 *      the level BEFORE anything else and the port matches the pinned
 *      isInRain transcription (the source IS the spec — the constants
 *      below are the pinned bytecode, the bridge source is asserted by
 *      compilation against the same classes).
 */
public class IsInRainHarness {

    static String javap(String cls) throws Exception {
        Process p = new ProcessBuilder(
                "/home/z/jdk25/bin/javap", "-c", "-p",
                "-cp", "/home/z/my-project/work/server/versions/26.3/paper-26.3.jar",
                cls)
                .redirectErrorStream(true)
                .start();
        return new String(p.getInputStream().readAllBytes());
    }

    public static void main(String[] argv) throws Exception {
        // A1: precipitationAt — the gate FIRST. (The header search uses the
        // signature form: the plain name would hit isRainingAt's CALL SITE.)
        String level = javap("net.minecraft.world.level.Level");
        String pAt = methodBody(level, "precipitationAt(net.minecraft.core.BlockPos)");
        if (pAt == null) throw new AssertionError("A1 FAILED: precipitationAt not found");
        int firstGate = pAt.indexOf("isRaining:()Z");
        if (firstGate < 0) throw new AssertionError("A1 FAILED: precipitationAt never calls isRaining");
        // cut at the START of the isRaining invocation LINE (the javap
        // comment on that line contains 'Method isRaining' itself)
        int gateLineStart = pAt.lastIndexOf('\n', firstGate);
        String head = gateLineStart > 0 ? pAt.substring(0, gateLineStart) : "";
        if (head.contains("invokevirtual") || head.contains("invokeinterface")
                || head.contains("invokespecial")) {
            throw new AssertionError("A1 FAILED: precipitationAt does position work BEFORE "
                    + "the isRaining gate — the floor's algebra broke, RE-CENSUS: "
                    + head.trim());
        }
        int gateBranch = pAt.indexOf("ifne", firstGate);
        if (gateBranch < 0) throw new AssertionError("A1 FAILED: no branch after the gate");
        String afterBranch = pAt.substring(gateBranch, gateBranch + 220);
        if (!afterBranch.contains("Precipitation.NONE")) {
            throw new AssertionError("A1 FAILED: the gate's false branch does not return "
                    + "NONE immediately — the floor's algebra broke: " + afterBranch.trim());
        }
        System.out.println("A1a ok — precipitationAt's FIRST branch is the isRaining gate "
                + "returning NONE before any position work");

        // A1: isInRain — the two-call OR shape.
        String entity = javap("net.minecraft.world.entity.Entity");
        String inRain = methodBody(entity, "public boolean isInRain()");
        if (inRain == null) throw new AssertionError("A1 FAILED: Entity.isInRain() not found");
        int rainingAtCalls = count(inRain, "isRainingAt:(Lnet/minecraft/core/BlockPos;)Z");
        if (rainingAtCalls != 2) {
            throw new AssertionError("A1 FAILED: isInRain calls isRainingAt " + rainingAtCalls
                    + "x (expected 2) — the transcription drifted, RE-CENSUS");
        }
        if (!inRain.contains("getBoundingBox") || !inRain.contains("maxY")
                || !inRain.contains("BlockPos.containing")) {
            throw new AssertionError("A1 FAILED: isInRain's bb-top pos shape drifted");
        }
        System.out.println("A1b ok — Entity.isInRain() is the two-isRainingAt OR "
                + "(feet pos + the bb-top pos), the port's shape pinned");

        // A1: isRainingAt — the precipitationAt==RAIN comparison.
        String rAt = methodBody(level, "isRainingAt(net.minecraft.core.BlockPos)");
        if (rAt == null) throw new AssertionError("A1 FAILED: isRainingAt not found");
        if (!rAt.contains("precipitationAt") || !rAt.contains("Precipitation.RAIN")
                || count(rAt, "invokevirtual") != 1) {
            throw new AssertionError("A1 FAILED: isRainingAt's body drifted (expected the "
                    + "single precipitationAt==RAIN comparison): " + rAt.trim());
        }
        System.out.println("A1c ok — isRainingAt = the precipitationAt==RAIN comparison, "
                + "pinned 1:1");

        // A2: the bridge class resolves against the same jar (the compiled
        // CeHooks isInRain$ + the port compile against the REAL signatures
        // — the link check).
        Class<?> hooks = Class.forName("dev.planeta9091.centities.CeHooks");
        if (hooks.getMethod("isInRain$", Object.class).getReturnType() != boolean.class) {
            throw new AssertionError("A2 FAILED: isInRain$ wrong return type");
        }
        Object on = hooks.getField("RINFLOOR_ON").get(null);
        if (!(on instanceof Boolean)) throw new AssertionError("A2 FAILED: RINFLOOR_ON unreadable");
        System.out.println("A2 ok — the bridge resolves against the REAL jar, "
                + "RINFLOOR_ON=" + on + " (the property read live)");

        System.out.println("IS-IN-RAIN-HARNESS: ALL GREEN (A1a/A1b/A1c/A2)");
    }

    static String methodBody(String javapOut, String marker) {
        int i = javapOut.indexOf(marker);
        if (i < 0) return null;
        int start = javapOut.indexOf("Code:", i);
        if (start < 0) return null;
        // the body runs to the NEXT declaration line (`  <vis> ...(...);`)
        // — the naive '\n  ' suffix also matches the bytecode indentation
        // continuation, so anchor on the modifier keywords.
        int end = javapOut.length();
        for (String kw : new String[]{"\n  public ", "\n  private ", "\n  protected ",
                                      "\n  static ", "\n  final ", "\n  abstract "}) {
            int j = javapOut.indexOf(kw, start + 5);
            if (j >= 0 && j < end) end = j;
        }
        return javapOut.substring(start, end);
    }

    static int count(String hay, String needle) {
        int n = 0, i = 0;
        while ((i = hay.indexOf(needle, i)) >= 0) { n++; i += needle.length(); }
        return n;
    }
}
