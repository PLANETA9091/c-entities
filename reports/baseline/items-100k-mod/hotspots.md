# JVM hotspots (JFR ExecutionSample)

Samples: 8119

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 12.12% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20663` |
| 2 | 12.06% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 11.00% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 8.35% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12533` |
| 6 | 2.18% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 7 | 2.00% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11666` |
| 8 | 1.86% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10977` |
| 9 | 1.40% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 10 | 1.39% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 11 | 1.29% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10666` |
| 12 | 1.21% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 13 | 1.16% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7800` |
| 14 | 1.00% | `java.util.ArrayList$Itr.next() line: 1058` |
| 15 | 0.92% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 16 | 0.91% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 17 | 0.87% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20562` |
| 18 | 0.81% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 19 | 0.81% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 20 | 0.76% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 21 | 0.59% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 22 | 0.55% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20541` |
| 23 | 0.52% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 24 | 0.49% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 25 | 0.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 26 | 0.47% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19674` |
| 27 | 0.46% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10672` |
| 28 | 0.44% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11655` |
| 29 | 0.39% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 30 | 0.37% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 31 | 0.37% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9831` |
| 32 | 0.33% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 33 | 0.33% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9843` |
| 34 | 0.32% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 35 | 0.32% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 36 | 0.32% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9836` |
| 37 | 0.31% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 38 | 0.28% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7286` |
| 39 | 0.26% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 40 | 0.26% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17735` |
| 41 | 0.23% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4229` |
| 42 | 0.22% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 43 | 0.22% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4225` |
| 44 | 0.20% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 45 | 0.18% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 46 | 0.18% | `ca.spottedleaf.moonrise.common.misc.NearbyPlayers$TrackedChunk.getPlayers(NearbyPlayers$NearbyMapType) line: 181` |
| 47 | 0.18% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20408` |
| 48 | 0.17% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7405` |
| 49 | 0.16% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 50 | 0.16% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20406` |
| 51 | 0.16% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 52 | 0.15% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 53 | 0.15% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5173` |
| 54 | 0.15% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 55 | 0.14% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 56 | 0.12% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 57 | 0.12% | `java.util.ArrayList.add(Object, Object[], int) line: 485` |
| 58 | 0.12% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7809` |
| 59 | 0.12% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1422` |
| 60 | 0.11% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.56% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 10.21% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17726` |
| 3 | 9.80% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20549` |
| 4 | 8.35% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 4.51% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 6 | 3.41% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 2.70% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20664` |
| 9 | 2.14% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 10 | 1.77% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 11 | 1.50% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 12 | 1.49% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17736` |
| 13 | 1.43% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7523` |
| 14 | 1.23% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 15 | 1.23% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9820` |
| 16 | 1.13% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 17 | 0.96% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 18 | 0.94% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17723` |
| 19 | 0.92% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 20 | 0.86% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 21 | 0.79% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17727` |
| 22 | 0.71% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11616` |
| 23 | 0.68% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 24 | 0.62% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10672` |
| 25 | 0.55% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20524` |
| 26 | 0.55% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7286` |
| 27 | 0.49% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20673` |
| 28 | 0.49% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 29 | 0.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 30 | 0.33% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |

GC pauses: 0, total 0 ms

