# JVM hotspots (JFR ExecutionSample)

Samples: 6792

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.95% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11268` |
| 2 | 5.73% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.59% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9978` |
| 4 | 3.34% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 2.37% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15743` |
| 6 | 2.13% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17042` |
| 7 | 1.90% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 1.77% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7157` |
| 9 | 1.74% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9629` |
| 10 | 1.72% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 11 | 1.68% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17023` |
| 12 | 1.53% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 1.50% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 1.25% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 1.18% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6416` |
| 16 | 1.13% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 17 | 1.12% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 18 | 1.00% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 19 | 0.88% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 912` |
| 20 | 0.87% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11272` |
| 21 | 0.77% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14355` |
| 22 | 0.72% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 23 | 0.71% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11273` |
| 24 | 0.68% | `net.minecraft.world.entity.Entity.discard(EntityRemoveEvent$Cause) line: 685` |
| 25 | 0.66% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6420` |
| 26 | 0.65% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 27 | 0.60% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3627` |
| 28 | 0.54% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7166` |
| 29 | 0.54% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 30 | 0.53% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 31 | 0.49% | `java.util.HashMap.getNode(Object) line: 586` |
| 32 | 0.49% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9635` |
| 33 | 0.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 34 | 0.47% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 35 | 0.47% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 36 | 0.44% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 37 | 0.43% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6705` |
| 38 | 0.40% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1258` |
| 39 | 0.37% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 40 | 0.35% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 41 | 0.34% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9516` |
| 42 | 0.34% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1261` |
| 43 | 0.32% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9485` |
| 44 | 0.31% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 45 | 0.31% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6660` |
| 46 | 0.28% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9352` |
| 47 | 0.28% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 48 | 0.28% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6685` |
| 49 | 0.27% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 50 | 0.25% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1156` |
| 51 | 0.25% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11299` |
| 52 | 0.22% | `net.minecraft.world.level.chunk.LevelChunk.getListenerRegistry(int) line: 272` |
| 53 | 0.22% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3224` |
| 54 | 0.22% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11257` |
| 55 | 0.22% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6779` |
| 56 | 0.22% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 57 | 0.21% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 58 | 0.21% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 59 | 0.21% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 60 | 0.21% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11287` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.15% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 9.13% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 4.33% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17301` |
| 4 | 3.93% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6417` |
| 5 | 3.24% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17027` |
| 6 | 2.69% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 7 | 2.49% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6892` |
| 8 | 2.09% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6618` |
| 9 | 1.69% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15760` |
| 10 | 1.59% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 11 | 1.52% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15751` |
| 12 | 1.37% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6660` |
| 13 | 1.19% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 896` |
| 14 | 1.13% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 8896` |
| 15 | 1.00% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 16 | 0.94% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11329` |
| 17 | 0.90% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11277` |
| 18 | 0.82% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7627` |
| 19 | 0.80% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14278` |
| 20 | 0.78% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 21 | 0.75% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9639` |
| 22 | 0.71% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 23 | 0.71% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 24 | 0.69% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 25 | 0.68% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14292` |
| 26 | 0.66% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 27 | 0.65% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1026` |
| 28 | 0.62% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 29 | 0.62% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6418` |
| 30 | 0.60% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1265` |

GC pauses: 0, total 0 ms

