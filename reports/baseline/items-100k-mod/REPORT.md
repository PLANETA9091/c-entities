# Baseline run: `items-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62972 -> 62972) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 23.336 / 55.251 / 112.686 / 266.807 |
| MSPT mean, ms | 30.935 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1545.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 2 | 7.55% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 3 | 5.77% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.35% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 5 | 2.09% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 6 | 2.03% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 1.51% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9484` |
| 8 | 1.35% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.10% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.04% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16966` |
| 11 | 0.99% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19213` |
| 12 | 0.88% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 13 | 0.88% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19215` |
| 14 | 0.88% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9491` |
| 15 | 0.85% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |

