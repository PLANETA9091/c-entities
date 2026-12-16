# Baseline run: `mobs-25k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 23137 -> 18525) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 1986.356 / 2392.019 / 2580.228 / 2719.525 |
| MSPT mean, ms | 1800.773 |
| TPS estimate (1000/p50) | 0.5 |
| heap used / max, MB | 1653.7 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 31.91% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5011` |
| 2 | 5.45% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5083` |
| 3 | 1.55% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5010` |
| 4 | 1.34% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4993` |
| 5 | 1.03% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 1.02% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 0.90% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 8 | 0.86% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 9 | 0.67% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 10 | 0.61% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20512` |
| 11 | 0.59% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 12 | 0.58% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 13 | 0.56% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 14 | 0.56% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5025` |
| 15 | 0.56% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20692` |

