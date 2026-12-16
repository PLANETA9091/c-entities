# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88732 -> 88589) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 69.774 / 127.769 / 230.419 / 283.456 |
| MSPT mean, ms | 82.899 |
| TPS estimate (1000/p50) | 14.3 |
| heap used / max, MB | 2350.4 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.13% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12538` |
| 2 | 6.50% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 6.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20664` |
| 4 | 4.31% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10982` |
| 5 | 2.61% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.59% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 7 | 2.56% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20844` |
| 8 | 2.11% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 9 | 1.83% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.55% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 11 | 1.47% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.39% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 13 | 1.32% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7805` |
| 14 | 1.32% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11671` |
| 15 | 0.67% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18517` |

