# JVM hotspots (JFR ExecutionSample)

Samples: 50552

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 35.41% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5010` |
| 2 | 3.14% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5082` |
| 3 | 1.28% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 1.23% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 5 | 0.95% | `net.minecraft.world.entity.Entity.checkInsideBlocks(Vec3, Vec3, InsideBlockEffectApplier$StepBasedCollector, LongSet, int) line: 1883` |
| 6 | 0.82% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4992` |
| 7 | 0.71% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 8 | 0.67% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 9 | 0.65% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5009` |
| 10 | 0.61% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 11 | 0.61% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5024` |
| 12 | 0.58% | `java.lang.invoke.VarHandleInts$FieldInstanceReadWrite.compareAndSet(VarHandle, Object, int, int) line: 178` |
| 13 | 0.50% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 14 | 0.49% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 15 | 0.47% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 16 | 0.45% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 17 | 0.44% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5008` |
| 18 | 0.44% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 19 | 0.44% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 20 | 0.42% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 21 | 0.41% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20663` |
| 22 | 0.41% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 23 | 0.39% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 24 | 0.38% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5000` |
| 25 | 0.37% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 26 | 0.35% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 27 | 0.35% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 28 | 0.32% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 29 | 0.31% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 30 | 0.31% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13172` |
| 31 | 0.31% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 32 | 0.31% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 33 | 0.30% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 34 | 0.29% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12825` |
| 35 | 0.29% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13250` |
| 36 | 0.29% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 37 | 0.28% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 38 | 0.28% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 39 | 0.27% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 13003` |
| 40 | 0.27% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 41 | 0.26% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5042` |
| 42 | 0.25% | `io.netty.buffer.AbstractByteBuf.writeBytes(ByteBuf, int) line: 1103` |
| 43 | 0.25% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep()` |
| 44 | 0.25% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 45 | 0.24% | `java.util.concurrent.locks.StampedLock.casState(long, long) line: 424` |
| 46 | 0.23% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4991` |
| 47 | 0.23% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 48 | 0.23% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 49 | 0.23% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 50 | 0.22% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 51 | 0.22% | `java.util.concurrent.locks.StampedLock.releaseWrite(long) line: 462` |
| 52 | 0.22% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 53 | 0.21% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 54 | 0.21% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 13812` |
| 55 | 0.21% | `io.netty.buffer.AbstractByteBuf.ensureAccessible() line: 1479` |
| 56 | 0.20% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 57 | 0.20% | `jdk.internal.misc.Unsafe.convEndian(boolean, long) line: 3835` |
| 58 | 0.19% | `dev.planeta9091.centities.CeHooks.flushAllEmpty(Map, Map, Map) line: 14373` |
| 59 | 0.19% | `java.util.Optional.ifPresent(Consumer) line: 178` |
| 60 | 0.19% | `dev.planeta9091.centities.CeHooks.aiShadowPeek(Object) line: 12852` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 42.24% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2880` |
| 2 | 1.28% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 3 | 0.96% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1854` |
| 4 | 0.88% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 5 | 0.85% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 6 | 0.77% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20673` |
| 7 | 0.76% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13265` |
| 8 | 0.67% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 9 | 0.64% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 10 | 0.63% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 11 | 0.62% | `java.util.ArrayList.grow(int) line: 238` |
| 12 | 0.58% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 13 | 0.58% | `io.netty.util.internal.RefCnt$VarHandleRefCnt.release0(RefCnt, int) line: 371` |
| 14 | 0.58% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 15 | 0.51% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 14414` |
| 16 | 0.48% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17726` |
| 17 | 0.42% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 18 | 0.41% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13171` |
| 19 | 0.39% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 13341` |
| 20 | 0.39% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 21 | 0.39% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 22 | 0.39% | `net.minecraft.world.entity.ai.control.MoveControl.tick() line: 97` |
| 23 | 0.38% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 24 | 0.37% | `com.viaversion.viaversion.protocol.ProtocolPipelineImpl.transform(Direction, State, PacketWrapper) line: 110` |
| 25 | 0.37% | `net.minecraft.world.entity.LivingEntity.handleRelativeFrictionAndCalculateMovement(Vec3, float) line: 3315` |
| 26 | 0.37% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 27 | 0.35% | `com.google.common.collect.Sets$3.isEmpty() line: 1060` |
| 28 | 0.35% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 29 | 0.32% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 30 | 0.32% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13250` |

GC pauses: 0, total 0 ms

