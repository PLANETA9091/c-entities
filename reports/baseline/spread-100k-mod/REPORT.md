# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88737 -> 88605) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 67.012 / 121.483 / 264.103 / 328.716 |
| MSPT mean, ms | 82.502 |
| TPS estimate (1000/p50) | 14.9 |
| heap used / max, MB | 2199.8 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.88% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12744` |
| 2 | 3.87% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11188` |
| 3 | 3.77% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21673` |
| 4 | 3.21% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 3.04% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20858` |
| 6 | 2.65% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 7 | 2.45% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 2.44% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 9 | 2.30% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 10 | 1.99% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 11 | 1.81% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 12 | 1.76% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7947` |
| 13 | 1.49% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 1.19% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7268` |
| 15 | 1.11% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10877` |

