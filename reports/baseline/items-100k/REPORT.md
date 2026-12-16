# Baseline run: `items-100k`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62929 -> 62929) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 86.855 / 116.845 / 168.586 / 209.955 |
| MSPT mean, ms | 92.926 |
| TPS estimate (1000/p50) | 11.5 |
| heap used / max, MB | 1162.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.97% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 2 | 6.85% | `java.util.HashMap.getNode(Object) line: 586` |
| 3 | 4.86% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 4 | 4.70% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.93% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 6 | 2.72% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 7 | 2.53% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 8 | 2.38% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 9 | 1.65% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 10 | 1.61% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 11 | 1.60% | `java.util.EnumMap.get(Object) line: 248` |
| 12 | 1.57% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 13 | 1.55% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 1.39% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 15 | 1.31% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |

