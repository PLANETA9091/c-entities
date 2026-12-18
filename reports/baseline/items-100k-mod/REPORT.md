# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62984 -> 62984) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 58.357 / 80.996 / 238.025 / 341.906 |
| MSPT mean, ms | 69.938 |
| TPS estimate (1000/p50) | 17.1 |
| heap used / max, MB | 1375.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 13.96% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 10.19% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21211` |
| 3 | 9.87% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 7.53% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 5 | 3.73% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12833` |
| 6 | 2.85% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 7 | 2.60% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11277` |
| 8 | 2.57% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11966` |
| 9 | 1.34% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 10 | 1.28% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8036` |
| 11 | 1.03% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 12 | 1.02% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 13 | 0.88% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10966` |
| 14 | 0.78% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 15 | 0.70% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |

