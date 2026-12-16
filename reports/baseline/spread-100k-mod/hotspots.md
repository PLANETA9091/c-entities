# JVM hotspots (JFR ExecutionSample)

Samples: 10646

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.13% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12538` |
| 2 | 6.50% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 6.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20664` |
| 4 | 4.31% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10982` |
| 5 | 2.61% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.59% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 7 | 2.56% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20844` |
| 8 | 2.11% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 9 | 1.83% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.55% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 11 | 1.47% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.39% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 13 | 1.32% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7805` |
| 14 | 1.32% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11671` |
| 15 | 0.67% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18517` |
| 16 | 0.67% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7040` |
| 17 | 0.67% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 18 | 0.65% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 19 | 0.64% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 20 | 0.59% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 21 | 0.59% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 22 | 0.56% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 23 | 0.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10671` |
| 24 | 0.54% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 25 | 0.54% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 26 | 0.53% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 27 | 0.53% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 28 | 0.50% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 29 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 30 | 0.43% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 31 | 0.39% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 32 | 0.38% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16376` |
| 33 | 0.37% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7051` |
| 34 | 0.37% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 35 | 0.36% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16317` |
| 36 | 0.33% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 37 | 0.28% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 38 | 0.28% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7817` |
| 39 | 0.27% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 40 | 0.27% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 41 | 0.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20587` |
| 42 | 0.25% | `net.minecraft.world.level.levelgen.Heightmap.update(int, int, int, BlockState) line: 101` |
| 43 | 0.25% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3623` |
| 44 | 0.25% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 45 | 0.25% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 46 | 0.25% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 47 | 0.24% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 995` |
| 48 | 0.23% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 49 | 0.23% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 50 | 0.23% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 51 | 0.22% | `net.minecraft.world.level.levelgen.Heightmap.primeHeightmaps(ChunkAccess, Set) line: 76` |
| 52 | 0.20% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20634` |
| 53 | 0.19% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7814` |
| 54 | 0.19% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9841` |
| 55 | 0.18% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4230` |
| 56 | 0.18% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 57 | 0.18% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4234` |
| 58 | 0.17% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 59 | 0.17% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 60 | 0.17% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10677` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 9.95% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 8.68% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 3 | 6.24% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 3.16% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7044` |
| 5 | 2.50% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17806` |
| 6 | 2.20% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 7 | 1.85% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7528` |
| 8 | 1.83% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 9 | 1.52% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 10 | 1.46% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16222` |
| 11 | 1.27% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7249` |
| 12 | 1.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10688` |
| 13 | 1.01% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 14 | 0.93% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9925` |
| 15 | 0.93% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17771` |
| 16 | 0.71% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20854` |
| 17 | 0.70% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18482` |
| 18 | 0.69% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12568` |
| 19 | 0.66% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10677` |
| 20 | 0.60% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20730` |
| 21 | 0.59% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 22 | 0.58% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 23 | 0.56% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20845` |
| 24 | 0.54% | `net.minecraft.util.StaticCache2D.map(StaticCache2D$MappingFunction) line: 36` |
| 25 | 0.54% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 26 | 0.54% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 27 | 0.52% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 28 | 0.50% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7291` |
| 29 | 0.50% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 30 | 0.48% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |

GC pauses: 0, total 0 ms

