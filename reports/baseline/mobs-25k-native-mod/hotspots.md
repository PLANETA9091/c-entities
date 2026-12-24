# JVM hotspots (JFR ExecutionSample)

Samples: 6055

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.22% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 5.80% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 3.91% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23770` |
| 4 | 3.86% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25231` |
| 5 | 3.24% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.06% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 7 | 2.03% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26066` |
| 8 | 1.65% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 9 | 1.57% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 10 | 1.52% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23882` |
| 11 | 1.19% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 12 | 1.14% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 13 | 1.01% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 14 | 0.99% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24864` |
| 15 | 0.97% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 16 | 0.94% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 17 | 0.83% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27171` |
| 18 | 0.74% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.isEmpty() line: 477` |
| 19 | 0.73% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 20 | 0.69% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 21 | 0.66% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 22 | 0.63% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 23 | 0.63% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25036` |
| 24 | 0.61% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 25 | 0.59% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21218` |
| 26 | 0.53% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 27 | 0.48% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 28 | 0.48% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14541` |
| 29 | 0.48% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18887` |
| 30 | 0.45% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 31 | 0.45% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 32 | 0.45% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 33 | 0.45% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 995` |
| 34 | 0.43% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23775` |
| 35 | 0.43% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23809` |
| 36 | 0.43% | `java.util.ArrayList$Itr.next() line: 1058` |
| 37 | 0.40% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 38 | 0.40% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25490` |
| 39 | 0.36% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 40 | 0.35% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 41 | 0.35% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27067` |
| 42 | 0.30% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 43 | 0.28% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 44 | 0.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27956` |
| 45 | 0.26% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25391` |
| 46 | 0.26% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 47 | 0.25% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 48 | 0.25% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 49 | 0.25% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 50 | 0.25% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5200` |
| 51 | 0.23% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 52 | 0.23% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 22778` |
| 53 | 0.23% | `net.minecraft.server.level.ChunkMap.isChunkTracked(ServerPlayer, int, int) line: 294` |
| 54 | 0.21% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 55 | 0.21% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 56 | 0.21% | `java.util.ImmutableCollections.listCopy(Collection) line: 188` |
| 57 | 0.21% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 21079` |
| 58 | 0.21% | `net.minecraft.world.entity.Mob.requiresCustomPersistence() line: 778` |
| 59 | 0.21% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18945` |
| 60 | 0.21% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.next() line: 524` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.02% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23568` |
| 2 | 4.21% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26065` |
| 3 | 3.53% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24998` |
| 4 | 3.37% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24934` |
| 5 | 3.34% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23882` |
| 6 | 3.24% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 2.76% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18842` |
| 8 | 2.74% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24864` |
| 9 | 2.31% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26172` |
| 10 | 1.93% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 11 | 1.80% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26185` |
| 12 | 1.55% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23795` |
| 13 | 1.49% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10535` |
| 14 | 1.34% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25230` |
| 15 | 1.32% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26135` |
| 16 | 1.12% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 17 | 1.12% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 18 | 1.09% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23914` |
| 19 | 1.07% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 20 | 1.06% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11341` |
| 21 | 1.01% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27362` |
| 22 | 0.94% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24926` |
| 23 | 0.91% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 24 | 0.91% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25139` |
| 25 | 0.84% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 26 | 0.74% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26067` |
| 27 | 0.68% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 28 | 0.66% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 21183` |
| 29 | 0.66% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26215` |
| 30 | 0.64% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |

GC pauses: 0, total 0 ms

