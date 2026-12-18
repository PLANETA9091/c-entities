# JVM hotspots (JFR ExecutionSample)

Samples: 10205

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.88% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12744` |
| 2 | 3.87% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11188` |
| 3 | 3.77% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21673` |
| 4 | 3.21% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 3.04% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20858` |
| 6 | 2.65% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 7 | 2.45% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 2.44% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 9 | 2.30% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 10 | 1.99% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 11 | 1.81% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 12 | 1.76% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7947` |
| 13 | 1.49% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 1.19% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7268` |
| 15 | 1.11% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10877` |
| 16 | 0.95% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11877` |
| 17 | 0.71% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 18 | 0.65% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 19 | 0.63% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7154` |
| 20 | 0.62% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 21 | 0.60% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18723` |
| 22 | 0.59% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 23 | 0.58% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12775` |
| 24 | 0.53% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 25 | 0.51% | `java.util.ArrayList$Itr.next() line: 1058` |
| 26 | 0.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 27 | 0.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 28 | 0.45% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 29 | 0.44% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 30 | 0.44% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 31 | 0.43% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 32 | 0.43% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 33 | 0.42% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 34 | 0.38% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12590` |
| 35 | 0.36% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 36 | 0.30% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 37 | 0.30% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 38 | 0.30% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7162` |
| 39 | 0.29% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 40 | 0.28% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 41 | 0.27% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 42 | 0.25% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 43 | 0.25% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4255` |
| 44 | 0.24% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 45 | 0.24% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16582` |
| 46 | 0.24% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16523` |
| 47 | 0.24% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10047` |
| 48 | 0.23% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10883` |
| 49 | 0.22% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 50 | 0.22% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7282` |
| 51 | 0.22% | `dev.planeta9091.centities.CeHooks.standQuietStamp(ArmorStand, int) line: 7011` |
| 52 | 0.21% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.NewChunkHolder.getCurrentGenStatus() line: 1328` |
| 53 | 0.21% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19978` |
| 54 | 0.20% | `org.spigotmc.WatchdogThread.run() line: 66` |
| 55 | 0.20% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 56 | 0.19% | `net.minecraft.world.level.levelgen.Heightmap.primeHeightmaps(ChunkAccess, Set) line: 76` |
| 57 | 0.19% | `java.util.Collection.stream() line: 748` |
| 58 | 0.18% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 59 | 0.18% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 60 | 0.18% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 9.93% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 7.68% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 3 | 6.43% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 2.51% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7391` |
| 5 | 2.50% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16428` |
| 6 | 2.44% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 2.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20988` |
| 8 | 2.04% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7670` |
| 9 | 1.92% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18012` |
| 10 | 1.89% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 11 | 1.05% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10894` |
| 12 | 1.03% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 13 | 1.02% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 14 | 0.93% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 15 | 0.77% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21112` |
| 16 | 0.73% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 17 | 0.71% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10883` |
| 18 | 0.67% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 19 | 0.67% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10131` |
| 20 | 0.66% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 21 | 0.62% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18688` |
| 22 | 0.61% | `net.minecraft.util.StaticCache2D.map(StaticCache2D$MappingFunction) line: 36` |
| 23 | 0.55% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 24 | 0.54% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 25 | 0.53% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 26 | 0.49% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 27 | 0.47% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7433` |
| 28 | 0.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 29 | 0.46% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 30 | 0.45% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20894` |

GC pauses: 0, total 0 ms

