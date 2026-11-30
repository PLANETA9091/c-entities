# Baseline run: `mobs-25k-native-mod`

Server: `26.3-271-f03aa8b (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25054 -> 25045) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 28.601 / 78.174 / 113.582 / 155.937 |
| MSPT mean, ms | 38.122 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1409.0 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.17% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14798` |
| 2 | 4.12% | `java.lang.invoke.VarHandleBooleans$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 3 | 3.55% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17515` |
| 4 | 3.09% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17549` |
| 5 | 2.32% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 6 | 2.26% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.get(VarHandle, Object) line: 92` |
| 7 | 1.85% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11518` |
| 8 | 1.83% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16177` |
| 9 | 1.57% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.49% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 11 | 1.39% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17528` |
| 12 | 1.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 13 | 1.11% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14723` |
| 14 | 0.98% | `java.lang.invoke.VarHandleInts$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 15 | 0.85% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |

