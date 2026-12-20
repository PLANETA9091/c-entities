# JVM hotspots (JFR ExecutionSample)

Samples: 10843

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.70% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22136` |
| 2 | 8.76% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 8.13% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 7.92% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22684` |
| 5 | 5.09% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.86% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13905` |
| 7 | 2.38% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12136` |
| 8 | 1.84% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.73% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22129` |
| 10 | 1.58% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12836` |
| 11 | 1.32% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 12 | 1.21% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 21285` |
| 13 | 1.14% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 1.10% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8751` |
| 15 | 0.86% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11818` |
| 16 | 0.85% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 17 | 0.82% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 18 | 0.80% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22167` |
| 19 | 0.67% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 20 | 0.50% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 21 | 0.48% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22683` |
| 22 | 0.47% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 23 | 0.45% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 24 | 0.42% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 25 | 0.42% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10951` |
| 26 | 0.41% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21011` |
| 27 | 0.40% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 28 | 0.40% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 29 | 0.36% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22044` |
| 30 | 0.30% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4863` |
| 31 | 0.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 32 | 0.28% | `java.util.ArrayList$Itr.next() line: 1058` |
| 33 | 0.28% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19322` |
| 34 | 0.27% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 35 | 0.25% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19279` |
| 36 | 0.25% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4864` |
| 37 | 0.24% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 38 | 0.24% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22066` |
| 39 | 0.23% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 40 | 0.22% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 41 | 0.21% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 42 | 0.20% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22689` |
| 43 | 0.20% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4868` |
| 44 | 0.19% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22230` |
| 45 | 0.18% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22701` |
| 46 | 0.18% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.contains(long) line: 477` |
| 47 | 0.18% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 48 | 0.18% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19210` |
| 49 | 0.17% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 50 | 0.17% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22679` |
| 51 | 0.16% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22229` |
| 52 | 0.16% | `net.minecraft.world.level.Level.paperConfig() line: 169` |
| 53 | 0.16% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 54 | 0.16% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11824` |
| 55 | 0.16% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4873` |
| 56 | 0.15% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 57 | 0.15% | `ca.spottedleaf.moonrise.common.misc.NearbyPlayers$TrackedChunk.getPlayers(NearbyPlayers$NearbyMapType) line: 181` |
| 58 | 0.15% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23771` |
| 59 | 0.15% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22691` |
| 60 | 0.15% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22165` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.00% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22009` |
| 2 | 9.42% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23958` |
| 3 | 8.13% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 7.61% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19271` |
| 5 | 5.08% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 6 | 4.21% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 7 | 4.13% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 8 | 1.88% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 9 | 1.81% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 10 | 1.43% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 11 | 1.41% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22136` |
| 12 | 1.34% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8474` |
| 13 | 1.23% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22685` |
| 14 | 1.00% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11824` |
| 15 | 0.97% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 16 | 0.93% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19323` |
| 17 | 0.93% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23767` |
| 18 | 0.91% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 19 | 0.89% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 20 | 0.86% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 21 | 0.74% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10935` |
| 22 | 0.73% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 23 | 0.69% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11835` |
| 24 | 0.59% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 25 | 0.56% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22167` |
| 26 | 0.53% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 27 | 0.46% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22694` |
| 28 | 0.45% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10965` |
| 29 | 0.44% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22153` |
| 30 | 0.41% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22159` |

GC pauses: 0, total 0 ms

