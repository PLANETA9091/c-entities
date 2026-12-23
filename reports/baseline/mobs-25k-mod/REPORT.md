# Baseline run: `mobs-25k-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 23172 -> 18548) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 345.534 / 568.481 / 729.364 / 901.899 |
| MSPT mean, ms | 385.003 |
| TPS estimate (1000/p50) | 2.9 |
| heap used / max, MB | 1635.2 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 4.36% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 2.57% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 1.75% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 4 | 1.62% | `java.lang.invoke.VarHandleInts$FieldInstanceReadWrite.compareAndSet(VarHandle, Object, int, int) line: 178` |
| 5 | 1.49% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23760` |
| 6 | 1.47% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 7 | 1.44% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 8 | 1.37% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 9 | 0.92% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 10 | 0.86% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 11 | 0.85% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 12 | 0.83% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25221` |
| 13 | 0.79% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 14 | 0.72% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25080` |
| 15 | 0.72% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |

