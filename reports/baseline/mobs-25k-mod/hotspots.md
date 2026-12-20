# JVM hotspots (JFR ExecutionSample)

Samples: 25503

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 2.69% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 2 | 1.50% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 0.97% | `java.lang.invoke.VarHandleInts$FieldInstanceReadWrite.compareAndSet(VarHandle, Object, int, int) line: 178` |
| 4 | 0.93% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 5 | 0.89% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 6 | 0.89% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 7 | 0.83% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 8 | 0.79% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 9 | 0.79% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 10 | 0.77% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 11 | 0.77% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23235` |
| 12 | 0.76% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 13 | 0.74% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 0.67% | `dev.planeta9091.centities.CeHooks.setTicksFrozen$(Entity, int) line: 25957` |
| 15 | 0.65% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 16 | 0.65% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 17 | 0.63% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 18 | 0.60% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 19 | 0.55% | `io.netty.buffer.AbstractByteBuf.writeBytes(ByteBuf, int) line: 1103` |
| 20 | 0.55% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 21 | 0.51% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 22 | 0.48% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 23 | 0.48% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 24 | 0.47% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 25 | 0.45% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22603` |
| 26 | 0.41% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 27 | 0.41% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 28 | 0.40% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 29 | 0.38% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 30 | 0.37% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 31 | 0.36% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 32 | 0.36% | `java.lang.String.hashCode() line: 2433` |
| 33 | 0.36% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14702` |
| 34 | 0.36% | `java.nio.DirectByteBuffer.put(int, byte) line: 373` |
| 35 | 0.35% | `it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.get(Object) line: 323` |
| 36 | 0.34% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5732` |
| 37 | 0.34% | `io.netty.buffer.AbstractByteBuf.ensureAccessible() line: 1479` |
| 38 | 0.33% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12917` |
| 39 | 0.32% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 14533` |
| 40 | 0.31% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 41 | 0.31% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 42 | 0.31% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 43 | 0.31% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 44 | 0.31% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 45 | 0.30% | `java.util.concurrent.locks.StampedLock.releaseWrite(long) line: 462` |
| 46 | 0.30% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14780` |
| 47 | 0.30% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22610` |
| 48 | 0.29% | `com.viaversion.viaversion.api.type.types.ShortType.read(ByteBuf) line: 50` |
| 49 | 0.29% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 50 | 0.29% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 51 | 0.28% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 600` |
| 52 | 0.27% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 14355` |
| 53 | 0.27% | `io.netty.util.ReferenceCountUtil.release(Object) line: 90` |
| 54 | 0.27% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 55 | 0.26% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 56 | 0.26% | `io.netty.channel.AbstractChannelHandlerContext.isNotValidPromise(ChannelPromise, boolean) line: 895` |
| 57 | 0.26% | `io.netty.util.concurrent.SingleThreadEventExecutor.pollTaskFrom(Queue) line: 289` |
| 58 | 0.25% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.writeProcessedValues(ByteBuf) line: 297` |
| 59 | 0.25% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 188` |
| 60 | 0.25% | `io.netty.buffer.UnpooledDirectByteBuf._setByte(int, int) line: 457` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 2.69% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 2 | 1.65% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 3 | 1.63% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23257` |
| 4 | 1.09% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24956` |
| 5 | 0.97% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 6 | 0.97% | `io.netty.util.internal.RefCnt$VarHandleRefCnt.release0(RefCnt, int) line: 371` |
| 7 | 0.96% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 8 | 0.92% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 9 | 0.90% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22457` |
| 10 | 0.87% | `com.viaversion.viaversion.protocol.ProtocolPipelineImpl.transform(Direction, State, PacketWrapper) line: 110` |
| 11 | 0.80% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 12 | 0.78% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 13 | 0.77% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 14 | 0.76% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 15 | 0.74% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 16 | 0.74% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 17 | 0.68% | `net.minecraft.world.entity.Entity.setTicksFrozen(int)` |
| 18 | 0.65% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14795` |
| 19 | 0.65% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 16311` |
| 20 | 0.64% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 21 | 0.63% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19731` |
| 22 | 0.62% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 23 | 0.56% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 24 | 0.56% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 221` |
| 25 | 0.56% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 155` |
| 26 | 0.55% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 27 | 0.53% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 492` |
| 28 | 0.53% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19719` |
| 29 | 0.52% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 30 | 0.51% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14780` |

GC pauses: 0, total 0 ms

