import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.util.zip.ZipFile;

import dev.dist.SdkAsmHelper;

/**
 * b178 rc2: the chain composition verifier — replays the EXACT precompute
 * chain on the real ActivationRange bytes (both orders), then forces the
 * JVM to define+verify the result in a fresh loader (the b15 WeaveVerify
 * shape — the same gate that caught the LVT bug as INVALID_CLASS_FORMAT).
 * The bridge (CeHooks) is STUBBED on the classpath (a minimal class with
 * the two bridge signatures) so the verification resolves the invokestatic
 * target without the full module.
 */
public final class ChainVerify {

    static DataOutputStream spec() { return null; }

    static void utf(DataOutputStream d, String s) throws Exception {
        byte[] x = s.getBytes("UTF-8");
        d.writeShort(x.length);
        d.write(x);
    }

    static byte[] replaceBodySpec() throws Exception {
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        DataOutputStream d = new DataOutputStream(b);
        d.writeByte(1);   // version
        d.writeByte(1);   // op REPLACE_BODY
        utf(d, "activateEntities");
        utf(d, "(Lnet/minecraft/world/level/Level;)V");
        utf(d, "dev/planeta9091/centities/CeHooks");
        utf(d, "activateEntities");
        utf(d, "(Lnet/minecraft/world/level/Level;)V");
        d.writeByte(1);   // argCount
        d.writeShort(0);  // slot 0
        d.writeByte('L'); // type
        return b.toByteArray();
    }

    static byte[] earlyReturnSpec() throws Exception {
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        DataOutputStream d = new DataOutputStream(b);
        d.writeByte(1);   // version
        d.writeByte(4);   // op EARLY_RETURN_GUARD
        utf(d, "checkIfActive");
        utf(d, "(Lnet/minecraft/world/entity/Entity;)Z");
        utf(d, "dev/planeta9091/centities/CeHooks");
        utf(d, "nativeMobTracked");
        utf(d, "(Lnet/minecraft/world/entity/Entity;)Z");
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

    static byte[] invoke(String name, byte[] cls, byte[] spec) throws Exception {
        byte[] res = SdkAsmHelper.rewrite(cls, spec);
        if (res == null) throw new IllegalStateException(name + " returned null");
        System.out.println(name + ": " + cls.length + " -> " + res.length);
        return res;
    }

    static void verify(String label, byte[] bytes) throws Exception {
        final byte[] b = bytes;
        ClassLoader cl = new ClassLoader(getClass().getClassLoader()) {
            @Override
            protected Class<?> findClass(String name)
                    throws ClassNotFoundException {
                if (name.equals("net.minecraft.server.level.ChunkMap$TrackedEntity")
                        || name.equals("net.minecraft.world.entity.Entity")) {
                    throw new ClassNotFoundException(name);
                }
                return super.loadClass(name);
            }
        };
        Class<?> c = new java.lang.reflect.Method[0].length >= 0
                ? define(cl, label, b) : null;
        System.out.println(label + ": DEFINE OK (" + c.getName() + ")");
    }

    static Class<?> define(ClassLoader cl, String label, byte[] b)
            throws Exception {
        java.lang.reflect.Method m = ClassLoader.class.getDeclaredMethod(
                "defineClass", String.class, byte[].class, int.class,
                int.class);
        m.setAccessible(true);
        return (Class<?>) m.invoke(cl, (String) null, b, 0, b.length);
    }

    public static void main(String[] args) throws Exception {
        String jar = System.getProperty("paper.jar");
        byte[] orig = readEntry(jar,
                "io/papermc/paper/entity/activation/ActivationRange.class");
        System.out.println("orig ActivationRange.class: " + orig.length
                + " bytes");

        byte[] rb = replaceBodySpec();
        byte[] gr = earlyReturnSpec();

        // order A: replace_body FIRST (the b178-rc2 shipped shape)
        try {
            byte[] a = invoke("replace_body", orig, rb);
            a = invoke("guard", a, gr);
            verify("chain A (body->guard)", a);
        } catch (Throwable t) {
            System.out.println("chain A (body->guard): FAIL " + t);
        }
        // order B: guard FIRST (the b178-rc1 shape)
        try {
            byte[] b = invoke("guard", orig, gr);
            b = invoke("replace_body", b, rb);
            verify("chain B (guard->body)", b);
        } catch (Throwable t) {
            System.out.println("chain B (guard->body): FAIL " + t);
        }
        // order C: the replace_body alone (the proven shape)
        try {
            byte[] c = invoke("replace_body", orig, rb);
            verify("solo body", c);
        } catch (Throwable t) {
            System.out.println("solo body: FAIL " + t);
        }
        // order D: the guard alone (the proven shape)
        try {
            byte[] d = invoke("guard", orig, gr);
            verify("solo guard", d);
        } catch (Throwable t) {
            System.out.println("solo guard: FAIL " + t);
        }
    }
}
