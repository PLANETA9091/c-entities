# JVM hotspots (JFR ExecutionSample)

Samples: 18514

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 14.79% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 9.72% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 3 | 9.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20857` |
| 4 | 5.95% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 4.26% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12551` |
| 6 | 2.09% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11684` |
| 7 | 1.36% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 8 | 1.27% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10995` |
| 10 | 1.18% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 11 | 1.13% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17828` |
| 12 | 0.88% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 13 | 0.88% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 14 | 0.86% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 15 | 0.86% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 16 | 0.72% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 17 | 0.72% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7051` |
| 18 | 0.71% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 19 | 0.66% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 20 | 0.61% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7040` |
| 21 | 0.60% | `java.util.ArrayList$Itr.next() line: 1058` |
| 22 | 0.57% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 23 | 0.56% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 24 | 0.55% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 25 | 0.55% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 26 | 0.50% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7805` |
| 27 | 0.48% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 28 | 0.46% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11685` |
| 29 | 0.46% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20756` |
| 30 | 0.46% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 31 | 0.46% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12582` |
| 32 | 0.46% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20735` |
| 33 | 0.43% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 34 | 0.43% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 35 | 0.43% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 36 | 0.42% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4230` |
| 37 | 0.41% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 38 | 0.39% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 39 | 0.39% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 40 | 0.39% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 41 | 0.35% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 42 | 0.33% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 43 | 0.30% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 44 | 0.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 45 | 0.28% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10684` |
| 46 | 0.27% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14219` |
| 47 | 0.26% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4234` |
| 48 | 0.25% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9861` |
| 49 | 0.25% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 50 | 0.24% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 51 | 0.24% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 52 | 0.24% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 53 | 0.23% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 54 | 0.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 55 | 0.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20867` |
| 56 | 0.21% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 57 | 0.21% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11673` |
| 58 | 0.20% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 59 | 0.18% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9849` |
| 60 | 0.18% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.13% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 9.14% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17819` |
| 3 | 5.95% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 5.78% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20743` |
| 5 | 5.36% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 6 | 4.31% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17784` |
| 7 | 2.93% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.92% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7044` |
| 9 | 2.32% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 10 | 2.01% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20858` |
| 11 | 1.92% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20867` |
| 12 | 1.59% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7249` |
| 13 | 1.55% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 14 | 1.47% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 15 | 1.43% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 16 | 1.33% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 17 | 1.13% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 18 | 1.08% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 19 | 0.90% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16235` |
| 20 | 0.88% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1453` |
| 21 | 0.81% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 22 | 0.77% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10690` |
| 23 | 0.77% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9838` |
| 24 | 0.75% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7528` |
| 25 | 0.69% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 26 | 0.66% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 27 | 0.66% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17829` |
| 28 | 0.65% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 29 | 0.59% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 30 | 0.57% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17820` |

GC pauses: 0, total 0 ms

