# Baseline run: `mobs-25k-native-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25069 -> 25057) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 21.781 / 45.159 / 116.691 / 241.290 |
| MSPT mean, ms | 29.640 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1448.1 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.76% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 4.85% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18198` |
| 3 | 2.29% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 1.63% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 1.63% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16860` |
| 6 | 1.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 7 | 1.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 8 | 1.35% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 9 | 1.31% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11936` |
| 10 | 1.25% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 1.00% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 12 | 0.94% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 0.81% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 14 | 0.78% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 0.66% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18508` |

