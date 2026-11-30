# Baseline run: `items-100k-mod`

Server: `26.3-270-98df9e0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63025 -> 63024) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 15.616 / 31.002 / 101.548 / 210.757 |
| MSPT mean, ms | 22.352 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1418.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.89% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11595` |
| 2 | 5.14% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 4.35% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10254` |
| 4 | 2.94% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.31% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7379` |
| 6 | 2.25% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11599` |
| 7 | 1.65% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11600` |
| 8 | 1.41% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9948` |
| 9 | 1.24% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 11 | 1.11% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17752` |
| 12 | 0.99% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11602` |
| 13 | 0.92% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 14 | 0.84% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 0.79% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16139` |

