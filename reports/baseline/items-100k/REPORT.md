# Baseline run: `items-100k`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62936 -> 62936) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 93.418 / 111.574 / 179.480 / 221.941 |
| MSPT mean, ms | 100.228 |
| TPS estimate (1000/p50) | 10.7 |
| heap used / max, MB | 1545.8 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 9.83% | `java.util.HashMap.getNode(Object) line: 586` |
| 2 | 8.46% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 3 | 5.32% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.18% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 5 | 2.63% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 6 | 2.55% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 7 | 1.81% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1286` |
| 8 | 1.53% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.48% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 10 | 1.43% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 11 | 1.26% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 12 | 1.15% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 13 | 1.04% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 14 | 1.00% | `net.minecraft.world.entity.item.ItemEntity.getItem() line: 513` |
| 15 | 0.98% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |

