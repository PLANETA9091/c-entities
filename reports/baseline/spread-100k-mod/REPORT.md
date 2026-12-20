# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88667 -> 88541) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 54.373 / 92.970 / 215.790 / 245.626 |
| MSPT mean, ms | 65.499 |
| TPS estimate (1000/p50) | 18.4 |
| heap used / max, MB | 2335.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.82% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13965` |
| 2 | 6.11% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12196` |
| 3 | 4.08% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.66% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24918` |
| 5 | 3.40% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 6 | 3.01% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 7 | 2.28% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 8 | 2.10% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22551` |
| 9 | 2.06% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8811` |
| 10 | 1.73% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 11 | 1.72% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 12 | 1.60% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 13 | 1.39% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23099` |
| 14 | 1.38% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12896` |
| 15 | 1.00% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20434` |

