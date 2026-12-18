# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25051 -> 25016) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 43.315 / 63.182 / 194.023 / 217.348 |
| MSPT mean, ms | 52.697 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1642.3 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.87% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 5.70% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21782` |
| 3 | 4.11% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 3.67% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.83% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 1.46% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12690` |
| 7 | 1.39% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.28% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 9 | 1.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.24% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18812` |
| 11 | 1.13% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 12 | 1.13% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11966` |
| 13 | 1.13% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14500` |
| 14 | 1.11% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 15 | 0.91% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |

