# JVM hotspots (JFR ExecutionSample)

Samples: 3692

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.34% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20844` |
| 2 | 5.58% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 3 | 4.23% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.90% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 3.90% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20664` |
| 6 | 3.90% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 2.63% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11671` |
| 8 | 1.63% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18517` |
| 9 | 1.46% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 10 | 1.22% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 11 | 1.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12395` |
| 12 | 1.14% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 1.06% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 14 | 1.00% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 15 | 0.87% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 16 | 0.81% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 17 | 0.79% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 18 | 0.68% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 19 | 0.62% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 20 | 0.60% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 21 | 0.57% | `java.util.ArrayList$Itr.next() line: 1058` |
| 22 | 0.54% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 23 | 0.54% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14205` |
| 24 | 0.49% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 25 | 0.49% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 26 | 0.46% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 27 | 0.43% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 28 | 0.43% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 29 | 0.38% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 30 | 0.35% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 31 | 0.35% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 32 | 0.35% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 33 | 0.33% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 34 | 0.33% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 35 | 0.33% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16259` |
| 36 | 0.30% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 37 | 0.30% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 38 | 0.30% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 39 | 0.27% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 40 | 0.27% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 41 | 0.27% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 42 | 0.27% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 43 | 0.27% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 44 | 0.24% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 45 | 0.24% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 46 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 47 | 0.22% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 48 | 0.22% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 49 | 0.22% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3819` |
| 50 | 0.22% | `sun.misc.Unsafe.getFloat(Object, long) line: 383` |
| 51 | 0.22% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17815` |
| 52 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 53 | 0.22% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 54 | 0.19% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 55 | 0.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 56 | 0.19% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 57 | 0.19% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 58 | 0.19% | `java.util.Collection.stream() line: 748` |
| 59 | 0.19% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 60 | 0.19% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue$LinkedNode.<init>(Object, MultiThreadedQueue$LinkedNode) line: 1249` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.24% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 5.36% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17806` |
| 3 | 4.23% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 4.09% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16222` |
| 5 | 2.71% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 6 | 1.95% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 7 | 1.79% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20854` |
| 8 | 1.79% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20730` |
| 9 | 1.65% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18482` |
| 10 | 1.38% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 11 | 1.27% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 12 | 1.25% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 13 | 1.16% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 14 | 1.16% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 15 | 1.00% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 16 | 0.95% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 17 | 0.92% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 18 | 0.84% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9925` |
| 19 | 0.84% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20845` |
| 20 | 0.81% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 21 | 0.81% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18508` |
| 22 | 0.73% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 23 | 0.70% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 24 | 0.70% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 25 | 0.60% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 26 | 0.57% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |
| 27 | 0.54% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 28 | 0.54% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 29 | 0.54% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 30 | 0.51% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |

GC pauses: 0, total 0 ms

