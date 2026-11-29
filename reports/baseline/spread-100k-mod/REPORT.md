# Baseline run: `spread-100k-mod`

Server: `26.3-265-26549c0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88735 -> 88603) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 40.493 / 65.363 / 161.956 / 223.216 |
| MSPT mean, ms | 47.777 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2084.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.95% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11268` |
| 2 | 5.73% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.59% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9978` |
| 4 | 3.34% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 2.37% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15743` |
| 6 | 2.13% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17042` |
| 7 | 1.90% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 1.77% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7157` |
| 9 | 1.74% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9629` |
| 10 | 1.72% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 11 | 1.68% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17023` |
| 12 | 1.53% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 1.50% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 1.25% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 1.18% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6416` |

