# Baseline run: `mixed-150k-mod`

Server: `26.3-271-f03aa8b (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111711 -> 111221) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 63.818 / 108.124 / 233.845 / 351.211 |
| MSPT mean, ms | 76.816 |
| TPS estimate (1000/p50) | 15.7 |
| heap used / max, MB | 1965.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.90% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11613` |
| 2 | 6.86% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.get(VarHandle, Object) line: 92` |
| 3 | 6.47% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17490` |
| 4 | 4.11% | `java.lang.invoke.VarHandleBooleans$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 5 | 4.06% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadWrite.set(VarHandle, Object, Object) line: 148` |
| 6 | 3.02% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10272` |
| 7 | 2.97% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 8 | 2.91% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14781` |
| 9 | 2.76% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 10 | 2.26% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16160` |
| 11 | 1.34% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6631` |
| 12 | 1.33% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 1.07% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 14 | 0.92% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 0.85% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |

