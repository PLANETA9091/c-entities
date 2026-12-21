# Baseline run: `items-100k`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63012 -> 63012) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 86.812 / 105.830 / 170.991 / 234.161 |
| MSPT mean, ms | 93.379 |
| TPS estimate (1000/p50) | 11.5 |
| heap used / max, MB | 959.8 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.45% | `java.util.HashMap.getNode(Object) line: 586` |
| 2 | 7.20% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 3 | 4.25% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 4 | 4.08% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.49% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1286` |
| 6 | 3.26% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 7 | 2.18% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 8 | 1.51% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.50% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 10 | 1.50% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 11 | 1.45% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 12 | 1.36% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 13 | 1.35% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 14 | 1.31% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 15 | 1.20% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |

