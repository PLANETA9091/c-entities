# Baseline run: `spread-100k-mod`

Server: `26.3-271-f03aa8b (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88745 -> 88622) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 49.043 / 71.222 / 195.594 / 334.642 |
| MSPT mean, ms | 58.025 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2070.5 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.47% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11613` |
| 2 | 6.36% | `java.lang.invoke.VarHandleBooleans$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 3 | 6.27% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.get(VarHandle, Object) line: 92` |
| 4 | 4.42% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10272` |
| 5 | 4.25% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadWrite.set(VarHandle, Object, Object) line: 148` |
| 6 | 2.88% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14826` |
| 7 | 2.45% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 2.13% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17490` |
| 9 | 1.75% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 10 | 1.46% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16160` |
| 11 | 1.20% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 12 | 1.14% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 13 | 1.12% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 1.08% | `java.lang.invoke.VarHandleInts$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 15 | 1.08% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6631` |

