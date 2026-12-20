# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88749 -> 88611) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 62.947 / 101.957 / 242.941 / 292.533 |
| MSPT mean, ms | 75.924 |
| TPS estimate (1000/p50) | 15.9 |
| heap used / max, MB | 2547.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.93% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13905` |
| 2 | 3.91% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12136` |
| 3 | 3.28% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22129` |
| 4 | 2.98% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.61% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.51% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 7 | 2.42% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 2.41% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24503` |
| 9 | 2.16% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8751` |
| 10 | 2.05% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 1.69% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 12 | 1.68% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22684` |
| 13 | 1.56% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 1.33% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 15 | 1.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11818` |

