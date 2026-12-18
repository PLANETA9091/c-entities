# JVM hotspots (JFR ExecutionSample)

Samples: 9936

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 13.53% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 9.90% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21436` |
| 3 | 8.82% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 8.27% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 5 | 4.85% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12981` |
| 6 | 2.53% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11393` |
| 7 | 2.32% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12082` |
| 8 | 1.94% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.29% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 10 | 1.22% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 11 | 1.21% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8152` |
| 12 | 1.19% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 13 | 1.14% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 14 | 0.91% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 15 | 0.74% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11082` |
| 16 | 0.67% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 17 | 0.66% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 18 | 0.55% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10252` |
| 19 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 20 | 0.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 21 | 0.45% | `java.util.ArrayList$Itr.next() line: 1058` |
| 22 | 0.45% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21295` |
| 23 | 0.40% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 24 | 0.39% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 25 | 0.37% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 26 | 0.35% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 27 | 0.33% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4278` |
| 28 | 0.33% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 29 | 0.30% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18335` |
| 30 | 0.30% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14726` |
| 31 | 0.29% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21314` |
| 32 | 0.27% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 33 | 0.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21169` |
| 34 | 0.24% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 35 | 0.24% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4273` |
| 36 | 0.23% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 37 | 0.23% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4274` |
| 38 | 0.21% | `ca.spottedleaf.moonrise.common.misc.NearbyPlayers$TrackedChunk.getPlayers(NearbyPlayers$NearbyMapType) line: 181` |
| 39 | 0.20% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue.getTailOpaque() line: 80` |
| 40 | 0.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 41 | 0.18% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 42 | 0.18% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 43 | 0.18% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 44 | 0.17% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 45 | 0.17% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21168` |
| 46 | 0.16% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 47 | 0.16% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 48 | 0.16% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8161` |
| 49 | 0.16% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10259` |
| 50 | 0.15% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 51 | 0.14% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 543` |
| 52 | 0.14% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 443` |
| 53 | 0.14% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11088` |
| 54 | 0.13% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 55 | 0.13% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21445` |
| 56 | 0.13% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 57 | 0.13% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18328` |
| 58 | 0.12% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 59 | 0.12% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 60 | 0.12% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21335` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.88% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 10.70% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21322` |
| 3 | 8.82% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 7.93% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18326` |
| 5 | 5.08% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 6 | 4.20% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 7 | 2.72% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.08% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 9 | 1.93% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 10 | 1.88% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21437` |
| 11 | 1.61% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12032` |
| 12 | 1.55% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7875` |
| 13 | 1.39% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18336` |
| 14 | 1.05% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 15 | 1.03% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 16 | 0.99% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11088` |
| 17 | 0.95% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 18 | 0.95% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10236` |
| 19 | 0.72% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 20 | 0.70% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 21 | 0.65% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11099` |
| 22 | 0.63% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10266` |
| 23 | 0.57% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18291` |
| 24 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 25 | 0.45% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 26 | 0.41% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21446` |
| 27 | 0.40% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 28 | 0.38% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12082` |
| 29 | 0.35% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18327` |
| 30 | 0.33% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |

GC pauses: 0, total 0 ms

