# JVM hotspots (JFR ExecutionSample)

Samples: 42872

## Top 60 by self-time (leaf frames)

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
| 16 | 0.53% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 17 | 0.53% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 18 | 0.51% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 19 | 0.45% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 20 | 0.42% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 21 | 0.38% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 22 | 0.37% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 23 | 0.35% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 24 | 0.35% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 25 | 0.34% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13173` |
| 26 | 0.34% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 27 | 0.31% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 28 | 0.29% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 29 | 0.29% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getInstance(Holder) line: 46` |
| 30 | 0.28% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 31 | 0.25% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 32 | 0.24% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12826` |
| 33 | 0.24% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 34 | 0.23% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 35 | 0.22% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 36 | 0.22% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 13004` |
| 37 | 0.21% | `java.util.HashMap.getNode(Object) line: 586` |
| 38 | 0.21% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 39 | 0.21% | `java.util.EnumMap.get(Object) line: 248` |
| 40 | 0.21% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 41 | 0.21% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11667` |
| 42 | 0.21% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, boolean, ChannelPromise) line: 798` |
| 43 | 0.21% | `dev.planeta9091.centities.CeHooks.flushAllEmpty(Map, Map, Map) line: 14374` |
| 44 | 0.21% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 45 | 0.21% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 46 | 0.20% | `io.netty.buffer.AbstractByteBuf.ensureAccessible() line: 1479` |
| 47 | 0.19% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 48 | 0.19% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 49 | 0.19% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 13813` |
| 50 | 0.19% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 51 | 0.19% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 52 | 0.19% | `java.lang.invoke.VarHandleLongs$Array.getVolatile(VarHandle, Object, int) line: 769` |
| 53 | 0.19% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 54 | 0.18% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 14414` |
| 55 | 0.17% | `java.lang.ref.Reference.refersToImpl(Object) line: 391` |
| 56 | 0.17% | `java.util.EnumMap$EnumMapIterator.hasNext() line: 523` |
| 57 | 0.17% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 58 | 0.17% | `dev.planeta9091.centities.CeHooks.flushAllEmpty(Map, Map, Map) line: 14373` |
| 59 | 0.16% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 60 | 0.16% | `com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.get(int) line: 327` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 41.21% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2881` |
| 2 | 1.31% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 3 | 1.03% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 0.94% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 5 | 0.94% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 6 | 0.90% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 7 | 0.79% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20702` |
| 8 | 0.76% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 9 | 0.67% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17727` |
| 10 | 0.63% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 11 | 0.61% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 14415` |
| 12 | 0.56% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 13 | 0.56% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 14 | 0.53% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 15 | 0.52% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13266` |
| 16 | 0.52% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 17 | 0.50% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 18 | 0.49% | `io.netty.util.concurrent.MpscIntQueue$MpscAtomicIntegerArrayQueue.offer(int) line: 163` |
| 19 | 0.42% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 20 | 0.42% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 221` |
| 21 | 0.41% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13251` |
| 22 | 0.38% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 23 | 0.36% | `com.viaversion.viaversion.protocol.ProtocolPipelineImpl.transform(Direction, State, PacketWrapper) line: 110` |
| 24 | 0.35% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 25 | 0.35% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 26 | 0.35% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 155` |
| 27 | 0.35% | `net.minecraft.world.entity.LivingEntity.handleRelativeFrictionAndCalculateMovement(Vec3, float) line: 3315` |
| 28 | 0.33% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 13342` |
| 29 | 0.32% | `io.netty.buffer.AdaptivePoolingAllocator.allocate(int, int, Thread, AdaptivePoolingAllocator$AdaptiveByteBuf) line: 254` |
| 30 | 0.31% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, ChannelPromise) line: 737` |

GC pauses: 0, total 0 ms

