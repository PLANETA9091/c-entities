# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63042 -> 63042) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 62.339 / 101.213 / 248.847 / 321.725 |
| MSPT mean, ms | 75.355 |
| TPS estimate (1000/p50) | 16.0 |
| heap used / max, MB | 1288.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 13.34% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 9.84% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20883` |
| 3 | 9.23% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 8.46% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 5 | 3.34% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12551` |
| 6 | 2.96% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10995` |
| 7 | 2.17% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11684` |
| 8 | 1.92% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.45% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 10 | 1.31% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 11 | 1.27% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7805` |
| 12 | 1.18% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 13 | 1.13% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 14 | 1.00% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 0.83% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |

