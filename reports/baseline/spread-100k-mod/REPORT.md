# Baseline run: `spread-100k-mod`

Server: `26.3-265-26549c0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88776 -> 88654) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 48.500 / 78.192 / 199.489 / 352.408 |
| MSPT mean, ms | 58.559 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2037.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.85% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11107` |
| 2 | 4.07% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 3.49% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9817` |
| 4 | 2.78% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.52% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9468` |
| 6 | 2.46% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 7 | 2.32% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16881` |
| 8 | 2.06% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6544` |
| 9 | 1.66% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16862` |
| 10 | 1.54% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 11 | 1.29% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 12 | 1.23% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15582` |
| 13 | 1.22% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 14 | 1.20% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11111` |
| 15 | 1.15% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 912` |

