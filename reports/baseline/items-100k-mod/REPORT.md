# Baseline run: `items-100k-mod`

Server: `26.3-270-98df9e0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62973 -> 62973) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 17.339 / 33.073 / 106.647 / 207.645 |
| MSPT mean, ms | 24.286 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1223.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.77% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11395` |
| 2 | 5.85% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 5.40% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10055` |
| 4 | 2.53% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.06% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11399` |
| 6 | 1.94% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11400` |
| 7 | 1.90% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7284` |
| 8 | 1.69% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9756` |
| 9 | 1.24% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.06% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 11 | 1.02% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 12 | 0.90% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15867` |
| 13 | 0.88% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 0.88% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11402` |
| 15 | 0.78% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17410` |

