# JVM hotspots (JFR ExecutionSample)

Samples: 3153

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.06% | `java.util.HashMap.getNode(Object) line: 586` |
| 2 | 4.03% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 3.14% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19852` |
| 4 | 2.41% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 5 | 2.35% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 1.97% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 7 | 1.93% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 8 | 1.36% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 9 | 1.24% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11548` |
| 10 | 1.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19673` |
| 11 | 1.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 1.21% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 13 | 1.08% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 14 | 0.98% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12272` |
| 15 | 0.89% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 16 | 0.73% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15835` |
| 17 | 0.67% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 18 | 0.63% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 19 | 0.63% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 20 | 0.51% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 21 | 0.51% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19862` |
| 22 | 0.51% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 23 | 0.48% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 24 | 0.48% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 25 | 0.48% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 26 | 0.48% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19752` |
| 27 | 0.48% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 28 | 0.44% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 29 | 0.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 30 | 0.44% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 31 | 0.41% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 32 | 0.41% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 33 | 0.38% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 34 | 0.38% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 35 | 0.35% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 36 | 0.35% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 37 | 0.32% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 38 | 0.32% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 39 | 0.32% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 40 | 0.32% | `net.minecraft.world.entity.Entity.getZ() line: 5140` |
| 41 | 0.32% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 42 | 0.32% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 43 | 0.32% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17829` |
| 44 | 0.32% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15867` |
| 45 | 0.29% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 46 | 0.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 47 | 0.29% | `java.lang.String.hashCode() line: 2433` |
| 48 | 0.29% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 188` |
| 49 | 0.29% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 17690` |
| 50 | 0.29% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 576` |
| 51 | 0.25% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 52 | 0.25% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 2447` |
| 53 | 0.25% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5188` |
| 54 | 0.25% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 55 | 0.25% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 56 | 0.25% | `java.util.ImmutableCollections.listCopy(Collection) line: 191` |
| 57 | 0.25% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15893` |
| 58 | 0.22% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 59 | 0.22% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3543` |
| 60 | 0.22% | `sun.misc.Unsafe.getFloat(Object, long) line: 383` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.31% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 6.06% | `java.util.HashMap.containsKey(Object) line: 603` |
| 3 | 4.03% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 2.70% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19862` |
| 5 | 2.51% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15798` |
| 6 | 2.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 7 | 1.97% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 8 | 1.90% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 9 | 1.87% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19853` |
| 10 | 1.68% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9802` |
| 11 | 1.68% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 12 | 1.49% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 13 | 1.27% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 14 | 1.08% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 15 | 0.95% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19739` |
| 16 | 0.92% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 17 | 0.89% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 18 | 0.79% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 19 | 0.76% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 20 | 0.73% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 21 | 0.63% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 22 | 0.63% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15819` |
| 23 | 0.60% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 221` |
| 24 | 0.54% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 25 | 0.54% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 580` |
| 26 | 0.51% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 27 | 0.48% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 28 | 0.48% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 29 | 0.48% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 30 | 0.48% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 17293` |

GC pauses: 0, total 0 ms

