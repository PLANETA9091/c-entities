# JVM hotspots (JFR ExecutionSample)

Samples: 29922

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 2.08% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 1.67% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 1.14% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 4 | 1.07% | `dev.planeta9091.centities.CeHooks.setTicksFrozen$(Entity, int) line: 25374` |
| 5 | 0.93% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23099` |
| 6 | 0.88% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 7 | 0.86% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 8 | 0.83% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 9 | 0.73% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 10 | 0.72% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 11 | 0.71% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 12 | 0.68% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 13 | 0.68% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 14 | 0.65% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 15 | 0.64% | `io.netty.buffer.AbstractByteBuf.writeBytes(ByteBuf, int, int) line: 1111` |
| 16 | 0.60% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 17 | 0.58% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 18 | 0.56% | `java.util.EnumMap.get(Object) line: 248` |
| 19 | 0.55% | `it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.<init>(Map, float) line: 124` |
| 20 | 0.52% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 21 | 0.45% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 22 | 0.45% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 23 | 0.44% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 24 | 0.43% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 25 | 0.43% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 26 | 0.42% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14681` |
| 27 | 0.41% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 14334` |
| 28 | 0.38% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 29 | 0.38% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12896` |
| 30 | 0.38% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 31 | 0.38% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 32 | 0.38% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 33 | 0.36% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 34 | 0.36% | `java.lang.invoke.VarHandleReferences$Array.setRelease(VarHandle, Object, int, Object) line: 645` |
| 35 | 0.35% | `io.netty.buffer.AbstractByteBuf.ensureAccessible() line: 1479` |
| 36 | 0.35% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 37 | 0.34% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 38 | 0.34% | `java.lang.invoke.VarHandleLongs$Array.getVolatile(VarHandle, Object, int) line: 769` |
| 39 | 0.34% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.writeProcessedValues(ByteBuf) line: 297` |
| 40 | 0.33% | `io.netty.util.concurrent.SingleThreadEventExecutor.pollTaskFrom(Queue) line: 289` |
| 41 | 0.33% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 42 | 0.33% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 43 | 0.32% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 44 | 0.32% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, boolean, ChannelPromise) line: 798` |
| 45 | 0.32% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 9941` |
| 46 | 0.32% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 47 | 0.31% | `java.lang.ThreadLocal.set(Object) line: 229` |
| 48 | 0.31% | `jdk.internal.foreign.MemorySessionImpl.checkValidStateRaw() line: 200` |
| 49 | 0.31% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20434` |
| 50 | 0.30% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 51 | 0.30% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 52 | 0.30% | `com.viaversion.viaversion.api.type.types.ShortType.read(ByteBuf) line: 50` |
| 53 | 0.30% | `java.lang.Enum.ordinal() line: 128` |
| 54 | 0.30% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 55 | 0.29% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 14512` |
| 56 | 0.27% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 57 | 0.27% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 58 | 0.26% | `it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.get(Object) line: 323` |
| 59 | 0.25% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 60 | 0.25% | `java.util.HashMap.getNode(Object) line: 586` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 1.67% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 2 | 1.42% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 3 | 1.35% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23109` |
| 4 | 1.19% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24373` |
| 5 | 1.19% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 6 | 1.08% | `net.minecraft.world.entity.Entity.setTicksFrozen(int)` |
| 7 | 1.05% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 8 | 0.92% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 9 | 0.91% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 10 | 0.89% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 11 | 0.89% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 12 | 0.75% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 13 | 0.75% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 14 | 0.73% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 15 | 0.71% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 16 | 0.71% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 17 | 0.70% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14774` |
| 18 | 0.69% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 19 | 0.68% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19686` |
| 20 | 0.67% | `com.viaversion.viaversion.protocol.ProtocolPipelineImpl.transform(Direction, State, PacketWrapper) line: 110` |
| 21 | 0.67% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 22 | 0.61% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14759` |
| 23 | 0.61% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14680` |
| 24 | 0.60% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 16278` |
| 25 | 0.59% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, ChannelPromise) line: 737` |
| 26 | 0.55% | `it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.<init>(Map) line: 134` |
| 27 | 0.55% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 28 | 0.52% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 29 | 0.52% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, boolean, ChannelPromise) line: 800` |
| 30 | 0.51% | `net.minecraft.world.entity.LivingEntity.handleRelativeFrictionAndCalculateMovement(Vec3, float) line: 3315` |

GC pauses: 0, total 0 ms

