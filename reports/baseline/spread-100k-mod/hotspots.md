# JVM hotspots (JFR ExecutionSample)

Samples: 10910

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.32% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 3.93% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14684` |
| 3 | 2.87% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23770` |
| 4 | 2.47% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 2.35% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12533` |
| 6 | 2.31% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 7 | 2.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27171` |
| 8 | 2.03% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26066` |
| 9 | 2.01% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 10 | 1.97% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 11 | 1.95% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 12 | 1.56% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 13 | 1.26% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25231` |
| 14 | 1.26% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 15 | 1.20% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 16 | 0.88% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9057` |
| 17 | 0.83% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 8543` |
| 18 | 0.79% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27956` |
| 19 | 0.75% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 20 | 0.72% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11257` |
| 21 | 0.71% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27118` |
| 22 | 0.71% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12769` |
| 23 | 0.69% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27067` |
| 24 | 0.62% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 25 | 0.55% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 26 | 0.54% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 27 | 0.53% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 28 | 0.49% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24864` |
| 29 | 0.48% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 30 | 0.45% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26174` |
| 31 | 0.45% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14758` |
| 32 | 0.44% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21218` |
| 33 | 0.43% | `net.minecraft.world.entity.LivingEntity.getYHeadRot() line: 4107` |
| 34 | 0.43% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14762` |
| 35 | 0.41% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14755` |
| 36 | 0.38% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1875` |
| 37 | 0.38% | `dev.planeta9091.centities.CeHooks.slEmit(int, int, Object) line: 25281` |
| 38 | 0.37% | `com.google.common.collect.Lists.equalsImpl(List, Object) line: 1039` |
| 39 | 0.36% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 40 | 0.34% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27015` |
| 41 | 0.34% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 42 | 0.31% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 43 | 0.30% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 44 | 0.30% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23882` |
| 45 | 0.29% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 46 | 0.29% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23809` |
| 47 | 0.28% | `java.util.ArrayList$Itr.next() line: 1058` |
| 48 | 0.27% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 49 | 0.27% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18945` |
| 50 | 0.27% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 51 | 0.27% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 4436` |
| 52 | 0.27% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25517` |
| 53 | 0.25% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 54 | 0.25% | `org.spigotmc.WatchdogThread.run() line: 66` |
| 55 | 0.23% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 56 | 0.23% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 57 | 0.23% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 23639` |
| 58 | 0.22% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25036` |
| 59 | 0.21% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9069` |
| 60 | 0.21% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11252` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.52% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 5.02% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 3 | 4.28% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 4.02% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23568` |
| 5 | 3.49% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23882` |
| 6 | 2.04% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 7 | 1.95% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 8 | 1.90% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26135` |
| 9 | 1.54% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26065` |
| 10 | 1.43% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24998` |
| 11 | 1.43% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24864` |
| 12 | 1.43% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8780` |
| 13 | 1.38% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18842` |
| 14 | 1.36% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25230` |
| 15 | 1.15% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11241` |
| 16 | 1.14% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24934` |
| 17 | 1.10% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26129` |
| 18 | 1.01% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10535` |
| 19 | 1.01% | `dev.planeta9091.centities.CeHooks.slEmit(int, int, Object) line: 25280` |
| 20 | 0.89% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 21 | 0.84% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26215` |
| 22 | 0.83% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 8529` |
| 23 | 0.80% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27362` |
| 24 | 0.75% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 25 | 0.72% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 8543` |
| 26 | 0.69% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 27 | 0.67% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23914` |
| 28 | 0.64% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 29 | 0.60% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 16429` |
| 30 | 0.56% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11341` |

GC pauses: 0, total 0 ms

