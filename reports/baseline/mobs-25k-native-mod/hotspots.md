# JVM hotspots (JFR ExecutionSample)

Samples: 4987

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.62% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 6.12% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21767` |
| 3 | 5.69% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 5.03% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 3.71% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 6 | 2.97% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11951` |
| 7 | 1.52% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18797` |
| 8 | 1.48% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12675` |
| 9 | 1.34% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.24% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 11 | 1.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 1.16% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 13 | 0.92% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 14 | 0.84% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14485` |
| 15 | 0.72% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 16 | 0.64% | `java.util.ArrayList$Itr.next() line: 1058` |
| 17 | 0.52% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 18 | 0.50% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 19 | 0.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20952` |
| 20 | 0.38% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 21 | 0.38% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 22 | 0.36% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 23 | 0.36% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 24 | 0.30% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 25 | 0.30% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 26 | 0.30% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 27 | 0.30% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 28 | 0.30% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 29 | 0.30% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 30 | 0.30% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3956` |
| 31 | 0.30% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 32 | 0.28% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 33 | 0.28% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 34 | 0.26% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 20052` |
| 35 | 0.24% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 36 | 0.24% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 37 | 0.24% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 38 | 0.24% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 39 | 0.24% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16539` |
| 40 | 0.22% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 41 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 42 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 762` |
| 43 | 0.22% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 44 | 0.22% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 45 | 0.22% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 46 | 0.20% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 47 | 0.20% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 48 | 0.20% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 49 | 0.20% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 50 | 0.18% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 51 | 0.18% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 52 | 0.18% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 53 | 0.16% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 54 | 0.16% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 55 | 0.16% | `java.lang.String.hashCode() line: 2433` |
| 56 | 0.16% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3264` |
| 57 | 0.16% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 58 | 0.16% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 59 | 0.16% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 60 | 0.16% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.48% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 5.69% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 3 | 5.15% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16502` |
| 4 | 4.49% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21082` |
| 5 | 3.57% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18086` |
| 6 | 3.05% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 7 | 2.13% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 8 | 1.76% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 9 | 1.58% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21206` |
| 10 | 1.56% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18762` |
| 11 | 1.38% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 12 | 1.34% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 13 | 1.16% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 14 | 1.14% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 15 | 0.88% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |
| 16 | 0.86% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 17 | 0.78% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10205` |
| 18 | 0.68% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 19 | 0.62% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 20 | 0.58% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 21 | 0.56% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 22 | 0.56% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 23 | 0.50% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |
| 24 | 0.48% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 25 | 0.48% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 26 | 0.46% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 27 | 0.44% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 18261` |
| 28 | 0.44% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18051` |
| 29 | 0.42% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 30 | 0.40% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |

GC pauses: 0, total 0 ms

