# Baseline run: `items-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62962 -> 62962) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 21.562 / 45.844 / 119.181 / 262.723 |
| MSPT mean, ms | 29.946 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1313.8 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 8.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 3 | 6.52% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.13% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9484` |
| 5 | 2.31% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 6 | 2.22% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 7 | 1.70% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16966` |
| 8 | 1.50% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.35% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 10 | 1.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 11 | 1.11% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19177` |
| 12 | 1.06% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 13 | 0.89% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 0.81% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 15 | 0.79% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |

