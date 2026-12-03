# Baseline run: `mixed-150k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111689 -> 111308) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 53.595 / 94.637 / 189.145 / 380.877 |
| MSPT mean, ms | 64.346 |
| TPS estimate (1000/p50) | 18.7 |
| heap used / max, MB | 1850.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.06% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11667` |
| 2 | 7.87% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 5.67% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17816` |
| 4 | 3.68% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.61% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10324` |
| 6 | 2.63% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16478` |
| 7 | 2.31% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.94% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17850` |
| 9 | 1.84% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 10 | 1.75% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 11 | 1.40% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6662` |
| 12 | 1.35% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10018` |
| 13 | 1.21% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 0.93% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11729` |
| 15 | 0.91% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11671` |

