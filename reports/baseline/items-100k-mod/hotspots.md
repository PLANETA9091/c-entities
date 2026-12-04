# JVM hotspots (JFR ExecutionSample)

Samples: 4630

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.44% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11681` |
| 2 | 6.13% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 5.03% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10338` |
| 4 | 2.98% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.48% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7419` |
| 6 | 2.27% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11685` |
| 7 | 1.84% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11686` |
| 8 | 1.75% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10027` |
| 9 | 1.23% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16489` |
| 10 | 1.08% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 11 | 1.04% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11688` |
| 12 | 1.02% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 13 | 0.97% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 14 | 0.95% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 15 | 0.91% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 16 | 0.84% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18122` |
| 17 | 0.73% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 18 | 0.73% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 161` |
| 19 | 0.69% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11700` |
| 20 | 0.50% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10033` |
| 21 | 0.43% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18132` |
| 22 | 0.41% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 23 | 0.39% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 24 | 0.39% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7032` |
| 25 | 0.37% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 26 | 0.37% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7428` |
| 27 | 0.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18136` |
| 28 | 0.35% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 29 | 0.35% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 30 | 0.32% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 31 | 0.32% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11683` |
| 32 | 0.30% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 33 | 0.30% | `java.util.ArrayList$Itr.next() line: 1058` |
| 34 | 0.28% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11712` |
| 35 | 0.26% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 36 | 0.26% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10519` |
| 37 | 0.26% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3857` |
| 38 | 0.26% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 39 | 0.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18124` |
| 40 | 0.24% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 41 | 0.24% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 42 | 0.24% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 43 | 0.24% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3853` |
| 44 | 0.24% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1465` |
| 45 | 0.22% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 46 | 0.22% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 47 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 48 | 0.22% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 49 | 0.22% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3852` |
| 50 | 0.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9750` |
| 51 | 0.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18461` |
| 52 | 0.22% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1467` |
| 53 | 0.19% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 54 | 0.19% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 55 | 0.19% | `java.lang.Double.isFinite(double) line: 1023` |
| 56 | 0.19% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 57 | 0.17% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 58 | 0.17% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 59 | 0.17% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 60 | 0.17% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 15.81% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 9.76% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 6.13% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 3.07% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7150` |
| 5 | 2.66% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 6 | 2.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 7 | 2.07% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1464` |
| 8 | 1.47% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16481` |
| 9 | 1.27% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 10 | 1.10% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6913` |
| 11 | 1.06% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 12 | 1.02% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10044` |
| 13 | 0.95% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 14 | 0.93% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10033` |
| 15 | 0.84% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 16 | 0.65% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11690` |
| 17 | 0.52% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 18 | 0.48% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 19 | 0.48% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 20 | 0.37% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10190` |
| 21 | 0.35% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 22 | 0.35% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Entity, AABB, List, Predicate) line: 327` |
| 23 | 0.32% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 24 | 0.32% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 25 | 0.30% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 26 | 0.30% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 27 | 0.30% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 28 | 0.28% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1472` |
| 29 | 0.26% | `it.unimi.dsi.fastutil.objects.ReferenceCollections$UnmodifiableCollection.contains(Object) line: 344` |
| 30 | 0.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18341` |

GC pauses: 0, total 0 ms

