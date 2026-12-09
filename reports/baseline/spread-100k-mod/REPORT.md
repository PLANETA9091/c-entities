# Baseline run: `spread-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88873 -> 88755) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 47.623 / 78.675 / 188.639 / 257.374 |
| MSPT mean, ms | 56.556 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2399.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.49% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 6.13% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 5.36% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 4 | 3.32% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 3.05% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.16% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 2.12% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18791` |
| 8 | 1.75% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16969` |
| 9 | 1.72% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 10 | 1.35% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 11 | 1.31% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 12 | 1.19% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 13 | 1.16% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19290` |
| 14 | 1.07% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 1.01% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |

