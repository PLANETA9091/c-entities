# JVM hotspots (JFR ExecutionSample)

Samples: 27106

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 46.60% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4636` |
| 2 | 7.88% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4708` |
| 3 | 1.29% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4619` |
| 4 | 0.96% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 0.86% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 6 | 0.74% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4626` |
| 7 | 0.64% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 8 | 0.63% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 9 | 0.63% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 10 | 0.59% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 11 | 0.54% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 12 | 0.50% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 13 | 0.48% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17830` |
| 14 | 0.48% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4635` |
| 15 | 0.46% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12350` |
| 16 | 0.37% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4618` |
| 17 | 0.37% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 18 | 0.35% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 19 | 0.35% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8136` |
| 20 | 0.33% | `dev.planeta9091.centities.CeHooks.mobBlockEffectsNoOp(Entity) line: 8073` |
| 21 | 0.32% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12181` |
| 22 | 0.32% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12003` |
| 23 | 0.28% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4617` |
| 24 | 0.28% | `dev.planeta9091.centities.CeHooks.pushDispatch(Entity) line: 6172` |
| 25 | 0.27% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 26 | 0.27% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 27 | 0.27% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 28 | 0.26% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 29 | 0.26% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 30 | 0.25% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 31 | 0.25% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 32 | 0.24% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 12990` |
| 33 | 0.24% | `net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal.updateVisited() line: 148` |
| 34 | 0.23% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 35 | 0.23% | `dev.planeta9091.centities.CeHooks.aiShadowPeek(Object) line: 12030` |
| 36 | 0.23% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12428` |
| 37 | 0.22% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8382` |
| 38 | 0.21% | `java.util.HashMap.getNode(Object) line: 586` |
| 39 | 0.20% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 40 | 0.19% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 41 | 0.19% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 42 | 0.19% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$hasPlayers() line: 1347` |
| 43 | 0.19% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 44 | 0.19% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16492` |
| 45 | 0.18% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11742` |
| 46 | 0.18% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1710` |
| 47 | 0.18% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 48 | 0.18% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 49 | 0.18% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 230` |
| 50 | 0.17% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 51 | 0.17% | `java.lang.ThreadLocal$ThreadLocalMap.getEntry(ThreadLocal) line: 486` |
| 52 | 0.17% | `java.util.EnumMap.get(Object) line: 248` |
| 53 | 0.16% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 54 | 0.15% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 55 | 0.15% | `dev.planeta9091.centities.CeHooks.tickEffectsNoOp(LivingEntity) line: 18742` |
| 56 | 0.15% | `net.minecraft.world.entity.LivingEntity.collectEquipmentChanges(Map) line: 3597` |
| 57 | 0.15% | `it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.get(Object) line: 323` |
| 58 | 0.15% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getHardCollidingEntities(Entity, AABB, List, Predicate) line: 638` |
| 59 | 0.14% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 60 | 0.14% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 58.06% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2580` |
| 2 | 1.22% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 3 | 0.93% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 4 | 0.91% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 5 | 0.90% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 6 | 0.76% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks()` |
| 7 | 0.74% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 8 | 0.68% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 9 | 0.66% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12428` |
| 10 | 0.64% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12443` |
| 11 | 0.59% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 12 | 0.58% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 13 | 0.56% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18140` |
| 14 | 0.52% | `java.util.ArrayList.grow(int) line: 238` |
| 15 | 0.49% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 12349` |
| 16 | 0.48% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 17 | 0.44% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 18 | 0.42% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 12519` |
| 19 | 0.39% | `net.minecraft.world.entity.LivingEntity.pushEntities()` |
| 20 | 0.38% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 21 | 0.37% | `net.minecraft.world.entity.ai.goal.WrappedGoal.canUse() line: 22` |
| 22 | 0.35% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 23 | 0.31% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12165` |
| 24 | 0.31% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |
| 25 | 0.30% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8383` |
| 26 | 0.30% | `net.minecraft.world.entity.Entity.checkSupportingBlock(boolean, Vec3) line: 1128` |
| 27 | 0.28% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 28 | 0.27% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 29 | 0.26% | `java.lang.ThreadLocal.get(Thread) line: 186` |
| 30 | 0.25% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |

GC pauses: 0, total 0 ms

