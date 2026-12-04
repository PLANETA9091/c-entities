# JVM hotspots (JFR ExecutionSample)

Samples: 2683

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.37% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 3.91% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17974` |
| 3 | 3.35% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16636` |
| 4 | 2.24% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 1.90% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 1.64% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 7 | 1.64% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11713` |
| 8 | 1.64% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.60% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.08% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 11 | 0.97% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 0.97% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 13 | 0.93% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 14 | 0.86% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.75% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18008` |
| 16 | 0.67% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 17 | 0.67% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 18 | 0.63% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 19 | 0.63% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17992` |
| 20 | 0.56% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 21 | 0.56% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 22 | 0.48% | `java.util.HashMap.getNode(Object) line: 586` |
| 23 | 0.48% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15240` |
| 24 | 0.45% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 25 | 0.45% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 26 | 0.45% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 27 | 0.45% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 28 | 0.45% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 29 | 0.45% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 30 | 0.41% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 31 | 0.41% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 32 | 0.41% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 33 | 0.37% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 34 | 0.37% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3545` |
| 35 | 0.37% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15260` |
| 36 | 0.34% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 37 | 0.34% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 38 | 0.34% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 39 | 0.30% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 40 | 0.30% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 41 | 0.30% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 42 | 0.26% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 43 | 0.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 44 | 0.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 45 | 0.26% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1475` |
| 46 | 0.26% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 47 | 0.26% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 48 | 0.26% | `sun.misc.Unsafe.getFloat(Object, long) line: 383` |
| 49 | 0.26% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 50 | 0.22% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 51 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 874` |
| 52 | 0.22% | `java.util.HashMap.putVal(int, Object, Object, boolean, boolean) line: 647` |
| 53 | 0.22% | `java.util.HashMap.getNode(Object) line: 579` |
| 54 | 0.22% | `java.util.ArrayList$Itr.next() line: 1058` |
| 55 | 0.22% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 56 | 0.22% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 2447` |
| 57 | 0.22% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 58 | 0.22% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 59 | 0.22% | `dev.planeta9091.centities.CeHooks$NmMap.get(int) line: 13587` |
| 60 | 0.22% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3331` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.01% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15145` |
| 2 | 5.63% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18284` |
| 3 | 3.62% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 4 | 2.42% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 5 | 1.90% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 1.79% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 1.75% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9425` |
| 8 | 1.64% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17981` |
| 9 | 1.60% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 10 | 1.60% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 11 | 1.08% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11865` |
| 12 | 0.97% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 13 | 0.97% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17997` |
| 14 | 0.93% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 15 | 0.86% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 16 | 0.86% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 17 | 0.71% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 18 | 0.71% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 19 | 0.71% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 20 | 0.67% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16644` |
| 21 | 0.67% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 22 | 0.67% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 23 | 0.63% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 24 | 0.63% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 25 | 0.60% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15166` |
| 26 | 0.60% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 27 | 0.56% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |
| 28 | 0.56% | `net.minecraft.server.level.ServerLevel.isPositionEntityTicking(BlockPos) line: 2933` |
| 29 | 0.52% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 30 | 0.52% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |

GC pauses: 0, total 0 ms

