# JVM hotspots (JFR ExecutionSample)

Samples: 10924

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.09% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12514` |
| 2 | 6.17% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19935` |
| 3 | 5.29% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 4.41% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10958` |
| 5 | 3.71% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 2.42% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20114` |
| 7 | 2.36% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 8 | 2.07% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 9 | 2.04% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 10 | 1.68% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 11 | 1.60% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.46% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 13 | 1.19% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7781` |
| 14 | 1.17% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11647` |
| 15 | 0.80% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7016` |
| 16 | 0.77% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12545` |
| 17 | 0.74% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18078` |
| 18 | 0.72% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 19 | 0.58% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7027` |
| 20 | 0.54% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12360` |
| 21 | 0.51% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 22 | 0.50% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 23 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 24 | 0.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 25 | 0.45% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 26 | 0.45% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 27 | 0.45% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 28 | 0.42% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9817` |
| 29 | 0.41% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16140` |
| 30 | 0.39% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 31 | 0.38% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10647` |
| 32 | 0.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19905` |
| 33 | 0.36% | `java.util.ArrayList$Itr.next() line: 1058` |
| 34 | 0.35% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 35 | 0.33% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 36 | 0.33% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 37 | 0.31% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 38 | 0.31% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 39 | 0.28% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7793` |
| 40 | 0.27% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3599` |
| 41 | 0.26% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 42 | 0.26% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 43 | 0.23% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getUpdating(int) line: 393` |
| 44 | 0.23% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 45 | 0.23% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 46 | 0.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19858` |
| 47 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 48 | 0.22% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 49 | 0.21% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 50 | 0.20% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 51 | 0.20% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 52 | 0.20% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 53 | 0.19% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 54 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 762` |
| 55 | 0.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12544` |
| 56 | 0.19% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 57 | 0.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 58 | 0.18% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4210` |
| 59 | 0.18% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10370` |
| 60 | 0.18% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.49% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 9.83% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 3 | 6.15% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 3.68% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 5 | 3.24% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7020` |
| 6 | 2.42% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 7 | 1.68% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 8 | 1.62% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7225` |
| 9 | 1.58% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7504` |
| 10 | 1.53% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15986` |
| 11 | 1.35% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10664` |
| 12 | 1.32% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 13 | 0.98% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 14 | 0.83% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9901` |
| 15 | 0.81% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9801` |
| 16 | 0.77% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18043` |
| 17 | 0.75% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 18 | 0.63% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20124` |
| 19 | 0.57% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 20 | 0.56% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20001` |
| 21 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 22 | 0.49% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 23 | 0.46% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10653` |
| 24 | 0.44% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 25 | 0.44% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 26 | 0.44% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 27 | 0.43% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19888` |
| 28 | 0.42% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 29 | 0.38% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 30 | 0.38% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14182` |

GC pauses: 0, total 0 ms

