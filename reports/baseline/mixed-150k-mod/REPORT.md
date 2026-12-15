# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111750 -> 111321) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 142.321 / 221.887 / 421.464 / 502.694 |
| MSPT mean, ms | 163.257 |
| TPS estimate (1000/p50) | 7.0 |
| heap used / max, MB | 2188.8 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.97% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.83% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 3 | 7.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20468` |
| 4 | 6.15% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 5.61% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20289` |
| 6 | 4.42% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12528` |
| 7 | 1.90% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11661` |
| 8 | 1.73% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.61% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10972` |
| 10 | 1.18% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 11 | 1.13% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 12 | 0.99% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 13 | 0.92% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 14 | 0.85% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17730` |
| 15 | 0.80% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10661` |

