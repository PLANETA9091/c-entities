# JVM hotspots (JFR ExecutionSample)

Samples: 9443

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 9.91% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12551` |
| 2 | 8.74% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 5.04% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10995` |
| 4 | 3.06% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.76% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20883` |
| 6 | 2.76% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 7 | 2.71% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 8 | 2.66% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20639` |
| 9 | 2.56% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.96% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 1.19% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7805` |
| 12 | 1.15% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 13 | 1.06% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11684` |
| 14 | 0.91% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.84% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18530` |
| 16 | 0.80% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7040` |
| 17 | 0.77% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 18 | 0.68% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12582` |
| 19 | 0.67% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 20 | 0.66% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 21 | 0.61% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 22 | 0.60% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 23 | 0.55% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 24 | 0.53% | `java.util.ArrayList$Itr.next() line: 1058` |
| 25 | 0.50% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 26 | 0.46% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 27 | 0.40% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 28 | 0.40% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9854` |
| 29 | 0.39% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 30 | 0.38% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16389` |
| 31 | 0.38% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7051` |
| 32 | 0.37% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 33 | 0.36% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 34 | 0.34% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16330` |
| 35 | 0.32% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10684` |
| 36 | 0.30% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3623` |
| 37 | 0.30% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 38 | 0.26% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 39 | 0.26% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 40 | 0.25% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 41 | 0.25% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 42 | 0.24% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 43 | 0.24% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 44 | 0.23% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 45 | 0.23% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 46 | 0.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20696` |
| 47 | 0.22% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 48 | 0.22% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 49 | 0.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10571` |
| 50 | 0.20% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 51 | 0.20% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 52 | 0.19% | `sun.misc.Unsafe.beforeMemoryAccess() line: 1777` |
| 53 | 0.19% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 54 | 0.19% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 55 | 0.18% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 56 | 0.18% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 57 | 0.18% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 58 | 0.17% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20744` |
| 59 | 0.17% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 60 | 0.16% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7817` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.11% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 6.90% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 3 | 6.61% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 3.47% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7044` |
| 5 | 2.75% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 6 | 2.67% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20769` |
| 7 | 2.65% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17819` |
| 8 | 2.56% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 9 | 2.05% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16235` |
| 10 | 1.49% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7528` |
| 11 | 1.39% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7249` |
| 12 | 1.11% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 13 | 1.03% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10701` |
| 14 | 0.97% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 15 | 0.88% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9938` |
| 16 | 0.86% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 17 | 0.85% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20893` |
| 18 | 0.85% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18495` |
| 19 | 0.76% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17784` |
| 20 | 0.72% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 21 | 0.66% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 22 | 0.64% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 23 | 0.58% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9838` |
| 24 | 0.56% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 25 | 0.56% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 8342` |
| 26 | 0.56% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10690` |
| 27 | 0.56% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 28 | 0.54% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 29 | 0.52% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 30 | 0.51% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |

GC pauses: 0, total 0 ms

