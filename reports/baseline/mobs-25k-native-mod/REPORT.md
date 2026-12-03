# Baseline run: `mobs-25k-native-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25069 -> 25052) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 21.921 / 41.553 / 108.238 / 271.408 |
| MSPT mean, ms | 29.971 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1307.8 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 3.72% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17816` |
| 2 | 3.00% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 2.80% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 4 | 2.49% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18126` |
| 5 | 2.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 6 | 2.01% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 7 | 1.98% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 8 | 1.77% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 9 | 1.43% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.09% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 0.96% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 12 | 0.92% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 13 | 0.92% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11555` |
| 14 | 0.92% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 0.75% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |

