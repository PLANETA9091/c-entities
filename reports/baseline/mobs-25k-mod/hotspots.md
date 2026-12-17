# JVM hotspots (JFR ExecutionSample)

Samples: 44320

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 33.76% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5015` |
| 2 | 4.96% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5087` |
| 3 | 1.51% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 1.40% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5014` |
| 5 | 1.23% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4997` |
| 6 | 1.00% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 0.78% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 8 | 0.72% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 9 | 0.69% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 10 | 0.65% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 11 | 0.61% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 12 | 0.54% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 13 | 0.53% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 14 | 0.51% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 15 | 0.50% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5029` |
| 16 | 0.50% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 17 | 0.50% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20904` |
| 18 | 0.48% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 19 | 0.39% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 20 | 0.37% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 21 | 0.36% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 22 | 0.36% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 23 | 0.35% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 24 | 0.33% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 25 | 0.30% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 26 | 0.30% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13204` |
| 27 | 0.29% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 28 | 0.29% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 29 | 0.27% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 30 | 0.25% | `java.lang.ThreadLocal.set(Object) line: 229` |
| 31 | 0.25% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, boolean, ChannelPromise) line: 798` |
| 32 | 0.24% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12857` |
| 33 | 0.23% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 34 | 0.23% | `java.util.HashMap.getNode(Object) line: 586` |
| 35 | 0.23% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 36 | 0.22% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 37 | 0.22% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11698` |
| 38 | 0.21% | `com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.get(int) line: 327` |
| 39 | 0.21% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 13035` |
| 40 | 0.20% | `io.netty.buffer.AbstractByteBuf.ensureAccessible() line: 1479` |
| 41 | 0.20% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 42 | 0.20% | `java.util.EnumMap.get(Object) line: 248` |
| 43 | 0.19% | `java.lang.Enum.ordinal() line: 128` |
| 44 | 0.19% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2885` |
| 45 | 0.19% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 46 | 0.19% | `java.nio.DirectByteBuffer.put(int, byte) line: 373` |
| 47 | 0.18% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 48 | 0.18% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 49 | 0.18% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 50 | 0.17% | `net.minecraft.world.level.pathfinder.Path.isDone() line: 63` |
| 51 | 0.16% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 230` |
| 52 | 0.16% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18544` |
| 53 | 0.16% | `net.minecraft.world.level.chunk.LevelChunk.getListenerRegistry(int) line: 272` |
| 54 | 0.16% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 55 | 0.16% | `java.lang.AbstractStringBuilder.ensureCapacityNewCoder(byte[], byte, int, int, byte) line: 290` |
| 56 | 0.16% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 57 | 0.16% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 58 | 0.16% | `java.util.ArrayDeque.size() line: 647` |
| 59 | 0.16% | `com.viaversion.viaversion.api.type.types.ShortType.read(ByteBuf) line: 50` |
| 60 | 0.15% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 42.11% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2885` |
| 2 | 1.00% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 3 | 0.87% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 4 | 0.81% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 5 | 0.73% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 6 | 0.72% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 7 | 0.72% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20914` |
| 8 | 0.71% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 9 | 0.68% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 10 | 0.65% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20790` |
| 11 | 0.60% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17833` |
| 12 | 0.54% | `io.netty.util.concurrent.MpscIntQueue$MpscAtomicIntegerArrayQueue.offer(int) line: 163` |
| 13 | 0.53% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 14 | 0.50% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 14446` |
| 15 | 0.48% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 16 | 0.46% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 221` |
| 17 | 0.46% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 18 | 0.40% | `com.viaversion.viaversion.protocol.ProtocolPipelineImpl.transform(Direction, State, PacketWrapper) line: 110` |
| 19 | 0.40% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 20 | 0.40% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 21 | 0.40% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 22 | 0.37% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 23 | 0.37% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13282` |
| 24 | 0.36% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13297` |
| 25 | 0.36% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 155` |
| 26 | 0.36% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 27 | 0.35% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 28 | 0.34% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, ChannelPromise) line: 737` |
| 29 | 0.32% | `io.netty.buffer.AdaptivePoolingAllocator.allocate(int, int, Thread, AdaptivePoolingAllocator$AdaptiveByteBuf) line: 254` |
| 30 | 0.32% | `net.minecraft.world.entity.Entity.push(double, double, double, Entity) line: 2515` |

GC pauses: 0, total 0 ms

