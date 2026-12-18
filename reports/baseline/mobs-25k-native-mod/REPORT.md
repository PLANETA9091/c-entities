# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25063 -> 25048) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 39.067 / 64.810 / 152.572 / 246.017 |
| MSPT mean, ms | 48.738 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1617.1 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.68% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 7.45% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22007` |
| 3 | 6.09% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 4.13% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 4.05% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.17% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12082` |
| 7 | 1.64% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 19037` |
| 8 | 1.56% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 9 | 1.51% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.31% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12827` |
| 11 | 1.28% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 12 | 1.03% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 13 | 0.98% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 14 | 0.83% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 15 | 0.68% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |

