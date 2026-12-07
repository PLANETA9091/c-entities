# Baseline run: `spread-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88767 -> 88634) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 57.296 / 112.241 / 207.809 / 228.629 |
| MSPT mean, ms | 68.365 |
| TPS estimate (1000/p50) | 17.5 |
| heap used / max, MB | 2094.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.62% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12164` |
| 2 | 4.03% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 3.06% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10622` |
| 4 | 2.97% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.66% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 6 | 2.65% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10311` |
| 7 | 2.28% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16945` |
| 8 | 2.24% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 9 | 1.90% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 10 | 1.86% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18805` |
| 11 | 1.53% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.47% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18306` |
| 13 | 1.27% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 14 | 1.18% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6944` |
| 15 | 1.14% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |

