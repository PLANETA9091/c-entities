# JVM hotspots (JFR ExecutionSample)

Samples: 26706

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 2.33% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 1.78% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 3 | 1.57% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 1.10% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 5 | 1.08% | `java.lang.invoke.VarHandleInts$FieldInstanceReadWrite.compareAndSet(VarHandle, Object, int, int) line: 178` |
| 6 | 0.94% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 7 | 0.94% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 8 | 0.82% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 9 | 0.80% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 10 | 0.80% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 11 | 0.78% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 12 | 0.77% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 13 | 0.75% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 14 | 0.73% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23500` |
| 15 | 0.72% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 16 | 0.72% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 17 | 0.72% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22592` |
| 18 | 0.67% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 19 | 0.61% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 20 | 0.58% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 21 | 0.58% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 22 | 0.57% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 23 | 0.55% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14701` |
| 24 | 0.55% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23182` |
| 25 | 0.51% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 26 | 0.50% | `java.util.concurrent.locks.StampedLock.casState(long, long) line: 424` |
| 27 | 0.49% | `io.netty.buffer.AbstractByteBuf.writeBytes(ByteBuf, int) line: 1103` |
| 28 | 0.47% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 29 | 0.46% | `java.util.concurrent.locks.StampedLock.releaseWrite(long) line: 462` |
| 30 | 0.46% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 31 | 0.45% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5731` |
| 32 | 0.43% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 33 | 0.42% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 34 | 0.41% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 35 | 0.40% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 36 | 0.40% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 37 | 0.40% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 38 | 0.39% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 14354` |
| 39 | 0.39% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 40 | 0.39% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 41 | 0.38% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14779` |
| 42 | 0.37% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 14532` |
| 43 | 0.37% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 44 | 0.35% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 45 | 0.35% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 46 | 0.34% | `java.util.HashMap.getNode(Object) line: 586` |
| 47 | 0.34% | `java.util.ArrayDeque.size() line: 647` |
| 48 | 0.34% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 49 | 0.34% | `dev.planeta9091.centities.CeHooks.flushAllEmpty(Map, Map, Map) line: 16269` |
| 50 | 0.34% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 51 | 0.33% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 15341` |
| 52 | 0.33% | `it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.get(Object) line: 323` |
| 53 | 0.32% | `java.util.concurrent.atomic.AtomicReferenceArray.lazySet(int, Object) line: 126` |
| 54 | 0.31% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, ChannelPromise) line: 737` |
| 55 | 0.31% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, boolean, ChannelPromise) line: 798` |
| 56 | 0.31% | `java.lang.AbstractStringBuilder.ensureCapacityNewCoder(byte[], byte, int, int, byte) line: 290` |
| 57 | 0.30% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.writeProcessedValues(ByteBuf) line: 297` |
| 58 | 0.30% | `com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.get(int) line: 327` |
| 59 | 0.29% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 60 | 0.29% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 1.79% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 2 | 1.57% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 3 | 1.51% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 4 | 1.28% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14794` |
| 5 | 1.19% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23198` |
| 6 | 1.17% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 7 | 1.16% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 8 | 1.10% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22456` |
| 9 | 1.08% | `io.netty.util.internal.RefCnt$VarHandleRefCnt.release0(RefCnt, int) line: 371` |
| 10 | 0.95% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 16310` |
| 11 | 0.94% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22698` |
| 12 | 0.87% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 13 | 0.85% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 14 | 0.84% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 15 | 0.82% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 16 | 0.79% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24670` |
| 17 | 0.79% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 18 | 0.79% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 19 | 0.68% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 20 | 0.67% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 21 | 0.67% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 22 | 0.66% | `com.viaversion.viaversion.protocol.ProtocolPipelineImpl.transform(Direction, State, PacketWrapper) line: 110` |
| 23 | 0.64% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 24 | 0.63% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14779` |
| 25 | 0.63% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 26 | 0.62% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, ChannelPromise) line: 737` |
| 27 | 0.61% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19730` |
| 28 | 0.61% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 3505` |
| 29 | 0.55% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23499` |
| 30 | 0.55% | `net.minecraft.world.entity.LivingEntity.handleRelativeFrictionAndCalculateMovement(Vec3, float) line: 3315` |

GC pauses: 0, total 0 ms

