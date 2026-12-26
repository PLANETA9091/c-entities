# JVM hotspots (JFR ExecutionSample)

Samples: 14559

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.65% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 2 | 5.49% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$clearPlayers() line: 1336` |
| 3 | 4.90% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 4 | 3.76% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 5 | 3.36% | `net.minecraft.world.entity.Entity.commonTick() line: 877` |
| 6 | 3.07% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 7 | 2.69% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 8 | 2.24% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 9 | 1.92% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 10 | 1.88% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 11 | 1.79% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 12 | 1.48% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 13 | 1.47% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 14 | 1.43% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 15 | 1.19% | `net.minecraft.world.entity.item.ItemEntity.getItem() line: 513` |
| 16 | 1.19% | `net.minecraft.core.Vec3i.getY() line: 67` |
| 17 | 1.16% | `java.util.EnumMap.get(Object) line: 248` |
| 18 | 1.15% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 19 | 1.05% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 20 | 1.01% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 21 | 1.01% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 77` |
| 22 | 1.00% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 23 | 0.93% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1843` |
| 24 | 0.93% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 25 | 0.92% | `net.minecraft.world.entity.Entity.moonrise$isHardColliding() line: 418` |
| 26 | 0.91% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1845` |
| 27 | 0.90% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 697` |
| 28 | 0.89% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 29 | 0.81% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 87` |
| 30 | 0.73% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 71` |
| 31 | 0.72% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 150` |
| 32 | 0.69% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 33 | 0.46% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 34 | 0.45% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 35 | 0.41% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 36 | 0.40% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5081` |
| 37 | 0.38% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 38 | 0.37% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 39 | 0.37% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 40 | 0.36% | `net.minecraft.world.phys.AABB.<init>(double, double, double, double, double, double) line: 23` |
| 41 | 0.36% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 42 | 0.36% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 239` |
| 43 | 0.35% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 89` |
| 44 | 0.34% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getHardCollidingEntities(Entity, AABB, List, Predicate) line: 638` |
| 45 | 0.34% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1424` |
| 46 | 0.34% | `net.minecraft.world.entity.Entity.updateFluidInteraction() line: 2218` |
| 47 | 0.34% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 48 | 0.30% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 49 | 0.30% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 50 | 0.30% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 51 | 0.30% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 52 | 0.30% | `net.minecraft.util.SimpleBitStorage.get(int) line: 346` |
| 53 | 0.30% | `net.minecraft.world.entity.Entity.moonrise$getTrackedEntity() line: 542` |
| 54 | 0.29% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 157` |
| 55 | 0.28% | `net.minecraft.world.level.chunk.LevelChunkSection.hasFluid() line: 177` |
| 56 | 0.27% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 57 | 0.26% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1416` |
| 58 | 0.25% | `net.minecraft.world.level.chunk.ChunkAccess.getSectionIndexFromSectionY(int) line: 535` |
| 59 | 0.25% | `net.minecraft.world.item.ItemStack.isEmpty() line: 335` |
| 60 | 0.24% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1485` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.78% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.applyAndClear(Entity) line: 54` |
| 2 | 6.65% | `net.minecraft.server.level.ServerLevel.tick(BooleanSupplier) line: 896` |
| 3 | 5.56% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 4 | 5.52% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1275` |
| 5 | 4.62% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1110` |
| 6 | 3.42% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1411` |
| 7 | 3.24% | `net.minecraft.world.entity.Entity.applyGravity() line: 2091` |
| 8 | 2.91% | `net.minecraft.world.entity.Entity.setOldPos() line: 2401` |
| 9 | 2.24% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 10 | 2.16% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks(List) line: 1476` |
| 11 | 1.78% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 179` |
| 12 | 1.54% | `net.minecraft.world.entity.Entity.getOnPosLegacy() line: 1563` |
| 13 | 1.35% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 146` |
| 14 | 1.30% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 15 | 1.19% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 16 | 1.17% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1414` |
| 17 | 1.16% | `net.minecraft.server.level.ServerChunkCache.tickChunks(ProfilerFiller) line: 567` |
| 18 | 1.15% | `net.minecraft.world.level.LevelHeightAccessor.isInsideBuildHeight(BlockPos) line: 28` |
| 19 | 1.05% | `net.minecraft.world.entity.Entity.lambda$checkInsideBlocks$0(int, AtomicInteger, boolean, Vec3, Vec3, LongSet, boolean, AABB, InsideBlockEffectApplier$StepBasedCollector, BlockPos, int) line: 1896` |
| 20 | 0.99% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 21 | 0.94% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil.getCollisionsForBlocksOrWorldBorder(Level, Entity, AABB, List, List, int, BiPredicate) line: 1998` |
| 22 | 0.92% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 118` |
| 23 | 0.89% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 178` |
| 24 | 0.89% | `net.minecraft.world.entity.Entity.setSwimming(boolean) line: 3804` |
| 25 | 0.89% | `java.util.ArrayList.toArray() line: 370` |
| 26 | 0.88% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 27 | 0.78% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 28 | 0.73% | `net.minecraft.world.entity.Entity.collide(Vec3) line: 1691` |
| 29 | 0.71% | `net.minecraft.world.level.Level.moonrise$getHardCollidingEntities(Entity, AABB, Predicate) line: 234` |
| 30 | 0.67% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |

GC pauses: 0, total 0 ms

