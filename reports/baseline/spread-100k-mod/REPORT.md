# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88824 -> 88685) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 54.462 / 91.807 / 196.109 / 219.193 |
| MSPT mean, ms | 64.787 |
| TPS estimate (1000/p50) | 18.4 |
| heap used / max, MB | 2405.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.01% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12981` |
| 2 | 5.92% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11393` |
| 3 | 4.32% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22007` |
| 4 | 4.05% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 3.42% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 3.33% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 7 | 2.86% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 8 | 2.46% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21192` |
| 9 | 2.11% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8152` |
| 10 | 1.75% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 11 | 1.72% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.64% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 13 | 1.15% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12082` |
| 14 | 1.15% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 19037` |
| 15 | 0.89% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |

