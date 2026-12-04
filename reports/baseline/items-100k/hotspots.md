# JVM hotspots (JFR ExecutionSample)

Samples: 13718

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.29% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 2 | 4.48% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 3 | 3.32% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 4 | 3.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1286` |
| 5 | 3.16% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 160` |
| 6 | 2.82% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 2.62% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 8 | 2.30% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 9 | 2.22% | `net.minecraft.world.entity.Entity.commonTick() line: 877` |
| 10 | 1.85% | `java.util.EnumMap.get(Object) line: 248` |
| 11 | 1.70% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 12 | 1.67% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 13 | 1.58% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 1.37% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 15 | 1.24% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$clearPlayers() line: 1336` |
| 16 | 1.19% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 17 | 1.17% | `net.minecraft.server.level.ServerLevel.moonrise$midTickTasks() line: 357` |
| 18 | 1.12% | `net.minecraft.world.entity.item.ItemEntity.getItem() line: 513` |
| 19 | 1.10% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 20 | 1.09% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 21 | 1.01% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 22 | 0.98% | `net.minecraft.core.Vec3i.getY() line: 67` |
| 23 | 0.95% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 24 | 0.90% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 25 | 0.88% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 26 | 0.87% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1843` |
| 27 | 0.85% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 77` |
| 28 | 0.79% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 697` |
| 29 | 0.76% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 30 | 0.75% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 31 | 0.71% | `net.minecraft.world.entity.Entity.moonrise$getTrackedEntity() line: 542` |
| 32 | 0.67% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 87` |
| 33 | 0.62% | `net.minecraft.server.level.ServerChunkCache$MainThreadExecutor.pollTask() line: 853` |
| 34 | 0.61% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 35 | 0.61% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 36 | 0.56% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.clear() line: 495` |
| 37 | 0.54% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 38 | 0.54% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 39 | 0.46% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 40 | 0.46% | `net.minecraft.world.entity.Entity.updateFluidInteraction() line: 2218` |
| 41 | 0.45% | `net.minecraft.world.item.ItemStack.isEmpty() line: 335` |
| 42 | 0.44% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1424` |
| 43 | 0.42% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 150` |
| 44 | 0.40% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 45 | 0.39% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 71` |
| 46 | 0.38% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 47 | 0.36% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 89` |
| 48 | 0.36% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 49 | 0.35% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1845` |
| 50 | 0.31% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 51 | 0.31% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5081` |
| 52 | 0.31% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.isEmpty() line: 477` |
| 53 | 0.30% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1416` |
| 54 | 0.28% | `net.minecraft.world.entity.Entity.getOnPosLegacy() line: 1563` |
| 55 | 0.28% | `net.minecraft.world.entity.item.ItemEntity.inactiveTick() line: 125` |
| 56 | 0.27% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 57 | 0.26% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 58 | 0.26% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1867` |
| 59 | 0.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 60 | 0.26% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 5.94% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 2 | 5.86% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.applyAndClear(Entity) line: 54` |
| 3 | 5.29% | `net.minecraft.server.level.ServerLevel.tick(BooleanSupplier) line: 896` |
| 4 | 5.28% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1110` |
| 5 | 3.62% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1107` |
| 6 | 2.82% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 2.57% | `net.minecraft.world.entity.Entity.setOldPos() line: 2401` |
| 8 | 2.44% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1411` |
| 9 | 2.17% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 179` |
| 10 | 2.06% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 11 | 2.04% | `net.minecraft.world.entity.Entity.applyGravity() line: 2091` |
| 12 | 1.57% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks(List) line: 1476` |
| 13 | 1.56% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 14 | 1.49% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 146` |
| 15 | 1.34% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 16 | 1.22% | `net.minecraft.world.entity.Entity.getOnPosLegacy() line: 1563` |
| 17 | 1.19% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1275` |
| 18 | 1.17% | `net.minecraft.world.level.Level.guardEntityTick(Consumer, Entity) line: 1532` |
| 19 | 1.04% | `net.minecraft.server.level.ServerChunkCache.tickChunks(ProfilerFiller) line: 567` |
| 20 | 1.01% | `net.minecraft.world.entity.Entity.setSharedFlagOnFire(boolean) line: 970` |
| 21 | 1.01% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 22 | 0.95% | `net.minecraft.world.level.LevelHeightAccessor.isInsideBuildHeight(BlockPos) line: 28` |
| 23 | 0.93% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 178` |
| 24 | 0.81% | `java.util.ArrayList.toArray() line: 370` |
| 25 | 0.78% | `net.minecraft.world.entity.Entity.updateFluidInteraction() line: 2218` |
| 26 | 0.77% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1414` |
| 27 | 0.71% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1103` |
| 28 | 0.69% | `net.minecraft.world.entity.Entity.checkSupportingBlock(boolean, Vec3) line: 1128` |
| 29 | 0.67% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 30 | 0.67% | `net.minecraft.server.level.ServerChunkCache.pollTask() line: 449` |

GC pauses: 0, total 0 ms

