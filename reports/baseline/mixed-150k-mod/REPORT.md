# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111850 -> 111380) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 151.055 / 249.545 / 483.652 / 645.817 |
| MSPT mean, ms | 178.067 |
| TPS estimate (1000/p50) | 6.6 |
| heap used / max, MB | 2187.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 13.15% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 9.11% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20692` |
| 3 | 8.88% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 8.20% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 5.89% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12534` |
| 6 | 3.11% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11667` |
| 7 | 2.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10978` |
| 8 | 2.14% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.18% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 10 | 1.08% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 11 | 1.01% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 12 | 0.92% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 13 | 0.83% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 14 | 0.79% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 15 | 0.68% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |

