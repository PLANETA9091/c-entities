# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111782 -> 111309) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 130.613 / 202.415 / 396.042 / 462.335 |
| MSPT mean, ms | 150.118 |
| TPS estimate (1000/p50) | 7.7 |
| heap used / max, MB | 2312.8 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.14% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21659` |
| 2 | 6.51% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 5.93% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 4.36% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21828` |
| 5 | 3.68% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.05% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21652` |
| 7 | 2.17% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13464` |
| 8 | 2.12% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 20570` |
| 9 | 2.12% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.55% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12395` |
| 11 | 1.53% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11695` |
| 12 | 1.47% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 21592` |
| 13 | 1.26% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21690` |
| 14 | 1.23% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 15 | 1.15% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21845` |

