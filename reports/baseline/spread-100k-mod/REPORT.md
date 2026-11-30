# Baseline run: `spread-100k-mod`

Server: `26.3-271-f03aa8b (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88874 -> 88758) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 52.607 / 86.697 / 216.523 / 314.925 |
| MSPT mean, ms | 63.207 |
| TPS estimate (1000/p50) | 19.0 |
| heap used / max, MB | 1990.3 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.52% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11630` |
| 2 | 7.25% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.get(VarHandle, Object) line: 92` |
| 3 | 6.91% | `java.lang.invoke.VarHandleBooleans$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 4 | 5.64% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadWrite.set(VarHandle, Object, Object) line: 148` |
| 5 | 4.54% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10289` |
| 6 | 2.93% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14843` |
| 7 | 2.62% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17515` |
| 8 | 1.90% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 9 | 1.48% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16177` |
| 10 | 1.34% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 11 | 1.25% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6648` |
| 12 | 1.07% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 1.06% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14783` |
| 14 | 1.00% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7396` |
| 15 | 0.94% | `java.lang.invoke.VarHandleInts$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |

