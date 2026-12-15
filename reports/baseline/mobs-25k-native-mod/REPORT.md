# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 24997 -> 24989) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 19.683 / 45.246 / 420.541 / 976.964 |
| MSPT mean, ms | 37.631 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1360.2 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.37% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 4.29% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19583` |
| 3 | 1.93% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18225` |
| 4 | 1.83% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 1.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 6 | 1.43% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 7 | 1.40% | `dev.planeta9091.centities.CeHooks.ubsEmpty(Entity) line: 18626` |
| 8 | 1.21% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 9 | 1.09% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 10 | 0.99% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12376` |
| 11 | 0.81% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 995` |
| 12 | 0.78% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 13 | 0.62% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 14 | 0.62% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 15 | 0.59% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |

