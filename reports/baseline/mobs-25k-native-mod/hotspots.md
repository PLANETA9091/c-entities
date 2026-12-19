# JVM hotspots (JFR ExecutionSample)

Samples: 4109

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.16% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 3.70% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 3 | 2.94% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21421` |
| 4 | 2.90% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.36% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.17% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12204` |
| 7 | 2.02% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21253` |
| 8 | 2.00% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 9 | 1.48% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 10 | 1.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 11 | 1.29% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21246` |
| 12 | 1.22% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 13 | 1.17% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 14 | 1.05% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 15 | 1.05% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21284` |
| 16 | 1.02% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 17 | 1.00% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 18 | 0.92% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 19 | 0.92% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 20 | 0.90% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22647` |
| 21 | 0.90% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 22 | 0.88% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14847` |
| 23 | 0.73% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20030` |
| 24 | 0.71% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12949` |
| 25 | 0.71% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 26 | 0.63% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 27 | 0.63% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16901` |
| 28 | 0.63% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22102` |
| 29 | 0.58% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 30 | 0.56% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 31 | 0.56% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 32 | 0.56% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 33 | 0.54% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 34 | 0.54% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 35 | 0.49% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 36 | 0.46% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 37 | 0.46% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20001` |
| 38 | 0.44% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21431` |
| 39 | 0.41% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 40 | 0.34% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 41 | 0.34% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 42 | 0.34% | `java.util.ArrayList$Itr.next() line: 1058` |
| 43 | 0.32% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 44 | 0.32% | `java.util.ImmutableCollections.listCopy(Collection) line: 191` |
| 45 | 0.32% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 46 | 0.32% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20017` |
| 47 | 0.29% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 48 | 0.29% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20002` |
| 49 | 0.29% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 18520` |
| 50 | 0.29% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 19078` |
| 51 | 0.27% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 52 | 0.27% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 53 | 0.27% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 54 | 0.27% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 55 | 0.27% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18477` |
| 56 | 0.27% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 57 | 0.27% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 58 | 0.24% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 59 | 0.24% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16959` |
| 60 | 0.24% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 4.96% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 21187` |
| 2 | 3.92% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22102` |
| 3 | 3.67% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 4 | 2.90% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 2.63% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21431` |
| 6 | 2.56% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16864` |
| 7 | 2.29% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.00% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 9 | 1.97% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 10 | 1.95% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21284` |
| 11 | 1.90% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 12 | 1.75% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 13 | 1.70% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21422` |
| 14 | 1.51% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21270` |
| 15 | 1.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 16 | 1.34% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 17 | 1.34% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18469` |
| 18 | 1.29% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10458` |
| 19 | 1.19% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 20 | 1.17% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16885` |
| 21 | 1.14% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 22 | 1.05% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 23 | 0.95% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 24 | 0.95% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 25 | 0.92% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 26 | 0.90% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |
| 27 | 0.78% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 28 | 0.71% | `net.minecraft.world.entity.Leashable.isLeashed() line: 49` |
| 29 | 0.68% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 30 | 0.63% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 19208` |

GC pauses: 0, total 0 ms

