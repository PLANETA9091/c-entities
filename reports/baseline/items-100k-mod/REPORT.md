# Baseline run: `items-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62972 -> 62972) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 14.979 / 28.027 / 106.484 / 242.226 |
| MSPT mean, ms | 21.641 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1207.2 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.46% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11667` |
| 2 | 7.56% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10324` |
| 3 | 5.98% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.46% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.28% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11671` |
| 6 | 2.11% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11672` |
| 7 | 1.65% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7410` |
| 8 | 1.65% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16468` |
| 9 | 1.53% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.19% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 11 | 1.02% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 12 | 0.97% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 13 | 0.97% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 0.92% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11674` |
| 15 | 0.87% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10018` |

