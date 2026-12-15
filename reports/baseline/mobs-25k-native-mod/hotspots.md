# JVM hotspots (JFR ExecutionSample)

Samples: 4053

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.04% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20468` |
| 2 | 5.16% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 3 | 4.96% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 4 | 4.54% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20289` |
| 5 | 4.39% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 3.87% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 2.17% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11661` |
| 8 | 1.95% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18432` |
| 9 | 1.55% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 10 | 1.41% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 11 | 1.38% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12385` |
| 12 | 1.33% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 13 | 1.11% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 1.01% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 15 | 1.01% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 16 | 0.99% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 17 | 0.74% | `java.util.ArrayList$Itr.next() line: 1058` |
| 18 | 0.59% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 19 | 0.57% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 20 | 0.54% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 21 | 0.49% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14195` |
| 22 | 0.49% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 23 | 0.49% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 24 | 0.49% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 25 | 0.47% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 26 | 0.44% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 27 | 0.42% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 28 | 0.42% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 29 | 0.42% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 30 | 0.42% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 31 | 0.39% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 32 | 0.37% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 33 | 0.35% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 34 | 0.32% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 35 | 0.32% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 365` |
| 36 | 0.30% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 37 | 0.30% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 38 | 0.30% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 39 | 0.27% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 40 | 0.27% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 41 | 0.27% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17730` |
| 42 | 0.25% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 43 | 0.25% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 44 | 0.25% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 45 | 0.25% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 46 | 0.22% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 47 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 48 | 0.22% | `io.netty.channel.unix.IovArray.processMessage(Object) line: 304` |
| 49 | 0.22% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 50 | 0.22% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 51 | 0.22% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 52 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 53 | 0.20% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 54 | 0.20% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 55 | 0.20% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 56 | 0.20% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 57 | 0.20% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16307` |
| 58 | 0.20% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 59 | 0.20% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 60 | 0.20% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16327` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.50% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 5.18% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16212` |
| 3 | 5.06% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17721` |
| 4 | 4.39% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 2.22% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 6 | 1.97% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18397` |
| 7 | 1.73% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 8 | 1.65% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 9 | 1.53% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20478` |
| 10 | 1.48% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 11 | 1.41% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 12 | 1.33% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 13 | 1.16% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 14 | 1.09% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 15 | 1.04% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20469` |
| 16 | 1.01% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 17 | 1.01% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 18 | 1.01% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 19 | 0.99% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9915` |
| 20 | 0.96% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20355` |
| 21 | 0.79% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 22 | 0.76% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 23 | 0.74% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 24 | 0.62% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17718` |
| 25 | 0.62% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 26 | 0.59% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 27 | 0.54% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 28 | 0.54% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 29 | 0.54% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |
| 30 | 0.49% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |

GC pauses: 0, total 0 ms

