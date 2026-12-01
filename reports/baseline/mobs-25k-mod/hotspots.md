# JVM hotspots (JFR ExecutionSample)

Samples: 54888

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 56.76% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4631` |
| 2 | 7.70% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4703` |
| 3 | 1.49% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4645` |
| 4 | 1.20% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4614` |
| 5 | 1.04% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4630` |
| 6 | 0.71% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 0.55% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4613` |
| 8 | 0.49% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 9 | 0.42% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 10 | 0.41% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 11 | 0.36% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 12 | 0.33% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 13 | 0.32% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12331` |
| 14 | 0.30% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 15 | 0.28% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 16 | 0.28% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 17 | 0.28% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17661` |
| 18 | 0.27% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4629` |
| 19 | 0.25% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 20 | 0.24% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 11984` |
| 21 | 0.21% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 22 | 0.20% | `it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.<init>(Map, float) line: 124` |
| 23 | 0.20% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12162` |
| 24 | 0.20% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 25 | 0.19% | `java.util.EnumMap.get(Object) line: 248` |
| 26 | 0.19% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 27 | 0.18% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 28 | 0.17% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4663` |
| 29 | 0.17% | `dev.planeta9091.centities.CeHooks.tickEffectsNoOp(LivingEntity) line: 18573` |
| 30 | 0.17% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8059` |
| 31 | 0.16% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 32 | 0.16% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 33 | 0.16% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8368` |
| 34 | 0.15% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 35 | 0.14% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 36 | 0.14% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8122` |
| 37 | 0.14% | `java.lang.ref.Reference.refersToImpl(Object) line: 391` |
| 38 | 0.13% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4612` |
| 39 | 0.13% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 40 | 0.13% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 12971` |
| 41 | 0.13% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 42 | 0.13% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |
| 43 | 0.13% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 44 | 0.13% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 45 | 0.13% | `dev.planeta9091.centities.CeHooks.aiShadowPeek(Object) line: 12011` |
| 46 | 0.13% | `net.minecraft.core.Holder$Reference.is(TagKey) line: 195` |
| 47 | 0.12% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 48 | 0.12% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4621` |
| 49 | 0.12% | `java.lang.Enum.ordinal() line: 128` |
| 50 | 0.12% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8448` |
| 51 | 0.12% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getHardCollidingEntities(Entity, AABB, List, Predicate) line: 638` |
| 52 | 0.11% | `java.lang.ThreadLocal$ThreadLocalMap.getEntry(ThreadLocal) line: 486` |
| 53 | 0.11% | `java.util.HashMap.getNode(Object) line: 586` |
| 54 | 0.11% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 55 | 0.11% | `jdk.internal.misc.ScopedMemoryAccess.getLongUnalignedInternal(MemorySessionImpl, Object, long, boolean) line: 3858` |
| 56 | 0.11% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4483` |
| 57 | 0.11% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 230` |
| 58 | 0.10% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 59 | 0.10% | `java.lang.ThreadLocal.get() line: 171` |
| 60 | 0.10% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 69.66% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2575` |
| 2 | 0.94% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 3 | 0.67% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 4 | 0.62% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 5 | 0.53% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 6 | 0.41% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 0.40% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 8 | 0.39% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12424` |
| 9 | 0.38% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 10 | 0.37% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 11 | 0.37% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 12 | 0.35% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12330` |
| 13 | 0.34% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 14 | 0.33% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 15 | 0.33% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12409` |
| 16 | 0.32% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 17 | 0.32% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 18 | 0.31% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17971` |
| 19 | 0.28% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 20 | 0.28% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 21 | 0.27% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 22 | 0.25% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 12500` |
| 23 | 0.21% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 24 | 0.21% | `net.minecraft.world.entity.Entity.checkSupportingBlock(boolean, Vec3) line: 1128` |
| 25 | 0.20% | `com.google.common.collect.Sets$3.isEmpty() line: 1060` |
| 26 | 0.20% | `net.minecraft.world.level.Level.moonrise$getHardCollidingEntities(Entity, AABB, Predicate) line: 234` |
| 27 | 0.20% | `it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.<init>(Map) line: 134` |
| 28 | 0.19% | `net.minecraft.world.entity.LivingEntity.tickEffects()` |
| 29 | 0.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 30 | 0.18% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12146` |

GC pauses: 0, total 0 ms

