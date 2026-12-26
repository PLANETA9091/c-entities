# Baseline run: `mixed-150k-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111684 -> 111135) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 56.349 / 70.092 / 148.389 / 252.565 |
| MSPT mean, ms | 60.100 |
| TPS estimate (1000/p50) | 17.7 |
| heap used / max, MB | 2066.2 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 3.96% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23176` |
| 2 | 3.85% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14947` |
| 3 | 2.95% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.77% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23247` |
| 5 | 2.59% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12733` |
| 6 | 2.37% | `net.minecraft.world.entity.EntitySelector.lambda$pushableBy$0(Entity, Team, Team$CollisionRule, Entity) line: 52` |
| 7 | 2.05% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 8 | 1.74% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23206` |
| 9 | 1.56% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 8739` |
| 10 | 1.46% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 11 | 1.40% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28782` |
| 12 | 1.37% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 13 | 1.34% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24134` |
| 14 | 1.34% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23240` |
| 15 | 1.25% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24142` |

