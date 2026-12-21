# JVM hotspots (JFR ExecutionSample)

Samples: 17371

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.45% | `java.util.HashMap.getNode(Object) line: 586` |
| 2 | 7.20% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 3 | 4.25% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 4 | 4.08% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.49% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1286` |
| 6 | 3.26% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 7 | 2.18% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 8 | 1.51% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.50% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 10 | 1.50% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 11 | 1.45% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 12 | 1.36% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 13 | 1.35% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 14 | 1.31% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 15 | 1.20% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 16 | 1.15% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 17 | 1.11% | `net.minecraft.world.entity.item.ItemEntity.getItem() line: 513` |
| 18 | 1.08% | `net.minecraft.world.entity.Entity.commonTick() line: 877` |
| 19 | 1.08% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 77` |
| 20 | 1.02% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1845` |
| 21 | 1.00% | `net.minecraft.core.Vec3i.getY() line: 67` |
| 22 | 0.94% | `java.util.EnumMap.get(Object) line: 248` |
| 23 | 0.94% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 24 | 0.93% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1843` |
| 25 | 0.90% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 697` |
| 26 | 0.87% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 27 | 0.83% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 28 | 0.82% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 29 | 0.73% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 30 | 0.65% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 31 | 0.64% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 71` |
| 32 | 0.63% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 150` |
| 33 | 0.62% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 34 | 0.58% | `net.minecraft.world.entity.Entity.moonrise$getTrackedEntity() line: 542` |
| 35 | 0.47% | `net.minecraft.server.level.ServerChunkCache.pollTask() line: 449` |
| 36 | 0.43% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 37 | 0.41% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 89` |
| 38 | 0.39% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 39 | 0.37% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 40 | 0.36% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 41 | 0.36% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 42 | 0.35% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 43 | 0.33% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 44 | 0.33% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 45 | 0.33% | `net.minecraft.world.entity.Entity.updateFluidInteraction() line: 2218` |
| 46 | 0.33% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 47 | 0.32% | `net.minecraft.world.level.chunk.LevelChunkSection.hasFluid() line: 177` |
| 48 | 0.31% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 49 | 0.31% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$clearPlayers() line: 1336` |
| 50 | 0.30% | `java.util.ArrayList$Itr.next() line: 1058` |
| 51 | 0.29% | `net.minecraft.world.phys.AABB.<init>(double, double, double, double, double, double) line: 23` |
| 52 | 0.29% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 53 | 0.29% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 54 | 0.27% | `net.minecraft.world.phys.AABB.<init>(double, double, double, double, double, double) line: 28` |
| 55 | 0.27% | `net.minecraft.world.item.ItemStack.isEmpty() line: 335` |
| 56 | 0.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 57 | 0.26% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 58 | 0.25% | `net.minecraft.util.SimpleBitStorage.get(int) line: 348` |
| 59 | 0.25% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5081` |
| 60 | 0.25% | `net.minecraft.world.entity.Entity.commonTick() line: 887` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 8.45% | `java.util.HashMap.containsKey(Object) line: 603` |
| 2 | 7.20% | `net.minecraft.server.level.ServerLevel.tick(BooleanSupplier) line: 896` |
| 3 | 6.06% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.applyAndClear(Entity) line: 54` |
| 4 | 4.76% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 5 | 4.69% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1107` |
| 6 | 4.08% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 2.35% | `net.minecraft.world.entity.Entity.setOldPos() line: 2401` |
| 8 | 2.27% | `net.minecraft.world.entity.Entity.applyGravity() line: 2091` |
| 9 | 2.25% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks(List) line: 1476` |
| 10 | 1.94% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1110` |
| 11 | 1.71% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 179` |
| 12 | 1.43% | `net.minecraft.world.entity.Entity.getOnPosLegacy() line: 1563` |
| 13 | 1.35% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1411` |
| 14 | 1.32% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 15 | 1.32% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 146` |
| 16 | 1.25% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 17 | 1.13% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 18 | 1.02% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 19 | 0.98% | `net.minecraft.world.level.LevelHeightAccessor.isInsideBuildHeight(BlockPos) line: 28` |
| 20 | 0.93% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1414` |
| 21 | 0.83% | `net.minecraft.world.entity.Entity.setSwimming(boolean) line: 3804` |
| 22 | 0.77% | `java.util.ArrayList.toArray() line: 370` |
| 23 | 0.73% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 87` |
| 24 | 0.73% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 25 | 0.72% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil.getCollisionsForBlocksOrWorldBorder(Level, Entity, AABB, List, List, int, BiPredicate) line: 1998` |
| 26 | 0.70% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 27 | 0.69% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 178` |
| 28 | 0.67% | `net.minecraft.world.phys.AABB.inflate(double, double, double) line: 185` |
| 29 | 0.66% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 30 | 0.65% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |

GC pauses: 0, total 0 ms

