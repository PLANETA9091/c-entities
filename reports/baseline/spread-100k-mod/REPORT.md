# Baseline run: `spread-100k-mod`

Server: `26.3-270-98df9e0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88804 -> 88674) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 49.839 / 80.891 / 199.858 / 281.172 |
| MSPT mean, ms | 59.853 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1996.4 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.84% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11527` |
| 2 | 5.27% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10186` |
| 3 | 4.29% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.33% | `java.lang.invoke.VarHandleBooleans$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 5 | 2.89% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.13% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 7 | 1.84% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16053` |
| 8 | 1.81% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17383` |
| 9 | 1.57% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9887` |
| 10 | 1.51% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 11 | 1.51% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7339` |
| 12 | 1.46% | `net.minecraft.world.entity.Entity.discard(EntityRemoveEvent$Cause) line: 685` |
| 13 | 1.20% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 14 | 1.12% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 1.03% | `net.minecraft.world.entity.Entity.getType() line: 633` |

