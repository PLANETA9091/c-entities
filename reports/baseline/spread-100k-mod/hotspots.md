# JVM hotspots (JFR ExecutionSample)

Samples: 7886

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 9.94% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11825` |
| 2 | 6.99% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10482` |
| 3 | 5.88% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.68% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 3.21% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.04% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17974` |
| 7 | 1.80% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.72% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16636` |
| 9 | 1.64% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 10 | 1.47% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7432` |
| 11 | 1.39% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 12 | 1.38% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 13 | 1.08% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6667` |
| 14 | 0.96% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10171` |
| 15 | 0.95% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 16 | 0.82% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11887` |
| 17 | 0.80% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 18 | 0.68% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6678` |
| 19 | 0.65% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 20 | 0.57% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11829` |
| 21 | 0.56% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 22 | 0.55% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 23 | 0.53% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 24 | 0.52% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3862` |
| 25 | 0.52% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 26 | 0.48% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 27 | 0.48% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 28 | 0.47% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11856` |
| 29 | 0.47% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11702` |
| 30 | 0.43% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18008` |
| 31 | 0.43% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 32 | 0.43% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11830` |
| 33 | 0.39% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 34 | 0.34% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 35 | 0.33% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 36 | 0.33% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7441` |
| 37 | 0.30% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15240` |
| 38 | 0.30% | `java.util.Map.forEach(BiConsumer) line: 723` |
| 39 | 0.30% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11832` |
| 40 | 0.30% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 41 | 0.29% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 42 | 0.29% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10177` |
| 43 | 0.27% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 44 | 0.25% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7444` |
| 45 | 0.25% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 46 | 0.24% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17992` |
| 47 | 0.24% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3292` |
| 48 | 0.23% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 49 | 0.23% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 50 | 0.23% | `dev.planeta9091.centities.CeHooks.syncVelReadWord(Entity, int) line: 17801` |
| 51 | 0.23% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11844` |
| 52 | 0.22% | `org.spigotmc.WatchdogThread.monotonicMillis() line: 36` |
| 53 | 0.22% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6918` |
| 54 | 0.22% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3857` |
| 55 | 0.20% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1155` |
| 56 | 0.20% | `org.spigotmc.WatchdogThread.run() line: 66` |
| 57 | 0.20% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 58 | 0.20% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 59 | 0.20% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11701` |
| 60 | 0.20% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3858` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.53% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 9.55% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 4.03% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6671` |
| 4 | 3.58% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17981` |
| 5 | 3.01% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18284` |
| 6 | 2.14% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7155` |
| 7 | 1.98% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 8 | 1.93% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6876` |
| 9 | 1.89% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15145` |
| 10 | 1.62% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10188` |
| 11 | 1.39% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16653` |
| 12 | 1.39% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16644` |
| 13 | 0.86% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 14 | 0.86% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 15 | 0.80% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 16 | 0.79% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 17 | 0.75% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 18 | 0.75% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10177` |
| 19 | 0.71% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 20 | 0.63% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11834` |
| 21 | 0.55% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 22 | 0.55% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7910` |
| 23 | 0.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9425` |
| 24 | 0.55% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 25 | 0.52% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6918` |
| 26 | 0.52% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 27 | 0.52% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17997` |
| 28 | 0.52% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1472` |
| 29 | 0.49% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 30 | 0.43% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |

GC pauses: 0, total 0 ms

