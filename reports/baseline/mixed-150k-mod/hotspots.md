# JVM hotspots (JFR ExecutionSample)

Samples: 21889

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 9.85% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22610` |
| 2 | 8.36% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 7.99% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 7.82% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23235` |
| 5 | 4.54% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 2.84% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13986` |
| 7 | 2.44% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12917` |
| 8 | 2.03% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12217` |
| 9 | 1.88% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.58% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22603` |
| 11 | 1.46% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25501` |
| 12 | 1.28% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 21733` |
| 13 | 1.13% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 14 | 0.95% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 15 | 0.95% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 16 | 0.79% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 17 | 0.77% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 18 | 0.74% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8832` |
| 19 | 0.71% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 20 | 0.69% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 21 | 0.61% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 22 | 0.56% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 23 | 0.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11899` |
| 24 | 0.54% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 25 | 0.51% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 26 | 0.48% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4945` |
| 27 | 0.47% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 28 | 0.44% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23266` |
| 29 | 0.43% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14060` |
| 30 | 0.41% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22641` |
| 31 | 0.40% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 32 | 0.39% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21459` |
| 33 | 0.39% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23188` |
| 34 | 0.38% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 35 | 0.38% | `java.util.ArrayList$Itr.next() line: 1058` |
| 36 | 0.37% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15731` |
| 37 | 0.37% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20467` |
| 38 | 0.36% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11032` |
| 39 | 0.35% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 40 | 0.32% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 41 | 0.32% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 42 | 0.30% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 43 | 0.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 44 | 0.27% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 45 | 0.27% | `net.minecraft.world.entity.Entity.getSharedFlag(int)` |
| 46 | 0.26% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 47 | 0.26% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14064` |
| 48 | 0.26% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 49 | 0.26% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 50 | 0.26% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 51 | 0.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 52 | 0.25% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 53 | 0.22% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 54 | 0.22% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11052` |
| 55 | 0.21% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22506` |
| 56 | 0.19% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22711` |
| 57 | 0.19% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22540` |
| 58 | 0.18% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4949` |
| 59 | 0.18% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 60 | 0.18% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23179` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 12.53% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22457` |
| 2 | 9.53% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24956` |
| 3 | 7.99% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 7.21% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19719` |
| 5 | 4.53% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 6 | 4.15% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 3.35% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 8 | 2.70% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 9 | 2.00% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 10 | 1.92% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 11 | 1.66% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23257` |
| 12 | 1.56% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 13 | 1.50% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22610` |
| 14 | 1.16% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18114` |
| 15 | 1.11% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 16 | 0.99% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 17 | 0.93% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 18 | 0.90% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23236` |
| 19 | 0.87% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8555` |
| 20 | 0.85% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11905` |
| 21 | 0.82% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11016` |
| 22 | 0.78% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 23 | 0.77% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 24 | 0.76% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24765` |
| 25 | 0.61% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19771` |
| 26 | 0.60% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 27 | 0.51% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 28 | 0.51% | `net.minecraft.util.Mth.packDegrees(float) line: 183` |
| 29 | 0.49% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 30 | 0.47% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1453` |

GC pauses: 0, total 0 ms

