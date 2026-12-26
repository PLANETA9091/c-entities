# Baseline run: `mobs-25k-native-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25055 -> 25045) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 22.703 / 31.348 / 108.058 / 152.750 |
| MSPT mean, ms | 27.139 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1461.5 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.38% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 2.46% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21481` |
| 3 | 1.89% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 1.86% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24142` |
| 5 | 1.83% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23176` |
| 6 | 1.63% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 7 | 1.56% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 8 | 1.53% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 9 | 1.50% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 10 | 0.96% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14804` |
| 11 | 0.70% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 12 | 0.70% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 29579` |
| 13 | 0.66% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23247` |
| 14 | 0.60% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 15 | 0.60% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |

