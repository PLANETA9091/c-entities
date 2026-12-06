# JVM hotspots (JFR ExecutionSample)

Samples: 8134

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.29% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12093` |
| 2 | 7.14% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10582` |
| 3 | 6.07% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.47% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 3.06% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.09% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 2.05% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18248` |
| 8 | 1.76% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16905` |
| 9 | 1.41% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 10 | 1.41% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 11 | 1.25% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6677` |
| 12 | 1.14% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 13 | 1.11% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7442` |
| 14 | 0.95% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18282` |
| 15 | 0.89% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10271` |
| 16 | 0.75% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 17 | 0.75% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 18 | 0.73% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6688` |
| 19 | 0.73% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12098` |
| 20 | 0.70% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 21 | 0.63% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 22 | 0.55% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 23 | 0.54% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 24 | 0.53% | `java.util.HashMap.getNode(Object) line: 586` |
| 25 | 0.52% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3872` |
| 26 | 0.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 27 | 0.48% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 28 | 0.48% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12097` |
| 29 | 0.45% | `dev.planeta9091.centities.CeHooks.syncVelReadWord(Entity, int) line: 18074` |
| 30 | 0.38% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 31 | 0.37% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 32 | 0.37% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7451` |
| 33 | 0.36% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15568` |
| 34 | 0.34% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12124` |
| 35 | 0.33% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 36 | 0.32% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 37 | 0.32% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15509` |
| 38 | 0.32% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 39 | 0.31% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1465` |
| 40 | 0.28% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10763` |
| 41 | 0.28% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3302` |
| 42 | 0.28% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12100` |
| 43 | 0.27% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 44 | 0.27% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7454` |
| 45 | 0.26% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 46 | 0.26% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 47 | 0.26% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1467` |
| 48 | 0.25% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 49 | 0.23% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 762` |
| 50 | 0.23% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 51 | 0.23% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3867` |
| 52 | 0.23% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12112` |
| 53 | 0.22% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 54 | 0.22% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 55 | 0.21% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.idFor(Object, PaletteResize) line: 135` |
| 56 | 0.21% | `net.minecraft.world.level.levelgen.Heightmap.primeHeightmaps(ChunkAccess, Set) line: 76` |
| 57 | 0.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18911` |
| 58 | 0.21% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18266` |
| 59 | 0.21% | `java.lang.Iterable.forEach(Consumer) line: 75` |
| 60 | 0.20% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.12% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 9.55% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 3.68% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18590` |
| 4 | 3.59% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6681` |
| 5 | 3.32% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18255` |
| 6 | 2.21% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6886` |
| 7 | 2.21% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15414` |
| 8 | 2.00% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 9 | 1.81% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7165` |
| 10 | 1.41% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16913` |
| 11 | 1.41% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10288` |
| 12 | 1.16% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16922` |
| 13 | 0.95% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12102` |
| 14 | 0.92% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 15 | 0.91% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9525` |
| 16 | 0.89% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 17 | 0.75% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 18 | 0.71% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12154` |
| 19 | 0.70% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 20 | 0.70% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10277` |
| 21 | 0.63% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6928` |
| 22 | 0.61% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 23 | 0.61% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 24 | 0.58% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 25 | 0.54% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 26 | 0.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 27 | 0.48% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 28 | 0.47% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18275` |
| 29 | 0.45% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7951` |
| 30 | 0.45% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6684` |

GC pauses: 0, total 0 ms

