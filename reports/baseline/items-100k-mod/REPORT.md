# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62917 -> 62917) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 58.919 / 77.528 / 229.160 / 256.009 |
| MSPT mean, ms | 69.095 |
| TPS estimate (1000/p50) | 17.0 |
| heap used / max, MB | 1594.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 16.29% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 6.40% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23853` |
| 3 | 6.14% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22744` |
| 4 | 4.16% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.65% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22843` |
| 6 | 2.52% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13001` |
| 7 | 2.35% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 8 | 2.21% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 9 | 2.13% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12971` |
| 10 | 1.86% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14070` |
| 11 | 1.65% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23349` |
| 12 | 1.50% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23866` |
| 13 | 1.46% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 14 | 1.29% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 15 | 1.24% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23870` |

