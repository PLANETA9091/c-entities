# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25055 -> 25034) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 40.337 / 58.649 / 139.904 / 197.062 |
| MSPT mean, ms | 48.475 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1362.7 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.04% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20468` |
| 2 | 5.16% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 3 | 4.96% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 4 | 4.54% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20289` |
| 5 | 4.39% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 3.87% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 2.17% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11661` |
| 8 | 1.95% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18432` |
| 9 | 1.55% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 10 | 1.41% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 11 | 1.38% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12385` |
| 12 | 1.33% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 13 | 1.11% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 1.01% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 15 | 1.01% | `net.minecraft.world.level.ChunkPos.z() line: 20` |

