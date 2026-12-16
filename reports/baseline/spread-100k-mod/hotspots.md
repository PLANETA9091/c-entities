# JVM hotspots (JFR ExecutionSample)

Samples: 11602

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.75% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20677` |
| 2 | 7.38% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12551` |
| 3 | 5.36% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.21% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10995` |
| 5 | 2.35% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.33% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20857` |
| 7 | 2.32% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 8 | 2.26% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 9 | 2.10% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 10 | 1.68% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 1.65% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 12 | 1.64% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7805` |
| 13 | 1.24% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 1.10% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10684` |
| 15 | 1.04% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11684` |
| 16 | 0.78% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 17 | 0.73% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7040` |
| 18 | 0.66% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18530` |
| 19 | 0.66% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 20 | 0.63% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 21 | 0.56% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 22 | 0.52% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 23 | 0.51% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 24 | 0.50% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12582` |
| 25 | 0.47% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 26 | 0.46% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 27 | 0.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 28 | 0.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20647` |
| 29 | 0.43% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 30 | 0.42% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12397` |
| 31 | 0.41% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 32 | 0.40% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 33 | 0.39% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7051` |
| 34 | 0.39% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20600` |
| 35 | 0.38% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16389` |
| 36 | 0.37% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 37 | 0.37% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 38 | 0.34% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 39 | 0.33% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 40 | 0.31% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 41 | 0.30% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 42 | 0.29% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 762` |
| 43 | 0.28% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9854` |
| 44 | 0.26% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 45 | 0.25% | `java.util.ArrayList$Itr.next() line: 1058` |
| 46 | 0.25% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 47 | 0.24% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16330` |
| 48 | 0.22% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 49 | 0.22% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 50 | 0.22% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 51 | 0.21% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 52 | 0.21% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4234` |
| 53 | 0.20% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4230` |
| 54 | 0.20% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3623` |
| 55 | 0.18% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 56 | 0.18% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 57 | 0.18% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 58 | 0.18% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 59 | 0.17% | `org.spigotmc.WatchdogThread.run() line: 66` |
| 60 | 0.16% | `net.minecraft.util.StaticCache2D.get(int, int) line: 49` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.57% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 9.33% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 3 | 5.27% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 2.82% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7044` |
| 5 | 2.35% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 2.03% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17819` |
| 7 | 1.96% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7528` |
| 8 | 1.83% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 9 | 1.72% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16235` |
| 10 | 1.28% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7249` |
| 11 | 1.16% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 12 | 0.95% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 13 | 0.94% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10701` |
| 14 | 0.82% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9938` |
| 15 | 0.81% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17784` |
| 16 | 0.76% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10690` |
| 17 | 0.75% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 18 | 0.72% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18495` |
| 19 | 0.67% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20867` |
| 20 | 0.66% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 21 | 0.66% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 22 | 0.65% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20858` |
| 23 | 0.60% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 24 | 0.57% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9838` |
| 25 | 0.53% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 26 | 0.50% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 27 | 0.47% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20743` |
| 28 | 0.46% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 29 | 0.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 30 | 0.44% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |

GC pauses: 0, total 0 ms

