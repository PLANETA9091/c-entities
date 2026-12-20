# JVM hotspots (JFR ExecutionSample)

Samples: 4745

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.09% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.64% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 4.24% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.77% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23111` |
| 5 | 2.91% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 2.57% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12896` |
| 7 | 2.09% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22563` |
| 8 | 1.73% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20446` |
| 9 | 1.22% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13822` |
| 10 | 1.12% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 11 | 1.05% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 0.97% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 13 | 0.82% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 14 | 0.78% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 15 | 0.74% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 16 | 0.63% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 17 | 0.63% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 18 | 0.57% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 19 | 0.57% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 20 | 0.55% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 21 | 0.46% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 22 | 0.44% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22556` |
| 23 | 0.42% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 24 | 0.42% | `java.util.ArrayList$Itr.next() line: 1058` |
| 25 | 0.40% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 26 | 0.40% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 27 | 0.40% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15709` |
| 28 | 0.38% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 29 | 0.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 30 | 0.36% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 31 | 0.36% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 32 | 0.36% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 33 | 0.34% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 34 | 0.34% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 35 | 0.34% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22594` |
| 36 | 0.34% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 37 | 0.32% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 38 | 0.32% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 39 | 0.30% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 40 | 0.30% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 41 | 0.30% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22471` |
| 42 | 0.30% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 43 | 0.27% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 44 | 0.27% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 45 | 0.27% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 46 | 0.25% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 47 | 0.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 48 | 0.25% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21438` |
| 49 | 0.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 50 | 0.23% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 51 | 0.23% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 52 | 0.23% | `net.minecraft.world.phys.Vec3.lengthSqr() line: 191` |
| 53 | 0.23% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 4536` |
| 54 | 0.23% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19749` |
| 55 | 0.21% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 56 | 0.21% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 57 | 0.21% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23118` |
| 58 | 0.21% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 59 | 0.19% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 60 | 0.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 4.83% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18093` |
| 2 | 4.66% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24385` |
| 3 | 4.24% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 3.16% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22436` |
| 5 | 3.08% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19698` |
| 6 | 2.91% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 7 | 2.66% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.44% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23121` |
| 9 | 2.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 10 | 1.79% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 20411` |
| 11 | 1.60% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 12 | 1.54% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22580` |
| 13 | 1.16% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 14 | 0.99% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 15 | 0.84% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 16 | 0.84% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23112` |
| 17 | 0.82% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11095` |
| 18 | 0.82% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 19 | 0.82% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 20 | 0.78% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 21 | 0.78% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 22 | 0.72% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 23 | 0.70% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 24 | 0.63% | `net.minecraft.util.Mth.packDegrees(float) line: 183` |
| 25 | 0.61% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24194` |
| 26 | 0.57% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 27 | 0.55% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 28 | 0.55% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 29 | 0.55% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 30 | 0.51% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |

GC pauses: 0, total 0 ms

