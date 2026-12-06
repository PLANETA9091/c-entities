# Baseline run: `spread-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88815 -> 88682) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 48.446 / 74.742 / 192.671 / 381.635 |
| MSPT mean, ms | 57.686 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2100.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.29% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12093` |
| 2 | 7.14% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10582` |
| 3 | 6.07% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.47% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 3.06% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.09% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 2.05% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18248` |
| 8 | 1.76% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16905` |
| 9 | 1.41% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 10 | 1.41% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 11 | 1.25% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6677` |
| 12 | 1.14% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 13 | 1.11% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7442` |
| 14 | 0.95% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18282` |
| 15 | 0.89% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10271` |

