# Baseline run: `items-100k-mod`

Server: `26.3-265-26549c0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63039 -> 63039) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 16.939 / 29.766 / 100.926 / 255.970 |
| MSPT mean, ms | 22.992 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1362.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 4.81% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11107` |
| 2 | 4.08% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 3.96% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9767` |
| 4 | 3.67% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11111` |
| 5 | 2.96% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6544` |
| 6 | 2.77% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9468` |
| 7 | 2.54% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 8 | 1.70% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11126` |
| 9 | 1.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.37% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 11 | 1.28% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11112` |
| 12 | 1.17% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 1.01% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 6996` |
| 14 | 0.99% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17122` |
| 15 | 0.99% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11109` |

