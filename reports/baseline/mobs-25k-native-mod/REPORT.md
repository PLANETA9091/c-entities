# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25052 -> 25042) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 50.803 / 133.943 / 237.415 / 284.998 |
| MSPT mean, ms | 63.388 |
| TPS estimate (1000/p50) | 19.7 |
| heap used / max, MB | 1442.3 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 9.33% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.68% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 4.46% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 4 | 3.88% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22599` |
| 5 | 3.63% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 6 | 2.91% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23182` |
| 7 | 2.09% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 8 | 1.89% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12916` |
| 9 | 1.21% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20466` |
| 10 | 1.21% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 11 | 1.04% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 12 | 1.02% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13842` |
| 13 | 0.94% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 14 | 0.92% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 15 | 0.89% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |

