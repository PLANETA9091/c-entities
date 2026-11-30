# JVM hotspots (JFR ExecutionSample)

Samples: 53895

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 51.88% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4622` |
| 2 | 7.90% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4694` |
| 3 | 1.53% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4636` |
| 4 | 1.33% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4612` |
| 5 | 1.19% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.get(VarHandle, Object) line: 92` |
| 6 | 1.13% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4621` |
| 7 | 0.41% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 8 | 0.41% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 9 | 0.40% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 10 | 0.39% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 11 | 0.39% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4604` |
| 12 | 0.37% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 13 | 0.35% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 14 | 0.34% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12299` |
| 15 | 0.32% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 16 | 0.32% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.get(VarHandle, Object) line: 91` |
| 17 | 0.31% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 18 | 0.31% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 19 | 0.30% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17515` |
| 20 | 0.28% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 21 | 0.25% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12130` |
| 22 | 0.25% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 11952` |
| 23 | 0.24% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 24 | 0.24% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 25 | 0.22% | `java.util.EnumMap.get(Object) line: 248` |
| 26 | 0.21% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7874` |
| 27 | 0.21% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 28 | 0.21% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 29 | 0.20% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 30 | 0.19% | `java.util.HashMap.getNode(Object) line: 586` |
| 31 | 0.19% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 12939` |
| 32 | 0.19% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 33 | 0.18% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 34 | 0.17% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4474` |
| 35 | 0.17% | `java.lang.ref.Reference.refersToImpl(Object) line: 391` |
| 36 | 0.17% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17549` |
| 37 | 0.17% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 38 | 0.17% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 39 | 0.17% | `dev.planeta9091.centities.CeHooks.tickEffectsNoOp(LivingEntity) line: 18427` |
| 40 | 0.17% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 8790` |
| 41 | 0.17% | `net.minecraft.core.Holder$Reference.is(TagKey) line: 195` |
| 42 | 0.16% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8033` |
| 43 | 0.16% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8096` |
| 44 | 0.16% | `dev.planeta9091.centities.CeHooks.aiShadowPeek(Object) line: 11979` |
| 45 | 0.15% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 230` |
| 46 | 0.15% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 47 | 0.15% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 48 | 0.14% | `java.lang.invoke.VarHandleInts$FieldInstanceReadOnly.get(VarHandle, Object) line: 89` |
| 49 | 0.14% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 50 | 0.14% | `java.lang.Enum.ordinal() line: 128` |
| 51 | 0.14% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 52 | 0.14% | `jdk.internal.misc.ScopedMemoryAccess.getLongUnalignedInternal(MemorySessionImpl, Object, long, boolean) line: 3858` |
| 53 | 0.14% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 54 | 0.13% | `dev.planeta9091.centities.CeHooks.entityDataValueIdx(Entity, int) line: 12791` |
| 55 | 0.13% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8342` |
| 56 | 0.13% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 57 | 0.13% | `net.minecraft.world.entity.ai.goal.Goal.getFlags() line: 49` |
| 58 | 0.13% | `net.minecraft.world.entity.LivingEntity.collectEquipmentChanges(Map) line: 3597` |
| 59 | 0.13% | `net.minecraft.world.item.enchantment.Enchantment.entityContext(ServerLevel, int, Entity, Vec3) line: 509` |
| 60 | 0.13% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 64.72% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2566` |
| 2 | 0.96% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 3 | 0.72% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 4 | 0.65% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 5 | 0.61% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 6 | 0.57% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 7 | 0.52% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17825` |
| 8 | 0.43% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12392` |
| 9 | 0.43% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 10 | 0.41% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 11 | 0.40% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 12 | 0.37% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 13 | 0.37% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12298` |
| 14 | 0.37% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12377` |
| 15 | 0.36% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 16 | 0.35% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 17 | 0.34% | `dev.planeta9091.centities.CeHooks.getSharedFlag$(Entity, int) line: 13215` |
| 18 | 0.34% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 19 | 0.34% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 8791` |
| 20 | 0.33% | `com.google.common.collect.Sets$3.isEmpty() line: 1060` |
| 21 | 0.31% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 22 | 0.31% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 23 | 0.31% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 12468` |
| 24 | 0.30% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 25 | 0.25% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |
| 26 | 0.24% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 27 | 0.23% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8343` |
| 28 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 29 | 0.22% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 30 | 0.22% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3313` |

GC pauses: 0, total 0 ms

