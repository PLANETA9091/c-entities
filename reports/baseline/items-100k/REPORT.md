# Baseline run: `items-100k`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63023 -> 63023) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 97.560 / 121.916 / 185.277 / 247.045 |
| MSPT mean, ms | 103.994 |
| TPS estimate (1000/p50) | 10.3 |
| heap used / max, MB | 2132.8 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.27% | `java.util.HashMap.getNode(Object) line: 586` |
| 2 | 7.05% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 3 | 6.32% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.84% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 5 | 3.76% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 6 | 3.33% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 7 | 2.45% | `net.minecraft.world.entity.Entity.moonrise$getTrackedEntity() line: 542` |
| 8 | 1.66% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.56% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 10 | 1.56% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 11 | 1.51% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 12 | 1.47% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 13 | 1.42% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 14 | 1.35% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 15 | 1.35% | `java.util.EnumMap.get(Object) line: 248` |

