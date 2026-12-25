# Baseline run: `mixed-150k-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111680 -> 111270) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 53.858 / 66.683 / 167.185 / 229.988 |
| MSPT mean, ms | 57.662 |
| TPS estimate (1000/p50) | 18.6 |
| heap used / max, MB | 2099.9 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.27% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14864` |
| 2 | 5.12% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23093` |
| 3 | 3.48% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12651` |
| 4 | 3.05% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23164` |
| 5 | 2.74% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 2.74% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 6069` |
| 7 | 2.07% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23123` |
| 8 | 2.05% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24054` |
| 9 | 2.04% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 10 | 1.86% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23157` |
| 11 | 1.48% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 12 | 1.42% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 13 | 1.39% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24046` |
| 14 | 1.22% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 15 | 1.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28095` |

