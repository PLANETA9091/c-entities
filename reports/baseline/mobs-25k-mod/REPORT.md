# Baseline run: `mobs-25k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 23281 -> 18522) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 498.723 / 746.541 / 999.704 / 1085.584 |
| MSPT mean, ms | 543.277 |
| TPS estimate (1000/p50) | 2.0 |
| heap used / max, MB | 1663.1 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 3.40% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 2.60% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 1.00% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 4 | 0.98% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 5 | 0.96% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 6 | 0.95% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22737` |
| 7 | 0.85% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 8 | 0.72% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 9 | 0.71% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 10 | 0.71% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 11 | 0.68% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 12 | 0.65% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 13 | 0.58% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 14 | 0.58% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 15 | 0.56% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |

