# JVM hotspots (JFR ExecutionSample)

Samples: 4324

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.74% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 5.16% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 3 | 4.67% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20692` |
| 4 | 3.52% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.45% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.15% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11667` |
| 7 | 1.94% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 8 | 1.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 9 | 1.43% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 10 | 1.36% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 11 | 1.06% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 12 | 0.97% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20512` |
| 13 | 0.88% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 14 | 0.81% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 15 | 0.79% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 16 | 0.76% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 17 | 0.76% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 18 | 0.67% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 19 | 0.65% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12391` |
| 20 | 0.65% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20702` |
| 21 | 0.58% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18438` |
| 22 | 0.58% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14201` |
| 23 | 0.58% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 24 | 0.58% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 25 | 0.53% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 26 | 0.53% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 27 | 0.49% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 28 | 0.46% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16255` |
| 29 | 0.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20591` |
| 30 | 0.44% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18299` |
| 31 | 0.37% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 32 | 0.37% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 33 | 0.35% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.next() line: 524` |
| 34 | 0.35% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 35 | 0.35% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 36 | 0.32% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 37 | 0.32% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 38 | 0.32% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 39 | 0.32% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 40 | 0.32% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 41 | 0.32% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 42 | 0.32% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 43 | 0.32% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 188` |
| 44 | 0.30% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 45 | 0.30% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 46 | 0.30% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 47 | 0.28% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 48 | 0.28% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 49 | 0.25% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 50 | 0.25% | `java.util.IdentityHashMap.containsKey(Object) line: 374` |
| 51 | 0.25% | `java.util.ArrayList$Itr.next() line: 1058` |
| 52 | 0.25% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 53 | 0.25% | `sun.misc.Unsafe.getFloat(Object, long) line: 383` |
| 54 | 0.23% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 55 | 0.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20435` |
| 56 | 0.23% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 57 | 0.23% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16287` |
| 58 | 0.23% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 59 | 0.21% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 60 | 0.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.70% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 4.86% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17727` |
| 3 | 3.52% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 3.12% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20702` |
| 5 | 2.59% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16218` |
| 6 | 2.29% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 7 | 2.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 8 | 1.78% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 9 | 1.57% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20693` |
| 10 | 1.50% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17724` |
| 11 | 1.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 12 | 1.39% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20578` |
| 13 | 1.30% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 14 | 1.18% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9921` |
| 15 | 1.06% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 16 | 1.04% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 17 | 1.04% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Level, int, int) line: 146` |
| 18 | 0.93% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 19 | 0.83% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 20 | 0.79% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 21 | 0.76% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 22 | 0.76% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 23 | 0.74% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16239` |
| 24 | 0.74% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 25 | 0.67% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 17902` |
| 26 | 0.65% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18403` |
| 27 | 0.58% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |
| 28 | 0.58% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18429` |
| 29 | 0.56% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 30 | 0.56% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11617` |

GC pauses: 0, total 0 ms

