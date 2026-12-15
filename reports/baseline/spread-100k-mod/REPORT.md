# Baseline run: `spread-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 31397 -> 31264) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 17.257 / 51.302 / 267.844 / 423.889 |
| MSPT mean, ms | 30.020 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2159.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.64% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 5.46% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12519` |
| 3 | 3.55% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 4 | 3.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20082` |
| 5 | 3.36% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.43% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19583` |
| 7 | 1.58% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.41% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20005` |
| 9 | 1.39% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 10 | 1.26% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 995` |
| 11 | 1.17% | `net.minecraft.world.level.Level.guardEntityTick(Consumer, Entity) line: 1532` |
| 12 | 1.02% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 13 | 1.00% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 14 | 0.97% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 15 | 0.84% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |

