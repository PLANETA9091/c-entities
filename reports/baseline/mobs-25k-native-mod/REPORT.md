# Baseline run: `mobs-25k-native-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25061 -> 25048) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 24.043 / 51.348 / 111.616 / 196.699 |
| MSPT mean, ms | 32.769 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1447.4 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 3.86% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18827` |
| 2 | 2.48% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 2.48% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 4 | 2.31% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 5 | 2.03% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19367` |
| 6 | 2.03% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 7 | 1.90% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 8 | 1.86% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 9 | 1.55% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 10 | 1.21% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 11 | 1.00% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 12 | 0.93% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15494` |
| 13 | 0.90% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 14 | 0.83% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 15 | 0.76% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |

