# Baseline run: `mobs-25k-native-mod`

Server: `26.3-270-98df9e0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25055 -> 25020) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 18.228 / 33.416 / 106.154 / 129.943 |
| MSPT mean, ms | 25.059 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1407.0 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.73% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17472` |
| 2 | 3.31% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14763` |
| 3 | 3.27% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.34% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.34% | `java.lang.invoke.VarHandleBooleans$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 6 | 2.34% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 7 | 2.17% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16142` |
| 8 | 1.74% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 9 | 1.70% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 10 | 1.61% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 1.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17770` |
| 12 | 1.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 13 | 1.36% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11483` |
| 14 | 1.27% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 1.23% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |

