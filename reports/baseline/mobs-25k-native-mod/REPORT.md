# Baseline run: `mobs-25k-native-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25055 -> 25037) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 31.365 / 59.451 / 140.669 / 236.429 |
| MSPT mean, ms | 40.139 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1375.7 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.83% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 4.15% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 3 | 3.21% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11996` |
| 4 | 2.52% | `dev.planeta9091.centities.CeHooks.ubsEmpty(Entity) line: 17859` |
| 5 | 2.36% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.08% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 1.81% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17458` |
| 8 | 1.52% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 9 | 1.50% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18803` |
| 10 | 1.45% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19343` |
| 11 | 1.18% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 12 | 1.00% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18837` |
| 13 | 0.95% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 0.74% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 15 | 0.68% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |

