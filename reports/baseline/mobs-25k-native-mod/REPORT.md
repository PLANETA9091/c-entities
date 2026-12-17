# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25069 -> 25056) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 41.494 / 55.332 / 197.332 / 238.638 |
| MSPT mean, ms | 51.472 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1664.6 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.15% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 5.23% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 5.19% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20904` |
| 4 | 4.20% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 3.39% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 6 | 2.89% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11698` |
| 7 | 1.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 8 | 1.14% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 9 | 1.10% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.07% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 11 | 1.07% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18544` |
| 12 | 1.05% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 13 | 0.90% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12422` |
| 14 | 0.81% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 15 | 0.79% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14232` |

