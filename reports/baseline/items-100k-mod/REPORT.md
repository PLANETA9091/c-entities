# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62871 -> 62871) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 65.900 / 123.929 / 239.550 / 413.351 |
| MSPT mean, ms | 80.035 |
| TPS estimate (1000/p50) | 15.2 |
| heap used / max, MB | 1695.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 17.72% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 7.36% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22599` |
| 3 | 5.86% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 4.34% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23500` |
| 5 | 4.29% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.12% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 7 | 2.90% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22698` |
| 8 | 2.86% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23182` |
| 9 | 2.59% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13985` |
| 10 | 1.87% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12216` |
| 11 | 1.79% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 12 | 1.43% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22592` |
| 13 | 1.31% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 14 | 1.22% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 1.02% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12916` |

