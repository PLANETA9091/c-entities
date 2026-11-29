# Baseline run: `spread-100k-mod`

Server: `26.3-270-98df9e0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88756 -> 88618) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 49.444 / 76.729 / 205.414 / 359.966 |
| MSPT mean, ms | 59.444 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1972.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.79% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11425` |
| 2 | 4.74% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.58% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10135` |
| 4 | 3.16% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.78% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 6 | 2.09% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15900` |
| 7 | 2.04% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 8 | 1.83% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7308` |
| 9 | 1.81% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14569` |
| 10 | 1.71% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17180` |
| 11 | 1.68% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.60% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9786` |
| 13 | 1.26% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 14 | 1.00% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 15 | 0.90% | `net.minecraft.world.entity.Entity.getType() line: 633` |

