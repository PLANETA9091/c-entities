# Baseline run: `mixed-150k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111799 -> 111382) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 49.598 / 76.588 / 196.707 / 346.696 |
| MSPT mean, ms | 58.284 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1976.5 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.73% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 5.69% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18292` |
| 3 | 5.11% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12119` |
| 4 | 3.12% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12123` |
| 5 | 2.75% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.38% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18326` |
| 7 | 1.99% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10608` |
| 8 | 1.64% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 9 | 1.62% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16931` |
| 10 | 1.30% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12181` |
| 11 | 1.18% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12124` |
| 12 | 1.16% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 13 | 1.10% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 14 | 1.04% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 15 | 1.01% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3884` |

