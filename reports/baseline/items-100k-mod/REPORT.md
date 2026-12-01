# Baseline run: `items-100k-mod`

Server: `26.3-272-d749869 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63057 -> 63058) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 13.099 / 24.965 / 98.616 / 368.071 |
| MSPT mean, ms | 19.688 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1208.2 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.39% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10319` |
| 2 | 6.52% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11662` |
| 3 | 5.55% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.04% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.96% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11666` |
| 6 | 2.24% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11667` |
| 7 | 2.03% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7405` |
| 8 | 1.77% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.21% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11669` |
| 10 | 1.19% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 11 | 1.16% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 12 | 0.90% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16313` |
| 13 | 0.87% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 14 | 0.84% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 15 | 0.79% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10013` |

