# JVM hotspots (JFR ExecutionSample)

Samples: 33496

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 24.83% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4846` |
| 2 | 3.59% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4918` |
| 3 | 1.64% | `java.util.HashMap.getNode(Object) line: 586` |
| 4 | 1.64% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 1.26% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 6 | 1.10% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4845` |
| 7 | 1.10% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 8 | 1.07% | `java.lang.invoke.VarHandleInts$FieldInstanceReadWrite.compareAndSet(VarHandle, Object, int, int) line: 178` |
| 9 | 1.01% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4828` |
| 10 | 0.99% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 11 | 0.81% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 12 | 0.81% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 13 | 0.76% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 14 | 0.64% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 15 | 0.63% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4860` |
| 16 | 0.62% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 17 | 0.58% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19803` |
| 18 | 0.57% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 19 | 0.55% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 20 | 0.54% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 21 | 0.53% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 22 | 0.53% | `java.util.EnumMap.get(Object) line: 248` |
| 23 | 0.49% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 24 | 0.48% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19624` |
| 25 | 0.48% | `java.util.concurrent.atomic.AtomicReferenceArray.lazySet(int, Object) line: 126` |
| 26 | 0.44% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 27 | 0.44% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4836` |
| 28 | 0.44% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 29 | 0.44% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13005` |
| 30 | 0.43% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 31 | 0.43% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4878` |
| 32 | 0.42% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 33 | 0.42% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4827` |
| 34 | 0.40% | `java.util.concurrent.locks.StampedLock.releaseWrite(long) line: 462` |
| 35 | 0.40% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 36 | 0.39% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11499` |
| 37 | 0.37% | `io.netty.util.concurrent.SingleThreadEventExecutor.pollTaskFrom(Queue) line: 289` |
| 38 | 0.36% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12658` |
| 39 | 0.36% | `java.util.ArrayDeque.size() line: 647` |
| 40 | 0.33% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 13645` |
| 41 | 0.33% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 42 | 0.31% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 43 | 0.31% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 44 | 0.30% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 45 | 0.30% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 46 | 0.30% | `java.util.concurrent.locks.StampedLock.casState(long, long) line: 424` |
| 47 | 0.29% | `java.lang.AbstractStringBuilder.append(String) line: 648` |
| 48 | 0.29% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13083` |
| 49 | 0.26% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 50 | 0.26% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 51 | 0.25% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 52 | 0.25% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12836` |
| 53 | 0.25% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 54 | 0.25% | `net.minecraft.network.protocol.game.VecDelta$Stepped.stepCount() line: 104` |
| 55 | 0.25% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 56 | 0.24% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$hasPlayers() line: 1347` |
| 57 | 0.24% | `dev.planeta9091.centities.CeHooks.tickEffectsNoOp(LivingEntity) line: 20367` |
| 58 | 0.24% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 59 | 0.24% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |
| 60 | 0.23% | `net.minecraft.core.component.DataComponentPatch.getFromPatchAndPrototype(Reference2ObjectMap, DataComponentGetter, DataComponentType) line: 167` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 32.36% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2781` |
| 2 | 1.50% | `java.util.HashMap.containsKey(Object) line: 603` |
| 3 | 1.30% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 4 | 1.24% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 5 | 1.10% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13098` |
| 6 | 1.10% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 1.07% | `io.netty.util.internal.RefCnt$VarHandleRefCnt.release0(RefCnt, int) line: 371` |
| 8 | 1.05% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 9 | 1.02% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.applyAndClear(Entity) line: 54` |
| 10 | 0.97% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 11 | 0.93% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 12 | 0.71% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 13 | 0.69% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 580` |
| 14 | 0.67% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 15 | 0.66% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19813` |
| 16 | 0.58% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 17 | 0.58% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 221` |
| 18 | 0.57% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13083` |
| 19 | 0.52% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 20 | 0.48% | `io.netty.util.internal.shaded.org.jctools.queues.atomic.AtomicQueueUtil.soRefElement(AtomicReferenceArray, int, Object) line: 28` |
| 21 | 0.47% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3793` |
| 22 | 0.45% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13004` |
| 23 | 0.44% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 24 | 0.44% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 155` |
| 25 | 0.40% | `java.util.concurrent.locks.StampedLock.unlockWrite(long) line: 656` |
| 26 | 0.39% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |
| 27 | 0.39% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 28 | 0.39% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 29 | 0.39% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 13174` |
| 30 | 0.37% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |

GC pauses: 0, total 0 ms

