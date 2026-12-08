# Baseline run: `spread-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88771 -> 88646) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 53.767 / 108.580 / 218.609 / 284.767 |
| MSPT mean, ms | 65.570 |
| TPS estimate (1000/p50) | 18.6 |
| heap used / max, MB | 2177.8 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.77% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 4.94% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.58% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 4 | 3.23% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.98% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 6 | 2.17% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 7 | 2.13% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 8 | 1.95% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 9 | 1.94% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 10 | 1.89% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18731` |
| 11 | 1.89% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16963` |
| 12 | 1.45% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 1.32% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 14 | 1.12% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 15 | 1.11% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |

