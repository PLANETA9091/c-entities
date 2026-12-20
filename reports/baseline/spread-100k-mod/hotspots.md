# JVM hotspots (JFR ExecutionSample)

Samples: 9932

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.93% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13905` |
| 2 | 3.91% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12136` |
| 3 | 3.28% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22129` |
| 4 | 2.98% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.61% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.51% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 7 | 2.42% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 2.41% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24503` |
| 9 | 2.16% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8751` |
| 10 | 2.05% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 1.69% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 12 | 1.68% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22684` |
| 13 | 1.56% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 1.33% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 15 | 1.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11818` |
| 16 | 1.01% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12836` |
| 17 | 0.79% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13976` |
| 18 | 0.78% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 19 | 0.76% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20019` |
| 20 | 0.69% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 21 | 0.65% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 22 | 0.62% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 23 | 0.56% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 24 | 0.53% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22701` |
| 25 | 0.52% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13983` |
| 26 | 0.52% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 27 | 0.51% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 28 | 0.51% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 29 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 30 | 0.46% | `java.util.ArrayList$Itr.next() line: 1058` |
| 31 | 0.46% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 32 | 0.44% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22136` |
| 33 | 0.43% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 34 | 0.40% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 35 | 0.38% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 36 | 0.37% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 17820` |
| 37 | 0.29% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 38 | 0.29% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 39 | 0.28% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 40 | 0.27% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 41 | 0.26% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10951` |
| 42 | 0.25% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 43 | 0.24% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 44 | 0.24% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 17761` |
| 45 | 0.24% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 46 | 0.22% | `java.util.Collection.stream() line: 748` |
| 47 | 0.22% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 48 | 0.21% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 49 | 0.21% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 50 | 0.20% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 51 | 0.20% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 52 | 0.20% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 53 | 0.20% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 54 | 0.20% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22044` |
| 55 | 0.20% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 56 | 0.19% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getUpdating(int) line: 393` |
| 57 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.NewChunkHolder.getCurrentGenStatus() line: 1328` |
| 58 | 0.19% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20804` |
| 59 | 0.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 60 | 0.18% | `net.minecraft.util.StaticCache2D.get(int, int) line: 49` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 8.04% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 6.41% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 4.09% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22009` |
| 4 | 2.88% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 5 | 2.61% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 2.48% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23958` |
| 7 | 2.35% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8474` |
| 8 | 2.12% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 17666` |
| 9 | 1.97% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19271` |
| 10 | 1.75% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 11 | 1.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 12 | 1.23% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11835` |
| 13 | 1.14% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 14 | 1.07% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 15 | 0.96% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22694` |
| 16 | 0.87% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 17 | 0.84% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11035` |
| 18 | 0.82% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 19 | 0.78% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 19984` |
| 20 | 0.77% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 21 | 0.68% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 22 | 0.68% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 23 | 0.66% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11824` |
| 24 | 0.61% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10935` |
| 25 | 0.58% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 26 | 0.54% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 27 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 28 | 0.48% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 29 | 0.48% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22167` |
| 30 | 0.46% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |

GC pauses: 0, total 0 ms

