# Baseline run: `spread-100k-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88739 -> 88601) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 56.981 / 114.016 / 208.715 / 274.976 |
| MSPT mean, ms | 69.871 |
| TPS estimate (1000/p50) | 17.5 |
| heap used / max, MB | 2256.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.57% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 5.39% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14753` |
| 3 | 3.65% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23839` |
| 4 | 3.28% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 3.12% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12540` |
| 6 | 2.30% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 7 | 2.25% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 2.22% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 9 | 1.86% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9064` |
| 10 | 1.66% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25300` |
| 11 | 1.61% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 12 | 1.38% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 13 | 1.20% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 14 | 1.11% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 1.05% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |

