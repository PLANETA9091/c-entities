# Baseline run: `items-100k-mod`

Server: `26.3-271-f03aa8b (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62968 -> 62968) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 20.133 / 39.158 / 126.436 / 236.577 |
| MSPT mean, ms | 28.493 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1413.9 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 9.43% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11613` |
| 2 | 5.99% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 5.41% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadWrite.set(VarHandle, Object, Object) line: 148` |
| 4 | 4.96% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10272` |
| 5 | 2.34% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7379` |
| 6 | 2.09% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.get(VarHandle, Object) line: 92` |
| 7 | 1.78% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11617` |
| 8 | 1.70% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11618` |
| 9 | 1.33% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.19% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16157` |
| 11 | 1.15% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 12 | 0.92% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 13 | 0.74% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 0.74% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 15 | 0.70% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17770` |

