# JVM hotspots (JFR ExecutionSample)

Samples: 10191

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 13.33% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 9.75% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 9.19% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20692` |
| 4 | 7.84% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 5 | 3.74% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12534` |
| 6 | 3.08% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10978` |
| 7 | 2.15% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11667` |
| 8 | 2.05% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.36% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 10 | 1.35% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 11 | 1.32% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7801` |
| 12 | 1.11% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 13 | 1.00% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 14 | 1.00% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 15 | 0.95% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20570` |
| 16 | 0.84% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 17 | 0.79% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10667` |
| 18 | 0.70% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 19 | 0.63% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 20 | 0.55% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9837` |
| 21 | 0.52% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 22 | 0.47% | `java.util.ArrayList$Itr.next() line: 1058` |
| 23 | 0.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 24 | 0.41% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 25 | 0.41% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 26 | 0.32% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17736` |
| 27 | 0.28% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14202` |
| 28 | 0.27% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 29 | 0.26% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 30 | 0.26% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4230` |
| 31 | 0.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 32 | 0.25% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10673` |
| 33 | 0.23% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 34 | 0.23% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 35 | 0.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20435` |
| 36 | 0.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20437` |
| 37 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 38 | 0.21% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 39 | 0.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20455` |
| 40 | 0.20% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 41 | 0.20% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4225` |
| 42 | 0.20% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9844` |
| 43 | 0.18% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4226` |
| 44 | 0.18% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.contains(long) line: 477` |
| 45 | 0.18% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11656` |
| 46 | 0.17% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9832` |
| 47 | 0.16% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 443` |
| 48 | 0.16% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1410` |
| 49 | 0.16% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20591` |
| 50 | 0.16% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1295` |
| 51 | 0.15% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 52 | 0.15% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4235` |
| 53 | 0.15% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 54 | 0.14% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 55 | 0.14% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 56 | 0.13% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 57 | 0.13% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 58 | 0.13% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19675` |
| 59 | 0.12% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 60 | 0.12% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.51% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 10.78% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20578` |
| 3 | 9.75% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 7.44% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17727` |
| 5 | 5.04% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 6 | 4.05% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 2.45% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.31% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20693` |
| 9 | 2.05% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 10 | 1.91% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 11 | 1.67% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11617` |
| 12 | 1.53% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7524` |
| 13 | 1.24% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17737` |
| 14 | 1.11% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 15 | 1.07% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 16 | 1.01% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9821` |
| 17 | 0.91% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 18 | 0.88% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10673` |
| 19 | 0.83% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10684` |
| 20 | 0.80% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 21 | 0.71% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 22 | 0.65% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 23 | 0.53% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9851` |
| 24 | 0.46% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 25 | 0.43% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20702` |
| 26 | 0.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 27 | 0.41% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11667` |
| 28 | 0.40% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17728` |
| 29 | 0.32% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17724` |
| 30 | 0.29% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |

GC pauses: 0, total 0 ms

