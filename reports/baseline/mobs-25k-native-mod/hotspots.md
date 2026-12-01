# JVM hotspots (JFR ExecutionSample)

Samples: 3137

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.90% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 5.20% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17809` |
| 3 | 2.07% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 1.75% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 1.50% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16471` |
| 6 | 1.43% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 7 | 1.43% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11555` |
| 8 | 1.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 9 | 1.05% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 10 | 1.02% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 11 | 0.89% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 12 | 0.89% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 13 | 0.83% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 14 | 0.80% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 15 | 0.70% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 16 | 0.70% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 17 | 0.54% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 18 | 0.54% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 19 | 0.54% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 20 | 0.51% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 21 | 0.48% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 22 | 0.48% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 23 | 0.48% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18119` |
| 24 | 0.45% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3540` |
| 25 | 0.45% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15017` |
| 26 | 0.45% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 27 | 0.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 28 | 0.41% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 29 | 0.38% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 30 | 0.38% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 31 | 0.38% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 32 | 0.38% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15095` |
| 33 | 0.38% | `java.util.HashMap.getNode(Object) line: 586` |
| 34 | 0.35% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 35 | 0.35% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 36 | 0.35% | `net.minecraft.world.level.chunk.ProtoChunk.moonrise$getBlock(int, int, int) line: 67` |
| 37 | 0.32% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 38 | 0.32% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 39 | 0.32% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 40 | 0.32% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 41 | 0.29% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 42 | 0.29% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 43 | 0.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 44 | 0.26% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1475` |
| 45 | 0.26% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 46 | 0.26% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 47 | 0.26% | `java.util.IdentityHashMap.containsKey(Object) line: 374` |
| 48 | 0.26% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 49 | 0.26% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 50 | 0.22% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 51 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 762` |
| 52 | 0.22% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15075` |
| 53 | 0.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock() line: 824` |
| 54 | 0.19% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 2447` |
| 55 | 0.19% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 1744` |
| 56 | 0.19% | `java.util.HashMap.putVal(int, Object, Object, boolean, boolean) line: 647` |
| 57 | 0.19% | `net.minecraft.world.level.levelgen.material.rule.ConditionRule.lambda$compile$0(ConditionEvaluator, RuleEvaluator, int, int, int) line: 27` |
| 58 | 0.19% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 59 | 0.19% | `java.util.Collection.stream() line: 748` |
| 60 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 765` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.53% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14980` |
| 2 | 5.80% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18119` |
| 3 | 3.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 4 | 2.07% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 1.85% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 6 | 1.79% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 1.59% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9281` |
| 8 | 1.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 9 | 1.05% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 10 | 1.02% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16479` |
| 11 | 0.89% | `it.unimi.dsi.fastutil.objects.ReferenceCollections$UnmodifiableCollection.contains(Object) line: 344` |
| 12 | 0.89% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17816` |
| 13 | 0.86% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 14 | 0.83% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15001` |
| 15 | 0.80% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11707` |
| 16 | 0.77% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 17 | 0.73% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 18 | 0.73% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 19 | 0.70% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 20 | 0.70% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 21 | 0.64% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 22 | 0.61% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 23 | 0.57% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 24 | 0.57% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 25 | 0.54% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 26 | 0.51% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 27 | 0.51% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 28 | 0.48% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 30` |
| 29 | 0.48% | `net.minecraft.world.entity.Leashable.isLeashed() line: 49` |
| 30 | 0.45% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3322` |

GC pauses: 0, total 0 ms

