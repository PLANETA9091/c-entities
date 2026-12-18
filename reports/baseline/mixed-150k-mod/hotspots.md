# JVM hotspots (JFR ExecutionSample)

Samples: 21509

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 11.03% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.66% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 6.60% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 5.26% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12818` |
| 5 | 4.82% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21196` |
| 6 | 4.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21767` |
| 7 | 2.34% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11951` |
| 8 | 2.11% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.97% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11262` |
| 10 | 1.43% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 1.13% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 12 | 1.13% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 13 | 1.08% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7342` |
| 14 | 1.08% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 15 | 0.91% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 16 | 0.89% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 17 | 0.85% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 18 | 0.74% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 19 | 0.73% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 20 | 0.72% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8021` |
| 21 | 0.70% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 22 | 0.60% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10951` |
| 23 | 0.57% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 24 | 0.53% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 25 | 0.53% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 26 | 0.52% | `java.util.ArrayList$Itr.next() line: 1058` |
| 27 | 0.49% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 28 | 0.48% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 29 | 0.45% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4263` |
| 30 | 0.41% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 31 | 0.41% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 32 | 0.41% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18095` |
| 33 | 0.39% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18797` |
| 34 | 0.37% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 35 | 0.37% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7228` |
| 36 | 0.36% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 37 | 0.35% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10121` |
| 38 | 0.33% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 39 | 0.33% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 40 | 0.33% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 41 | 0.31% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 20052` |
| 42 | 0.30% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 43 | 0.30% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 44 | 0.29% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 45 | 0.29% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 46 | 0.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21074` |
| 47 | 0.26% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7236` |
| 48 | 0.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 49 | 0.23% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14486` |
| 50 | 0.22% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4267` |
| 51 | 0.22% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10141` |
| 52 | 0.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21095` |
| 53 | 0.20% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 54 | 0.19% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 55 | 0.18% | `net.minecraft.world.entity.LivingEntity.getYHeadRot() line: 4107` |
| 56 | 0.17% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 443` |
| 57 | 0.17% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20929` |
| 58 | 0.16% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 59 | 0.16% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7373` |
| 60 | 0.16% | `net.minecraft.world.phys.Vec3.lengthSqr() line: 191` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.78% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 8.67% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21082` |
| 3 | 8.66% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 6.23% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18086` |
| 5 | 5.70% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 6 | 3.37% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 7 | 2.63% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.41% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 9 | 2.15% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 10 | 2.11% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7465` |
| 11 | 1.76% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21206` |
| 12 | 1.44% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16502` |
| 13 | 1.39% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21197` |
| 14 | 1.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 15 | 1.28% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18096` |
| 16 | 0.95% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 17 | 0.95% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 18 | 0.94% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 19 | 0.94% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10957` |
| 20 | 0.89% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 21 | 0.87% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11901` |
| 22 | 0.87% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7744` |
| 23 | 0.83% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10105` |
| 24 | 0.67% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18051` |
| 25 | 0.64% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 26 | 0.57% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12848` |
| 27 | 0.57% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 28 | 0.51% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 29 | 0.50% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 30 | 0.49% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20962` |

GC pauses: 0, total 0 ms

