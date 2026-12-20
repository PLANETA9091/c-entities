# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62943 -> 62943) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 52.604 / 80.440 / 208.323 / 236.992 |
| MSPT mean, ms | 62.491 |
| TPS estimate (1000/p50) | 19.0 |
| heap used / max, MB | 1530.2 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 11.34% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22610` |
| 2 | 10.07% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 8.15% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23235` |
| 4 | 7.26% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 6.53% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.31% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13986` |
| 7 | 2.76% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12217` |
| 8 | 1.79% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.67% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 10 | 1.47% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 11 | 1.46% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22603` |
| 12 | 1.41% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12917` |
| 13 | 1.18% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8832` |
| 14 | 0.96% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 0.87% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22641` |

