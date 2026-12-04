# Baseline run: `mixed-150k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111717 -> 111294) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 56.337 / 107.378 / 201.078 / 343.916 |
| MSPT mean, ms | 69.091 |
| TPS estimate (1000/p50) | 17.8 |
| heap used / max, MB | 1882.2 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.78% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11825` |
| 2 | 8.54% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 5.34% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17974` |
| 4 | 3.83% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.52% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10482` |
| 6 | 2.73% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16636` |
| 7 | 2.41% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 2.18% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.61% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18008` |
| 10 | 1.34% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 11 | 1.16% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 12 | 1.15% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10171` |
| 13 | 1.13% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6667` |
| 14 | 1.06% | `java.lang.reflect.Field.get(Object) line: 438` |
| 15 | 1.00% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3862` |

