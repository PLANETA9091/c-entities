# JVM hotspots (JFR ExecutionSample)

Samples: 63426

## Top 60 by self-time (leaf frames)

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
| 16 | 0.43% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 17 | 0.41% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5049` |
| 18 | 0.40% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 19 | 0.39% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 20 | 0.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22007` |
| 21 | 0.34% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5091` |
| 22 | 0.34% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 23 | 0.34% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 24 | 0.34% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5040` |
| 25 | 0.33% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 26 | 0.32% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 27 | 0.28% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 28 | 0.25% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 29 | 0.24% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 30 | 0.23% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 324` |
| 31 | 0.23% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 32 | 0.23% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 33 | 0.23% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2916` |
| 34 | 0.22% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 35 | 0.22% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 36 | 0.22% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 37 | 0.21% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13697` |
| 38 | 0.21% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 39 | 0.20% | `java.util.concurrent.locks.StampedLock.releaseWrite(long) line: 462` |
| 40 | 0.20% | `java.util.HashMap.getNode(Object) line: 586` |
| 41 | 0.20% | `java.util.concurrent.locks.StampedLock.casState(long, long) line: 424` |
| 42 | 0.19% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13775` |
| 43 | 0.19% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 44 | 0.19% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 45 | 0.17% | `io.netty.buffer.AbstractByteBuf.writeBytes(ByteBuf, int) line: 1103` |
| 46 | 0.17% | `io.netty.buffer.AbstractByteBuf.ensureAccessible() line: 1479` |
| 47 | 0.17% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 48 | 0.17% | `io.netty.util.concurrent.SingleThreadEventExecutor.pollTaskFrom(Queue) line: 289` |
| 49 | 0.17% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, boolean, ChannelPromise) line: 798` |
| 50 | 0.16% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 13528` |
| 51 | 0.16% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 52 | 0.16% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 53 | 0.16% | `net.minecraft.world.level.Level.getEntitiesOfClass(Class, AABB, Predicate)` |
| 54 | 0.16% | `com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.get(int) line: 327` |
| 55 | 0.15% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 56 | 0.15% | `net.minecraft.world.level.chunk.LevelChunk.getListenerRegistry(int) line: 272` |
| 57 | 0.14% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 58 | 0.14% | `com.viaversion.viaversion.bukkit.handlers.BukkitEncodeHandler.encode(ChannelHandlerContext, Object, List) line: 38` |
| 59 | 0.14% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 60 | 0.14% | `java.util.ArrayDeque.size() line: 647` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 50.73% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2916` |
| 2 | 0.71% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 3 | 0.69% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 4 | 0.68% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 5 | 0.67% | `java.util.ArrayList.grow(int) line: 238` |
| 6 | 0.63% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21446` |
| 7 | 0.62% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 8 | 0.60% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 9 | 0.58% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 10 | 0.55% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 11 | 0.49% | `io.netty.util.internal.RefCnt$VarHandleRefCnt.release0(RefCnt, int) line: 371` |
| 12 | 0.48% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 13 | 0.46% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 14 | 0.44% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 14939` |
| 15 | 0.42% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 16 | 0.42% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18326` |
| 17 | 0.41% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13790` |
| 18 | 0.40% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21322` |
| 19 | 0.36% | `net.minecraft.world.entity.LivingEntity.handleRelativeFrictionAndCalculateMovement(Vec3, float) line: 3315` |
| 20 | 0.35% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 21 | 0.34% | `com.viaversion.viaversion.protocol.ProtocolPipelineImpl.transform(Direction, State, PacketWrapper) line: 110` |
| 22 | 0.34% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 23 | 0.32% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 155` |
| 24 | 0.31% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, ChannelPromise) line: 737` |
| 25 | 0.29% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 26 | 0.28% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 27 | 0.27% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 28 | 0.26% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 221` |
| 29 | 0.25% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18291` |
| 30 | 0.25% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |

GC pauses: 0, total 0 ms

