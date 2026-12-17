# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111814 -> 111306) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 140.165 / 226.632 / 433.517 / 485.004 |
| MSPT mean, ms | 162.153 |
| TPS estimate (1000/p50) | 7.1 |
| heap used / max, MB | 2334.9 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 13.89% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.38% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 8.29% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20883` |
| 4 | 6.88% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 5 | 4.95% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12551` |
| 6 | 3.05% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11684` |
| 7 | 2.40% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10995` |
| 8 | 2.04% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.49% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 10 | 1.22% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 11 | 0.99% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 12 | 0.88% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7805` |
| 13 | 0.87% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 14 | 0.77% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 15 | 0.69% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |

