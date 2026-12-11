# Baseline run: `items-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62979 -> 62980) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 23.684 / 60.861 / 128.182 / 243.476 |
| MSPT mean, ms | 32.398 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1231.5 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.50% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12139` |
| 2 | 6.08% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 5.46% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10597` |
| 4 | 3.09% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7433` |
| 5 | 2.40% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 6 | 1.82% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 7 | 1.75% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10286` |
| 8 | 1.62% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 9 | 1.42% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19225` |
| 10 | 1.35% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9456` |
| 11 | 1.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 0.93% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 13 | 0.91% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 0.67% | `java.util.ArrayList$Itr.next() line: 1058` |
| 15 | 0.47% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9451` |

