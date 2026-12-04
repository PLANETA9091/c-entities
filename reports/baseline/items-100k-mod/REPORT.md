# Baseline run: `items-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62975 -> 62975) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 17.714 / 35.170 / 115.304 / 274.658 |
| MSPT mean, ms | 25.666 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1350.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 9.50% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11825` |
| 2 | 5.58% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10482` |
| 3 | 5.09% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 2.39% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.35% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7432` |
| 6 | 1.96% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11829` |
| 7 | 1.92% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11830` |
| 8 | 1.66% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10171` |
| 9 | 1.53% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.19% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16633` |
| 11 | 1.08% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 0.94% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 13 | 0.86% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 14 | 0.86% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 15 | 0.74% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11832` |

