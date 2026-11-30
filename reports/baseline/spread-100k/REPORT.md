# Baseline run: `spread-100k`

Server: `26.3-271-f03aa8b (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88565 -> 88468) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 317.871 / 384.055 / 497.841 / 617.129 |
| MSPT mean, ms | 325.574 |
| TPS estimate (1000/p50) | 3.1 |
| heap used / max, MB | 1690.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 13.12% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 2 | 3.95% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 3 | 3.40% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 4 | 2.00% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 5 | 1.94% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 6 | 1.88% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 7 | 1.79% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 8 | 1.77% | `net.minecraft.world.entity.Entity.setTicksFrozen(int) line: 3913` |
| 9 | 1.70% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 551` |
| 10 | 1.65% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 11 | 1.52% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1286` |
| 12 | 1.50% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 13 | 1.49% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 1.25% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 15 | 1.02% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |

