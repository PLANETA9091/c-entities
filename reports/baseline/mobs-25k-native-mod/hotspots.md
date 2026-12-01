# JVM hotspots (JFR ExecutionSample)

Samples: 3340

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.75% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 5.54% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17661` |
| 3 | 2.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 4 | 2.10% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 1.98% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11550` |
| 6 | 1.83% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 1.80% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 8 | 1.77% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16323` |
| 9 | 1.59% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 10 | 1.56% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 11 | 1.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17971` |
| 12 | 0.90% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 13 | 0.87% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 0.87% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 15 | 0.84% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 16 | 0.84% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 17 | 0.75% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 18 | 0.51% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 19 | 0.51% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 20 | 0.51% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 21 | 0.48% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.task.ChunkLoadTask.<init>(ChunkTaskScheduler, ServerLevel, int, int, NewChunkHolder, Priority) line: 49` |
| 22 | 0.48% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17695` |
| 23 | 0.45% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 24 | 0.45% | `java.util.HashMap.getNode(Object) line: 586` |
| 25 | 0.42% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 26 | 0.42% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 27 | 0.42% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 28 | 0.39% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 29 | 0.36% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 30 | 0.33% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 31 | 0.33% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 32 | 0.33% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14869` |
| 33 | 0.30% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3322` |
| 34 | 0.30% | `dev.planeta9091.centities.CeHooks.pushFlags(LivingEntity) line: 3513` |
| 35 | 0.27% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 36 | 0.27% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 37 | 0.27% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock() line: 824` |
| 38 | 0.27% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 39 | 0.27% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 40 | 0.27% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 41 | 0.27% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 42 | 0.27% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 43 | 0.27% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 44 | 0.27% | `sun.misc.Unsafe.getFloat(Object, long) line: 383` |
| 45 | 0.27% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 46 | 0.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 47 | 0.24% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 48 | 0.24% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 1744` |
| 49 | 0.24% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 50 | 0.24% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 51 | 0.24% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16340` |
| 52 | 0.21% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 53 | 0.21% | `java.util.Objects.equals(Object, Object) line: 62` |
| 54 | 0.21% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 55 | 0.21% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17679` |
| 56 | 0.21% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14927` |
| 57 | 0.21% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3285` |
| 58 | 0.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 59 | 0.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 874` |
| 60 | 0.18% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.89% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17971` |
| 2 | 6.59% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14832` |
| 3 | 2.81% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 4 | 2.54% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 5 | 2.25% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 6 | 2.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 7 | 2.10% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 8 | 1.80% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 9 | 1.80% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17668` |
| 10 | 1.62% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 11 | 1.53% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 12 | 1.44% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9276` |
| 13 | 0.99% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 14 | 0.93% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 15 | 0.87% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11702` |
| 16 | 0.84% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 17 | 0.84% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16331` |
| 18 | 0.81% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14853` |
| 19 | 0.72% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |
| 20 | 0.66% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 21 | 0.57% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 22 | 0.57% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 23 | 0.54% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 24 | 0.54% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 25 | 0.51% | `net.minecraft.world.entity.Entity.isPassenger() line: 3733` |
| 26 | 0.48% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 27 | 0.48% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.createTask(int, int, ChunkAccess, NewChunkHolder, StaticCache2D, ChunkStatus, Priority) line: 659` |
| 28 | 0.42% | `com.sun.crypto.provider.CounterMode.crypt(byte[], int, int, byte[], int) line: 195` |
| 29 | 0.42% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 30 | 0.42% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3451` |

GC pauses: 0, total 0 ms

