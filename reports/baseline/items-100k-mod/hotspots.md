# JVM hotspots (JFR ExecutionSample)

Samples: 8288

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 13.15% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 11.70% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20857` |
| 3 | 11.26% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 8.96% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.49% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12551` |
| 6 | 2.03% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10995` |
| 7 | 1.60% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.59% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 9 | 1.48% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11684` |
| 10 | 1.46% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 11 | 1.12% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 12 | 1.05% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 13 | 1.01% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7805` |
| 14 | 0.92% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 15 | 0.90% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10684` |
| 16 | 0.84% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20756` |
| 17 | 0.83% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 18 | 0.80% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 19 | 0.71% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 20 | 0.71% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 21 | 0.54% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9854` |
| 22 | 0.52% | `java.util.ArrayList$Itr.next() line: 1058` |
| 23 | 0.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 24 | 0.46% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19767` |
| 25 | 0.46% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11673` |
| 26 | 0.45% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 27 | 0.40% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10690` |
| 28 | 0.39% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 29 | 0.36% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20735` |
| 30 | 0.33% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 31 | 0.33% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7291` |
| 32 | 0.33% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 33 | 0.31% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 34 | 0.30% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 35 | 0.28% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 36 | 0.28% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 37 | 0.28% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9849` |
| 38 | 0.24% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 39 | 0.19% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4230` |
| 40 | 0.19% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 41 | 0.18% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 42 | 0.17% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4229` |
| 43 | 0.17% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17820` |
| 44 | 0.17% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.contains(long) line: 477` |
| 45 | 0.16% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 46 | 0.16% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 47 | 0.16% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 48 | 0.16% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7814` |
| 49 | 0.16% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20602` |
| 50 | 0.16% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1875` |
| 51 | 0.14% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 52 | 0.14% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 53 | 0.14% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9861` |
| 54 | 0.13% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 55 | 0.13% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 56 | 0.13% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4234` |
| 57 | 0.13% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4239` |
| 58 | 0.13% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 59 | 0.13% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17828` |
| 60 | 0.12% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.72% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 10.67% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17819` |
| 3 | 10.39% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20743` |
| 4 | 8.96% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 3.97% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 6 | 3.78% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 2.17% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.11% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20858` |
| 9 | 1.77% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 10 | 1.71% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 11 | 1.58% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17829` |
| 12 | 1.53% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 13 | 1.28% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7528` |
| 14 | 1.27% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17784` |
| 15 | 1.24% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 16 | 1.16% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 17 | 1.12% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9838` |
| 18 | 0.86% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 19 | 0.83% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11634` |
| 20 | 0.68% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 21 | 0.63% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10690` |
| 22 | 0.63% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 23 | 0.60% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 24 | 0.60% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17820` |
| 25 | 0.54% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20718` |
| 26 | 0.52% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 27 | 0.48% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7291` |
| 28 | 0.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 29 | 0.47% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20867` |
| 30 | 0.37% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9868` |

GC pauses: 0, total 0 ms

