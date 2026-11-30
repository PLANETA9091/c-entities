# Baseline run: `items-100k-mod`

Server: `26.3-272-d749869 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62923 -> 62924) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 11.948 / 23.793 / 91.518 / 191.590 |
| MSPT mean, ms | 17.071 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1424.8 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.62% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10319` |
| 2 | 4.80% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 4.61% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11666` |
| 4 | 4.12% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11662` |
| 5 | 3.15% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 2.26% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11667` |
| 7 | 2.14% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7405` |
| 8 | 2.14% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10013` |
| 9 | 1.34% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11681` |
| 10 | 1.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11669` |
| 11 | 1.16% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16313` |
| 12 | 1.13% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7414` |
| 13 | 1.10% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 1.01% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 15 | 0.95% | `net.minecraft.world.entity.Entity.getX() line: 5100` |

