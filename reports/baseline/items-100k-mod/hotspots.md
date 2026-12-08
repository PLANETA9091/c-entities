# JVM hotspots (JFR ExecutionSample)

Samples: 4287

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.30% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 6.23% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 5.71% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 4 | 3.20% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 5 | 1.82% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 6 | 1.73% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 7 | 1.54% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 8 | 1.28% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 9 | 1.26% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.10% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9484` |
| 11 | 0.93% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16960` |
| 12 | 0.91% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 13 | 0.89% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19114` |
| 14 | 0.72% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 15 | 0.70% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 16 | 0.70% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9479` |
| 17 | 0.63% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19116` |
| 18 | 0.51% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3891` |
| 19 | 0.51% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19132` |
| 20 | 0.49% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 21 | 0.49% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 22 | 0.47% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 23 | 0.42% | `java.util.ArrayList$Itr.next() line: 1058` |
| 24 | 0.40% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 25 | 0.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19653` |
| 26 | 0.37% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 161` |
| 27 | 0.37% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9491` |
| 28 | 0.35% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 29 | 0.35% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 30 | 0.35% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3887` |
| 31 | 0.30% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 32 | 0.30% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 33 | 0.30% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 34 | 0.30% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 35 | 0.28% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 36 | 0.28% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3886` |
| 37 | 0.26% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 38 | 0.26% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 39 | 0.26% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10201` |
| 40 | 0.26% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10806` |
| 41 | 0.26% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7470` |
| 42 | 0.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 43 | 0.23% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 44 | 0.23% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 45 | 0.23% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3890` |
| 46 | 0.23% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3896` |
| 47 | 0.23% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10060` |
| 48 | 0.23% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 49 | 0.23% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 50 | 0.21% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 51 | 0.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 52 | 0.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 53 | 0.21% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 54 | 0.19% | `com.sun.crypto.provider.CounterMode.increment(byte[]) line: 169` |
| 55 | 0.19% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1410` |
| 56 | 0.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10037` |
| 57 | 0.19% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7473` |
| 58 | 0.19% | `ru.planeta9091.cebaseline.BaselinePlugin.onTickEnd(ServerTickEndEvent) line: 573` |
| 59 | 0.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10809` |
| 60 | 0.16% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.33% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 2 | 8.93% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 3 | 6.23% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 3.71% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7184` |
| 5 | 3.08% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 6 | 2.57% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9468` |
| 7 | 2.50% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 8 | 1.59% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 9 | 1.26% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 10 | 1.10% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16952` |
| 11 | 1.05% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9498` |
| 12 | 0.96% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 13 | 0.91% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 14 | 0.82% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 15 | 0.77% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10331` |
| 16 | 0.70% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6947` |
| 17 | 0.70% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9493` |
| 18 | 0.65% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 19 | 0.54% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 20 | 0.49% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 21 | 0.49% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10477` |
| 22 | 0.47% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 23 | 0.42% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 24 | 0.40% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 25 | 0.35% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 26 | 0.33% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Entity, AABB, List, Predicate) line: 327` |
| 27 | 0.30% | `com.sun.crypto.provider.CounterMode.crypt(byte[], int, int, byte[], int) line: 195` |
| 28 | 0.30% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 30` |
| 29 | 0.30% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 30 | 0.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19021` |

GC pauses: 0, total 0 ms

