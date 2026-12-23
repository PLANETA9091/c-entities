# JVM hotspots (JFR ExecutionSample)

Samples: 5385

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.47% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 6.65% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 5.89% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23760` |
| 4 | 4.38% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 5 | 3.06% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.53% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25221` |
| 7 | 1.88% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21208` |
| 8 | 1.56% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 9 | 1.36% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26056` |
| 10 | 1.10% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 1.04% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 12 | 1.00% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14531` |
| 13 | 0.91% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 14 | 0.87% | `java.util.ArrayList$Itr.next() line: 1058` |
| 15 | 0.87% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 16 | 0.84% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 17 | 0.76% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 18 | 0.76% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 19 | 0.76% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 20 | 0.72% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 21 | 0.61% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 22 | 0.59% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 23 | 0.59% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27946` |
| 24 | 0.59% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23872` |
| 25 | 0.52% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 26 | 0.48% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 27 | 0.46% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 28 | 0.46% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23765` |
| 29 | 0.39% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 30 | 0.39% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24854` |
| 31 | 0.37% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 32 | 0.33% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 33 | 0.33% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25026` |
| 34 | 0.32% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 35 | 0.32% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27057` |
| 36 | 0.30% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27161` |
| 37 | 0.30% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 38 | 0.28% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 39 | 0.28% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 40 | 0.28% | `java.util.ImmutableCollections.listCopy(Collection) line: 191` |
| 41 | 0.26% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 42 | 0.26% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18877` |
| 43 | 0.26% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25408` |
| 44 | 0.26% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.isEmpty() line: 477` |
| 45 | 0.26% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 46 | 0.26% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 47 | 0.24% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 48 | 0.24% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 49 | 0.24% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 995` |
| 50 | 0.22% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 51 | 0.22% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 52 | 0.22% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 53 | 0.22% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24995` |
| 54 | 0.22% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23799` |
| 55 | 0.20% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18935` |
| 56 | 0.20% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26127` |
| 57 | 0.19% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 58 | 0.19% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 59 | 0.19% | `dev.planeta9091.centities.CeHooks.slEmit(int, int, Object) line: 25271` |
| 60 | 0.19% | `net.minecraft.world.entity.SteppedInterpolationTracker.addStep(Vec3) line: 29` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.73% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23558` |
| 2 | 4.40% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26055` |
| 3 | 4.12% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26125` |
| 4 | 3.38% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18832` |
| 5 | 3.31% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24924` |
| 6 | 3.06% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 2.53% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23872` |
| 8 | 2.43% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10535` |
| 9 | 2.36% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24988` |
| 10 | 1.99% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24854` |
| 11 | 1.95% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 21173` |
| 12 | 1.56% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26205` |
| 13 | 1.50% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 14 | 1.30% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 15 | 1.19% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 16 | 1.06% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 17 | 0.97% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25129` |
| 18 | 0.97% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25220` |
| 19 | 0.91% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24916` |
| 20 | 0.91% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26162` |
| 21 | 0.87% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 22 | 0.84% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 23 | 0.80% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26175` |
| 24 | 0.76% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 25 | 0.76% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11341` |
| 26 | 0.76% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 27 | 0.72% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 28 | 0.61% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24904` |
| 29 | 0.61% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21199` |
| 30 | 0.58% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23904` |

GC pauses: 0, total 0 ms

