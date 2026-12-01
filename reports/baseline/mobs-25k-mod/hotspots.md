# JVM hotspots (JFR ExecutionSample)

Samples: 62709

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 60.68% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4636` |
| 2 | 7.05% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4708` |
| 3 | 2.25% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4635` |
| 4 | 1.30% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4618` |
| 5 | 1.12% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4650` |
| 6 | 0.94% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getNextAcquire() line: 1837` |
| 7 | 0.58% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 8 | 0.44% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 9 | 0.34% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 0.33% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4668` |
| 11 | 0.32% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 12 | 0.32% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 13 | 0.31% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 14 | 0.30% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 15 | 0.28% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4617` |
| 16 | 0.27% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17809` |
| 17 | 0.25% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 18 | 0.24% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4626` |
| 19 | 0.24% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 11989` |
| 20 | 0.23% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12336` |
| 21 | 0.22% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 22 | 0.21% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 23 | 0.18% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2580` |
| 24 | 0.18% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 25 | 0.18% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 26 | 0.17% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 27 | 0.17% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12167` |
| 28 | 0.16% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 29 | 0.15% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 30 | 0.15% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 31 | 0.14% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 32 | 0.13% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8064` |
| 33 | 0.13% | `java.util.EnumMap.get(Object) line: 248` |
| 34 | 0.13% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getHardCollidingEntities(Entity, AABB, List, Predicate) line: 638` |
| 35 | 0.12% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 36 | 0.11% | `dev.planeta9091.centities.CeHooks.tickEffectsNoOp(LivingEntity) line: 18721` |
| 37 | 0.11% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8127` |
| 38 | 0.11% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 39 | 0.10% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 40 | 0.10% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 41 | 0.10% | `java.lang.ref.Reference.refersToImpl(Object) line: 391` |
| 42 | 0.10% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 43 | 0.10% | `java.lang.Enum.ordinal() line: 128` |
| 44 | 0.10% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 45 | 0.10% | `net.minecraft.core.Holder$Reference.is(TagKey) line: 195` |
| 46 | 0.10% | `dev.planeta9091.centities.CeHooks.pfcCached(ServerLevel, BlockPos) line: 14794` |
| 47 | 0.09% | `java.util.HashMap.getNode(Object) line: 586` |
| 48 | 0.09% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11728` |
| 49 | 0.09% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4634` |
| 50 | 0.09% | `java.lang.ThreadLocal$ThreadLocalMap.getEntry(ThreadLocal) line: 486` |
| 51 | 0.09% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8453` |
| 52 | 0.09% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 53 | 0.09% | `net.minecraft.world.item.enchantment.Enchantment.entityContext(ServerLevel, int, Entity, Vec3) line: 509` |
| 54 | 0.09% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 55 | 0.08% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 56 | 0.08% | `java.util.AbstractMap$SimpleImmutableEntry.getKey() line: 774` |
| 57 | 0.08% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 58 | 0.08% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 59 | 0.08% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |
| 60 | 0.08% | `org.spigotmc.WatchdogThread.run() line: 72` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 73.50% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2580` |
| 2 | 0.94% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 247` |
| 3 | 0.53% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 4 | 0.52% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 5 | 0.46% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 6 | 0.45% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 7 | 0.34% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 8 | 0.34% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 9 | 0.33% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 10 | 0.32% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12414` |
| 11 | 0.32% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12429` |
| 12 | 0.31% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 13 | 0.31% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18119` |
| 14 | 0.31% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12335` |
| 15 | 0.30% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 16 | 0.30% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 17 | 0.28% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 18 | 0.26% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 19 | 0.25% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 20 | 0.23% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 21 | 0.22% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 12505` |
| 22 | 0.21% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 23 | 0.20% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 24 | 0.19% | `net.minecraft.world.level.Level.getEntitiesOfClass(Class, AABB, Predicate)` |
| 25 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 26 | 0.18% | `net.minecraft.world.level.Level.moonrise$getHardCollidingEntities(Entity, AABB, Predicate) line: 234` |
| 27 | 0.18% | `net.minecraft.world.entity.Entity.checkSupportingBlock(boolean, Vec3) line: 1128` |
| 28 | 0.17% | `dev.planeta9091.centities.CeHooks.stepOnIsNoOp(Block) line: 8039` |
| 29 | 0.16% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 30 | 0.16% | `com.google.common.collect.Sets$3.isEmpty() line: 1060` |

GC pauses: 0, total 0 ms

