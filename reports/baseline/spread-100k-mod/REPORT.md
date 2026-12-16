# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88801 -> 88660) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 63.701 / 86.696 / 226.521 / 240.746 |
| MSPT mean, ms | 73.480 |
| TPS estimate (1000/p50) | 15.7 |
| heap used / max, MB | 2204.5 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.05% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12533` |
| 2 | 7.84% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.63% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20483` |
| 4 | 3.22% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 5 | 2.63% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20663` |
| 6 | 2.43% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10977` |
| 7 | 2.37% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 8 | 2.12% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 9 | 2.00% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.20% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7800` |
| 11 | 1.14% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 12 | 1.04% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 13 | 0.99% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 14 | 0.96% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 15 | 0.92% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |

