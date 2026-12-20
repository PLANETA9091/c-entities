# JVM hotspots (JFR ExecutionSample)

Samples: 9434

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.71% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22551` |
| 2 | 9.20% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 8.47% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23099` |
| 4 | 7.64% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 6.69% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.25% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13965` |
| 7 | 3.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12196` |
| 8 | 1.95% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.56% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 10 | 1.34% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22544` |
| 11 | 1.24% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8811` |
| 12 | 1.23% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 13 | 1.20% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12896` |
| 14 | 1.18% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22582` |
| 15 | 1.05% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 21700` |
| 16 | 0.99% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 17 | 0.83% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 18 | 0.82% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11011` |
| 19 | 0.57% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19737` |
| 20 | 0.52% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 21 | 0.47% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 22 | 0.46% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 23 | 0.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 24 | 0.41% | `java.util.ArrayList$Itr.next() line: 1058` |
| 25 | 0.39% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 26 | 0.38% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19694` |
| 27 | 0.38% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 28 | 0.33% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22459` |
| 29 | 0.32% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 30 | 0.31% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 31 | 0.31% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 32 | 0.29% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 33 | 0.29% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19646` |
| 34 | 0.28% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 35 | 0.25% | `net.minecraft.world.entity.Entity.getZ() line: 5140` |
| 36 | 0.25% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23098` |
| 37 | 0.25% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4923` |
| 38 | 0.25% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 39 | 0.25% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21426` |
| 40 | 0.24% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4924` |
| 41 | 0.22% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15710` |
| 42 | 0.22% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23116` |
| 43 | 0.22% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23106` |
| 44 | 0.22% | `dev.planeta9091.centities.CeHooks.rvEnsure() line: 22393` |
| 45 | 0.21% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4928` |
| 46 | 0.20% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 47 | 0.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11884` |
| 48 | 0.19% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22462` |
| 49 | 0.18% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.contains(long) line: 477` |
| 50 | 0.18% | `java.util.ArrayList.<init>(Collection) line: 191` |
| 51 | 0.17% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5173` |
| 52 | 0.17% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23093` |
| 53 | 0.17% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23096` |
| 54 | 0.17% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11018` |
| 55 | 0.17% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8823` |
| 56 | 0.17% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 57 | 0.16% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 58 | 0.16% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 59 | 0.15% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 60 | 0.15% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.82% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22424` |
| 2 | 9.73% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24373` |
| 3 | 8.06% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19686` |
| 4 | 7.64% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 6.69% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 6 | 4.25% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 7 | 3.68% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 8 | 1.95% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 9 | 1.66% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 10 | 1.52% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8534` |
| 11 | 1.49% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 12 | 1.34% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19738` |
| 13 | 1.31% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23100` |
| 14 | 1.23% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22551` |
| 15 | 1.17% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10995` |
| 16 | 0.92% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11884` |
| 17 | 0.91% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 18 | 0.90% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24182` |
| 19 | 0.90% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 20 | 0.78% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11895` |
| 21 | 0.74% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 22 | 0.61% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19694` |
| 23 | 0.55% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 24 | 0.53% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22568` |
| 25 | 0.52% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 26 | 0.49% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 27 | 0.47% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23109` |
| 28 | 0.41% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 29 | 0.41% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 30 | 0.40% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22582` |

GC pauses: 0, total 0 ms

