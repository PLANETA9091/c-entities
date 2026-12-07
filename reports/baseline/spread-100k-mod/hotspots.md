# JVM hotspots (JFR ExecutionSample)

Samples: 8174

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.59% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12119` |
| 2 | 7.29% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10608` |
| 3 | 6.42% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.72% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 2.89% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.14% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 1.92% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16931` |
| 8 | 1.88% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18292` |
| 9 | 1.55% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 10 | 1.48% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6693` |
| 11 | 1.30% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 12 | 1.06% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7458` |
| 13 | 0.83% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 14 | 0.77% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10297` |
| 15 | 0.72% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 16 | 0.71% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 17 | 0.69% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 18 | 0.65% | `dev.planeta9091.centities.CeHooks.syncVelReadWord(Entity, int) line: 18118` |
| 19 | 0.64% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6704` |
| 20 | 0.61% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18326` |
| 21 | 0.59% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 22 | 0.57% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 23 | 0.55% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3888` |
| 24 | 0.55% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12123` |
| 25 | 0.54% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 26 | 0.53% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12124` |
| 27 | 0.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 28 | 0.46% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 29 | 0.45% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 30 | 0.44% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1465` |
| 31 | 0.43% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 32 | 0.42% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 33 | 0.40% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 34 | 0.39% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 35 | 0.37% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12150` |
| 36 | 0.37% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 37 | 0.32% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 38 | 0.31% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 39 | 0.31% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3318` |
| 40 | 0.31% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7470` |
| 41 | 0.31% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 42 | 0.28% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15594` |
| 43 | 0.27% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10789` |
| 44 | 0.26% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 45 | 0.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10020` |
| 46 | 0.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19253` |
| 47 | 0.23% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1467` |
| 48 | 0.21% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 49 | 0.21% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 50 | 0.21% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7467` |
| 51 | 0.21% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3883` |
| 52 | 0.21% | `java.util.IdentityHashMap.containsKey(Object) line: 374` |
| 53 | 0.21% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 54 | 0.21% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18310` |
| 55 | 0.20% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |
| 56 | 0.20% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 57 | 0.20% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 58 | 0.20% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 59 | 0.20% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11995` |
| 60 | 0.20% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6944` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.22% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 9.93% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 4.27% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6697` |
| 4 | 3.58% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18299` |
| 5 | 3.08% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18832` |
| 6 | 2.35% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6902` |
| 7 | 2.23% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15440` |
| 8 | 2.15% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 9 | 1.60% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7181` |
| 10 | 1.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 11 | 1.30% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16939` |
| 12 | 1.03% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12128` |
| 13 | 0.91% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 14 | 0.84% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16948` |
| 15 | 0.83% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 16 | 0.73% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12180` |
| 17 | 0.71% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 18 | 0.69% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9551` |
| 19 | 0.69% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 20 | 0.67% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10303` |
| 21 | 0.67% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6944` |
| 22 | 0.62% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18319` |
| 23 | 0.61% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 24 | 0.60% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 25 | 0.53% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1472` |
| 26 | 0.51% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7967` |
| 27 | 0.50% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6700` |
| 28 | 0.49% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 29 | 0.48% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 30 | 0.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |

GC pauses: 0, total 0 ms

