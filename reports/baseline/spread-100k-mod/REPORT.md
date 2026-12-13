# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88651 -> 88521) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 62.222 / 91.402 / 195.041 / 251.943 |
| MSPT mean, ms | 71.343 |
| TPS estimate (1000/p50) | 16.1 |
| heap used / max, MB | 2169.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.96% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12415` |
| 2 | 6.68% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19673` |
| 3 | 5.82% | `java.util.HashMap.getNode(Object) line: 586` |
| 4 | 5.78% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 5.09% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10859` |
| 6 | 3.11% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1810` |
| 7 | 2.62% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 2.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19852` |
| 9 | 2.06% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.44% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 11 | 1.13% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11548` |
| 12 | 1.12% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7682` |
| 13 | 1.10% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 14 | 1.01% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6917` |
| 15 | 0.90% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17829` |

