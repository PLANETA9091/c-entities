# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25060 -> 25049) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 44.914 / 85.780 / 213.596 / 252.009 |
| MSPT mean, ms | 56.331 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1441.0 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.33% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.25% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 3.71% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23235` |
| 4 | 3.61% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 5 | 3.34% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22610` |
| 6 | 3.08% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 1.68% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20467` |
| 8 | 1.50% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12917` |
| 9 | 1.46% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13843` |
| 10 | 1.21% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 11 | 1.21% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 12 | 1.13% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 13 | 1.13% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 14 | 1.07% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 15 | 0.99% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |

