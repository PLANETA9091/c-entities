# JVM hotspots (JFR ExecutionSample)

Samples: 3806

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.83% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 4.15% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 3 | 3.21% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11996` |
| 4 | 2.52% | `dev.planeta9091.centities.CeHooks.ubsEmpty(Entity) line: 17859` |
| 5 | 2.36% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.08% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 1.81% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17458` |
| 8 | 1.52% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 9 | 1.50% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18803` |
| 10 | 1.45% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19343` |
| 11 | 1.18% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 12 | 1.00% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18837` |
| 13 | 0.95% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 0.74% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 15 | 0.68% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 16 | 0.66% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 17 | 0.60% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 18 | 0.60% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 19 | 0.55% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 17319` |
| 20 | 0.50% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 21 | 0.47% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 22 | 0.47% | `net.minecraft.world.entity.Mob.requiresCustomPersistence() line: 778` |
| 23 | 0.45% | `java.util.HashMap.getNode(Object) line: 586` |
| 24 | 0.42% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 25 | 0.39% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15466` |
| 26 | 0.39% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 27 | 0.37% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 28 | 0.37% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 29 | 0.37% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 30 | 0.34% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 874` |
| 31 | 0.34% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 32 | 0.34% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18821` |
| 33 | 0.32% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 34 | 0.32% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19225` |
| 35 | 0.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock() line: 824` |
| 36 | 0.29% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 37 | 0.29% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3579` |
| 38 | 0.26% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 39 | 0.26% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 40 | 0.26% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 41 | 0.26% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15524` |
| 42 | 0.26% | `java.util.ArrayList$Itr.next() line: 1058` |
| 43 | 0.26% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 44 | 0.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 45 | 0.24% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.NewChunkHolder.lambda$setGenerationTask$0(ChunkProgressionTask, ChunkStatus, List, ChunkAccess, Throwable) line: 1622` |
| 46 | 0.24% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 47 | 0.24% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 48 | 0.24% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4627` |
| 49 | 0.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 50 | 0.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 51 | 0.21% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 1744` |
| 52 | 0.21% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1156` |
| 53 | 0.21% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 54 | 0.21% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 55 | 0.21% | `sun.misc.Unsafe.getFloat(Object, long) line: 383` |
| 56 | 0.18% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 57 | 0.18% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 58 | 0.18% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 2447` |
| 59 | 0.18% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 60 | 0.18% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.78% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15429` |
| 2 | 4.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 3 | 3.70% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 4 | 3.18% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19343` |
| 5 | 2.55% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19425` |
| 6 | 2.50% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 7 | 2.36% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 8 | 2.29% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 9 | 1.94% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 17423` |
| 10 | 1.42% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9540` |
| 11 | 1.37% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 12 | 1.18% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 13 | 1.08% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 14 | 0.81% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16922` |
| 15 | 0.74% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 16 | 0.68% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 17 | 0.66% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 18 | 0.66% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12148` |
| 19 | 0.66% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 20 | 0.63% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 21 | 0.63% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 22 | 0.58% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15450` |
| 23 | 0.50% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 24 | 0.47% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17449` |
| 25 | 0.47% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17453` |
| 26 | 0.45% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 27 | 0.42% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 28 | 0.42% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18810` |
| 29 | 0.39% | `java.util.HashMap.containsKey(Object) line: 603` |
| 30 | 0.39% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2614` |

GC pauses: 0, total 0 ms

