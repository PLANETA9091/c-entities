# JVM hotspots (JFR ExecutionSample)

Samples: 56511

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 56.67% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4631` |
| 2 | 7.39% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4703` |
| 3 | 2.16% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4630` |
| 4 | 1.42% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4613` |
| 5 | 1.18% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4645` |
| 6 | 0.87% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 0.46% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 8 | 0.42% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 9 | 0.39% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 10 | 0.36% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4663` |
| 11 | 0.35% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 12 | 0.35% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 13 | 0.35% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 14 | 0.34% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17654` |
| 15 | 0.32% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 16 | 0.30% | `it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.<init>(Map, float) line: 124` |
| 17 | 0.27% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12331` |
| 18 | 0.27% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 11984` |
| 19 | 0.26% | `java.util.EnumMap.get(Object) line: 248` |
| 20 | 0.24% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 21 | 0.23% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4612` |
| 22 | 0.23% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 23 | 0.22% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 24 | 0.22% | `java.lang.ThreadLocal.get() line: 171` |
| 25 | 0.21% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12162` |
| 26 | 0.20% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 27 | 0.20% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 28 | 0.19% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4621` |
| 29 | 0.19% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 12971` |
| 30 | 0.18% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8059` |
| 31 | 0.18% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 32 | 0.17% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 230` |
| 33 | 0.16% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 34 | 0.16% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$hasPlayers() line: 1347` |
| 35 | 0.16% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 36 | 0.15% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 37 | 0.15% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8448` |
| 38 | 0.15% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 39 | 0.14% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8122` |
| 40 | 0.14% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 41 | 0.14% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 42 | 0.14% | `dev.planeta9091.centities.CeHooks.tickEffectsNoOp(LivingEntity) line: 18566` |
| 43 | 0.14% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |
| 44 | 0.13% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8368` |
| 45 | 0.13% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 46 | 0.13% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 47 | 0.13% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 48 | 0.12% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 49 | 0.12% | `net.minecraft.core.Holder$Reference.is(TagKey) line: 195` |
| 50 | 0.12% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 51 | 0.12% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getHardCollidingEntities(Entity, AABB, List, Predicate) line: 638` |
| 52 | 0.12% | `net.minecraft.world.entity.ai.goal.Goal.getFlags() line: 49` |
| 53 | 0.11% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 54 | 0.11% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 239` |
| 55 | 0.11% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12409` |
| 56 | 0.11% | `dev.planeta9091.centities.CeHooks.stepOnIsNoOp(Block) line: 8034` |
| 57 | 0.11% | `dev.planeta9091.centities.CeHooks.aiShadowPeek(Object) line: 12011` |
| 58 | 0.11% | `java.lang.ref.Reference.refersToImpl(Object) line: 391` |
| 59 | 0.10% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 60 | 0.10% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 69.80% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2575` |
| 2 | 0.94% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 3 | 0.60% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 4 | 0.57% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 5 | 0.45% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 6 | 0.45% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 7 | 0.43% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 8 | 0.42% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 9 | 0.40% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 10 | 0.38% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17964` |
| 11 | 0.38% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12409` |
| 12 | 0.38% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12424` |
| 13 | 0.37% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 14 | 0.37% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12330` |
| 15 | 0.35% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 16 | 0.34% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 17 | 0.33% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 18 | 0.30% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 19 | 0.30% | `it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.<init>(Map) line: 134` |
| 20 | 0.30% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 21 | 0.27% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 22 | 0.26% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 12500` |
| 23 | 0.26% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 24 | 0.24% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |
| 25 | 0.21% | `net.minecraft.world.level.Level.getChunk(int, int, ChunkStatus, boolean) line: 1040` |
| 26 | 0.20% | `net.minecraft.world.entity.Entity.checkSupportingBlock(boolean, Vec3) line: 1128` |
| 27 | 0.20% | `com.google.common.collect.Sets$3.isEmpty() line: 1060` |
| 28 | 0.18% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 29 | 0.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 30 | 0.18% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |

GC pauses: 0, total 0 ms

