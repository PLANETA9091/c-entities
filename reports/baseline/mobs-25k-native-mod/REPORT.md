# Baseline run: `mobs-25k-native-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25060 -> 25046) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 17.763 / 30.166 / 103.672 / 141.965 |
| MSPT mean, ms | 23.970 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1328.7 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.59% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 5.50% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17821` |
| 3 | 4.17% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.57% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16483` |
| 5 | 2.17% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 1.73% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 7 | 1.64% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 8 | 1.64% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 9 | 1.46% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11560` |
| 10 | 1.42% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 11 | 1.02% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 12 | 1.02% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 1.02% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18131` |
| 14 | 0.98% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 15 | 0.98% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |

