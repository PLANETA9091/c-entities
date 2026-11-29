# JVM hotspots (JFR ExecutionSample)

Samples: 30651

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 49.70% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4241` |
| 2 | 8.32% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4313` |
| 3 | 1.69% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4231` |
| 4 | 0.76% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4240` |
| 5 | 0.74% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 6 | 0.67% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 0.60% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 8 | 0.56% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 9 | 0.54% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 10 | 0.50% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4222` |
| 11 | 0.47% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 12 | 0.44% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 13 | 0.42% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 14 | 0.41% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 11776` |
| 15 | 0.40% | `java.util.HashMap.getNode(Object) line: 586` |
| 16 | 0.40% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 17 | 0.39% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 11429` |
| 18 | 0.39% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16862` |
| 19 | 0.35% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 20 | 0.35% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4223` |
| 21 | 0.35% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 22 | 0.32% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 7611` |
| 23 | 0.27% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 24 | 0.27% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 25 | 0.27% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 26 | 0.27% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 27 | 0.27% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 28 | 0.27% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 29 | 0.26% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 7548` |
| 30 | 0.25% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 11607` |
| 31 | 0.24% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 32 | 0.24% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4273` |
| 33 | 0.23% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 7857` |
| 34 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 35 | 0.22% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 36 | 0.21% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 37 | 0.21% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 12399` |
| 38 | 0.20% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 39 | 0.20% | `dev.planeta9091.centities.CeHooks.pushDispatch(Entity) line: 5774` |
| 40 | 0.20% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |
| 41 | 0.19% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 11854` |
| 42 | 0.19% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 43 | 0.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11168` |
| 44 | 0.19% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4255` |
| 45 | 0.18% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 230` |
| 46 | 0.18% | `java.util.EnumMap.get(Object) line: 248` |
| 47 | 0.17% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 48 | 0.16% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 49 | 0.16% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$hasPlayers() line: 1347` |
| 50 | 0.16% | `net.minecraft.core.component.DataComponentPatch.getFromPatchAndPrototype(Reference2ObjectMap, DataComponentGetter, DataComponentType) line: 167` |
| 51 | 0.15% | `net.minecraft.world.entity.Mob.serverAiStep() line: 846` |
| 52 | 0.15% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 53 | 0.15% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 54 | 0.14% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 55 | 0.14% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 56 | 0.14% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 239` |
| 57 | 0.13% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 58 | 0.13% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2189` |
| 59 | 0.13% | `net.minecraft.world.entity.LivingEntity.refreshDirtyAttributes() line: 1334` |
| 60 | 0.13% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 61.95% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2189` |
| 2 | 1.07% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 3 | 0.89% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 4 | 0.81% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 5 | 0.76% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 6 | 0.67% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 0.64% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 8 | 0.63% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 9 | 0.62% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 11869` |
| 10 | 0.58% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 11 | 0.53% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 12 | 0.50% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 11775` |
| 13 | 0.49% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 14 | 0.48% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 11854` |
| 15 | 0.43% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17140` |
| 16 | 0.40% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 17 | 0.40% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 18 | 0.40% | `java.util.HashMap.get(Object) line: 565` |
| 19 | 0.36% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 20 | 0.35% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 21 | 0.35% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 11945` |
| 22 | 0.33% | `net.minecraft.world.entity.LivingEntity.pushEntities()` |
| 23 | 0.31% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 7858` |
| 24 | 0.29% | `net.minecraft.world.entity.Entity.push(double, double, double, Entity) line: 2515` |
| 25 | 0.28% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 26 | 0.26% | `net.minecraft.world.entity.Entity.checkSupportingBlock(boolean, Vec3) line: 1128` |
| 27 | 0.26% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |
| 28 | 0.25% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 29 | 0.24% | `net.minecraft.world.level.Level.getChunk(int, int, ChunkStatus, boolean) line: 1040` |
| 30 | 0.24% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |

GC pauses: 0, total 0 ms

