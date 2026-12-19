# JVM hotspots (JFR ExecutionSample)

Samples: 71833

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 48.41% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5254` |
| 2 | 3.68% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5326` |
| 3 | 1.26% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5253` |
| 4 | 1.23% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5236` |
| 5 | 0.89% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 6 | 0.73% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5268` |
| 7 | 0.65% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 8 | 0.60% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 9 | 0.59% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5244` |
| 10 | 0.44% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5327` |
| 11 | 0.43% | `dev.planeta9091.centities.CeHooks.setTicksFrozen$(Entity, int) line: 24049` |
| 12 | 0.41% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 13 | 0.39% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 14 | 0.37% | `java.lang.invoke.VarHandleInts$FieldInstanceReadWrite.compareAndSet(VarHandle, Object, int, int) line: 178` |
| 15 | 0.35% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 16 | 0.33% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 17 | 0.32% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21828` |
| 18 | 0.30% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 19 | 0.30% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 20 | 0.28% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 21 | 0.26% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 22 | 0.26% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 23 | 0.22% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 24 | 0.22% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 25 | 0.21% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 26 | 0.20% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 3111` |
| 27 | 0.20% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 28 | 0.20% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 29 | 0.19% | `java.lang.AbstractStringBuilder.ensureCapacityNewCoder(byte[], byte, int, int, byte) line: 290` |
| 30 | 0.19% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 31 | 0.19% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 32 | 0.18% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 33 | 0.18% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 34 | 0.18% | `io.netty.buffer.AbstractByteBuf.writeBytes(ByteBuf, int) line: 1103` |
| 35 | 0.18% | `java.net.InetAddress.toString() line: 867` |
| 36 | 0.17% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 37 | 0.16% | `java.lang.Enum.ordinal() line: 128` |
| 38 | 0.16% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 39 | 0.15% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14180` |
| 40 | 0.15% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 41 | 0.15% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14258` |
| 42 | 0.15% | `java.nio.DirectByteBuffer.put(int, byte) line: 373` |
| 43 | 0.15% | `io.netty.buffer.AbstractByteBuf.ensureAccessible() line: 1479` |
| 44 | 0.15% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21659` |
| 45 | 0.14% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 46 | 0.14% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 47 | 0.14% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 48 | 0.14% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 49 | 0.14% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, ChannelPromise) line: 737` |
| 50 | 0.14% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 51 | 0.14% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 52 | 0.14% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5235` |
| 53 | 0.13% | `com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.get(int) line: 327` |
| 54 | 0.13% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 55 | 0.13% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5286` |
| 56 | 0.13% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 328` |
| 57 | 0.13% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 14011` |
| 58 | 0.13% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 13833` |
| 59 | 0.12% | `java.lang.Byte.toUnsignedInt(byte) line: 554` |
| 60 | 0.12% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 56.72% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 3111` |
| 2 | 0.77% | `java.util.ArrayList.grow(int) line: 238` |
| 3 | 0.65% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 0.63% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 5 | 0.57% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21838` |
| 6 | 0.49% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 7 | 0.45% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 8 | 0.44% | `net.minecraft.world.entity.Entity.setTicksFrozen(int)` |
| 9 | 0.42% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23048` |
| 10 | 0.37% | `io.netty.util.internal.RefCnt$VarHandleRefCnt.release0(RefCnt, int) line: 371` |
| 11 | 0.36% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 12 | 0.35% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 13 | 0.35% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14273` |
| 14 | 0.35% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 15 | 0.33% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 16 | 0.30% | `net.minecraft.world.entity.LivingEntity.handleRelativeFrictionAndCalculateMovement(Vec3, float) line: 3315` |
| 17 | 0.30% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 18 | 0.29% | `com.viaversion.viaversion.protocol.ProtocolPipelineImpl.transform(Direction, State, PacketWrapper) line: 110` |
| 19 | 0.28% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 15422` |
| 20 | 0.27% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 21 | 0.26% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 22 | 0.26% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 21568` |
| 23 | 0.25% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, ChannelPromise) line: 737` |
| 24 | 0.24% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 25 | 0.23% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 26 | 0.23% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 27 | 0.22% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 28 | 0.21% | `net.minecraft.world.level.Level.getEntitiesOfClass(Class, AABB, Predicate)` |
| 29 | 0.21% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 155` |
| 30 | 0.20% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |

GC pauses: 0, total 0 ms

