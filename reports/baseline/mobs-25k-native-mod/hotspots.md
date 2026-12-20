# JVM hotspots (JFR ExecutionSample)

Samples: 4721

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.66% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.81% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 4.19% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.28% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23235` |
| 5 | 3.09% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 2.37% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12917` |
| 7 | 1.99% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22610` |
| 8 | 1.33% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 9 | 1.25% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 10 | 1.14% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 11 | 1.14% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13843` |
| 12 | 1.08% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20467` |
| 13 | 0.95% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 14 | 0.89% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 15 | 0.85% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 16 | 0.80% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 17 | 0.70% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 18 | 0.68% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 19 | 0.61% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 20 | 0.57% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25501` |
| 21 | 0.55% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22603` |
| 22 | 0.53% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 23 | 0.51% | `java.util.ArrayList$Itr.next() line: 1058` |
| 24 | 0.51% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 25 | 0.44% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 26 | 0.42% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 27 | 0.38% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 28 | 0.36% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 29 | 0.36% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 30 | 0.36% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 31 | 0.34% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 32 | 0.34% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 33 | 0.34% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 34 | 0.32% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 35 | 0.32% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 36 | 0.30% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 37 | 0.30% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 365` |
| 38 | 0.28% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 39 | 0.28% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 40 | 0.28% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15730` |
| 41 | 0.28% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18151` |
| 42 | 0.28% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 43 | 0.25% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 44 | 0.25% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 45 | 0.25% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22641` |
| 46 | 0.25% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 47 | 0.25% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21459` |
| 48 | 0.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 49 | 0.23% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 50 | 0.23% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 51 | 0.23% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 52 | 0.23% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 53 | 0.23% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18209` |
| 54 | 0.23% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 55 | 0.23% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 56 | 0.21% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 57 | 0.21% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 58 | 0.21% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 59 | 0.21% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 4557` |
| 60 | 0.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24765` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 4.94% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18114` |
| 2 | 4.19% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 3 | 4.02% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24956` |
| 4 | 3.30% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22457` |
| 5 | 3.05% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 6 | 2.71% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19719` |
| 7 | 2.44% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 9 | 1.84% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23257` |
| 10 | 1.63% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22627` |
| 11 | 1.44% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 12 | 1.27% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 20432` |
| 13 | 1.21% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 14 | 1.17% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 15 | 1.08% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 16 | 1.02% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 17 | 1.00% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11116` |
| 18 | 0.95% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 19 | 0.93% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 20 | 0.78% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 21 | 0.78% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23236` |
| 22 | 0.74% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19731` |
| 23 | 0.72% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 24 | 0.68% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 25 | 0.68% | `net.minecraft.util.Mth.packDegrees(float) line: 183` |
| 26 | 0.61% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 27 | 0.57% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 28 | 0.57% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 29 | 0.55% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 30 | 0.55% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |

GC pauses: 0, total 0 ms

