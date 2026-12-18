# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25060 -> 25044) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 44.558 / 59.989 / 232.197 / 253.987 |
| MSPT mean, ms | 54.826 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1534.0 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.62% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 6.12% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21767` |
| 3 | 5.69% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 5.03% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 3.71% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 6 | 2.97% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11951` |
| 7 | 1.52% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18797` |
| 8 | 1.48% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12675` |
| 9 | 1.34% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.24% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 11 | 1.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 1.16% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 13 | 0.92% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 14 | 0.84% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14485` |
| 15 | 0.72% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |

