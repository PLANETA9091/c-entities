# JVM hotspots (JFR ExecutionSample)

Samples: 65817

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 62.31% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4641` |
| 2 | 6.39% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4713` |
| 3 | 2.07% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4640` |
| 4 | 1.27% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4623` |
| 5 | 1.02% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4655` |
| 6 | 0.55% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 0.44% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 8 | 0.43% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 9 | 0.42% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 10 | 0.38% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4673` |
| 11 | 0.27% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 12 | 0.27% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17974` |
| 13 | 0.26% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4622` |
| 14 | 0.26% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 15 | 0.25% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2585` |
| 16 | 0.25% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 17 | 0.24% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 18 | 0.24% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12494` |
| 19 | 0.23% | `java.util.EnumMap.get(Object) line: 248` |
| 20 | 0.21% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12325` |
| 21 | 0.19% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 22 | 0.19% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 23 | 0.19% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 24 | 0.19% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 25 | 0.17% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4631` |
| 26 | 0.17% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 27 | 0.17% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12147` |
| 28 | 0.17% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 29 | 0.16% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 30 | 0.16% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 31 | 0.16% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8086` |
| 32 | 0.15% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 33 | 0.14% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 34 | 0.13% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 35 | 0.12% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 36 | 0.12% | `java.util.HashMap.getNode(Object) line: 586` |
| 37 | 0.12% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 13134` |
| 38 | 0.12% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |
| 39 | 0.12% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 40 | 0.12% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 41 | 0.11% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 230` |
| 42 | 0.11% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8149` |
| 43 | 0.11% | `dev.planeta9091.centities.CeHooks.stepOnIsNoOp(Block) line: 8061` |
| 44 | 0.10% | `net.minecraft.core.Holder$Reference.is(TagKey) line: 195` |
| 45 | 0.10% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 46 | 0.10% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 47 | 0.10% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16636` |
| 48 | 0.10% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8475` |
| 49 | 0.10% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8395` |
| 50 | 0.10% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 51 | 0.09% | `net.minecraft.world.item.enchantment.Enchantment.entityContext(ServerLevel, int, Entity, Vec3) line: 509` |
| 52 | 0.09% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 53 | 0.09% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 54 | 0.09% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 55 | 0.09% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8592` |
| 56 | 0.09% | `java.lang.ThreadLocal.get() line: 171` |
| 57 | 0.09% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getHardCollidingEntities(Entity, AABB, List, Predicate) line: 638` |
| 58 | 0.09% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 59 | 0.09% | `it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.get(Object) line: 323` |
| 60 | 0.09% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 239` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 74.06% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2585` |
| 2 | 0.77% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 3 | 0.49% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 4 | 0.48% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 5 | 0.45% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 6 | 0.43% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 0.37% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 8 | 0.32% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 9 | 0.32% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 10 | 0.32% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12587` |
| 11 | 0.30% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18284` |
| 12 | 0.28% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 13 | 0.28% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 14 | 0.28% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 15 | 0.27% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12572` |
| 16 | 0.26% | `net.minecraft.world.level.Level.getEntitiesOfClass(Class, AABB, Predicate)` |
| 17 | 0.26% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 18 | 0.25% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 19 | 0.25% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 12663` |
| 20 | 0.24% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12493` |
| 21 | 0.24% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 22 | 0.22% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 23 | 0.19% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getAtIndexAcquire(ConcurrentChainedLong2ReferenceHashTable$TableEntry[], int) line: 187` |
| 24 | 0.19% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 25 | 0.19% | `com.google.common.collect.Sets$3.isEmpty() line: 1060` |
| 26 | 0.17% | `net.minecraft.world.entity.Entity.checkSupportingBlock(boolean, Vec3) line: 1128` |
| 27 | 0.17% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 28 | 0.17% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 29 | 0.17% | `dev.planeta9091.centities.CeHooks.stepOnIsNoOp(Block) line: 8061` |
| 30 | 0.16% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |

GC pauses: 0, total 0 ms

