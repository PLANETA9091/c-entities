# JVM hotspots (JFR ExecutionSample)

Samples: 9225

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 9.03% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11825` |
| 2 | 4.91% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.66% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10482` |
| 4 | 2.87% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 2.56% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.41% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 7 | 2.37% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 1.85% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16636` |
| 9 | 1.84% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10171` |
| 10 | 1.81% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17974` |
| 11 | 1.42% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7432` |
| 12 | 1.41% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 13 | 1.25% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 14 | 1.03% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 15 | 0.83% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 16 | 0.72% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 17 | 0.65% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6667` |
| 18 | 0.63% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 19 | 0.57% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 20 | 0.56% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 21 | 0.56% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6678` |
| 22 | 0.55% | `java.util.Map.forEach(BiConsumer) line: 723` |
| 23 | 0.53% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3862` |
| 24 | 0.53% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 25 | 0.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 26 | 0.44% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 27 | 0.44% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 1000` |
| 28 | 0.44% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11830` |
| 29 | 0.41% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 30 | 0.41% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18008` |
| 31 | 0.35% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 762` |
| 32 | 0.35% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1465` |
| 33 | 0.34% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 34 | 0.34% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3292` |
| 35 | 0.34% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7441` |
| 36 | 0.33% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11856` |
| 37 | 0.30% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 38 | 0.30% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 39 | 0.29% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 40 | 0.28% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 41 | 0.27% | `net.minecraft.world.level.levelgen.Heightmap.update(int, int, int, BlockState) line: 101` |
| 42 | 0.27% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 43 | 0.26% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 44 | 0.26% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11829` |
| 45 | 0.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18268` |
| 46 | 0.25% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15240` |
| 47 | 0.25% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7444` |
| 48 | 0.24% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 49 | 0.24% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17992` |
| 50 | 0.22% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 51 | 0.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18605` |
| 52 | 0.21% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1155` |
| 53 | 0.21% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3857` |
| 54 | 0.21% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 55 | 0.21% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11832` |
| 56 | 0.21% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11844` |
| 57 | 0.20% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 58 | 0.20% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getUpdating(int) line: 393` |
| 59 | 0.20% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 60 | 0.20% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.27% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.07% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 3.19% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6671` |
| 4 | 2.89% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18284` |
| 5 | 2.81% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17981` |
| 6 | 2.62% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15145` |
| 7 | 2.14% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 8 | 2.07% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7155` |
| 9 | 1.41% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10188` |
| 10 | 1.37% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6876` |
| 11 | 1.25% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16644` |
| 12 | 1.15% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 13 | 1.11% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 14 | 1.03% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 15 | 0.88% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10177` |
| 16 | 0.86% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16653` |
| 17 | 0.82% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11834` |
| 18 | 0.69% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 19 | 0.69% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11886` |
| 20 | 0.68% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6918` |
| 21 | 0.65% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 22 | 0.65% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 23 | 0.55% | `net.minecraft.server.waypoints.ServerWaypointManager.untrackWaypoint(WaypointTransmitter) line: 59` |
| 24 | 0.50% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 25 | 0.49% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 26 | 0.48% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9425` |
| 27 | 0.47% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 28 | 0.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 29 | 0.44% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 30 | 0.41% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getAtIndexAcquire(ConcurrentChainedLong2ReferenceHashTable$TableEntry[], int) line: 187` |

GC pauses: 0, total 0 ms

