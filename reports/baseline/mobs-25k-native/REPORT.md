# Baseline run: `mobs-25k-native`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 24176 -> 24176) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 572.212 / 644.364 / 750.739 / 847.625 |
| MSPT mean, ms | 581.555 |
| TPS estimate (1000/p50) | 1.7 |
| heap used / max, MB | 1491.9 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 39.90% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 2 | 4.44% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 3 | 3.53% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 543` |
| 4 | 2.18% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 1.30% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 6 | 1.05% | `net.minecraft.world.entity.LivingEntity.tick() line: 3492` |
| 7 | 0.98% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 544` |
| 8 | 0.91% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick() line: 88` |
| 9 | 0.85% | `net.minecraft.world.entity.Entity.setTicksFrozen(int) line: 3913` |
| 10 | 0.83% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 11 | 0.82% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 12 | 0.82% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 13 | 0.74% | `java.util.HashMap.getNode(Object) line: 586` |
| 14 | 0.69% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 15 | 0.66% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |

