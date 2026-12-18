# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63024 -> 63024) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 53.928 / 94.261 / 195.102 / 233.931 |
| MSPT mean, ms | 63.806 |
| TPS estimate (1000/p50) | 18.5 |
| heap used / max, MB | 1636.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 13.28% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 12.05% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21196` |
| 3 | 11.35% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 8.82% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.88% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12818` |
| 6 | 2.02% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11262` |
| 7 | 1.96% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.71% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11951` |
| 9 | 1.41% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 10 | 1.27% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8021` |
| 11 | 1.14% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 12 | 1.14% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 13 | 1.07% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10951` |
| 14 | 0.98% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 15 | 0.88% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |

