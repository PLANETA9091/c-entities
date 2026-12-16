# JVM hotspots (JFR ExecutionSample)

Samples: 5198

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.58% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 6.29% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 5.54% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 4.56% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20663` |
| 5 | 3.64% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 6 | 2.94% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11666` |
| 7 | 1.77% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18437` |
| 8 | 1.56% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12390` |
| 9 | 1.39% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 10 | 1.35% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 11 | 1.06% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 12 | 1.04% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 13 | 0.98% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 14 | 0.81% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 15 | 0.79% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 16 | 0.79% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 17 | 0.71% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14200` |
| 18 | 0.71% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 19 | 0.65% | `java.util.ArrayList$Itr.next() line: 1058` |
| 20 | 0.50% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 21 | 0.48% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 22 | 0.46% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 23 | 0.44% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 24 | 0.42% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 25 | 0.38% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 26 | 0.37% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 27 | 0.35% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 28 | 0.33% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 29 | 0.33% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 30 | 0.31% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 31 | 0.29% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 32 | 0.29% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 33 | 0.27% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 34 | 0.27% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 35 | 0.27% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 36 | 0.27% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 37 | 0.25% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 38 | 0.23% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 39 | 0.21% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 40 | 0.21% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 41 | 0.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 42 | 0.21% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3621` |
| 43 | 0.21% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 44 | 0.19% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 45 | 0.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 46 | 0.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 47 | 0.19% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 48 | 0.19% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16254` |
| 49 | 0.19% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19674` |
| 50 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 51 | 0.17% | `net.minecraft.util.StaticCache2D.get(int, int) line: 49` |
| 52 | 0.17% | `ca.spottedleaf.moonrise.common.misc.NearbyPlayers$TrackedChunk.getPlayers(NearbyPlayers$NearbyMapType) line: 181` |
| 53 | 0.17% | `net.minecraft.world.phys.Vec3.lengthSqr() line: 191` |
| 54 | 0.17% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3918` |
| 55 | 0.17% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20541` |
| 56 | 0.17% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 57 | 0.15% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 2447` |
| 58 | 0.15% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 59 | 0.15% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 60 | 0.15% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.48% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16217` |
| 2 | 5.58% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 3 | 5.54% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 4.81% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20549` |
| 5 | 3.44% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17726` |
| 6 | 3.00% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 7 | 1.98% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 8 | 1.96% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20664` |
| 9 | 1.89% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18402` |
| 10 | 1.81% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 11 | 1.71% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20673` |
| 12 | 1.35% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 13 | 1.12% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 14 | 1.04% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 15 | 1.00% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 16 | 0.77% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9920` |
| 17 | 0.71% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 18 | 0.71% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |
| 19 | 0.71% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20436` |
| 20 | 0.65% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 21 | 0.56% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 22 | 0.52% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 23 | 0.48% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 24 | 0.48% | `net.minecraft.util.Mth.packDegrees(float) line: 183` |
| 25 | 0.46% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 26 | 0.46% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 27 | 0.44% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18428` |
| 28 | 0.42% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 29 | 0.42% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 30 | 0.40% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |

GC pauses: 0, total 0 ms

