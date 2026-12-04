# Baseline run: `items-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63015 -> 63015) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 10.691 / 19.735 / 82.378 / 218.669 |
| MSPT mean, ms | 15.038 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1279.8 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.45% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10346` |
| 2 | 4.95% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 4.12% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11693` |
| 4 | 3.65% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 3.36% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11689` |
| 6 | 2.49% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10035` |
| 7 | 1.96% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11694` |
| 8 | 1.73% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7427` |
| 9 | 1.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 10 | 1.16% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11691` |
| 11 | 1.13% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11708` |
| 12 | 1.06% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 13 | 1.06% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18130` |
| 14 | 0.90% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 15 | 0.90% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10041` |

