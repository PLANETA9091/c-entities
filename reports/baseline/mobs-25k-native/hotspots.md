# JVM hotspots (JFR ExecutionSample)

Samples: 58230

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 39.90% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 2 | 4.44% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 3 | 3.53% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 543` |
| 4 | 2.18% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 1.30% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 6 | 1.05% | `net.minecraft.world.entity.LivingEntity.tick() line: 3492` |
| 7 | 0.98% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 544` |
| 8 | 0.91% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick() line: 88` |
| 9 | 0.85% | `net.minecraft.world.entity.Entity.setTicksFrozen(int) line: 3913` |
| 10 | 0.83% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 11 | 0.82% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 12 | 0.82% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 13 | 0.74% | `java.util.HashMap.getNode(Object) line: 586` |
| 14 | 0.69% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 15 | 0.66% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 16 | 0.59% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 17 | 0.56% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 18 | 0.54% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 19 | 0.48% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$clearPlayers() line: 1336` |
| 20 | 0.46% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 21 | 0.44% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 22 | 0.43% | `net.minecraft.util.Mth.wrapDegrees(float) line: 226` |
| 23 | 0.42% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 24 | 0.42% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 25 | 0.42% | `java.util.function.Predicate.lambda$and$0(Predicate, Object) line: 69` |
| 26 | 0.41% | `java.util.EnumMap.get(Object) line: 248` |
| 27 | 0.38% | `net.minecraft.world.entity.ai.goal.GoalSelector.tickRunningGoals(boolean) line: 124` |
| 28 | 0.37% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 29 | 0.37% | `ca.spottedleaf.moonrise.common.util.CoordinateUtils.getChunkKey(BlockPos) line: 15` |
| 30 | 0.36% | `net.minecraft.world.entity.LivingEntity.pushEntities() line: 3938` |
| 31 | 0.35% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 32 | 0.34% | `net.minecraft.core.component.DataComponentPatch.getFromPatchAndPrototype(Reference2ObjectMap, DataComponentGetter, DataComponentType) line: 167` |
| 33 | 0.34% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 34 | 0.33% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.hasCommonElements(OptimizedSmallEnumSet) line: 66` |
| 35 | 0.33% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 36 | 0.33% | `net.minecraft.world.item.enchantment.EnchantmentHelper.runIterationOnItem(ItemStack, EquipmentSlot, LivingEntity, EnchantmentHelper$EnchantmentInSlotVisitor) line: 144` |
| 37 | 0.32% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 38 | 0.31% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 39 | 0.31% | `java.util.Collections.unmodifiableSet(Set) line: 1239` |
| 40 | 0.31% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 41 | 0.31% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 42 | 0.31% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 43 | 0.28% | `net.minecraft.world.entity.ConversionTracker.setConverting(boolean) line: 89` |
| 44 | 0.27% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 45 | 0.27% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 46 | 0.26% | `net.minecraft.world.entity.LivingEntity.refreshDirtyAttributes() line: 1332` |
| 47 | 0.24% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 48 | 0.22% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 499` |
| 49 | 0.22% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 50 | 0.22% | `net.minecraft.world.entity.LivingEntity.tickEffects() line: 947` |
| 51 | 0.22% | `it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.get(Object) line: 323` |
| 52 | 0.22% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 53 | 0.22% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 187` |
| 54 | 0.21% | `net.minecraft.world.entity.ai.control.MoveControl.tick() line: 96` |
| 55 | 0.20% | `net.minecraft.world.entity.ai.control.LookControl.tick() line: 55` |
| 56 | 0.20% | `net.minecraft.world.item.ItemStack.getMaxDamage() line: 582` |
| 57 | 0.19% | `java.lang.String.hashCode() line: 2430` |
| 58 | 0.18% | `java.util.ArrayDeque.size() line: 647` |
| 59 | 0.18% | `net.minecraft.world.entity.ai.sensing.Sensing.tick() line: 21` |
| 60 | 0.18% | `net.minecraft.world.item.enchantment.Enchantment.entityContext(ServerLevel, int, Entity, Vec3) line: 509` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 39.90% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 2 | 6.62% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 3 | 5.41% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Entity, AABB, List, Predicate) line: 327` |
| 4 | 1.76% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 5 | 1.26% | `net.minecraft.world.entity.Mob.tick() line: 410` |
| 6 | 0.88% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 7 | 0.85% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3804` |
| 8 | 0.78% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.applyAndClear(Entity) line: 54` |
| 9 | 0.70% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 10 | 0.66% | `net.minecraft.server.level.ServerLevel.tick(BooleanSupplier) line: 896` |
| 11 | 0.60% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 12 | 0.58% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick() line: 88` |
| 13 | 0.58% | `net.minecraft.world.entity.ai.goal.GoalSelector.goalContainsAnyFlags(WrappedGoal, OptimizedSmallEnumSet) line: 66` |
| 14 | 0.55% | `java.util.HashMap.containsKey(Object) line: 603` |
| 15 | 0.55% | `net.minecraft.world.entity.Mob.serverAiStep() line: 846` |
| 16 | 0.54% | `net.minecraft.world.item.enchantment.EnchantmentHelper.runIterationOnEquipment(LivingEntity, EnchantmentHelper$EnchantmentInSlotVisitor) line: 160` |
| 17 | 0.53% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1110` |
| 18 | 0.47% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1275` |
| 19 | 0.45% | `com.google.common.collect.Sets$3.isEmpty() line: 1060` |
| 20 | 0.42% | `net.minecraft.server.level.ServerLevel.isPositionEntityTicking(BlockPos) line: 2933` |
| 21 | 0.42% | `java.util.Map.computeIfAbsent(Object, Function) line: 1065` |
| 22 | 0.42% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 550` |
| 23 | 0.41% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3822` |
| 24 | 0.40% | `net.minecraft.util.Mth.degreesDifference(float, float) line: 256` |
| 25 | 0.40% | `net.minecraft.world.entity.Entity.push(double, double, double, Entity) line: 2515` |
| 26 | 0.39% | `net.minecraft.world.item.enchantment.ItemEnchantments.entrySet() line: 101` |
| 27 | 0.37% | `java.util.Collections$UnmodifiableCollection.iterator() line: 1076` |
| 28 | 0.36% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 29 | 0.36% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 198` |
| 30 | 0.35% | `net.minecraft.core.component.PatchedDataComponentMap.get(DataComponentType) line: 59` |

GC pauses: 0, total 0 ms

