# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88718 -> 88582) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 70.319 / 99.001 / 300.852 / 394.742 |
| MSPT mean, ms | 84.598 |
| TPS estimate (1000/p50) | 14.2 |
| heap used / max, MB | 2367.5 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.15% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19624` |
| 2 | 7.90% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12366` |
| 3 | 4.75% | `java.util.HashMap.getNode(Object) line: 586` |
| 4 | 4.68% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 3.44% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10810` |
| 6 | 2.68% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 2.52% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 2.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19803` |
| 9 | 2.09% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1810` |
| 10 | 1.89% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7633` |
| 11 | 1.86% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 12 | 1.68% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 13 | 1.50% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 1.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10499` |
| 15 | 1.18% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11499` |

