# JVM hotspots (JFR ExecutionSample)

Samples: 45771

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 55.55% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4843` |
| 2 | 5.12% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4915` |
| 3 | 1.05% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4842` |
| 4 | 0.99% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4857` |
| 5 | 0.98% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 0.93% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 7 | 0.89% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8747` |
| 8 | 0.87% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4825` |
| 9 | 0.61% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4833` |
| 10 | 0.53% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 11 | 0.51% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 12 | 0.50% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 13 | 0.50% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13002` |
| 14 | 0.49% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4824` |
| 15 | 0.49% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 16 | 0.46% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 17 | 0.44% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 18 | 0.42% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13080` |
| 19 | 0.37% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 20 | 0.35% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12655` |
| 21 | 0.33% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12833` |
| 22 | 0.32% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 23 | 0.28% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 328` |
| 24 | 0.28% | `net.minecraft.world.level.Level.getEntitiesOfClass(Class, AABB, Predicate)` |
| 25 | 0.27% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 13642` |
| 26 | 0.26% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8330` |
| 27 | 0.25% | `dev.planeta9091.centities.CeHooks.aiShadowPeek(Object) line: 12682` |
| 28 | 0.25% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 29 | 0.24% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8393` |
| 30 | 0.23% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4841` |
| 31 | 0.23% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19027` |
| 32 | 0.22% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 33 | 0.22% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 34 | 0.21% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 35 | 0.21% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 36 | 0.21% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4826` |
| 37 | 0.20% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4875` |
| 38 | 0.20% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 39 | 0.18% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 40 | 0.18% | `java.util.HashMap.getNode(Object) line: 586` |
| 41 | 0.18% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getHardCollidingEntities(Entity, AABB, List, Predicate) line: 638` |
| 42 | 0.17% | `java.util.Optional.ifPresent(Consumer) line: 178` |
| 43 | 0.17% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 44 | 0.16% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 45 | 0.14% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 46 | 0.14% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 47 | 0.14% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 48 | 0.14% | `net.minecraft.core.component.DataComponentPatch.getFromPatchAndPrototype(Reference2ObjectMap, DataComponentGetter, DataComponentType) line: 167` |
| 49 | 0.13% | `dev.planeta9091.centities.CeHooks.stepOnIsNoOp(Block) line: 8305` |
| 50 | 0.13% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 51 | 0.13% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |
| 52 | 0.13% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8722` |
| 53 | 0.12% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 54 | 0.12% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 55 | 0.12% | `net.minecraft.world.entity.Mob.serverAiStep() line: 846` |
| 56 | 0.12% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 57 | 0.12% | `net.minecraft.world.item.enchantment.Enchantment.entityContext(ServerLevel, int, Entity, Vec3) line: 509` |
| 58 | 0.12% | `net.minecraft.world.entity.ai.control.LookControl.setLookAt(double, double, double) line: 35` |
| 59 | 0.11% | `java.lang.Enum.ordinal() line: 128` |
| 60 | 0.11% | `java.util.Collections.unmodifiableSet(Set) line: 1239` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 65.55% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2778` |
| 2 | 1.56% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 3 | 1.16% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 4 | 0.96% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 5 | 0.88% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13095` |
| 6 | 0.67% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 580` |
| 7 | 0.67% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 8 | 0.66% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 9 | 0.57% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 10 | 0.53% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13080` |
| 11 | 0.52% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 12 | 0.45% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13001` |
| 13 | 0.44% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 13171` |
| 14 | 0.44% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 15 | 0.42% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 16 | 0.37% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 17 | 0.37% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 18 | 0.33% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |
| 19 | 0.32% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 20 | 0.32% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12817` |
| 21 | 0.28% | `net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal.findTarget() line: 66` |
| 22 | 0.27% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 23 | 0.25% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19567` |
| 24 | 0.23% | `net.minecraft.world.level.Level.moonrise$getHardCollidingEntities(Entity, AABB, Predicate) line: 234` |
| 25 | 0.23% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getAtIndexAcquire(ConcurrentChainedLong2ReferenceHashTable$TableEntry[], int) line: 187` |
| 26 | 0.22% | `net.minecraft.world.entity.Entity.checkSupportingBlock(boolean, Vec3) line: 1128` |
| 27 | 0.21% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 28 | 0.21% | `java.util.Map.computeIfAbsent(Object, Function) line: 1065` |
| 29 | 0.20% | `net.minecraft.world.entity.Entity.getBlockX() line: 5096` |
| 30 | 0.20% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |

GC pauses: 0, total 0 ms

