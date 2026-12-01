# JVM hotspots (JFR ExecutionSample)

Samples: 2705

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.28% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 4.14% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17654` |
| 3 | 3.55% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16316` |
| 4 | 2.99% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.22% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 6 | 1.92% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 1.59% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 8 | 1.55% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 9 | 1.52% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11550` |
| 10 | 1.52% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 1.00% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 0.89% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 0.78% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 0.70% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17688` |
| 15 | 0.67% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 16 | 0.67% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 17 | 0.63% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 18 | 0.63% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 19 | 0.59% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 20 | 0.55% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 21 | 0.55% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 22 | 0.55% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17672` |
| 23 | 0.48% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 24 | 0.48% | `java.util.HashMap.getNode(Object) line: 586` |
| 25 | 0.48% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 26 | 0.44% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 27 | 0.44% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 28 | 0.44% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3535` |
| 29 | 0.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17964` |
| 30 | 0.41% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 31 | 0.41% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 32 | 0.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 33 | 0.41% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 34 | 0.37% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 35 | 0.37% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 36 | 0.37% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 37 | 0.37% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 38 | 0.33% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 39 | 0.33% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14920` |
| 40 | 0.30% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 41 | 0.30% | `it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.add(Object) line: 416` |
| 42 | 0.30% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 43 | 0.30% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 44 | 0.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 45 | 0.26% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 46 | 0.26% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14894` |
| 47 | 0.26% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3282` |
| 48 | 0.26% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14862` |
| 49 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 874` |
| 50 | 0.22% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 51 | 0.22% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1475` |
| 52 | 0.22% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 53 | 0.22% | `com.mojang.serialization.DataResult$Instance.ap2(App, App, App) line: 434` |
| 54 | 0.22% | `java.lang.AbstractStringBuilder.append(String) line: 656` |
| 55 | 0.22% | `com.mojang.serialization.Encoder$1.encode(Object, DynamicOps, Object) line: 25` |
| 56 | 0.22% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 57 | 0.22% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5200` |
| 58 | 0.22% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11702` |
| 59 | 0.22% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14940` |
| 60 | 0.22% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.06% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14825` |
| 2 | 5.51% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17964` |
| 3 | 3.66% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 4 | 2.85% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 5 | 2.59% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 6 | 1.92% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 1.77% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 8 | 1.59% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 9 | 1.59% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9276` |
| 10 | 1.55% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11702` |
| 11 | 1.55% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 12 | 1.52% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17661` |
| 13 | 0.96% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 14 | 0.89% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16324` |
| 15 | 0.89% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 16 | 0.78% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 17 | 0.78% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 18 | 0.78% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 19 | 0.74% | `net.minecraft.util.StaticCache2D.map(StaticCache2D$MappingFunction) line: 36` |
| 20 | 0.70% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 21 | 0.67% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 22 | 0.63% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 23 | 0.55% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 24 | 0.52% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 25 | 0.48% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 26 | 0.44% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17677` |
| 27 | 0.44% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5195` |
| 28 | 0.44% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3317` |
| 29 | 0.44% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14846` |
| 30 | 0.41% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |

GC pauses: 0, total 0 ms

