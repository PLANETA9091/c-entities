# JVM hotspots (JFR ExecutionSample)

Samples: 13995

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.09% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 2 | 5.02% | `java.util.HashMap.getNode(Object) line: 586` |
| 3 | 4.37% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 4 | 3.70% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.07% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 6 | 2.56% | `net.minecraft.world.entity.Entity.commonTick() line: 877` |
| 7 | 2.20% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 8 | 1.93% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 9 | 1.92% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 10 | 1.57% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 11 | 1.48% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 12 | 1.47% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 13 | 1.31% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 14 | 1.29% | `java.util.EnumMap.get(Object) line: 248` |
| 15 | 1.24% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 16 | 1.20% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1845` |
| 17 | 1.19% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 18 | 1.14% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 19 | 1.11% | `net.minecraft.world.item.ItemStack.canBeHurtBy(DamageSource) line: 1365` |
| 20 | 1.09% | `net.minecraft.world.entity.item.ItemEntity.getItem() line: 513` |
| 21 | 1.08% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 77` |
| 22 | 1.06% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 23 | 1.06% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 697` |
| 24 | 1.00% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 25 | 0.94% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 26 | 0.92% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1843` |
| 27 | 0.85% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 28 | 0.84% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 71` |
| 29 | 0.74% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 30 | 0.71% | `net.minecraft.core.Vec3i.getY() line: 67` |
| 31 | 0.68% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$clearPlayers() line: 1336` |
| 32 | 0.63% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 33 | 0.61% | `net.minecraft.world.entity.Entity.moonrise$getTrackedEntity() line: 542` |
| 34 | 0.57% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 35 | 0.51% | `net.minecraft.server.level.ServerChunkCache.pollTask() line: 449` |
| 36 | 0.46% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 37 | 0.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 38 | 0.44% | `net.minecraft.world.phys.AABB.<init>(double, double, double, double, double, double) line: 23` |
| 39 | 0.41% | `net.minecraft.world.entity.Entity.updateFluidInteraction() line: 2218` |
| 40 | 0.41% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 41 | 0.41% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 42 | 0.39% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 43 | 0.39% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 44 | 0.39% | `net.minecraft.world.entity.Entity.getXRot() line: 5297` |
| 45 | 0.36% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5081` |
| 46 | 0.36% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1424` |
| 47 | 0.35% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 48 | 0.35% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 49 | 0.35% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1286` |
| 50 | 0.34% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getHardCollidingEntities(Entity, AABB, List, Predicate) line: 638` |
| 51 | 0.34% | `net.minecraft.world.item.ItemStack.isEmpty() line: 335` |
| 52 | 0.32% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 53 | 0.32% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 150` |
| 54 | 0.32% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 55 | 0.32% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1416` |
| 56 | 0.31% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 57 | 0.31% | `net.minecraft.world.level.chunk.LevelChunkSection.hasFluid() line: 177` |
| 58 | 0.31% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 59 | 0.30% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 60 | 0.29% | `it.unimi.dsi.fastutil.objects.ObjectArrayList.addAll(int, Collection) line: 762` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.14% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.applyAndClear(Entity) line: 54` |
| 2 | 5.02% | `java.util.HashMap.containsKey(Object) line: 603` |
| 3 | 4.99% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 4 | 4.37% | `net.minecraft.server.level.ServerLevel.tick(BooleanSupplier) line: 896` |
| 5 | 3.70% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 3.35% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1107` |
| 7 | 2.94% | `net.minecraft.world.entity.Entity.applyGravity() line: 2091` |
| 8 | 2.67% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1411` |
| 9 | 2.43% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks(List) line: 1476` |
| 10 | 2.09% | `net.minecraft.server.level.ChunkMap.newTrackerTick() line: 1110` |
| 11 | 1.95% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 179` |
| 12 | 1.74% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 13 | 1.52% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 14 | 1.38% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 15 | 1.36% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 146` |
| 16 | 1.14% | `net.minecraft.world.entity.Entity.setOldPos() line: 2401` |
| 17 | 1.12% | `net.minecraft.world.entity.item.ItemEntity.fireImmune() line: 322` |
| 18 | 1.06% | `net.minecraft.world.entity.item.ItemEntity.tick() line: 178` |
| 19 | 0.97% | `java.util.ArrayList.toArray() line: 370` |
| 20 | 0.94% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 21 | 0.94% | `net.minecraft.world.entity.Entity.setSwimming(boolean) line: 3804` |
| 22 | 0.83% | `net.minecraft.world.level.Level.moonrise$getHardCollidingEntities(Entity, AABB, Predicate) line: 234` |
| 23 | 0.79% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 24 | 0.78% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil.getCollisionsForBlocksOrWorldBorder(Level, Entity, AABB, List, List, int, BiPredicate) line: 1998` |
| 25 | 0.78% | `net.minecraft.server.level.ServerLevel.tickNonPassenger(Entity) line: 1414` |
| 26 | 0.75% | `net.minecraft.world.phys.AABB.inflate(double, double, double) line: 185` |
| 27 | 0.75% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 28 | 0.70% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1282` |
| 29 | 0.69% | `net.minecraft.world.level.Level.noCollision(Entity, AABB) line: 1542` |
| 30 | 0.69% | `net.minecraft.world.level.LevelHeightAccessor.isInsideBuildHeight(BlockPos) line: 28` |

GC pauses: 0, total 0 ms

