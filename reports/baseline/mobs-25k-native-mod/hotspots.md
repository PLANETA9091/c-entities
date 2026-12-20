# JVM hotspots (JFR ExecutionSample)

Samples: 5874

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 9.33% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.68% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 4.46% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 4 | 3.88% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22599` |
| 5 | 3.63% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 6 | 2.91% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23182` |
| 7 | 2.09% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 8 | 1.89% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12916` |
| 9 | 1.21% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20466` |
| 10 | 1.21% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 11 | 1.04% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 12 | 1.02% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13842` |
| 13 | 0.94% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 14 | 0.92% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 15 | 0.89% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 16 | 0.85% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23500` |
| 17 | 0.82% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 18 | 0.78% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22698` |
| 19 | 0.72% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 20 | 0.72% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25215` |
| 21 | 0.70% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 22 | 0.58% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 23 | 0.58% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 24 | 0.49% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 25 | 0.46% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 26 | 0.44% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15729` |
| 27 | 0.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 28 | 0.41% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 29 | 0.37% | `java.util.ArrayList$Itr.next() line: 1058` |
| 30 | 0.34% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 31 | 0.34% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 32 | 0.32% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 33 | 0.32% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22592` |
| 34 | 0.31% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 35 | 0.31% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 36 | 0.29% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 37 | 0.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 38 | 0.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 39 | 0.26% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 40 | 0.24% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 41 | 0.24% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22500` |
| 42 | 0.24% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21458` |
| 43 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 44 | 0.22% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 45 | 0.22% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 46 | 0.22% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 47 | 0.22% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22630` |
| 48 | 0.22% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23556` |
| 49 | 0.22% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23513` |
| 50 | 0.19% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 51 | 0.19% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 52 | 0.19% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 53 | 0.19% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 54 | 0.19% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18208` |
| 55 | 0.17% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 56 | 0.17% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 57 | 0.17% | `net.minecraft.world.entity.Entity.getZ() line: 5140` |
| 58 | 0.17% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 59 | 0.17% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 60 | 0.17% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 5.75% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22456` |
| 2 | 4.68% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 3 | 4.63% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18113` |
| 4 | 3.83% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24670` |
| 5 | 3.59% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23499` |
| 6 | 3.13% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23554` |
| 7 | 2.20% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19718` |
| 8 | 2.09% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 9 | 2.06% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22698` |
| 10 | 2.01% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 11 | 1.84% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 12 | 1.40% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23198` |
| 13 | 1.31% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 14 | 1.24% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 20431` |
| 15 | 1.19% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22616` |
| 16 | 1.16% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 17 | 1.00% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 18 | 0.97% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 19 | 0.97% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 20 | 0.89% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 21 | 0.82% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 22 | 0.80% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 23 | 0.75% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11115` |
| 24 | 0.75% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 25 | 0.68% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 26 | 0.66% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 27 | 0.63% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 28 | 0.58% | `net.minecraft.util.Mth.packDegrees(float) line: 183` |
| 29 | 0.49% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20457` |
| 30 | 0.49% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19770` |

GC pauses: 0, total 0 ms

