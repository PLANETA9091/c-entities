# Baseline run: `spread-100k-mod`

Server: `26.3-270-98df9e0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88761 -> 88643) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 67.032 / 168.416 / 287.894 / 513.530 |
| MSPT mean, ms | 84.189 |
| TPS estimate (1000/p50) | 14.9 |
| heap used / max, MB | 2153.2 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.99% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11595` |
| 2 | 5.74% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 5.06% | `java.lang.invoke.VarHandleBooleans$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 4 | 3.44% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10254` |
| 5 | 2.23% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17472` |
| 6 | 2.04% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17506` |
| 7 | 1.93% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 1.88% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6882` |
| 9 | 1.87% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9948` |
| 10 | 1.82% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 11 | 1.19% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16142` |
| 12 | 1.12% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 13 | 1.09% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 1.03% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6642` |
| 15 | 0.99% | `net.minecraft.world.entity.Entity.discard(EntityRemoveEvent$Cause) line: 685` |

