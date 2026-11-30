# Baseline run: `mixed-150k-mod`

Server: `26.3-270-98df9e0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111792 -> 111229) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 65.230 / 115.337 / 250.165 / 449.189 |
| MSPT mean, ms | 80.624 |
| TPS estimate (1000/p50) | 15.3 |
| heap used / max, MB | 1916.4 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 11.04% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11595` |
| 2 | 6.61% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17472` |
| 3 | 6.32% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.68% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10254` |
| 5 | 3.33% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.70% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16142` |
| 7 | 2.39% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14763` |
| 8 | 1.98% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 9 | 1.66% | `java.lang.invoke.VarHandleBooleans$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 10 | 1.23% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7379` |
| 11 | 1.15% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 12 | 1.01% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 0.98% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17506` |
| 14 | 0.96% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9948` |
| 15 | 0.92% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11657` |

