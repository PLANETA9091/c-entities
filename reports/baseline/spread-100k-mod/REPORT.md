# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88862 -> 88732) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 64.227 / 101.613 / 234.057 / 338.308 |
| MSPT mean, ms | 76.445 |
| TPS estimate (1000/p50) | 15.6 |
| heap used / max, MB | 2103.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.82% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12528` |
| 2 | 7.32% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 6.14% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20289` |
| 4 | 4.84% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10972` |
| 5 | 3.17% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 6 | 3.04% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 7 | 2.81% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 8 | 2.62% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20468` |
| 9 | 2.13% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.99% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 1.49% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.45% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11661` |
| 13 | 1.20% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7795` |
| 14 | 0.88% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7030` |
| 15 | 0.70% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |

