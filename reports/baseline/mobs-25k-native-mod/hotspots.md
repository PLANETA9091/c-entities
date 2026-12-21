# JVM hotspots (JFR ExecutionSample)

Samples: 5014

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 12.70% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.81% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 4.13% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22744` |
| 4 | 4.07% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 5 | 4.05% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 3.05% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13001` |
| 7 | 1.66% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20551` |
| 8 | 1.66% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23853` |
| 9 | 1.44% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 10 | 1.26% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22843` |
| 11 | 1.24% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 12 | 1.12% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 13 | 1.06% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 14 | 1.04% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.94% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13927` |
| 16 | 0.92% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 17 | 0.86% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12971` |
| 18 | 0.76% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 19 | 0.74% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 20 | 0.72% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25645` |
| 21 | 0.60% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22737` |
| 22 | 0.54% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 23 | 0.50% | `java.util.ArrayList$Itr.next() line: 1058` |
| 24 | 0.44% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 25 | 0.42% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 26 | 0.40% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 27 | 0.40% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 28 | 0.38% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 29 | 0.38% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22775` |
| 30 | 0.34% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24907` |
| 31 | 0.32% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 32 | 0.32% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 33 | 0.30% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 34 | 0.30% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 35 | 0.30% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15816` |
| 36 | 0.30% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23383` |
| 37 | 0.30% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 38 | 0.28% | `java.util.ImmutableCollections.listCopy(Collection) line: 191` |
| 39 | 0.26% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 40 | 0.26% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 4567` |
| 41 | 0.24% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 42 | 0.24% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 43 | 0.22% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 44 | 0.22% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 45 | 0.22% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23846` |
| 46 | 0.22% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23870` |
| 47 | 0.20% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 48 | 0.20% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22773` |
| 49 | 0.20% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18235` |
| 50 | 0.20% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18267` |
| 51 | 0.20% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24824` |
| 52 | 0.18% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 53 | 0.18% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 54 | 0.18% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24802` |
| 55 | 0.18% | `java.lang.ThreadLocal$ThreadLocalMap.getEntryAfterMiss(ThreadLocal, int, ThreadLocal$ThreadLocalMap$Entry) line: 514` |
| 56 | 0.18% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22640` |
| 57 | 0.18% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23924` |
| 58 | 0.18% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18293` |
| 59 | 0.18% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 188` |
| 60 | 0.18% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23349` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.80% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22591` |
| 2 | 4.81% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 3 | 4.35% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18198` |
| 4 | 4.15% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23852` |
| 5 | 3.99% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 6 | 3.91% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23922` |
| 7 | 3.11% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22843` |
| 8 | 2.81% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12951` |
| 9 | 2.39% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10394` |
| 10 | 1.83% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23383` |
| 11 | 1.76% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 20516` |
| 12 | 1.68% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 13 | 1.44% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 24002` |
| 14 | 1.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 15 | 1.32% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22761` |
| 16 | 1.12% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 17 | 1.10% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 18 | 1.08% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 19 | 1.06% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 20 | 0.92% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 21 | 0.92% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11200` |
| 22 | 0.88% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25098` |
| 23 | 0.88% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23959` |
| 24 | 0.54% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 25 | 0.54% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 26 | 0.50% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 27 | 0.48% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 28 | 0.48% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 29 | 0.44% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13001` |
| 30 | 0.44% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |

GC pauses: 0, total 0 ms

