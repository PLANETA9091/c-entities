# JVM hotspots (JFR ExecutionSample)

Samples: 10178

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.91% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12097` |
| 2 | 4.26% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.01% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10586` |
| 4 | 3.40% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 3.14% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 6 | 2.54% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 7 | 2.50% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 2.19% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18252` |
| 9 | 2.14% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16909` |
| 10 | 1.70% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7446` |
| 11 | 1.38% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10275` |
| 12 | 1.24% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 13 | 1.04% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 14 | 0.99% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6681` |
| 15 | 0.91% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18286` |
| 16 | 0.78% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 17 | 0.73% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 18 | 0.72% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 19 | 0.60% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 20 | 0.60% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 21 | 0.55% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 22 | 0.55% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12159` |
| 23 | 0.53% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 24 | 0.50% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12128` |
| 25 | 0.49% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 1000` |
| 26 | 0.49% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11974` |
| 27 | 0.48% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 28 | 0.48% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12102` |
| 29 | 0.44% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3876` |
| 30 | 0.43% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 31 | 0.43% | `dev.planeta9091.centities.CeHooks.syncVelReadWord(Entity, int) line: 18078` |
| 32 | 0.42% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6692` |
| 33 | 0.41% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 34 | 0.36% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 35 | 0.36% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 36 | 0.36% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12101` |
| 37 | 0.33% | `net.minecraft.util.StaticCache2D.get(int, int) line: 49` |
| 38 | 0.32% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 39 | 0.30% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 40 | 0.30% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12104` |
| 41 | 0.28% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7455` |
| 42 | 0.27% | `org.spigotmc.WatchdogThread.monotonicMillis() line: 36` |
| 43 | 0.27% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 44 | 0.25% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 45 | 0.25% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.NewChunkHolder.getCurrentGenStatus() line: 1328` |
| 46 | 0.24% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3306` |
| 47 | 0.23% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 48 | 0.22% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 49 | 0.22% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15513` |
| 50 | 0.21% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 51 | 0.21% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 52 | 0.21% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6932` |
| 53 | 0.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18689` |
| 54 | 0.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18575` |
| 55 | 0.20% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 56 | 0.20% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |
| 57 | 0.20% | `dev.planeta9091.centities.CeHooks$NmMap.get(int) line: 13860` |
| 58 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 765` |
| 59 | 0.19% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3871` |
| 60 | 0.19% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18577` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.16% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 6.91% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 3.82% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18693` |
| 4 | 3.21% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18259` |
| 5 | 2.57% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15418` |
| 6 | 2.54% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6685` |
| 7 | 2.43% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 8 | 2.17% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7169` |
| 9 | 1.54% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6890` |
| 10 | 1.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10292` |
| 11 | 1.18% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 12 | 1.04% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16917` |
| 13 | 1.01% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 14 | 0.77% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10281` |
| 15 | 0.75% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 16 | 0.73% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16926` |
| 17 | 0.73% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 18 | 0.64% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12106` |
| 19 | 0.63% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6932` |
| 20 | 0.60% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 21 | 0.59% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9529` |
| 22 | 0.54% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 23 | 0.53% | `net.minecraft.util.StaticCache2D.lambda$map$0(StaticCache2D$MappingFunction, int, int) line: 36` |
| 24 | 0.51% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 25 | 0.49% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 26 | 0.49% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 27 | 0.48% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18279` |
| 28 | 0.47% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 29 | 0.47% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7955` |
| 30 | 0.45% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |

GC pauses: 0, total 0 ms

