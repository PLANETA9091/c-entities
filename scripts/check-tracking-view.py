"""Exercise the actual worker cache with colliding chunks, world swaps and epoch wrap."""
from pathlib import Path
import subprocess
import tempfile

root = Path(__file__).resolve().parents[1]
src = (root / "crates/centities-module/sources/java/CeHooks.java").read_text()
start = src.index("    private static final class TrackingView {")
end = src.index("\n    }", start) + len("\n    }")
cache = src[start:end].replace("net.minecraft.server.level.", "")
cache = cache.replace("ca.spottedleaf.moonrise.common.PlatformHooks", "PlatformHooks")

fixture = """
class CheckView {
    static class ServerPlayer { int distance = 8; }
    static class PlatformHooks {
        static final PlatformHooks INSTANCE = new PlatformHooks();
        static PlatformHooks get() { return INSTANCE; }
        int getSendViewDistance(ServerPlayer p) { return p.distance; }
    }
    static class ChunkMap {
        int calls;
        boolean loaded;
        boolean isChunkTracked(ServerPlayer p, int x, int z) {
            calls++;
            return loaded && x >= 0 && z < 0 && p.distance > 0;
        }
    }
    static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }
"""
checks = """
    public static void main(String[] args) {
        TrackingView view = new TrackingView();
        ServerPlayer a = new ServerPlayer(), b = new ServerPlayer();
        ChunkMap m = new ChunkMap(), other = new ChunkMap();
        m.loaded = true;
        check(view.distance(a, m) == 8);
        for (int i = 0; i < 200000; i++) check(view.tracked(m, a, 17, -1));
        check(m.calls == 1);
        check(!view.tracked(m, a, 17 - 1024, -1));
        check(view.tracked(m, a, 17, -1));
        check(m.calls == 3);
        b.distance = 0;
        check(view.distance(b, m) == 0);
        check(!view.tracked(m, b, 17, -1));
        check(view.distance(a, other) == 8);
        check(!view.tracked(other, a, 17, -1));
        view.reset();
        other.loaded = true;
        a.distance = 12;
        check(view.distance(a, other) == 12);
        check(view.tracked(other, a, 17, -1));
        view.epoch = -2;
        view.reset();
        m.loaded = false;
        view.distance(a, m);
        check(!view.tracked(m, a, 17, -1));
        check(!view.tracked(m, a, 0, 0));
        check(m.calls == 6);
        System.out.println("TrackingView cache checks passed");
    }
}
"""
with tempfile.TemporaryDirectory() as tmp:
    path = Path(tmp) / "CheckView.java"
    path.write_text(fixture + cache + checks)
    subprocess.run(["java", "-Xmx64m", "-XX:ActiveProcessorCount=1", str(path)], check=True)
