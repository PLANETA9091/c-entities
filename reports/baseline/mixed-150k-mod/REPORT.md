# Baseline run: `mixed-150k-mod`

Server: `26.3-276-017191b (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111624 -> 111181) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 56.666 / 94.982 / 215.671 / 302.850 |
| MSPT mean, ms | 68.191 |
| TPS estimate (1000/p50) | 17.6 |
| heap used / max, MB | 1816.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 12.64% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12363` |
| 2 | 9.38% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 7.26% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19027` |
| 4 | 4.32% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.72% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10807` |
| 6 | 2.20% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 7 | 2.15% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.48% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19061` |
| 9 | 1.42% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10496` |
| 10 | 1.16% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 11 | 1.15% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6865` |
| 12 | 1.14% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12394` |
| 13 | 1.02% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7630` |
| 14 | 1.02% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 0.89% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |

