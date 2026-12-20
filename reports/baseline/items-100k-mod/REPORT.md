# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62935 -> 62935) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 59.998 / 99.921 / 207.362 / 234.784 |
| MSPT mean, ms | 70.850 |
| TPS estimate (1000/p50) | 16.7 |
| heap used / max, MB | 1542.8 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.90% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.18% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21834` |
| 3 | 5.39% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 5.30% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 5 | 4.82% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22382` |
| 6 | 4.05% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21827` |
| 7 | 2.32% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13617` |
| 8 | 2.19% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 20997` |
| 9 | 1.98% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21865` |
| 10 | 1.93% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 11 | 1.72% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 20723` |
| 12 | 1.42% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11848` |
| 13 | 1.21% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20544` |
| 14 | 1.17% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22389` |
| 15 | 1.12% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11530` |

