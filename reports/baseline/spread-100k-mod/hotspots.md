# JVM hotspots (JFR ExecutionSample)

Samples: 8094

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.12% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 6.10% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12534` |
| 3 | 3.81% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20512` |
| 4 | 2.80% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20692` |
| 5 | 2.79% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 6 | 2.79% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 7 | 2.73% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 2.46% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10978` |
| 9 | 1.64% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.56% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 11 | 1.09% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11667` |
| 12 | 1.06% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7810` |
| 13 | 1.01% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7801` |
| 14 | 1.00% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 15 | 0.93% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7047` |
| 16 | 0.88% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 17 | 0.86% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 18 | 0.86% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7036` |
| 19 | 0.83% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12565` |
| 20 | 0.82% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20435` |
| 21 | 0.74% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 22 | 0.67% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16313` |
| 23 | 0.67% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 24 | 0.65% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 25 | 0.64% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10667` |
| 26 | 0.63% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 27 | 0.61% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 28 | 0.53% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 29 | 0.52% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11159` |
| 30 | 0.52% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 31 | 0.51% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16372` |
| 32 | 0.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 33 | 0.46% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 34 | 0.44% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 35 | 0.40% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 36 | 0.38% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 37 | 0.36% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10673` |
| 38 | 0.36% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 39 | 0.35% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 40 | 0.33% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 41 | 0.33% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7287` |
| 42 | 0.31% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 43 | 0.28% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18438` |
| 44 | 0.28% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 45 | 0.27% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9844` |
| 46 | 0.26% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 47 | 0.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 48 | 0.26% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17736` |
| 49 | 0.26% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12380` |
| 50 | 0.26% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 51 | 0.25% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4230` |
| 52 | 0.25% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 53 | 0.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20482` |
| 54 | 0.23% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 55 | 0.22% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7813` |
| 56 | 0.22% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 57 | 0.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20591` |
| 58 | 0.21% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 59 | 0.21% | `java.util.ArrayList$Itr.next() line: 1058` |
| 60 | 0.21% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 8.54% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 8.14% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 3 | 4.90% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 3.34% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7040` |
| 5 | 3.09% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 6 | 2.68% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17727` |
| 7 | 2.34% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7524` |
| 8 | 1.95% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7245` |
| 9 | 1.64% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 10 | 1.52% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20702` |
| 11 | 1.47% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 12 | 1.32% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9921` |
| 13 | 1.27% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 14 | 0.89% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 15 | 0.84% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 16 | 0.82% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 17 | 0.82% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 18 | 0.78% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20693` |
| 19 | 0.74% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 20 | 0.72% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16218` |
| 21 | 0.68% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17724` |
| 22 | 0.63% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 23 | 0.63% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7043` |
| 24 | 0.62% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 25 | 0.59% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9821` |
| 26 | 0.58% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10673` |
| 27 | 0.56% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 28 | 0.56% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16239` |
| 29 | 0.52% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20578` |
| 30 | 0.52% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |

GC pauses: 0, total 0 ms

