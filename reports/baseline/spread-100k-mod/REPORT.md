# Baseline run: `spread-100k-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88712 -> 88570) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 63.600 / 110.582 / 211.244 / 275.195 |
| MSPT mean, ms | 76.072 |
| TPS estimate (1000/p50) | 15.7 |
| heap used / max, MB | 2203.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.32% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 3.93% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14684` |
| 3 | 2.87% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23770` |
| 4 | 2.47% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 2.35% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12533` |
| 6 | 2.31% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 7 | 2.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27171` |
| 8 | 2.03% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26066` |
| 9 | 2.01% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 10 | 1.97% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 11 | 1.95% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 12 | 1.56% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 13 | 1.26% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25231` |
| 14 | 1.26% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 15 | 1.20% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |

