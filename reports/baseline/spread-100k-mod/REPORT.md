# Baseline run: `spread-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88801 -> 88658) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 51.643 / 88.507 / 202.876 / 384.423 |
| MSPT mean, ms | 62.113 |
| TPS estimate (1000/p50) | 19.4 |
| heap used / max, MB | 2131.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.47% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11667` |
| 2 | 4.12% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 2.98% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10324` |
| 4 | 2.76% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 2.67% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10018` |
| 7 | 2.43% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 8 | 2.21% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17843` |
| 9 | 2.16% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16471` |
| 10 | 1.76% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 1.54% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17809` |
| 12 | 1.54% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6913` |
| 13 | 1.11% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 14 | 1.06% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 15 | 1.04% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |

