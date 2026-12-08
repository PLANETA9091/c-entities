# Baseline run: `spread-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88776 -> 88647) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 47.369 / 95.354 / 194.694 / 269.962 |
| MSPT mean, ms | 58.843 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2041.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.80% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 5.13% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 3 | 4.52% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.76% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.37% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18692` |
| 6 | 2.33% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 7 | 2.26% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 8 | 1.99% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 9 | 1.94% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 10 | 1.59% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16963` |
| 11 | 1.47% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.15% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 1.13% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 1.09% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 15 | 1.02% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |

