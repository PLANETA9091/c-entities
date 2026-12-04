# Baseline run: `spread-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88743 -> 88644) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 43.655 / 63.108 / 167.264 / 266.866 |
| MSPT mean, ms | 51.567 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2096.4 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 9.60% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11825` |
| 2 | 6.46% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.43% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10482` |
| 4 | 3.85% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 2.19% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16636` |
| 6 | 2.07% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17974` |
| 7 | 2.06% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 8 | 2.01% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 9 | 1.96% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 10 | 1.39% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18008` |
| 11 | 1.27% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 12 | 1.24% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 13 | 1.01% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7432` |
| 14 | 1.01% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6667` |
| 15 | 0.97% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10172` |

