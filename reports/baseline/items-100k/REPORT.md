# Baseline run: `items-100k`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63020 -> 63020) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 74.012 / 133.790 / 202.651 / 259.959 |
| MSPT mean, ms | 88.300 |
| TPS estimate (1000/p50) | 13.5 |
| heap used / max, MB | 2449.2 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.16% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 2 | 4.77% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$clearPlayers() line: 1336` |
| 3 | 4.38% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.75% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 5 | 2.97% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 6 | 2.36% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 7 | 2.18% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 8 | 1.67% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 9 | 1.59% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 10 | 1.34% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 160` |
| 11 | 1.32% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 12 | 1.26% | `net.minecraft.world.entity.Entity.moonrise$getTrackedEntity() line: 542` |
| 13 | 1.23% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 14 | 1.18% | `net.minecraft.core.Vec3i.getY() line: 67` |
| 15 | 1.14% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |

