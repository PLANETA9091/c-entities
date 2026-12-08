# JVM hotspots (JFR ExecutionSample)

Samples: 2537

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.06% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 3.78% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18692` |
| 3 | 3.67% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.00% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16963` |
| 5 | 2.01% | `dev.planeta9091.centities.CeHooks.ubsEmpty(Entity) line: 17748` |
| 6 | 1.85% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 1.73% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 8 | 1.62% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12024` |
| 9 | 1.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.38% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 11 | 1.30% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 1.30% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 13 | 1.02% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 14 | 0.99% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 15 | 0.91% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 16 | 0.79% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18726` |
| 17 | 0.71% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 18 | 0.67% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 19 | 0.67% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19232` |
| 20 | 0.59% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 21 | 0.55% | `java.util.HashMap.getNode(Object) line: 586` |
| 22 | 0.55% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 23 | 0.55% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 24 | 0.51% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 25 | 0.51% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 26 | 0.51% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 27 | 0.47% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 28 | 0.43% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 29 | 0.39% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 30 | 0.39% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15494` |
| 31 | 0.39% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18710` |
| 32 | 0.39% | `java.util.ArrayList$Itr.next() line: 1058` |
| 33 | 0.35% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 34 | 0.35% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 35 | 0.35% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 36 | 0.35% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 37 | 0.32% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 38 | 0.32% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 39 | 0.32% | `java.util.HashMap.putVal(int, Object, Object, boolean, boolean) line: 647` |
| 40 | 0.32% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5200` |
| 41 | 0.32% | `java.lang.Double.isFinite(double) line: 1023` |
| 42 | 0.32% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 43 | 0.32% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 44 | 0.28% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue$LinkedNode.<init>(Object, MultiThreadedQueue$LinkedNode) line: 1250` |
| 45 | 0.28% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15552` |
| 46 | 0.28% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 47 | 0.24% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 48 | 0.24% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 49 | 0.24% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 50 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock() line: 824` |
| 51 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 874` |
| 52 | 0.20% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 53 | 0.20% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 54 | 0.20% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 55 | 0.20% | `dev.planeta9091.centities.CeHooks$NmMap.probe(int) line: 13891` |
| 56 | 0.20% | `sun.misc.Unsafe.beforeMemoryAccess() line: 1777` |
| 57 | 0.20% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 58 | 0.20% | `dev.planeta9091.centities.CeHooks.pushFlags(LivingEntity) line: 3552` |
| 59 | 0.20% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19114` |
| 60 | 0.20% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3574` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 8.00% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15457` |
| 2 | 5.05% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19232` |
| 3 | 3.07% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 4 | 2.09% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 5 | 2.01% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19314` |
| 6 | 1.89% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 1.85% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 8 | 1.85% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 9 | 1.77% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 10 | 1.73% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 11 | 1.73% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 12 | 1.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 13 | 1.42% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 14 | 1.30% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12176` |
| 15 | 1.18% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9568` |
| 16 | 1.18% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 17 | 1.02% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17342` |
| 18 | 0.99% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15478` |
| 19 | 0.87% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 20 | 0.71% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 21 | 0.71% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 22 | 0.55% | `java.util.HashMap.containsKey(Object) line: 603` |
| 23 | 0.55% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 24 | 0.55% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18699` |
| 25 | 0.55% | `net.minecraft.world.entity.Leashable.isLeashed() line: 49` |
| 26 | 0.51% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 27 | 0.51% | `net.minecraft.world.entity.Entity.isPassenger() line: 3733` |
| 28 | 0.43% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 29 | 0.43% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 30 | 0.43% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |

GC pauses: 0, total 0 ms

