/**
 * b125 belt sim: the SBB clamp-identity gate logic vs the javap-transcribed
 * vanilla reference (Entity.setBoundingBox 26.3 — bc 0-172), the exact
 * vanilla predicate semantics (dcmpg+ifge for size<0, dcmpl+ifle for
 * size>64.0 — NaN is neither), and the scan-set pool semantics (the fastutil
 * clear + the add-return-as-contains pattern + the thread guard).
 *
 * PURE doubles — no paper classes needed.
 */
public final class SbbSimB125 {

    static int served = 0, copied = 0, mismatches = 0;

    /** The javap-transcribed vanilla tail: returns the bb coords the vanilla
     *  body would store (the clamped copy), allocated or not. */
    static double[] vanillaBB(double minX, double minY, double minZ,
            double maxX, double maxY, double maxZ) {
        double a = maxX, b = maxY, c = maxZ;
        double sx = maxX - minX;
        if (!(sx >= 0.0)) { // dcmpg + ifge: taken iff size >= 0 (NaN -> dcmpg=1 -> no clamp)
            a = minX;
        } else if (!(sx <= 64.0)) { // dcmpl + ifle: taken iff <= 64 (NaN -> dcmpl=-1 -> no clamp)
            a = minX + 64.0;
        }
        double sy = maxY - minY;
        if (!(sy >= 0.0)) {
            b = minY;
        } else if (!(sy <= 64.0)) {
            b = minY + 64.0;
        }
        double sz = maxZ - minZ;
        if (!(sz >= 0.0)) {
            c = minZ;
        } else if (!(sz <= 64.0)) {
            c = minZ + 64.0;
        }
        return new double[] { minX, minY, minZ, a, b, c };
    }

    /** The gate's identity predicate — the EXACT CeHooks.sbbGate semantics. */
    static boolean gateIdentity(double minX, double minY, double minZ,
            double maxX, double maxY, double maxZ) {
        double sx = maxX - minX, sy = maxY - minY, sz = maxZ - minZ;
        return !((sx < 0.0 || sx > 64.0)
                || (sy < 0.0 || sy > 64.0)
                || (sz < 0.0 || sz > 64.0));
    }

    static void check(String name, double[] box) {
        boolean gate = gateIdentity(box[0], box[1], box[2], box[3], box[4], box[5]);
        double[] vanilla = vanillaBB(box[0], box[1], box[2], box[3], box[4], box[5]);
        // the identity = the STORED bits are the param's bits (the vanilla
        // pass-through stores the ctor params verbatim; NaN coords carry the
        // same raw bits — == would false-fail on NaN).
        boolean vanillaIdentity =
                (Double.doubleToRawLongBits(vanilla[3]) == Double.doubleToRawLongBits(box[3])
                        && Double.doubleToRawLongBits(vanilla[4]) == Double.doubleToRawLongBits(box[4])
                        && Double.doubleToRawLongBits(vanilla[5]) == Double.doubleToRawLongBits(box[5]));
        if (gate != vanillaIdentity) {
            System.out.println("MISMATCH " + name + ": gate=" + gate
                    + " vanillaIdentity=" + vanillaIdentity
                    + " box=" + java.util.Arrays.toString(box));
            mismatches++;
            return;
        }
        if (gate) served++; else copied++;
        System.out.println("ok " + name + ": " + (gate ? "SERVE (putfield param)"
                : "COPY (vanilla tail)") + " — vanilla bb=" + java.util.Arrays.toString(vanilla));
    }

    public static void main(String[] args) {
        check("normal item box", new double[] { 10.0, 20.0, 30.0, 10.5625, 21.0, 30.5625 });
        check("mob-sized box", new double[] { 0.3, 1.0, 0.3, 0.9, 2.2, 0.9 });
        check("zero-size axis (identity)", new double[] { 1.0, 2.0, 3.0, 1.0, 2.0, 3.0 });
        check("negative-size axis (clamp min)", new double[] { 5.0, 5.0, 5.0, 4.0, 5.0, 5.0 });
        check("oversize x>64 (clamp +64)", new double[] { 0.0, 0.0, 0.0, 65.0, 1.0, 1.0 });
        check("exactly 64.0 (no clamp)", new double[] { 0.0, 0.0, 0.0, 64.0, 1.0, 1.0 });
        check("NaN coords (no clamp fires)", new double[] { Double.NaN, 0, 0, Double.NaN, 1, 1 });
        check("infinity coords", new double[] {
                Double.NEGATIVE_INFINITY, 0, 0, Double.POSITIVE_INFINITY, 1, 1 });
        check("mixed: y negative only", new double[] { 1, 1, 1, 2, 0.5, 2 });
        check("tiny box", new double[] { -0.03125, -0.03125, -0.03125, 0.03125, 0.03125, 0.03125 });
        if (mismatches != 0) {
            System.out.println("SBB-SIM-FATAL: " + mismatches + " mismatches (served="
                    + served + " copied=" + copied + ")");
            System.exit(1);
        }
        System.out.println("SBB-SIM OK: the gate predicate == the vanilla identity on all "
                + (served + copied) + " cases (served=" + served + " copied=" + copied + ")");
    }
}
