# Baseline run: `spread-100k-mod`

Server: `26.3-272-d749869 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88844 -> 88740) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 45.853 / 78.858 / 181.077 / 291.512 |
| MSPT mean, ms | 54.980 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2208.5 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 9.11% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11662` |
| 2 | 6.88% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10319` |
| 3 | 5.85% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.63% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 3.11% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.06% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 2.03% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17654` |
| 8 | 1.80% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16316` |
| 9 | 1.71% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 10 | 1.48% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7405` |
| 11 | 1.34% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6657` |
| 12 | 1.10% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 13 | 1.06% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 14 | 0.95% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 0.81% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11724` |

