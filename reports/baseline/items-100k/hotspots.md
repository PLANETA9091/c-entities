# JVM hotspots (JFR ExecutionSample)

Samples: 13802

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.53% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 2 | 4.70% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 3 | 3.28% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 160` |
| 4 | 3.07% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1286` |
| 5 | 2.89% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 6 | 2.59% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 7 | 2.51% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 8 | 2.47% | `net.minecraft.world.entity.Entity.commonTick() line: 877` |
| 9 | 2.18% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 10 | 1.94% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 11 | 1.81% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 12 | 1.66% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 13 | 1.63% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$clearPlayers() line: 1336` |
| 14 | 1.63% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 15 | 1.50% | `java.util.EnumMap.get(Object) line: 248` |
| 16 | 1.26% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 17 | 1.22% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 18 | 1.22% | `net.minecraft.server.level.ServerLevel.moonrise$midTickTasks() line: 357` |
| 19 | 1.19% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 20 | 1.10% | `net.minecraft.core.Vec3i.getY() line: 67` |
| 21 | 1.08% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 22 | 0.96% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 77` |
| 23 | 0.94% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 24 | 0.94% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 25 | 0.91% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 697` |
| 26 | 0.88% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 27 | 0.82% | `net.minecraft.world.entity.item.ItemEntity.getItem() line: 513` |
| 28 | 0.75% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1843` |
| 29 | 0.70% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 87` |
| 30 | 0.67% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 31 | 0.66% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 32 | 0.64% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 33 | 0.63% | `net.minecraft.world.entity.Entity.moonrise$getTrackedEntity() line: 542` |
| 34 | 0.59% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 71` |
| 35 | 0.56% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 36 | 0.53% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 37 | 0.47% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1867` |
| 38 | 0.46% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 39 | 0.44% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1424` |
| 40 | 0.43% | `net.minecraft.world.entity.Entity.updateFluidInteraction() line: 2218` |
| 41 | 0.43% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 42 | 0.39% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 43 | 0.37% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.clear() line: 495` |
| 44 | 0.36% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 45 | 0.36% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 46 | 0.35% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 89` |
| 47 | 0.33% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1416` |
| 48 | 0.32% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 49 | 0.31% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 50 | 0.31% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 51 | 0.30% | `net.minecraft.util.SimpleBitStorage.get(int) line: 348` |
| 52 | 0.30% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 53 | 0.29% | `java.util.ArrayDeque.size() line: 647` |
| 54 | 0.29% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 55 | 0.29% | `it.unimi.dsi.fastutil.objects.ObjectArrayList$1.next() line: 853` |
| 56 | 0.28% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 239` |
| 57 | 0.28% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 155` |
| 58 | 0.27% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 59 | 0.27% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1845` |
| 60 | 0.25% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.isEmpty() line: 477` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.46% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.applyAndClear(Entity) line: 54` |
| 2 | 5.53% | `net.minecraft.server.level.ServerLevel.tick(BooleanSupplier) line: 896` |
| 3 | 5.48% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 4 | 5.01% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1110` |
| 5 | 3.38% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1107` |
| 6 | 2.65% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1411` |
| 7 | 2.51% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 8 | 2.42% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 179` |
| 9 | 2.40% | `net.minecraft.world.entity.Entity.setOldPos() line: 2401` |
| 10 | 2.25% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 11 | 2.20% | `net.minecraft.world.entity.Entity.applyGravity() line: 2091` |
| 12 | 1.63% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 13 | 1.59% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1275` |
| 14 | 1.58% | `net.minecraft.world.entity.Entity.setSharedFlagOnFire(boolean) line: 970` |
| 15 | 1.54% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks(List) line: 1476` |
| 16 | 1.28% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 178` |
| 17 | 1.25% | `net.minecraft.world.entity.Entity.getOnPosLegacy() line: 1563` |
| 18 | 1.22% | `net.minecraft.world.level.Level.guardEntityTick(Consumer, Entity) line: 1532` |
| 19 | 1.15% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 20 | 1.05% | `net.minecraft.server.level.ServerChunkCache.tickChunks(ProfilerFiller) line: 567` |
| 21 | 1.03% | `net.minecraft.world.level.LevelHeightAccessor.isInsideBuildHeight(BlockPos) line: 28` |
| 22 | 0.96% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 23 | 0.93% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 146` |
| 24 | 0.87% | `java.util.ArrayList.toArray() line: 370` |
| 25 | 0.80% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1414` |
| 26 | 0.70% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 27 | 0.68% | `net.minecraft.world.entity.Entity.updateFluidInteraction() line: 2218` |
| 28 | 0.66% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 904` |
| 29 | 0.63% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1103` |
| 30 | 0.62% | `net.minecraft.world.level.Level.moonrise$getHardCollidingEntities(Entity, AABB, Predicate) line: 234` |

GC pauses: 0, total 0 ms

