# JVM hotspots (JFR ExecutionSample)

Samples: 4447

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.22% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 2 | 5.06% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.86% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20857` |
| 4 | 3.40% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 2.97% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 1.75% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 7 | 1.69% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 8 | 1.33% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 9 | 1.30% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 10 | 1.15% | `dev.planeta9091.centities.CeHooks.ubsEmpty(Entity) line: 18931` |
| 11 | 0.99% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11684` |
| 12 | 0.99% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 13 | 0.97% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 14 | 0.90% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12408` |
| 15 | 0.83% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 16 | 0.81% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 17 | 0.79% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 18 | 0.72% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 19 | 0.70% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 20 | 0.65% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 21 | 0.63% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 22 | 0.61% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 23 | 0.61% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 24 | 0.61% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 25 | 0.61% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18530` |
| 26 | 0.56% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 27 | 0.56% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 28 | 0.56% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20756` |
| 29 | 0.54% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 30 | 0.54% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 31 | 0.52% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 32 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 33 | 0.49% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18391` |
| 34 | 0.47% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16272` |
| 35 | 0.45% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 36 | 0.45% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 37 | 0.36% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 38 | 0.36% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 39 | 0.34% | `java.util.ArrayList$Itr.next() line: 1058` |
| 40 | 0.34% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20867` |
| 41 | 0.34% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 42 | 0.31% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 43 | 0.29% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 44 | 0.29% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 45 | 0.27% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 46 | 0.27% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 47 | 0.27% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 48 | 0.27% | `java.util.ImmutableCollections.listCopy(Collection) line: 191` |
| 49 | 0.27% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 50 | 0.27% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3663` |
| 51 | 0.25% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 52 | 0.25% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 53 | 0.25% | `sun.misc.Unsafe.getFloat(Object, long) line: 383` |
| 54 | 0.25% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19767` |
| 55 | 0.25% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 56 | 0.25% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 57 | 0.22% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 58 | 0.22% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 59 | 0.22% | `java.util.ImmutableCollections.listCopy(Collection) line: 188` |
| 60 | 0.22% | `net.minecraft.world.entity.Mob.requiresCustomPersistence() line: 778` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.61% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 4.95% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17819` |
| 3 | 3.64% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16235` |
| 4 | 2.97% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 2.88% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20867` |
| 6 | 2.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 7 | 1.78% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17784` |
| 8 | 1.75% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 9 | 1.73% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 10 | 1.60% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20858` |
| 11 | 1.48% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20743` |
| 12 | 1.28% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 13 | 1.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9938` |
| 14 | 1.19% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 15 | 1.19% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 16 | 1.15% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20800` |
| 17 | 0.92% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 18 | 0.83% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 19 | 0.81% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 20 | 0.79% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 21 | 0.79% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 22 | 0.76% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16256` |
| 23 | 0.74% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 24 | 0.70% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 25 | 0.67% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 17994` |
| 26 | 0.65% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18495` |
| 27 | 0.61% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18521` |
| 28 | 0.56% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 29 | 0.56% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 30 | 0.56% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |

GC pauses: 0, total 0 ms

