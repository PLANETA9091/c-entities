# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25048 -> 25039) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 43.422 / 60.884 / 225.960 / 266.716 |
| MSPT mean, ms | 54.021 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1568.8 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.09% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.64% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 4.24% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.77% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23111` |
| 5 | 2.91% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 2.57% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12896` |
| 7 | 2.09% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22563` |
| 8 | 1.73% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20446` |
| 9 | 1.22% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13822` |
| 10 | 1.12% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 11 | 1.05% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 0.97% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 13 | 0.82% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 14 | 0.78% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 15 | 0.74% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |

