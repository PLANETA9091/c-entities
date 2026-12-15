# JVM hotspots (JFR ExecutionSample)

Samples: 43396

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 32.92% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5005` |
| 2 | 5.02% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5077` |
| 3 | 1.41% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5004` |
| 4 | 1.20% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4987` |
| 5 | 1.00% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 0.95% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 0.81% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 8 | 0.78% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 9 | 0.68% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 10 | 0.67% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 11 | 0.62% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 12 | 0.58% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20468` |
| 13 | 0.55% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 14 | 0.54% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20289` |
| 15 | 0.50% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 16 | 0.49% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5019` |
| 17 | 0.47% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 18 | 0.46% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 19 | 0.45% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 20 | 0.44% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 21 | 0.38% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 22 | 0.37% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 23 | 0.36% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 24 | 0.34% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 25 | 0.28% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 26 | 0.28% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13167` |
| 27 | 0.28% | `io.netty.buffer.AbstractByteBuf.writeBytes(ByteBuf, int, int) line: 1111` |
| 28 | 0.26% | `java.util.HashMap.getNode(Object) line: 586` |
| 29 | 0.26% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 30 | 0.25% | `java.lang.AbstractStringBuilder.ensureCapacityNewCoder(byte[], byte, int, int, byte) line: 290` |
| 31 | 0.24% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 32 | 0.24% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 33 | 0.24% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11661` |
| 34 | 0.24% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 35 | 0.24% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12820` |
| 36 | 0.24% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 37 | 0.23% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 38 | 0.23% | `io.netty.buffer.AbstractByteBuf.ensureAccessible() line: 1479` |
| 39 | 0.23% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 40 | 0.22% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 41 | 0.22% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 42 | 0.21% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 43 | 0.21% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 44 | 0.20% | `java.lang.invoke.VarHandleLongs$Array.getVolatile(VarHandle, Object, int) line: 769` |
| 45 | 0.20% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 46 | 0.20% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12998` |
| 47 | 0.19% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13245` |
| 48 | 0.19% | `java.lang.Enum.ordinal() line: 128` |
| 49 | 0.19% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 50 | 0.19% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 13807` |
| 51 | 0.19% | `io.netty.channel.AbstractChannelHandlerContext.executor() line: 135` |
| 52 | 0.18% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 53 | 0.18% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 54 | 0.18% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 55 | 0.18% | `jdk.internal.foreign.MemorySessionImpl.checkValidStateRaw() line: 200` |
| 56 | 0.17% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 57 | 0.17% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 58 | 0.16% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.writeProcessedValues(ByteBuf) line: 297` |
| 59 | 0.16% | `java.util.EnumMap.get(Object) line: 248` |
| 60 | 0.16% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, boolean, ChannelPromise) line: 798` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 41.39% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2875` |
| 2 | 1.24% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 3 | 0.95% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 0.84% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 5 | 0.83% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 6 | 0.81% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 7 | 0.72% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20478` |
| 8 | 0.69% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 9 | 0.67% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 10 | 0.60% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17721` |
| 11 | 0.55% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 12 | 0.54% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13260` |
| 13 | 0.53% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 14 | 0.53% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 14409` |
| 15 | 0.51% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 16 | 0.50% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 17 | 0.50% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 18 | 0.41% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 221` |
| 19 | 0.39% | `net.minecraft.world.entity.LivingEntity.handleRelativeFrictionAndCalculateMovement(Vec3, float) line: 3315` |
| 20 | 0.38% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13245` |
| 21 | 0.38% | `io.netty.util.concurrent.MpscIntQueue$MpscAtomicIntegerArrayQueue.offer(int) line: 163` |
| 22 | 0.37% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 23 | 0.37% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 155` |
| 24 | 0.35% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 25 | 0.35% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 26 | 0.35% | `com.viaversion.viaversion.protocol.ProtocolPipelineImpl.transform(Direction, State, PacketWrapper) line: 110` |
| 27 | 0.34% | `io.netty.buffer.AdaptivePoolingAllocator.allocate(int, int, Thread, AdaptivePoolingAllocator$AdaptiveByteBuf) line: 254` |
| 28 | 0.34% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 29 | 0.31% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17718` |
| 30 | 0.30% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13166` |

GC pauses: 0, total 0 ms

