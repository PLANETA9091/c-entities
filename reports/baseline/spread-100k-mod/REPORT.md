# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88782 -> 88663) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 65.084 / 111.930 / 238.296 / 286.478 |
| MSPT mean, ms | 78.219 |
| TPS estimate (1000/p50) | 15.4 |
| heap used / max, MB | 2530.2 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.18% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13986` |
| 2 | 3.68% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22610` |
| 3 | 3.37% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.68% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.37% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12217` |
| 6 | 2.03% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25501` |
| 7 | 1.70% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 8 | 1.68% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 9 | 1.57% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11899` |
| 10 | 1.57% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 11 | 1.49% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 8318` |
| 12 | 1.43% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22603` |
| 13 | 1.20% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23235` |
| 14 | 1.14% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24765` |
| 15 | 1.12% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |

