# Baseline run: `items-100k`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62924 -> 62924) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 73.392 / 126.573 / 191.818 / 279.156 |
| MSPT mean, ms | 86.787 |
| TPS estimate (1000/p50) | 13.6 |
| heap used / max, MB | 1701.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.43% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 2 | 4.94% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 4.22% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$clearPlayers() line: 1336` |
| 4 | 3.48% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 5 | 2.93% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 6 | 2.55% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 7 | 2.08% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 8 | 1.99% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 9 | 1.51% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 10 | 1.40% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 11 | 1.32% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 160` |
| 12 | 1.24% | `net.minecraft.world.entity.Entity.moonrise$getTrackedEntity() line: 542` |
| 13 | 1.20% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 1.20% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 1.19% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |

