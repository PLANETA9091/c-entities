# JVM hotspots (JFR ExecutionSample)

Samples: 49557

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 54.94% | `net.minecraft.world.entity.EntitySelector.lambda$static$4(Entity) line: 17` |
| 2 | 6.37% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4742` |
| 3 | 1.62% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4684` |
| 4 | 1.26% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4660` |
| 5 | 1.03% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4669` |
| 6 | 0.77% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 7 | 0.70% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4652` |
| 8 | 0.65% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 9 | 0.53% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 0.49% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 11 | 0.47% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 12 | 0.45% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 13 | 0.41% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4668` |
| 14 | 0.36% | `jdk.internal.misc.Unsafe.convEndian(boolean, long) line: 3835` |
| 15 | 0.35% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 16 | 0.34% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 17 | 0.34% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12806` |
| 18 | 0.32% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4651` |
| 19 | 0.31% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4670` |
| 20 | 0.31% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 21 | 0.29% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 22 | 0.29% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12884` |
| 23 | 0.29% | `java.util.Optional.ifPresent(Consumer) line: 178` |
| 24 | 0.28% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12637` |
| 25 | 0.28% | `jdk.internal.misc.Unsafe.getLongUnaligned(Object, long, boolean) line: 3571` |
| 26 | 0.27% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 27 | 0.26% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 28 | 0.25% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12459` |
| 29 | 0.23% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4522` |
| 30 | 0.22% | `jdk.internal.misc.ScopedMemoryAccess.getLongUnalignedInternal(MemorySessionImpl, Object, long, boolean) line: 3858` |
| 31 | 0.22% | `net.minecraft.world.level.Level.getEntitiesOfClass(Class, AABB, Predicate)` |
| 32 | 0.22% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 328` |
| 33 | 0.20% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 34 | 0.20% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 35 | 0.20% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 36 | 0.19% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2614` |
| 37 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 38 | 0.18% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 39 | 0.18% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 40 | 0.17% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18755` |
| 41 | 0.17% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 42 | 0.17% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 43 | 0.17% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 44 | 0.17% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 13446` |
| 45 | 0.16% | `java.util.HashMap.getNode(Object) line: 586` |
| 46 | 0.16% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8211` |
| 47 | 0.15% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 48 | 0.14% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 49 | 0.14% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8537` |
| 50 | 0.14% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8148` |
| 51 | 0.14% | `dev.planeta9091.centities.CeHooks.stepOnIsNoOp(Block) line: 8123` |
| 52 | 0.14% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 53 | 0.13% | `dev.planeta9091.centities.CeHooks.aiShadowPeek(Object) line: 12486` |
| 54 | 0.13% | `java.util.EnumMap.get(Object) line: 248` |
| 55 | 0.13% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8540` |
| 56 | 0.13% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$hasPlayers() line: 1347` |
| 57 | 0.12% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 58 | 0.12% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 59 | 0.12% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 60 | 0.12% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8457` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 54.94% | `java.util.function.Predicate.lambda$and$0(Predicate, Object) line: 69` |
| 2 | 12.72% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2614` |
| 3 | 0.90% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 4 | 0.83% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 5 | 0.82% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 6 | 0.74% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12899` |
| 7 | 0.58% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 8 | 0.54% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 9 | 0.53% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 10 | 0.52% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 11 | 0.43% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 12 | 0.40% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 13 | 0.38% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 14 | 0.36% | `jdk.internal.misc.Unsafe.getLongUnaligned(Object, long, boolean) line: 3571` |
| 15 | 0.35% | `com.google.common.collect.Sets$3.isEmpty() line: 1060` |
| 16 | 0.35% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12805` |
| 17 | 0.34% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 12975` |
| 18 | 0.32% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 19 | 0.28% | `jdk.internal.misc.ScopedMemoryAccess.getLongUnalignedInternal(MemorySessionImpl, Object, long, boolean) line: 3861` |
| 20 | 0.26% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 21 | 0.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19295` |
| 22 | 0.25% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 23 | 0.24% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 24 | 0.24% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12884` |
| 25 | 0.22% | `net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal.findTarget() line: 66` |
| 26 | 0.22% | `jdk.internal.misc.ScopedMemoryAccess.getLongUnaligned(MemorySessionImpl, Object, long, boolean) line: 3849` |
| 27 | 0.21% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |
| 28 | 0.21% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 29 | 0.21% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 30 | 0.20% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12621` |

GC pauses: 0, total 0 ms

