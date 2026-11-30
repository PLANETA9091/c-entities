# Baseline run: `spread-100k-mod`

Server: `26.3-272-d749869 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88775 -> 88652) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 48.951 / 81.177 / 186.470 / 266.103 |
| MSPT mean, ms | 57.765 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2205.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.45% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11662` |
| 2 | 4.07% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 3.53% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10319` |
| 4 | 2.75% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.65% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10013` |
| 6 | 2.21% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17688` |
| 7 | 2.19% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 8 | 2.11% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.79% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16316` |
| 10 | 1.43% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6908` |
| 11 | 1.40% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 12 | 1.36% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17654` |
| 13 | 1.20% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7405` |
| 14 | 1.17% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 15 | 0.96% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |

