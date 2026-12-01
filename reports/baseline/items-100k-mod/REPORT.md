# Baseline run: `items-100k-mod`

Server: `26.3-272-d749869 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62996 -> 62997) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 10.638 / 20.413 / 78.712 / 123.917 |
| MSPT mean, ms | 14.673 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1546.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.40% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11666` |
| 2 | 4.80% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 4.77% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10319` |
| 4 | 3.27% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.97% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11667` |
| 6 | 2.93% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11662` |
| 7 | 2.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10013` |
| 8 | 2.13% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7405` |
| 9 | 1.20% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 10 | 1.13% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7414` |
| 11 | 1.13% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17946` |
| 12 | 1.10% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11681` |
| 13 | 1.07% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 1.07% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16313` |
| 15 | 1.00% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |

