# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25054 -> 25039) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 41.561 / 65.849 / 196.499 / 235.475 |
| MSPT mean, ms | 51.175 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1698.8 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.66% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.81% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 4.19% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.28% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23235` |
| 5 | 3.09% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 2.37% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12917` |
| 7 | 1.99% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22610` |
| 8 | 1.33% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 9 | 1.25% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 10 | 1.14% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 11 | 1.14% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13843` |
| 12 | 1.08% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20467` |
| 13 | 0.95% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 14 | 0.89% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 15 | 0.85% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |

