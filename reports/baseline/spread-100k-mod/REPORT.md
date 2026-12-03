# Baseline run: `spread-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88767 -> 88640) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 39.266 / 65.520 / 171.862 / 266.905 |
| MSPT mean, ms | 47.236 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2332.3 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.72% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11667` |
| 2 | 5.83% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.69% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10324` |
| 4 | 3.47% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 2.44% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16478` |
| 6 | 2.21% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17816` |
| 7 | 1.95% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 8 | 1.84% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17850` |
| 9 | 1.67% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10018` |
| 10 | 1.60% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 11 | 1.55% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 12 | 1.47% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7410` |
| 13 | 1.35% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 14 | 1.23% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 15 | 1.03% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |

