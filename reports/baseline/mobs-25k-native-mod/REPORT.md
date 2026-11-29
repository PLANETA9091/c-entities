# Baseline run: `mobs-25k-native-mod`

Server: `26.3-265-26549c0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25054 -> 25042) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 23.490 / 43.866 / 118.518 / 228.257 |
| MSPT mean, ms | 31.737 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1358.3 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.76% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14206` |
| 2 | 5.33% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16862` |
| 3 | 2.94% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15582` |
| 4 | 2.01% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 10995` |
| 5 | 1.96% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 1.70% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 7 | 1.32% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 8 | 1.27% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 9 | 1.21% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 10 | 0.98% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 0.83% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 12 | 0.81% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17140` |
| 13 | 0.69% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 14 | 0.66% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 15 | 0.66% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |

