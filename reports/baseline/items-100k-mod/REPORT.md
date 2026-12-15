# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62963 -> 62963) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 57.363 / 88.255 / 229.759 / 332.204 |
| MSPT mean, ms | 68.980 |
| TPS estimate (1000/p50) | 17.4 |
| heap used / max, MB | 1809.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 12.81% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 11.90% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20468` |
| 3 | 11.13% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 8.61% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 4.69% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12528` |
| 6 | 3.74% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10972` |
| 7 | 2.11% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.86% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11661` |
| 9 | 1.40% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 10 | 1.30% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 11 | 1.25% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7795` |
| 12 | 1.19% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9831` |
| 13 | 0.92% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 14 | 0.92% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 15 | 0.82% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |

