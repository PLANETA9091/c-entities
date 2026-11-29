# JVM hotspots (JFR ExecutionSample)

Samples: 3191

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 4.73% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17180` |
| 2 | 3.67% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14524` |
| 3 | 1.97% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 4 | 1.94% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 1.91% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 1.85% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 7 | 1.50% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 8 | 1.50% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 9 | 1.50% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15900` |
| 10 | 1.44% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 1.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11313` |
| 12 | 0.78% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 0.69% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 14 | 0.69% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 15 | 0.69% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 16 | 0.66% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 17 | 0.66% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 18 | 0.63% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17458` |
| 19 | 0.56% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 20 | 0.56% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 21 | 0.53% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 22 | 0.50% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 23 | 0.50% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 24 | 0.47% | `java.util.HashMap.getNode(Object) line: 586` |
| 25 | 0.47% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 26 | 0.47% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 27 | 0.44% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 28 | 0.41% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14512` |
| 29 | 0.38% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 30 | 0.34% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 31 | 0.34% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 32 | 0.34% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 33 | 0.31% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 34 | 0.31% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 35 | 0.31% | `java.util.HashMap.putVal(int, Object, Object, boolean, boolean) line: 647` |
| 36 | 0.31% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 37 | 0.31% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3457` |
| 38 | 0.28% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 39 | 0.28% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 40 | 0.28% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 41 | 0.28% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 42 | 0.28% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 43 | 0.28% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 530` |
| 44 | 0.25% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 45 | 0.25% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 46 | 0.25% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 47 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 48 | 0.22% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1475` |
| 49 | 0.22% | `com.google.common.collect.RegularImmutableMap$KeySet.get(int) line: 326` |
| 50 | 0.22% | `sun.misc.Unsafe.beforeMemoryAccess() line: 1777` |
| 51 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 52 | 0.22% | `java.util.ArrayList$Itr.next() line: 1058` |
| 53 | 0.22% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 54 | 0.19% | `java.util.HashMap$HashIterator.<init>(HashMap) line: 1594` |
| 55 | 0.19% | `java.util.concurrent.ConcurrentHashMap.get(Object) line: 948` |
| 56 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 762` |
| 57 | 0.19% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1155` |
| 58 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List, Priority) line: 741` |
| 59 | 0.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11465` |
| 60 | 0.19% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3244` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 5.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17458` |
| 2 | 5.08% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9053` |
| 3 | 3.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 4 | 2.63% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14435` |
| 5 | 1.91% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 1.79% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 7 | 1.57% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 8 | 1.50% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 9 | 1.50% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 10 | 1.44% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17184` |
| 11 | 1.22% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 12 | 1.07% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 532` |
| 13 | 0.97% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 14 | 0.81% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 15 | 0.78% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15908` |
| 16 | 0.75% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 17 | 0.69% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 18 | 0.69% | `net.minecraft.world.entity.Leashable.isLeashed() line: 49` |
| 19 | 0.66% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11465` |
| 20 | 0.66% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 527` |
| 21 | 0.60% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 22 | 0.56% | `it.unimi.dsi.fastutil.objects.ReferenceCollections$UnmodifiableCollection.contains(Object) line: 344` |
| 23 | 0.53% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 24 | 0.53% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14455` |
| 25 | 0.50% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 26 | 0.47% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 27 | 0.47% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 28 | 0.47% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 29 | 0.44% | `java.util.HashMap.put(Object, Object) line: 619` |
| 30 | 0.44% | `net.minecraft.world.entity.Entity.isPassenger() line: 3733` |

GC pauses: 0, total 0 ms

