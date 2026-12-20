# JVM hotspots (JFR ExecutionSample)

Samples: 10211

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 4.59% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13617` |
| 2 | 3.12% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21834` |
| 3 | 2.90% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.65% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24201` |
| 5 | 2.59% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11848` |
| 6 | 2.47% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 7 | 2.28% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 1.86% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11530` |
| 9 | 1.85% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.47% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22382` |
| 11 | 1.43% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 12 | 1.39% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 21754` |
| 13 | 1.33% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 1.33% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 15 | 1.22% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8463` |
| 16 | 1.03% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 17 | 0.92% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 18 | 0.87% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21827` |
| 19 | 0.85% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7949` |
| 20 | 0.71% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 21 | 0.70% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13688` |
| 22 | 0.68% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12548` |
| 23 | 0.60% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 24 | 0.59% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 25 | 0.57% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10663` |
| 26 | 0.56% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 20723` |
| 27 | 0.55% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 19731` |
| 28 | 0.52% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 29 | 0.51% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 30 | 0.49% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 31 | 0.45% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 32 | 0.43% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21865` |
| 33 | 0.42% | `java.util.ArrayList$Itr.next() line: 1058` |
| 34 | 0.42% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 35 | 0.42% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 36 | 0.41% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 37 | 0.38% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 38 | 0.37% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22399` |
| 39 | 0.36% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13695` |
| 40 | 0.34% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11536` |
| 41 | 0.34% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 42 | 0.33% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 43 | 0.33% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 44 | 0.33% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1875` |
| 45 | 0.30% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 46 | 0.29% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 47 | 0.28% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8475` |
| 48 | 0.28% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3928` |
| 49 | 0.28% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 17532` |
| 50 | 0.27% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20544` |
| 51 | 0.24% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 52 | 0.24% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 53 | 0.24% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 54 | 0.24% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20531` |
| 55 | 0.24% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 56 | 0.24% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 57 | 0.23% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 58 | 0.23% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 59 | 0.23% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8472` |
| 60 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 765` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.27% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 6.59% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 4.73% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 21721` |
| 4 | 3.23% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 5 | 2.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23656` |
| 6 | 1.85% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 1.79% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8186` |
| 8 | 1.77% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 9 | 1.60% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 17378` |
| 10 | 1.47% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18983` |
| 11 | 1.40% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23465` |
| 12 | 1.28% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 13 | 0.98% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22392` |
| 14 | 0.97% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10647` |
| 15 | 0.92% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 16 | 0.92% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 17 | 0.86% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7949` |
| 18 | 0.85% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11547` |
| 19 | 0.84% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 7935` |
| 20 | 0.80% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21865` |
| 21 | 0.79% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 22 | 0.78% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22383` |
| 23 | 0.75% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 24 | 0.74% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 25 | 0.64% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11536` |
| 26 | 0.60% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 27 | 0.59% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 28 | 0.58% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 19696` |
| 29 | 0.57% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 30 | 0.56% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21857` |

GC pauses: 0, total 0 ms

