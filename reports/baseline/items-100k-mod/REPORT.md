# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62964 -> 62964) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 59.265 / 82.578 / 225.691 / 282.151 |
| MSPT mean, ms | 69.816 |
| TPS estimate (1000/p50) | 16.9 |
| heap used / max, MB | 1722.9 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 9.95% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 7.96% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21828` |
| 3 | 6.08% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 4 | 5.67% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21659` |
| 5 | 5.01% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.52% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21652` |
| 7 | 2.38% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13464` |
| 8 | 2.08% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21690` |
| 9 | 2.01% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 20844` |
| 10 | 1.77% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 11 | 1.61% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11695` |
| 12 | 1.55% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 13 | 1.51% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 1.47% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 20570` |
| 15 | 1.16% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20391` |

