# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88750 -> 88611) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 53.041 / 80.541 / 172.134 / 246.299 |
| MSPT mean, ms | 61.745 |
| TPS estimate (1000/p50) | 18.9 |
| heap used / max, MB | 2386.5 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.40% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13985` |
| 2 | 5.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12216` |
| 3 | 4.93% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.18% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 3.13% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25215` |
| 6 | 2.96% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 7 | 2.04% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 8 | 2.00% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8831` |
| 9 | 1.97% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22599` |
| 10 | 1.80% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 11 | 1.47% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12916` |
| 12 | 1.45% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 13 | 1.33% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 1.04% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23500` |
| 15 | 0.99% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23182` |

