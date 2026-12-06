# Baseline run: `mobs-25k-native-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25062 -> 25050) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 20.239 / 42.010 / 111.524 / 220.533 |
| MSPT mean, ms | 28.302 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1238.0 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.03% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18252` |
| 2 | 5.99% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 2.83% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16909` |
| 4 | 2.79% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.34% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.12% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 7 | 1.75% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11985` |
| 8 | 1.64% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 9 | 1.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 10 | 1.38% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 11 | 1.23% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 12 | 0.97% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 13 | 0.93% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 14 | 0.71% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 15 | 0.60% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |

