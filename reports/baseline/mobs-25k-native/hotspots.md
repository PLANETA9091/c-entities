# JVM hotspots (JFR ExecutionSample)

Samples: 35616

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 21.44% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 2 | 3.58% | `java.util.HashMap.getNode(Object) line: 586` |
| 3 | 3.11% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 543` |
| 4 | 3.05% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 2.07% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 6 | 1.50% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 7 | 1.47% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 544` |
| 8 | 1.30% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick() line: 88` |
| 9 | 1.24% | `net.minecraft.world.entity.Entity.setTicksFrozen(int) line: 3913` |
| 10 | 1.17% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 11 | 0.91% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 12 | 0.90% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 13 | 0.89% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 14 | 0.88% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 15 | 0.79% | `java.lang.invoke.VarHandleInts$FieldInstanceReadWrite.compareAndSet(VarHandle, Object, int, int) line: 178` |
| 16 | 0.79% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 17 | 0.78% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 18 | 0.78% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 19 | 0.76% | `net.minecraft.world.entity.LivingEntity.pushEntities() line: 3938` |
| 20 | 0.71% | `net.minecraft.world.entity.ai.goal.GoalSelector.tickRunningGoals(boolean) line: 124` |
| 21 | 0.63% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1286` |
| 22 | 0.60% | `java.util.function.Predicate.lambda$and$0(Predicate, Object) line: 69` |
| 23 | 0.60% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 24 | 0.60% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 25 | 0.58% | `java.util.EnumMap.get(Object) line: 248` |
| 26 | 0.57% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 27 | 0.56% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 28 | 0.55% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 29 | 0.53% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 30 | 0.50% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 31 | 0.47% | `net.minecraft.core.component.DataComponentPatch.getFromPatchAndPrototype(Reference2ObjectMap, DataComponentGetter, DataComponentType) line: 167` |
| 32 | 0.45% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 33 | 0.45% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 34 | 0.45% | `net.minecraft.world.entity.LivingEntity.refreshDirtyAttributes() line: 1332` |
| 35 | 0.44% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 36 | 0.42% | `net.minecraft.world.entity.ai.sensing.Sensing.tick() line: 20` |
| 37 | 0.40% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 38 | 0.40% | `net.minecraft.world.entity.Entity.moonrise$getTrackedEntity() line: 542` |
| 39 | 0.38% | `java.lang.String.hashCode() line: 2430` |
| 40 | 0.37% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 41 | 0.37% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 42 | 0.36% | `net.minecraft.world.entity.ai.sensing.Sensing.tick() line: 21` |
| 43 | 0.36% | `net.minecraft.world.item.ItemStack.getDamageValue() line: 584` |
| 44 | 0.34% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 45 | 0.34% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.hasCommonElements(OptimizedSmallEnumSet) line: 66` |
| 46 | 0.34% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 47 | 0.34% | `io.netty.util.concurrent.SingleThreadEventExecutor.pollTaskFrom(Queue) line: 289` |
| 48 | 0.33% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 49 | 0.33% | `net.minecraft.world.entity.LivingEntity.canCollideWithBukkit(Entity) line: 4101` |
| 50 | 0.33% | `net.minecraft.world.entity.ConversionTracker.setConverting(boolean) line: 89` |
| 51 | 0.32% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 52 | 0.32% | `net.minecraft.network.syncher.SynchedEntityData.packDirty() line: 82` |
| 53 | 0.31% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 54 | 0.31% | `net.minecraft.world.entity.LivingEntity.tickEffects() line: 947` |
| 55 | 0.31% | `java.util.concurrent.locks.StampedLock.releaseWrite(long) line: 462` |
| 56 | 0.30% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 57 | 0.30% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap.get(Object) line: 407` |
| 58 | 0.28% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 59 | 0.27% | `net.minecraft.world.item.enchantment.EnchantmentHelper.runIterationOnItem(ItemStack, EquipmentSlot, LivingEntity, EnchantmentHelper$EnchantmentInSlotVisitor) line: 144` |
| 60 | 0.26% | `net.minecraft.world.entity.LivingEntity$SwingState.tick() line: 5027` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 21.44% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 2 | 5.64% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Entity, AABB, List, Predicate) line: 327` |
| 3 | 5.10% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 4 | 3.43% | `java.util.HashMap.containsKey(Object) line: 603` |
| 5 | 2.38% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 6 | 1.24% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3804` |
| 7 | 1.14% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.applyAndClear(Entity) line: 54` |
| 8 | 0.96% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 9 | 0.86% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick() line: 88` |
| 10 | 0.81% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1110` |
| 11 | 0.81% | `net.minecraft.world.entity.Mob.serverAiStep() line: 846` |
| 12 | 0.79% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 13 | 0.79% | `io.netty.util.internal.RefCnt$VarHandleRefCnt.release0(RefCnt, int) line: 371` |
| 14 | 0.78% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3822` |
| 15 | 0.76% | `net.minecraft.world.phys.Vec3.subtract(double, double, double) line: 111` |
| 16 | 0.75% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1107` |
| 17 | 0.73% | `net.minecraft.world.entity.Entity.push(double, double, double, Entity) line: 2515` |
| 18 | 0.72% | `net.minecraft.world.entity.ai.goal.GoalSelector.goalContainsAnyFlags(WrappedGoal, OptimizedSmallEnumSet) line: 66` |
| 19 | 0.69% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 20 | 0.64% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 21 | 0.62% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 22 | 0.60% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 550` |
| 23 | 0.59% | `net.minecraft.world.entity.Entity.getBlockPosBelowThatAffectsMyMovement() line: 1567` |
| 24 | 0.58% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 25 | 0.58% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 26 | 0.56% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 27 | 0.55% | `net.minecraft.world.entity.ai.goal.GoalSelector.tickRunningGoals(boolean) line: 124` |
| 28 | 0.53% | `net.minecraft.server.level.ServerLevel.tick(BooleanSupplier) line: 896` |
| 29 | 0.50% | `net.minecraft.world.entity.Entity.setSwimming(boolean) line: 3804` |
| 30 | 0.47% | `net.minecraft.core.component.PatchedDataComponentMap.get(DataComponentType) line: 59` |

GC pauses: 0, total 0 ms

