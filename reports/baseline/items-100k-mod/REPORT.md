# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63019 -> 63019) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 60.516 / 83.362 / 248.438 / 374.562 |
| MSPT mean, ms | 73.023 |
| TPS estimate (1000/p50) | 16.5 |
| heap used / max, MB | 1504.4 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 13.53% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 9.90% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21436` |
| 3 | 8.82% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 8.27% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 5 | 4.85% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12981` |
| 6 | 2.53% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11393` |
| 7 | 2.32% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12082` |
| 8 | 1.94% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.29% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 10 | 1.22% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 11 | 1.21% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8152` |
| 12 | 1.19% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 13 | 1.14% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 14 | 0.91% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 15 | 0.74% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11082` |

