# Baseline run: `mixed-150k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111708 -> 111203) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 55.637 / 96.897 / 213.671 / 324.648 |
| MSPT mean, ms | 68.697 |
| TPS estimate (1000/p50) | 18.0 |
| heap used / max, MB | 1910.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.10% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11681` |
| 2 | 7.56% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 7.04% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17830` |
| 4 | 4.87% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10338` |
| 5 | 3.85% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.31% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16492` |
| 7 | 1.74% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.38% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 9 | 1.36% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 10 | 1.35% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 11 | 1.32% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6662` |
| 12 | 1.20% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 0.98% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 14 | 0.96% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11743` |
| 15 | 0.93% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3853` |

