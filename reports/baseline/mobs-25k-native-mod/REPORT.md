# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25061 -> 25048) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 35.991 / 55.876 / 121.743 / 184.729 |
| MSPT mean, ms | 43.768 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1346.3 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.16% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 3.70% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 3 | 2.94% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21421` |
| 4 | 2.90% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.36% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.17% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12204` |
| 7 | 2.02% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21253` |
| 8 | 2.00% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 9 | 1.48% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 10 | 1.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 11 | 1.29% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21246` |
| 12 | 1.22% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 13 | 1.17% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 14 | 1.05% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 15 | 1.05% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21284` |

