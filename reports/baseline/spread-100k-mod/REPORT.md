# Baseline run: `spread-100k-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88845 -> 88721) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 59.808 / 79.945 / 175.812 / 213.872 |
| MSPT mean, ms | 66.161 |
| TPS estimate (1000/p50) | 16.7 |
| heap used / max, MB | 2174.3 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.09% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14947` |
| 2 | 4.89% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12733` |
| 3 | 4.01% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 4 | 3.03% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 2.88% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.79% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 7 | 2.66% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9253` |
| 8 | 2.31% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28729` |
| 9 | 1.99% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 10 | 1.71% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 11 | 1.64% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28678` |
| 12 | 1.34% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12969` |
| 13 | 1.18% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 14 | 1.09% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23176` |
| 15 | 0.99% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 15018` |

