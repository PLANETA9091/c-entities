# Baseline run: `items-100k-mod`

Server: `26.3-270-98df9e0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62976 -> 62976) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 14.725 / 29.712 / 102.259 / 279.792 |
| MSPT mean, ms | 22.039 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1365.8 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.53% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11527` |
| 2 | 7.97% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10186` |
| 3 | 5.96% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.08% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11532` |
| 6 | 1.99% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7339` |
| 7 | 1.91% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11531` |
| 8 | 1.65% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.40% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16050` |
| 10 | 1.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 11 | 1.20% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.04% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 13 | 0.92% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 0.92% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9887` |
| 15 | 0.79% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17663` |

