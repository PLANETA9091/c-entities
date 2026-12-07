# JVM hotspots (JFR ExecutionSample)

Samples: 47943

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 54.67% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4667` |
| 2 | 4.57% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4739` |
| 3 | 1.27% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4649` |
| 4 | 1.11% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 1.02% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4681` |
| 6 | 1.01% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 7 | 0.78% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4666` |
| 8 | 0.57% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4657` |
| 9 | 0.53% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 10 | 0.51% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 11 | 0.50% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 12 | 0.50% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 13 | 0.44% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 14 | 0.43% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12881` |
| 15 | 0.41% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12803` |
| 16 | 0.41% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 17 | 0.40% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 18 | 0.39% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 19 | 0.39% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12456` |
| 20 | 0.37% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 21 | 0.35% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12634` |
| 22 | 0.35% | `java.util.HashMap.getNode(Object) line: 586` |
| 23 | 0.29% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 24 | 0.28% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8208` |
| 25 | 0.27% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 13443` |
| 26 | 0.26% | `java.util.Optional.ifPresent(Consumer) line: 178` |
| 27 | 0.26% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 324` |
| 28 | 0.26% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 29 | 0.25% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8145` |
| 30 | 0.25% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18306` |
| 31 | 0.25% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 32 | 0.24% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 33 | 0.23% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 34 | 0.23% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 35 | 0.23% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4699` |
| 36 | 0.23% | `net.minecraft.world.level.Level.getEntitiesOfClass(Class, AABB, Predicate)` |
| 37 | 0.23% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 38 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 39 | 0.21% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 40 | 0.20% | `net.minecraft.core.component.DataComponentPatch.getFromPatchAndPrototype(Reference2ObjectMap, DataComponentGetter, DataComponentType) line: 167` |
| 41 | 0.20% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4519` |
| 42 | 0.20% | `dev.planeta9091.centities.CeHooks.aiShadowPeek(Object) line: 12483` |
| 43 | 0.19% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8537` |
| 44 | 0.19% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2611` |
| 45 | 0.19% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |
| 46 | 0.17% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 47 | 0.17% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12194` |
| 48 | 0.16% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 49 | 0.16% | `java.util.Collections.unmodifiableSet(Set) line: 1239` |
| 50 | 0.16% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 51 | 0.16% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 52 | 0.16% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 53 | 0.15% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4650` |
| 54 | 0.14% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 55 | 0.14% | `net.minecraft.world.item.enchantment.EnchantmentHelper.runIterationOnItem(ItemStack, EquipmentSlot, LivingEntity, EnchantmentHelper$EnchantmentInSlotVisitor) line: 144` |
| 56 | 0.14% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 57 | 0.13% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8454` |
| 58 | 0.13% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 59 | 0.13% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getHardCollidingEntities(Entity, AABB, List, Predicate) line: 638` |
| 60 | 0.13% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4665` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 63.90% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2611` |
| 2 | 1.11% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 3 | 1.08% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 4 | 1.07% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 5 | 0.93% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12896` |
| 6 | 0.76% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 7 | 0.68% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 8 | 0.66% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 9 | 0.56% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12881` |
| 10 | 0.56% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 11 | 0.52% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12802` |
| 12 | 0.48% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 13 | 0.47% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 14 | 0.44% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 12972` |
| 15 | 0.44% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 16 | 0.41% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 17 | 0.40% | `com.google.common.collect.Sets$3.isEmpty() line: 1060` |
| 18 | 0.35% | `java.util.HashMap.get(Object) line: 565` |
| 19 | 0.35% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18846` |
| 20 | 0.34% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 21 | 0.31% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |
| 22 | 0.31% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 23 | 0.30% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12618` |
| 24 | 0.26% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 25 | 0.25% | `net.minecraft.world.phys.Vec3.subtract(double, double, double) line: 111` |
| 26 | 0.24% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 27 | 0.24% | `net.minecraft.world.item.enchantment.EnchantmentHelper.runIterationOnEquipment(LivingEntity, EnchantmentHelper$EnchantmentInSlotVisitor) line: 160` |
| 28 | 0.23% | `net.minecraft.world.entity.LivingEntity.pushEntities()` |
| 29 | 0.23% | `net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal.findTarget() line: 66` |
| 30 | 0.23% | `java.util.ArrayList.grow(int) line: 238` |

GC pauses: 0, total 0 ms

