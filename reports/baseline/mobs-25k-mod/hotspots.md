# JVM hotspots (JFR ExecutionSample)

Samples: 34081

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 51.28% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4631` |
| 2 | 8.07% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4703` |
| 3 | 1.37% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getNextAcquire() line: 1837` |
| 4 | 1.08% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4614` |
| 5 | 0.88% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 0.87% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4621` |
| 7 | 0.66% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 8 | 0.57% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 9 | 0.56% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 10 | 0.53% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 11 | 0.51% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4630` |
| 12 | 0.50% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 13 | 0.44% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 14 | 0.43% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 15 | 0.41% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4613` |
| 16 | 0.39% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12331` |
| 17 | 0.39% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 18 | 0.34% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17654` |
| 19 | 0.33% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 20 | 0.33% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 21 | 0.32% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 22 | 0.32% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 11984` |
| 23 | 0.31% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 24 | 0.30% | `java.lang.ThreadLocal.get() line: 171` |
| 25 | 0.28% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4612` |
| 26 | 0.26% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8122` |
| 27 | 0.26% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 28 | 0.26% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 29 | 0.25% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12162` |
| 30 | 0.25% | `dev.planeta9091.centities.CeHooks.pushDispatch(Entity) line: 6167` |
| 31 | 0.24% | `java.util.EnumMap.get(Object) line: 248` |
| 32 | 0.23% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8059` |
| 33 | 0.23% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 34 | 0.22% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 35 | 0.21% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 12971` |
| 36 | 0.21% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |
| 37 | 0.20% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 38 | 0.19% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 39 | 0.19% | `net.minecraft.core.component.DataComponentPatch.getFromPatchAndPrototype(Reference2ObjectMap, DataComponentGetter, DataComponentType) line: 167` |
| 40 | 0.18% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12409` |
| 41 | 0.18% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 42 | 0.18% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 43 | 0.18% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 44 | 0.18% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2575` |
| 45 | 0.17% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getHardCollidingEntities(Entity, AABB, List, Predicate) line: 638` |
| 46 | 0.16% | `java.lang.ref.Reference.refersToImpl(Object) line: 391` |
| 47 | 0.16% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 48 | 0.16% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 49 | 0.16% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap.get(Object) line: 407` |
| 50 | 0.15% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 51 | 0.15% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 52 | 0.14% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 901` |
| 53 | 0.14% | `java.util.Collections.unmodifiableSet(Set) line: 1239` |
| 54 | 0.14% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16316` |
| 55 | 0.13% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 56 | 0.13% | `dev.planeta9091.centities.CeHooks.tickEffectsNoOp(LivingEntity) line: 18566` |
| 57 | 0.13% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 58 | 0.13% | `it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.get(Object) line: 323` |
| 59 | 0.13% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 60 | 0.13% | `net.minecraft.world.entity.LivingEntity.collectEquipmentChanges(Map) line: 3597` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 62.97% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2575` |
| 2 | 1.37% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 247` |
| 3 | 0.84% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 4 | 0.72% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 5 | 0.64% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12424` |
| 6 | 0.58% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 7 | 0.58% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 8 | 0.57% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 9 | 0.55% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 10 | 0.54% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12409` |
| 11 | 0.50% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 12 | 0.46% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17964` |
| 13 | 0.45% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 14 | 0.44% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 15 | 0.43% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12330` |
| 16 | 0.43% | `net.minecraft.world.entity.LivingEntity.pushEntities()` |
| 17 | 0.40% | `java.util.ArrayList.grow(int) line: 238` |
| 18 | 0.39% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 19 | 0.38% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 20 | 0.37% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 21 | 0.34% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 22 | 0.33% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 23 | 0.32% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 24 | 0.32% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 12500` |
| 25 | 0.31% | `net.minecraft.world.entity.Entity.push(double, double, double, Entity) line: 2515` |
| 26 | 0.28% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4390` |
| 27 | 0.26% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 28 | 0.25% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |
| 29 | 0.24% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 30 | 0.24% | `net.minecraft.world.entity.Entity.checkSupportingBlock(boolean, Vec3) line: 1128` |

GC pauses: 0, total 0 ms

