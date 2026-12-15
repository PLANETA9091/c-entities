# JVM hotspots (JFR ExecutionSample)

Samples: 9545

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 9.00% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12519` |
| 2 | 6.72% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20082` |
| 3 | 5.52% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 5.09% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10963` |
| 5 | 4.09% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 2.89% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 7 | 2.76% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 8 | 2.33% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20261` |
| 9 | 1.94% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.73% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 1.46% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.20% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7786` |
| 13 | 0.84% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11652` |
| 14 | 0.82% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.82% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7021` |
| 16 | 0.81% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18225` |
| 17 | 0.69% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12550` |
| 18 | 0.60% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 19 | 0.59% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 20 | 0.58% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 21 | 0.58% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 22 | 0.57% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 23 | 0.54% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12365` |
| 24 | 0.52% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7032` |
| 25 | 0.52% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 26 | 0.49% | `java.util.ArrayList$Itr.next() line: 1058` |
| 27 | 0.47% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 28 | 0.47% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 29 | 0.45% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 30 | 0.45% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 31 | 0.45% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3604` |
| 32 | 0.40% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10652` |
| 33 | 0.39% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 34 | 0.37% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 35 | 0.36% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 36 | 0.34% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 37 | 0.34% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 38 | 0.32% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 39 | 0.32% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16287` |
| 40 | 0.30% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 41 | 0.27% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 42 | 0.26% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 43 | 0.25% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 44 | 0.25% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9822` |
| 45 | 0.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20052` |
| 46 | 0.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20005` |
| 47 | 0.21% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 48 | 0.21% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16228` |
| 49 | 0.20% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3800` |
| 50 | 0.19% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 51 | 0.19% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 52 | 0.19% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 53 | 0.19% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7798` |
| 54 | 0.18% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 55 | 0.18% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 56 | 0.18% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 57 | 0.18% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4211` |
| 58 | 0.17% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4220` |
| 59 | 0.17% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11144` |
| 60 | 0.17% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20030` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.03% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 10.27% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 3 | 6.60% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 4.04% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 5 | 3.11% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7025` |
| 6 | 2.90% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 7 | 1.94% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 8 | 1.81% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16133` |
| 9 | 1.55% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7509` |
| 10 | 1.48% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7230` |
| 11 | 1.23% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10669` |
| 12 | 0.95% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 13 | 0.82% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 14 | 0.82% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18190` |
| 15 | 0.75% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20271` |
| 16 | 0.73% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 17 | 0.71% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 18 | 0.67% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 19 | 0.67% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9906` |
| 20 | 0.62% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20148` |
| 21 | 0.59% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 22 | 0.58% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 23 | 0.57% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 24 | 0.57% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10658` |
| 25 | 0.57% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 26 | 0.54% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 27 | 0.50% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20035` |
| 28 | 0.48% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 29 | 0.48% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 30 | 0.48% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9806` |

GC pauses: 0, total 0 ms

