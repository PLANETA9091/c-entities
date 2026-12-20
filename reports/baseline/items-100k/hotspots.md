# JVM hotspots (JFR ExecutionSample)

Samples: 18737

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 9.83% | `java.util.HashMap.getNode(Object) line: 586` |
| 2 | 8.46% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 3 | 5.32% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.18% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 5 | 2.63% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 6 | 2.55% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 7 | 1.81% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1286` |
| 8 | 1.53% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.48% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 10 | 1.43% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 11 | 1.26% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 12 | 1.15% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 13 | 1.04% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 14 | 1.00% | `net.minecraft.world.entity.item.ItemEntity.getItem() line: 513` |
| 15 | 0.98% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 16 | 0.96% | `net.minecraft.core.Vec3i.getY() line: 67` |
| 17 | 0.88% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 18 | 0.81% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 77` |
| 19 | 0.81% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 697` |
| 20 | 0.74% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1845` |
| 21 | 0.74% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 22 | 0.72% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 23 | 0.71% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 24 | 0.70% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 25 | 0.70% | `net.minecraft.util.SimpleBitStorage.get(int) line: 350` |
| 26 | 0.65% | `java.util.EnumMap.get(Object) line: 248` |
| 27 | 0.65% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 150` |
| 28 | 0.65% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 29 | 0.64% | `net.minecraft.world.item.ItemStack.canBeHurtBy(DamageSource) line: 1366` |
| 30 | 0.62% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 31 | 0.61% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1843` |
| 32 | 0.58% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 33 | 0.54% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 71` |
| 34 | 0.53% | `net.minecraft.world.entity.Entity.commonTick() line: 877` |
| 35 | 0.52% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 36 | 0.50% | `net.minecraft.world.entity.Entity.updateFluidInteraction() line: 2218` |
| 37 | 0.46% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 38 | 0.44% | `net.minecraft.world.entity.Entity.moonrise$getTrackedEntity() line: 542` |
| 39 | 0.42% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 40 | 0.42% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 41 | 0.41% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 89` |
| 42 | 0.40% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 43 | 0.40% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1424` |
| 44 | 0.39% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5081` |
| 45 | 0.35% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$clearPlayers() line: 1336` |
| 46 | 0.34% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 47 | 0.34% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 48 | 0.34% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 49 | 0.34% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 50 | 0.33% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 51 | 0.30% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 52 | 0.29% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 53 | 0.29% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getHardCollidingEntities(Entity, AABB, List, Predicate) line: 638` |
| 54 | 0.28% | `net.minecraft.world.level.chunk.ChunkAccess.getSectionIndexFromSectionY(int) line: 535` |
| 55 | 0.27% | `net.minecraft.util.SimpleBitStorage.get(int) line: 346` |
| 56 | 0.26% | `java.util.ArrayList$Itr.next() line: 1058` |
| 57 | 0.24% | `net.minecraft.world.level.chunk.LevelChunkSection.hasFluid() line: 177` |
| 58 | 0.23% | `net.minecraft.world.item.ItemStack.isEmpty() line: 335` |
| 59 | 0.23% | `java.lang.Double.isFinite(double) line: 1023` |
| 60 | 0.22% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 9.83% | `java.util.HashMap.containsKey(Object) line: 603` |
| 2 | 8.47% | `net.minecraft.server.level.ServerLevel.tick(BooleanSupplier) line: 896` |
| 3 | 5.32% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 4.65% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.applyAndClear(Entity) line: 54` |
| 5 | 3.82% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 6 | 3.30% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1107` |
| 7 | 2.77% | `net.minecraft.world.entity.Entity.setOldPos() line: 2401` |
| 8 | 2.59% | `net.minecraft.world.entity.Entity.applyGravity() line: 2091` |
| 9 | 1.65% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1110` |
| 10 | 1.58% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks(List) line: 1476` |
| 11 | 1.33% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 12 | 1.16% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 179` |
| 13 | 1.16% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 14 | 1.15% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 146` |
| 15 | 1.00% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1414` |
| 16 | 1.00% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 17 | 0.94% | `java.util.ArrayList.toArray() line: 370` |
| 18 | 0.93% | `net.minecraft.world.level.LevelHeightAccessor.isInsideBuildHeight(BlockPos) line: 28` |
| 19 | 0.91% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 20 | 0.87% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 178` |
| 21 | 0.83% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 22 | 0.82% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 23 | 0.72% | `net.minecraft.world.entity.Entity.lambda$checkInsideBlocks$0(int, AtomicInteger, boolean, Vec3, Vec3, LongSet, boolean, AABB, InsideBlockEffectApplier$StepBasedCollector, BlockPos, int) line: 1896` |
| 24 | 0.70% | `net.minecraft.world.level.Level.moonrise$getHardCollidingEntities(Entity, AABB, Predicate) line: 234` |
| 25 | 0.68% | `net.minecraft.world.entity.item.ItemEntity.fireImmune() line: 322` |
| 26 | 0.67% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 27 | 0.66% | `net.minecraft.world.level.Level.noCollision(Entity, AABB) line: 1542` |
| 28 | 0.65% | `net.minecraft.world.entity.Entity.isInRain() line: 2170` |
| 29 | 0.65% | `net.minecraft.world.entity.Entity.collide(Vec3) line: 1691` |
| 30 | 0.65% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 87` |

GC pauses: 0, total 0 ms

