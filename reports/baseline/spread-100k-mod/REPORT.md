# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88749 -> 88630) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 64.302 / 96.334 / 239.770 / 381.900 |
| MSPT mean, ms | 76.447 |
| TPS estimate (1000/p50) | 15.6 |
| heap used / max, MB | 2511.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 9.91% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12551` |
| 2 | 8.74% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 5.04% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10995` |
| 4 | 3.06% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.76% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20883` |
| 6 | 2.76% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 7 | 2.71% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 8 | 2.66% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20639` |
| 9 | 2.56% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.96% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 1.19% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7805` |
| 12 | 1.15% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 13 | 1.06% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11684` |
| 14 | 0.91% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.84% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18530` |

