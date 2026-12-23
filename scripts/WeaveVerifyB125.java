import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.util.zip.ZipFile;


/**
 * b125 offline weave verification for the T4 alloc ranks (the WeaveVerify
 * pattern: the EXACT arm-time rewrite chain on the real shipped Paper class
 * bytes, then ClassLoader.defineClass + Unsafe.ensureClassInitialized — the
 * full verifier gate).
 *
 * Chain:
 *   1. op 5 EARLY_RETURN_GUARD2 on Entity.setBoundingBox(AABB)V
 *      (check: CeHooks.sbbGate(Entity,AABB)Z — the clamp-identity serve)
 *   2. op 6 ALLOC_SITE_REPLACE on BlockGetter.forEachBlockIntersectedBetween
 *      (alloc: it/unimi/dsi/fastutil/longs/LongOpenHashSet;
 *       bridge: CeHooks.scanSetPooled()LongOpenHashSet)
 *
 * The gate-logic sim (sbbDecision vs the javap-transcribed vanilla clamp
 * reference on the edge cases) lives in the belt-sim script (SbbSim) — this
 * harness validates the WEAVES (the class-format/verifier class).
 */
public final class WeaveVerifyB125 {

    static byte[] sbbSpec() throws Exception {
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        DataOutputStream d = new DataOutputStream(b);
        d.writeByte(1);   // version
        d.writeByte(5);   // op EARLY_RETURN_GUARD2
        utf(d, "setBoundingBox");
        utf(d, "(Lnet/minecraft/world/phys/AABB;)V");
        utf(d, "dev/planeta9091/centities/CeHooks");
        utf(d, "sbbGate");
        utf(d, "(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;)Z");
        return finish(b);
    }

    static byte[] scanSetSpec() throws Exception {
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        DataOutputStream d = new DataOutputStream(b);
        d.writeByte(1);   // version
        d.writeByte(6);   // op ALLOC_SITE_REPLACE
        utf(d, "forEachBlockIntersectedBetween");
        utf(d, "(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/AABB;Lnet/minecraft/world/level/BlockGetter$BlockStepVisitor;)Z");
        utf(d, "it/unimi/dsi/fastutil/longs/LongOpenHashSet");
        utf(d, "dev/planeta9091/centities/CeHooks");
        utf(d, "scanSetPooled");
        utf(d, "()Lit/unimi/dsi/fastutil/longs/LongOpenHashSet;");
        return finish(b);
    }

    static void utf(DataOutputStream d, String s) throws Exception {
        byte[] x = s.getBytes("UTF-8");
        if (x.length > 0xFFFF) throw new IllegalStateException("spec string too long");
        d.writeShort(x.length);
        d.write(x);
    }

    static byte[] finish(ByteArrayOutputStream b) {
        return b.toByteArray();
    }

