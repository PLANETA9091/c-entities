# JVM hotspots (JFR ExecutionSample)

Samples: 8435

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 13.28% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 12.05% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21196` |
| 3 | 11.35% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 8.82% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.88% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12818` |
| 6 | 2.02% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11262` |
| 7 | 1.96% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.71% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11951` |
| 9 | 1.41% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 10 | 1.27% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8021` |
| 11 | 1.14% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 12 | 1.14% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 13 | 1.07% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10951` |
| 14 | 0.98% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 15 | 0.88% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 16 | 0.84% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21095` |
| 17 | 0.77% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 18 | 0.70% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 19 | 0.64% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 20 | 0.58% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21074` |
| 21 | 0.51% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11940` |
| 22 | 0.44% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 23 | 0.44% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 24 | 0.43% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 25 | 0.39% | `java.util.ArrayList$Itr.next() line: 1058` |
| 26 | 0.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 27 | 0.38% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 28 | 0.37% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10957` |
| 29 | 0.34% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 20052` |
| 30 | 0.32% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10121` |
| 31 | 0.30% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 32 | 0.27% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8030` |
| 33 | 0.26% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 34 | 0.26% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18095` |
| 35 | 0.25% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 36 | 0.25% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10116` |
| 37 | 0.23% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 38 | 0.23% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 39 | 0.23% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 40 | 0.19% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18087` |
| 41 | 0.19% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 42 | 0.19% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21055` |
| 43 | 0.19% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4263` |
| 44 | 0.19% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7507` |
| 45 | 0.18% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4267` |
| 46 | 0.18% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 47 | 0.18% | `net.minecraft.server.level.ChunkMap.isChunkNearPlayer(ChunkMap, ChunkPos, LevelChunk) line: 706` |
| 48 | 0.18% | `net.minecraft.world.level.Level.paperConfig() line: 169` |
| 49 | 0.17% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 50 | 0.17% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1876` |
| 51 | 0.15% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 52 | 0.15% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 53 | 0.15% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 54 | 0.14% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 55 | 0.14% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 56 | 0.14% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 57 | 0.14% | `ca.spottedleaf.moonrise.common.misc.NearbyPlayers$TrackedChunk.getPlayers(NearbyPlayers$NearbyMapType) line: 181` |
| 58 | 0.13% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 59 | 0.13% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11952` |
| 60 | 0.13% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.24% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 10.57% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18086` |
| 3 | 9.90% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21082` |
| 4 | 8.82% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 4.27% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 6 | 3.12% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 2.44% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.12% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21197` |
| 9 | 2.00% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 10 | 1.78% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 11 | 1.66% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7744` |
| 12 | 1.55% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 13 | 1.49% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18051` |
| 14 | 1.26% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 15 | 1.21% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18096` |
| 16 | 1.04% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11901` |
| 17 | 0.84% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 18 | 0.83% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 19 | 0.78% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18087` |
| 20 | 0.77% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10105` |
| 21 | 0.66% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 22 | 0.65% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 23 | 0.56% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10957` |
| 24 | 0.51% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 25 | 0.49% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7507` |
| 26 | 0.43% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21057` |
| 27 | 0.40% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21206` |
| 28 | 0.39% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 29 | 0.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 30 | 0.37% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |

GC pauses: 0, total 0 ms

