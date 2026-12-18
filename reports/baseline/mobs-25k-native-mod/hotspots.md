# JVM hotspots (JFR ExecutionSample)

Samples: 3741

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.08% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21673` |
| 2 | 4.65% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.46% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 3.02% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.00% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 1.87% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 7 | 1.71% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 8 | 1.66% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 9 | 1.42% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11877` |
| 10 | 1.39% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 11 | 1.31% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 12 | 1.20% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 13 | 0.91% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 14 | 0.88% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 15 | 0.83% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 16 | 0.80% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 17 | 0.78% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 18 | 0.75% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16465` |
| 19 | 0.72% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 20 | 0.70% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 21 | 0.64% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14411` |
| 22 | 0.59% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 23 | 0.53% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21001` |
| 24 | 0.51% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 25 | 0.51% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 26 | 0.51% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 27 | 0.51% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18584` |
| 28 | 0.48% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 29 | 0.48% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12601` |
| 30 | 0.45% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 31 | 0.43% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 32 | 0.40% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 33 | 0.40% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 34 | 0.37% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 35 | 0.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21112` |
| 36 | 0.35% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 37 | 0.35% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 38 | 0.35% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 39 | 0.35% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 40 | 0.32% | `java.util.ImmutableCollections.listCopy(Collection) line: 188` |
| 41 | 0.32% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 42 | 0.29% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 43 | 0.29% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 44 | 0.27% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 45 | 0.27% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 46 | 0.27% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 47 | 0.27% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 48 | 0.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20963` |
| 49 | 0.24% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 50 | 0.24% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 51 | 0.24% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 52 | 0.24% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 53 | 0.24% | `java.util.ArrayList$Itr.next() line: 1058` |
| 54 | 0.24% | `sun.misc.Unsafe.getFloat(Object, long) line: 383` |
| 55 | 0.24% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 56 | 0.21% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 57 | 0.21% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 58 | 0.21% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 59 | 0.21% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 60 | 0.21% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.60% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 4.09% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18012` |
| 3 | 3.02% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 2.59% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21112` |
| 5 | 2.43% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 6 | 2.22% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16428` |
| 7 | 2.06% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20988` |
| 8 | 1.87% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 9 | 1.68% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 10 | 1.66% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 11 | 1.60% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21103` |
| 12 | 1.60% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 13 | 1.58% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10131` |
| 14 | 1.34% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 15 | 1.31% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16449` |
| 16 | 0.91% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 17 | 0.88% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 18 | 0.88% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 19 | 0.83% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 20 | 0.83% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 21 | 0.80% | `net.minecraft.world.entity.Leashable.isLeashed() line: 49` |
| 22 | 0.80% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 18187` |
| 23 | 0.70% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 24 | 0.70% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |
| 25 | 0.64% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 26 | 0.61% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17977` |
| 27 | 0.59% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 28 | 0.59% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 29 | 0.59% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 30 | 0.56% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |

GC pauses: 0, total 0 ms

