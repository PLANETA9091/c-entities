# JVM hotspots (JFR ExecutionSample)

Samples: 24717

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 40.32% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4670` |
| 2 | 5.79% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4742` |
| 3 | 1.82% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4652` |
| 4 | 1.74% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4684` |
| 5 | 1.65% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 1.53% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 7 | 1.47% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4669` |
| 8 | 1.23% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 9 | 0.98% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 10 | 0.87% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 11 | 0.73% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12806` |
| 12 | 0.70% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 13 | 0.63% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 14 | 0.62% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8211` |
| 15 | 0.60% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 16 | 0.55% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 17 | 0.53% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4668` |
| 18 | 0.51% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12459` |
| 19 | 0.51% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 20 | 0.50% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 13446` |
| 21 | 0.45% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18692` |
| 22 | 0.44% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12884` |
| 23 | 0.42% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 24 | 0.40% | `java.util.EnumMap.get(Object) line: 248` |
| 25 | 0.40% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12637` |
| 26 | 0.39% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 27 | 0.37% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 28 | 0.37% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8148` |
| 29 | 0.36% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 30 | 0.34% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4660` |
| 31 | 0.33% | `net.minecraft.world.entity.LivingEntity.collectEquipmentChanges(Map) line: 3597` |
| 32 | 0.30% | `dev.planeta9091.centities.CeHooks.tickEffectsNoOp(LivingEntity) line: 19934` |
| 33 | 0.28% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 34 | 0.28% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 35 | 0.28% | `net.minecraft.world.item.ItemStack.getDamageValue() line: 574` |
| 36 | 0.26% | `java.util.HashMap.getNode(Object) line: 586` |
| 37 | 0.26% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap.get(Object) line: 407` |
| 38 | 0.25% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 39 | 0.25% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |
| 40 | 0.24% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 41 | 0.23% | `net.minecraft.world.entity.Mob.serverAiStep() line: 846` |
| 42 | 0.22% | `net.minecraft.world.entity.Entity.isInterpolating() line: 3584` |
| 43 | 0.21% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 44 | 0.21% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$hasPlayers() line: 1347` |
| 45 | 0.21% | `net.minecraft.core.component.DataComponentPatch.getFromPatchAndPrototype(Reference2ObjectMap, DataComponentGetter, DataComponentType) line: 167` |
| 46 | 0.20% | `java.util.Collections.unmodifiableSet(Set) line: 1239` |
| 47 | 0.20% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 901` |
| 48 | 0.19% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8457` |
| 49 | 0.19% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 50 | 0.19% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 51 | 0.19% | `net.minecraft.world.item.enchantment.EnchantmentHelper.runIterationOnItem(ItemStack, EquipmentSlot, LivingEntity, EnchantmentHelper$EnchantmentInSlotVisitor) line: 144` |
| 52 | 0.19% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 53 | 0.18% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 54 | 0.18% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 55 | 0.17% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 56 | 0.17% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16963` |
| 57 | 0.17% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 58 | 0.16% | `java.util.Arrays.fill(Object[], int, int, Object) line: 3450` |
| 59 | 0.16% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8525` |
| 60 | 0.16% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getInstance(Holder) line: 46` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 52.43% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2614` |
| 2 | 1.56% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 3 | 1.53% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12899` |
| 4 | 1.42% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 5 | 1.22% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 6 | 1.11% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 7 | 1.09% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 8 | 1.06% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 9 | 1.04% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 10 | 0.91% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12884` |
| 11 | 0.67% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12805` |
| 12 | 0.64% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 13 | 0.63% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 14 | 0.63% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19232` |
| 15 | 0.60% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 16 | 0.58% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |
| 17 | 0.55% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 12975` |
| 18 | 0.48% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 19 | 0.45% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 20 | 0.41% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 21 | 0.40% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 22 | 0.38% | `net.minecraft.world.phys.Vec3.subtract(double, double, double) line: 111` |
| 23 | 0.38% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 24 | 0.37% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 25 | 0.36% | `net.minecraft.world.entity.LivingEntity.tickEffects()` |
| 26 | 0.34% | `jdk.internal.reflect.DirectMethodHandleAccessor.invoke(Object, Object[]) line: 104` |
| 27 | 0.34% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8458` |
| 28 | 0.33% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 29 | 0.30% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 30 | 0.28% | `java.util.HashMap.get(Object) line: 565` |

GC pauses: 0, total 0 ms

