# JVM hotspots (JFR ExecutionSample)

Samples: 18482

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 13.33% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 10.30% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 3 | 8.55% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21436` |
| 4 | 7.15% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.92% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12981` |
| 6 | 1.74% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 7 | 1.57% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 8 | 1.56% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12082` |
| 9 | 1.41% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 10 | 1.33% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11393` |
| 11 | 1.26% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 12 | 1.18% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 13 | 1.11% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 14 | 1.06% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18335` |
| 15 | 0.89% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22007` |
| 16 | 0.84% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 17 | 0.81% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 18 | 0.76% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 19 | 0.72% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 20292` |
| 20 | 0.69% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 21 | 0.67% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 22 | 0.61% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 23 | 0.61% | `java.util.ArrayList$Itr.next() line: 1058` |
| 24 | 0.61% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 25 | 0.60% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 26 | 0.59% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 27 | 0.58% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8152` |
| 28 | 0.57% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21335` |
| 29 | 0.51% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13059` |
| 30 | 0.48% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 31 | 0.47% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4274` |
| 32 | 0.45% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 33 | 0.44% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 34 | 0.42% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 35 | 0.42% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12083` |
| 36 | 0.41% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 37 | 0.39% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 38 | 0.38% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21314` |
| 39 | 0.34% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 40 | 0.32% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 41 | 0.32% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 42 | 0.32% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 19037` |
| 43 | 0.29% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 44 | 0.28% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4278` |
| 45 | 0.28% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 46 | 0.27% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13052` |
| 47 | 0.25% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11082` |
| 48 | 0.25% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 49 | 0.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 50 | 0.24% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 51 | 0.23% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 52 | 0.23% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14726` |
| 53 | 0.22% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10252` |
| 54 | 0.21% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10259` |
| 55 | 0.19% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 56 | 0.18% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 57 | 0.18% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 58 | 0.17% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 59 | 0.16% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 60 | 0.16% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.45% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 9.85% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18326` |
| 3 | 7.15% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 6.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21322` |
| 5 | 5.87% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18291` |
| 6 | 4.34% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 2.46% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 8 | 2.27% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 9 | 1.85% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21437` |
| 10 | 1.83% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 11 | 1.69% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18336` |
| 12 | 1.69% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21446` |
| 13 | 1.52% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 14 | 1.42% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 15 | 1.35% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 16 | 1.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 17 | 1.24% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 18 | 1.03% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 19 | 0.87% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 20 | 0.85% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16742` |
| 21 | 0.84% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1453` |
| 22 | 0.80% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11088` |
| 23 | 0.79% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7875` |
| 24 | 0.78% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21297` |
| 25 | 0.77% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10236` |
| 26 | 0.75% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 27 | 0.74% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 28 | 0.64% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14726` |
| 29 | 0.60% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 30 | 0.53% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |

GC pauses: 0, total 0 ms

