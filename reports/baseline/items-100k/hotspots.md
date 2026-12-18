# JVM hotspots (JFR ExecutionSample)

Samples: 16523

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.02% | `java.util.HashMap.getNode(Object) line: 586` |
| 2 | 6.98% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 3 | 4.99% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 4 | 4.93% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.78% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1286` |
| 6 | 2.75% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 7 | 2.30% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 8 | 2.12% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 9 | 1.74% | `java.util.EnumMap.get(Object) line: 248` |
| 10 | 1.67% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 11 | 1.66% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 12 | 1.60% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 13 | 1.51% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 14 | 1.48% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 15 | 1.24% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 16 | 1.16% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 77` |
| 17 | 1.11% | `net.minecraft.server.level.ServerLevel.moonrise$midTickTasks() line: 357` |
| 18 | 1.08% | `net.minecraft.core.Vec3i.getY() line: 67` |
| 19 | 1.02% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1843` |
| 20 | 0.94% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 21 | 0.94% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 22 | 0.93% | `net.minecraft.world.entity.Entity.moonrise$getTrackedEntity() line: 542` |
| 23 | 0.90% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 24 | 0.87% | `net.minecraft.world.entity.item.ItemEntity.getItem() line: 513` |
| 25 | 0.85% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 26 | 0.80% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 697` |
| 27 | 0.79% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 28 | 0.77% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 29 | 0.77% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 30 | 0.67% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 31 | 0.64% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 32 | 0.58% | `net.minecraft.world.entity.Entity.commonTick() line: 877` |
| 33 | 0.57% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 34 | 0.51% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.clear() line: 495` |
| 35 | 0.50% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 36 | 0.49% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 71` |
| 37 | 0.47% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 38 | 0.47% | `net.minecraft.world.entity.Entity.updateFluidInteraction() line: 2218` |
| 39 | 0.46% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 40 | 0.42% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 41 | 0.42% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 42 | 0.41% | `net.minecraft.world.entity.Entity.getUUID() line: 4506` |
| 43 | 0.39% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1867` |
| 44 | 0.36% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 45 | 0.36% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 89` |
| 46 | 0.36% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1424` |
| 47 | 0.33% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 48 | 0.33% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 49 | 0.31% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1416` |
| 50 | 0.31% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 150` |
| 51 | 0.31% | `java.util.ArrayList$Itr.next() line: 1058` |
| 52 | 0.30% | `net.minecraft.world.entity.Entity.getZ() line: 5140` |
| 53 | 0.29% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 54 | 0.29% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 55 | 0.29% | `net.minecraft.util.SimpleBitStorage.get(int) line: 348` |
| 56 | 0.28% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 57 | 0.28% | `net.minecraft.world.item.ItemStack.getComponents() line: 235` |
| 58 | 0.27% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 59 | 0.27% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 60 | 0.27% | `net.minecraft.core.component.DataComponentHolder.get(DataComponentType) line: 11` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.01% | `java.util.HashMap.containsKey(Object) line: 603` |
| 2 | 6.98% | `net.minecraft.server.level.ServerLevel.tick(BooleanSupplier) line: 896` |
| 3 | 6.88% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.applyAndClear(Entity) line: 54` |
| 4 | 4.93% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 4.73% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1107` |
| 6 | 4.42% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 7 | 3.07% | `net.minecraft.world.entity.Entity.setOldPos() line: 2401` |
| 8 | 2.63% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1110` |
| 9 | 2.02% | `net.minecraft.world.entity.Entity.applyGravity() line: 2091` |
| 10 | 1.99% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 179` |
| 11 | 1.74% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 12 | 1.73% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks(List) line: 1476` |
| 13 | 1.67% | `net.minecraft.world.entity.Entity.setSwimming(boolean) line: 3804` |
| 14 | 1.28% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 15 | 1.25% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 16 | 1.25% | `net.minecraft.world.entity.Entity.getOnPosLegacy() line: 1563` |
| 17 | 1.11% | `net.minecraft.world.level.Level.guardEntityTick(Consumer, Entity) line: 1532` |
| 18 | 1.08% | `net.minecraft.world.level.LevelHeightAccessor.isInsideBuildHeight(BlockPos) line: 28` |
| 19 | 0.97% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 146` |
| 20 | 0.93% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1103` |
| 21 | 0.90% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean) line: 87` |
| 22 | 0.88% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 178` |
| 23 | 0.84% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 24 | 0.79% | `net.minecraft.world.entity.Entity.updateFluidInteraction() line: 2218` |
| 25 | 0.78% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 26 | 0.76% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1411` |
| 27 | 0.75% | `java.util.ArrayList.toArray() line: 370` |
| 28 | 0.64% | `net.minecraft.world.entity.Entity.isInRain() line: 2170` |
| 29 | 0.61% | `net.minecraft.world.level.Level.guardEntityTick(Consumer, Entity) line: 1523` |
| 30 | 0.60% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |

GC pauses: 0, total 0 ms

