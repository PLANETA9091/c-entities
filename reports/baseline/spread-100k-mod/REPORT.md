# Baseline run: `spread-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88758 -> 88625) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 47.814 / 80.383 / 193.343 / 306.070 |
| MSPT mean, ms | 57.148 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2292.2 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.59% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12119` |
| 2 | 7.29% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10608` |
| 3 | 6.42% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.72% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 2.89% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.14% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 1.92% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16931` |
| 8 | 1.88% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18292` |
| 9 | 1.55% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 10 | 1.48% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6693` |
| 11 | 1.30% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 12 | 1.06% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7458` |
| 13 | 0.83% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 14 | 0.77% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10297` |
| 15 | 0.72% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |

