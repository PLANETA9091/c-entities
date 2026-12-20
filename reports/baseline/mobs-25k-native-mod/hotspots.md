# JVM hotspots (JFR ExecutionSample)

Samples: 4688

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.31% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.63% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 3.92% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 4 | 3.48% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23099` |
| 5 | 2.82% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 2.50% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12896` |
| 7 | 2.05% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22551` |
| 8 | 1.28% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20434` |
| 9 | 1.11% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 10 | 1.11% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 11 | 1.11% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 12 | 0.96% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 0.94% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13822` |
| 14 | 0.92% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 15 | 0.83% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 16 | 0.83% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22544` |
| 17 | 0.81% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 18 | 0.75% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24918` |
| 19 | 0.68% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 20 | 0.66% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 21 | 0.62% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 22 | 0.58% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 23 | 0.49% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 24 | 0.47% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 25 | 0.47% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 26 | 0.41% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 27 | 0.41% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21426` |
| 28 | 0.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 29 | 0.38% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 30 | 0.36% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 31 | 0.36% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 32 | 0.36% | `java.util.ArrayList$Itr.next() line: 1058` |
| 33 | 0.34% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 34 | 0.34% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 35 | 0.34% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 36 | 0.32% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 37 | 0.32% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 38 | 0.30% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 39 | 0.30% | `dev.planeta9091.centities.CeHooks$NmMap.probe(int) line: 16515` |
| 40 | 0.30% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 41 | 0.30% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 42 | 0.28% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 43 | 0.28% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15709` |
| 44 | 0.28% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 45 | 0.26% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 46 | 0.26% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 47 | 0.26% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23106` |
| 48 | 0.23% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 49 | 0.23% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 50 | 0.23% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 51 | 0.23% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 52 | 0.23% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 53 | 0.23% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 188` |
| 54 | 0.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 55 | 0.21% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.task.ChunkLoadTask.<init>(ChunkTaskScheduler, ServerLevel, int, int, NewChunkHolder, Priority) line: 49` |
| 56 | 0.21% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 57 | 0.21% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 58 | 0.21% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 4536` |
| 59 | 0.19% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 60 | 0.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 4.63% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 2 | 4.39% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24373` |
| 3 | 4.07% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18081` |
| 4 | 3.56% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22424` |
| 5 | 3.16% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19686` |
| 6 | 2.82% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 7 | 2.56% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.15% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 9 | 2.15% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23109` |
| 10 | 1.51% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22568` |
| 11 | 1.34% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 20399` |
| 12 | 1.17% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 13 | 1.07% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 14 | 1.02% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 15 | 0.98% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 16 | 0.94% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23100` |
| 17 | 0.90% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 18 | 0.87% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 19 | 0.83% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 20 | 0.83% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 21 | 0.83% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 22 | 0.77% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19698` |
| 23 | 0.70% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11095` |
| 24 | 0.70% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 25 | 0.70% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 26 | 0.68% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20425` |
| 27 | 0.66% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 28 | 0.66% | `net.minecraft.util.Mth.packDegrees(float) line: 183` |
| 29 | 0.49% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 30 | 0.49% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |

GC pauses: 0, total 0 ms

