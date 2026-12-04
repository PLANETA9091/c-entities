# Baseline run: `items-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62858 -> 62858) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 17.555 / 32.853 / 106.447 / 341.067 |
| MSPT mean, ms | 24.932 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1215.2 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.44% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11681` |
| 2 | 6.13% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 5.03% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10338` |
| 4 | 2.98% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.48% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7419` |
| 6 | 2.27% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11685` |
| 7 | 1.84% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11686` |
| 8 | 1.75% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10027` |
| 9 | 1.23% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16489` |
| 10 | 1.08% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 11 | 1.04% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11688` |
| 12 | 1.02% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 13 | 0.97% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 14 | 0.95% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 15 | 0.91% | `net.minecraft.world.entity.Entity.getX() line: 5100` |

