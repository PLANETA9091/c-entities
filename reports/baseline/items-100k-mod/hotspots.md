# JVM hotspots (JFR ExecutionSample)

Samples: 9103

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 12.81% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 11.90% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20468` |
| 3 | 11.13% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 8.61% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 4.69% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12528` |
| 6 | 3.74% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10972` |
| 7 | 2.11% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.86% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11661` |
| 9 | 1.40% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 10 | 1.30% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 11 | 1.25% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7795` |
| 12 | 1.19% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9831` |
| 13 | 0.92% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 14 | 0.92% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 15 | 0.82% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 16 | 0.80% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 17 | 0.64% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 18 | 0.54% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 19 | 0.49% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5078` |
| 20 | 0.45% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 21 | 0.41% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 22 | 0.41% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 23 | 0.34% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 24 | 0.30% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 25 | 0.29% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 26 | 0.27% | `java.util.ArrayList$Itr.next() line: 1058` |
| 27 | 0.26% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 28 | 0.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20368` |
| 29 | 0.25% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10661` |
| 30 | 0.25% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4224` |
| 31 | 0.24% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4219` |
| 32 | 0.24% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19669` |
| 33 | 0.23% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17730` |
| 34 | 0.22% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 35 | 0.21% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11650` |
| 36 | 0.20% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4220` |
| 37 | 0.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10667` |
| 38 | 0.18% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 39 | 0.15% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.contains(long) line: 477` |
| 40 | 0.15% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 41 | 0.15% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9838` |
| 42 | 0.14% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 43 | 0.14% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 44 | 0.14% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11153` |
| 45 | 0.14% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20212` |
| 46 | 0.14% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20214` |
| 47 | 0.13% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 48 | 0.13% | `ca.spottedleaf.moonrise.common.misc.NearbyPlayers$TrackedChunk.getPlayers(NearbyPlayers$NearbyMapType) line: 181` |
| 49 | 0.13% | `dev.planeta9091.centities.CeHooks.igetMirror(ItemEntity) line: 423` |
| 50 | 0.13% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 51 | 0.13% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7804` |
| 52 | 0.13% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17721` |
| 53 | 0.13% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5173` |
| 54 | 0.12% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 55 | 0.12% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7807` |
| 56 | 0.12% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 57 | 0.12% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1292` |
| 58 | 0.11% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 59 | 0.11% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 60 | 0.11% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.20% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 10.78% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20355` |
| 3 | 10.57% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17721` |
| 4 | 8.61% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 5.02% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 6 | 4.93% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 2.26% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.09% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 9 | 1.58% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17731` |
| 10 | 1.56% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7518` |
| 11 | 1.55% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9815` |
| 12 | 1.50% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 13 | 1.40% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 14 | 1.16% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20469` |
| 15 | 0.96% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 16 | 0.91% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 17 | 0.88% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 18 | 0.82% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10667` |
| 19 | 0.81% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17718` |
| 20 | 0.74% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10678` |
| 21 | 0.73% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11611` |
| 22 | 0.67% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 23 | 0.66% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 24 | 0.56% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17722` |
| 25 | 0.54% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 26 | 0.51% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean) line: 4713` |
| 27 | 0.38% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 28 | 0.36% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20478` |
| 29 | 0.36% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20330` |
| 30 | 0.34% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11661` |

GC pauses: 0, total 0 ms

