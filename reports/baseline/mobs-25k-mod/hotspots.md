# JVM hotspots (JFR ExecutionSample)

Samples: 72169

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 47.31% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5015` |
| 2 | 5.02% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5087` |
| 3 | 1.66% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5014` |
| 4 | 1.03% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4997` |
| 5 | 0.86% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 0.80% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5029` |
| 7 | 0.68% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 8 | 0.49% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 9 | 0.44% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 10 | 0.39% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 11 | 0.38% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 12 | 0.33% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 13 | 0.31% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20857` |
| 14 | 0.29% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 15 | 0.27% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 16 | 0.26% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 17 | 0.25% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 18 | 0.25% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 19 | 0.25% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 20 | 0.24% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 21 | 0.24% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5047` |
| 22 | 0.21% | `java.util.HashMap.getNode(Object) line: 586` |
| 23 | 0.21% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 24 | 0.20% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 25 | 0.19% | `io.netty.buffer.AbstractByteBuf.writeBytes(ByteBuf, int, int) line: 1111` |
| 26 | 0.19% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 27 | 0.19% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2885` |
| 28 | 0.19% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4996` |
| 29 | 0.18% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13190` |
| 30 | 0.18% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5005` |
| 31 | 0.18% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 32 | 0.18% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 33 | 0.18% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 34 | 0.17% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 35 | 0.17% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 36 | 0.17% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 37 | 0.16% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 38 | 0.16% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12843` |
| 39 | 0.16% | `io.netty.buffer.AbstractByteBuf.ensureAccessible() line: 1479` |
| 40 | 0.16% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11684` |
| 41 | 0.16% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 42 | 0.16% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 43 | 0.16% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 44 | 0.16% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 45 | 0.15% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 46 | 0.15% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 47 | 0.15% | `com.viaversion.viaversion.api.type.types.ShortType.read(ByteBuf) line: 50` |
| 48 | 0.15% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 49 | 0.15% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, boolean, ChannelPromise) line: 798` |
| 50 | 0.15% | `io.netty.util.concurrent.SingleThreadEventExecutor.pollTaskFrom(Queue) line: 289` |
| 51 | 0.14% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 52 | 0.14% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 53 | 0.14% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.writeProcessedValues(ByteBuf) line: 297` |
| 54 | 0.14% | `java.lang.invoke.VarHandleLongs$Array.getVolatile(VarHandle, Object, int) line: 769` |
| 55 | 0.13% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 56 | 0.13% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18530` |
| 57 | 0.13% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 58 | 0.13% | `java.lang.Enum.ordinal() line: 128` |
| 59 | 0.13% | `net.minecraft.util.profiling.jfr.JfrProfiler.networkStatFor(SocketAddress) line: 257` |
| 60 | 0.13% | `io.netty.channel.AbstractChannelHandlerContext.executor() line: 135` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 56.41% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2885` |
| 2 | 0.68% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 3 | 0.63% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 4 | 0.55% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20867` |
| 5 | 0.52% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 6 | 0.52% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 7 | 0.46% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 8 | 0.45% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 9 | 0.40% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 10 | 0.38% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 11 | 0.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20743` |
| 12 | 0.33% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 13 | 0.31% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17819` |
| 14 | 0.30% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 15 | 0.30% | `com.viaversion.viaversion.protocol.ProtocolPipelineImpl.transform(Direction, State, PacketWrapper) line: 110` |
| 16 | 0.30% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 17 | 0.29% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 14432` |
| 18 | 0.29% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 19 | 0.29% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 20 | 0.27% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 21 | 0.25% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 22 | 0.25% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 23 | 0.24% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 24 | 0.22% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, ChannelPromise) line: 737` |
| 25 | 0.22% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13283` |
| 26 | 0.22% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 27 | 0.21% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 28 | 0.21% | `net.minecraft.network.codec.StreamCodec$5.encode(ByteBuf, Object) line: 96` |
| 29 | 0.21% | `net.minecraft.world.entity.LivingEntity.handleRelativeFrictionAndCalculateMovement(Vec3, float) line: 3315` |
| 30 | 0.21% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13189` |

GC pauses: 0, total 0 ms

