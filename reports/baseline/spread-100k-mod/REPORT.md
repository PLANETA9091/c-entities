# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88711 -> 88586) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 70.963 / 160.077 / 268.493 / 307.838 |
| MSPT mean, ms | 86.770 |
| TPS estimate (1000/p50) | 14.1 |
| heap used / max, MB | 2340.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.09% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12514` |
| 2 | 6.17% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19935` |
| 3 | 5.29% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 4.41% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10958` |
| 5 | 3.71% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 2.42% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20114` |
| 7 | 2.36% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 8 | 2.07% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 9 | 2.04% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 10 | 1.68% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 11 | 1.60% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.46% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 13 | 1.19% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7781` |
| 14 | 1.17% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11647` |
| 15 | 0.80% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7016` |

