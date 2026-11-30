# Baseline run: `items-100k-mod`

Server: `26.3-271-f03aa8b (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62994 -> 62995) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 19.237 / 36.895 / 110.710 / 207.680 |
| MSPT mean, ms | 25.869 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1396.9 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.06% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11630` |
| 2 | 4.71% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadWrite.set(VarHandle, Object, Object) line: 148` |
| 3 | 4.04% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10289` |
| 4 | 3.80% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.88% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11634` |
| 6 | 2.47% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.get(VarHandle, Object) line: 92` |
| 7 | 2.25% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9999` |
| 8 | 1.85% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16174` |
| 9 | 1.65% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.41% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6899` |
| 11 | 1.35% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 12 | 1.31% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1470` |
| 13 | 1.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 14 | 1.23% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7396` |
| 15 | 1.09% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11635` |

