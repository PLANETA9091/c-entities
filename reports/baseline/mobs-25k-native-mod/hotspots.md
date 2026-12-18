# JVM hotspots (JFR ExecutionSample)

Samples: 3972

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.68% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 7.45% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22007` |
| 3 | 6.09% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 4.13% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 4.05% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.17% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12082` |
| 7 | 1.64% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 19037` |
| 8 | 1.56% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 9 | 1.51% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.31% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12827` |
| 11 | 1.28% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 12 | 1.03% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 13 | 0.98% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 14 | 0.83% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 15 | 0.68% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 16 | 0.65% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 17 | 0.58% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 18 | 0.55% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 19 | 0.53% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 20 | 0.50% | `java.util.ArrayList$Itr.next() line: 1058` |
| 21 | 0.50% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 22 | 0.50% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 23 | 0.48% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 24 | 0.48% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 25 | 0.45% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21192` |
| 26 | 0.43% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 27 | 0.40% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 28 | 0.38% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 29 | 0.38% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 30 | 0.35% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 31 | 0.35% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 32 | 0.35% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 33 | 0.33% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 34 | 0.33% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 35 | 0.30% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 36 | 0.30% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 181` |
| 37 | 0.30% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 38 | 0.30% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 39 | 0.28% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 40 | 0.28% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 41 | 0.28% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16779` |
| 42 | 0.28% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 43 | 0.25% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 44 | 0.25% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 45 | 0.25% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 46 | 0.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 47 | 0.23% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 48 | 0.23% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 49 | 0.23% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 50 | 0.23% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 51 | 0.23% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 52 | 0.20% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 53 | 0.20% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 54 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 55 | 0.20% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16837` |
| 56 | 0.20% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18335` |
| 57 | 0.20% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 58 | 0.18% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 59 | 0.18% | `java.util.Collection.stream() line: 748` |
| 60 | 0.18% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 8.79% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 5.77% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18326` |
| 3 | 5.09% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21322` |
| 4 | 4.36% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16742` |
| 5 | 4.13% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 2.22% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 7 | 1.81% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 19002` |
| 8 | 1.74% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21446` |
| 9 | 1.71% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 10 | 1.56% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 11 | 1.51% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 12 | 1.41% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 13 | 1.38% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 14 | 1.23% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 15 | 1.08% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 16 | 1.01% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10336` |
| 17 | 1.01% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 18 | 0.98% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 19 | 0.70% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 20 | 0.68% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 19028` |
| 21 | 0.68% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 22 | 0.63% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 23 | 0.63% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 24 | 0.60% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 25 | 0.58% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18291` |
| 26 | 0.55% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 27 | 0.53% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 28 | 0.50% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 29 | 0.50% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21437` |
| 30 | 0.48% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |

GC pauses: 0, total 0 ms

