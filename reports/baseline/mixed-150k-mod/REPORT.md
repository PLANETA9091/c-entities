# Baseline run: `mixed-150k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111663 -> 111297) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 57.874 / 89.857 / 249.711 / 383.165 |
| MSPT mean, ms | 72.086 |
| TPS estimate (1000/p50) | 17.3 |
| heap used / max, MB | 2182.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 11.85% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 9.01% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 5.66% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18827` |
| 4 | 4.22% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.86% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16969` |
| 6 | 2.83% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 7 | 2.40% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.96% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 9 | 1.84% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 10 | 1.45% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 11 | 1.40% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18861` |
| 12 | 1.35% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 13 | 1.20% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12198` |
| 14 | 1.18% | `java.util.HashMap.getNode(Object) line: 586` |
| 15 | 1.12% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |

