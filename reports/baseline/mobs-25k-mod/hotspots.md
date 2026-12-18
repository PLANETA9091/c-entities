# JVM hotspots (JFR ExecutionSample)

Samples: 61291

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 40.28% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5052` |
| 2 | 3.86% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5124` |
| 3 | 1.10% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 1.07% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5034` |
| 5 | 0.81% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5051` |
| 6 | 0.81% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 7 | 0.79% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 8 | 0.71% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5066` |
| 9 | 0.69% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 0.62% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5050` |
| 11 | 0.57% | `java.lang.invoke.VarHandleInts$FieldInstanceReadWrite.compareAndSet(VarHandle, Object, int, int) line: 178` |
| 12 | 0.50% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 13 | 0.47% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 14 | 0.46% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5084` |
| 15 | 0.46% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 16 | 0.44% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 17 | 0.43% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5042` |
| 18 | 0.43% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21782` |
| 19 | 0.43% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 20 | 0.40% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 21 | 0.39% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 22 | 0.39% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 23 | 0.35% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5033` |
| 24 | 0.34% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 25 | 0.32% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 26 | 0.30% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 27 | 0.29% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 28 | 0.29% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 29 | 0.27% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 30 | 0.26% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 31 | 0.26% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 32 | 0.25% | `net.minecraft.world.entity.ai.control.MoveControl.tick() line: 97` |
| 33 | 0.24% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13472` |
| 34 | 0.24% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 35 | 0.24% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13550` |
| 36 | 0.24% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 37 | 0.24% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 38 | 0.23% | `java.util.concurrent.locks.StampedLock.casState(long, long) line: 424` |
| 39 | 0.23% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 40 | 0.23% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 41 | 0.23% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 13303` |
| 42 | 0.23% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 43 | 0.22% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 44 | 0.20% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 13125` |
| 45 | 0.20% | `java.util.concurrent.locks.StampedLock.releaseWrite(long) line: 462` |
| 46 | 0.20% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 47 | 0.19% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4903` |
| 48 | 0.18% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 49 | 0.18% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 50 | 0.18% | `java.util.Optional.ifPresent(Consumer) line: 178` |
| 51 | 0.18% | `io.netty.buffer.AbstractByteBuf.writeBytes(ByteBuf, int) line: 1103` |
| 52 | 0.18% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 53 | 0.18% | `jdk.internal.misc.Unsafe.getLongUnaligned(Object, long, boolean) line: 3571` |
| 54 | 0.17% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 55 | 0.17% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 56 | 0.16% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 57 | 0.16% | `com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.get(int) line: 327` |
| 58 | 0.16% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 14112` |
| 59 | 0.16% | `java.util.ArrayDeque.size() line: 647` |
| 60 | 0.15% | `io.netty.buffer.AbstractByteBuf.ensureAccessible() line: 1479` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 48.92% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2909` |
| 2 | 0.84% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 3 | 0.79% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 4 | 0.73% | `java.util.ArrayList.grow(int) line: 238` |
| 5 | 0.71% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 6 | 0.69% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21221` |
| 7 | 0.69% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 8 | 0.59% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13565` |
| 9 | 0.57% | `io.netty.util.internal.RefCnt$VarHandleRefCnt.release0(RefCnt, int) line: 371` |
| 10 | 0.52% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 11 | 0.48% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 12 | 0.45% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 13 | 0.42% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 14714` |
| 14 | 0.42% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18101` |
| 15 | 0.41% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 16 | 0.37% | `net.minecraft.world.entity.LivingEntity.handleRelativeFrictionAndCalculateMovement(Vec3, float) line: 3315` |
| 17 | 0.36% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 18 | 0.34% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 19 | 0.34% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 20 | 0.33% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21097` |
| 21 | 0.33% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 22 | 0.32% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 23 | 0.32% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 24 | 0.31% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 13641` |
| 25 | 0.30% | `net.minecraft.world.entity.Mob.serverAiStep() line: 858` |
| 26 | 0.29% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 27 | 0.29% | `com.viaversion.viaversion.protocol.ProtocolPipelineImpl.transform(Direction, State, PacketWrapper) line: 110` |
| 28 | 0.29% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13471` |
| 29 | 0.28% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 30 | 0.28% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |

GC pauses: 0, total 0 ms

