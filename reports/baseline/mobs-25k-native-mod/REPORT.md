# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25066 -> 25058) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 47.544 / 76.717 / 207.488 / 259.013 |
| MSPT mean, ms | 58.130 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1492.7 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.58% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 6.29% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 5.54% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 4.56% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20663` |
| 5 | 3.64% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 6 | 2.94% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11666` |
| 7 | 1.77% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18437` |
| 8 | 1.56% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12390` |
| 9 | 1.39% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 10 | 1.35% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 11 | 1.06% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 12 | 1.04% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 13 | 0.98% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 14 | 0.81% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 15 | 0.79% | `org.spigotmc.WatchdogThread.run() line: 72` |

