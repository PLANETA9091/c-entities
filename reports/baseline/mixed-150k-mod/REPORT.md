# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 44925 -> 44900) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 29.956 / 84.367 / 279.857 / 717.221 |
| MSPT mean, ms | 44.972 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1826.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.20% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.03% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12519` |
| 3 | 5.74% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19583` |
| 4 | 3.74% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20082` |
| 5 | 3.60% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 6 | 2.27% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7032` |
| 7 | 2.01% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.70% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20123` |
| 9 | 1.59% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7021` |
| 10 | 1.54% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 1.43% | `net.minecraft.server.level.ServerLevel.moonrise$midTickTasks() line: 357` |
| 12 | 1.22% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 995` |
| 13 | 1.02% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 14 | 0.75% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 15 | 0.68% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |

