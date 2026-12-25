# Baseline run: `spread-100k-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88748 -> 88625) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 43.219 / 62.615 / 137.117 / 220.560 |
| MSPT mean, ms | 49.755 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2315.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14864` |
| 2 | 4.79% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 3 | 3.72% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12651` |
| 4 | 3.37% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 5 | 3.10% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 2.43% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9172` |
| 7 | 2.13% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.98% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 9 | 1.57% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28042` |
| 10 | 1.51% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12887` |
| 11 | 1.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27991` |
| 12 | 1.24% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 13 | 0.95% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 14 | 0.92% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 15 | 0.90% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23093` |

