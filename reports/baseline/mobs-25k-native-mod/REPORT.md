# Baseline run: `mobs-25k-native-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25057 -> 25045) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 24.835 / 56.655 / 112.892 / 246.169 |
| MSPT mean, ms | 32.824 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1331.8 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.75% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 5.54% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17661` |
| 3 | 2.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 4 | 2.10% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 1.98% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11550` |
| 6 | 1.83% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 1.80% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 8 | 1.77% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16323` |
| 9 | 1.59% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 10 | 1.56% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 11 | 1.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17971` |
| 12 | 0.90% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 13 | 0.87% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 0.87% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 15 | 0.84% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |

