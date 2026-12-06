# JVM hotspots (JFR ExecutionSample)

Samples: 3242

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.55% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 4.69% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18248` |
| 3 | 2.56% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 1.91% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 1.73% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16905` |
| 6 | 1.57% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11981` |
| 7 | 1.51% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 8 | 1.45% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 9 | 1.20% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 10 | 1.05% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 1.02% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 12 | 0.96% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 13 | 0.77% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18590` |
| 14 | 0.74% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 0.65% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3555` |
| 16 | 0.62% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 17 | 0.62% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 18 | 0.59% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 19 | 0.56% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 20 | 0.49% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 21 | 0.49% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 22 | 0.49% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 23 | 0.46% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 24 | 0.46% | `java.util.HashMap.getNode(Object) line: 586` |
| 25 | 0.46% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 26 | 0.43% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 27 | 0.43% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 28 | 0.43% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 29 | 0.43% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 30 | 0.43% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 31 | 0.40% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 32 | 0.37% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 33 | 0.34% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 34 | 0.34% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 35 | 0.31% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 36 | 0.31% | `java.lang.String.equals(Object) line: 1926` |
| 37 | 0.31% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 38 | 0.31% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 39 | 0.31% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15451` |
| 40 | 0.31% | `java.lang.ThreadLocal$ThreadLocalMap.getEntryAfterMiss(ThreadLocal, int, ThreadLocal$ThreadLocalMap$Entry) line: 514` |
| 41 | 0.28% | `java.math.BigInteger.implMultiplyToLen(int[], int, int[], int, int[]) line: 1863` |
| 42 | 0.28% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List, Priority) line: 741` |
| 43 | 0.28% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 44 | 0.28% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 45 | 0.28% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15509` |
| 46 | 0.28% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 47 | 0.28% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 48 | 0.25% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 49 | 0.25% | `java.lang.String.hashCode() line: 2433` |
| 50 | 0.25% | `java.lang.Class.cast(Object) line: 3491` |
| 51 | 0.25% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 52 | 0.25% | `java.util.IdentityHashMap.remove(Object) line: 541` |
| 53 | 0.22% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 54 | 0.22% | `net.minecraft.world.level.levelgen.material.rule.ConditionRule.lambda$compile$0(ConditionEvaluator, RuleEvaluator, int, int, int) line: 27` |
| 55 | 0.22% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 56 | 0.22% | `java.util.ArrayList$Itr.next() line: 1058` |
| 57 | 0.22% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 58 | 0.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 874` |
| 59 | 0.19% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 60 | 0.19% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.29% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15414` |
| 2 | 5.15% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18590` |
| 3 | 3.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 4 | 2.56% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 2.04% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 6 | 1.91% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 1.45% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 8 | 1.33% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9525` |
| 9 | 1.20% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 10 | 1.17% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 11 | 1.05% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18255` |
| 12 | 1.02% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16913` |
| 13 | 1.02% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 14 | 0.93% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15435` |
| 15 | 0.71% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 16 | 0.68% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 17 | 0.68% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 18 | 0.68% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 19 | 0.68% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 20 | 0.65% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3337` |
| 21 | 0.62% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 22 | 0.62% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12133` |
| 23 | 0.56% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 24 | 0.49% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 25 | 0.49% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 26 | 0.49% | `net.minecraft.server.level.ServerLevel.isPositionEntityTicking(BlockPos) line: 2933` |
| 27 | 0.46% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 28 | 0.43% | `com.sun.crypto.provider.CounterMode.crypt(byte[], int, int, byte[], int) line: 195` |
| 29 | 0.43% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 30 | 0.40% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List) line: 673` |

GC pauses: 0, total 0 ms

