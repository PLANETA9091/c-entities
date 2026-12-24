# JVM hotspots (JFR ExecutionSample)

Samples: 48048

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 23.78% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 2 | 3.34% | `java.util.HashMap.getNode(Object) line: 586` |
| 3 | 3.29% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 543` |
| 4 | 3.17% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 2.31% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 6 | 1.45% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 544` |
| 7 | 1.34% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 8 | 1.11% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 9 | 1.03% | `net.minecraft.world.entity.Entity.setTicksFrozen(int) line: 3913` |
| 10 | 1.03% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 11 | 0.98% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick() line: 88` |
| 12 | 0.86% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 13 | 0.85% | `java.util.EnumMap.get(Object) line: 248` |
| 14 | 0.78% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 15 | 0.76% | `java.lang.invoke.VarHandleInts$FieldInstanceReadWrite.compareAndSet(VarHandle, Object, int, int) line: 178` |
| 16 | 0.75% | `java.util.function.Predicate.lambda$and$0(Predicate, Object) line: 69` |
| 17 | 0.72% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 18 | 0.69% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 19 | 0.66% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 20 | 0.62% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 21 | 0.58% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 22 | 0.58% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 23 | 0.57% | `net.minecraft.world.entity.ai.goal.GoalSelector.tickRunningGoals(boolean) line: 124` |
| 24 | 0.56% | `net.minecraft.world.entity.LivingEntity.pushEntities() line: 3938` |
| 25 | 0.50% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 26 | 0.48% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 27 | 0.47% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 28 | 0.46% | `java.lang.String.hashCode() line: 2430` |
| 29 | 0.46% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 30 | 0.43% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1286` |
| 31 | 0.43% | `net.minecraft.core.component.DataComponentPatch.getFromPatchAndPrototype(Reference2ObjectMap, DataComponentGetter, DataComponentType) line: 167` |
| 32 | 0.43% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 33 | 0.42% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 34 | 0.41% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 35 | 0.38% | `net.minecraft.world.entity.LivingEntity.refreshDirtyAttributes() line: 1332` |
| 36 | 0.36% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 37 | 0.36% | `net.minecraft.world.entity.ai.sensing.Sensing.tick() line: 21` |
| 38 | 0.36% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 39 | 0.35% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 40 | 0.35% | `net.minecraft.world.entity.LivingEntity.canCollideWithBukkit(Entity) line: 4101` |
| 41 | 0.35% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 42 | 0.33% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 43 | 0.33% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 44 | 0.33% | `net.minecraft.world.entity.Entity.moonrise$getTrackedEntity() line: 542` |
| 45 | 0.32% | `net.minecraft.world.entity.LivingEntity.tickEffects() line: 947` |
| 46 | 0.32% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 47 | 0.31% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 48 | 0.31% | `net.minecraft.world.entity.ai.sensing.Sensing.tick() line: 20` |
| 49 | 0.31% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 50 | 0.31% | `java.util.ArrayDeque.size() line: 647` |
| 51 | 0.31% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 52 | 0.30% | `net.minecraft.world.item.enchantment.EnchantmentHelper.runIterationOnItem(ItemStack, EquipmentSlot, LivingEntity, EnchantmentHelper$EnchantmentInSlotVisitor) line: 144` |
| 53 | 0.30% | `net.minecraft.network.syncher.SynchedEntityData.packDirty() line: 89` |
| 54 | 0.30% | `net.minecraft.world.entity.ConversionTracker.setConverting(boolean) line: 89` |
| 55 | 0.30% | `io.netty.util.concurrent.SingleThreadEventExecutor.pollTaskFrom(Queue) line: 289` |
| 56 | 0.27% | `java.util.concurrent.locks.StampedLock.casState(long, long) line: 424` |
| 57 | 0.27% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 58 | 0.26% | `jdk.internal.util.ArraysSupport.hashCodeOfUnsigned(byte[], int, int, int) line: 273` |
| 59 | 0.26% | `java.util.concurrent.locks.StampedLock.releaseWrite(long) line: 462` |
| 60 | 0.25% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.hasCommonElements(OptimizedSmallEnumSet) line: 66` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 23.78% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 2 | 6.16% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Entity, AABB, List, Predicate) line: 327` |
| 3 | 5.47% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 4 | 3.26% | `java.util.HashMap.containsKey(Object) line: 603` |
| 5 | 2.19% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 6 | 1.03% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3804` |
| 7 | 1.00% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.applyAndClear(Entity) line: 54` |
| 8 | 0.76% | `io.netty.util.internal.RefCnt$VarHandleRefCnt.release0(RefCnt, int) line: 371` |
| 9 | 0.75% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 550` |
| 10 | 0.71% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1110` |
| 11 | 0.71% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick() line: 88` |
| 12 | 0.70% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 13 | 0.69% | `net.minecraft.server.level.ServerLevel.tick(BooleanSupplier) line: 896` |
| 14 | 0.67% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 15 | 0.63% | `net.minecraft.world.entity.Entity.push(double, double, double, Entity) line: 2515` |
| 16 | 0.62% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 17 | 0.62% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 18 | 0.62% | `net.minecraft.world.entity.Mob.serverAiStep() line: 846` |
| 19 | 0.60% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3822` |
| 20 | 0.60% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 21 | 0.58% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 22 | 0.58% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1107` |
| 23 | 0.57% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 24 | 0.55% | `net.minecraft.world.entity.ai.goal.GoalSelector.goalContainsAnyFlags(WrappedGoal, OptimizedSmallEnumSet) line: 66` |
| 25 | 0.52% | `net.minecraft.world.entity.ai.goal.GoalSelector.tickRunningGoals(boolean) line: 124` |
| 26 | 0.51% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3793` |
| 27 | 0.47% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 28 | 0.47% | `net.minecraft.world.item.enchantment.EnchantmentHelper.runIterationOnEquipment(LivingEntity, EnchantmentHelper$EnchantmentInSlotVisitor) line: 160` |
| 29 | 0.46% | `net.minecraft.world.entity.Entity.setSwimming(boolean) line: 3804` |
| 30 | 0.46% | `net.minecraft.world.phys.Vec3.subtract(double, double, double) line: 111` |

GC pauses: 0, total 0 ms

