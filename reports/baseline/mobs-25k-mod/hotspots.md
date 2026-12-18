# JVM hotspots (JFR ExecutionSample)

Samples: 43597

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 32.23% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5036` |
| 2 | 5.40% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5108` |
| 3 | 1.56% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 1.52% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5035` |
| 5 | 1.29% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5018` |
| 6 | 0.92% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 7 | 0.82% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 8 | 0.79% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 9 | 0.66% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 10 | 0.65% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 11 | 0.55% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 12 | 0.53% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 13 | 0.53% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21673` |
| 14 | 0.50% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 15 | 0.50% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 16 | 0.47% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5050` |
| 17 | 0.46% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 18 | 0.44% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 19 | 0.44% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 20 | 0.41% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 21 | 0.40% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 22 | 0.39% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 23 | 0.35% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13383` |
| 24 | 0.34% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 25 | 0.34% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 26 | 0.32% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, boolean, ChannelPromise) line: 798` |
| 27 | 0.28% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 13036` |
| 28 | 0.28% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 9077` |
| 29 | 0.25% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 154` |
| 30 | 0.24% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 31 | 0.24% | `io.netty.buffer.AbstractByteBuf.writeBytes(ByteBuf, int, int) line: 1111` |
| 32 | 0.24% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 33 | 0.24% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 34 | 0.23% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 35 | 0.23% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 36 | 0.22% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 37 | 0.22% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 38 | 0.21% | `java.lang.Enum.ordinal() line: 128` |
| 39 | 0.21% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 40 | 0.20% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 13214` |
| 41 | 0.20% | `java.util.HashMap.getNode(Object) line: 586` |
| 42 | 0.20% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 43 | 0.20% | `io.netty.buffer.AbstractByteBuf.ensureAccessible() line: 1479` |
| 44 | 0.20% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 14023` |
| 45 | 0.19% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 46 | 0.19% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 47 | 0.19% | `java.util.EnumMap.get(Object) line: 248` |
| 48 | 0.18% | `dev.planeta9091.centities.CeHooks.flushAllEmpty(Map, Map, Map) line: 14583` |
| 49 | 0.18% | `java.util.ArrayDeque.size() line: 647` |
| 50 | 0.18% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep()` |
| 51 | 0.17% | `net.minecraft.world.item.ItemStack.getDamageValue() line: 584` |
| 52 | 0.17% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 53 | 0.17% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 54 | 0.17% | `dev.planeta9091.centities.CeHooks.flushAllEmpty(Map, Map, Map) line: 14584` |
| 55 | 0.17% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11877` |
| 56 | 0.17% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13461` |
| 57 | 0.17% | `net.minecraft.world.level.BlockGetter.forEachBlockIntersectedBetween(Vec3, Vec3, AABB, BlockGetter$BlockStepVisitor) line: 235` |
| 58 | 0.17% | `java.lang.invoke.VarHandleLongs$Array.getVolatile(VarHandle, Object, int) line: 769` |
| 59 | 0.17% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.writeProcessedValues(ByteBuf) line: 297` |
| 60 | 0.16% | `com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.get(int) line: 327` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 41.18% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2898` |
| 2 | 0.98% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 3 | 0.96% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 4 | 0.86% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 5 | 0.86% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21112` |
| 6 | 0.83% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 7 | 0.79% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 8 | 0.79% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 9 | 0.65% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18012` |
| 10 | 0.63% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 14625` |
| 11 | 0.60% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20988` |
| 12 | 0.58% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 13 | 0.58% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 14 | 0.57% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 15 | 0.53% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 16 | 0.51% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13476` |
| 17 | 0.50% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 18 | 0.48% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 19 | 0.46% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13461` |
| 20 | 0.44% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 21 | 0.44% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 22 | 0.44% | `io.netty.util.concurrent.MpscIntQueue$MpscAtomicIntegerArrayQueue.offer(int) line: 163` |
| 23 | 0.42% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 24 | 0.39% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, ChannelPromise) line: 737` |
| 25 | 0.39% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 26 | 0.39% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 221` |
| 27 | 0.36% | `net.minecraft.network.codec.StreamCodec$5.encode(ByteBuf, Object) line: 96` |
| 28 | 0.36% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13382` |
| 29 | 0.36% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 30 | 0.34% | `com.viaversion.viaversion.protocol.ProtocolPipelineImpl.transform(Direction, State, PacketWrapper) line: 110` |

GC pauses: 0, total 0 ms

