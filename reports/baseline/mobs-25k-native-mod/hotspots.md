# JVM hotspots (JFR ExecutionSample)

Samples: 3404

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.67% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14353` |
| 2 | 4.70% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17009` |
| 3 | 2.17% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 2.06% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15729` |
| 5 | 1.88% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11142` |
| 6 | 1.76% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 1.70% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 8 | 1.47% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.32% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 10 | 1.12% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 11 | 1.06% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 12 | 0.82% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 0.65% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 14 | 0.62% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 15 | 0.50% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 16 | 0.50% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 17 | 0.50% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 18 | 0.50% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17287` |
| 19 | 0.47% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 20 | 0.47% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 21 | 0.47% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 22 | 0.47% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 23 | 0.44% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 24 | 0.44% | `java.util.ArrayList$Itr.next() line: 1058` |
| 25 | 0.44% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3296` |
| 26 | 0.41% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 27 | 0.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 28 | 0.41% | `java.lang.invoke.VarHandleReferences$Array.getVolatile(VarHandle, Object, int) line: 604` |
| 29 | 0.38% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 30 | 0.38% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 31 | 0.38% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 32 | 0.38% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 33 | 0.35% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 34 | 0.35% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 35 | 0.35% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue$LinkedNode.compareExchangeNextVolatile(MultiThreadedQueue$LinkedNode, MultiThreadedQueue$LinkedNode) line: 1319` |
| 36 | 0.35% | `java.util.HashMap.getNode(Object) line: 586` |
| 37 | 0.35% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 38 | 0.35% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 39 | 0.32% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 40 | 0.32% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 41 | 0.29% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 2447` |
| 42 | 0.29% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17028` |
| 43 | 0.29% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.removeEntity(Entity, int) line: 314` |
| 44 | 0.26% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 45 | 0.26% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 46 | 0.26% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 47 | 0.24% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 48 | 0.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 49 | 0.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 50 | 0.24% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 51 | 0.24% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 52 | 0.24% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14341` |
| 53 | 0.24% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14359` |
| 54 | 0.24% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5200` |
| 55 | 0.24% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5173` |
| 56 | 0.24% | `dev.planeta9091.centities.CeHooks$NmMap.probe(int) line: 12990` |
| 57 | 0.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 874` |
| 58 | 0.21% | `it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.add(Object) line: 414` |
| 59 | 0.21% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 60 | 0.21% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.76% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 8882` |
| 2 | 5.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17287` |
| 3 | 3.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 4 | 2.41% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 5 | 2.29% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 6 | 2.17% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 1.97% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14264` |
| 8 | 1.56% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 9 | 1.47% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17013` |
| 10 | 1.29% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 11 | 1.12% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 12 | 0.97% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 13 | 0.82% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15737` |
| 14 | 0.82% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 15 | 0.68% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 16 | 0.65% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 17 | 0.62% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 18 | 0.62% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |
| 19 | 0.62% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11294` |
| 20 | 0.59% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 21 | 0.59% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 22 | 0.56% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 23 | 0.53% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 24 | 0.47% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 25 | 0.44% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 26 | 0.44% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 27 | 0.44% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.NewChunkHolder.getChunkIfPresentUnchecked(ChunkStatus) line: 475` |
| 28 | 0.44% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3078` |
| 29 | 0.41% | `it.unimi.dsi.fastutil.objects.ReferenceCollections$UnmodifiableCollection.contains(Object) line: 344` |
| 30 | 0.41% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.moveEntity(Entity) line: 546` |

GC pauses: 0, total 0 ms

