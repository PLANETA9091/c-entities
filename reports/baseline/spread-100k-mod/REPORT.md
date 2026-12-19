# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88768 -> 88656) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 63.922 / 97.768 / 245.703 / 266.248 |
| MSPT mean, ms | 76.757 |
| TPS estimate (1000/p50) | 15.6 |
| heap used / max, MB | 2527.9 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.85% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13103` |
| 2 | 3.97% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11515` |
| 3 | 3.81% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21253` |
| 4 | 3.09% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.55% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22647` |
| 6 | 2.54% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 7 | 2.44% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 8 | 2.26% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8174` |
| 9 | 2.24% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 2.09% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 1.91% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21421` |
| 12 | 1.59% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 13 | 1.44% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 1.38% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 1.10% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11204` |

