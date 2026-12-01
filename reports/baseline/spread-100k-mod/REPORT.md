# Baseline run: `spread-100k-mod`

Server: `26.3-272-d749869 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88770 -> 88639) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 53.643 / 101.015 / 223.199 / 378.121 |
| MSPT mean, ms | 65.438 |
| TPS estimate (1000/p50) | 18.6 |
| heap used / max, MB | 2161.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.47% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11662` |
| 2 | 4.62% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10319` |
| 3 | 4.38% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.34% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 3.06% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.55% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 2.32% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 8 | 2.03% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17654` |
| 9 | 1.82% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16316` |
| 10 | 1.63% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7405` |
| 11 | 1.41% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10013` |
| 12 | 1.28% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 1.15% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 0.96% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11724` |
| 15 | 0.91% | `net.minecraft.world.entity.Entity.getType() line: 633` |

