# JVM hotspots (JFR ExecutionSample)

Samples: 8541

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.98% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20114` |
| 2 | 10.95% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 3 | 9.87% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 8.77% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 3.79% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12514` |
| 6 | 2.86% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 7 | 2.40% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10958` |
| 8 | 2.34% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 2.12% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 10 | 1.42% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10647` |
| 11 | 1.25% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7781` |
| 12 | 1.15% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 13 | 1.11% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11647` |
| 14 | 0.97% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 15 | 0.95% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 16 | 0.94% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 17 | 0.83% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20014` |
| 18 | 0.67% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9817` |
| 19 | 0.66% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 20 | 0.56% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14182` |
| 21 | 0.53% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 22 | 0.52% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 23 | 0.50% | `net.minecraft.world.entity.Entity.getZ() line: 5140` |
| 24 | 0.48% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 25 | 0.47% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 26 | 0.43% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11636` |
| 27 | 0.41% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10653` |
| 28 | 0.40% | `java.util.ArrayList$Itr.next() line: 1058` |
| 29 | 0.40% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4206` |
| 30 | 0.39% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 31 | 0.37% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4210` |
| 32 | 0.35% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19993` |
| 33 | 0.33% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7267` |
| 34 | 0.33% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9812` |
| 35 | 0.29% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4205` |
| 36 | 0.28% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19315` |
| 37 | 0.27% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 38 | 0.26% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 39 | 0.22% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7790` |
| 40 | 0.22% | `net.minecraft.world.level.Level.paperConfig() line: 169` |
| 41 | 0.20% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 42 | 0.20% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 427` |
| 43 | 0.20% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 44 | 0.20% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9824` |
| 45 | 0.18% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 46 | 0.18% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 47 | 0.18% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4215` |
| 48 | 0.18% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 49 | 0.16% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7793` |
| 50 | 0.16% | `ca.spottedleaf.moonrise.common.misc.NearbyPlayers$TrackedChunk.getPlayers(NearbyPlayers$NearbyMapType) line: 181` |
| 51 | 0.16% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 52 | 0.15% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11139` |
| 53 | 0.14% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 54 | 0.14% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 55 | 0.14% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10796` |
| 56 | 0.14% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19312` |
| 57 | 0.14% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.contains(long) line: 477` |
| 58 | 0.13% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 59 | 0.13% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10370` |
| 60 | 0.13% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.04% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 10.95% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 3 | 9.87% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 7.70% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20001` |
| 5 | 5.33% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 6 | 4.02% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 3.03% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 8 | 2.34% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 9 | 2.31% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 10 | 2.05% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20115` |
| 11 | 1.84% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 12 | 1.73% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 13 | 1.66% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7504` |
| 14 | 1.36% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9801` |
| 15 | 1.21% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 16 | 1.17% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10653` |
| 17 | 0.73% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11597` |
| 18 | 0.68% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10664` |
| 19 | 0.66% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 20 | 0.66% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 21 | 0.57% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |
| 22 | 0.50% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1414` |
| 23 | 0.48% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 24 | 0.47% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20124` |
| 25 | 0.44% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7267` |
| 26 | 0.42% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19976` |
| 27 | 0.39% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 28 | 0.37% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Entity, AABB, List, Predicate) line: 327` |
| 29 | 0.34% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 30 | 0.34% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |

GC pauses: 0, total 0 ms

