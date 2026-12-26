# Baseline run: `spread-100k-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88764 -> 88623) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 42.948 / 64.857 / 122.630 / 162.719 |
| MSPT mean, ms | 49.275 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2374.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.77% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14947` |
| 2 | 4.39% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 3 | 3.62% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12733` |
| 4 | 2.90% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9253` |
| 5 | 2.76% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 6 | 2.34% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 2.34% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.90% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 9 | 1.67% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12969` |
| 10 | 1.57% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28678` |
| 11 | 1.45% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28729` |
| 12 | 1.06% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 13 | 1.04% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 30` |
| 14 | 0.93% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 15 | 0.93% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21481` |

