# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111784 -> 111405) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 130.900 / 174.194 / 395.854 / 452.651 |
| MSPT mean, ms | 147.120 |
| TPS estimate (1000/p50) | 7.6 |
| heap used / max, MB | 2084.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 14.79% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 9.72% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 3 | 9.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20857` |
| 4 | 5.95% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 4.26% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12551` |
| 6 | 2.09% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11684` |
| 7 | 1.36% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 8 | 1.27% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10995` |
| 10 | 1.18% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 11 | 1.13% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17828` |
| 12 | 0.88% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 13 | 0.88% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 14 | 0.86% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 15 | 0.86% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |

