# Baseline run: `items-100k`

Server: `26.3-270-98df9e0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62891 -> 62891) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 72.950 / 114.762 / 181.339 / 233.580 |
| MSPT mean, ms | 83.968 |
| TPS estimate (1000/p50) | 13.7 |
| heap used / max, MB | 1343.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.83% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 2 | 5.54% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$clearPlayers() line: 1336` |
| 3 | 4.43% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 4 | 4.07% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 5 | 3.78% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.73% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 7 | 1.88% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 8 | 1.71% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 9 | 1.66% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 10 | 1.61% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 11 | 1.59% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 12 | 1.49% | `java.util.EnumMap.get(Object) line: 248` |
| 13 | 1.44% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 14 | 1.34% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 15 | 1.33% | `net.minecraft.world.entity.Entity.moonrise$getTrackedEntity() line: 542` |

