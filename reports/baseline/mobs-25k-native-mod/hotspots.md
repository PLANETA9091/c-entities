# JVM hotspots (JFR ExecutionSample)

Samples: 3517

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 9.33% | `java.util.HashMap.getNode(Object) line: 586` |
| 2 | 5.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19803` |
| 3 | 4.81% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 4.52% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 3.98% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19624` |
| 6 | 3.78% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 2.39% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11499` |
| 8 | 2.10% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17780` |
| 9 | 1.45% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 10 | 1.11% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 11 | 1.11% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12223` |
| 12 | 1.08% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 13 | 0.97% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 14 | 0.82% | `java.util.ArrayList$Itr.next() line: 1058` |
| 15 | 0.80% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 16 | 0.80% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 576` |
| 17 | 0.77% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 18 | 0.74% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 19 | 0.65% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 20 | 0.63% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 21 | 0.63% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 22 | 0.63% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 23 | 0.57% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19703` |
| 24 | 0.57% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 25 | 0.54% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 26 | 0.51% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 27 | 0.48% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 28 | 0.45% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 29 | 0.43% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 30 | 0.43% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 31 | 0.43% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 32 | 0.37% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 33 | 0.37% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15786` |
| 34 | 0.34% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 35 | 0.34% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 36 | 0.31% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 37 | 0.31% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 38 | 0.31% | `java.util.ImmutableCollections.listCopy(Collection) line: 188` |
| 39 | 0.31% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19547` |
| 40 | 0.28% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 41 | 0.28% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 42 | 0.28% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 43 | 0.28% | `net.minecraft.world.entity.Mob.requiresCustomPersistence() line: 778` |
| 44 | 0.28% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 45 | 0.26% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 46 | 0.26% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5188` |
| 47 | 0.26% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 48 | 0.23% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 49 | 0.23% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 50 | 0.23% | `java.lang.Class.cast(Object) line: 3491` |
| 51 | 0.23% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5200` |
| 52 | 0.23% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 53 | 0.23% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 54 | 0.20% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 55 | 0.20% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15844` |
| 56 | 0.20% | `java.util.IdentityHashMap.containsKey(Object) line: 374` |
| 57 | 0.20% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15818` |
| 58 | 0.20% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3542` |
| 59 | 0.20% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19813` |
| 60 | 0.20% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.78% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 9.33% | `java.util.HashMap.containsKey(Object) line: 603` |
| 3 | 4.89% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15749` |
| 4 | 4.81% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 2.42% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 6 | 2.16% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 17745` |
| 7 | 1.85% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19804` |
| 8 | 1.73% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19813` |
| 9 | 1.59% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 10 | 1.39% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 11 | 1.39% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 12 | 1.39% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 13 | 1.25% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 573` |
| 14 | 1.19% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 15 | 1.14% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 16 | 1.14% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19690` |
| 17 | 1.08% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 18 | 1.08% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 580` |
| 19 | 1.05% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9753` |
| 20 | 0.94% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 21 | 0.88% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 22 | 0.80% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 23 | 0.77% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 24 | 0.74% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 25 | 0.60% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15770` |
| 26 | 0.57% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 27 | 0.51% | `java.util.List.copyOf(Collection) line: 1191` |
| 28 | 0.48% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 29 | 0.48% | `net.minecraft.util.Mth.packDegrees(float) line: 183` |
| 30 | 0.43% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12375` |

GC pauses: 0, total 0 ms

