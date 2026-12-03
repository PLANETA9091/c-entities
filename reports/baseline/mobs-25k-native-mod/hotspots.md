# JVM hotspots (JFR ExecutionSample)

Samples: 2931

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 3.72% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17816` |
| 2 | 3.00% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 2.80% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 4 | 2.49% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18126` |
| 5 | 2.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 6 | 2.01% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 7 | 1.98% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 8 | 1.77% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 9 | 1.43% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.09% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 0.96% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 12 | 0.92% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 13 | 0.92% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11555` |
| 14 | 0.92% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 0.75% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 16 | 0.75% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15024` |
| 17 | 0.55% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 18 | 0.55% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 19 | 0.55% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3327` |
| 20 | 0.51% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 21 | 0.51% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 22 | 0.48% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 23 | 0.48% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16478` |
| 24 | 0.44% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 25 | 0.44% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 26 | 0.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 27 | 0.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 28 | 0.44% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 29 | 0.44% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 30 | 0.44% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 31 | 0.41% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15082` |
| 32 | 0.41% | `sun.misc.Unsafe.getFloat(Object, long) line: 383` |
| 33 | 0.38% | `java.util.HashMap.getNode(Object) line: 586` |
| 34 | 0.38% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15056` |
| 35 | 0.38% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 36 | 0.38% | `dev.planeta9091.centities.CeHooks.pushFlags(LivingEntity) line: 3518` |
| 37 | 0.34% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 38 | 0.34% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 39 | 0.34% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17850` |
| 40 | 0.34% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17834` |
| 41 | 0.34% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 42 | 0.34% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 43 | 0.31% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 44 | 0.31% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 45 | 0.27% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 46 | 0.27% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 47 | 0.27% | `java.util.HashMap.putVal(int, Object, Object, boolean, boolean) line: 647` |
| 48 | 0.27% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 49 | 0.24% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 50 | 0.24% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3540` |
| 51 | 0.24% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 52 | 0.24% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5188` |
| 53 | 0.20% | `java.util.Objects.equals(Object, Object) line: 62` |
| 54 | 0.20% | `jdk.internal.misc.Unsafe.allocateInstance(Class)` |
| 55 | 0.20% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 56 | 0.20% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 57 | 0.20% | `java.util.HashMap.getNode(Object) line: 588` |
| 58 | 0.20% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 59 | 0.20% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 60 | 0.20% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 4.71% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18126` |
| 2 | 3.72% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14987` |
| 3 | 3.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 4 | 2.76% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 5 | 2.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 6 | 1.94% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 7 | 1.88% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 8 | 1.81% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9281` |
| 9 | 1.71% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15008` |
| 10 | 1.43% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 11 | 1.43% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 12 | 1.09% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 13 | 1.09% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17823` |
| 14 | 0.99% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 15 | 0.96% | `net.minecraft.world.entity.Leashable.isLeashed() line: 49` |
| 16 | 0.92% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 17 | 0.92% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11707` |
| 18 | 0.89% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 19 | 0.82% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 20 | 0.78% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 21 | 0.75% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16486` |
| 22 | 0.68% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 23 | 0.58% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 24 | 0.55% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 25 | 0.55% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 26 | 0.51% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 27 | 0.44% | `com.sun.crypto.provider.CounterMode.crypt(byte[], int, int, byte[], int) line: 195` |
| 28 | 0.44% | `java.util.HashMap.put(Object, Object) line: 619` |
| 29 | 0.44% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 30 | 0.44% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |

GC pauses: 0, total 0 ms

