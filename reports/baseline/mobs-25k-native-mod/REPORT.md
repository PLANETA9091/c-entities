# Baseline run: `mobs-25k-native-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25057 -> 25051) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 29.013 / 58.688 / 138.743 / 196.081 |
| MSPT mean, ms | 38.686 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1344.6 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.48% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 3.32% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19254` |
| 3 | 2.60% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12024` |
| 4 | 2.16% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 5 | 1.96% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 1.90% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18755` |
| 7 | 1.85% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16969` |
| 8 | 1.82% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 9 | 1.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 10 | 1.41% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 11 | 1.41% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19295` |
| 12 | 0.98% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 13 | 0.98% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 14 | 0.89% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 15 | 0.89% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |

