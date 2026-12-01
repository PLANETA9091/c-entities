import java.lang.reflect.Method;
import java.nio.file.*;
import java.util.jar.JarFile;

/** b24 PFC local reproduction of BOTH replace_body weaves through the
 *  embedded SdkAsmHelper: feeds the EXACT serialized specs the Rust side
 *  builds for (1) LivingEntity.isCollidable(Z)Z -> collidable$ (the NEW
 *  shape: a boolean-returning bridge — the previous replace_body bridges
 *  were V or L-returning) and (2) NewChunkHolder.updateCurrentState(
 *  FullChunkStatus)V -> stateUpd$ (an Object-typed receiver bridge). The
 *  probe makes the helper's LAST_ERROR visible and dumps the patched
 *  bytes for the verifier step (EdgetVerify pattern). */
public class PfcProbe {
    static void pushStr(java.io.ByteArrayOutputStream out, String s) {
        int len = s.length();
        out.write((len >>> 8) & 0xFF);
        out.write(len & 0xFF);
        for (int i = 0; i < len; i++) out.write(s.charAt(i) & 0xFF);
    }

    static byte[] weave(Method rewrite, byte[] cls, String m, String d,
                        String bridge, String bd, int[][] args) throws Exception {
        java.io.ByteArrayOutputStream spec = new java.io.ByteArrayOutputStream();
        spec.write(1); // version
        spec.write(1); // op = REPLACE_BODY
        pushStr(spec, m);
        pushStr(spec, d);
        pushStr(spec, "dev/planeta9091/centities/CeHooks");
        pushStr(spec, bridge);
        pushStr(spec, bd);
        spec.write(args.length);
        for (int[] a : args) {
            spec.write((a[0] >>> 8) & 0xFF);
            spec.write(a[0] & 0xFF);
            spec.write(a[1]);
        }
        Object res = rewrite.invoke(null, cls, spec.toByteArray());
        if (res == null) {
            Method le = rewrite.getDeclaringClass().getDeclaredMethod("lastError");
            le.setAccessible(true);
            System.out.println(m + ": RESULT null — LAST_ERROR=" + le.invoke(null));
            return null;
        }
        byte[] out = (byte[]) res;
        System.out.println(m + ": RESULT bytes=" + out.length + " (in=" + cls.length
                + ", delta=" + (out.length - cls.length) + ")");
        return out;
    }

    public static void main(String[] args) throws Exception {
        String jar = "/home/z/my-project/work/paper-boot/paper-26.3.jar";
        byte[] leBytes, nchBytes;
        try (JarFile jf = new JarFile(jar)) {
            leBytes = jf.getInputStream(jf.getJarEntry(
                    "net/minecraft/world/entity/LivingEntity.class")).readAllBytes();
            nchBytes = jf.getInputStream(jf.getJarEntry(
                    "ca/spottedleaf/moonrise/patches/chunk_system/scheduling/NewChunkHolder.class")).readAllBytes();
        }
        System.out.println("LivingEntity bytes: " + leBytes.length
                + "  NewChunkHolder bytes: " + nchBytes.length);

        Class<?> helper = Class.forName("dev.dist.SdkAsmHelper");
        Method rewrite = helper.getDeclaredMethod("rewrite", byte[].class, byte[].class);
        rewrite.setAccessible(true);

        // 1) LivingEntity.isCollidable(Z)Z -> collidable$ — the boolean
        //    return shape (ty 'I' on slot 1 = the boolean local).
        byte[] leOut = weave(rewrite, leBytes, "isCollidable", "(Z)Z",
                "collidable$", "(Ljava/lang/Object;Z)Z",
                new int[][]{{0, 'L'}, {1, 'I'}});
        // 2) NewChunkHolder.updateCurrentState(FullChunkStatus)V -> stateUpd$.
        byte[] nchOut = weave(rewrite, nchBytes, "updateCurrentState",
                "(Lnet/minecraft/server/level/FullChunkStatus;)V",
                "stateUpd$", "(Ljava/lang/Object;Ljava/lang/Object;)V",
                new int[][]{{0, 'L'}, {1, 'L'}});

        if (leOut == null || nchOut == null) {
            System.out.println("VERIFY: FAILED (a weave returned null)");
            System.exit(2);
        }
        Files.createDirectories(Path.of("/tmp/pfc_probe"));
        Files.write(Path.of("/tmp/pfc_probe/LivingEntity.patched.class"), leOut);
        Files.write(Path.of("/tmp/pfc_probe/NewChunkHolder.patched.class"), nchOut);
        System.out.println("dumped to /tmp/pfc_probe/ for the verifier step");
    }
}
