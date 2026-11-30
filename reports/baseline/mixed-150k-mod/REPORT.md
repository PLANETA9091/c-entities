# Baseline run: `mixed-150k-mod`

Server: `26.3-271-f03aa8b (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111849 -> 111308) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 78.146 / 136.421 / 320.544 / 403.705 |
| MSPT mean, ms | 96.857 |
| TPS estimate (1000/p50) | 12.8 |
| heap used / max, MB | 1847.4 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 9.96% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11630` |
| 2 | 5.84% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.get(VarHandle, Object) line: 92` |
| 3 | 5.23% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17515` |
| 4 | 4.78% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 1000` |
| 5 | 3.93% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadWrite.set(VarHandle, Object, Object) line: 148` |
| 6 | 3.59% | `java.lang.invoke.VarHandleBooleans$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 7 | 2.58% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 8 | 2.57% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10289` |
| 9 | 2.38% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14798` |
| 10 | 2.12% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16177` |
| 11 | 1.21% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 12 | 0.95% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7396` |
| 13 | 0.90% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11691` |
| 14 | 0.87% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6648` |
| 15 | 0.83% | `java.lang.invoke.VarHandleInts$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |

