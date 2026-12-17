# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62998 -> 62998) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 54.437 / 71.922 / 212.174 / 307.869 |
| MSPT mean, ms | 63.513 |
| TPS estimate (1000/p50) | 18.4 |
| heap used / max, MB | 1342.4 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 12.99% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 12.66% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20904` |
| 3 | 10.56% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 9.06% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.53% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12565` |
| 6 | 3.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11009` |
| 7 | 2.26% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.93% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11698` |
| 9 | 1.36% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 10 | 1.35% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7805` |
| 11 | 1.28% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 12 | 1.02% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 13 | 0.92% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 14 | 0.67% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 15 | 0.66% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |

