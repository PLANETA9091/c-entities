# JVM hotspots (JFR ExecutionSample)

Samples: 2253

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.59% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 5.50% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17821` |
| 3 | 4.17% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.57% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16483` |
| 5 | 2.17% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 1.73% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 7 | 1.64% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 8 | 1.64% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 9 | 1.46% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11560` |
| 10 | 1.42% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 11 | 1.02% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 12 | 1.02% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 1.02% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18131` |
| 14 | 0.98% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 15 | 0.98% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 16 | 0.84% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 17 | 0.80% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 18 | 0.71% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17855` |
| 19 | 0.62% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15061` |
| 20 | 0.62% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 21 | 0.58% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 22 | 0.58% | `java.util.HashMap.getNode(Object) line: 586` |
| 23 | 0.58% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 24 | 0.53% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 25 | 0.53% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 26 | 0.53% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15029` |
| 27 | 0.49% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 28 | 0.49% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 29 | 0.44% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 30 | 0.44% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 31 | 0.40% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 874` |
| 32 | 0.40% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 33 | 0.40% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 34 | 0.40% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 35 | 0.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 36 | 0.36% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 37 | 0.36% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 38 | 0.31% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 39 | 0.31% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 40 | 0.31% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 41 | 0.31% | `java.util.ArrayList$Itr.next() line: 1058` |
| 42 | 0.31% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 43 | 0.31% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 44 | 0.31% | `java.util.IdentityHashMap.containsKey(Object) line: 374` |
| 45 | 0.31% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3540` |
| 46 | 0.31% | `sun.misc.Unsafe.getFloat(Object, long) line: 383` |
| 47 | 0.27% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 48 | 0.27% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 49 | 0.27% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 50 | 0.27% | `sun.misc.Unsafe.beforeMemoryAccess() line: 1777` |
| 51 | 0.27% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16505` |
| 52 | 0.27% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17839` |
| 53 | 0.27% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3327` |
| 54 | 0.27% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5200` |
| 55 | 0.22% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 56 | 0.22% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 57 | 0.22% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 58 | 0.22% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 59 | 0.18% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 60 | 0.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.23% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14992` |
| 2 | 6.75% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18131` |
| 3 | 3.06% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 4 | 2.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 5 | 2.17% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 2.00% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9281` |
| 7 | 1.86% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 8 | 1.69% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 9 | 1.69% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 10 | 1.60% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 11 | 1.55% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11712` |
| 12 | 1.42% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 13 | 1.33% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 14 | 1.02% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 15 | 1.02% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16491` |
| 16 | 0.98% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 17 | 0.98% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 18 | 0.98% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17828` |
| 19 | 0.98% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 20 | 0.84% | `net.minecraft.world.entity.Leashable.isLeashed() line: 49` |
| 21 | 0.75% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 22 | 0.71% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 23 | 0.62% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 24 | 0.62% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5195` |
| 25 | 0.58% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 26 | 0.58% | `net.minecraft.world.entity.Entity.isPassenger() line: 3733` |
| 27 | 0.53% | `java.util.HashMap.containsKey(Object) line: 603` |
| 28 | 0.49% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 29 | 0.49% | `net.minecraft.util.StaticCache2D.map(StaticCache2D$MappingFunction) line: 36` |
| 30 | 0.49% | `net.minecraft.nbt.ListTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 74` |

GC pauses: 0, total 0 ms

