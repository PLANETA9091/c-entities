# Baseline run: `spread-100k-mod`

Server: `26.3-265-26549c0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88791 -> 88678) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 48.776 / 81.575 / 214.780 / 267.004 |
| MSPT mean, ms | 59.348 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2211.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.40% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11107` |
| 2 | 5.18% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9817` |
| 3 | 3.74% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.25% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.61% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 6 | 2.24% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 7 | 1.91% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 8 | 1.88% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16862` |
| 9 | 1.82% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15582` |
| 10 | 1.54% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 6996` |
| 11 | 1.54% | `net.minecraft.world.entity.Entity.discard(EntityRemoveEvent$Cause) line: 685` |
| 12 | 1.34% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 1.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9468` |
| 14 | 1.11% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6255` |
| 15 | 0.98% | `net.minecraft.world.entity.Entity.getType() line: 633` |

