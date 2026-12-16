# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25038 -> 25024) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 35.021 / 54.906 / 125.468 / 191.127 |
| MSPT mean, ms | 42.822 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1506.5 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.34% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20844` |
| 2 | 5.58% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 3 | 4.23% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.90% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 3.90% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20664` |
| 6 | 3.90% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 2.63% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11671` |
| 8 | 1.63% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18517` |
| 9 | 1.46% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 10 | 1.22% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 11 | 1.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12395` |
| 12 | 1.14% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 1.06% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 14 | 1.00% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 15 | 0.87% | `net.minecraft.world.level.ChunkPos.z() line: 20` |

