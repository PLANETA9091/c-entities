# Baseline run: `mobs-25k-native-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25064 -> 25057) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 22.541 / 42.442 / 113.471 / 165.680 |
| MSPT mean, ms | 30.606 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1327.3 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.03% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 3.77% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18791` |
| 3 | 2.13% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 1.95% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16969` |
| 5 | 1.91% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 1.66% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 7 | 1.60% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 8 | 1.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 9 | 1.16% | `dev.planeta9091.centities.CeHooks.ubsEmpty(Entity) line: 17847` |
| 10 | 1.04% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 11 | 0.97% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12024` |
| 12 | 0.94% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 13 | 0.85% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 14 | 0.82% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 15 | 0.82% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |

