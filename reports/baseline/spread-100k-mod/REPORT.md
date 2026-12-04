# Baseline run: `spread-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88789 -> 88668) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 43.641 / 69.704 / 184.532 / 283.858 |
| MSPT mean, ms | 52.516 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2073.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.14% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11689` |
| 2 | 5.97% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 3.61% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 4 | 3.51% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10346` |
| 5 | 2.43% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 6 | 2.15% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 7 | 1.81% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17838` |
| 8 | 1.76% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11693` |
| 9 | 1.69% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16500` |
| 10 | 1.55% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17872` |
| 11 | 1.28% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 12 | 1.20% | `dev.planeta9091.centities.CeHooks.syncVelReadWord(Entity, int) line: 17664` |
| 13 | 1.16% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 14 | 1.13% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7427` |
| 15 | 1.08% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6673` |

