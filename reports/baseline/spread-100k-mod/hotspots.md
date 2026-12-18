# JVM hotspots (JFR ExecutionSample)

Samples: 9959

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.92% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12833` |
| 2 | 3.96% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11277` |
| 3 | 3.70% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.50% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21782` |
| 5 | 3.06% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20967` |
| 6 | 2.78% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 2.70% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 2.38% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 9 | 2.11% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 10 | 2.02% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 11 | 1.99% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8036` |
| 12 | 1.83% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 13 | 1.40% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 1.15% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7357` |
| 15 | 1.08% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10966` |
| 16 | 0.83% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11966` |
| 17 | 0.83% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18812` |
| 18 | 0.73% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 19 | 0.73% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12864` |
| 20 | 0.62% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 21 | 0.60% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 22 | 0.53% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12679` |
| 23 | 0.52% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7243` |
| 24 | 0.49% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 25 | 0.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 26 | 0.48% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 27 | 0.48% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 28 | 0.46% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 29 | 0.43% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 30 | 0.43% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 31 | 0.43% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7251` |
| 32 | 0.39% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 33 | 0.38% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 34 | 0.36% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 35 | 0.36% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7371` |
| 36 | 0.35% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 37 | 0.34% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 38 | 0.32% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 39 | 0.32% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 40 | 0.32% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 41 | 0.31% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 42 | 0.30% | `java.util.ArrayList$Itr.next() line: 1058` |
| 43 | 0.28% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 44 | 0.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20994` |
| 45 | 0.26% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 46 | 0.25% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16612` |
| 47 | 0.24% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 48 | 0.22% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4271` |
| 49 | 0.22% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3856` |
| 50 | 0.22% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 51 | 0.21% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 52 | 0.21% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 53 | 0.20% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 54 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 55 | 0.20% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 56 | 0.20% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 57 | 0.20% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4267` |
| 58 | 0.20% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21072` |
| 59 | 0.19% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 60 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.NewChunkHolder.getCurrentGenStatus() line: 1328` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 9.30% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 7.60% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 3 | 6.16% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 2.78% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 2.66% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7480` |
| 6 | 2.49% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21097` |
| 7 | 2.19% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 8 | 2.17% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7759` |
| 9 | 1.93% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18101` |
| 10 | 1.89% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16517` |
| 11 | 1.11% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 12 | 1.10% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10983` |
| 13 | 0.92% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 14 | 0.88% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 15 | 0.85% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18777` |
| 16 | 0.74% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 17 | 0.71% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10972` |
| 18 | 0.71% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 19 | 0.68% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21221` |
| 20 | 0.59% | `net.minecraft.util.StaticCache2D.map(StaticCache2D$MappingFunction) line: 36` |
| 21 | 0.51% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 22 | 0.49% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 23 | 0.47% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 24 | 0.47% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 25 | 0.44% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 26 | 0.43% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 27 | 0.42% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10220` |
| 28 | 0.40% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 8573` |
| 29 | 0.39% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 30 | 0.39% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |

GC pauses: 0, total 0 ms

