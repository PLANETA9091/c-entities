# JVM hotspots (JFR ExecutionSample)

Samples: 4249

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.73% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.05% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22382` |
| 3 | 3.62% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.62% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 5 | 3.58% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.26% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12548` |
| 7 | 1.91% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21834` |
| 8 | 1.84% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 19731` |
| 9 | 1.13% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 10 | 1.11% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13474` |
| 11 | 1.06% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 12 | 0.99% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 13 | 0.94% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 14 | 0.94% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.92% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 16 | 0.78% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 17 | 0.78% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21827` |
| 18 | 0.75% | `java.util.ArrayList$Itr.next() line: 1058` |
| 19 | 0.75% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 20 | 0.75% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24201` |
| 21 | 0.68% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 22 | 0.68% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 23 | 0.66% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 24 | 0.66% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 25 | 0.59% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 26 | 0.56% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 27 | 0.54% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 28 | 0.54% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 29 | 0.47% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23382` |
| 30 | 0.45% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 31 | 0.45% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21865` |
| 32 | 0.40% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 33 | 0.38% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 34 | 0.38% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 35 | 0.35% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 36 | 0.33% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 37 | 0.33% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 38 | 0.33% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 20723` |
| 39 | 0.31% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 40 | 0.31% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 4188` |
| 41 | 0.28% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 42 | 0.28% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 43 | 0.26% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 44 | 0.26% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 45 | 0.26% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 21754` |
| 46 | 0.26% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 47 | 0.24% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 48 | 0.24% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 49 | 0.24% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 50 | 0.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 51 | 0.24% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 52 | 0.24% | `java.util.IdentityHashMap.containsKey(Object) line: 368` |
| 53 | 0.24% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 54 | 0.24% | `java.util.ImmutableCollections.listCopy(Collection) line: 191` |
| 55 | 0.21% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 56 | 0.21% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 17415` |
| 57 | 0.21% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 58 | 0.21% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 188` |
| 59 | 0.19% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 60 | 0.19% | `ca.spottedleaf.moonrise.common.misc.NearbyPlayers$TrackedChunk.getPlayers(NearbyPlayers$NearbyMapType) line: 181` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 4.71% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23656` |
| 2 | 4.12% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18983` |
| 3 | 3.72% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 17378` |
| 4 | 3.62% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 3.62% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 6 | 3.29% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 21721` |
| 7 | 2.68% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21851` |
| 8 | 2.33% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 9 | 2.07% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22392` |
| 10 | 1.93% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 19696` |
| 11 | 1.60% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 12 | 1.53% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 13 | 1.27% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 14 | 1.13% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 15 | 1.06% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 16 | 1.06% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 17 | 1.04% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 18 | 1.01% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10747` |
| 19 | 0.99% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 20 | 0.94% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 21 | 0.92% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18995` |
| 22 | 0.85% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 23 | 0.85% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 24 | 0.78% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 25 | 0.78% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 26 | 0.75% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 27 | 0.73% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 28 | 0.64% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 29 | 0.59% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 30 | 0.56% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22383` |

GC pauses: 0, total 0 ms

