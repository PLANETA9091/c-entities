# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88745 -> 88637) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 65.165 / 112.207 / 233.514 / 321.724 |
| MSPT mean, ms | 78.521 |
| TPS estimate (1000/p50) | 15.3 |
| heap used / max, MB | 2368.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 9.00% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12519` |
| 2 | 6.72% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20082` |
| 3 | 5.52% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 5.09% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10963` |
| 5 | 4.09% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 2.89% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 7 | 2.76% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 8 | 2.33% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20261` |
| 9 | 1.94% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.73% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 1.46% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.20% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7786` |
| 13 | 0.84% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11652` |
| 14 | 0.82% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.82% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7021` |

