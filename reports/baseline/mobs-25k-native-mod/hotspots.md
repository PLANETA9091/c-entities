# JVM hotspots (JFR ExecutionSample)

Samples: 4607

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.62% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 2 | 4.51% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 3 | 4.30% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20114` |
| 4 | 3.73% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 3.47% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.45% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 1.61% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20124` |
| 8 | 1.28% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 9 | 1.28% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 10 | 1.26% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 11 | 1.24% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11647` |
| 12 | 1.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 13 | 1.13% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 14 | 1.13% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 15 | 0.80% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 16 | 0.76% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 17 | 0.76% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 18 | 0.74% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12371` |
| 19 | 0.72% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19935` |
| 20 | 0.69% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 21 | 0.65% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 22 | 0.63% | `java.util.ImmutableCollections.listCopy(Collection) line: 188` |
| 23 | 0.61% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19858` |
| 24 | 0.59% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 25 | 0.56% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 26 | 0.56% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16023` |
| 27 | 0.52% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 28 | 0.52% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 29 | 0.50% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 30 | 0.48% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 17939` |
| 31 | 0.43% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18078` |
| 32 | 0.41% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14181` |
| 33 | 0.37% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3639` |
| 34 | 0.35% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 35 | 0.35% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue$LinkedNode.<init>(Object, MultiThreadedQueue$LinkedNode) line: 1250` |
| 36 | 0.35% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 37 | 0.33% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 38 | 0.33% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 188` |
| 39 | 0.33% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 40 | 0.30% | `java.util.ImmutableCollections.listCopy(Collection) line: 191` |
| 41 | 0.28% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 42 | 0.28% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 43 | 0.28% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 44 | 0.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20014` |
| 45 | 0.28% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 46 | 0.28% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 47 | 0.26% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 48 | 0.26% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 49 | 0.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock() line: 824` |
| 50 | 0.26% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 51 | 0.26% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 52 | 0.26% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 53 | 0.26% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 54 | 0.26% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 55 | 0.24% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 56 | 0.24% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 57 | 0.24% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16055` |
| 58 | 0.24% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 59 | 0.24% | `java.util.ArrayList$Itr.next() line: 1058` |
| 60 | 0.24% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 8.14% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 5.62% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 3 | 5.40% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20115` |
| 4 | 3.47% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 2.65% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15986` |
| 6 | 2.13% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20124` |
| 7 | 1.93% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 8 | 1.74% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20001` |
| 9 | 1.39% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 10 | 1.35% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9901` |
| 11 | 1.30% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 12 | 1.28% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 13 | 1.22% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16007` |
| 14 | 1.11% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 15 | 1.11% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 16 | 1.09% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 17 | 1.06% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 18 | 1.04% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 19 | 1.04% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 20 | 0.96% | `java.util.List.copyOf(Collection) line: 1191` |
| 21 | 0.82% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 22 | 0.80% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 23 | 0.76% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 24 | 0.72% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 17542` |
| 25 | 0.59% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 26 | 0.56% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18069` |
| 27 | 0.56% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 28 | 0.54% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 29 | 0.52% | `net.minecraft.world.entity.Leashable.isLeashed() line: 49` |
| 30 | 0.52% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |

GC pauses: 0, total 0 ms

