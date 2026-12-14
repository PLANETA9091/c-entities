# Baseline run: `abp-r1-mixed-1m-off`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 1000000 (items 699920 / stands 199850 / zombies 100230) (merge shrink: 676272 -> 676272) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 13342.969 / 14782.934 / 16917.725 / 17002.028 |
| MSPT mean, ms | 13419.292 |
| TPS estimate (1000/p50) | 0.1 |
| heap used / max, MB | 6876.0 / 8192.0 |
| measured ticks | 60 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 34.57% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 2 | 25.01% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 3 | 4.47% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 4 | 3.74% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.39% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 1.34% | `org.spigotmc.WatchdogThread.monotonicMillis() line: 36` |
| 7 | 0.94% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 551` |
| 8 | 0.91% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 543` |
| 9 | 0.74% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 10 | 0.74% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 544` |
| 11 | 0.74% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 12 | 0.70% | `org.spigotmc.WatchdogThread.run() line: 66` |
| 13 | 0.63% | `java.util.HashMap.getNode(Object) line: 586` |
| 14 | 0.55% | `net.minecraft.world.entity.Entity.setTicksFrozen(int) line: 3913` |
| 15 | 0.38% | `java.util.function.Predicate.lambda$and$0(Predicate, Object) line: 69` |

