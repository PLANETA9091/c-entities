# JVM hotspots (JFR ExecutionSample)

Samples: 23517

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 2.39% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 2.12% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 1.41% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 4 | 1.41% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 5 | 1.20% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23111` |
| 6 | 0.96% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 7 | 0.95% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 8 | 0.88% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 9 | 0.85% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 10 | 0.84% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 11 | 0.83% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 12 | 0.76% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 13 | 0.75% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 14 | 0.71% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 15 | 0.69% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 16 | 0.68% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 17 | 0.67% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5711` |
| 18 | 0.66% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 19 | 0.65% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 20 | 0.60% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 21 | 0.53% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 22 | 0.51% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14681` |
| 23 | 0.51% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 24 | 0.51% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 25 | 0.49% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15709` |
| 26 | 0.49% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 27 | 0.46% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, boolean, ChannelPromise) line: 798` |
| 28 | 0.43% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getInstance(Holder) line: 46` |
| 29 | 0.43% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 14334` |
| 30 | 0.43% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 31 | 0.41% | `java.util.HashMap.getNode(Object) line: 586` |
| 32 | 0.40% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12896` |
| 33 | 0.40% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 34 | 0.39% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 35 | 0.39% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 36 | 0.38% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20446` |
| 37 | 0.37% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 38 | 0.37% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 39 | 0.37% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep()` |
| 40 | 0.37% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 41 | 0.37% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 15321` |
| 42 | 0.36% | `io.netty.buffer.AbstractByteBuf.ensureAccessible() line: 1479` |
| 43 | 0.35% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 44 | 0.35% | `it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.get(Object) line: 323` |
| 45 | 0.34% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 14512` |
| 46 | 0.34% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 47 | 0.33% | `java.lang.invoke.VarHandleLongs$Array.getVolatile(VarHandle, Object, int) line: 769` |
| 48 | 0.33% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22563` |
| 49 | 0.31% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.writeProcessedValues(ByteBuf) line: 297` |
| 50 | 0.31% | `jdk.internal.foreign.MemorySessionImpl.checkValidStateRaw() line: 200` |
| 51 | 0.30% | `java.util.ArrayDeque.size() line: 647` |
| 52 | 0.29% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 53 | 0.28% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 54 | 0.28% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 55 | 0.28% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 56 | 0.27% | `java.lang.Enum.ordinal() line: 128` |
| 57 | 0.27% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 58 | 0.27% | `java.util.concurrent.atomic.AtomicLongArray.get(int) line: 96` |
| 59 | 0.26% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 188` |
| 60 | 0.26% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 2.12% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 2 | 1.66% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23121` |
| 3 | 1.50% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 4 | 1.44% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 5 | 1.43% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 6 | 1.42% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24385` |
| 7 | 1.04% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 8 | 1.03% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 9 | 1.00% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 16290` |
| 10 | 0.99% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 11 | 0.96% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19698` |
| 12 | 0.92% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 3485` |
| 13 | 0.86% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19710` |
| 14 | 0.86% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 15 | 0.82% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 16 | 0.81% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 17 | 0.79% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 221` |
| 18 | 0.79% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14774` |
| 19 | 0.71% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 20 | 0.69% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 21 | 0.69% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14759` |
| 22 | 0.66% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 23 | 0.66% | `com.viaversion.viaversion.protocol.ProtocolPipelineImpl.transform(Direction, State, PacketWrapper) line: 110` |
| 24 | 0.65% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 155` |
| 25 | 0.65% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 26 | 0.60% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 27 | 0.59% | `io.netty.buffer.AdaptivePoolingAllocator.allocate(int, int, Thread, AdaptivePoolingAllocator$AdaptiveByteBuf) line: 254` |
| 28 | 0.59% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, ChannelPromise) line: 737` |
| 29 | 0.57% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 30 | 0.56% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |

GC pauses: 0, total 0 ms

