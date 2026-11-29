# Baseline run: `items-100k-mod`

Server: `26.3-265-26549c0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62978 -> 62977) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 15.112 / 29.181 / 109.737 / 387.514 |
| MSPT mean, ms | 22.429 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1270.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.27% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9914` |
| 2 | 7.98% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11254` |
| 3 | 6.24% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 2.66% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.37% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11258` |
| 6 | 2.32% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7143` |
| 7 | 2.22% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11259` |
| 8 | 1.37% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 9 | 1.34% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.24% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15726` |
| 11 | 1.02% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 12 | 0.95% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 13 | 0.90% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 14 | 0.78% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11261` |
| 15 | 0.66% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17269` |

