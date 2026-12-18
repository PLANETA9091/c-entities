# Baseline run: `mobs-25k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 23188 -> 18501) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 2783.951 / 3452.117 / 3688.645 / 3875.082 |
| MSPT mean, ms | 2698.379 |
| TPS estimate (1000/p50) | 0.4 |
| heap used / max, MB | 1633.8 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 42.48% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5059` |
| 2 | 3.69% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5131` |
| 3 | 1.04% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 0.99% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5041` |
| 5 | 0.98% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5058` |
| 6 | 0.78% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 7 | 0.77% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5073` |
| 8 | 0.71% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 9 | 0.65% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 10 | 0.60% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5057` |
| 11 | 0.55% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 12 | 0.55% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 9282` |
| 13 | 0.49% | `java.lang.invoke.VarHandleInts$FieldInstanceReadWrite.compareAndSet(VarHandle, Object, int, int) line: 178` |
| 14 | 0.45% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 15 | 0.45% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |

