# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88762 -> 88626) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 52.180 / 80.572 / 212.207 / 297.633 |
| MSPT mean, ms | 63.199 |
| TPS estimate (1000/p50) | 19.2 |
| heap used / max, MB | 2130.9 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.93% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 6.14% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14070` |
| 3 | 4.13% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12301` |
| 4 | 3.15% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 5 | 2.87% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.57% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 7 | 2.57% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22744` |
| 8 | 2.33% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8916` |
| 9 | 1.77% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13001` |
| 10 | 1.48% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 11 | 1.40% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 12 | 1.23% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 13 | 1.11% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 14 | 0.94% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23853` |
| 15 | 0.83% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24854` |

