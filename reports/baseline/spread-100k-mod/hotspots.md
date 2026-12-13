# JVM hotspots (JFR ExecutionSample)

Samples: 9290

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.96% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12415` |
| 2 | 6.68% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19673` |
| 3 | 5.82% | `java.util.HashMap.getNode(Object) line: 586` |
| 4 | 5.78% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 5.09% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10859` |
| 6 | 3.11% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1810` |
| 7 | 2.62% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 2.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19852` |
| 9 | 2.06% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.44% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 11 | 1.13% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11548` |
| 12 | 1.12% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7682` |
| 13 | 1.10% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 14 | 1.01% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6917` |
| 15 | 0.90% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17829` |
| 16 | 0.81% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 17 | 0.70% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 18 | 0.62% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 19 | 0.62% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 20 | 0.60% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 21 | 0.53% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 22 | 0.53% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 23 | 0.52% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 24 | 0.48% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6928` |
| 25 | 0.44% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 26 | 0.42% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 27 | 0.42% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10548` |
| 28 | 0.37% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 29 | 0.34% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 30 | 0.32% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 31 | 0.32% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 32 | 0.32% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15893` |
| 33 | 0.31% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 34 | 0.31% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 35 | 0.29% | `java.util.ArrayList$Itr.next() line: 1058` |
| 36 | 0.28% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 37 | 0.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19596` |
| 38 | 0.26% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3503` |
| 39 | 0.26% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 40 | 0.25% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 41 | 0.25% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 42 | 0.25% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10435` |
| 43 | 0.24% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 44 | 0.23% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 45 | 0.23% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11040` |
| 46 | 0.23% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 47 | 0.22% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 48 | 0.20% | `net.minecraft.world.level.levelgen.Heightmap.lambda$static$0(BlockState) line: 28` |
| 49 | 0.19% | `org.spigotmc.WatchdogThread.monotonicMillis() line: 36` |
| 50 | 0.19% | `net.minecraft.world.entity.Entity.getZ() line: 5140` |
| 51 | 0.19% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 52 | 0.18% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 53 | 0.18% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9718` |
| 54 | 0.17% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 55 | 0.17% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |
| 56 | 0.17% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 762` |
| 57 | 0.17% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 58 | 0.17% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7296` |
| 59 | 0.17% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7694` |
| 60 | 0.17% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10294` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.17% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 9.56% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 3 | 7.06% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 5.81% | `java.util.HashMap.containsKey(Object) line: 603` |
| 5 | 3.30% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6921` |
| 6 | 3.20% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1446` |
| 7 | 2.06% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 8 | 1.71% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7126` |
| 9 | 1.43% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7405` |
| 10 | 1.24% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 11 | 1.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10565` |
| 12 | 1.18% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15798` |
| 13 | 0.97% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 17794` |
| 14 | 0.73% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 15 | 0.70% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 16 | 0.70% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19862` |
| 17 | 0.67% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12445` |
| 18 | 0.65% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 19 | 0.64% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9802` |
| 20 | 0.62% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 8206` |
| 21 | 0.61% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19739` |
| 22 | 0.56% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 23 | 0.52% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10554` |
| 24 | 0.48% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 25 | 0.46% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19626` |
| 26 | 0.44% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 27 | 0.43% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 28 | 0.43% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 29 | 0.43% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 30 | 0.42% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |

GC pauses: 0, total 0 ms

