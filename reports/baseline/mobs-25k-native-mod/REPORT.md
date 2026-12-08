# Baseline run: `mobs-25k-native-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25057 -> 25048) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 26.361 / 51.267 / 131.185 / 139.476 |
| MSPT mean, ms | 35.920 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1277.3 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.71% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 3.51% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18731` |
| 3 | 2.50% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 2.32% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19230` |
| 5 | 2.24% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16963` |
| 6 | 2.06% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 1.57% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 8 | 1.48% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12024` |
| 9 | 1.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.19% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 11 | 0.76% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18765` |
| 12 | 0.76% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 13 | 0.73% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19271` |
| 14 | 0.67% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.61% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |

