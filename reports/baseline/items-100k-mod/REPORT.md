# Baseline run: `items-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63002 -> 63001) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 16.725 / 35.582 / 116.092 / 221.837 |
| MSPT mean, ms | 24.878 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1234.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.85% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10319` |
| 2 | 6.95% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11662` |
| 3 | 5.62% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 2.60% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.25% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11666` |
| 6 | 2.08% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11667` |
| 7 | 1.67% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.56% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7405` |
| 9 | 1.50% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 10 | 1.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 11 | 1.25% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16320` |
| 12 | 1.15% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 13 | 0.87% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17953` |
| 14 | 0.77% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10013` |
| 15 | 0.75% | `net.minecraft.world.entity.Entity.getX() line: 5100` |

