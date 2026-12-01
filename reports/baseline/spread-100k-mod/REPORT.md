# Baseline run: `spread-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88777 -> 88671) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 48.902 / 78.413 / 218.192 / 402.129 |
| MSPT mean, ms | 59.652 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2155.5 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.49% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11662` |
| 2 | 5.81% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.34% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10319` |
| 4 | 3.83% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 2.46% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.30% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 1.99% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17695` |
| 8 | 1.78% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16323` |
| 9 | 1.76% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10013` |
| 10 | 1.71% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17661` |
| 11 | 1.38% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6657` |
| 12 | 1.37% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 1.18% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 14 | 1.07% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 15 | 1.03% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7405` |

