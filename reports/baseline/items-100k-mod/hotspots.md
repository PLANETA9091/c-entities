# JVM hotspots (JFR ExecutionSample)

Samples: 9677

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 13.34% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 9.84% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20883` |
| 3 | 9.23% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 8.46% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 5 | 3.34% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12551` |
| 6 | 2.96% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10995` |
| 7 | 2.17% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11684` |
| 8 | 1.92% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.45% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 10 | 1.31% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 11 | 1.27% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7805` |
| 12 | 1.18% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 13 | 1.13% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 14 | 1.00% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 0.83% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 16 | 0.73% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10684` |
| 17 | 0.60% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 18 | 0.56% | `java.util.ArrayList$Itr.next() line: 1058` |
| 19 | 0.53% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 20 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 21 | 0.48% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 22 | 0.47% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9854` |
| 23 | 0.36% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 24 | 0.34% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17828` |
| 25 | 0.32% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 26 | 0.31% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 27 | 0.30% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4230` |
| 28 | 0.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 29 | 0.28% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 30 | 0.28% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 31 | 0.28% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 32 | 0.27% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19767` |
| 33 | 0.25% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4229` |
| 34 | 0.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20742` |
| 35 | 0.24% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4234` |
| 36 | 0.23% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17779` |
| 37 | 0.23% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 38 | 0.21% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 39 | 0.21% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 40 | 0.21% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12397` |
| 41 | 0.21% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14219` |
| 42 | 0.19% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 43 | 0.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10690` |
| 44 | 0.19% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20761` |
| 45 | 0.19% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1295` |
| 46 | 0.18% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9861` |
| 47 | 0.18% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 48 | 0.17% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20782` |
| 49 | 0.17% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4239` |
| 50 | 0.17% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 443` |
| 51 | 0.16% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 52 | 0.16% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.contains(long) line: 477` |
| 53 | 0.16% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20619` |
| 54 | 0.16% | `ca.spottedleaf.moonrise.common.misc.NearbyPlayers$TrackedChunk.getPlayers(NearbyPlayers$NearbyMapType) line: 181` |
| 55 | 0.14% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 56 | 0.14% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 57 | 0.14% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 58 | 0.13% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11685` |
| 59 | 0.13% | `net.minecraft.world.level.Level.paperConfig() line: 169` |
| 60 | 0.13% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11673` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.35% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 10.59% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20769` |
| 3 | 9.23% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 8.18% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17819` |
| 5 | 4.61% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 6 | 4.06% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 2.64% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.17% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 9 | 2.03% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20884` |
| 10 | 1.90% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 11 | 1.74% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11634` |
| 12 | 1.55% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 13 | 1.45% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7528` |
| 14 | 1.29% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17829` |
| 15 | 1.06% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 16 | 1.04% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 17 | 0.98% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10690` |
| 18 | 0.91% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 19 | 0.87% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9838` |
| 20 | 0.62% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10701` |
| 21 | 0.56% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 22 | 0.55% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 23 | 0.55% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 24 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 25 | 0.44% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17784` |
| 26 | 0.40% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20893` |
| 27 | 0.40% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20744` |
| 28 | 0.38% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9868` |
| 29 | 0.35% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11684` |
| 30 | 0.34% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |

GC pauses: 0, total 0 ms

