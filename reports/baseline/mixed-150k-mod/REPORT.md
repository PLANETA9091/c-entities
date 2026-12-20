# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111918 -> 111445) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 138.475 / 196.173 / 445.879 / 497.260 |
| MSPT mean, ms | 160.744 |
| TPS estimate (1000/p50) | 7.2 |
| heap used / max, MB | 2423.9 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 9.85% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22610` |
| 2 | 8.36% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 7.99% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 7.82% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23235` |
| 5 | 4.54% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 2.84% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13986` |
| 7 | 2.44% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12917` |
| 8 | 2.03% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12217` |
| 9 | 1.88% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.58% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22603` |
| 11 | 1.46% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25501` |
| 12 | 1.28% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 21733` |
| 13 | 1.13% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 14 | 0.95% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 15 | 0.95% | `net.minecraft.world.level.ChunkPos.z() line: 20` |

