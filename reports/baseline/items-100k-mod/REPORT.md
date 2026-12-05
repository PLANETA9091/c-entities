# Baseline run: `items-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62888 -> 62889) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 16.352 / 29.820 / 99.491 / 204.019 |
| MSPT mean, ms | 22.446 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1311.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.49% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12048` |
| 2 | 4.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10537` |
| 3 | 3.85% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.49% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12052` |
| 5 | 3.08% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 2.59% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12067` |
| 7 | 2.18% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10226` |
| 8 | 1.68% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6922` |
| 9 | 1.52% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 11 | 1.22% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16857` |
| 12 | 1.07% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7436` |
| 13 | 1.04% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 1.04% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12053` |
| 15 | 1.00% | `net.minecraft.world.entity.Entity.getX() line: 5100` |

