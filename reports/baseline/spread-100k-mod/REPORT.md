# Baseline run: `spread-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88737 -> 88592) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 50.140 / 79.971 / 209.727 / 356.316 |
| MSPT mean, ms | 60.533 |
| TPS estimate (1000/p50) | 19.9 |
| heap used / max, MB | 1986.3 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 9.03% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11825` |
| 2 | 4.91% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.66% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10482` |
| 4 | 2.87% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 2.56% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.41% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 7 | 2.37% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 1.85% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16636` |
| 9 | 1.84% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10171` |
| 10 | 1.81% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17974` |
| 11 | 1.42% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7432` |
| 12 | 1.41% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 13 | 1.25% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 14 | 1.03% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 15 | 0.83% | `net.minecraft.world.entity.Entity.getType() line: 633` |

