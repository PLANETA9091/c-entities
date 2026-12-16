# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88758 -> 88593) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 76.389 / 136.397 / 261.062 / 340.537 |
| MSPT mean, ms | 91.429 |
| TPS estimate (1000/p50) | 13.1 |
| heap used / max, MB | 2115.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.75% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20677` |
| 2 | 7.38% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12551` |
| 3 | 5.36% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.21% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10995` |
| 5 | 2.35% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.33% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20857` |
| 7 | 2.32% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 8 | 2.26% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 9 | 2.10% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 10 | 1.68% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 1.65% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 12 | 1.64% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7805` |
| 13 | 1.24% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 1.10% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10684` |
| 15 | 1.04% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11684` |

