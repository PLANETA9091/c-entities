# JVM hotspots (JFR ExecutionSample)

Samples: 13429

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.70% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 2 | 4.58% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 3 | 3.28% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1286` |
| 4 | 2.90% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 160` |
| 5 | 2.81% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 6 | 2.60% | `net.minecraft.world.entity.Entity.commonTick() line: 877` |
| 7 | 2.47% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 8 | 2.26% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 9 | 2.26% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 10 | 1.82% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 11 | 1.81% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 12 | 1.69% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 13 | 1.47% | `java.util.EnumMap.get(Object) line: 248` |
| 14 | 1.39% | `net.minecraft.server.level.ServerLevel.moonrise$midTickTasks() line: 357` |
| 15 | 1.37% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 16 | 1.36% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$clearPlayers() line: 1336` |
| 17 | 1.18% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 18 | 1.17% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 19 | 1.10% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 20 | 1.09% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 77` |
| 21 | 1.08% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1843` |
| 22 | 1.06% | `net.minecraft.world.entity.item.ItemEntity.getItem() line: 513` |
| 23 | 1.04% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 24 | 1.01% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 25 | 0.98% | `net.minecraft.core.Vec3i.getY() line: 67` |
| 26 | 0.95% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 27 | 0.90% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 697` |
| 28 | 0.74% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 29 | 0.70% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 30 | 0.69% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 31 | 0.68% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 32 | 0.66% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 33 | 0.66% | `net.minecraft.world.entity.Entity.moonrise$getTrackedEntity() line: 542` |
| 34 | 0.66% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 87` |
| 35 | 0.62% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1867` |
| 36 | 0.60% | `net.minecraft.world.entity.Entity.updateFluidInteraction() line: 2218` |
| 37 | 0.60% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 71` |
| 38 | 0.54% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 39 | 0.51% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 40 | 0.48% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.clear() line: 495` |
| 41 | 0.45% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 42 | 0.40% | `java.util.ArrayDeque.size() line: 647` |
| 43 | 0.39% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 44 | 0.38% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 150` |
| 45 | 0.38% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 89` |
| 46 | 0.37% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 47 | 0.36% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1424` |
| 48 | 0.36% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1416` |
| 49 | 0.35% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.isEmpty() line: 477` |
| 50 | 0.33% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 51 | 0.32% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 155` |
| 52 | 0.30% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 53 | 0.29% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 54 | 0.29% | `ca.spottedleaf.moonrise.common.list.IteratorSafeOrderedReferenceSet$BaseIterator.hasNext() line: 283` |
| 55 | 0.28% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 56 | 0.28% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 57 | 0.27% | `java.util.Arrays.fill(Object[], int, int, Object) line: 3450` |
| 58 | 0.27% | `net.minecraft.util.SimpleBitStorage.get(int) line: 348` |
| 59 | 0.26% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5081` |
| 60 | 0.26% | `net.minecraft.world.entity.Entity.commonTick() line: 887` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.43% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.applyAndClear(Entity) line: 54` |
| 2 | 5.70% | `net.minecraft.server.level.ServerLevel.tick(BooleanSupplier) line: 896` |
| 3 | 5.08% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 4 | 4.96% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1110` |
| 5 | 3.63% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1107` |
| 6 | 2.88% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1411` |
| 7 | 2.54% | `net.minecraft.world.entity.Entity.setOldPos() line: 2401` |
| 8 | 2.47% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 9 | 2.20% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 179` |
| 10 | 2.17% | `net.minecraft.world.entity.Entity.applyGravity() line: 2091` |
| 11 | 2.01% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 12 | 1.97% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks(List) line: 1476` |
| 13 | 1.67% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 14 | 1.39% | `net.minecraft.world.level.Level.guardEntityTick(Consumer, Entity) line: 1532` |
| 15 | 1.37% | `net.minecraft.world.entity.Entity.setSwimming(boolean) line: 3804` |
| 16 | 1.30% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1275` |
| 17 | 1.26% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 146` |
| 18 | 1.20% | `net.minecraft.world.entity.Entity.getOnPosLegacy() line: 1563` |
| 19 | 1.09% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 20 | 1.04% | `net.minecraft.server.level.ServerChunkCache.tickChunks(ProfilerFiller) line: 567` |
| 21 | 0.96% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 22 | 0.94% | `net.minecraft.world.level.LevelHeightAccessor.isInsideBuildHeight(BlockPos) line: 28` |
| 23 | 0.92% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 24 | 0.91% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 178` |
| 25 | 0.77% | `net.minecraft.world.entity.Entity.updateFluidInteraction() line: 2218` |
| 26 | 0.74% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1414` |
| 27 | 0.71% | `java.util.ArrayList.toArray() line: 370` |
| 28 | 0.68% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 904` |
| 29 | 0.66% | `net.minecraft.world.level.Level.moonrise$getHardCollidingEntities(Entity, AABB, Predicate) line: 234` |
| 30 | 0.66% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1103` |

GC pauses: 0, total 0 ms

