# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88813 -> 88676) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 53.964 / 77.037 / 189.353 / 204.912 |
| MSPT mean, ms | 61.665 |
| TPS estimate (1000/p50) | 18.5 |
| heap used / max, MB | 2201.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.12% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 6.10% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12534` |
| 3 | 3.81% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20512` |
| 4 | 2.80% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20692` |
| 5 | 2.79% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 6 | 2.79% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 7 | 2.73% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 2.46% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10978` |
| 9 | 1.64% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.56% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 11 | 1.09% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11667` |
| 12 | 1.06% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7810` |
| 13 | 1.01% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7801` |
| 14 | 1.00% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 15 | 0.93% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7047` |

