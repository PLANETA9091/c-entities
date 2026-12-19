# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88765 -> 88631) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 60.686 / 91.315 / 244.030 / 320.280 |
| MSPT mean, ms | 73.307 |
| TPS estimate (1000/p50) | 16.5 |
| heap used / max, MB | 2181.5 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.50% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13464` |
| 2 | 3.97% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11695` |
| 3 | 3.37% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.77% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23593` |
| 5 | 2.68% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.30% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21659` |
| 7 | 2.24% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 8 | 2.16% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 9 | 2.10% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8354` |
| 10 | 2.08% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 11 | 1.87% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21828` |
| 12 | 1.81% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 13 | 1.66% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 1.52% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 1.15% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11384` |

