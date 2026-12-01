# Baseline run: `mobs-25k-native-mod`

Server: `26.3-272-d749869 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25054 -> 25034) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 20.046 / 38.354 / 110.514 / 162.757 |
| MSPT mean, ms | 28.027 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1270.2 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.01% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 4.72% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17654` |
| 3 | 2.04% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 1.87% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 1.75% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 6 | 1.65% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16316` |
| 7 | 1.62% | `java.lang.ThreadLocal.get() line: 171` |
| 8 | 1.39% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 9 | 1.20% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 10 | 0.90% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11550` |
| 11 | 0.84% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 12 | 0.81% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 13 | 0.71% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 14 | 0.68% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 15 | 0.68% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17964` |

