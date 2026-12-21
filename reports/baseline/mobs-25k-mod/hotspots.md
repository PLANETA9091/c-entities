# JVM hotspots (JFR ExecutionSample)

Samples: 30664

## Top 60 by self-time (leaf frames)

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
| 16 | 0.56% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 17 | 0.53% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5799` |
| 18 | 0.53% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 19 | 0.53% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13001` |
| 20 | 0.48% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 21 | 0.45% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 22 | 0.44% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 23 | 0.43% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 24 | 0.42% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 25 | 0.42% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14786` |
| 26 | 0.39% | `com.viaversion.viaversion.api.type.types.ShortType.read(ByteBuf) line: 50` |
| 27 | 0.39% | `io.netty.util.concurrent.SingleThreadEventExecutor.pollTaskFrom(Queue) line: 289` |
| 28 | 0.39% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20551` |
| 29 | 0.38% | `io.netty.buffer.AbstractByteBuf.ensureAccessible() line: 1479` |
| 30 | 0.38% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 31 | 0.37% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 32 | 0.36% | `java.lang.ThreadLocal.set(Object) line: 229` |
| 33 | 0.35% | `io.netty.buffer.AbstractByteBuf.writeBytes(ByteBuf, int) line: 1103` |
| 34 | 0.34% | `jdk.internal.foreign.MemorySessionImpl.checkValidStateRaw() line: 200` |
| 35 | 0.32% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 36 | 0.32% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, boolean, ChannelPromise) line: 798` |
| 37 | 0.32% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 38 | 0.31% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 39 | 0.31% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 40 | 0.31% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 41 | 0.31% | `com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.get(int) line: 327` |
| 42 | 0.30% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getInstance(Holder) line: 46` |
| 43 | 0.30% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 44 | 0.30% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.writeProcessedValues(ByteBuf) line: 297` |
| 45 | 0.30% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 46 | 0.30% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 47 | 0.30% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14109` |
| 48 | 0.30% | `java.lang.invoke.VarHandleLongs$Array.getVolatile(VarHandle, Object, int) line: 769` |
| 49 | 0.29% | `java.lang.ThreadLocal$ThreadLocalMap.getEntry(ThreadLocal) line: 486` |
| 50 | 0.29% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 14439` |
| 51 | 0.28% | `java.lang.Enum.ordinal() line: 128` |
| 52 | 0.28% | `java.util.EnumMap.get(Object) line: 248` |
| 53 | 0.28% | `io.netty.channel.AbstractChannelHandlerContext.executor() line: 135` |
| 54 | 0.27% | `java.lang.String.hashCode() line: 2433` |
| 55 | 0.27% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 56 | 0.26% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 57 | 0.26% | `it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.get(Object) line: 323` |
| 58 | 0.26% | `java.lang.ThreadLocal.get() line: 171` |
| 59 | 0.26% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 60 | 0.24% | `java.util.HashMap.getNode(Object) line: 586` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 2.60% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 2 | 1.26% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 3 | 1.26% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23383` |
| 4 | 1.21% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22591` |
| 5 | 1.10% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10394` |
| 6 | 1.04% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 7 | 1.02% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 8 | 0.99% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 9 | 0.94% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 10 | 0.79% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 11 | 0.74% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 12 | 0.74% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 13 | 0.73% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 3516` |
| 14 | 0.73% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12951` |
| 15 | 0.71% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 16 | 0.67% | `com.viaversion.viaversion.protocol.ProtocolPipelineImpl.transform(Direction, State, PacketWrapper) line: 110` |
| 17 | 0.67% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 16395` |
| 18 | 0.67% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 19 | 0.64% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23922` |
| 20 | 0.61% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 21 | 0.60% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 22 | 0.60% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 23 | 0.58% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 24 | 0.58% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 155` |
| 25 | 0.57% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14864` |
| 26 | 0.57% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, ChannelPromise) line: 737` |
| 27 | 0.56% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23852` |
| 28 | 0.55% | `net.minecraft.world.entity.LivingEntity.handleRelativeFrictionAndCalculateMovement(Vec3, float) line: 3315` |
| 29 | 0.55% | `io.netty.buffer.AdaptivePoolingAllocator.allocate(int, int, Thread, AdaptivePoolingAllocator$AdaptiveByteBuf) line: 254` |
| 30 | 0.54% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |

GC pauses: 0, total 0 ms

