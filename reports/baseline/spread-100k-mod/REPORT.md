# Baseline run: `spread-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88759 -> 88636) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 43.621 / 73.920 / 166.800 / 236.045 |
| MSPT mean, ms | 52.424 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2076.8 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.88% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11672` |
| 2 | 6.27% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.75% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10329` |
| 4 | 3.62% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 2.05% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.02% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17855` |
| 7 | 1.96% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.91% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10018` |
| 9 | 1.88% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 10 | 1.82% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16483` |
| 11 | 1.57% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17821` |
| 12 | 1.35% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7410` |
| 13 | 1.31% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 14 | 1.16% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6662` |
| 15 | 1.00% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |

