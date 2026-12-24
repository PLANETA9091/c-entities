# Baseline run: `mobs-25k-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 23265 -> 18582) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 378.041 / 605.594 / 770.788 / 918.586 |
| MSPT mean, ms | 417.826 |
| TPS estimate (1000/p50) | 2.6 |
| heap used / max, MB | 2053.4 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 4.00% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 2.09% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 1.43% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 4 | 1.33% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 5 | 1.19% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23770` |
| 6 | 1.01% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 7 | 0.94% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 8 | 0.92% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 9 | 0.82% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 10 | 0.79% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 11 | 0.77% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25036` |
| 12 | 0.75% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 13 | 0.75% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 14 | 0.69% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25231` |
| 15 | 0.69% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25090` |

