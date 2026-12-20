# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88778 -> 88644) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 61.538 / 99.266 / 243.046 / 256.257 |
| MSPT mean, ms | 74.067 |
| TPS estimate (1000/p50) | 16.3 |
| heap used / max, MB | 2273.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.34% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13965` |
| 2 | 4.11% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12196` |
| 3 | 3.62% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.00% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24930` |
| 5 | 2.77% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22563` |
| 6 | 2.76% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 7 | 2.64% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 8 | 2.41% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 9 | 2.19% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 10 | 2.03% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8811` |
| 11 | 1.90% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23111` |
| 12 | 1.79% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 13 | 1.72% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 14 | 1.44% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 0.94% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11878` |

