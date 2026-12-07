# JVM hotspots (JFR ExecutionSample)

Samples: 4426

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.23% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12164` |
| 2 | 6.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10622` |
| 3 | 5.42% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.55% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7458` |
| 5 | 2.30% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 6 | 2.01% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 1.56% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10311` |
| 8 | 1.51% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.33% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16942` |
| 10 | 1.33% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9481` |
| 11 | 1.13% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 1.06% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18728` |
| 13 | 1.02% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 14 | 0.84% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 15 | 0.70% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 161` |
| 16 | 0.66% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18730` |
| 17 | 0.59% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 18 | 0.56% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9476` |
| 19 | 0.52% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18746` |
| 20 | 0.43% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 21 | 0.43% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7063` |
| 22 | 0.41% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 23 | 0.41% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9488` |
| 24 | 0.38% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 25 | 0.38% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 26 | 0.38% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 27 | 0.36% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 28 | 0.36% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3893` |
| 29 | 0.36% | `java.util.ArrayList$Itr.next() line: 1058` |
| 30 | 0.34% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 31 | 0.32% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 32 | 0.32% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 33 | 0.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 34 | 0.29% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 35 | 0.29% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10317` |
| 36 | 0.27% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 37 | 0.27% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 38 | 0.27% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3883` |
| 39 | 0.27% | `java.lang.Double.isFinite(double) line: 1023` |
| 40 | 0.27% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3884` |
| 41 | 0.27% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 42 | 0.25% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 43 | 0.25% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1475` |
| 44 | 0.25% | `java.lang.Class.cast(Object) line: 3491` |
| 45 | 0.25% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 46 | 0.25% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19267` |
| 47 | 0.20% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 48 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 49 | 0.20% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 50 | 0.20% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |
| 51 | 0.20% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 52 | 0.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10198` |
| 53 | 0.20% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2LongHashTable$TableEntry.setValueRelease(long) line: 1486` |
| 54 | 0.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 55 | 0.18% | `java.lang.String.equals(Object) line: 1926` |
| 56 | 0.18% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7467` |
| 57 | 0.18% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3888` |
| 58 | 0.18% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3887` |
| 59 | 0.18% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7470` |
| 60 | 0.16% | `com.mojang.serialization.DataResult$Instance.ap2(App, App, App) line: 434` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.28% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 2 | 8.13% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 3 | 5.42% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 4.04% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7181` |
| 5 | 3.03% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 6 | 2.64% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9465` |
| 7 | 2.28% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 8 | 1.47% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 9 | 1.36% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 10 | 1.31% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9495` |
| 11 | 1.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10317` |
| 12 | 1.08% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16934` |
| 13 | 1.02% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 14 | 0.99% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10328` |
| 15 | 0.99% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9490` |
| 16 | 0.93% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6944` |
| 17 | 0.81% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 18 | 0.52% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 19 | 0.52% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 20 | 0.47% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 21 | 0.45% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 22 | 0.43% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 23 | 0.41% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 24 | 0.38% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 25 | 0.36% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 26 | 0.36% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 27 | 0.34% | `com.sun.crypto.provider.CounterMode.crypt(byte[], int, int, byte[], int) line: 195` |
| 28 | 0.34% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 29 | 0.32% | `java.util.ArrayList.grow(int) line: 238` |
| 30 | 0.32% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |

GC pauses: 0, total 0 ms

