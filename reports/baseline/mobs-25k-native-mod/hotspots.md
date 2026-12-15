# JVM hotspots (JFR ExecutionSample)

Samples: 4499

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.89% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 2 | 4.58% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20261` |
| 3 | 3.56% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.31% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.93% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.04% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20082` |
| 7 | 1.69% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 8 | 1.47% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 9 | 1.40% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12376` |
| 10 | 1.20% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11652` |
| 11 | 1.13% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 1.09% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 13 | 0.91% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 14 | 0.91% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 15 | 0.91% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 16 | 0.80% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 17 | 0.76% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 18 | 0.76% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18225` |
| 19 | 0.69% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 20 | 0.67% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 21 | 0.67% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 22 | 0.62% | `java.util.ArrayList$Itr.next() line: 1058` |
| 23 | 0.58% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 24 | 0.51% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3644` |
| 25 | 0.51% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 26 | 0.51% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 27 | 0.49% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 28 | 0.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20161` |
| 29 | 0.44% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 30 | 0.42% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 31 | 0.40% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 32 | 0.38% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 33 | 0.38% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 34 | 0.36% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 35 | 0.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 36 | 0.36% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 37 | 0.36% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16170` |
| 38 | 0.33% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 39 | 0.33% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 40 | 0.33% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 41 | 0.33% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 42 | 0.33% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 43 | 0.31% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 181` |
| 44 | 0.29% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 45 | 0.29% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18086` |
| 46 | 0.29% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 47 | 0.27% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 48 | 0.27% | `java.util.ImmutableCollections.listCopy(Collection) line: 188` |
| 49 | 0.27% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 50 | 0.27% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14186` |
| 51 | 0.27% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 52 | 0.24% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 53 | 0.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20271` |
| 54 | 0.24% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 55 | 0.24% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 56 | 0.24% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 57 | 0.22% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 58 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 59 | 0.22% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 60 | 0.22% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.89% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 6.87% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 3 | 3.31% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 3.16% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16133` |
| 5 | 2.67% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20271` |
| 6 | 2.09% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 7 | 1.84% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 8 | 1.80% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20262` |
| 9 | 1.69% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 10 | 1.49% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20148` |
| 11 | 1.27% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 12 | 1.22% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 13 | 1.04% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9906` |
| 14 | 1.00% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 15 | 1.00% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 16 | 1.00% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 17 | 1.00% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 18 | 0.98% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 19 | 0.84% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 20 | 0.82% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 21 | 0.82% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18190` |
| 22 | 0.76% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16154` |
| 23 | 0.73% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 24 | 0.69% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 25 | 0.67% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 26 | 0.62% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 27 | 0.62% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 28 | 0.62% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 29 | 0.58% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18216` |
| 30 | 0.56% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |

GC pauses: 0, total 0 ms

