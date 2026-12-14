# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62988 -> 62988) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 54.206 / 76.127 / 232.013 / 279.152 |
| MSPT mean, ms | 65.239 |
| TPS estimate (1000/p50) | 18.4 |
| heap used / max, MB | 1599.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.98% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20114` |
| 2 | 10.95% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 3 | 9.87% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 8.77% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 3.79% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12514` |
| 6 | 2.86% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 7 | 2.40% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10958` |
| 8 | 2.34% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 2.12% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 10 | 1.42% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10647` |
| 11 | 1.25% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7781` |
| 12 | 1.15% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 13 | 1.11% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11647` |
| 14 | 0.97% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 15 | 0.95% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |

