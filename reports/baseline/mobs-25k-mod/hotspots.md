# JVM hotspots (JFR ExecutionSample)

Samples: 71498

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 65.48% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4388` |
| 2 | 6.55% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4460` |
| 3 | 1.31% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4402` |
| 4 | 1.07% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4387` |
| 5 | 1.04% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4371` |
| 6 | 0.44% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4370` |
| 7 | 0.41% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 8 | 0.40% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 9 | 0.34% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 10 | 0.34% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2336` |
| 11 | 0.26% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 12 | 0.26% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 13 | 0.26% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 14 | 0.25% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4386` |
| 15 | 0.25% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17009` |
| 16 | 0.23% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4369` |
| 17 | 0.22% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 18 | 0.22% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 19 | 0.19% | `java.util.HashMap.getNode(Object) line: 586` |
| 20 | 0.18% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 21 | 0.18% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 22 | 0.18% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 23 | 0.17% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 24 | 0.17% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 25 | 0.17% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 11923` |
| 26 | 0.16% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 27 | 0.14% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 11576` |
| 28 | 0.14% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 29 | 0.13% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 7695` |
| 30 | 0.13% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 31 | 0.13% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 32 | 0.13% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4420` |
| 33 | 0.12% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4378` |
| 34 | 0.12% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 11754` |
| 35 | 0.12% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 36 | 0.11% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 37 | 0.11% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 38 | 0.11% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 39 | 0.11% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 40 | 0.11% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 41 | 0.11% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 7758` |
| 42 | 0.10% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 230` |
| 43 | 0.10% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 44 | 0.10% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 45 | 0.10% | `dev.planeta9091.centities.CeHooks.pushDispatch(Entity) line: 5921` |
| 46 | 0.10% | `java.lang.ref.Reference.refersToImpl(Object) line: 391` |
| 47 | 0.10% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 48 | 0.09% | `net.minecraft.core.component.DataComponentPatch.getFromPatchAndPrototype(Reference2ObjectMap, DataComponentGetter, DataComponentType) line: 167` |
| 49 | 0.09% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |
| 50 | 0.09% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 51 | 0.09% | `java.util.EnumMap.get(Object) line: 248` |
| 52 | 0.09% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8084` |
| 53 | 0.08% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 54 | 0.08% | `net.minecraft.core.Holder$Reference.is(TagKey) line: 195` |
| 55 | 0.08% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 56 | 0.08% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 57 | 0.08% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 58 | 0.08% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 12546` |
| 59 | 0.08% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8004` |
| 60 | 0.08% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15729` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 76.72% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2336` |
| 2 | 0.59% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 3 | 0.41% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 4 | 0.40% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 0.37% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 6 | 0.37% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 7 | 0.36% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 8 | 0.35% | `net.minecraft.world.level.Level.getEntitiesOfClass(Class, AABB, Predicate)` |
| 9 | 0.34% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 10 | 0.28% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 11 | 0.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17287` |
| 12 | 0.26% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 13 | 0.26% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 14 | 0.26% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12016` |
| 15 | 0.25% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 16 | 0.23% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 17 | 0.23% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12001` |
| 18 | 0.22% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 19 | 0.22% | `net.minecraft.world.entity.LivingEntity.pushEntities()` |
| 20 | 0.22% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 11922` |
| 21 | 0.21% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 22 | 0.20% | `java.util.HashMap.get(Object) line: 565` |
| 23 | 0.18% | `com.google.common.collect.Sets$3.isEmpty() line: 1060` |
| 24 | 0.18% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 25 | 0.17% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 26 | 0.16% | `it.unimi.dsi.fastutil.objects.ReferenceCollections$UnmodifiableCollection.contains(Object) line: 344` |
| 27 | 0.16% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 12092` |
| 28 | 0.16% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 29 | 0.15% | `net.minecraft.world.entity.Entity.push(double, double, double, Entity) line: 2515` |
| 30 | 0.14% | `com.google.common.collect.RegularImmutableMap.get(Object) line: 262` |

GC pauses: 0, total 0 ms

