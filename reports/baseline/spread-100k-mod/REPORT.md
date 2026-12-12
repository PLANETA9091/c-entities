# Baseline run: `spread-100k-mod`

Server: `26.3-276-017191b (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88789 -> 88653) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 57.318 / 101.710 / 226.494 / 375.145 |
| MSPT mean, ms | 69.196 |
| TPS estimate (1000/p50) | 17.4 |
| heap used / max, MB | 2191.2 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.85% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12363` |
| 2 | 5.71% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 2.92% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 4 | 2.90% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10807` |
| 5 | 2.76% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.02% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19526` |
| 7 | 2.00% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 8 | 1.98% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10496` |
| 9 | 1.75% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19027` |
| 10 | 1.69% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7116` |
| 11 | 1.57% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1810` |
| 12 | 1.56% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 13 | 1.15% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6876` |
| 14 | 0.93% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 0.81% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |

