# JVM hotspots (JFR ExecutionSample)

Samples: 22535

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 2.07% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 1.93% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 3 | 1.55% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 1.22% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5732` |
| 5 | 1.11% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 6 | 1.10% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 7 | 1.05% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 8 | 0.99% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 9 | 0.97% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 10 | 0.92% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14780` |
| 11 | 0.92% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 12 | 0.90% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 13 | 0.88% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 14 | 0.87% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 15 | 0.86% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 16 | 0.85% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 17 | 0.80% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 18 | 0.79% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 19 | 0.71% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 20 | 0.71% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 328` |
| 21 | 0.71% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14702` |
| 22 | 0.67% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 23 | 0.66% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 24 | 0.59% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 25 | 0.55% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 14533` |
| 26 | 0.52% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 27 | 0.50% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 28 | 0.49% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 29 | 0.47% | `io.netty.util.concurrent.SingleThreadEventExecutor.pollTaskFrom(Queue) line: 289` |
| 30 | 0.47% | `java.lang.invoke.VarHandleInts$FieldInstanceReadWrite.compareAndSet(VarHandle, Object, int, int) line: 178` |
| 31 | 0.46% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 32 | 0.46% | `java.util.concurrent.locks.StampedLock.releaseWrite(long) line: 462` |
| 33 | 0.45% | `dev.planeta9091.centities.CeHooks.flushAllEmpty(Map, Map, Map) line: 16270` |
| 34 | 0.44% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23235` |
| 35 | 0.43% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 15342` |
| 36 | 0.43% | `java.util.ArrayDeque.size() line: 647` |
| 37 | 0.43% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 38 | 0.42% | `dev.planeta9091.centities.CeHooks.flushAllEmpty(Map, Map, Map) line: 16269` |
| 39 | 0.42% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 14355` |
| 40 | 0.39% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 324` |
| 41 | 0.38% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 42 | 0.38% | `io.netty.buffer.AbstractByteBuf.writeBytes(ByteBuf, int, int) line: 1111` |
| 43 | 0.38% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22603` |
| 44 | 0.37% | `java.util.concurrent.locks.StampedLock.casState(long, long) line: 424` |
| 45 | 0.36% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$hasPlayers() line: 1347` |
| 46 | 0.34% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks(List) line: 1477` |
| 47 | 0.34% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 48 | 0.34% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 49 | 0.33% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 50 | 0.32% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12917` |
| 51 | 0.32% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 52 | 0.32% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 53 | 0.32% | `java.util.EnumMap$EnumMapIterator.hasNext() line: 523` |
| 54 | 0.31% | `net.minecraft.world.level.pathfinder.Path.isDone() line: 63` |
| 55 | 0.31% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 56 | 0.31% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep()` |
| 57 | 0.31% | `net.minecraft.world.item.ItemStack.getDamageValue() line: 584` |
| 58 | 0.28% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 59 | 0.28% | `it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.get(Object) line: 323` |
| 60 | 0.28% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 2.02% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 2 | 1.96% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 3 | 1.78% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14795` |
| 4 | 1.77% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 3506` |
| 5 | 1.66% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23257` |
| 6 | 1.57% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 7 | 1.56% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 8 | 1.55% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 9 | 1.37% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 16311` |
| 10 | 1.16% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 11 | 1.12% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 12 | 1.10% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 13 | 1.08% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14780` |
| 14 | 1.08% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 15 | 0.98% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 16 | 0.90% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 17 | 0.87% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 14871` |
| 18 | 0.78% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19731` |
| 19 | 0.71% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 221` |
| 20 | 0.67% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 21 | 0.66% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 22 | 0.62% | `net.minecraft.world.entity.LivingEntity.handleRelativeFrictionAndCalculateMovement(Vec3, float) line: 3315` |
| 23 | 0.61% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24964` |
| 24 | 0.59% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 25 | 0.59% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 155` |
| 26 | 0.59% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 27 | 0.59% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14701` |
| 28 | 0.57% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |
| 29 | 0.57% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 30 | 0.56% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |

GC pauses: 0, total 0 ms

