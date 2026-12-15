# JVM hotspots (JFR ExecutionSample)

Samples: 44720

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 33.52% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4996` |
| 2 | 5.13% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5068` |
| 3 | 1.57% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4995` |
| 4 | 1.39% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 1.31% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4978` |
| 6 | 0.85% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 0.84% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 8 | 0.76% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 9 | 0.76% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 10 | 0.63% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 11 | 0.61% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 12 | 0.59% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 13 | 0.59% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 14 | 0.58% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 15 | 0.58% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20261` |
| 16 | 0.54% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 17 | 0.53% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5010` |
| 18 | 0.47% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 19 | 0.44% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 20 | 0.40% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 21 | 0.35% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 22 | 0.34% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 23 | 0.32% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 24 | 0.31% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 25 | 0.31% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 26 | 0.30% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13158` |
| 27 | 0.29% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 28 | 0.28% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11652` |
| 29 | 0.26% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 30 | 0.25% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 31 | 0.25% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 32 | 0.24% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 33 | 0.23% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 34 | 0.23% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 35 | 0.23% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 36 | 0.23% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 13798` |
| 37 | 0.22% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 38 | 0.22% | `java.lang.Enum.ordinal() line: 128` |
| 39 | 0.21% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 40 | 0.21% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 41 | 0.21% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.writeProcessedValues(ByteBuf) line: 297` |
| 42 | 0.20% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, boolean, ChannelPromise) line: 798` |
| 43 | 0.20% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 44 | 0.20% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12811` |
| 45 | 0.20% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 46 | 0.19% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep()` |
| 47 | 0.19% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12989` |
| 48 | 0.19% | `com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.get(int) line: 327` |
| 49 | 0.19% | `java.util.ArrayDeque.size() line: 647` |
| 50 | 0.18% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 51 | 0.18% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 52 | 0.18% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5028` |
| 53 | 0.18% | `java.lang.invoke.VarHandleLongs$Array.getVolatile(VarHandle, Object, int) line: 769` |
| 54 | 0.18% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 55 | 0.18% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 56 | 0.18% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 57 | 0.17% | `io.netty.buffer.AbstractByteBuf.ensureAccessible() line: 1479` |
| 58 | 0.17% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 59 | 0.17% | `java.util.EnumMap.get(Object) line: 248` |
| 60 | 0.16% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 42.50% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2866` |
| 2 | 0.94% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 3 | 0.85% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 0.83% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 5 | 0.79% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 6 | 0.78% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 7 | 0.78% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20271` |
| 8 | 0.74% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 9 | 0.73% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 10 | 0.66% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 11 | 0.65% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 12 | 0.61% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 13 | 0.59% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 14330` |
| 14 | 0.59% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20148` |
| 15 | 0.49% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 16 | 0.48% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13236` |
| 17 | 0.47% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 18 | 0.46% | `io.netty.util.concurrent.MpscIntQueue$MpscAtomicIntegerArrayQueue.offer(int) line: 163` |
| 19 | 0.44% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13251` |
| 20 | 0.40% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 21 | 0.38% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 221` |
| 22 | 0.38% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 23 | 0.38% | `net.minecraft.world.entity.LivingEntity.handleRelativeFrictionAndCalculateMovement(Vec3, float) line: 3315` |
| 24 | 0.37% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 25 | 0.35% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 26 | 0.35% | `com.viaversion.viaversion.protocol.ProtocolPipelineImpl.transform(Direction, State, PacketWrapper) line: 110` |
| 27 | 0.31% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, ChannelPromise) line: 737` |
| 28 | 0.31% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 29 | 0.30% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |
| 30 | 0.29% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 155` |

GC pauses: 0, total 0 ms

