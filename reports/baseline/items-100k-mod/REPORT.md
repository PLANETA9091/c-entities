# Baseline run: `items-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62988 -> 62988) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 20.159 / 46.147 / 113.099 / 263.869 |
| MSPT mean, ms | 27.730 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1328.9 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.23% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 5.38% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 3 | 5.27% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 2.68% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 5 | 2.68% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 6 | 1.80% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 1.72% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 8 | 1.66% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19153` |
| 9 | 1.55% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9479` |
| 10 | 1.24% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9484` |
| 11 | 1.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 12 | 1.16% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16960` |
| 13 | 1.07% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 0.99% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 15 | 0.93% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |

