# JVM hotspots (JFR ExecutionSample)

Samples: 55345

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 59.36% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4529` |
| 2 | 5.06% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4601` |
| 3 | 1.68% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4543` |
| 4 | 1.12% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4519` |
| 5 | 1.12% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 6 | 1.03% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4528` |
| 7 | 0.84% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4511` |
| 8 | 0.54% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 9 | 0.52% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 10 | 0.51% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 11 | 0.48% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 12 | 0.45% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 513` |
| 13 | 0.45% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 14 | 0.41% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4527` |
| 15 | 0.35% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 16 | 0.33% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 17 | 0.30% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 18 | 0.28% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12064` |
| 19 | 0.28% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2477` |
| 20 | 0.27% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 21 | 0.27% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 22 | 0.23% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 23 | 0.23% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 24 | 0.23% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 11717` |
| 25 | 0.20% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17150` |
| 26 | 0.20% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4381` |
| 27 | 0.20% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 28 | 0.19% | `net.minecraft.world.level.Level.getEntitiesOfClass(Class, AABB, Predicate)` |
| 29 | 0.18% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 11895` |
| 30 | 0.18% | `jdk.internal.misc.Unsafe.convEndian(boolean, long) line: 3835` |
| 31 | 0.18% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12142` |
| 32 | 0.17% | `java.util.HashMap.getNode(Object) line: 586` |
| 33 | 0.17% | `jdk.internal.misc.Unsafe.getLongUnaligned(Object, long, boolean) line: 3571` |
| 34 | 0.16% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 35 | 0.15% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11456` |
| 36 | 0.15% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 37 | 0.15% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 38 | 0.14% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getHardCollidingEntities(Entity, AABB, List, Predicate) line: 638` |
| 39 | 0.14% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 12687` |
| 40 | 0.14% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 7899` |
| 41 | 0.14% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 42 | 0.14% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 43 | 0.13% | `dev.planeta9091.centities.CeHooks.aiShadowPeek(Object) line: 11744` |
| 44 | 0.13% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 45 | 0.13% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 46 | 0.12% | `java.util.EnumMap.get(Object) line: 248` |
| 47 | 0.12% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 48 | 0.12% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 49 | 0.12% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4561` |
| 50 | 0.12% | `net.minecraft.world.item.enchantment.Enchantment.entityContext(ServerLevel, int, Entity, Vec3) line: 509` |
| 51 | 0.12% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 7836` |
| 52 | 0.12% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 53 | 0.12% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 54 | 0.12% | `net.minecraft.core.component.DataComponentPatch.getFromPatchAndPrototype(Reference2ObjectMap, DataComponentGetter, DataComponentType) line: 167` |
| 55 | 0.11% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |
| 56 | 0.11% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 57 | 0.11% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8228` |
| 58 | 0.11% | `dev.planeta9091.centities.CeHooks.pushDispatch(Entity) line: 6062` |
| 59 | 0.11% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4510` |
| 60 | 0.11% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 70.16% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2477` |
| 2 | 1.10% | `java.util.ArrayList.grow(int) line: 238` |
| 3 | 0.75% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 4 | 0.63% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 5 | 0.61% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 6 | 0.56% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 7 | 0.55% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12157` |
| 8 | 0.54% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 9 | 0.44% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 10 | 0.42% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 11 | 0.40% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 12 | 0.34% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 512` |
| 13 | 0.33% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 14 | 0.33% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 15 | 0.31% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12063` |
| 16 | 0.30% | `net.minecraft.world.level.Level.getEntitiesOfClass(Class, AABB, Predicate)` |
| 17 | 0.30% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 18 | 0.30% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17428` |
| 19 | 0.29% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 20 | 0.28% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 21 | 0.25% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 22 | 0.25% | `com.google.common.collect.Sets$3.isEmpty() line: 1060` |
| 23 | 0.23% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 24 | 0.22% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 12233` |
| 25 | 0.21% | `net.minecraft.world.entity.LivingEntity.pushEntities()` |
| 26 | 0.21% | `net.minecraft.world.level.Level.moonrise$getHardCollidingEntities(Entity, AABB, Predicate) line: 234` |
| 27 | 0.20% | `net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal.findTarget() line: 66` |
| 28 | 0.20% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |
| 29 | 0.19% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12142` |
| 30 | 0.18% | `java.util.HashMap.get(Object) line: 565` |

GC pauses: 0, total 0 ms

