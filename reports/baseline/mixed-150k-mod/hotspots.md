# JVM hotspots (JFR ExecutionSample)

Samples: 21550

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.63% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21253` |
| 2 | 8.46% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 8.07% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 7.35% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21421` |
| 5 | 4.66% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.03% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13103` |
| 7 | 2.34% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12204` |
| 8 | 1.87% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11515` |
| 9 | 1.72% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.52% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21246` |
| 11 | 1.18% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 20209` |
| 12 | 1.18% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 13 | 1.14% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 14 | 1.07% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22647` |
| 15 | 0.90% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 16 | 0.86% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 17 | 0.76% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 18 | 0.74% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 19 | 0.72% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8174` |
| 20 | 0.69% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 21 | 0.66% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 22 | 0.57% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 23 | 0.54% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 24 | 0.53% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4296` |
| 25 | 0.52% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 26 | 0.49% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 27 | 0.45% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20001` |
| 28 | 0.45% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14848` |
| 29 | 0.43% | `java.util.ArrayList$Itr.next() line: 1058` |
| 30 | 0.41% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13174` |
| 31 | 0.40% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 32 | 0.39% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11204` |
| 33 | 0.38% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 19217` |
| 34 | 0.38% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21284` |
| 35 | 0.36% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 36 | 0.35% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21420` |
| 37 | 0.33% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13181` |
| 38 | 0.32% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 39 | 0.32% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 40 | 0.32% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 41 | 0.31% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 42 | 0.31% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10374` |
| 43 | 0.31% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 44 | 0.30% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 45 | 0.28% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 46 | 0.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21858` |
| 47 | 0.27% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 48 | 0.27% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 49 | 0.27% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 50 | 0.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 51 | 0.23% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 52 | 0.22% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 53 | 0.22% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21438` |
| 54 | 0.22% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 55 | 0.21% | `net.minecraft.world.entity.Entity.moonrise$getChunkStatus() line: 423` |
| 56 | 0.21% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4300` |
| 57 | 0.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21806` |
| 58 | 0.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 59 | 0.19% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21415` |
| 60 | 0.18% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21418` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.14% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 21187` |
| 2 | 8.79% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22102` |
| 3 | 8.07% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 7.41% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18469` |
| 5 | 4.65% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 6 | 4.11% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 3.08% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 8 | 2.66% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 9 | 1.89% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 10 | 1.76% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21431` |
| 11 | 1.76% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 12 | 1.44% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 13 | 1.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 14 | 1.22% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16864` |
| 15 | 1.18% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21276` |
| 16 | 1.17% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21284` |
| 17 | 1.03% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 18 | 0.99% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11210` |
| 19 | 0.91% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 20 | 0.84% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21422` |
| 21 | 0.80% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7897` |
| 22 | 0.78% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 18521` |
| 23 | 0.75% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 24 | 0.71% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 25 | 0.67% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10358` |
| 26 | 0.58% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 27 | 0.51% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1453` |
| 28 | 0.50% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 29 | 0.50% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 30 | 0.49% | `net.minecraft.util.Mth.packDegrees(float) line: 183` |

GC pauses: 0, total 0 ms

