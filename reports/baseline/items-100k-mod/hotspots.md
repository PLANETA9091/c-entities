# JVM hotspots (JFR ExecutionSample)

Samples: 9647

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 13.96% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 10.19% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21211` |
| 3 | 9.87% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 7.53% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 5 | 3.73% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12833` |
| 6 | 2.85% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 7 | 2.60% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11277` |
| 8 | 2.57% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11966` |
| 9 | 1.34% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 10 | 1.28% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8036` |
| 11 | 1.03% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 12 | 1.02% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 13 | 0.88% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10966` |
| 14 | 0.78% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 15 | 0.70% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 16 | 0.65% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 17 | 0.58% | `java.util.ArrayList$Itr.next() line: 1058` |
| 18 | 0.53% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 19 | 0.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 20 | 0.40% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 21 | 0.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21089` |
| 22 | 0.35% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 23 | 0.33% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 24 | 0.33% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10136` |
| 25 | 0.29% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21110` |
| 26 | 0.27% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 27 | 0.27% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 28 | 0.24% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4271` |
| 29 | 0.24% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4267` |
| 30 | 0.24% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18110` |
| 31 | 0.24% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 32 | 0.23% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14501` |
| 33 | 0.22% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4266` |
| 34 | 0.21% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 35 | 0.20% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 20067` |
| 36 | 0.20% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 37 | 0.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 38 | 0.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10972` |
| 39 | 0.18% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20943` |
| 40 | 0.18% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20946` |
| 41 | 0.17% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 42 | 0.17% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4276` |
| 43 | 0.17% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10131` |
| 44 | 0.16% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 45 | 0.16% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 46 | 0.16% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 47 | 0.16% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 48 | 0.15% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 49 | 0.15% | `ca.spottedleaf.moonrise.common.misc.NearbyPlayers$TrackedChunk.getPlayers(NearbyPlayers$NearbyMapType) line: 181` |
| 50 | 0.15% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.contains(long) line: 477` |
| 51 | 0.13% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 52 | 0.13% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 53 | 0.12% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 54 | 0.12% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18101` |
| 55 | 0.12% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10143` |
| 56 | 0.11% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 57 | 0.11% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |
| 58 | 0.11% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11955` |
| 59 | 0.11% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18061` |
| 60 | 0.11% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21220` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 12.09% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 10.35% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21097` |
| 3 | 9.87% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 7.15% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18101` |
| 5 | 4.51% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 6 | 4.10% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 2.93% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.85% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 9 | 2.32% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11916` |
| 10 | 2.07% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 11 | 1.60% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21212` |
| 12 | 1.48% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7759` |
| 13 | 1.16% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 14 | 1.00% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 15 | 0.90% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10972` |
| 16 | 0.85% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 17 | 0.75% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18111` |
| 18 | 0.75% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10120` |
| 19 | 0.68% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 20 | 0.63% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10983` |
| 21 | 0.58% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 22 | 0.54% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18066` |
| 23 | 0.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 24 | 0.39% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11966` |
| 25 | 0.38% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 26 | 0.38% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18102` |
| 27 | 0.38% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10150` |
| 28 | 0.34% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 29 | 0.30% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21221` |
| 30 | 0.28% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7522` |

GC pauses: 0, total 0 ms

