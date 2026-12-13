# JVM hotspots (JFR ExecutionSample)

Samples: 8383

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 15.97% | `java.util.HashMap.getNode(Object) line: 586` |
| 2 | 12.41% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19803` |
| 3 | 10.90% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 9.24% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.67% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12366` |
| 6 | 2.83% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10810` |
| 7 | 2.41% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.55% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11499` |
| 9 | 1.13% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 10 | 1.05% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 11 | 1.04% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7633` |
| 12 | 0.94% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 13 | 0.88% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1810` |
| 14 | 0.63% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9669` |
| 15 | 0.51% | `net.minecraft.world.entity.Entity.getUUID() line: 4506` |
| 16 | 0.50% | `java.util.ArrayList$Itr.next() line: 1058` |
| 17 | 0.45% | `net.minecraft.world.entity.Entity.getZ() line: 5140` |
| 18 | 0.41% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 19 | 0.39% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 20 | 0.38% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 21 | 0.37% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 22 | 0.36% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19703` |
| 23 | 0.35% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 24 | 0.32% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19004` |
| 25 | 0.32% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 26 | 0.29% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 27 | 0.26% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4067` |
| 28 | 0.25% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10499` |
| 29 | 0.23% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 30 | 0.23% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9676` |
| 31 | 0.21% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10505` |
| 32 | 0.21% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 33 | 0.19% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 34 | 0.18% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 35 | 0.18% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4063` |
| 36 | 0.18% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11488` |
| 37 | 0.17% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 38 | 0.17% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19547` |
| 39 | 0.17% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4062` |
| 40 | 0.16% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 41 | 0.16% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 42 | 0.16% | `net.minecraft.world.level.Level.paperConfig() line: 169` |
| 43 | 0.16% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7645` |
| 44 | 0.16% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7642` |
| 45 | 0.14% | `net.minecraft.world.level.ChunkPos.x() line: 20` |
| 46 | 0.14% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 47 | 0.14% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 48 | 0.14% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19682` |
| 49 | 0.14% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.contains(long) line: 477` |
| 50 | 0.14% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 51 | 0.14% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19549` |
| 52 | 0.13% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 53 | 0.13% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue$LinkedNode.<init>(Object, MultiThreadedQueue$LinkedNode) line: 1250` |
| 54 | 0.13% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 55 | 0.13% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 427` |
| 56 | 0.12% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 57 | 0.12% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 58 | 0.12% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5173` |
| 59 | 0.12% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9664` |
| 60 | 0.12% | `org.bukkit.craftbukkit.entity.CraftEntity.isValid() line: 510` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 15.96% | `java.util.HashMap.containsKey(Object) line: 603` |
| 2 | 13.80% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 3 | 9.63% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19690` |
| 4 | 9.24% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 4.23% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 6 | 3.94% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 2.39% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 8 | 1.94% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 9 | 1.41% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7356` |
| 10 | 1.31% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 11 | 1.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 12 | 1.19% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19804` |
| 13 | 1.18% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9653` |
| 14 | 0.95% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1446` |
| 15 | 0.85% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 16 | 0.79% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11449` |
| 17 | 0.74% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10505` |
| 18 | 0.64% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10516` |
| 19 | 0.51% | `org.bukkit.craftbukkit.entity.CraftEntity.getUniqueId() line: 614` |
| 20 | 0.50% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 21 | 0.45% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1414` |
| 22 | 0.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19665` |
| 23 | 0.43% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19813` |
| 24 | 0.41% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 25 | 0.39% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 26 | 0.37% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 27 | 0.33% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 28 | 0.30% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9683` |
| 29 | 0.29% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Entity, AABB, List, Predicate) line: 327` |
| 30 | 0.29% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7119` |

GC pauses: 0, total 0 ms

