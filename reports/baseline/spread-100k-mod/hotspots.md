# JVM hotspots (JFR ExecutionSample)

Samples: 10766

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.15% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19624` |
| 2 | 7.90% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12366` |
| 3 | 4.75% | `java.util.HashMap.getNode(Object) line: 586` |
| 4 | 4.68% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 3.44% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10810` |
| 6 | 2.68% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 2.52% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 2.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19803` |
| 9 | 2.09% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1810` |
| 10 | 1.89% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7633` |
| 11 | 1.86% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 12 | 1.68% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 13 | 1.50% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 1.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10499` |
| 15 | 1.18% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11499` |
| 16 | 0.84% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17780` |
| 17 | 0.76% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 18 | 0.64% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 19 | 0.62% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 20 | 0.52% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 21 | 0.51% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6868` |
| 22 | 0.47% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 23 | 0.46% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 24 | 0.45% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 25 | 0.44% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 26 | 0.43% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 27 | 0.39% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 28 | 0.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 29 | 0.32% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 30 | 0.30% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 31 | 0.28% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 32 | 0.28% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 33 | 0.28% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 34 | 0.27% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 35 | 0.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19547` |
| 36 | 0.26% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6879` |
| 37 | 0.26% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 38 | 0.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19594` |
| 39 | 0.25% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 40 | 0.22% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 41 | 0.21% | `net.minecraft.world.level.levelgen.Heightmap.update(int, int, int, BlockState) line: 101` |
| 42 | 0.20% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 43 | 0.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10505` |
| 44 | 0.20% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 45 | 0.20% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 46 | 0.19% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 47 | 0.19% | `dev.planeta9091.centities.CeHooks$NmMap.probe(int) line: 14184` |
| 48 | 0.19% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9669` |
| 49 | 0.18% | `java.util.ArrayList$Itr.next() line: 1058` |
| 50 | 0.18% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4072` |
| 51 | 0.17% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 52 | 0.17% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19549` |
| 53 | 0.16% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getUpdating(int) line: 389` |
| 54 | 0.16% | `dev.planeta9091.centities.CeHooks$NmMap.get(int) line: 14191` |
| 55 | 0.16% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 56 | 0.15% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 57 | 0.15% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 765` |
| 58 | 0.15% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |
| 59 | 0.15% | `sun.misc.Unsafe.beforeMemoryAccess() line: 1777` |
| 60 | 0.15% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11500` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.52% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 8.47% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 3 | 5.69% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 4.74% | `java.util.HashMap.containsKey(Object) line: 603` |
| 5 | 2.88% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6872` |
| 6 | 2.68% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 2.19% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1446` |
| 8 | 2.03% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7356` |
| 9 | 1.89% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15749` |
| 10 | 1.37% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 11 | 1.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10516` |
| 12 | 1.00% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 13 | 0.97% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7077` |
| 14 | 0.85% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 17745` |
| 15 | 0.85% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12396` |
| 16 | 0.70% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19813` |
| 17 | 0.65% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 18 | 0.64% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19804` |
| 19 | 0.61% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 20 | 0.58% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 21 | 0.58% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19690` |
| 22 | 0.56% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 23 | 0.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10505` |
| 24 | 0.44% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 25 | 0.41% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 26 | 0.41% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 27 | 0.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 28 | 0.37% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9753` |
| 29 | 0.37% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7119` |
| 30 | 0.37% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |

GC pauses: 0, total 0 ms

