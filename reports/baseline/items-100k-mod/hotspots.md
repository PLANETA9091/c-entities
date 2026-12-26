# JVM hotspots (JFR ExecutionSample)

Samples: 3747

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 12.28% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14947` |
| 2 | 4.06% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12733` |
| 3 | 3.20% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9253` |
| 4 | 2.00% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 1.73% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11453` |
| 6 | 1.71% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 7 | 1.65% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12969` |
| 8 | 1.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 9 | 1.44% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 10 | 1.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 11 | 0.80% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 12 | 0.72% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11448` |
| 13 | 0.67% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28385` |
| 14 | 0.64% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11460` |
| 15 | 0.61% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 16 | 0.56% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14793` |
| 17 | 0.53% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 18 | 0.51% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue$LinkedNode.<init>(Object, MultiThreadedQueue$LinkedNode) line: 1250` |
| 19 | 0.48% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 20 | 0.45% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 21 | 0.40% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 22 | 0.40% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 23 | 0.37% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 24 | 0.35% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 25 | 0.35% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 26 | 0.35% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 27 | 0.32% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 28 | 0.32% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 29 | 0.32% | `dev.planeta9091.centities.CeHooks.nativeItemTick(int, int, long[], int[], double[], int, int[], double[], int[], double[], int[], int[], int, long[], int[], int, Object[], Object[], byte[], float[], byte[], int[], int[], int[], int[], int, Class, Class, Class)` |
| 30 | 0.32% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12096` |
| 31 | 0.32% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8858` |
| 32 | 0.29% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 33 | 0.29% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 34 | 0.29% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List, Priority) line: 740` |
| 35 | 0.29% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 36 | 0.29% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9262` |
| 37 | 0.27% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 38 | 0.27% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 39 | 0.27% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1410` |
| 40 | 0.27% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 41 | 0.27% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 9787` |
| 42 | 0.27% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9265` |
| 43 | 0.24% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 44 | 0.24% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 45 | 0.24% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 46 | 0.21% | `dev.planeta9091.centities.CeHooks.flushUpTo(int) line: 4985` |
| 47 | 0.21% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8867` |
| 48 | 0.21% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 49 | 0.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 874` |
| 50 | 0.19% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 51 | 0.19% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 52 | 0.19% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 2447` |
| 53 | 0.19% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 54 | 0.19% | `sun.misc.Unsafe.beforeMemoryAccess() line: 1777` |
| 55 | 0.19% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5200` |
| 56 | 0.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14792` |
| 57 | 0.19% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 58 | 0.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14904` |
| 59 | 0.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12972` |
| 60 | 0.19% | `dev.planeta9091.centities.CeHooks.vec3Cached(ItemEntity, int, double, double, double) line: 5357` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.01% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.03% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 3.84% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8976` |
| 4 | 3.76% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11437` |
| 5 | 2.96% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 6 | 1.68% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11467` |
| 7 | 1.55% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 8 | 1.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 9 | 1.07% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 10 | 0.96% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 8739` |
| 11 | 0.80% | `dev.planeta9091.centities.CeHooks.updatePlayerSkipInner(Object, Object) line: 20758` |
| 12 | 0.75% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11462` |
| 13 | 0.64% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 14 | 0.61% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12585` |
| 15 | 0.56% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 16 | 0.56% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List) line: 673` |
| 17 | 0.53% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 18 | 0.51% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue.offer(Object) line: 189` |
| 19 | 0.48% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 20 | 0.45% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 21 | 0.43% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 22 | 0.40% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 23 | 0.37% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 24 | 0.37% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 25 | 0.35% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 26 | 0.35% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11612` |
| 27 | 0.32% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28447` |
| 28 | 0.32% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11734` |
| 29 | 0.29% | `com.sun.crypto.provider.CounterMode.crypt(byte[], int, int, byte[], int) line: 195` |
| 30 | 0.29% | `net.minecraft.util.StaticCache2D.lambda$map$0(StaticCache2D$MappingFunction, int, int) line: 36` |

GC pauses: 0, total 0 ms

