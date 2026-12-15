# JVM hotspots (JFR ExecutionSample)

Samples: 19995

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.97% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.83% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 3 | 7.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20468` |
| 4 | 6.15% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 5.61% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20289` |
| 6 | 4.42% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12528` |
| 7 | 1.90% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11661` |
| 8 | 1.73% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.61% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10972` |
| 10 | 1.18% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 11 | 1.13% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 12 | 0.99% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 13 | 0.92% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 14 | 0.85% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17730` |
| 15 | 0.80% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10661` |
| 16 | 0.72% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7041` |
| 17 | 0.72% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 18 | 0.67% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7281` |
| 19 | 0.67% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11662` |
| 20 | 0.67% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 21 | 0.64% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 22 | 0.64% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12559` |
| 23 | 0.57% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20368` |
| 24 | 0.57% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 25 | 0.55% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 26 | 0.54% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 27 | 0.49% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 28 | 0.48% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7030` |
| 29 | 0.46% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 30 | 0.45% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 31 | 0.44% | `java.util.ArrayList$Itr.next() line: 1058` |
| 32 | 0.42% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 33 | 0.38% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 34 | 0.36% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 35 | 0.36% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 36 | 0.35% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20478` |
| 37 | 0.34% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 38 | 0.34% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 39 | 0.33% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4220` |
| 40 | 0.32% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 41 | 0.31% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 42 | 0.30% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3653` |
| 43 | 0.29% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14196` |
| 44 | 0.26% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7795` |
| 45 | 0.26% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 46 | 0.26% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9831` |
| 47 | 0.25% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 48 | 0.24% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 49 | 0.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20212` |
| 50 | 0.23% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10667` |
| 51 | 0.22% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18432` |
| 52 | 0.21% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 53 | 0.20% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 54 | 0.20% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 55 | 0.20% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17728` |
| 56 | 0.20% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 57 | 0.19% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 58 | 0.19% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11650` |
| 59 | 0.19% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 60 | 0.18% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1875` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.74% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 8.39% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17721` |
| 3 | 6.15% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 5.75% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17718` |
| 5 | 5.74% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 6 | 3.52% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 7 | 2.96% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.25% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20469` |
| 9 | 1.94% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7034` |
| 10 | 1.76% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 11 | 1.64% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20478` |
| 12 | 1.46% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7239` |
| 13 | 1.41% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20355` |
| 14 | 1.34% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 15 | 1.23% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 16 | 1.20% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 17 | 1.02% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 18 | 1.00% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16212` |
| 19 | 1.00% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 20 | 0.88% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 21 | 0.67% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 7267` |
| 22 | 0.67% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1453` |
| 23 | 0.65% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9815` |
| 24 | 0.65% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 25 | 0.61% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10667` |
| 26 | 0.58% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 27 | 0.58% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14196` |
| 28 | 0.51% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 29 | 0.51% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 30 | 0.50% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7518` |

GC pauses: 0, total 0 ms

