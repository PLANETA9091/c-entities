# Baseline run: `mixed-150k-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111759 -> 111340) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 58.072 / 72.520 / 176.904 / 275.832 |
| MSPT mean, ms | 62.415 |
| TPS estimate (1000/p50) | 17.2 |
| heap used / max, MB | 1998.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 9.04% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14947` |
| 2 | 6.45% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24142` |
| 3 | 4.11% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23176` |
| 4 | 4.02% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12733` |
| 5 | 3.07% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 6150` |
| 6 | 2.96% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 2.45% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 8 | 1.85% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23247` |
| 9 | 1.56% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 10 | 1.45% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 11 | 1.36% | `net.minecraft.world.entity.Entity.getSharedFlag(int)` |
| 12 | 1.36% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28782` |
| 13 | 1.19% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9253` |
| 14 | 1.10% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12969` |
| 15 | 1.10% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 15018` |

