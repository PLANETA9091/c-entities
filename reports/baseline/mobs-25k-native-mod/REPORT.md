# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25063 -> 25055) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 47.648 / 66.465 / 246.107 / 259.767 |
| MSPT mean, ms | 58.955 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1732.6 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.79% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 5.62% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 5.28% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 4.64% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20883` |
| 5 | 3.79% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 6 | 2.70% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11684` |
| 7 | 1.67% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18530` |
| 8 | 1.41% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12408` |
| 9 | 1.37% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.27% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 11 | 1.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 1.01% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 13 | 0.99% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 14 | 0.89% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 15 | 0.85% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |

