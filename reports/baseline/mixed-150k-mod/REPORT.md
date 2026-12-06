# Baseline run: `mixed-150k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111709 -> 111264) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 56.614 / 89.249 / 228.551 / 342.597 |
| MSPT mean, ms | 69.972 |
| TPS estimate (1000/p50) | 17.7 |
| heap used / max, MB | 1968.2 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 11.72% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12097` |
| 2 | 7.72% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 6.72% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18252` |
| 4 | 5.70% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10586` |
| 5 | 3.52% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.62% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16909` |
| 7 | 2.21% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.69% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.40% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 10 | 1.29% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6681` |
| 11 | 1.20% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12159` |
| 12 | 1.09% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3872` |
| 13 | 1.08% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18286` |
| 14 | 0.92% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 15 | 0.87% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12102` |

