# JVM hotspots (JFR ExecutionSample)

Samples: 28514

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 46.37% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4577` |
| 2 | 7.90% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4649` |
| 3 | 2.09% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4559` |
| 4 | 2.04% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4576` |
| 5 | 0.93% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 0.75% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 0.74% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 8 | 0.66% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4591` |
| 9 | 0.65% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17383` |
| 10 | 0.61% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 11 | 0.52% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 12 | 0.51% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 13 | 0.48% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 14 | 0.43% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12196` |
| 15 | 0.40% | `java.util.HashMap.getNode(Object) line: 586` |
| 16 | 0.35% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 17 | 0.34% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 7962` |
| 18 | 0.33% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 19 | 0.33% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8025` |
| 20 | 0.33% | `dev.planeta9091.centities.CeHooks.pushDispatch(Entity) line: 6110` |
| 21 | 0.32% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 22 | 0.31% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 11849` |
| 23 | 0.30% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 24 | 0.30% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |
| 25 | 0.29% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 26 | 0.27% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 27 | 0.27% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 28 | 0.25% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 29 | 0.24% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 12819` |
| 30 | 0.24% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4567` |
| 31 | 0.24% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 32 | 0.23% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$hasPlayers() line: 1347` |
| 33 | 0.23% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 34 | 0.22% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 35 | 0.22% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 36 | 0.22% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11588` |
| 37 | 0.20% | `net.minecraft.world.entity.LivingEntity.collectEquipmentChanges(Map) line: 3597` |
| 38 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getHardCollidingEntities(Entity, AABB, List, Predicate) line: 638` |
| 39 | 0.19% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16053` |
| 40 | 0.18% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap.get(Object) line: 407` |
| 41 | 0.18% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 230` |
| 42 | 0.18% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 43 | 0.17% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 44 | 0.17% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 45 | 0.17% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12027` |
| 46 | 0.17% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 47 | 0.16% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 48 | 0.16% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12274` |
| 49 | 0.16% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 50 | 0.16% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 51 | 0.16% | `java.util.Collections.unmodifiableSet(Set) line: 1239` |
| 52 | 0.16% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 53 | 0.15% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 54 | 0.15% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2521` |
| 55 | 0.15% | `net.minecraft.core.component.DataComponentPatch.getFromPatchAndPrototype(Reference2ObjectMap, DataComponentGetter, DataComponentType) line: 167` |
| 56 | 0.15% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4575` |
| 57 | 0.15% | `java.util.EnumMap.get(Object) line: 248` |
| 58 | 0.15% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 59 | 0.14% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4609` |
| 60 | 0.14% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 59.88% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2521` |
| 2 | 1.03% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 3 | 0.87% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 4 | 0.77% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 5 | 0.76% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17681` |
| 6 | 0.76% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 7 | 0.75% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 8 | 0.74% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12289` |
| 9 | 0.74% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 10 | 0.68% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 11 | 0.57% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 12 | 0.53% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12274` |
| 13 | 0.51% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 14 | 0.50% | `net.minecraft.world.entity.LivingEntity.pushEntities()` |
| 15 | 0.49% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 16 | 0.43% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 17 | 0.40% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12195` |
| 18 | 0.40% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 19 | 0.39% | `java.util.HashMap.get(Object) line: 565` |
| 20 | 0.35% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 21 | 0.33% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getAtIndexAcquire(ConcurrentChainedLong2ReferenceHashTable$TableEntry[], int) line: 187` |
| 22 | 0.31% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8272` |
| 23 | 0.30% | `net.minecraft.world.entity.Entity.push(double, double, double, Entity) line: 2515` |
| 24 | 0.30% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.canUse() line: 54` |
| 25 | 0.29% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |
| 26 | 0.27% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 27 | 0.27% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 28 | 0.26% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 29 | 0.26% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 12365` |
| 30 | 0.25% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |

GC pauses: 0, total 0 ms

