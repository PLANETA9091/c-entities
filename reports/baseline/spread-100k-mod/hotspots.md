# JVM hotspots (JFR ExecutionSample)

Samples: 8344

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.40% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13985` |
| 2 | 5.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12216` |
| 3 | 4.93% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.18% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 3.13% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25215` |
| 6 | 2.96% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 7 | 2.04% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 8 | 2.00% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8831` |
| 9 | 1.97% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22599` |
| 10 | 1.80% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 11 | 1.47% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12916` |
| 12 | 1.45% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 13 | 1.33% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 1.04% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23500` |
| 15 | 0.99% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23182` |
| 16 | 0.86% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 17 | 0.85% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 18 | 0.71% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20466` |
| 19 | 0.70% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 20 | 0.68% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 21 | 0.65% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 22 | 0.62% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 23 | 0.61% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 24 | 0.54% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11898` |
| 25 | 0.53% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22698` |
| 26 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 27 | 0.48% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 28 | 0.47% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 29 | 0.47% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14063` |
| 30 | 0.46% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18267` |
| 31 | 0.42% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 32 | 0.42% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 33 | 0.42% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 34 | 0.37% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18208` |
| 35 | 0.37% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22500` |
| 36 | 0.34% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 37 | 0.32% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23207` |
| 38 | 0.30% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 39 | 0.30% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 40 | 0.29% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 41 | 0.29% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 4256` |
| 42 | 0.28% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14056` |
| 43 | 0.28% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 44 | 0.26% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8840` |
| 45 | 0.25% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14059` |
| 46 | 0.25% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 47 | 0.24% | `net.minecraft.world.level.levelgen.Heightmap.primeHeightmaps(ChunkAccess, Set) line: 76` |
| 48 | 0.24% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 49 | 0.24% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 50 | 0.23% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 51 | 0.23% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4944` |
| 52 | 0.23% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 53 | 0.23% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19724` |
| 54 | 0.23% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11031` |
| 55 | 0.22% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 56 | 0.22% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 4452` |
| 57 | 0.22% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 58 | 0.20% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 59 | 0.20% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 60 | 0.20% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22630` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 8.23% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 7.62% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 3.39% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 4 | 3.26% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22456` |
| 5 | 3.09% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 6 | 2.47% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8554` |
| 7 | 1.93% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23499` |
| 8 | 1.80% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 9 | 1.74% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 10 | 1.73% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11915` |
| 11 | 1.64% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22698` |
| 12 | 1.58% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24670` |
| 13 | 1.53% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18113` |
| 14 | 1.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 15 | 1.01% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11115` |
| 16 | 0.92% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 17 | 0.89% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19718` |
| 18 | 0.87% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 19 | 0.84% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 20 | 0.83% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11904` |
| 21 | 0.73% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 22 | 0.73% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 20431` |
| 23 | 0.67% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23183` |
| 24 | 0.67% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 25 | 0.66% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 26 | 0.65% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 27 | 0.62% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 28 | 0.61% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 29 | 0.60% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 30 | 0.56% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23198` |

GC pauses: 0, total 0 ms

