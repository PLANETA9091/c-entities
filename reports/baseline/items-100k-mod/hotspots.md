# JVM hotspots (JFR ExecutionSample)

Samples: 9335

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 11.34% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22610` |
| 2 | 10.07% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 8.15% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23235` |
| 4 | 7.26% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 6.53% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.31% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13986` |
| 7 | 2.76% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12217` |
| 8 | 1.79% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.67% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 10 | 1.47% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 11 | 1.46% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22603` |
| 12 | 1.41% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12917` |
| 13 | 1.18% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8832` |
| 14 | 0.96% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 0.87% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22641` |
| 16 | 0.82% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 17 | 0.74% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21459` |
| 18 | 0.58% | `java.util.ArrayList$Itr.next() line: 1058` |
| 19 | 0.57% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 20 | 0.55% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 21 | 0.47% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11032` |
| 22 | 0.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 23 | 0.44% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 24 | 0.41% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 25 | 0.39% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 26 | 0.39% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19770` |
| 27 | 0.32% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 28 | 0.32% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 29 | 0.31% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4944` |
| 30 | 0.29% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 31 | 0.29% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24773` |
| 32 | 0.27% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11899` |
| 33 | 0.26% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 34 | 0.26% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19679` |
| 35 | 0.25% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 36 | 0.22% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23178` |
| 37 | 0.22% | `net.minecraft.world.entity.Entity.getZ() line: 5140` |
| 38 | 0.22% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19727` |
| 39 | 0.21% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15731` |
| 40 | 0.21% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 41 | 0.21% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 21267` |
| 42 | 0.21% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11039` |
| 43 | 0.20% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 44 | 0.19% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 45 | 0.19% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 46 | 0.19% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.contains(long) line: 477` |
| 47 | 0.19% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 48 | 0.18% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23254` |
| 49 | 0.18% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22506` |
| 50 | 0.18% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11905` |
| 51 | 0.17% | `ca.spottedleaf.moonrise.common.misc.NearbyPlayers$TrackedChunk.getPlayers(NearbyPlayers$NearbyMapType) line: 181` |
| 52 | 0.17% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22540` |
| 53 | 0.17% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23266` |
| 54 | 0.16% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 55 | 0.16% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4949` |
| 56 | 0.16% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22509` |
| 57 | 0.16% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 58 | 0.15% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 59 | 0.15% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 60 | 0.15% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4945` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.19% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22457` |
| 2 | 9.20% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24964` |
| 3 | 8.48% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19719` |
| 4 | 7.26% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 6.50% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 6 | 4.12% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 7 | 3.55% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 8 | 1.77% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19771` |
| 9 | 1.75% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 10 | 1.74% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 11 | 1.61% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 12 | 1.48% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8555` |
| 13 | 1.44% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23236` |
| 14 | 0.90% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 15 | 0.87% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11016` |
| 16 | 0.85% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22627` |
| 17 | 0.78% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11905` |
| 18 | 0.77% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 19 | 0.76% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 20 | 0.76% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24773` |
| 21 | 0.74% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 22 | 0.74% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22633` |
| 23 | 0.71% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 24 | 0.70% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11916` |
| 25 | 0.66% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22641` |
| 26 | 0.57% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 27 | 0.56% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 28 | 0.47% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 29 | 0.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 30 | 0.46% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |

GC pauses: 0, total 0 ms

