# Baseline run: `items-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62934 -> 62934) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 23.920 / 55.925 / 119.534 / 252.190 |
| MSPT mean, ms | 31.658 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1362.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.23% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12164` |
| 2 | 6.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10622` |
| 3 | 5.42% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.55% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7458` |
| 5 | 2.30% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 6 | 2.01% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 1.56% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10311` |
| 8 | 1.51% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.33% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16942` |
| 10 | 1.33% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9481` |
| 11 | 1.13% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 1.06% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18728` |
| 13 | 1.02% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 14 | 0.84% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 15 | 0.70% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 161` |

