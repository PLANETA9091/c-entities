# JVM hotspots (JFR ExecutionSample)

Samples: 8691

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 12.99% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 12.66% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20904` |
| 3 | 10.56% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 9.06% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.53% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12565` |
| 6 | 3.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11009` |
| 7 | 2.26% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.93% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11698` |
| 9 | 1.36% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 10 | 1.35% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7805` |
| 11 | 1.28% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 12 | 1.02% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 13 | 0.92% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 14 | 0.67% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 15 | 0.66% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 16 | 0.64% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9868` |
| 17 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 18 | 0.43% | `java.util.ArrayList$Itr.next() line: 1058` |
| 19 | 0.41% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 20 | 0.40% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 21 | 0.39% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 22 | 0.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 23 | 0.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20782` |
| 24 | 0.35% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17842` |
| 25 | 0.28% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 26 | 0.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 27 | 0.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 28 | 0.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20803` |
| 29 | 0.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20763` |
| 30 | 0.24% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4230` |
| 31 | 0.23% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 32 | 0.23% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 33 | 0.22% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11687` |
| 34 | 0.22% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4229` |
| 35 | 0.21% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 36 | 0.21% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 37 | 0.20% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 38 | 0.18% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 39 | 0.18% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 40 | 0.18% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10698` |
| 41 | 0.18% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9875` |
| 42 | 0.17% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 43 | 0.17% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19781` |
| 44 | 0.16% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10704` |
| 45 | 0.16% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 46 | 0.16% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9863` |
| 47 | 0.15% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4239` |
| 48 | 0.14% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17840` |
| 49 | 0.14% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 443` |
| 50 | 0.14% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.contains(long) line: 477` |
| 51 | 0.13% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 52 | 0.13% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 53 | 0.13% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 54 | 0.13% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 55 | 0.13% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17793` |
| 56 | 0.13% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7817` |
| 57 | 0.13% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20640` |
| 58 | 0.12% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10421` |
| 59 | 0.12% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 60 | 0.12% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1422` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.26% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 10.15% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17833` |
| 3 | 9.86% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20790` |
| 4 | 9.06% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 4.23% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 6 | 3.72% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 2.36% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.32% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 9 | 2.22% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 10 | 1.59% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7528` |
| 11 | 1.48% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11648` |
| 12 | 1.39% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 13 | 1.14% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9852` |
| 14 | 1.05% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17798` |
| 15 | 1.01% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 16 | 0.97% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 17 | 0.85% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17843` |
| 18 | 0.81% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20905` |
| 19 | 0.79% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 20 | 0.77% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10704` |
| 21 | 0.75% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 22 | 0.74% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10715` |
| 23 | 0.58% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 24 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 25 | 0.45% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17834` |
| 26 | 0.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20914` |
| 27 | 0.43% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 28 | 0.41% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11698` |
| 29 | 0.31% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 30 | 0.30% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20765` |

GC pauses: 0, total 0 ms

