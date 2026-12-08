# JVM hotspots (JFR ExecutionSample)

Samples: 16417

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.64% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 2 | 4.99% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 3 | 4.31% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 4 | 3.66% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.60% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1286` |
| 6 | 2.50% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 160` |
| 7 | 2.49% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 8 | 2.29% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 9 | 2.24% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 10 | 1.92% | `java.util.EnumMap.get(Object) line: 248` |
| 11 | 1.57% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 12 | 1.51% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 13 | 1.49% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 1.42% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$clearPlayers() line: 1336` |
| 15 | 1.35% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 16 | 1.31% | `net.minecraft.core.Vec3i.getY() line: 67` |
| 17 | 1.27% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 77` |
| 18 | 1.20% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 19 | 1.11% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 20 | 1.11% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 21 | 1.10% | `net.minecraft.server.level.ServerLevel.moonrise$midTickTasks() line: 357` |
| 22 | 1.10% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 23 | 1.06% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 24 | 1.01% | `net.minecraft.world.entity.item.ItemEntity.getItem() line: 513` |
| 25 | 0.95% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 26 | 0.75% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 697` |
| 27 | 0.72% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 87` |
| 28 | 0.68% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 29 | 0.66% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1843` |
| 30 | 0.64% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 31 | 0.56% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.clear() line: 495` |
| 32 | 0.51% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 71` |
| 33 | 0.48% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 34 | 0.48% | `net.minecraft.world.entity.Entity.updateFluidInteraction() line: 2218` |
| 35 | 0.46% | `net.minecraft.world.entity.Entity.moonrise$getTrackedEntity() line: 542` |
| 36 | 0.45% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 37 | 0.44% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 38 | 0.41% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 89` |
| 39 | 0.41% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1867` |
| 40 | 0.40% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 41 | 0.40% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1424` |
| 42 | 0.35% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 43 | 0.34% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 44 | 0.33% | `ca.spottedleaf.moonrise.common.list.IteratorSafeOrderedReferenceSet$BaseIterator.hasNext() line: 283` |
| 45 | 0.33% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 46 | 0.32% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 150` |
| 47 | 0.29% | `java.util.ArrayDeque.size() line: 647` |
| 48 | 0.29% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.isEmpty() line: 477` |
| 49 | 0.29% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 50 | 0.29% | `net.minecraft.core.component.DataComponentHolder.get(DataComponentType) line: 11` |
| 51 | 0.28% | `net.minecraft.world.item.ItemStack.isEmpty() line: 335` |
| 52 | 0.27% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1845` |
| 53 | 0.27% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 54 | 0.26% | `net.minecraft.world.entity.Entity.commonTick() line: 877` |
| 55 | 0.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 56 | 0.26% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 57 | 0.25% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 58 | 0.25% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 59 | 0.25% | `it.unimi.dsi.fastutil.objects.ObjectArrayList.addAll(int, Collection) line: 762` |
| 60 | 0.25% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2410` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.64% | `net.minecraft.server.level.ServerLevel.tick(BooleanSupplier) line: 896` |
| 2 | 7.00% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.applyAndClear(Entity) line: 54` |
| 3 | 5.40% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1110` |
| 4 | 4.78% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 5 | 4.68% | `net.minecraft.world.entity.Entity.setOldPos() line: 2401` |
| 6 | 3.66% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 2.83% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1107` |
| 8 | 2.25% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 9 | 2.00% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 179` |
| 10 | 1.94% | `net.minecraft.world.entity.Entity.applyGravity() line: 2091` |
| 11 | 1.46% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks(List) line: 1476` |
| 12 | 1.45% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 13 | 1.39% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1275` |
| 14 | 1.29% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 15 | 1.24% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 146` |
| 16 | 1.22% | `net.minecraft.world.level.LevelHeightAccessor.isInsideBuildHeight(BlockPos) line: 28` |
| 17 | 1.21% | `net.minecraft.world.entity.Entity.setSwimming(boolean) line: 3804` |
| 18 | 1.15% | `net.minecraft.server.level.ServerChunkCache.tickChunks(ProfilerFiller) line: 567` |
| 19 | 1.10% | `net.minecraft.world.level.Level.guardEntityTick(Consumer, Entity) line: 1532` |
| 20 | 1.08% | `net.minecraft.world.entity.Entity.getOnPosLegacy() line: 1563` |
| 21 | 1.04% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 22 | 0.74% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 178` |
| 23 | 0.71% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1414` |
| 24 | 0.71% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 25 | 0.68% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 26 | 0.66% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 27 | 0.66% | `java.util.ArrayList.toArray() line: 370` |
| 28 | 0.66% | `net.minecraft.world.entity.Entity.updateFluidInteraction() line: 2218` |
| 29 | 0.63% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 77` |
| 30 | 0.62% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil.getCollisionsForBlocksOrWorldBorder(Level, Entity, AABB, List, List, int, BiPredicate) line: 1998` |

GC pauses: 0, total 0 ms

