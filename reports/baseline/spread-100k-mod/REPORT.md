# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88689 -> 88577) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 63.862 / 103.469 / 231.703 / 251.814 |
| MSPT mean, ms | 76.152 |
| TPS estimate (1000/p50) | 15.7 |
| heap used / max, MB | 2260.5 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.32% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13986` |
| 2 | 3.57% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22610` |
| 3 | 3.05% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12217` |
| 5 | 2.18% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.11% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25509` |
| 7 | 1.98% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 8 | 1.87% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11899` |
| 9 | 1.77% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.53% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 11 | 1.35% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22603` |
| 12 | 1.33% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24773` |
| 13 | 1.33% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 8318` |
| 14 | 1.09% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23235` |
| 15 | 1.08% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |

