# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25063 -> 25044) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 39.551 / 61.912 / 179.703 / 222.059 |
| MSPT mean, ms | 48.380 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1315.1 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.73% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.05% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22382` |
| 3 | 3.62% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.62% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 5 | 3.58% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.26% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12548` |
| 7 | 1.91% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21834` |
| 8 | 1.84% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 19731` |
| 9 | 1.13% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 10 | 1.11% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13474` |
| 11 | 1.06% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 12 | 0.99% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 13 | 0.94% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 14 | 0.94% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.92% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |

