# JVM hotspots (JFR ExecutionSample)

Samples: 60201

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.44% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.94% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12340` |
| 3 | 2.74% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 2.66% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.40% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.removeEntity(Entity, int) line: 314` |
| 6 | 2.21% | `java.util.HashMap.getNode(Object) line: 586` |
| 7 | 1.89% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 8 | 1.61% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19852` |
| 9 | 1.57% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10859` |
| 10 | 1.52% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 11 | 1.51% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 12 | 1.34% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 13 | 1.29% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.moveEntity(Entity) line: 546` |
| 14 | 1.23% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 15 | 1.01% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 16 | 0.96% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 17 | 0.94% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 18 | 0.92% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.removeEntity(Entity) line: 487` |
| 19 | 0.92% | `dev.planeta9091.centities.CeHooks.igetMirror(ItemEntity) line: 423` |
| 20 | 0.76% | `net.minecraft.world.entity.EntityFluidInteraction.isEyeInFluid(TagKey) line: 190` |
| 21 | 0.72% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11548` |
| 22 | 0.71% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 23 | 0.70% | `net.minecraft.server.level.ServerChunkCache.getChunk(int, int, ChunkStatus, boolean) line: 312` |
| 24 | 0.70% | `net.minecraft.world.entity.Entity.commonTick() line: 877` |
| 25 | 0.69% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 26 | 0.68% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 77` |
| 27 | 0.66% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 697` |
| 28 | 0.63% | `java.util.EnumMap.get(Object) line: 248` |
| 29 | 0.62% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12446` |
| 30 | 0.62% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 31 | 0.62% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 32 | 0.59% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1843` |
| 33 | 0.58% | `net.minecraft.world.level.chunk.LevelChunkSection.hasFluid() line: 177` |
| 34 | 0.55% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 35 | 0.51% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 36 | 0.50% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 37 | 0.47% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 38 | 0.45% | `dev.planeta9091.centities.CeHooks.flushUpTo(int) line: 3896` |
| 39 | 0.45% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 40 | 0.43% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 41 | 0.43% | `net.minecraft.world.entity.Entity.getSharedFlag(int)` |
| 42 | 0.42% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4110` |
| 43 | 0.42% | `java.util.ArrayList$Itr.next() line: 1058` |
| 44 | 0.39% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 73` |
| 45 | 0.38% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 46 | 0.36% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getHardCollidingEntities(Entity, AABB, List, Predicate) line: 638` |
| 47 | 0.35% | `net.minecraft.world.level.chunk.ChunkAccess.getSectionIndexFromSectionY(int) line: 535` |
| 48 | 0.35% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 49 | 0.34% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6917` |
| 50 | 0.33% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 51 | 0.33% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19208` |
| 52 | 0.31% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 53 | 0.30% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 54 | 0.30% | `java.util.Arrays.fill(Object[], int, int, Object) line: 3450` |
| 55 | 0.29% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17829` |
| 56 | 0.29% | `net.minecraft.world.phys.AABB.inflate(double, double, double) line: 185` |
| 57 | 0.28% | `java.util.ArrayDeque.size() line: 647` |
| 58 | 0.27% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19053` |
| 59 | 0.27% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7126` |
| 60 | 0.26% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.43% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 2.80% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.applyAndClear(Entity) line: 54` |
| 3 | 2.74% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 2.67% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 5 | 2.34% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 6 | 2.20% | `java.util.HashMap.containsKey(Object) line: 603` |
| 7 | 2.09% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19739` |
| 8 | 1.47% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.moveEntity(Entity) line: 546` |
| 9 | 1.44% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19181` |
| 10 | 1.41% | `net.minecraft.world.entity.item.ItemEntity.getItem()` |
| 11 | 1.36% | `dev.planeta9091.centities.CeHooks.entityDataValueIdx(Entity, int) line: 13561` |
| 12 | 1.35% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7126` |
| 13 | 1.31% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 8206` |
| 14 | 1.31% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$EntityCallback.onMove() line: 973` |
| 15 | 1.16% | `net.minecraft.world.entity.Entity.updateFluidInteraction() line: 2218` |
| 16 | 1.15% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 17 | 1.14% | `java.util.ArrayList.toArray() line: 370` |
| 18 | 1.09% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 19 | 1.06% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19714` |
| 20 | 0.99% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.removeEntity(Entity) line: 487` |
| 21 | 0.95% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.remove(Entity) line: 456` |
| 22 | 0.93% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$EntityCallback.onRemove(Entity$RemovalReason) line: 990` |
| 23 | 0.91% | `net.minecraft.world.level.Level.moonrise$getHardCollidingEntities(Entity, AABB, Predicate) line: 234` |
| 24 | 0.84% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks(List) line: 1476` |
| 25 | 0.79% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 580` |
| 26 | 0.78% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 27 | 0.76% | `net.minecraft.world.entity.Entity.isEyeInFluid(TagKey) line: 2311` |
| 28 | 0.76% | `net.minecraft.world.entity.Entity.applyGravity() line: 2091` |
| 29 | 0.76% | `net.minecraft.world.level.Level.noCollision(Entity, AABB) line: 1542` |
| 30 | 0.74% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |

GC pauses: 0, total 0 ms

