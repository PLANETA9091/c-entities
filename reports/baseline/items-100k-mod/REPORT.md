# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62976 -> 62976) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 53.607 / 88.049 / 207.024 / 245.728 |
| MSPT mean, ms | 63.800 |
| TPS estimate (1000/p50) | 18.7 |
| heap used / max, MB | 1545.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 13.15% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 11.70% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20857` |
| 3 | 11.26% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 8.96% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.49% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12551` |
| 6 | 2.03% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10995` |
| 7 | 1.60% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.59% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 9 | 1.48% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11684` |
| 10 | 1.46% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 11 | 1.12% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 12 | 1.05% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 13 | 1.01% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7805` |
| 14 | 0.92% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 15 | 0.90% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10684` |

