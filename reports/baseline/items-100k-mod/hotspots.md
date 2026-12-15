# JVM hotspots (JFR ExecutionSample)

Samples: 8106

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 13.03% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20261` |
| 2 | 11.78% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 3 | 11.08% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 8.24% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.92% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12519` |
| 6 | 3.50% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10963` |
| 7 | 2.44% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 8 | 2.16% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.59% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11652` |
| 10 | 1.39% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7786` |
| 11 | 1.30% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 12 | 1.16% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 13 | 0.88% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 0.88% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 15 | 0.76% | `java.util.ArrayList$Itr.next() line: 1058` |
| 16 | 0.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 17 | 0.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 18 | 0.43% | `net.minecraft.world.entity.Entity.getZ() line: 5140` |
| 19 | 0.43% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9822` |
| 20 | 0.41% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 21 | 0.39% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 22 | 0.37% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14187` |
| 23 | 0.32% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 24 | 0.30% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 25 | 0.30% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20161` |
| 26 | 0.30% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20005` |
| 27 | 0.28% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 28 | 0.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 29 | 0.25% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 30 | 0.23% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9829` |
| 31 | 0.22% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19462` |
| 32 | 0.22% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.contains(long) line: 477` |
| 33 | 0.22% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 34 | 0.21% | `org.bukkit.craftbukkit.entity.CraftItem.getHandle() line: 24` |
| 35 | 0.20% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4215` |
| 36 | 0.20% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4211` |
| 37 | 0.19% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 38 | 0.19% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 39 | 0.19% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4220` |
| 40 | 0.17% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10652` |
| 41 | 0.16% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1409` |
| 42 | 0.15% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 43 | 0.15% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 44 | 0.15% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 45 | 0.15% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10658` |
| 46 | 0.15% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20140` |
| 47 | 0.14% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 48 | 0.14% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 49 | 0.14% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 50 | 0.14% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1422` |
| 51 | 0.14% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11653` |
| 52 | 0.12% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 53 | 0.12% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 54 | 0.12% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 55 | 0.12% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 56 | 0.12% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 57 | 0.12% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5173` |
| 58 | 0.12% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1875` |
| 59 | 0.12% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 60 | 0.12% | `net.minecraft.util.Mth.floor(float) line: 63` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.43% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 11.76% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 3 | 9.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20148` |
| 4 | 8.24% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 4.65% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 6 | 4.17% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 2.55% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 8 | 2.33% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 9 | 2.15% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 10 | 2.04% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 11 | 1.65% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7509` |
| 12 | 1.30% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 13 | 1.06% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20262` |
| 14 | 0.97% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 15 | 0.96% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11602` |
| 16 | 0.85% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9806` |
| 17 | 0.84% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 18 | 0.76% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 19 | 0.68% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 20 | 0.58% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10658` |
| 21 | 0.48% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10669` |
| 22 | 0.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 23 | 0.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20271` |
| 24 | 0.43% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1414` |
| 25 | 0.42% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Entity, AABB, List, Predicate) line: 327` |
| 26 | 0.42% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9831` |
| 27 | 0.39% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |
| 28 | 0.39% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9836` |
| 29 | 0.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20123` |
| 30 | 0.32% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |

GC pauses: 0, total 0 ms

