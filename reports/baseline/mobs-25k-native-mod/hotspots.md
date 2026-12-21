# JVM hotspots (JFR ExecutionSample)

Samples: 4730

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 13.34% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.19% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13001` |
| 3 | 3.76% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.76% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 3.72% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 6 | 3.64% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22744` |
| 7 | 1.80% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20551` |
| 8 | 1.23% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 9 | 1.14% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13927` |
| 10 | 1.10% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 11 | 1.04% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23853` |
| 12 | 1.04% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22843` |
| 13 | 0.97% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 14 | 0.91% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.87% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 16 | 0.85% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 17 | 0.74% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 18 | 0.74% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 19 | 0.74% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 20 | 0.70% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22737` |
| 21 | 0.59% | `java.util.ArrayList$Itr.next() line: 1058` |
| 22 | 0.53% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 23 | 0.51% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 24 | 0.51% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12971` |
| 25 | 0.51% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22775` |
| 26 | 0.49% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 27 | 0.47% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 28 | 0.42% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 29 | 0.38% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 30 | 0.38% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24854` |
| 31 | 0.36% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18235` |
| 32 | 0.36% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 33 | 0.34% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23382` |
| 34 | 0.32% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 35 | 0.32% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 36 | 0.30% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 37 | 0.30% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 38 | 0.30% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 39 | 0.27% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 40 | 0.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24937` |
| 41 | 0.27% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 42 | 0.25% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 43 | 0.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 44 | 0.25% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 45 | 0.25% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 46 | 0.25% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 47 | 0.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 48 | 0.23% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 49 | 0.23% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.isEmpty() line: 477` |
| 50 | 0.23% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 51 | 0.23% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 188` |
| 52 | 0.23% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 53 | 0.21% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 54 | 0.21% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 55 | 0.21% | `net.minecraft.world.level.chunk.ProtoChunk.moonrise$getBlock(int, int, int) line: 67` |
| 56 | 0.21% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 57 | 0.21% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 58 | 0.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24802` |
| 59 | 0.21% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18267` |
| 60 | 0.21% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.45% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22591` |
| 2 | 4.71% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 3 | 4.65% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23852` |
| 4 | 3.85% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18198` |
| 5 | 3.76% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 3.40% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23922` |
| 7 | 2.68% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12951` |
| 8 | 2.60% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22843` |
| 9 | 1.97% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10394` |
| 10 | 1.86% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 20516` |
| 11 | 1.71% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22761` |
| 12 | 1.65% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23383` |
| 13 | 1.61% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 14 | 1.54% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 15 | 1.33% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25128` |
| 16 | 1.23% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 24002` |
| 17 | 1.18% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 18 | 1.08% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11200` |
| 19 | 1.06% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 20 | 0.97% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 21 | 0.95% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 22 | 0.87% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 23 | 0.85% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23959` |
| 24 | 0.74% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 25 | 0.74% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13001` |
| 26 | 0.72% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 27 | 0.72% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 28 | 0.70% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 29 | 0.63% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 30 | 0.55% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |

GC pauses: 0, total 0 ms

