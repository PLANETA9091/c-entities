# Baseline run: `items-100k-mod`

Server: `26.3-265-26549c0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62933 -> 62932) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 15.673 / 31.338 / 103.244 / 332.140 |
| MSPT mean, ms | 22.422 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1354.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.18% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11107` |
| 2 | 5.88% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 4.63% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9767` |
| 4 | 2.78% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11111` |
| 5 | 2.41% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 2.15% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 6996` |
| 7 | 1.70% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11112` |
| 8 | 1.21% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15579` |
| 9 | 1.16% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9468` |
| 10 | 1.10% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 11 | 1.10% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 12 | 0.99% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 13 | 0.84% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17122` |
| 14 | 0.84% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11114` |
| 15 | 0.77% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11126` |

