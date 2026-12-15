# Baseline run: `items-100k`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62907 -> 62907) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 68.088 / 83.705 / 145.174 / 186.654 |
| MSPT mean, ms | 73.269 |
| TPS estimate (1000/p50) | 14.7 |
| heap used / max, MB | 1840.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.09% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 2 | 5.02% | `java.util.HashMap.getNode(Object) line: 586` |
| 3 | 4.37% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 4 | 3.70% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.07% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 6 | 2.56% | `net.minecraft.world.entity.Entity.commonTick() line: 877` |
| 7 | 2.20% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 8 | 1.93% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 9 | 1.92% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 10 | 1.57% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 11 | 1.48% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 12 | 1.47% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 13 | 1.31% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 14 | 1.29% | `java.util.EnumMap.get(Object) line: 248` |
| 15 | 1.24% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |

