# JVM hotspots (JFR ExecutionSample)

Samples: 9375

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.32% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13986` |
| 2 | 3.57% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22610` |
| 3 | 3.05% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12217` |
| 5 | 2.18% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.11% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25509` |
| 7 | 1.98% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 8 | 1.87% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11899` |
| 9 | 1.77% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.53% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 11 | 1.35% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22603` |
| 12 | 1.33% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24773` |
| 13 | 1.33% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 8318` |
| 14 | 1.09% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23235` |
| 15 | 1.08% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 16 | 1.06% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 17 | 0.94% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 18 | 0.84% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8832` |
| 19 | 0.79% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21459` |
| 20 | 0.71% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 21 | 0.70% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14057` |
| 22 | 0.66% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 23 | 0.65% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 24 | 0.64% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22641` |
| 25 | 0.62% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 26 | 0.58% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 27 | 0.57% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 28 | 0.57% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 21280` |
| 29 | 0.51% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20467` |
| 30 | 0.50% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11905` |
| 31 | 0.50% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 32 | 0.48% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 33 | 0.44% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 34 | 0.43% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12917` |
| 35 | 0.42% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23266` |
| 36 | 0.41% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 37 | 0.41% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11032` |
| 38 | 0.39% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 39 | 0.38% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 40 | 0.37% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 4297` |
| 41 | 0.36% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 21267` |
| 42 | 0.36% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 43 | 0.35% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 44 | 0.35% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 45 | 0.34% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11027` |
| 46 | 0.33% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14064` |
| 47 | 0.33% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 48 | 0.33% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 49 | 0.32% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1875` |
| 50 | 0.31% | `net.minecraft.world.level.levelgen.Heightmap.update(int, int, int, BlockState) line: 101` |
| 51 | 0.31% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 52 | 0.31% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 53 | 0.29% | `java.util.ArrayList$Itr.next() line: 1058` |
| 54 | 0.29% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23257` |
| 55 | 0.29% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14082` |
| 56 | 0.29% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 57 | 0.27% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 58 | 0.27% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4949` |
| 59 | 0.27% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8841` |
| 60 | 0.27% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.35% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 6.08% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 5.93% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22457` |
| 4 | 4.00% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 5 | 2.03% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24964` |
| 6 | 1.98% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 7 | 1.97% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 8 | 1.77% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 9 | 1.46% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19719` |
| 10 | 1.42% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8555` |
| 11 | 1.33% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 8304` |
| 12 | 1.22% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22641` |
| 13 | 1.13% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18114` |
| 14 | 1.10% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 15 | 1.09% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11016` |
| 16 | 1.05% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23257` |
| 17 | 0.96% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 18 | 0.86% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11905` |
| 19 | 0.79% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22633` |
| 20 | 0.78% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23236` |
| 21 | 0.76% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 22 | 0.73% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11116` |
| 23 | 0.69% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 24 | 0.66% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 25 | 0.66% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 26 | 0.64% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 27 | 0.61% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 28 | 0.60% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 29 | 0.60% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 30 | 0.58% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |

GC pauses: 0, total 0 ms

