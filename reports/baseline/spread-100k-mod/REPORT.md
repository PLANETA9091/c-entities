# Baseline run: `spread-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88764 -> 88630) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 46.129 / 78.921 / 191.869 / 330.586 |
| MSPT mean, ms | 55.769 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2144.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 9.94% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11825` |
| 2 | 6.99% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10482` |
| 3 | 5.88% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.68% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 3.21% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.04% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17974` |
| 7 | 1.80% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.72% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16636` |
| 9 | 1.64% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 10 | 1.47% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7432` |
| 11 | 1.39% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 12 | 1.38% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 13 | 1.08% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6667` |
| 14 | 0.96% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10171` |
| 15 | 0.95% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |

