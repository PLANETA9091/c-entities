# JVM hotspots (JFR ExecutionSample)

Samples: 2291

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.19% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 5.06% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17974` |
| 3 | 2.92% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 1.96% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 1.75% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 6 | 1.75% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 7 | 1.62% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 8 | 1.31% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16636` |
| 9 | 1.27% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.27% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 11 | 1.00% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 12 | 1.00% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 13 | 0.96% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 14 | 0.83% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18284` |
| 15 | 0.79% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 16 | 0.74% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 17 | 0.74% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 18 | 0.70% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 19 | 0.65% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11713` |
| 20 | 0.61% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 21 | 0.57% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 22 | 0.57% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 23 | 0.57% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 24 | 0.57% | `java.util.HashMap.getNode(Object) line: 586` |
| 25 | 0.52% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 26 | 0.52% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 27 | 0.52% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 28 | 0.48% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 29 | 0.44% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 30 | 0.44% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 31 | 0.39% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 32 | 0.39% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 33 | 0.39% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15214` |
| 34 | 0.35% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15182` |
| 35 | 0.35% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 36 | 0.35% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 37 | 0.31% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 38 | 0.31% | `java.util.ArrayList.isEmpty() line: 263` |
| 39 | 0.31% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3545` |
| 40 | 0.31% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 41 | 0.26% | `net.minecraft.world.level.biome.Climate$RTree.buildParameterSpace(List) line: 455` |
| 42 | 0.26% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 43 | 0.26% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18008` |
| 44 | 0.22% | `jdk.internal.classfile.impl.EntryMap.firstToken(int) line: 92` |
| 45 | 0.22% | `java.util.Objects.equals(Object, Object) line: 62` |
| 46 | 0.22% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.nextEntry() line: 655` |
| 47 | 0.22% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 48 | 0.22% | `java.lang.Class.cast(Object) line: 3491` |
| 49 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 50 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.task.ChunkLoadTask.<init>(ChunkTaskScheduler, ServerLevel, int, int, NewChunkHolder, Priority) line: 49` |
| 51 | 0.22% | `java.util.Collections.unmodifiableCollection(Collection) line: 1047` |
| 52 | 0.22% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getUpdating(int) line: 393` |
| 53 | 0.22% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 54 | 0.22% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16658` |
| 55 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 56 | 0.22% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17992` |
| 57 | 0.22% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15240` |
| 58 | 0.17% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 59 | 0.17% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock() line: 824` |
| 60 | 0.17% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 874` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.46% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15145` |
| 2 | 5.72% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18284` |
| 3 | 2.62% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 4 | 1.96% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 1.75% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 6 | 1.75% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15166` |
| 7 | 1.62% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 8 | 1.40% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 9 | 1.35% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9425` |
| 10 | 1.31% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 11 | 1.27% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 12 | 1.18% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 13 | 1.13% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 14 | 1.00% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17981` |
| 15 | 1.00% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11865` |
| 16 | 0.92% | `net.minecraft.world.entity.Leashable.isLeashed() line: 49` |
| 17 | 0.92% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 18 | 0.87% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 19 | 0.83% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 20 | 0.79% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 21 | 0.79% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16644` |
| 22 | 0.74% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 23 | 0.70% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 24 | 0.70% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 25 | 0.65% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 26 | 0.61% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 27 | 0.61% | `net.minecraft.world.entity.Entity.isPassenger() line: 3733` |
| 28 | 0.57% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 29 | 0.57% | `java.util.HashMap.containsKey(Object) line: 603` |
| 30 | 0.48% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |

GC pauses: 0, total 0 ms

