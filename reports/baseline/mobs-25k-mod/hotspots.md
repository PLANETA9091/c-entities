# JVM hotspots (JFR ExecutionSample)

Samples: 42380

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 55.86% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 6136` |
| 2 | 4.27% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 6208` |
| 3 | 3.90% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 6118` |
| 4 | 1.06% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 1.05% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 6126` |
| 6 | 0.80% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 6135` |
| 7 | 0.78% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 8 | 0.77% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 9 | 0.69% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 10 | 0.57% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 11 | 0.53% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 12 | 0.52% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 13 | 0.52% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3822` |
| 14 | 0.52% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 15 | 0.50% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 16 | 0.46% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15741` |
| 17 | 0.45% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15663` |
| 18 | 0.42% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 19 | 0.36% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 15494` |
| 20 | 0.33% | `java.util.Optional.ifPresent(Consumer) line: 178` |
| 21 | 0.29% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 22 | 0.27% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 23 | 0.27% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3707` |
| 24 | 0.24% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 10029` |
| 25 | 0.24% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 15316` |
| 26 | 0.24% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 27 | 0.23% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 9966` |
| 28 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 29 | 0.20% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 30 | 0.19% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 16303` |
| 31 | 0.17% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 32 | 0.17% | `net.minecraft.world.level.Level.getEntitiesOfClass(Class, AABB, Predicate)` |
| 33 | 0.17% | `java.util.EnumMap.get(Object) line: 248` |
| 34 | 0.17% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23176` |
| 35 | 0.17% | `net.minecraft.world.entity.ai.goal.GoalSelector.getAvailableGoals() line: 134` |
| 36 | 0.17% | `net.minecraft.world.item.enchantment.Enchantment.entityContext(ServerLevel, int, Entity, Vec3) line: 509` |
| 37 | 0.16% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 38 | 0.16% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 39 | 0.15% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24142` |
| 40 | 0.15% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 41 | 0.15% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 42 | 0.15% | `net.minecraft.core.component.DataComponentPatch.getFromPatchAndPrototype(Reference2ObjectMap, DataComponentGetter, DataComponentType) line: 167` |
| 43 | 0.15% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 44 | 0.15% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 45 | 0.15% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5985` |
| 46 | 0.15% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 47 | 0.15% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 10358` |
| 48 | 0.14% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 49 | 0.14% | `net.minecraft.world.entity.ai.control.LookControl.tick() line: 49` |
| 50 | 0.14% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 10275` |
| 51 | 0.13% | `java.util.stream.MatchOps$1MatchSink.accept(Object) line: 90` |
| 52 | 0.13% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |
| 53 | 0.13% | `dev.planeta9091.centities.CeHooks.aiShadowPeek(Object) line: 15343` |
| 54 | 0.13% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 55 | 0.13% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap.get(Object) line: 407` |
| 56 | 0.13% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 57 | 0.12% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 6117` |
| 58 | 0.12% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 16301` |
| 59 | 0.12% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 60 | 0.12% | `java.lang.String.hashCode() line: 2430` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 66.29% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 3811` |
| 2 | 1.16% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 3 | 0.94% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15756` |
| 4 | 0.87% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 5 | 0.86% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 6 | 0.82% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 7 | 0.80% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 8 | 0.77% | `java.util.ArrayList.grow(int) line: 238` |
| 9 | 0.67% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 10 | 0.65% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 11 | 0.57% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15741` |
| 12 | 0.57% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 13 | 0.54% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 14 | 0.45% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 15832` |
| 15 | 0.37% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24142` |
| 16 | 0.36% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15662` |
| 17 | 0.36% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 18 | 0.32% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |
| 19 | 0.32% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 20 | 0.29% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 21 | 0.29% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 16298` |
| 22 | 0.25% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 23 | 0.25% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23901` |
| 24 | 0.25% | `net.minecraft.world.entity.ai.control.LookControl.tick() line: 55` |
| 25 | 0.25% | `com.google.common.collect.Sets$3.isEmpty() line: 1060` |
| 26 | 0.25% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 27 | 0.24% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 10276` |
| 28 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 29 | 0.21% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 15478` |
| 30 | 0.20% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |

GC pauses: 0, total 0 ms

