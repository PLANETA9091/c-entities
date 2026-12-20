# JVM hotspots (JFR ExecutionSample)

Samples: 11171

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.20% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 9.74% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22563` |
| 3 | 8.60% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23111` |
| 4 | 8.53% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 5.37% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.37% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13965` |
| 7 | 2.83% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12196` |
| 8 | 1.97% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12896` |
| 9 | 1.86% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.35% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 11 | 1.34% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 12 | 1.32% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22556` |
| 13 | 1.10% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 1.01% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8811` |
| 15 | 1.01% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21438` |
| 16 | 0.61% | `java.util.ArrayList$Itr.next() line: 1058` |
| 17 | 0.56% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11878` |
| 18 | 0.53% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 19 | 0.52% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 20 | 0.47% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 21 | 0.43% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23110` |
| 22 | 0.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 23 | 0.38% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 24 | 0.38% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 25 | 0.38% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 26 | 0.37% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11011` |
| 27 | 0.36% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 28 | 0.35% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 29 | 0.33% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23116` |
| 30 | 0.29% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22594` |
| 31 | 0.24% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 32 | 0.23% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22493` |
| 33 | 0.22% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 34 | 0.22% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4928` |
| 35 | 0.22% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 36 | 0.21% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 37 | 0.21% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19706` |
| 38 | 0.21% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23128` |
| 39 | 0.21% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22471` |
| 40 | 0.20% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23118` |
| 41 | 0.20% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22474` |
| 42 | 0.19% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23107` |
| 43 | 0.19% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11018` |
| 44 | 0.19% | `ca.spottedleaf.moonrise.common.misc.NearbyPlayers$TrackedChunk.getPlayers(NearbyPlayers$NearbyMapType) line: 181` |
| 45 | 0.19% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 21246` |
| 46 | 0.17% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 47 | 0.17% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 21251` |
| 48 | 0.17% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.contains(long) line: 477` |
| 49 | 0.17% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23105` |
| 50 | 0.16% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 51 | 0.16% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19637` |
| 52 | 0.16% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11884` |
| 53 | 0.16% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 54 | 0.16% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22657` |
| 55 | 0.16% | `net.minecraft.world.entity.Entity.getZ() line: 5140` |
| 56 | 0.15% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4924` |
| 57 | 0.15% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 58 | 0.15% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 59 | 0.14% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 60 | 0.14% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.90% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22436` |
| 2 | 10.43% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24385` |
| 3 | 9.21% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19698` |
| 4 | 8.53% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 5.34% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 6 | 4.39% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 7 | 3.64% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 8 | 2.35% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 9 | 1.85% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 10 | 1.46% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 11 | 1.44% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 12 | 1.33% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23112` |
| 13 | 1.23% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8534` |
| 14 | 1.01% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22586` |
| 15 | 0.92% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 16 | 0.82% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 17 | 0.79% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24194` |
| 18 | 0.79% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10995` |
| 19 | 0.77% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11895` |
| 20 | 0.73% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 21 | 0.66% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11884` |
| 22 | 0.61% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22594` |
| 23 | 0.60% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 24 | 0.48% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 25 | 0.47% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12896` |
| 26 | 0.43% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23121` |
| 27 | 0.42% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 28 | 0.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 29 | 0.37% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 9348` |
| 30 | 0.37% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |

GC pauses: 0, total 0 ms

