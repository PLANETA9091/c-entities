# JVM hotspots (JFR ExecutionSample)

Samples: 4600

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.87% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 5.70% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21782` |
| 3 | 4.11% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 3.67% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.83% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 1.46% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12690` |
| 7 | 1.39% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.28% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 9 | 1.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.24% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18812` |
| 11 | 1.13% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 12 | 1.13% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11966` |
| 13 | 1.13% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14500` |
| 14 | 1.11% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 15 | 0.91% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 16 | 0.89% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 17 | 0.87% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 18 | 0.72% | `java.util.ArrayList$Itr.next() line: 1058` |
| 19 | 0.57% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 20 | 0.57% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 21 | 0.52% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 22 | 0.52% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21221` |
| 23 | 0.46% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 24 | 0.46% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 25 | 0.46% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18673` |
| 26 | 0.39% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 27 | 0.39% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 28 | 0.39% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 29 | 0.35% | `net.minecraft.world.entity.Mob.requiresCustomPersistence() line: 778` |
| 30 | 0.35% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 31 | 0.30% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 32 | 0.30% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 33 | 0.30% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21110` |
| 34 | 0.28% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 35 | 0.28% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16554` |
| 36 | 0.28% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18110` |
| 37 | 0.28% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 188` |
| 38 | 0.28% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 39 | 0.26% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 40 | 0.26% | `net.minecraft.world.level.levelgen.Heightmap.update(int, int, int, BlockState) line: 101` |
| 41 | 0.26% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 42 | 0.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21089` |
| 43 | 0.26% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 20067` |
| 44 | 0.26% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 45 | 0.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 46 | 0.26% | `net.minecraft.world.phys.Vec3.lengthSqr() line: 191` |
| 47 | 0.26% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 48 | 0.26% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 49 | 0.24% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 50 | 0.24% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 51 | 0.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 52 | 0.24% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 53 | 0.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21072` |
| 54 | 0.22% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 55 | 0.22% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 56 | 0.22% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 57 | 0.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20967` |
| 58 | 0.20% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 59 | 0.20% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 60 | 0.20% | `it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap.find(int) line: 238` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.78% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 3.91% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18101` |
| 3 | 3.67% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 3.65% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21097` |
| 5 | 3.41% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21221` |
| 6 | 3.09% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16517` |
| 7 | 2.04% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 8 | 1.76% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 9 | 1.48% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18066` |
| 10 | 1.43% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 11 | 1.37% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 12 | 1.33% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18777` |
| 13 | 1.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 14 | 1.17% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |
| 15 | 1.09% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 16 | 0.91% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10220` |
| 17 | 0.87% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 18 | 0.87% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16538` |
| 19 | 0.78% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 20 | 0.78% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 21 | 0.72% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 22 | 0.72% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 23 | 0.70% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 24 | 0.70% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21212` |
| 25 | 0.59% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 26 | 0.59% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 18276` |
| 27 | 0.57% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 28 | 0.57% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 29 | 0.54% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 30 | 0.50% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |

GC pauses: 0, total 0 ms

