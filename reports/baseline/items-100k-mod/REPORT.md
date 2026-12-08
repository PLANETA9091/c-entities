# Baseline run: `items-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62939 -> 62939) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 23.044 / 58.996 / 121.177 / 263.382 |
| MSPT mean, ms | 31.210 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1450.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.30% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 6.23% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 5.71% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 4 | 3.20% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 5 | 1.82% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 6 | 1.73% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 7 | 1.54% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 8 | 1.28% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 9 | 1.26% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.10% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9484` |
| 11 | 0.93% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16960` |
| 12 | 0.91% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 13 | 0.89% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19114` |
| 14 | 0.72% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 15 | 0.70% | `net.minecraft.world.entity.Entity.getX() line: 5100` |