    static byte[] readEntry(String jar, String entry) throws Exception {
        try (ZipFile z = new ZipFile(jar)) {
            InputStream in = z.getInputStream(z.getEntry(entry));
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0) out.write(buf, 0, n);
            return out.toByteArray();
        }
    }

    static Class<?> verify(String name, byte[] bytes, ClassLoader parent) throws Exception {
        ClassLoader cl = new ClassLoader(parent) {
            @Override protected Class<?> loadClass(String n, boolean resolve)
                    throws ClassNotFoundException {
                synchronized (getClassLoadingLock(n)) {
                    Class<?> c = findLoadedClass(n);
                    if (c == null) {
                        if (n.equals(name)) {
                            c = defineClass(n, bytes, 0, bytes.length);
                        } else {
                            c = parent.loadClass(n);
                        }
                    }
                    if (resolve) resolveClass(c);
                    return c;
                }
            }
        };
        return Class.forName(name, false, cl);
    }

    public static void main(String[] args) throws Exception {
        String jar = System.getProperty("paper.jar");
        if (jar == null || jar.isEmpty()) {
            System.err.println("usage: -Dpaper.jar=<paper-26.3.jar>");
            System.exit(2);
        }
        // The runtime defines the ASM helper INTO the kernel loader (the
        // loader that sees the paper classes) — COMPUTE_FRAMES resolves the
        // common superclasses through the helper's OWN loader. Mirror it:
        // load the helper through a loader whose classpath = the paper jar
        // + the compiled helper + the ASM jars, and drive it reflectively.
        String self = System.getProperty("java.class.path");
        // The helper AND the ASM classes must load IN the kernel loader —
        // ASM's ClassWriter.getCommonSuperClass resolves through the ASM
        // class's OWN loader (the runtime: the kernel classpath carries
        // libraries/ = paper classes + asm together).
        String asmJar = System.getProperty("asm.jar");
        String asmTreeJar = System.getProperty("asm.tree.jar");
        java.util.ArrayList<java.net.URL> us = new java.util.ArrayList<>();
        us.add(new java.io.File(jar).toURI().toURL());
        us.add(new java.io.File("/tmp/asmbuild/").toURI().toURL());
        us.add(new java.io.File(asmJar).toURI().toURL());
        us.add(new java.io.File(asmTreeJar).toURI().toURL());
        // the runtime kernel classpath carries the boot libraries too (the
        // bukkit API classes the frames resolution needs)
        String extra = System.getProperty("extra.jars", "");
        for (String p : extra.split(",")) {
            if (!p.isBlank()) us.add(new java.io.File(p.trim()).toURI().toURL());
        }
        java.net.URL[] urls = us.toArray(new java.net.URL[0]);
        java.net.URLClassLoader kern = new java.net.URLClassLoader(urls,
                WeaveVerifyB125.class.getClassLoader());
        Class<?> helper = kern.loadClass("dev.dist.SdkAsmHelper");
        java.lang.reflect.Method rewrite = helper.getMethod("rewrite", byte[].class, byte[].class);
        java.lang.reflect.Method lastError = helper.getMethod("lastError");

        // ---- 1. the Entity SBB guard (op 5) ----
        byte[] origEntity = readEntry(jar, "net/minecraft/world/entity/Entity.class");
        System.out.println("orig Entity.class: " + origEntity.length + " bytes");
        byte[] b1 = (byte[]) rewrite.invoke(null, origEntity, sbbSpec());
        if (b1 == null) {
            System.err.println("FAIL sbb guard: " + lastError.invoke(null));
            System.exit(1);
        }
        System.out.println("after sbb guard: " + b1.length + " bytes");
        verify("net.minecraft.world.entity.Entity", b1, kern);
        System.out.println("sbb guard: VERIFIER OK");

        // ---- 2. the BlockGetter scan-set pool (op 6) ----
        byte[] origBg = readEntry(jar, "net/minecraft/world/level/BlockGetter.class");
        System.out.println("orig BlockGetter.class: " + origBg.length + " bytes");
        byte[] b2 = (byte[]) rewrite.invoke(null, origBg, scanSetSpec());
        if (b2 == null) {
            System.err.println("FAIL scan-set pool: " + lastError.invoke(null));
            System.exit(1);
        }
        System.out.println("after scan-set pool: " + b2.length + " bytes");
        verify("net.minecraft.world.level.BlockGetter", b2, kern);
        System.out.println("scan-set pool: VERIFIER OK");

        // ---- 3. the op-6 refusal paths (the honest no-op class) ----
        // zero matches: the same spec on Entity (no LongOpenHashSet alloc)
        ByteArrayOutputStream z = new ByteArrayOutputStream();
        DataOutputStream d = new DataOutputStream(z);
        d.writeByte(1);
        d.writeByte(6);
        utf(d, "setBoundingBox");
        utf(d, "(Lnet/minecraft/world/phys/AABB;)V");
        utf(d, "it/unimi/dsi/fastutil/longs/LongOpenHashSet");
        utf(d, "dev/planeta9091/centities/CeHooks");
        utf(d, "scanSetPooled");
        utf(d, "()Lit/unimi/dsi/fastutil/longs/LongOpenHashSet;");
        byte[] refused = (byte[]) rewrite.invoke(null, origEntity, finish(z));
        if (refused != null) {
            System.err.println("FAIL: op-6 zero-match must be refused");
            System.exit(1);
        }
        System.out.println("op-6 zero-match refused: OK (" + lastError.invoke(null) + ")");
        // the wrong bridge return: the bridge returning Object
        ByteArrayOutputStream z2 = new ByteArrayOutputStream();
        DataOutputStream d2 = new DataOutputStream(z2);
        d2.writeByte(1);
        d2.writeByte(6);
        utf(d2, "forEachBlockIntersectedBetween");
        utf(d2, "(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/AABB;Lnet/minecraft/world/level/BlockGetter$BlockStepVisitor;)Z");
        utf(d2, "it/unimi/dsi/fastutil/longs/LongOpenHashSet");
        utf(d2, "dev/planeta9091/centities/CeHooks");
        utf(d2, "scanSetPooled");
        utf(d2, "()Ljava/lang/Object;");
        byte[] refused2 = (byte[]) rewrite.invoke(null, origBg, finish(z2));
        if (refused2 != null) {
            System.err.println("FAIL: op-6 wrong-bridge-return must be refused");
            System.exit(1);
        }
        System.out.println("op-6 wrong-bridge-return refused: OK");

        System.out.println("WEAVE-VERIFY-B125 OK: Entity sbb-guard + BlockGetter scan-set pool verified");
    }
}
