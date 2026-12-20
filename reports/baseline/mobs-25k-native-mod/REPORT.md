# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25065 -> 25048) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 44.190 / 66.981 / 217.936 / 281.936 |
| MSPT mean, ms | 54.766 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1450.3 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.31% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.63% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 3.92% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 4 | 3.48% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23099` |
| 5 | 2.82% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 2.50% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12896` |
| 7 | 2.05% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22551` |
| 8 | 1.28% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20434` |
| 9 | 1.11% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 10 | 1.11% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 11 | 1.11% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 12 | 0.96% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 0.94% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13822` |
| 14 | 0.92% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 15 | 0.83% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |

