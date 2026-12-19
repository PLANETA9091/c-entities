# JVM hotspots (JFR ExecutionSample)

Samples: 4184

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.91% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.37% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 3 | 4.23% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 4 | 3.44% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.04% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21828` |
| 6 | 2.37% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21659` |
| 7 | 2.03% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 8 | 1.91% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21652` |
| 9 | 1.86% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12395` |
| 10 | 1.74% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 19578` |
| 11 | 1.27% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13321` |
| 12 | 1.24% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 1.12% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 14 | 0.98% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 15 | 0.96% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 16 | 0.88% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 17 | 0.86% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 18 | 0.86% | `java.util.ArrayList$Itr.next() line: 1058` |
| 19 | 0.84% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 21592` |
| 20 | 0.81% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 21 | 0.74% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 22 | 0.69% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 23 | 0.67% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 24 | 0.62% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 25 | 0.60% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 26 | 0.60% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 27 | 0.57% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 28 | 0.57% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 29 | 0.57% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 30 | 0.57% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 31 | 0.55% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21690` |
| 32 | 0.45% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 33 | 0.43% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 34 | 0.43% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 35 | 0.43% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 36 | 0.43% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 37 | 0.41% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 38 | 0.41% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 39 | 0.41% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22804` |
| 40 | 0.31% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 41 | 0.29% | `java.lang.invoke.VarHandleReferences$Array.getVolatile(VarHandle, Object, int) line: 604` |
| 42 | 0.29% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 43 | 0.29% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 20570` |
| 44 | 0.29% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 19439` |
| 45 | 0.29% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 46 | 0.26% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 47 | 0.26% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 48 | 0.26% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 49 | 0.26% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21835` |
| 50 | 0.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 51 | 0.24% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 52 | 0.24% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 53 | 0.24% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.next() line: 524` |
| 54 | 0.24% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 55 | 0.22% | `sun.misc.Unsafe.getFloat(Object, long) line: 383` |
| 56 | 0.22% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 57 | 0.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22774` |
| 58 | 0.22% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18838` |
| 59 | 0.22% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 17262` |
| 60 | 0.19% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 5.11% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 21568` |
| 2 | 4.66% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 17225` |
| 3 | 4.37% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 4 | 4.06% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18830` |
| 5 | 3.85% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23048` |
| 6 | 3.44% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 2.61% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21676` |
| 8 | 2.10% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21838` |
| 9 | 1.94% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 10 | 1.86% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 19543` |
| 11 | 1.84% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 12 | 1.65% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21829` |
| 13 | 1.43% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 14 | 1.39% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 15 | 1.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 16 | 1.27% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 17 | 1.10% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 18 | 1.05% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 19 | 0.98% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 20 | 0.98% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 21 | 0.98% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 22 | 0.93% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 23 | 0.91% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18842` |
| 24 | 0.88% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22857` |
| 25 | 0.86% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10638` |
| 26 | 0.86% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 27 | 0.81% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 28 | 0.76% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 29 | 0.74% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 30 | 0.65% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |

GC pauses: 0, total 0 ms

