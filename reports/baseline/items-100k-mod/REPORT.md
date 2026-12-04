# Baseline run: `items-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62990 -> 62990) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 15.494 / 28.131 / 97.291 / 252.046 |
| MSPT mean, ms | 21.462 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1223.3 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.37% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11672` |
| 2 | 4.31% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 3.88% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10329` |
| 4 | 3.73% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11676` |
| 5 | 2.89% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 2.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10018` |
| 7 | 2.21% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6913` |
| 8 | 1.61% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11677` |
| 9 | 1.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.42% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11691` |
| 11 | 1.40% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 1.20% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16480` |
| 13 | 1.18% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 1.16% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 15 | 1.13% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10024` |

