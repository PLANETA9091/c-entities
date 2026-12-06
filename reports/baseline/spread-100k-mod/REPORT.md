# Baseline run: `spread-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88821 -> 88700) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 55.181 / 106.409 / 226.640 / 361.074 |
| MSPT mean, ms | 67.403 |
| TPS estimate (1000/p50) | 18.1 |
| heap used / max, MB | 2223.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.91% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12097` |
| 2 | 4.26% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.01% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10586` |
| 4 | 3.40% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 3.14% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 6 | 2.54% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 7 | 2.50% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 2.19% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18252` |
| 9 | 2.14% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16909` |
| 10 | 1.70% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7446` |
| 11 | 1.38% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10275` |
| 12 | 1.24% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 13 | 1.04% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 14 | 0.99% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6681` |
| 15 | 0.91% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18286` |

