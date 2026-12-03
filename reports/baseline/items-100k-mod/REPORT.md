# Baseline run: `items-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63029 -> 63029) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 16.531 / 32.931 / 108.933 / 315.821 |
| MSPT mean, ms | 24.099 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1246.3 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.57% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11667` |
| 2 | 5.78% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10324` |
| 3 | 5.39% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 2.60% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.13% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7410` |
| 6 | 1.89% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11672` |
| 7 | 1.74% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11671` |
| 8 | 1.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10018` |
| 9 | 1.35% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16475` |
| 10 | 1.35% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 11 | 1.33% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 1.01% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 13 | 1.01% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 0.88% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11674` |
| 15 | 0.86% | `net.minecraft.world.entity.Entity.getX() line: 5100` |

