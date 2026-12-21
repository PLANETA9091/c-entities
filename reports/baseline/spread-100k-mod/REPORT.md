# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88707 -> 88582) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 75.236 / 168.226 / 296.626 / 547.378 |
| MSPT mean, ms | 92.692 |
| TPS estimate (1000/p50) | 13.3 |
| heap used / max, MB | 2226.2 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 9.44% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 5.03% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14070` |
| 3 | 3.57% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25645` |
| 4 | 3.39% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22744` |
| 5 | 2.77% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12301` |
| 6 | 2.33% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 2.30% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 2.23% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 9 | 2.22% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 10 | 2.19% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8916` |
| 11 | 1.93% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 12 | 1.59% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 13 | 1.31% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13001` |
| 14 | 1.12% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 0.90% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23853` |

