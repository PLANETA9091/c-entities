# JVM hotspots (JFR ExecutionSample)

Samples: 33107

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 50.04% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4646` |
| 2 | 7.47% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4718` |
| 3 | 1.53% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4636` |
| 4 | 1.08% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 0.83% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 0.79% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4645` |
| 7 | 0.61% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 8 | 0.60% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 9 | 0.53% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4627` |
| 10 | 0.51% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 11 | 0.49% | `java.util.HashMap.getNode(Object) line: 586` |
| 12 | 0.45% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 13 | 0.43% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4628` |
| 14 | 0.43% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 15 | 0.43% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 16 | 0.42% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12778` |
| 17 | 0.40% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18803` |
| 18 | 0.40% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 19 | 0.40% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 20 | 0.39% | `dev.planeta9091.centities.CeHooks.pushDispatch(Entity) line: 6178` |
| 21 | 0.35% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12431` |
| 22 | 0.35% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12169` |
| 23 | 0.34% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 24 | 0.30% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 25 | 0.30% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 26 | 0.27% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17458` |
| 27 | 0.27% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 28 | 0.27% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4678` |
| 29 | 0.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19302` |
| 30 | 0.25% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2614` |
| 31 | 0.25% | `net.minecraft.core.component.DataComponentPatch.getFromPatchAndPrototype(Reference2ObjectMap, DataComponentGetter, DataComponentType) line: 167` |
| 32 | 0.24% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8183` |
| 33 | 0.23% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 34 | 0.23% | `java.util.EnumMap.get(Object) line: 248` |
| 35 | 0.23% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 36 | 0.22% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 37 | 0.21% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12609` |
| 38 | 0.21% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 13418` |
| 39 | 0.21% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 40 | 0.20% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 41 | 0.20% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4660` |
| 42 | 0.20% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 43 | 0.19% | `net.minecraft.world.entity.LivingEntity.refreshDirtyAttributes() line: 1334` |
| 44 | 0.18% | `net.minecraft.world.item.enchantment.EnchantmentHelper.runIterationOnItem(ItemStack, EquipmentSlot, LivingEntity, EnchantmentHelper$EnchantmentInSlotVisitor) line: 144` |
| 45 | 0.18% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8120` |
| 46 | 0.17% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12856` |
| 47 | 0.17% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 48 | 0.17% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 324` |
| 49 | 0.17% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |
| 50 | 0.16% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 51 | 0.16% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 52 | 0.16% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8429` |
| 53 | 0.15% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 54 | 0.15% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 55 | 0.15% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 56 | 0.15% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 230` |
| 57 | 0.15% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getVisible(int) line: 412` |
| 58 | 0.14% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$hasPlayers() line: 1347` |
| 59 | 0.13% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.NewChunkHolder.getChunkStatus() line: 1112` |
| 60 | 0.13% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 521` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 61.42% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2614` |
| 2 | 1.04% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 3 | 0.89% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 4 | 0.83% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 0.66% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12871` |
| 6 | 0.63% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 7 | 0.63% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 8 | 0.62% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 9 | 0.59% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 10 | 0.57% | `net.minecraft.world.entity.LivingEntity.pushEntities()` |
| 11 | 0.50% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 12 | 0.49% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 13 | 0.48% | `java.util.HashMap.get(Object) line: 565` |
| 14 | 0.48% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19343` |
| 15 | 0.47% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 16 | 0.44% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12856` |
| 17 | 0.44% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12777` |
| 18 | 0.43% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 19 | 0.42% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 20 | 0.42% | `net.minecraft.world.entity.Entity.push(double, double, double, Entity) line: 2515` |
| 21 | 0.41% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 22 | 0.41% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 23 | 0.34% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 24 | 0.33% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 25 | 0.29% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 17423` |
| 26 | 0.27% | `net.minecraft.world.entity.Entity.checkSupportingBlock(boolean, Vec3) line: 1128` |
| 27 | 0.27% | `net.minecraft.world.level.Level.getEntitiesOfClass(Class, AABB, Predicate)` |
| 28 | 0.26% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 12947` |
| 29 | 0.25% | `net.minecraft.core.component.PatchedDataComponentMap.get(DataComponentType) line: 59` |
| 30 | 0.25% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |

GC pauses: 0, total 0 ms

