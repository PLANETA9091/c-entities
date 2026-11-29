# Baseline run: `mobs-25k-native-mod`

Server: `26.3-270-98df9e0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25065 -> 25053) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 22.828 / 43.552 / 107.289 / 176.825 |
| MSPT mean, ms | 30.356 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1319.3 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 4.57% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17150` |
| 2 | 4.45% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14494` |
| 3 | 2.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 4 | 2.15% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 1.96% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17428` |
| 6 | 1.90% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 1.81% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15870` |
| 8 | 1.69% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11283` |
| 9 | 1.69% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 10 | 1.60% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 11 | 1.41% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 12 | 1.26% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 13 | 0.95% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 14 | 0.77% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 15 | 0.68% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |

