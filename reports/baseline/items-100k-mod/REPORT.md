# Baseline run: `items-100k-mod`

Server: `26.3-276-017191b (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63016 -> 63016) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 23.153 / 61.575 / 114.904 / 322.241 |
| MSPT mean, ms | 31.700 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1292.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.66% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12363` |
| 2 | 5.92% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 4.69% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10807` |
| 4 | 2.33% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 5 | 2.26% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7630` |
| 6 | 1.78% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9666` |
| 7 | 1.74% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.74% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1810` |
| 9 | 1.46% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 10 | 1.35% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10496` |
| 11 | 1.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 1.03% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 13 | 0.98% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19449` |
| 14 | 0.91% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9673` |
| 15 | 0.80% | `net.minecraft.world.entity.Entity.getX() line: 5100` |

