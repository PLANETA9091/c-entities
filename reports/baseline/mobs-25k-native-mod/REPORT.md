# Baseline run: `mobs-25k-native-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25072 -> 25064) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 26.371 / 35.248 / 104.293 / 133.338 |
| MSPT mean, ms | 30.695 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1470.8 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 4.69% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 3.32% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 2.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 4 | 1.98% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 5 | 1.88% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24142` |
| 6 | 1.71% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 7 | 1.68% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14804` |
| 8 | 1.48% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28782` |
| 9 | 1.24% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21481` |
| 10 | 1.17% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 11 | 1.07% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 12 | 0.91% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23176` |
| 13 | 0.77% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 0.77% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 15 | 0.67% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 21342` |

