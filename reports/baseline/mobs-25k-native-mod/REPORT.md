# Baseline run: `mobs-25k-native-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25055 -> 25047) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 13.421 / 22.174 / 93.308 / 211.120 |
| MSPT mean, ms | 18.492 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1284.0 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 3.17% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 3.12% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17838` |
| 3 | 2.83% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 4 | 2.11% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 5 | 2.11% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 1.77% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 1.68% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 8 | 1.58% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 9 | 1.53% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18148` |
| 10 | 1.34% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16500` |
| 11 | 1.34% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 12 | 0.91% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 13 | 0.86% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11577` |
| 14 | 0.72% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15046` |
| 15 | 0.67% | `java.util.HashMap.getNode(Object) line: 586` |

