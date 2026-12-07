# JVM hotspots (JFR ExecutionSample)

Samples: 29999

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 47.96% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4667` |
| 2 | 7.83% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4739` |
| 3 | 1.78% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4657` |
| 4 | 1.03% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 0.75% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4666` |
| 6 | 0.73% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 0.71% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 8 | 0.62% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 9 | 0.58% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4648` |
| 10 | 0.54% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 11 | 0.47% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 12 | 0.43% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 13 | 0.42% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 14 | 0.39% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4649` |
| 15 | 0.39% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 16 | 0.39% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18292` |
| 17 | 0.37% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8206` |
| 18 | 0.36% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12789` |
| 19 | 0.33% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 20 | 0.32% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12442` |
| 21 | 0.32% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 22 | 0.31% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 23 | 0.31% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 24 | 0.30% | `java.util.HashMap.getNode(Object) line: 586` |
| 25 | 0.29% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 26 | 0.27% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8143` |
| 27 | 0.27% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4699` |
| 28 | 0.26% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12180` |
| 29 | 0.26% | `dev.planeta9091.centities.CeHooks.pushDispatch(Entity) line: 6203` |
| 30 | 0.25% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 31 | 0.22% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 32 | 0.22% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12620` |
| 33 | 0.22% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 34 | 0.21% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 35 | 0.21% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 36 | 0.21% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 13429` |
| 37 | 0.20% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |
| 38 | 0.20% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 230` |
| 39 | 0.20% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4681` |
| 40 | 0.20% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 41 | 0.19% | `java.lang.ref.Reference.refersToImpl(Object) line: 391` |
| 42 | 0.19% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2611` |
| 43 | 0.18% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12867` |
| 44 | 0.18% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 45 | 0.18% | `dev.planeta9091.centities.CeHooks.tickEffectsNoOp(LivingEntity) line: 19534` |
| 46 | 0.18% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$hasPlayers() line: 1347` |
| 47 | 0.18% | `net.minecraft.world.level.levelgen.BitRandomSource.nextInt(int) line: 31` |
| 48 | 0.18% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8452` |
| 49 | 0.17% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 50 | 0.17% | `net.minecraft.core.component.DataComponentPatch.getFromPatchAndPrototype(Reference2ObjectMap, DataComponentGetter, DataComponentType) line: 167` |
| 51 | 0.17% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 52 | 0.16% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 53 | 0.16% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16931` |
| 54 | 0.15% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 55 | 0.15% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 56 | 0.15% | `java.lang.ThreadLocal$ThreadLocalMap.getEntryAfterMiss(ThreadLocal, int, ThreadLocal$ThreadLocalMap$Entry) line: 514` |
| 57 | 0.15% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 58 | 0.15% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 59 | 0.15% | `dev.planeta9091.centities.CeHooks.probeDeltaCommon(Entity, double, double, double) line: 2925` |
| 60 | 0.14% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 59.89% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2611` |
| 2 | 1.09% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 3 | 0.87% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 4 | 0.73% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 5 | 0.73% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 0.73% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 7 | 0.62% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 8 | 0.61% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 9 | 0.56% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12882` |
| 10 | 0.55% | `net.minecraft.world.entity.Entity.push(double, double, double, Entity) line: 2515` |
| 11 | 0.52% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 12 | 0.51% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 13 | 0.47% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 14 | 0.45% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18832` |
| 15 | 0.44% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12867` |
| 16 | 0.43% | `net.minecraft.world.entity.LivingEntity.pushEntities()` |
| 17 | 0.43% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 18 | 0.42% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12788` |
| 19 | 0.42% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 20 | 0.40% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 21 | 0.40% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 22 | 0.33% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 23 | 0.31% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 24 | 0.31% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 12958` |
| 25 | 0.30% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 26 | 0.30% | `java.util.HashMap.get(Object) line: 565` |
| 27 | 0.29% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 28 | 0.28% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 29 | 0.28% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8453` |
| 30 | 0.25% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |

GC pauses: 0, total 0 ms

