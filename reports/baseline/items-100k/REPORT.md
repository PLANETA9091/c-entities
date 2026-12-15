# Baseline run: `items-100k`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62991 -> 62991) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 103.501 / 127.579 / 195.581 / 237.819 |
| MSPT mean, ms | 110.556 |
| TPS estimate (1000/p50) | 9.7 |
| heap used / max, MB | 1063.8 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.63% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 2 | 7.17% | `java.util.HashMap.getNode(Object) line: 586` |
| 3 | 6.84% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 5.39% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1286` |
| 5 | 4.29% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 6 | 3.66% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 7 | 3.06% | `net.minecraft.world.entity.Entity.moonrise$getTrackedEntity() line: 542` |
| 8 | 1.78% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.69% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 10 | 1.49% | `java.util.EnumMap.get(Object) line: 248` |
| 11 | 1.47% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 12 | 1.43% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 13 | 1.33% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 14 | 1.31% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 15 | 1.27% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |

