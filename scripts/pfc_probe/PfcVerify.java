import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.*;

/** b24 PFC verifier step (the EdgetVerify pattern): define BOTH patched
 *  classes into a fresh loader whose parent is the platform loader and
 *  whose CP = paper jar + the compiled CeHooks classes + the ASM jars.
 *  defineClass runs the JVM verifier (COMPUTE_FRAMES output must resolve:
 *  the CeHooks bridge + every paper type the new bodies touch). */
public class PfcVerify {

    static class DefLoader extends URLClassLoader {
        DefLoader(URL[] urls) {
            super(urls, ClassLoader.getPlatformClassLoader());
        }

        Class<?> def(String n, byte[] b) {
            return defineClass(n, b, 0, b.length);
        }
    }

    public static void main(String[] args) throws Exception {
        String jar = "/home/z/my-project/work/paper-boot/paper-26.3.jar";
        String cls = "/home/z/my-project/work/c-entities/target/debug/build/"
                + "centities-module/677a1dd87726d56e/out/classes";
        String libs = "/home/z/my-project/work/paper-boot/libraries";
        java.util.List<URL> urls = new java.util.ArrayList<>();
        urls.add(java.net.URI.create("file://" + jar).toURL());
        urls.add(java.net.URI.create("file://" + cls + "/").toURL());
        try (java.util.stream.Stream<Path> walk = Files.walk(Path.of(libs))) {
            walk.filter(p -> p.toString().endsWith(".jar")).sorted()
                    .forEach(p -> {
                        try {
                            urls.add(p.toUri().toURL());
                        } catch (Exception ignored) {
                        }
                    });
        }
        System.out.println("loader CP: " + urls.size() + " URLs");
        try (DefLoader loader = new DefLoader(urls.toArray(new URL[0]))) {
            byte[] le = Files.readAllBytes(
                    Path.of("/tmp/pfc_probe/LivingEntity.patched.class"));
            byte[] nch = Files.readAllBytes(
                    Path.of("/tmp/pfc_probe/NewChunkHolder.patched.class"));
            Class<?> leC = loader.def("net.minecraft.world.entity.LivingEntity", le);
            Class<?> nchC = loader.def(
                    "ca.spottedleaf.moonrise.patches.chunk_system.scheduling.NewChunkHolder",
                    nch);
            System.out.println("VERIFY: OK — LivingEntity defined (verify passed, "
                    + leC.getName() + ")");
            System.out.println("VERIFY: OK — NewChunkHolder defined (verify passed, "
                    + nchC.getName() + ")");
            // resolve the bridge on the woven path: the collidable$ +
            // stateUpd$ methods must link against the compiled CeHooks
            Class<?> hooks = Class.forName(
                    "dev.planeta9091.centities.CeHooks", true, loader);
            System.out.println("bridge resolves: "
                    + hooks.getDeclaredMethod("collidable$", Object.class, boolean.class)
                    + " / " + hooks.getDeclaredMethod("stateUpd$",
                            Object.class, Object.class));
        }
        System.out.println("PFC PROBE-CHAIN COMPLETE: weave OK + verify OK + bridge links");
    }
}
