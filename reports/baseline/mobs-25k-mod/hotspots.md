# JVM hotspots (JFR ExecutionSample)

Samples: 58264

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 58.69% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4645` |
| 2 | 7.66% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4717` |
| 3 | 2.17% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4644` |
| 4 | 1.55% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4627` |
| 5 | 1.14% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4659` |
| 6 | 0.65% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 0.41% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 8 | 0.40% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 9 | 0.37% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 10 | 0.35% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4677` |
| 11 | 0.33% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 12 | 0.30% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 13 | 0.28% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 14 | 0.28% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18198` |
| 15 | 0.26% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12718` |
| 16 | 0.26% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4626` |
| 17 | 0.26% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 18 | 0.24% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4635` |
| 19 | 0.23% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12371` |
| 20 | 0.23% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 21 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 22 | 0.21% | `java.util.EnumMap.get(Object) line: 248` |
| 23 | 0.21% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12549` |
| 24 | 0.19% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 25 | 0.19% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 26 | 0.19% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 27 | 0.17% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 28 | 0.17% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8121` |
| 29 | 0.17% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 30 | 0.16% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 31 | 0.16% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 13358` |
| 32 | 0.15% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 33 | 0.15% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 34 | 0.14% | `dev.planeta9091.centities.CeHooks.tickEffectsNoOp(LivingEntity) line: 19110` |
| 35 | 0.14% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 36 | 0.13% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 230` |
| 37 | 0.12% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 38 | 0.11% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8510` |
| 39 | 0.11% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 40 | 0.11% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2589` |
| 41 | 0.11% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 42 | 0.11% | `net.minecraft.core.Holder$Reference.is(TagKey) line: 195` |
| 43 | 0.11% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |
| 44 | 0.11% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 45 | 0.10% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 46 | 0.10% | `dev.planeta9091.centities.CeHooks.stepOnIsNoOp(Block) line: 8096` |
| 47 | 0.10% | `net.minecraft.world.item.enchantment.Enchantment.entityContext(ServerLevel, int, Entity, Vec3) line: 509` |
| 48 | 0.10% | `java.util.HashMap.getNode(Object) line: 586` |
| 49 | 0.10% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8430` |
| 50 | 0.10% | `net.minecraft.core.Holder$Reference.boundTags() line: 186` |
| 51 | 0.09% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8513` |
| 52 | 0.09% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4643` |
| 53 | 0.09% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 54 | 0.09% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 55 | 0.09% | `dev.planeta9091.centities.CeHooks.aiShadowPeek(Object) line: 12398` |
| 56 | 0.09% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4497` |
| 57 | 0.09% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8184` |
| 58 | 0.09% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 228` |
| 59 | 0.09% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12796` |
| 60 | 0.09% | `java.lang.String.hashCode() line: 2430` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 72.36% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2589` |
| 2 | 0.85% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 3 | 0.57% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 4 | 0.57% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 5 | 0.56% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 6 | 0.43% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 7 | 0.39% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 8 | 0.38% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 9 | 0.37% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 10 | 0.35% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12796` |
| 11 | 0.34% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 12 | 0.34% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18508` |
| 13 | 0.32% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12717` |
| 14 | 0.32% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12811` |
| 15 | 0.31% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 16 | 0.28% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 17 | 0.28% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 18 | 0.27% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 12887` |
| 19 | 0.27% | `com.google.common.collect.Sets$3.isEmpty() line: 1060` |
| 20 | 0.24% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 21 | 0.24% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 22 | 0.24% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 23 | 0.23% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 24 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 25 | 0.20% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |
| 26 | 0.20% | `net.minecraft.world.entity.Entity.checkSupportingBlock(boolean, Vec3) line: 1128` |
| 27 | 0.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 28 | 0.18% | `net.minecraft.world.entity.LivingEntity.tickEffects()` |
| 29 | 0.17% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getAtIndexAcquire(ConcurrentChainedLong2ReferenceHashTable$TableEntry[], int) line: 187` |
| 30 | 0.17% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |

GC pauses: 0, total 0 ms

