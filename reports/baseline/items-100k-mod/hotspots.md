# JVM hotspots (JFR ExecutionSample)

Samples: 9140

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 13.33% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 12.17% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20844` |
| 3 | 10.28% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 6.96% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.06% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12538` |
| 6 | 3.02% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10982` |
| 7 | 2.24% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.62% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11671` |
| 9 | 1.52% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 10 | 1.52% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 11 | 1.49% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7805` |
| 12 | 1.23% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 13 | 1.19% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 14 | 1.04% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 15 | 0.91% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 16 | 0.82% | `java.util.ArrayList$Itr.next() line: 1058` |
| 17 | 0.72% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 18 | 0.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 19 | 0.47% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9841` |
| 20 | 0.46% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 21 | 0.45% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 22 | 0.44% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19754` |
| 23 | 0.40% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17815` |
| 24 | 0.40% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 25 | 0.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20722` |
| 26 | 0.35% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 27 | 0.35% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 28 | 0.32% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 29 | 0.31% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 30 | 0.31% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 31 | 0.28% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 32 | 0.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20589` |
| 33 | 0.27% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4229` |
| 34 | 0.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 35 | 0.25% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4234` |
| 36 | 0.25% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 37 | 0.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20743` |
| 38 | 0.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10671` |
| 39 | 0.22% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9848` |
| 40 | 0.21% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4239` |
| 41 | 0.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10677` |
| 42 | 0.20% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20605` |
| 43 | 0.20% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 44 | 0.20% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11660` |
| 45 | 0.19% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 46 | 0.19% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 47 | 0.18% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 48 | 0.18% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 443` |
| 49 | 0.18% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4230` |
| 50 | 0.18% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 51 | 0.16% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20587` |
| 52 | 0.15% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 53 | 0.15% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 54 | 0.14% | `ca.spottedleaf.moonrise.common.misc.NearbyPlayers$TrackedChunk.getPlayers(NearbyPlayers$NearbyMapType) line: 181` |
| 55 | 0.14% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12384` |
| 56 | 0.14% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 57 | 0.13% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 58 | 0.13% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 59 | 0.13% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue$LinkedNode.<init>(Object, MultiThreadedQueue$LinkedNode) line: 1250` |
| 60 | 0.13% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20737` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.11% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 10.39% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20730` |
| 3 | 9.89% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17806` |
| 4 | 6.96% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 4.44% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 6 | 3.63% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 2.55% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 8 | 2.19% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 9 | 2.01% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 10 | 1.74% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7528` |
| 11 | 1.67% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17816` |
| 12 | 1.42% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11621` |
| 13 | 1.29% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20845` |
| 14 | 1.27% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 15 | 1.12% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 16 | 1.00% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10677` |
| 17 | 1.00% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 18 | 0.95% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 19 | 0.94% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9825` |
| 20 | 0.88% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10688` |
| 21 | 0.82% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 22 | 0.82% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 23 | 0.78% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 24 | 0.75% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 25 | 0.66% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17771` |
| 26 | 0.57% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20705` |
| 27 | 0.55% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20854` |
| 28 | 0.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 29 | 0.39% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17807` |
| 30 | 0.37% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9850` |

GC pauses: 0, total 0 ms

