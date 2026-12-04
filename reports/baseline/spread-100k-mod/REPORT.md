# Baseline run: `spread-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88785 -> 88671) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 40.160 / 58.958 / 170.907 / 200.137 |
| MSPT mean, ms | 47.799 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2000.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11681` |
| 2 | 7.14% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.71% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10338` |
| 4 | 3.65% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 2.50% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16492` |
| 6 | 2.13% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17864` |
| 7 | 2.04% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 8 | 1.78% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 9 | 1.73% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 10 | 1.61% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17830` |
| 11 | 1.55% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 12 | 1.53% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10027` |
| 13 | 1.50% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7419` |
| 14 | 1.46% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 1.09% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6662` |

