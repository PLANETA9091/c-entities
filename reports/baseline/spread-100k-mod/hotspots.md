# JVM hotspots (JFR ExecutionSample)

Samples: 7698

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.86% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11254` |
| 2 | 6.47% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9964` |
| 3 | 4.87% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.34% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.57% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 6 | 2.23% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17009` |
| 7 | 1.88% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 8 | 1.79% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15729` |
| 9 | 1.51% | `java.util.Map.forEach(BiConsumer) line: 723` |
| 10 | 1.45% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 11 | 1.36% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6402` |
| 12 | 1.33% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7143` |
| 13 | 1.17% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 14 | 1.17% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 15 | 0.83% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 912` |
| 16 | 0.82% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11259` |
| 17 | 0.81% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9615` |
| 18 | 0.65% | `dev.planeta9091.centities.CeHooks.syncVelReadWord(Entity, int) line: 16843` |
| 19 | 0.65% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 20 | 0.62% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 21 | 0.60% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 22 | 0.58% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 23 | 0.57% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 24 | 0.57% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 25 | 0.57% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 26 | 0.56% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6406` |
| 27 | 0.55% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 28 | 0.55% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17028` |
| 29 | 0.55% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 30 | 0.53% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3613` |
| 31 | 0.51% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11258` |
| 32 | 0.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 33 | 0.45% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 34 | 0.44% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 35 | 0.40% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11285` |
| 36 | 0.39% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1248` |
| 37 | 0.38% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1245` |
| 38 | 0.36% | `dev.planeta9091.centities.CeHooks.getSharedFlag$(Entity, int) line: 12837` |
| 39 | 0.31% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 40 | 0.29% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 41 | 0.27% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7142` |
| 42 | 0.26% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 43 | 0.26% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 44 | 0.26% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 45 | 0.25% | `java.util.Collection.stream() line: 748` |
| 46 | 0.25% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14341` |
| 47 | 0.23% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3608` |
| 48 | 0.23% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3043` |
| 49 | 0.23% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11261` |
| 50 | 0.23% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6765` |
| 51 | 0.22% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 52 | 0.22% | `dev.planeta9091.centities.CeHooks.standQuietStamp(ArmorStand, int) line: 6267` |
| 53 | 0.21% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 54 | 0.19% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 55 | 0.19% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getUpdating(int) line: 393` |
| 56 | 0.19% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3609` |
| 57 | 0.19% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3296` |
| 58 | 0.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9621` |
| 59 | 0.18% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 60 | 0.18% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.83% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.83% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 3.40% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6403` |
| 4 | 3.20% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17287` |
| 5 | 2.42% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17013` |
| 6 | 2.20% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6604` |
| 7 | 2.04% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 8 | 1.90% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6878` |
| 9 | 1.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9625` |
| 10 | 1.51% | `net.minecraft.server.waypoints.ServerWaypointManager.untrackWaypoint(WaypointTransmitter) line: 59` |
| 11 | 1.25% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 896` |
| 12 | 1.17% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15737` |
| 13 | 1.17% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15746` |
| 14 | 0.97% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11263` |
| 15 | 0.91% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 16 | 0.87% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 17 | 0.86% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11315` |
| 18 | 0.78% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14264` |
| 19 | 0.75% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 20 | 0.73% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 21 | 0.70% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6646` |
| 22 | 0.70% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17021` |
| 23 | 0.65% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9621` |
| 24 | 0.65% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 25 | 0.60% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 26 | 0.60% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11294` |
| 27 | 0.57% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1026` |
| 28 | 0.55% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 29 | 0.55% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1252` |
| 30 | 0.51% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6404` |

GC pauses: 0, total 0 ms

