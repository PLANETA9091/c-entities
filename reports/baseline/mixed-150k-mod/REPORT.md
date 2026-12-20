# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111644 -> 111193) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 133.521 / 203.748 / 401.070 / 547.714 |
| MSPT mean, ms | 153.603 |
| TPS estimate (1000/p50) | 7.5 |
| heap used / max, MB | 2065.2 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.28% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 6.11% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22603` |
| 3 | 6.09% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22610` |
| 4 | 5.27% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 4.53% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 4.16% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23235` |
| 7 | 2.12% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13986` |
| 8 | 1.89% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 9 | 1.64% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24773` |
| 10 | 1.60% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 11 | 1.54% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21459` |
| 12 | 1.44% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 1.42% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22641` |
| 14 | 1.34% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12217` |
| 15 | 1.09% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |

