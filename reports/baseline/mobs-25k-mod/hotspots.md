# JVM hotspots (JFR ExecutionSample)

Samples: 56033

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 57.64% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4636` |
| 2 | 7.66% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4708` |
| 3 | 1.60% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4650` |
| 4 | 1.33% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4626` |
| 5 | 1.07% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4635` |
| 6 | 1.02% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 7 | 0.69% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 8 | 0.50% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 9 | 0.48% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4618` |
| 10 | 0.40% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 11 | 0.40% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 12 | 0.36% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 13 | 0.32% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 14 | 0.32% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 15 | 0.32% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17816` |
| 16 | 0.30% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12336` |
| 17 | 0.29% | `it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.<init>(Map, float) line: 124` |
| 18 | 0.29% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 19 | 0.25% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 20 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 21 | 0.22% | `java.util.EnumMap.get(Object) line: 248` |
| 22 | 0.22% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 23 | 0.21% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 11989` |
| 24 | 0.21% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 25 | 0.20% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 26 | 0.19% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12167` |
| 27 | 0.18% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 28 | 0.17% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 29 | 0.16% | `dev.planeta9091.centities.CeHooks.tickEffectsNoOp(LivingEntity) line: 18728` |
| 30 | 0.15% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 31 | 0.15% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 32 | 0.14% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 33 | 0.14% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8127` |
| 34 | 0.13% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |
| 35 | 0.13% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8064` |
| 36 | 0.13% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 37 | 0.12% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 38 | 0.12% | `java.lang.ref.Reference.refersToImpl(Object) line: 391` |
| 39 | 0.12% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 12976` |
| 40 | 0.12% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2580` |
| 41 | 0.12% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4634` |
| 42 | 0.12% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 230` |
| 43 | 0.12% | `java.lang.Enum.ordinal() line: 128` |
| 44 | 0.11% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getHardCollidingEntities(Entity, AABB, List, Predicate) line: 638` |
| 45 | 0.11% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 46 | 0.11% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 47 | 0.10% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 48 | 0.10% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8456` |
| 49 | 0.10% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 50 | 0.10% | `net.minecraft.world.entity.ai.attributes.AttributeSupplier.getAttributeInstance(Holder) line: 18` |
| 51 | 0.10% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 52 | 0.09% | `net.minecraft.core.Holder$Reference.is(TagKey) line: 195` |
| 53 | 0.09% | `dev.planeta9091.centities.CeHooks.aiShadowPeek(Object) line: 12016` |
| 54 | 0.09% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 55 | 0.09% | `net.minecraft.world.entity.ai.goal.RemoveBlockGoal.canUse() line: 37` |
| 56 | 0.09% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap.get(Object) line: 407` |
| 57 | 0.09% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 58 | 0.09% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 59 | 0.09% | `net.minecraft.world.entity.ai.goal.Goal.getFlags() line: 49` |
| 60 | 0.09% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 228` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 70.22% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2580` |
| 2 | 1.02% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 266` |
| 3 | 0.64% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 4 | 0.52% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 5 | 0.51% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 6 | 0.49% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 7 | 0.42% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 8 | 0.39% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 9 | 0.36% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 10 | 0.36% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 11 | 0.36% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 12 | 0.35% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 13 | 0.35% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18126` |
| 14 | 0.34% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12414` |
| 15 | 0.32% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 16 | 0.32% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12429` |
| 17 | 0.31% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12335` |
| 18 | 0.30% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 19 | 0.29% | `it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.<init>(Map) line: 134` |
| 20 | 0.28% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 21 | 0.26% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 22 | 0.25% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 23 | 0.24% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 12505` |
| 24 | 0.24% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 25 | 0.23% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 26 | 0.21% | `com.google.common.collect.Sets$3.isEmpty() line: 1060` |
| 27 | 0.20% | `net.minecraft.world.level.Level.getChunk(int, int, ChunkStatus, boolean) line: 1040` |
| 28 | 0.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 29 | 0.18% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getAtIndexAcquire(ConcurrentChainedLong2ReferenceHashTable$TableEntry[], int) line: 187` |
| 30 | 0.18% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3327` |

GC pauses: 0, total 0 ms

