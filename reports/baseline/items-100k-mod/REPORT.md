# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62883 -> 62883) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 61.713 / 82.458 / 252.311 / 304.626 |
| MSPT mean, ms | 74.184 |
| TPS estimate (1000/p50) | 16.2 |
| heap used / max, MB | 1289.9 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 13.33% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 9.75% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 9.19% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20692` |
| 4 | 7.84% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 5 | 3.74% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12534` |
| 6 | 3.08% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10978` |
| 7 | 2.15% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11667` |
| 8 | 2.05% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.36% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 10 | 1.35% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 11 | 1.32% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7801` |
| 12 | 1.11% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 13 | 1.00% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 14 | 1.00% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 15 | 0.95% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20570` |

