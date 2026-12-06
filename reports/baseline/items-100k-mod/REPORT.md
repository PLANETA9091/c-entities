# Baseline run: `items-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62912 -> 62912) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 14.059 / 29.010 / 102.857 / 253.610 |
| MSPT mean, ms | 21.067 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1458.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.55% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 2 | 6.55% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12097` |
| 3 | 5.87% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10586` |
| 4 | 3.45% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.66% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12101` |
| 6 | 2.41% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12102` |
| 7 | 2.03% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7446` |
| 8 | 1.95% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10275` |
| 9 | 1.15% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16906` |
| 10 | 1.01% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 11 | 1.01% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 12 | 0.99% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 13 | 0.93% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10281` |
| 14 | 0.90% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6932` |
| 15 | 0.88% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |

