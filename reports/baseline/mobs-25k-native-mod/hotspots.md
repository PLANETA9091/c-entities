# JVM hotspots (JFR ExecutionSample)

Samples: 4566

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.15% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 5.23% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 5.19% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20904` |
| 4 | 4.20% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 3.39% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 6 | 2.89% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11698` |
| 7 | 1.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 8 | 1.14% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 9 | 1.10% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.07% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 11 | 1.07% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18544` |
| 12 | 1.05% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 13 | 0.90% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12422` |
| 14 | 0.81% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 15 | 0.79% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14232` |
| 16 | 0.68% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 17 | 0.66% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 18 | 0.50% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 19 | 0.50% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 20 | 0.44% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 21 | 0.44% | `java.util.ArrayList$Itr.next() line: 1058` |
| 22 | 0.42% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 23 | 0.42% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 24 | 0.35% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 25 | 0.35% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 26 | 0.35% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 27 | 0.35% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 28 | 0.35% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19781` |
| 29 | 0.33% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 30 | 0.33% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 31 | 0.33% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 32 | 0.31% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 33 | 0.31% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 34 | 0.31% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 35 | 0.31% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16344` |
| 36 | 0.31% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 37 | 0.31% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 38 | 0.28% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16286` |
| 39 | 0.28% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 40 | 0.28% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 41 | 0.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20660` |
| 42 | 0.28% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 43 | 0.26% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue.offer(Object) line: 187` |
| 44 | 0.24% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 45 | 0.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 46 | 0.24% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 47 | 0.24% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 48 | 0.24% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 49 | 0.22% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 50 | 0.22% | `com.mojang.serialization.Encoder$1.encode(Object, DynamicOps, Object) line: 25` |
| 51 | 0.22% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 52 | 0.22% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 53 | 0.22% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3923` |
| 54 | 0.22% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 55 | 0.20% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 56 | 0.20% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 57 | 0.20% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17842` |
| 58 | 0.20% | `java.util.concurrent.ConcurrentHashMap.get(Object) line: 948` |
| 59 | 0.20% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 60 | 0.20% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.50% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 5.23% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 3 | 4.47% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16249` |
| 4 | 4.45% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20790` |
| 5 | 3.26% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17833` |
| 6 | 3.02% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 7 | 2.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 8 | 1.71% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20905` |
| 9 | 1.51% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20914` |
| 10 | 1.16% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 11 | 1.16% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18509` |
| 12 | 1.14% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 13 | 1.05% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 14 | 1.03% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 15 | 0.96% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9952` |
| 16 | 0.96% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 17 | 0.83% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |
| 18 | 0.79% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 19 | 0.77% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 20 | 0.68% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18535` |
| 21 | 0.55% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 22 | 0.53% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 23 | 0.50% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 24 | 0.50% | `net.minecraft.util.Mth.packDegrees(float) line: 183` |
| 25 | 0.44% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12574` |
| 26 | 0.44% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 27 | 0.42% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 28 | 0.42% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 29 | 0.42% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16270` |
| 30 | 0.39% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |

GC pauses: 0, total 0 ms

