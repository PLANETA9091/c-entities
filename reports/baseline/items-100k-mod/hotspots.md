# JVM hotspots (JFR ExecutionSample)

Samples: 4505

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.50% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12139` |
| 2 | 6.08% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 5.46% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10597` |
| 4 | 3.09% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7433` |
| 5 | 2.40% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 6 | 1.82% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 7 | 1.75% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10286` |
| 8 | 1.62% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 9 | 1.42% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19225` |
| 10 | 1.35% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9456` |
| 11 | 1.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 0.93% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 13 | 0.91% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 0.67% | `java.util.ArrayList$Itr.next() line: 1058` |
| 15 | 0.47% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9451` |
| 16 | 0.47% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 17 | 0.44% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3867` |
| 18 | 0.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19227` |
| 19 | 0.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19243` |
| 20 | 0.42% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 21 | 0.38% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3863` |
| 22 | 0.36% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11985` |
| 23 | 0.33% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 24 | 0.33% | `java.lang.Double.isFinite(double) line: 1023` |
| 25 | 0.33% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19764` |
| 26 | 0.33% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3862` |
| 27 | 0.33% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9463` |
| 28 | 0.31% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 29 | 0.31% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 30 | 0.31% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 31 | 0.29% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 32 | 0.29% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 33 | 0.27% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 34 | 0.27% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7038` |
| 35 | 0.27% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6919` |
| 36 | 0.24% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 37 | 0.24% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 38 | 0.24% | `ca.spottedleaf.moonrise.patches.chunk_system.util.ParallelSearchRadiusIteration.spread(ParallelSearchRadiusIteration$CustomLongArray, int) line: 271` |
| 39 | 0.24% | `net.minecraft.world.level.levelgen.material.rule.ConditionRule.lambda$compile$0(ConditionEvaluator, RuleEvaluator, int, int, int) line: 27` |
| 40 | 0.24% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue.getTailOpaque() line: 80` |
| 41 | 0.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10778` |
| 42 | 0.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10292` |
| 43 | 0.22% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 44 | 0.22% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 2447` |
| 45 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 46 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 47 | 0.20% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 48 | 0.20% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 49 | 0.20% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List, Priority) line: 741` |
| 50 | 0.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10009` |
| 51 | 0.20% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3872` |
| 52 | 0.20% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6932` |
| 53 | 0.20% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7445` |
| 54 | 0.18% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 55 | 0.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 56 | 0.18% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1410` |
| 57 | 0.18% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 58 | 0.18% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 59 | 0.18% | `java.util.concurrent.ConcurrentHashMap.get(Object) line: 951` |
| 60 | 0.18% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5192` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.76% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 9.66% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 6.08% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 3.46% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7156` |
| 5 | 3.29% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 6 | 2.51% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9440` |
| 7 | 2.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 8 | 1.80% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 9 | 1.35% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10292` |
| 10 | 1.29% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9470` |
| 11 | 1.11% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10303` |
| 12 | 0.93% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 13 | 0.93% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6919` |
| 14 | 0.87% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 15 | 0.69% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9465` |
| 16 | 0.64% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 17 | 0.55% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 18 | 0.53% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 19 | 0.49% | `ca.spottedleaf.moonrise.patches.chunk_system.util.ParallelSearchRadiusIteration.generateBFSOrder(int) line: 344` |
| 20 | 0.47% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 21 | 0.42% | `com.sun.crypto.provider.CounterMode.crypt(byte[], int, int, byte[], int) line: 195` |
| 22 | 0.40% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 23 | 0.40% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 24 | 0.36% | `net.minecraft.nbt.ListTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 74` |
| 25 | 0.33% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 26 | 0.31% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19132` |
| 27 | 0.29% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List) line: 673` |
| 28 | 0.27% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 29 | 0.27% | `java.util.HashMap.put(Object, Object) line: 619` |
| 30 | 0.27% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |

GC pauses: 0, total 0 ms

