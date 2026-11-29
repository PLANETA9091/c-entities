# Baseline run: `items-100k-mod`

Server: `26.3-270-98df9e0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63043 -> 63044) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 13.040 / 22.689 / 91.997 / 203.491 |
| MSPT mean, ms | 17.647 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1521.4 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.65% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11429` |
| 2 | 4.88% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 4.20% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11425` |
| 4 | 3.83% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10085` |
| 5 | 3.04% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 1.76% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 7 | 1.67% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11427` |
| 8 | 1.39% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11430` |
| 9 | 1.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 10 | 1.28% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7308` |
| 11 | 1.25% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11444` |
| 12 | 1.22% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 1.22% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 1.11% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7317` |
| 15 | 1.08% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10266` |

