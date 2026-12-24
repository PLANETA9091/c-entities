# JVM hotspots (JFR ExecutionSample)

Samples: 10417

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.57% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 5.39% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14753` |
| 3 | 3.65% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23839` |
| 4 | 3.28% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 3.12% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12540` |
| 6 | 2.30% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 7 | 2.25% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 2.22% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 9 | 1.86% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9064` |
| 10 | 1.66% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25300` |
| 11 | 1.61% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 12 | 1.38% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 13 | 1.20% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 14 | 1.11% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 1.05% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 16 | 1.02% | `net.minecraft.world.entity.LivingEntity.getYHeadRot() line: 4107` |
| 17 | 0.76% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27136` |
| 18 | 0.76% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26135` |
| 19 | 0.66% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12776` |
| 20 | 0.60% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27240` |
| 21 | 0.58% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 22 | 0.58% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28025` |
| 23 | 0.51% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 24 | 0.50% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21287` |
| 25 | 0.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 26 | 0.48% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14824` |
| 27 | 0.48% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 28 | 0.45% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27187` |
| 29 | 0.42% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14831` |
| 30 | 0.41% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 31 | 0.40% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 32 | 0.39% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 33 | 0.36% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 34 | 0.36% | `java.util.ArrayList$Itr.next() line: 1058` |
| 35 | 0.35% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 36 | 0.33% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object, int) line: 22253` |
| 37 | 0.32% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 38 | 0.31% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 39 | 0.30% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25105` |
| 40 | 0.30% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 41 | 0.29% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24933` |
| 42 | 0.28% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 43 | 0.28% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26243` |
| 44 | 0.27% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.idFor(Object, PaletteResize) line: 135` |
| 45 | 0.27% | `org.spigotmc.WatchdogThread.run() line: 66` |
| 46 | 0.27% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23951` |
| 47 | 0.27% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23876` |
| 48 | 0.26% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19014` |
| 49 | 0.26% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 50 | 0.25% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 51 | 0.24% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 52 | 0.23% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 53 | 0.22% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 54 | 0.22% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 4403` |
| 55 | 0.22% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 56 | 0.21% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 57 | 0.20% | `org.spigotmc.WatchdogThread.run() line: 63` |
| 58 | 0.20% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23844` |
| 59 | 0.20% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25287` |
| 60 | 0.19% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.81% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 4.89% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23637` |
| 3 | 4.64% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 2.66% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 5 | 2.36% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 6 | 2.28% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23951` |
| 7 | 2.20% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8787` |
| 8 | 2.15% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26134` |
| 9 | 2.11% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26204` |
| 10 | 1.84% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25067` |
| 11 | 1.72% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18911` |
| 12 | 1.62% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24933` |
| 13 | 1.57% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25003` |
| 14 | 1.38% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 15 | 1.34% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25299` |
| 16 | 1.08% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10542` |
| 17 | 1.08% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25207` |
| 18 | 1.04% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27166` |
| 19 | 0.96% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 20 | 0.80% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26284` |
| 21 | 0.71% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23878` |
| 22 | 0.68% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23983` |
| 23 | 0.65% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 24 | 0.61% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24983` |
| 25 | 0.59% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 26 | 0.57% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11348` |
| 27 | 0.56% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27431` |
| 28 | 0.53% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 21252` |
| 29 | 0.52% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26254` |
| 30 | 0.48% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 16498` |

GC pauses: 0, total 0 ms

