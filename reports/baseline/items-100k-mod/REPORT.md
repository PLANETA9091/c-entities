# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62917 -> 62917) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 57.269 / 78.165 / 219.275 / 304.571 |
| MSPT mean, ms | 67.531 |
| TPS estimate (1000/p50) | 17.5 |
| heap used / max, MB | 1532.9 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 16.20% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 6.06% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22744` |
| 3 | 5.70% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23853` |
| 4 | 4.38% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.36% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22843` |
| 6 | 2.25% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 7 | 2.21% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 8 | 2.20% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 9 | 2.18% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13001` |
| 10 | 1.76% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23349` |
| 11 | 1.66% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12971` |
| 12 | 1.62% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23866` |
| 13 | 1.60% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14070` |
| 14 | 1.43% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 21870` |
| 15 | 1.35% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object, int) line: 21568` |

