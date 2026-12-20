# JVM hotspots (JFR ExecutionSample)

Samples: 13321

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 17.72% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 7.36% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22599` |
| 3 | 5.86% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 4.34% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23500` |
| 5 | 4.29% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.12% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 7 | 2.90% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22698` |
| 8 | 2.86% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23182` |
| 9 | 2.59% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13985` |
| 10 | 1.87% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12216` |
| 11 | 1.79% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 12 | 1.43% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22592` |
| 13 | 1.31% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 14 | 1.22% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 1.02% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12916` |
| 16 | 0.98% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11898` |
| 17 | 0.90% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22630` |
| 18 | 0.86% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 19 | 0.71% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 20 | 0.68% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 21 | 0.65% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 22 | 0.62% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22500` |
| 23 | 0.62% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8831` |
| 24 | 0.52% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11031` |
| 25 | 0.47% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.isEmpty() line: 477` |
| 26 | 0.45% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 27 | 0.44% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21458` |
| 28 | 0.43% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12886` |
| 29 | 0.41% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23513` |
| 30 | 0.40% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11904` |
| 31 | 0.39% | `java.util.ArrayList$Itr.next() line: 1058` |
| 32 | 0.38% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11026` |
| 33 | 0.36% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12905` |
| 34 | 0.34% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23195` |
| 35 | 0.32% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19726` |
| 36 | 0.31% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 37 | 0.29% | `net.minecraft.world.entity.Entity.moonrise$isHardColliding() line: 418` |
| 38 | 0.29% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23177` |
| 39 | 0.29% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23207` |
| 40 | 0.28% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 41 | 0.28% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23190` |
| 42 | 0.28% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 43 | 0.24% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 44 | 0.24% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23517` |
| 45 | 0.24% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 46 | 0.23% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 443` |
| 47 | 0.22% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 48 | 0.22% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 49 | 0.22% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 50 | 0.22% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 51 | 0.21% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22628` |
| 52 | 0.20% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 21735` |
| 53 | 0.20% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 54 | 0.18% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23166` |
| 55 | 0.18% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1876` |
| 56 | 0.17% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4948` |
| 57 | 0.17% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8843` |
| 58 | 0.17% | `ca.spottedleaf.moonrise.common.misc.NearbyPlayers$TrackedChunk.getPlayers(NearbyPlayers$NearbyMapType) line: 181` |
| 59 | 0.17% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22595` |
| 60 | 0.17% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4943` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.50% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22456` |
| 2 | 7.27% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23499` |
| 3 | 5.86% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 5.79% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22698` |
| 5 | 4.84% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24670` |
| 6 | 4.28% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19718` |
| 7 | 4.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 8 | 4.14% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 9 | 3.42% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19770` |
| 10 | 2.79% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 11 | 2.79% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12866` |
| 12 | 1.99% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 13 | 1.61% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10309` |
| 14 | 1.49% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 15 | 1.44% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23554` |
| 16 | 1.21% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23183` |
| 17 | 1.19% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 18 | 1.16% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 19 | 1.07% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11015` |
| 20 | 0.93% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8554` |
| 21 | 0.89% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22616` |
| 22 | 0.77% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24479` |
| 23 | 0.72% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 24 | 0.68% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 25 | 0.58% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11904` |
| 26 | 0.50% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 27 | 0.50% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 28 | 0.47% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23501` |
| 29 | 0.46% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 30 | 0.44% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22622` |

GC pauses: 0, total 0 ms

