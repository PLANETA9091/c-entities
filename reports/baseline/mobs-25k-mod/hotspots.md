# JVM hotspots (JFR ExecutionSample)

Samples: 32959

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 52.10% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4670` |
| 2 | 7.93% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4742` |
| 3 | 1.07% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4653` |
| 4 | 0.94% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 0.80% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4660` |
| 6 | 0.70% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 7 | 0.65% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4669` |
| 8 | 0.64% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 9 | 0.50% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 10 | 0.50% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 11 | 0.46% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 12 | 0.46% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 13 | 0.45% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4652` |
| 14 | 0.43% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18731` |
| 15 | 0.41% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 16 | 0.40% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12806` |
| 17 | 0.38% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 18 | 0.37% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 19 | 0.32% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 20 | 0.32% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 21 | 0.31% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 22 | 0.29% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 23 | 0.28% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8211` |
| 24 | 0.28% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16963` |
| 25 | 0.27% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 26 | 0.27% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12459` |
| 27 | 0.26% | `java.util.HashMap.getNode(Object) line: 586` |
| 28 | 0.26% | `dev.planeta9091.centities.CeHooks.pushDispatch(Entity) line: 6206` |
| 29 | 0.25% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 30 | 0.22% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2614` |
| 31 | 0.21% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 32 | 0.21% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12637` |
| 33 | 0.21% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 34 | 0.21% | `net.minecraft.core.component.DataComponentPatch.getFromPatchAndPrototype(Reference2ObjectMap, DataComponentGetter, DataComponentType) line: 167` |
| 35 | 0.21% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8148` |
| 36 | 0.20% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12884` |
| 37 | 0.20% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 38 | 0.20% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 39 | 0.20% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 40 | 0.20% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4651` |
| 41 | 0.19% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 42 | 0.18% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 43 | 0.18% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 44 | 0.18% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19230` |
| 45 | 0.17% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 46 | 0.17% | `java.util.EnumMap.get(Object) line: 248` |
| 47 | 0.17% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 48 | 0.17% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |
| 49 | 0.15% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap.get(Object) line: 407` |
| 50 | 0.15% | `net.minecraft.world.entity.LivingEntity.refreshDirtyAttributes() line: 1334` |
| 51 | 0.15% | `net.minecraft.world.item.enchantment.EnchantmentHelper.runIterationOnItem(ItemStack, EquipmentSlot, LivingEntity, EnchantmentHelper$EnchantmentInSlotVisitor) line: 144` |
| 52 | 0.15% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 13446` |
| 53 | 0.14% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 54 | 0.14% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$hasPlayers() line: 1347` |
| 55 | 0.13% | `java.util.Collections.unmodifiableSet(Set) line: 1239` |
| 56 | 0.13% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 57 | 0.13% | `net.minecraft.core.Holder$Reference.is(TagKey) line: 195` |
| 58 | 0.13% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getHardCollidingEntities(Entity, AABB, List, Predicate) line: 638` |
| 59 | 0.13% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 60 | 0.13% | `java.lang.ThreadLocal.get() line: 171` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 63.69% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2614` |
| 2 | 0.91% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 3 | 0.85% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 4 | 0.73% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 5 | 0.64% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 0.59% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 7 | 0.59% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 8 | 0.54% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 9 | 0.52% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12899` |
| 10 | 0.52% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 11 | 0.51% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19271` |
| 12 | 0.49% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12884` |
| 13 | 0.47% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 14 | 0.46% | `net.minecraft.world.entity.LivingEntity.pushEntities()` |
| 15 | 0.45% | `java.util.ArrayList.grow(int) line: 238` |
| 16 | 0.43% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 17 | 0.39% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 18 | 0.38% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 19 | 0.37% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 20 | 0.35% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 21 | 0.35% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12805` |
| 22 | 0.34% | `net.minecraft.world.entity.Entity.push(double, double, double, Entity) line: 2515` |
| 23 | 0.31% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 24 | 0.29% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8458` |
| 25 | 0.29% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 12975` |
| 26 | 0.28% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 27 | 0.26% | `java.util.HashMap.get(Object) line: 565` |
| 28 | 0.26% | `net.minecraft.world.entity.Entity.checkSupportingBlock(boolean, Vec3) line: 1128` |
| 29 | 0.25% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 30 | 0.23% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |

GC pauses: 0, total 0 ms

