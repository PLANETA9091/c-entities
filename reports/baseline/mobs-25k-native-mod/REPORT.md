# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25047 -> 25037) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 39.026 / 60.617 / 197.061 / 245.336 |
| MSPT mean, ms | 48.381 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1505.1 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.91% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.37% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 3 | 4.23% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 4 | 3.44% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.04% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21828` |
| 6 | 2.37% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21659` |
| 7 | 2.03% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 8 | 1.91% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21652` |
| 9 | 1.86% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12395` |
| 10 | 1.74% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 19578` |
| 11 | 1.27% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13321` |
| 12 | 1.24% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 1.12% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 14 | 0.98% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 15 | 0.96% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |

