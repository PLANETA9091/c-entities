# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25055 -> 25039) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 33.780 / 49.136 / 119.519 / 197.294 |
| MSPT mean, ms | 41.088 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1384.0 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 9.33% | `java.util.HashMap.getNode(Object) line: 586` |
| 2 | 5.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19803` |
| 3 | 4.81% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 4.52% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 3.98% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19624` |
| 6 | 3.78% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 2.39% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11499` |
| 8 | 2.10% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17780` |
| 9 | 1.45% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 10 | 1.11% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 11 | 1.11% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12223` |
| 12 | 1.08% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 13 | 0.97% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 14 | 0.82% | `java.util.ArrayList$Itr.next() line: 1058` |
| 15 | 0.80% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |

