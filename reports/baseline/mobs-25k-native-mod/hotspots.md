# JVM hotspots (JFR ExecutionSample)

Samples: 5038

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.79% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 5.62% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 5.28% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 4.64% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20883` |
| 5 | 3.79% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 6 | 2.70% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11684` |
| 7 | 1.67% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18530` |
| 8 | 1.41% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12408` |
| 9 | 1.37% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.27% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 11 | 1.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 1.01% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 13 | 0.99% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 14 | 0.89% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 15 | 0.85% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 16 | 0.66% | `java.util.ArrayList$Itr.next() line: 1058` |
| 17 | 0.64% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 18 | 0.54% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 19 | 0.50% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 20 | 0.50% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 21 | 0.46% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3923` |
| 22 | 0.42% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20639` |
| 23 | 0.40% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 24 | 0.40% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 25 | 0.38% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 26 | 0.38% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19767` |
| 27 | 0.38% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 28 | 0.34% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 29 | 0.34% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 30 | 0.32% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue$LinkedNode.<init>(Object, MultiThreadedQueue$LinkedNode) line: 1250` |
| 31 | 0.32% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 32 | 0.32% | `dev.planeta9091.centities.CeHooks$NmMap.probe(int) line: 14669` |
| 33 | 0.32% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 34 | 0.30% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 35 | 0.30% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 36 | 0.28% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 37 | 0.28% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 38 | 0.28% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 39 | 0.26% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 40 | 0.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 41 | 0.26% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16330` |
| 42 | 0.24% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 43 | 0.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 44 | 0.24% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 45 | 0.24% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 46 | 0.22% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17828` |
| 47 | 0.22% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 48 | 0.22% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 49 | 0.22% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 50 | 0.20% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 51 | 0.20% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 52 | 0.20% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 53 | 0.20% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 54 | 0.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 55 | 0.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 56 | 0.18% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 57 | 0.18% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 58 | 0.18% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 59 | 0.18% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 60 | 0.18% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.29% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 5.84% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16235` |
| 3 | 5.28% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 5.00% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20769` |
| 5 | 3.69% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17819` |
| 6 | 2.84% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 7 | 2.28% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 8 | 1.81% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18495` |
| 9 | 1.69% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20893` |
| 10 | 1.61% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 11 | 1.45% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20884` |
| 12 | 1.41% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 13 | 1.37% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 14 | 1.15% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 15 | 0.99% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 16 | 0.89% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 17 | 0.77% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 18 | 0.75% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9938` |
| 19 | 0.69% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 20 | 0.69% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 21 | 0.64% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 22 | 0.50% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18521` |
| 23 | 0.50% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 24 | 0.48% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 25 | 0.46% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 26 | 0.46% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3658` |
| 27 | 0.44% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 28 | 0.42% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 29 | 0.40% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 30 | 0.40% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17784` |

GC pauses: 0, total 0 ms

