# Baseline run: `mobs-25k-native-mod`

Server: `26.3-270-98df9e0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25058 -> 25053) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 20.196 / 42.635 / 115.462 / 210.934 |
| MSPT mean, ms | 28.475 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1417.9 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 4.73% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17180` |
| 2 | 3.67% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14524` |
| 3 | 1.97% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 4 | 1.94% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 1.91% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 1.85% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 7 | 1.50% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 8 | 1.50% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 9 | 1.50% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15900` |
| 10 | 1.44% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 1.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11313` |
| 12 | 0.78% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 0.69% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 14 | 0.69% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 15 | 0.69% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |

