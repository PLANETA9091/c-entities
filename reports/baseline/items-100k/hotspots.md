# JVM hotspots (JFR ExecutionSample)

Samples: 20279

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.26% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 2 | 7.07% | `java.util.HashMap.getNode(Object) line: 586` |
| 3 | 6.63% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 4.82% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 5 | 3.95% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 6 | 3.35% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 7 | 1.91% | `java.util.EnumMap.get(Object) line: 248` |
| 8 | 1.91% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 9 | 1.89% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 10 | 1.61% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 11 | 1.52% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 12 | 1.49% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 13 | 1.25% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 14 | 1.21% | `net.minecraft.core.Vec3i.getY() line: 67` |
| 15 | 1.15% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 77` |
| 16 | 1.14% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 17 | 1.13% | `net.minecraft.world.entity.Entity.moonrise$getTrackedEntity() line: 542` |
| 18 | 1.05% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 19 | 1.05% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 20 | 0.93% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 21 | 0.92% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 22 | 0.90% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 23 | 0.90% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 24 | 0.89% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 697` |
| 25 | 0.83% | `net.minecraft.world.entity.item.ItemEntity.getItem() line: 513` |
| 26 | 0.81% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 27 | 0.73% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 28 | 0.72% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 29 | 0.69% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 30 | 0.65% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1843` |
| 31 | 0.60% | `net.minecraft.server.level.ServerChunkCache.pollTask() line: 449` |
| 32 | 0.55% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.clear() line: 495` |
| 33 | 0.52% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 34 | 0.49% | `net.minecraft.world.entity.Entity.updateFluidInteraction() line: 2218` |
| 35 | 0.48% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 150` |
| 36 | 0.48% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 37 | 0.44% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$clearPlayers() line: 1336` |
| 38 | 0.41% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 39 | 0.41% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 40 | 0.38% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1867` |
| 41 | 0.38% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1424` |
| 42 | 0.37% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 89` |
| 43 | 0.36% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 44 | 0.36% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1416` |
| 45 | 0.36% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1414` |
| 46 | 0.36% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 47 | 0.35% | `net.minecraft.world.entity.Entity.getUUID() line: 4506` |
| 48 | 0.31% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1845` |
| 49 | 0.31% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 50 | 0.29% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 51 | 0.28% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 52 | 0.27% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 71` |
| 53 | 0.26% | `net.minecraft.core.component.DataComponentHolder.get(DataComponentType) line: 11` |
| 54 | 0.25% | `java.util.ArrayDeque.size() line: 647` |
| 55 | 0.25% | `net.minecraft.util.SimpleBitStorage.get(int) line: 348` |
| 56 | 0.25% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 57 | 0.25% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 58 | 0.24% | `ca.spottedleaf.moonrise.common.list.IteratorSafeOrderedReferenceSet$BaseIterator.hasNext() line: 283` |
| 59 | 0.24% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5081` |
| 60 | 0.23% | `it.unimi.dsi.fastutil.objects.ObjectArrayList$1.next() line: 853` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.26% | `net.minecraft.server.level.ServerLevel.tick(BooleanSupplier) line: 896` |
| 2 | 7.05% | `java.util.HashMap.containsKey(Object) line: 603` |
| 3 | 6.63% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 6.41% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.applyAndClear(Entity) line: 54` |
| 5 | 4.31% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1107` |
| 6 | 4.26% | `net.minecraft.world.entity.Entity.setOldPos() line: 2401` |
| 7 | 3.80% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 8 | 2.70% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1110` |
| 9 | 2.13% | `net.minecraft.world.entity.Entity.applyGravity() line: 2091` |
| 10 | 1.92% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 11 | 1.63% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 179` |
| 12 | 1.39% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks(List) line: 1476` |
| 13 | 1.22% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 14 | 1.21% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 15 | 1.17% | `net.minecraft.world.level.LevelHeightAccessor.isInsideBuildHeight(BlockPos) line: 28` |
| 16 | 1.14% | `net.minecraft.world.entity.Entity.setSwimming(boolean) line: 3804` |
| 17 | 1.13% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1103` |
| 18 | 1.07% | `net.minecraft.world.entity.Entity.getOnPosLegacy() line: 1563` |
| 19 | 0.95% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 146` |
| 20 | 0.90% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 87` |
| 21 | 0.83% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1414` |
| 22 | 0.77% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 23 | 0.77% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 178` |
| 24 | 0.77% | `net.minecraft.world.entity.Entity.updateFluidInteraction() line: 2218` |
| 25 | 0.76% | `java.util.ArrayList.toArray() line: 370` |
| 26 | 0.74% | `net.minecraft.world.level.Level.guardEntityTick(Consumer, Entity) line: 1523` |
| 27 | 0.73% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 28 | 0.71% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 77` |
| 29 | 0.60% | `net.minecraft.server.MinecraftServer.tickMidTickTasks() line: 449` |
| 30 | 0.58% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |

GC pauses: 0, total 0 ms

