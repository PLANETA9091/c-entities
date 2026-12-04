# JVM hotspots (JFR ExecutionSample)

Samples: 3405

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.75% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 5.87% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17830` |
| 3 | 2.26% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 1.82% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11569` |
| 5 | 1.73% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 6 | 1.64% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16492` |
| 7 | 1.47% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 8 | 1.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 9 | 1.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.15% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 0.94% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 12 | 0.76% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 13 | 0.76% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 14 | 0.62% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 15 | 0.59% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 16 | 0.59% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 17 | 0.53% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15038` |
| 18 | 0.50% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 19 | 0.47% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue$LinkedNode.<init>(Object, MultiThreadedQueue$LinkedNode) line: 1250` |
| 20 | 0.44% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 21 | 0.41% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 22 | 0.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 23 | 0.41% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3540` |
| 24 | 0.41% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15096` |
| 25 | 0.38% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 26 | 0.38% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 27 | 0.38% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 28 | 0.38% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18140` |
| 29 | 0.35% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 30 | 0.32% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 31 | 0.32% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 32 | 0.32% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 33 | 0.32% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 34 | 0.32% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 35 | 0.29% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 36 | 0.29% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 37 | 0.29% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 38 | 0.29% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 39 | 0.29% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11721` |
| 40 | 0.26% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 41 | 0.26% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 42 | 0.26% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 43 | 0.26% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15116` |
| 44 | 0.23% | `com.sun.crypto.provider.CounterMode.increment(byte[]) line: 169` |
| 45 | 0.23% | `java.lang.String.hashCode() line: 2433` |
| 46 | 0.23% | `net.minecraft.world.level.levelgen.Heightmap.update(int, int, int, BlockState) line: 101` |
| 47 | 0.23% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 48 | 0.23% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 49 | 0.23% | `java.util.ArrayList$Itr.next() line: 1058` |
| 50 | 0.21% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 51 | 0.21% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.checkNeighbour(int, int, ChunkStatus, NewChunkHolder, List, Priority) line: 793` |
| 52 | 0.21% | `java.util.stream.AbstractPipeline.spliterator() line: 399` |
| 53 | 0.18% | `java.util.Objects.hashCode(Object) line: 97` |
| 54 | 0.18% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1475` |
| 55 | 0.18% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 1744` |
| 56 | 0.18% | `net.minecraft.world.level.levelgen.material.rule.ConditionRule.lambda$compile$0(ConditionEvaluator, RuleEvaluator, int, int, int) line: 27` |
| 57 | 0.18% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 58 | 0.18% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getUpdating(int) line: 393` |
| 59 | 0.18% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5200` |
| 60 | 0.18% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.52% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15001` |
| 2 | 6.55% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18140` |
| 3 | 3.00% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 4 | 2.26% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 2.20% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 6 | 1.97% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 7 | 1.73% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 8 | 1.70% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9290` |
| 9 | 1.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 10 | 1.15% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17837` |
| 11 | 1.00% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 12 | 0.91% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16500` |
| 13 | 0.88% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 14 | 0.82% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 15 | 0.76% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15022` |
| 16 | 0.68% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 17 | 0.65% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 18 | 0.62% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 19 | 0.59% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11721` |
| 20 | 0.53% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 21 | 0.50% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 22 | 0.50% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 23 | 0.50% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 24 | 0.47% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue.offer(Object) line: 189` |
| 25 | 0.47% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 26 | 0.44% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 27 | 0.44% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 28 | 0.44% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.moveEntity(Entity) line: 546` |
| 29 | 0.41% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List) line: 673` |
| 30 | 0.41% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3322` |

GC pauses: 0, total 0 ms

