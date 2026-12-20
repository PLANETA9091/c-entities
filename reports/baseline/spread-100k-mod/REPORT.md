# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88786 -> 88657) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 65.169 / 105.730 / 220.561 / 299.137 |
| MSPT mean, ms | 76.937 |
| TPS estimate (1000/p50) | 15.3 |
| heap used / max, MB | 2178.5 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 4.59% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13617` |
| 2 | 3.12% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21834` |
| 3 | 2.90% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.65% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24201` |
| 5 | 2.59% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11848` |
| 6 | 2.47% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 7 | 2.28% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 1.86% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11530` |
| 9 | 1.85% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.47% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22382` |
| 11 | 1.43% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 12 | 1.39% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 21754` |
| 13 | 1.33% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 1.33% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 15 | 1.22% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8463` |

