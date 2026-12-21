# Baseline run: `items-100k`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62906 -> 62906) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 78.138 / 96.122 / 160.644 / 224.511 |
| MSPT mean, ms | 83.910 |
| TPS estimate (1000/p50) | 12.8 |
| heap used / max, MB | 1349.3 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.20% | `java.util.HashMap.getNode(Object) line: 586` |
| 2 | 5.98% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 3 | 5.09% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 4 | 3.35% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.26% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 6 | 2.94% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 7 | 2.84% | `net.minecraft.world.entity.Entity.commonTick() line: 877` |
| 8 | 1.99% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 9 | 1.96% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 10 | 1.94% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 11 | 1.59% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 12 | 1.34% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 13 | 1.32% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 14 | 1.20% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 77` |
| 15 | 1.18% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |

