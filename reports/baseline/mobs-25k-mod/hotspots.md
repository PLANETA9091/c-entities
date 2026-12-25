# JVM hotspots (JFR ExecutionSample)

Samples: 17701

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 11.39% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 6055` |
| 2 | 3.23% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 2.83% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 1.66% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 5 | 1.50% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 6 | 1.46% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 7 | 1.41% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 8 | 1.40% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 9 | 1.29% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 10 | 1.27% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 11 | 1.24% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15580` |
| 12 | 1.18% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 6037` |
| 13 | 1.17% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 14 | 1.16% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15658` |
| 15 | 1.13% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 6127` |
| 16 | 0.97% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 15233` |
| 17 | 0.86% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 18 | 0.86% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 19 | 0.76% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 16220` |
| 20 | 0.75% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 21 | 0.72% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 15411` |
| 22 | 0.64% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 23 | 0.61% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 24 | 0.60% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 25 | 0.59% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 9948` |
| 26 | 0.59% | `dev.planeta9091.centities.CeHooks.tickEffectsNoOp(LivingEntity) line: 29264` |
| 27 | 0.57% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 28 | 0.56% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 29 | 0.53% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 6036` |
| 30 | 0.53% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21398` |
| 31 | 0.49% | `dev.planeta9091.centities.CeHooks.aiShadowPeek(Object) line: 15260` |
| 32 | 0.48% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 33 | 0.47% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 324` |
| 34 | 0.47% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 9885` |
| 35 | 0.44% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24054` |
| 36 | 0.42% | `it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.get(Object) line: 323` |
| 37 | 0.41% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 38 | 0.40% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 39 | 0.38% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 40 | 0.38% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 41 | 0.36% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 42 | 0.35% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 43 | 0.34% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 718` |
| 44 | 0.33% | `java.util.EnumMap.get(Object) line: 248` |
| 45 | 0.32% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 46 | 0.31% | `dev.planeta9091.centities.CeHooks.pushDispatch(Entity) line: 7594` |
| 47 | 0.29% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28095` |
| 48 | 0.29% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28042` |
| 49 | 0.29% | `net.minecraft.core.component.DataComponentPatch.getFromPatchAndPrototype(Reference2ObjectMap, DataComponentGetter, DataComponentType) line: 167` |
| 50 | 0.29% | `net.minecraft.world.entity.ai.goal.GoalSelector.getAvailableGoals() line: 134` |
| 51 | 0.28% | `net.minecraft.world.entity.LivingEntity.collectEquipmentChanges(Map) line: 3597` |
| 52 | 0.27% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23093` |
| 53 | 0.27% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 54 | 0.27% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 55 | 0.27% | `net.minecraft.world.entity.EntityFluidInteraction.isEyeInFluid(TagKey) line: 190` |
| 56 | 0.27% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$hasPlayers() line: 1347` |
| 57 | 0.26% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 58 | 0.26% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 59 | 0.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 60 | 0.25% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.89% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 3730` |
| 2 | 3.23% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 3 | 2.90% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 4 | 2.55% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15673` |
| 5 | 2.34% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 6 | 1.75% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15658` |
| 7 | 1.56% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 8 | 1.45% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 9 | 1.34% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 10 | 1.27% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 11 | 1.25% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15579` |
| 12 | 1.23% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 13 | 1.20% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 14 | 1.14% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 15 | 1.06% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 16 | 0.96% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 15749` |
| 17 | 0.94% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 18 | 0.92% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |
| 19 | 0.86% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 20 | 0.83% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 21 | 0.80% | `net.minecraft.world.entity.LivingEntity.tickEffects()` |
| 22 | 0.80% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 16215` |
| 23 | 0.76% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 15395` |
| 24 | 0.71% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 25 | 0.71% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 26 | 0.68% | `java.util.Map.computeIfAbsent(Object, Function) line: 1065` |
| 27 | 0.64% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 10195` |
| 28 | 0.61% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 29 | 0.60% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 30 | 0.59% | `net.minecraft.world.entity.LivingEntity.pushEntities()` |

GC pauses: 0, total 0 ms

