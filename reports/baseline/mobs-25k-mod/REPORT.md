# Baseline run: `mobs-25k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 23176 -> 18557) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 2956.629 / 3449.503 / 3725.842 / 4017.477 |
| MSPT mean, ms | 2532.963 |
| TPS estimate (1000/p50) | 0.3 |
| heap used / max, MB | 2099.2 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 48.41% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5254` |
| 2 | 3.68% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5326` |
| 3 | 1.26% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5253` |
| 4 | 1.23% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5236` |
| 5 | 0.89% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 6 | 0.73% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5268` |
| 7 | 0.65% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 8 | 0.60% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 9 | 0.59% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5244` |
| 10 | 0.44% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5327` |
| 11 | 0.43% | `dev.planeta9091.centities.CeHooks.setTicksFrozen$(Entity, int) line: 24049` |
| 12 | 0.41% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 13 | 0.39% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 14 | 0.37% | `java.lang.invoke.VarHandleInts$FieldInstanceReadWrite.compareAndSet(VarHandle, Object, int, int) line: 178` |
| 15 | 0.35% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |

