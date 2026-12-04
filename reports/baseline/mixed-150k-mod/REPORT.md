# Baseline run: `mixed-150k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111842 -> 111293) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 62.378 / 113.848 / 250.923 / 404.056 |
| MSPT mean, ms | 77.024 |
| TPS estimate (1000/p50) | 16.0 |
| heap used / max, MB | 1838.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.71% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11825` |
| 2 | 6.53% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17974` |
| 3 | 6.12% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.71% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10482` |
| 5 | 3.67% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.91% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 2.80% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16636` |
| 8 | 1.59% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 9 | 1.39% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7432` |
| 10 | 1.20% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 1.17% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6667` |
| 12 | 1.11% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18008` |
| 13 | 1.08% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10171` |
| 14 | 0.97% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11886` |
| 15 | 0.85% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |

