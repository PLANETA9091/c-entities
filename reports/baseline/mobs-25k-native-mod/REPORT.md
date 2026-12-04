# Baseline run: `mobs-25k-native-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25053 -> 25041) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 19.794 / 40.822 / 106.247 / 119.765 |
| MSPT mean, ms | 28.184 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1259.5 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.37% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 3.91% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17974` |
| 3 | 3.35% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16636` |
| 4 | 2.24% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 1.90% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 1.64% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 7 | 1.64% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11713` |
| 8 | 1.64% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.60% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.08% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 11 | 0.97% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 0.97% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 13 | 0.93% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 14 | 0.86% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.75% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18008` |

