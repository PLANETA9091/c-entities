# Baseline run: `items-100k`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63018 -> 63019) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 59.639 / 104.115 / 151.497 / 209.434 |
| MSPT mean, ms | 70.495 |
| TPS estimate (1000/p50) | 16.8 |
| heap used / max, MB | 1706.3 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.29% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 2 | 4.48% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 3 | 3.32% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 4 | 3.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1286` |
| 5 | 3.16% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 160` |
| 6 | 2.82% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 2.62% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 8 | 2.30% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 9 | 2.22% | `net.minecraft.world.entity.Entity.commonTick() line: 877` |
| 10 | 1.85% | `java.util.EnumMap.get(Object) line: 248` |
| 11 | 1.70% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 12 | 1.67% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 13 | 1.58% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 1.37% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 15 | 1.24% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$clearPlayers() line: 1336` |

