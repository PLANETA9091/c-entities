# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88749 -> 88634) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 57.504 / 109.977 / 202.067 / 247.856 |
| MSPT mean, ms | 69.392 |
| TPS estimate (1000/p50) | 17.4 |
| heap used / max, MB | 2313.2 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.54% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12565` |
| 2 | 8.23% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.10% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11009` |
| 4 | 3.58% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20904` |
| 5 | 3.12% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 6 | 2.95% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 7 | 2.70% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20660` |
| 8 | 2.10% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 9 | 1.79% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10698` |
| 10 | 1.56% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 1.53% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.41% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 13 | 1.25% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11698` |
| 14 | 1.10% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7805` |
| 15 | 0.84% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7040` |

