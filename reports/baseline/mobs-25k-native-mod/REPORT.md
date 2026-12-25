# Baseline run: `mobs-25k-native-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25052 -> 25042) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 23.435 / 28.012 / 101.066 / 159.294 |
| MSPT mean, ms | 26.820 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1356.9 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 4.95% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 3.57% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 2.47% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23093` |
| 4 | 2.31% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 5 | 2.19% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24054` |
| 6 | 1.99% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 7 | 1.58% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 8 | 1.50% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 9 | 1.50% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 10 | 1.30% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21398` |
| 11 | 1.18% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 12 | 1.18% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14721` |
| 13 | 1.18% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23157` |
| 14 | 1.09% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 0.97% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23123` |

