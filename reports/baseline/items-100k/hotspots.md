# JVM hotspots (JFR ExecutionSample)

Samples: 15823

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.07% | `java.util.HashMap.getNode(Object) line: 586` |
| 2 | 7.02% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 3 | 4.71% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 4.54% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 5 | 3.72% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1286` |
| 6 | 3.19% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 7 | 2.60% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 8 | 2.54% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 9 | 1.68% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 10 | 1.67% | `java.util.EnumMap.get(Object) line: 248` |
| 11 | 1.61% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 12 | 1.54% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 13 | 1.33% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 1.32% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 15 | 1.31% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 77` |
| 16 | 1.17% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 17 | 1.09% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 18 | 1.09% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1843` |
| 19 | 1.04% | `net.minecraft.server.level.ServerLevel.moonrise$midTickTasks() line: 357` |
| 20 | 0.98% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 21 | 0.98% | `net.minecraft.world.entity.item.ItemEntity.getItem() line: 513` |
| 22 | 0.93% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 23 | 0.90% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 24 | 0.85% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 25 | 0.84% | `net.minecraft.world.entity.Entity.commonTick() line: 877` |
| 26 | 0.83% | `net.minecraft.core.Vec3i.getY() line: 67` |
| 27 | 0.80% | `net.minecraft.world.entity.Entity.moonrise$getTrackedEntity() line: 542` |
| 28 | 0.78% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 697` |
| 29 | 0.78% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 30 | 0.76% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 31 | 0.73% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 32 | 0.70% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 71` |
| 33 | 0.67% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 34 | 0.54% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.clear() line: 495` |
| 35 | 0.53% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 36 | 0.53% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 89` |
| 37 | 0.51% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 38 | 0.48% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 39 | 0.47% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 40 | 0.44% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 41 | 0.43% | `net.minecraft.world.entity.Entity.updateFluidInteraction() line: 2218` |
| 42 | 0.37% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1424` |
| 43 | 0.35% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 44 | 0.34% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1867` |
| 45 | 0.32% | `net.minecraft.server.level.ServerChunkCache$MainThreadExecutor.pollTask() line: 853` |
| 46 | 0.32% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 47 | 0.31% | `java.util.ArrayList$Itr.next() line: 1058` |
| 48 | 0.30% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 150` |
| 49 | 0.28% | `net.minecraft.world.entity.Entity.getUUID() line: 4506` |
| 50 | 0.28% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1416` |
| 51 | 0.27% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 52 | 0.27% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 53 | 0.27% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 54 | 0.25% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 55 | 0.24% | `net.minecraft.world.item.ItemStack.getComponents() line: 235` |
| 56 | 0.23% | `ca.spottedleaf.moonrise.common.list.IteratorSafeOrderedReferenceSet$BaseIterator.hasNext() line: 283` |
| 57 | 0.23% | `net.minecraft.world.entity.Entity.getZ() line: 5140` |
| 58 | 0.23% | `net.minecraft.world.item.ItemStack.isEmpty() line: 335` |
| 59 | 0.23% | `java.lang.ThreadLocal$ThreadLocalMap.getEntryAfterMiss(ThreadLocal, int, ThreadLocal$ThreadLocalMap$Entry) line: 514` |
| 60 | 0.23% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$clearPlayers() line: 1336` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.07% | `java.util.HashMap.containsKey(Object) line: 603` |
| 2 | 7.02% | `net.minecraft.server.level.ServerLevel.tick(BooleanSupplier) line: 896` |
| 3 | 6.79% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.applyAndClear(Entity) line: 54` |
| 4 | 5.14% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 5 | 4.92% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1107` |
| 6 | 4.71% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 3.54% | `net.minecraft.world.entity.Entity.setOldPos() line: 2401` |
| 8 | 2.59% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1110` |
| 9 | 2.03% | `net.minecraft.world.entity.Entity.applyGravity() line: 2091` |
| 10 | 2.00% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 179` |
| 11 | 1.84% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 12 | 1.64% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks(List) line: 1476` |
| 13 | 1.32% | `net.minecraft.world.entity.Entity.setSwimming(boolean) line: 3804` |
| 14 | 1.25% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 15 | 1.19% | `net.minecraft.world.entity.Entity.getOnPosLegacy() line: 1563` |
| 16 | 1.12% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 146` |
| 17 | 1.07% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 18 | 1.05% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 178` |
| 19 | 1.04% | `net.minecraft.world.level.Level.guardEntityTick(Consumer, Entity) line: 1532` |
| 20 | 1.02% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 21 | 0.97% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1411` |
| 22 | 0.85% | `java.util.ArrayList.toArray() line: 370` |
| 23 | 0.85% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 87` |
| 24 | 0.80% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1103` |
| 25 | 0.80% | `net.minecraft.world.level.LevelHeightAccessor.isInsideBuildHeight(BlockPos) line: 28` |
| 26 | 0.73% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 27 | 0.61% | `net.minecraft.world.level.Level.moonrise$getHardCollidingEntities(Entity, AABB, Predicate) line: 234` |
| 28 | 0.61% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 29 | 0.60% | `net.minecraft.world.entity.Entity.checkSupportingBlock(boolean, Vec3) line: 1128` |
| 30 | 0.59% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 77` |

GC pauses: 0, total 0 ms

