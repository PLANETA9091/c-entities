# Baseline run: `items-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63014 -> 63013) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 16.616 / 33.004 / 104.763 / 220.513 |
| MSPT mean, ms | 23.814 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1291.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.72% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12093` |
| 2 | 5.61% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 5.15% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10582` |
| 4 | 2.89% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.67% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12097` |
| 6 | 2.04% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7442` |
| 7 | 1.54% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10271` |
| 8 | 1.43% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.39% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12098` |
| 10 | 1.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 11 | 1.13% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 12 | 1.09% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16902` |
| 13 | 1.07% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 0.93% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12112` |
| 15 | 0.91% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12100` |

