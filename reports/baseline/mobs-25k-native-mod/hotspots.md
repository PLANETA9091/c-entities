# JVM hotspots (JFR ExecutionSample)

Samples: 5171

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 9.79% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.28% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 6.34% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23839` |
| 4 | 3.83% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.50% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25300` |
| 6 | 2.38% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 7 | 2.17% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26135` |
| 8 | 1.33% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 9 | 1.24% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14610` |
| 10 | 1.16% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 11 | 1.12% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21287` |
| 12 | 1.10% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23951` |
| 13 | 0.97% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 14 | 0.95% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 15 | 0.95% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 16 | 0.81% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 17 | 0.81% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 18 | 0.81% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27240` |
| 19 | 0.73% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 20 | 0.73% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24933` |
| 21 | 0.70% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 22 | 0.68% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 23 | 0.64% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 24 | 0.64% | `java.util.ArrayList$Itr.next() line: 1058` |
| 25 | 0.64% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.isEmpty() line: 477` |
| 26 | 0.62% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23844` |
| 27 | 0.48% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 995` |
| 28 | 0.44% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25105` |
| 29 | 0.39% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27136` |
| 30 | 0.37% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 31 | 0.35% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 32 | 0.35% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 33 | 0.33% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 34 | 0.33% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 35 | 0.31% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28025` |
| 36 | 0.31% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23878` |
| 37 | 0.29% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 38 | 0.29% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 39 | 0.27% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 40 | 0.27% | `java.util.ImmutableCollections.listCopy(Collection) line: 191` |
| 41 | 0.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27084` |
| 42 | 0.27% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25487` |
| 43 | 0.25% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 44 | 0.25% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25287` |
| 45 | 0.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 46 | 0.23% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 47 | 0.23% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 4703` |
| 48 | 0.23% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25559` |
| 49 | 0.23% | `net.minecraft.world.entity.Mob.requiresCustomPersistence() line: 778` |
| 50 | 0.21% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 51 | 0.21% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 52 | 0.21% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 53 | 0.21% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.next() line: 524` |
| 54 | 0.21% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23847` |
| 55 | 0.21% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19014` |
| 56 | 0.19% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 57 | 0.19% | `sun.misc.Unsafe.beforeMemoryAccess() line: 1777` |
| 58 | 0.19% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 59 | 0.19% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 60 | 0.17% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 8.93% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23637` |
| 2 | 4.39% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18911` |
| 3 | 4.22% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26134` |
| 4 | 3.96% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25003` |
| 5 | 3.83% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 3.46% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25067` |
| 7 | 2.88% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23951` |
| 8 | 2.57% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26241` |
| 9 | 2.01% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 10 | 2.01% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24933` |
| 11 | 1.86% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10542` |
| 12 | 1.37% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 13 | 1.22% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 21252` |
| 14 | 1.20% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26204` |
| 15 | 1.14% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 16 | 1.04% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 17 | 1.01% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25299` |
| 18 | 1.01% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26254` |
| 19 | 0.99% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23983` |
| 20 | 0.95% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 21 | 0.93% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24995` |
| 22 | 0.87% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27431` |
| 23 | 0.83% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 24 | 0.77% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25208` |
| 25 | 0.75% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11348` |
| 26 | 0.75% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 27 | 0.75% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23864` |
| 28 | 0.70% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26284` |
| 29 | 0.68% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 30 | 0.64% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |

GC pauses: 0, total 0 ms

