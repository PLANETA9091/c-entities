# Baseline run: `items-100k`

Server: `26.3-272-d749869 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62955 -> 62954) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 57.534 / 96.722 / 154.762 / 249.518 |
| MSPT mean, ms | 68.734 |
| TPS estimate (1000/p50) | 17.4 |
| heap used / max, MB | 1509.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.70% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 2 | 4.58% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 3 | 3.28% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1286` |
| 4 | 2.90% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 160` |
| 5 | 2.81% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 6 | 2.60% | `net.minecraft.world.entity.Entity.commonTick() line: 877` |
| 7 | 2.47% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 8 | 2.26% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 9 | 2.26% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 10 | 1.82% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 11 | 1.81% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 12 | 1.69% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 13 | 1.47% | `java.util.EnumMap.get(Object) line: 248` |
| 14 | 1.39% | `net.minecraft.server.level.ServerLevel.moonrise$midTickTasks() line: 357` |
| 15 | 1.37% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |

