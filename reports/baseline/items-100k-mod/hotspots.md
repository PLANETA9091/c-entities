# JVM hotspots (JFR ExecutionSample)

Samples: 9887

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 11.09% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21253` |
| 2 | 9.17% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 8.74% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21421` |
| 4 | 8.37% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 6.32% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.51% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13103` |
| 7 | 3.07% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11515` |
| 8 | 2.33% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.51% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 10 | 1.41% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21284` |
| 11 | 1.35% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 12 | 1.35% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21246` |
| 13 | 1.17% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8174` |
| 14 | 1.10% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10374` |
| 15 | 1.03% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 20483` |
| 16 | 1.02% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12204` |
| 17 | 0.96% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 18 | 0.76% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 19 | 0.54% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 20 | 0.49% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20002` |
| 21 | 0.47% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 22 | 0.46% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 23 | 0.45% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 24 | 0.42% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 25 | 0.39% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 26 | 0.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 27 | 0.36% | `java.util.ArrayList$Itr.next() line: 1058` |
| 28 | 0.35% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 20209` |
| 29 | 0.32% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 30 | 0.31% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18429` |
| 31 | 0.30% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4300` |
| 32 | 0.28% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21438` |
| 33 | 0.27% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20001` |
| 34 | 0.25% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 35 | 0.25% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4295` |
| 36 | 0.25% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 20485` |
| 37 | 0.25% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 38 | 0.23% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 18520` |
| 39 | 0.23% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 40 | 0.22% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 21224` |
| 41 | 0.20% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 42 | 0.19% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4296` |
| 43 | 0.19% | `ca.spottedleaf.moonrise.common.misc.NearbyPlayers$TrackedChunk.getPlayers(NearbyPlayers$NearbyMapType) line: 181` |
| 44 | 0.19% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18477` |
| 45 | 0.19% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21420` |
| 46 | 0.18% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 47 | 0.18% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 48 | 0.18% | `net.minecraft.world.entity.Entity.getZ() line: 5140` |
| 49 | 0.17% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21415` |
| 50 | 0.17% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21282` |
| 51 | 0.17% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21428` |
| 52 | 0.16% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 53 | 0.16% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21346` |
| 54 | 0.15% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 55 | 0.15% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11210` |
| 56 | 0.15% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20017` |
| 57 | 0.15% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11204` |
| 58 | 0.15% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 59 | 0.14% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 60 | 0.14% | `net.minecraft.util.Mth.floor(float) line: 63` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.61% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 21187` |
| 2 | 10.06% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22102` |
| 3 | 8.37% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 8.13% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18469` |
| 5 | 6.30% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 6 | 4.12% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 7 | 3.72% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 8 | 2.32% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 9 | 1.61% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 18521` |
| 10 | 1.47% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10358` |
| 11 | 1.46% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 12 | 1.41% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7897` |
| 13 | 1.35% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21253` |
| 14 | 1.30% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 15 | 1.26% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21422` |
| 16 | 1.04% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21284` |
| 17 | 0.86% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 18 | 0.83% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11221` |
| 19 | 0.80% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11210` |
| 20 | 0.75% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 21 | 0.73% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 22 | 0.71% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 23 | 0.58% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 24 | 0.53% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21911` |
| 25 | 0.51% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 26 | 0.48% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 27 | 0.45% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 28 | 0.43% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 29 | 0.43% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21270` |
| 30 | 0.39% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21431` |

GC pauses: 0, total 0 ms

