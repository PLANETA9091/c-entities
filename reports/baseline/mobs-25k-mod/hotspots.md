# JVM hotspots (JFR ExecutionSample)

Samples: 30658

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 49.34% | `net.minecraft.world.entity.EntitySelector.lambda$static$4(Entity) line: 17` |
| 2 | 8.31% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4713` |
| 3 | 1.03% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4641` |
| 4 | 0.99% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4624` |
| 5 | 0.91% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 0.84% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4631` |
| 7 | 0.74% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4640` |
| 8 | 0.74% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 9 | 0.60% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 10 | 0.57% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 11 | 0.54% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 12 | 0.47% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 13 | 0.44% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4622` |
| 14 | 0.41% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 15 | 0.41% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12494` |
| 16 | 0.40% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17974` |
| 17 | 0.37% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4623` |
| 18 | 0.35% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8149` |
| 19 | 0.35% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 20 | 0.33% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 21 | 0.33% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 22 | 0.32% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 23 | 0.32% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12147` |
| 24 | 0.31% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 25 | 0.29% | `java.util.HashMap.getNode(Object) line: 586` |
| 26 | 0.29% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 27 | 0.26% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 28 | 0.26% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 29 | 0.26% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 30 | 0.25% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8086` |
| 31 | 0.24% | `dev.planeta9091.centities.CeHooks.pushDispatch(Entity) line: 6177` |
| 32 | 0.24% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 33 | 0.23% | `java.util.EnumMap.get(Object) line: 248` |
| 34 | 0.21% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$hasPlayers() line: 1347` |
| 35 | 0.21% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 36 | 0.21% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12325` |
| 37 | 0.21% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 38 | 0.20% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 39 | 0.20% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 40 | 0.19% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 41 | 0.19% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 13134` |
| 42 | 0.18% | `net.minecraft.core.component.DataComponentPatch.getFromPatchAndPrototype(Reference2ObjectMap, DataComponentGetter, DataComponentType) line: 167` |
| 43 | 0.17% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12572` |
| 44 | 0.17% | `net.minecraft.world.entity.LivingEntity.refreshDirtyAttributes() line: 1334` |
| 45 | 0.17% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 230` |
| 46 | 0.16% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2585` |
| 47 | 0.16% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |
| 48 | 0.16% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 49 | 0.16% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 50 | 0.16% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16636` |
| 51 | 0.15% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 52 | 0.15% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 53 | 0.15% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 54 | 0.14% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 55 | 0.14% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8395` |
| 56 | 0.14% | `net.minecraft.world.entity.LivingEntity.collectEquipmentChanges(Map) line: 3597` |
| 57 | 0.13% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getHardCollidingEntities(Entity, AABB, List, Predicate) line: 638` |
| 58 | 0.13% | `dev.planeta9091.centities.CeHooks.stepOnIsNoOp(Block) line: 8061` |
| 59 | 0.13% | `net.minecraft.core.Holder$Reference.is(TagKey) line: 195` |
| 60 | 0.13% | `net.minecraft.world.entity.Mob.serverAiStep() line: 846` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 49.34% | `java.util.function.Predicate.lambda$and$0(Predicate, Object) line: 69` |
| 2 | 13.22% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2585` |
| 3 | 1.05% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 4 | 0.83% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 5 | 0.80% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 6 | 0.69% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 7 | 0.61% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 8 | 0.60% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 9 | 0.59% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 10 | 0.57% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 11 | 0.56% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12587` |
| 12 | 0.54% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 13 | 0.52% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12572` |
| 14 | 0.50% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 15 | 0.49% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18284` |
| 16 | 0.49% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 17 | 0.43% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 18 | 0.41% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12493` |
| 19 | 0.40% | `net.minecraft.world.entity.LivingEntity.pushEntities()` |
| 20 | 0.34% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 21 | 0.33% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 22 | 0.32% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 23 | 0.31% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getAtIndexAcquire(ConcurrentChainedLong2ReferenceHashTable$TableEntry[], int) line: 187` |
| 24 | 0.30% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8396` |
| 25 | 0.29% | `java.util.HashMap.get(Object) line: 565` |
| 26 | 0.29% | `net.minecraft.world.entity.Entity.checkSupportingBlock(boolean, Vec3) line: 1128` |
| 27 | 0.28% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 28 | 0.27% | `net.minecraft.world.entity.Entity.push(double, double, double, Entity) line: 2515` |
| 29 | 0.27% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 12663` |
| 30 | 0.26% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |

GC pauses: 0, total 0 ms

