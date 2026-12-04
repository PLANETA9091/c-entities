# Baseline run: `items-100k`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63032 -> 63031) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 72.949 / 130.579 / 197.789 / 281.111 |
| MSPT mean, ms | 87.312 |
| TPS estimate (1000/p50) | 13.7 |
| heap used / max, MB | 2083.8 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.50% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 2 | 4.96% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 4.67% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$clearPlayers() line: 1336` |
| 4 | 3.49% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 5 | 3.08% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 160` |
| 6 | 2.62% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 7 | 1.74% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 8 | 1.73% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.64% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 10 | 1.53% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 11 | 1.25% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 12 | 1.24% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 697` |
| 13 | 1.21% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 14 | 1.17% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 15 | 1.14% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |

