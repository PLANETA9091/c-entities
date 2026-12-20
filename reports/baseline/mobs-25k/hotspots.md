# JVM hotspots (JFR ExecutionSample)

Samples: 50564

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 35.57% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 2 | 3.21% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 3 | 2.50% | `java.util.HashMap.getNode(Object) line: 586` |
| 4 | 2.30% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 543` |
| 5 | 1.89% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 1.65% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 544` |
| 7 | 1.36% | `java.util.stream.MatchOps$MatchOp.evaluateSequential(PipelineHelper, Spliterator) line: 230` |
| 8 | 1.05% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick() line: 88` |
| 9 | 1.00% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 10 | 0.90% | `net.minecraft.world.entity.Entity.setTicksFrozen(int) line: 3913` |
| 11 | 0.86% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 12 | 0.75% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 13 | 0.62% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 14 | 0.62% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 15 | 0.57% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 16 | 0.54% | `net.minecraft.world.entity.ai.goal.GoalSelector.tickRunningGoals(boolean) line: 124` |
| 17 | 0.51% | `java.util.EnumMap.get(Object) line: 248` |
| 18 | 0.49% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 19 | 0.49% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 20 | 0.48% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 21 | 0.47% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 22 | 0.43% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 23 | 0.41% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 24 | 0.39% | `net.minecraft.world.entity.ai.control.MoveControl.tick() line: 96` |
| 25 | 0.38% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 26 | 0.38% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.hasCommonElements(OptimizedSmallEnumSet) line: 66` |
| 27 | 0.37% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 28 | 0.36% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 29 | 0.34% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 30 | 0.34% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 31 | 0.34% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 32 | 0.33% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 33 | 0.33% | `java.util.Collections.unmodifiableSet(Set) line: 1239` |
| 34 | 0.32% | `net.minecraft.world.entity.LivingEntity.refreshDirtyAttributes() line: 1332` |
| 35 | 0.32% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 36 | 0.32% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 37 | 0.32% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 38 | 0.31% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 39 | 0.31% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 40 | 0.31% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 41 | 0.30% | `net.minecraft.world.entity.LivingEntity.tickEffects() line: 947` |
| 42 | 0.30% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 43 | 0.30% | `java.lang.String.hashCode() line: 2430` |
| 44 | 0.28% | `net.minecraft.world.entity.ai.sensing.Sensing.tick() line: 20` |
| 45 | 0.27% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 46 | 0.26% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 47 | 0.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 48 | 0.25% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 49 | 0.25% | `java.util.ArrayDeque.size() line: 647` |
| 50 | 0.25% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 51 | 0.24% | `net.minecraft.world.entity.ConversionTracker.setConverting(boolean) line: 89` |
| 52 | 0.24% | `jdk.internal.util.ArraysSupport.hashCodeOfUnsigned(byte[], int, int, int) line: 273` |
| 53 | 0.23% | `java.lang.invoke.VarHandleInts$FieldInstanceReadWrite.compareAndSet(VarHandle, Object, int, int) line: 178` |
| 54 | 0.23% | `net.minecraft.world.entity.LivingEntity$SwingState.tick() line: 5027` |
| 55 | 0.22% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 56 | 0.22% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 57 | 0.21% | `it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.get(Object) line: 323` |
| 58 | 0.21% | `net.minecraft.util.Mth.wrapDegrees(float) line: 226` |
| 59 | 0.21% | `net.minecraft.world.entity.ai.sensing.Sensing.tick() line: 21` |
| 60 | 0.21% | `io.netty.util.concurrent.SingleThreadEventExecutor.pollTaskFrom(Queue) line: 289` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 35.57% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 2 | 5.10% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 3 | 4.85% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Entity, AABB, List, Predicate) line: 327` |
| 4 | 2.33% | `java.util.HashMap.containsKey(Object) line: 603` |
| 5 | 1.36% | `java.util.stream.MatchOps$MatchOp.evaluateSequential(PipelineHelper, Spliterator) line: 196` |
| 6 | 1.33% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 7 | 1.01% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.applyAndClear(Entity) line: 54` |
| 8 | 0.90% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3804` |
| 9 | 0.68% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 10 | 0.65% | `net.minecraft.world.entity.Mob.serverAiStep() line: 846` |
| 11 | 0.64% | `net.minecraft.world.entity.ai.goal.GoalSelector.goalContainsAnyFlags(WrappedGoal, OptimizedSmallEnumSet) line: 66` |
| 12 | 0.62% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 13 | 0.61% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick() line: 88` |
| 14 | 0.57% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 15 | 0.55% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1110` |
| 16 | 0.53% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 17 | 0.50% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 18 | 0.50% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 19 | 0.47% | `net.minecraft.server.level.ServerLevel.tick(BooleanSupplier) line: 896` |
| 20 | 0.44% | `net.minecraft.world.entity.Mob.serverAiStep() line: 858` |
| 21 | 0.42% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 22 | 0.41% | `net.minecraft.world.entity.Mob.serverAiStep() line: 836` |
| 23 | 0.39% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 24 | 0.39% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 25 | 0.38% | `net.minecraft.world.entity.Mob.serverAiStep() line: 843` |
| 26 | 0.36% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1107` |
| 27 | 0.35% | `com.google.common.collect.Sets$3.isEmpty() line: 1060` |
| 28 | 0.34% | `net.minecraft.world.entity.Entity.getBlockPosBelowThatAffectsMyMovement() line: 1567` |
| 29 | 0.33% | `net.minecraft.world.entity.LivingEntity.tick() line: 3492` |
| 30 | 0.33% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3793` |

GC pauses: 0, total 0 ms

