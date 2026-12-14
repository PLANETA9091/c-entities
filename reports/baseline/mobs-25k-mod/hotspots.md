# JVM hotspots (JFR ExecutionSample)

Samples: 48172

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 32.73% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4991` |
| 2 | 2.25% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5063` |
| 3 | 1.50% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 1.16% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 5 | 0.97% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 6 | 0.94% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4990` |
| 7 | 0.88% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 8 | 0.79% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 9 | 0.74% | `java.lang.invoke.VarHandleInts$FieldInstanceReadWrite.compareAndSet(VarHandle, Object, int, int) line: 178` |
| 10 | 0.70% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5005` |
| 11 | 0.68% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 12 | 0.64% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4981` |
| 13 | 0.62% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 14 | 0.62% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 15 | 0.61% | `java.util.stream.MatchOps$MatchOp.evaluateSequential(PipelineHelper, Spliterator) line: 230` |
| 16 | 0.59% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 17 | 0.59% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4973` |
| 18 | 0.56% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 19 | 0.56% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20114` |
| 20 | 0.53% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 21 | 0.49% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 22 | 0.48% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 23 | 0.48% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13153` |
| 24 | 0.47% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 25 | 0.47% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 26 | 0.46% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13231` |
| 27 | 0.45% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12984` |
| 28 | 0.45% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 29 | 0.45% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 30 | 0.44% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 31 | 0.41% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 32 | 0.38% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 33 | 0.37% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 34 | 0.37% | `java.util.EnumMap.get(Object) line: 248` |
| 35 | 0.36% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 36 | 0.36% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 328` |
| 37 | 0.36% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 38 | 0.35% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 39 | 0.34% | `net.minecraft.world.entity.Mob.serverAiStep() line: 860` |
| 40 | 0.34% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 41 | 0.33% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12806` |
| 42 | 0.32% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 43 | 0.32% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 13793` |
| 44 | 0.30% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 45 | 0.30% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 46 | 0.29% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 47 | 0.28% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 324` |
| 48 | 0.28% | `dev.planeta9091.centities.CeHooks.aiShadowPeek(Object) line: 12833` |
| 49 | 0.27% | `java.util.ArrayDeque.size() line: 647` |
| 50 | 0.26% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 51 | 0.26% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 52 | 0.25% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11647` |
| 53 | 0.25% | `io.netty.util.concurrent.SingleThreadEventExecutor.pollTaskFrom(Queue) line: 289` |
| 54 | 0.25% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5023` |
| 55 | 0.23% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4972` |
| 56 | 0.22% | `java.util.Collections.unmodifiableSet(Set) line: 1239` |
| 57 | 0.22% | `io.netty.buffer.AbstractByteBuf.writeBytes(ByteBuf, int) line: 1103` |
| 58 | 0.21% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 59 | 0.20% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 60 | 0.20% | `net.minecraft.world.level.pathfinder.Path.getNextNodePos() line: 113` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 38.43% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2861` |
| 2 | 1.19% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 3 | 1.08% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 4 | 1.06% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.applyAndClear(Entity) line: 54` |
| 5 | 1.03% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 6 | 1.02% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 7 | 0.99% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 8 | 0.95% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13246` |
| 9 | 0.95% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 10 | 0.93% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20124` |
| 11 | 0.88% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 12 | 0.87% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 13 | 0.87% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 14 | 0.75% | `io.netty.util.internal.RefCnt$VarHandleRefCnt.release0(RefCnt, int) line: 371` |
| 15 | 0.65% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 16 | 0.62% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 17 | 0.61% | `java.util.stream.MatchOps$MatchOp.evaluateSequential(PipelineHelper, Spliterator) line: 196` |
| 18 | 0.60% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 19 | 0.60% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 13322` |
| 20 | 0.56% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13231` |
| 21 | 0.50% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 22 | 0.49% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 23 | 0.45% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13152` |
| 24 | 0.45% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 25 | 0.42% | `net.minecraft.world.entity.LivingEntity.handleRelativeFrictionAndCalculateMovement(Vec3, float) line: 3315` |
| 26 | 0.40% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 221` |
| 27 | 0.39% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |
| 28 | 0.38% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 155` |
| 29 | 0.36% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12968` |
| 30 | 0.36% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |

GC pauses: 0, total 0 ms

