# JVM hotspots (JFR ExecutionSample)

Samples: 4873

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.33% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.25% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 3.71% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23235` |
| 4 | 3.61% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 5 | 3.34% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22610` |
| 6 | 3.08% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 1.68% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20467` |
| 8 | 1.50% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12917` |
| 9 | 1.46% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13843` |
| 10 | 1.21% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 11 | 1.21% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 12 | 1.13% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 13 | 1.13% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 14 | 1.07% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 15 | 0.99% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 16 | 0.94% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 17 | 0.94% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 18 | 0.88% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 19 | 0.80% | `java.util.ArrayList$Itr.next() line: 1058` |
| 20 | 0.80% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 21 | 0.72% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 22 | 0.68% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25509` |
| 23 | 0.62% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 24 | 0.60% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 25 | 0.57% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22603` |
| 26 | 0.53% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 27 | 0.51% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 28 | 0.49% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 29 | 0.37% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 30 | 0.33% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 31 | 0.33% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 32 | 0.33% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 33 | 0.33% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 34 | 0.33% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 35 | 0.33% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 4557` |
| 36 | 0.31% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 37 | 0.31% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 38 | 0.31% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 39 | 0.31% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 40 | 0.31% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24773` |
| 41 | 0.29% | `sun.misc.Unsafe.getFloat(Object, long) line: 383` |
| 42 | 0.27% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 43 | 0.27% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 44 | 0.27% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21459` |
| 45 | 0.25% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 46 | 0.25% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 47 | 0.25% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22641` |
| 48 | 0.23% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 49 | 0.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 50 | 0.23% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 51 | 0.23% | `net.minecraft.world.entity.Mob.requiresCustomPersistence() line: 778` |
| 52 | 0.23% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 188` |
| 53 | 0.23% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 54 | 0.21% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 55 | 0.21% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23188` |
| 56 | 0.18% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 57 | 0.18% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 58 | 0.18% | `java.util.Comparator.lambda$comparingLong$6043328a$1(ToLongFunction, Object, Object) line: 515` |
| 59 | 0.18% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 60 | 0.18% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 4.62% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19719` |
| 2 | 4.45% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22457` |
| 3 | 4.41% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18114` |
| 4 | 4.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24964` |
| 5 | 3.61% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 6 | 3.08% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 2.22% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22627` |
| 8 | 1.99% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23257` |
| 9 | 1.83% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 20432` |
| 10 | 1.70% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 11 | 1.64% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 12 | 1.60% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 13 | 1.54% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 14 | 1.42% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 15 | 1.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 16 | 1.17% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 17 | 1.11% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 18 | 1.07% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 19 | 0.99% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 20 | 0.96% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 21 | 0.84% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19731` |
| 22 | 0.80% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 23 | 0.80% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23236` |
| 24 | 0.80% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 25 | 0.72% | `net.minecraft.util.Mth.packDegrees(float) line: 183` |
| 26 | 0.72% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11116` |
| 27 | 0.66% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19771` |
| 28 | 0.60% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 29 | 0.60% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 30 | 0.60% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |

GC pauses: 0, total 0 ms

