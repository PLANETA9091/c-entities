# Baseline run: `items-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63013 -> 63013) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 26.330 / 50.650 / 110.897 / 324.804 |
| MSPT mean, ms | 33.921 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1370.5 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.64% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 4.00% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 3.67% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 4 | 3.14% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 5 | 2.27% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9484` |
| 6 | 1.97% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 7 | 1.55% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 8 | 1.49% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9479` |
| 9 | 1.46% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16966` |
| 10 | 1.42% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6947` |
| 11 | 1.40% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.33% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 1.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 14 | 1.00% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 15 | 0.92% | `net.minecraft.world.entity.Entity.getX() line: 5100` |

