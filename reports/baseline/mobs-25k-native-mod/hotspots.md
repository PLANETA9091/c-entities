# JVM hotspots (JFR ExecutionSample)

Samples: 3356

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.42% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.02% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 3 | 3.84% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.40% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 2.71% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22684` |
| 6 | 2.65% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12836` |
| 7 | 2.26% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 8 | 1.25% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22136` |
| 9 | 1.22% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 10 | 1.22% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 11 | 1.16% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 12 | 1.01% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 13 | 0.98% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 14 | 0.86% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 15 | 0.80% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 16 | 0.77% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 17 | 0.77% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 18 | 0.77% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22129` |
| 19 | 0.74% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20019` |
| 20 | 0.74% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 21 | 0.72% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 22 | 0.69% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 23 | 0.69% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22044` |
| 24 | 0.66% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 25 | 0.63% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 17703` |
| 26 | 0.63% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 27 | 0.60% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 28 | 0.57% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 29 | 0.51% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 30 | 0.51% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 31 | 0.48% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 32 | 0.48% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 33 | 0.45% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 34 | 0.45% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13762` |
| 35 | 0.42% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 36 | 0.42% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 37 | 0.42% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 38 | 0.39% | `java.util.ImmutableCollections.listCopy(Collection) line: 188` |
| 39 | 0.39% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22167` |
| 40 | 0.36% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 41 | 0.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 42 | 0.36% | `java.util.IdentityHashMap.containsKey(Object) line: 374` |
| 43 | 0.36% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23684` |
| 44 | 0.36% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 45 | 0.36% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 46 | 0.33% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 47 | 0.33% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 48 | 0.33% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22683` |
| 49 | 0.33% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 50 | 0.30% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 51 | 0.30% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 52 | 0.27% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 53 | 0.27% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 54 | 0.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23714` |
| 55 | 0.27% | `net.minecraft.world.entity.Entity.getZ() line: 5140` |
| 56 | 0.27% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20804` |
| 57 | 0.27% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19322` |
| 58 | 0.27% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22691` |
| 59 | 0.27% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 60 | 0.24% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 4.02% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 2 | 3.84% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 3 | 3.75% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23958` |
| 4 | 3.55% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 17666` |
| 5 | 2.77% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22009` |
| 6 | 2.74% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 7 | 2.74% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22153` |
| 8 | 2.47% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19271` |
| 9 | 2.38% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22694` |
| 10 | 2.06% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 11 | 1.61% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 12 | 1.61% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22685` |
| 13 | 1.55% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 14 | 1.49% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 15 | 1.31% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 16 | 1.19% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 17687` |
| 17 | 1.13% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 18 | 1.10% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19283` |
| 19 | 1.07% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 20 | 1.07% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11035` |
| 21 | 1.01% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 22 | 1.01% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 23 | 0.89% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 24 | 0.83% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 19984` |
| 25 | 0.83% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 26 | 0.80% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23767` |
| 27 | 0.77% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 28 | 0.77% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 29 | 0.66% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 30 | 0.66% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20010` |

GC pauses: 0, total 0 ms

