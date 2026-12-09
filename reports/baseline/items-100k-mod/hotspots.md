# JVM hotspots (JFR ExecutionSample)

Samples: 3642

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 2 | 7.55% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 3 | 5.77% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.35% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 5 | 2.09% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 6 | 2.03% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 1.51% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9484` |
| 8 | 1.35% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.10% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.04% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16966` |
| 11 | 0.99% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19213` |
| 12 | 0.88% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 13 | 0.88% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19215` |
| 14 | 0.88% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9491` |
| 15 | 0.85% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 16 | 0.77% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 17 | 0.60% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10806` |
| 18 | 0.60% | `java.util.ArrayList$Itr.next() line: 1058` |
| 19 | 0.58% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 20 | 0.58% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19752` |
| 21 | 0.55% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 22 | 0.55% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 23 | 0.44% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7473` |
| 24 | 0.41% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 25 | 0.41% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 26 | 0.41% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 27 | 0.41% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 161` |
| 28 | 0.38% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 29 | 0.38% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7470` |
| 30 | 0.36% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 31 | 0.36% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19231` |
| 32 | 0.33% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 33 | 0.33% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 34 | 0.30% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 35 | 0.30% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 36 | 0.30% | `net.minecraft.world.level.chunk.LevelChunkSection.updateBlockCallback(int, int, int, BlockState, BlockState) line: 123` |
| 37 | 0.30% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3887` |
| 38 | 0.30% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7066` |
| 39 | 0.30% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19214` |
| 40 | 0.27% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 41 | 0.27% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 42 | 0.27% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 43 | 0.27% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 44 | 0.27% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 45 | 0.27% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3896` |
| 46 | 0.25% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 47 | 0.25% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10037` |
| 48 | 0.25% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3891` |
| 49 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 50 | 0.22% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 51 | 0.22% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6947` |
| 52 | 0.22% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9479` |
| 53 | 0.19% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 54 | 0.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 874` |
| 55 | 0.19% | `net.minecraft.world.level.chunk.ProtoChunk.moonrise$getBlock(int, int, int) line: 67` |
| 56 | 0.19% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 57 | 0.19% | `java.lang.Double.isFinite(double) line: 1023` |
| 58 | 0.19% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 59 | 0.19% | `ru.planeta9091.cebaseline.BaselinePlugin.onTickEnd(ServerTickEndEvent) line: 573` |
| 60 | 0.16% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 12.38% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 2 | 8.37% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 3 | 5.77% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 4.26% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7184` |
| 5 | 3.62% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 6 | 2.97% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9468` |
| 7 | 1.87% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 8 | 1.35% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 9 | 1.21% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10331` |
| 10 | 1.10% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 11 | 1.07% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 12 | 0.96% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16958` |
| 13 | 0.91% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6947` |
| 14 | 0.88% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9498` |
| 15 | 0.85% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 16 | 0.80% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 17 | 0.77% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9493` |
| 18 | 0.66% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 19 | 0.60% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 20 | 0.55% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 21 | 0.55% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 22 | 0.55% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7972` |
| 23 | 0.44% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 24 | 0.44% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 25 | 0.41% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 26 | 0.41% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10477` |
| 27 | 0.38% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 28 | 0.38% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9499` |
| 29 | 0.33% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 30 | 0.33% | `java.util.ArrayList.grow(int) line: 238` |

GC pauses: 0, total 0 ms

