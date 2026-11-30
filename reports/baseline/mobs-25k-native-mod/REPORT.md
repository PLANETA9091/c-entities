# Baseline run: `mobs-25k-native-mod`

Server: `26.3-272-d749869 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25068 -> 25058) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 25.538 / 51.980 / 126.418 / 254.443 |
| MSPT mean, ms | 34.612 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1301.7 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.34% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 4.10% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17654` |
| 3 | 2.84% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 4 | 2.31% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.29% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16316` |
| 6 | 2.12% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 7 | 1.93% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11550` |
| 8 | 1.87% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 9 | 1.76% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17964` |
| 10 | 1.60% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 11 | 1.57% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 12 | 1.13% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 13 | 0.91% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 14 | 0.88% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 15 | 0.85% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |

