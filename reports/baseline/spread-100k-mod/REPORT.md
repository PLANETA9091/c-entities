# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88758 -> 88654) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 64.457 / 97.735 / 251.109 / 356.016 |
| MSPT mean, ms | 77.682 |
| TPS estimate (1000/p50) | 15.5 |
| heap used / max, MB | 2637.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.92% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12833` |
| 2 | 3.96% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11277` |
| 3 | 3.70% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.50% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21782` |
| 5 | 3.06% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20967` |
| 6 | 2.78% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 2.70% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 2.38% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 9 | 2.11% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 10 | 2.02% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 11 | 1.99% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8036` |
| 12 | 1.83% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 13 | 1.40% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 1.15% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7357` |
| 15 | 1.08% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10966` |

