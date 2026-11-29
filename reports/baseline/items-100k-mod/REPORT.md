# Baseline run: `items-100k-mod`

Server: `26.3-265-26549c0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62974 -> 62975) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 11.601 / 20.040 / 86.828 / 209.116 |
| MSPT mean, ms | 15.809 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1482.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.06% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11272` |
| 2 | 3.54% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9928` |
| 3 | 3.44% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.92% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.70% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11273` |
| 6 | 2.67% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11268` |
| 7 | 2.11% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 8 | 1.92% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9629` |
| 9 | 1.89% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11287` |
| 10 | 1.52% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6705` |
| 11 | 1.46% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11270` |
| 12 | 1.12% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 13 | 1.09% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 1.09% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7157` |
| 15 | 1.09% | `net.minecraft.world.entity.Entity.getX() line: 5100` |

