# JVM hotspots (JFR ExecutionSample)

Samples: 16844

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.94% | `java.util.HashMap.getNode(Object) line: 586` |
| 2 | 6.54% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 3 | 4.42% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 4 | 3.55% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.46% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 6 | 3.06% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 7 | 2.01% | `net.minecraft.world.entity.Entity.commonTick() line: 877` |
| 8 | 1.86% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 9 | 1.78% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 10 | 1.67% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 11 | 1.45% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 12 | 1.32% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 13 | 1.28% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 1.27% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 15 | 1.25% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 16 | 1.22% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 17 | 1.21% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 18 | 1.16% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 19 | 1.13% | `net.minecraft.world.entity.item.ItemEntity.getItem() line: 513` |
| 20 | 1.07% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 21 | 1.00% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 77` |
| 22 | 0.99% | `java.util.EnumMap.get(Object) line: 248` |
| 23 | 0.90% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1843` |
| 24 | 0.88% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1845` |
| 25 | 0.84% | `net.minecraft.world.entity.Entity.moonrise$getTrackedEntity() line: 542` |
| 26 | 0.82% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 697` |
| 27 | 0.80% | `net.minecraft.core.Vec3i.getY() line: 67` |
| 28 | 0.75% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 29 | 0.75% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 30 | 0.75% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 31 | 0.68% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 71` |
| 32 | 0.65% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$clearPlayers() line: 1336` |
| 33 | 0.60% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 150` |
| 34 | 0.58% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 35 | 0.57% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 36 | 0.46% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 37 | 0.45% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 38 | 0.45% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 39 | 0.44% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 40 | 0.43% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 41 | 0.39% | `net.minecraft.world.entity.Entity.updateFluidInteraction() line: 2218` |
| 42 | 0.39% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 89` |
| 43 | 0.39% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 44 | 0.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 45 | 0.37% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 46 | 0.33% | `net.minecraft.world.phys.AABB.<init>(double, double, double, double, double, double) line: 23` |
| 47 | 0.33% | `net.minecraft.world.level.chunk.LevelChunkSection.hasFluid() line: 177` |
| 48 | 0.32% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 49 | 0.32% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 50 | 0.31% | `net.minecraft.world.item.ItemStack.isEmpty() line: 335` |
| 51 | 0.31% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 52 | 0.31% | `java.util.ArrayList$Itr.next() line: 1058` |
| 53 | 0.30% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5081` |
| 54 | 0.30% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getHardCollidingEntities(Entity, AABB, List, Predicate) line: 638` |
| 55 | 0.28% | `net.minecraft.util.SimpleBitStorage.get(int) line: 346` |
| 56 | 0.28% | `java.util.EnumMap.isValidKey(Object) line: 320` |
| 57 | 0.28% | `net.minecraft.server.level.ServerChunkCache$MainThreadExecutor.pollTask() line: 853` |
| 58 | 0.28% | `java.lang.Double.isFinite(double) line: 1023` |
| 59 | 0.27% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 60 | 0.27% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.90% | `java.util.HashMap.containsKey(Object) line: 603` |
| 2 | 6.54% | `net.minecraft.server.level.ServerLevel.tick(BooleanSupplier) line: 896` |
| 3 | 6.19% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.applyAndClear(Entity) line: 54` |
| 4 | 4.73% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 5 | 4.67% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1107` |
| 6 | 3.55% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 2.70% | `net.minecraft.world.entity.Entity.applyGravity() line: 2091` |
| 8 | 2.18% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1411` |
| 9 | 2.01% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks(List) line: 1476` |
| 10 | 1.91% | `net.minecraft.world.entity.Entity.setOldPos() line: 2401` |
| 11 | 1.80% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1110` |
| 12 | 1.60% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 13 | 1.48% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 179` |
| 14 | 1.37% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 146` |
| 15 | 1.37% | `net.minecraft.world.entity.Entity.getOnPosLegacy() line: 1563` |
| 16 | 1.28% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 17 | 1.14% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 18 | 1.06% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1414` |
| 19 | 0.93% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 20 | 0.91% | `java.util.ArrayList.toArray() line: 370` |
| 21 | 0.84% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1103` |
| 22 | 0.83% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 23 | 0.81% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 24 | 0.80% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 25 | 0.77% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 178` |
| 26 | 0.77% | `net.minecraft.world.level.LevelHeightAccessor.isInsideBuildHeight(BlockPos) line: 28` |
| 27 | 0.75% | `net.minecraft.world.entity.Entity.setSwimming(boolean) line: 3804` |
| 28 | 0.75% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 87` |
| 29 | 0.74% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 30 | 0.69% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil.getCollisionsForBlocksOrWorldBorder(Level, Entity, AABB, List, List, int, BiPredicate) line: 1998` |

GC pauses: 0, total 0 ms

