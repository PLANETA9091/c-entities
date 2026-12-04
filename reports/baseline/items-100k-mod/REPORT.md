# Baseline run: `items-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62985 -> 62985) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 12.825 / 23.932 / 98.162 / 227.238 |
| MSPT mean, ms | 18.711 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1312.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.12% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11825` |
| 2 | 6.78% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 5.59% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10482` |
| 4 | 3.63% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.55% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11829` |
| 6 | 2.50% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11830` |
| 7 | 1.73% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7432` |
| 8 | 1.67% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10171` |
| 9 | 1.25% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 10 | 1.11% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16633` |
| 11 | 1.02% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 1.02% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 13 | 1.02% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18266` |
| 14 | 0.94% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.88% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10177` |

