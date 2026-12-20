# Baseline run: `items-100k`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62965 -> 62965) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 106.843 / 156.050 / 212.297 / 263.430 |
| MSPT mean, ms | 116.560 |
| TPS estimate (1000/p50) | 9.4 |
| heap used / max, MB | 1757.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.26% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 2 | 7.07% | `java.util.HashMap.getNode(Object) line: 586` |
| 3 | 6.63% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 4.82% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 5 | 3.95% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 6 | 3.35% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 7 | 1.91% | `java.util.EnumMap.get(Object) line: 248` |
| 8 | 1.91% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 9 | 1.89% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 10 | 1.61% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 11 | 1.52% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 12 | 1.49% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 13 | 1.25% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 14 | 1.21% | `net.minecraft.core.Vec3i.getY() line: 67` |
| 15 | 1.15% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 77` |

