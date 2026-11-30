# JVM hotspots (JFR ExecutionSample)

Samples: 2355

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.73% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17472` |
| 2 | 3.31% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14763` |
| 3 | 3.27% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.34% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.34% | `java.lang.invoke.VarHandleBooleans$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 6 | 2.34% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 7 | 2.17% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16142` |
| 8 | 1.74% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 9 | 1.70% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 10 | 1.61% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 1.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17770` |
| 12 | 1.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 13 | 1.36% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11483` |
| 14 | 1.27% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 1.23% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 16 | 0.98% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 17 | 0.98% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 18 | 0.93% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17506` |
| 19 | 0.81% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14688` |
| 20 | 0.72% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 21 | 0.72% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 22 | 0.64% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 23 | 0.64% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 24 | 0.59% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14722` |
| 25 | 0.55% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 26 | 0.51% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 27 | 0.51% | `java.util.HashMap.getNode(Object) line: 586` |
| 28 | 0.47% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 29 | 0.47% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3509` |
| 30 | 0.47% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 31 | 0.42% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 32 | 0.42% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 33 | 0.38% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 34 | 0.38% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 35 | 0.38% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 36 | 0.34% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 37 | 0.34% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 38 | 0.34% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 39 | 0.34% | `sun.misc.Unsafe.getFloat(Object, long) line: 383` |
| 40 | 0.30% | `com.mojang.serialization.DataResult$Instance.ap2(App, App, App) line: 434` |
| 41 | 0.30% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 42 | 0.30% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 43 | 0.30% | `java.lang.Double.isFinite(double) line: 1023` |
| 44 | 0.25% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 45 | 0.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 46 | 0.25% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 47 | 0.25% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 48 | 0.25% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 49 | 0.25% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 50 | 0.21% | `net.minecraft.world.phys.shapes.DiscreteVoxelShape.forAllBoxes(DiscreteVoxelShape$IntLineConsumer, boolean) line: 284` |
| 51 | 0.21% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 52 | 0.21% | `ca.spottedleaf.ioutil.stream.AbstractBufferOutputStream.writeBytes(String, int, int) line: 159` |
| 53 | 0.21% | `java.util.Collection.stream() line: 748` |
| 54 | 0.21% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 55 | 0.21% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 56 | 0.21% | `dev.planeta9091.centities.CeHooks$NmMap.probe(int) line: 13349` |
| 57 | 0.21% | `dev.planeta9091.centities.CeHooks.getSharedFlag$(Entity, int) line: 13180` |
| 58 | 0.21% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 59 | 0.21% | `it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap.remove(int) line: 347` |
| 60 | 0.21% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3423` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.96% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17770` |
| 2 | 5.56% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9215` |
| 3 | 2.85% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14650` |
| 4 | 2.46% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17478` |
| 5 | 2.42% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 6 | 2.34% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 2.34% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 8 | 2.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 9 | 1.74% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 10 | 1.74% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11635` |
| 11 | 1.61% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 12 | 1.53% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 13 | 1.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 14 | 1.36% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 15 | 1.19% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 16 | 1.19% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14672` |
| 17 | 0.98% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16150` |
| 18 | 0.98% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 19 | 0.81% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 20 | 0.81% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 21 | 0.81% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 22 | 0.76% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 23 | 0.64% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17487` |
| 24 | 0.59% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 25 | 0.55% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17495` |
| 26 | 0.51% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 27 | 0.51% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 28 | 0.51% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 29 | 0.47% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3291` |
| 30 | 0.42% | `net.minecraft.world.entity.Leashable.isLeashed() line: 49` |

GC pauses: 0, total 0 ms

