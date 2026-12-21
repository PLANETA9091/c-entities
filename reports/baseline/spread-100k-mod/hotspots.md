# JVM hotspots (JFR ExecutionSample)

Samples: 12353

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 9.44% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 5.03% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14070` |
| 3 | 3.57% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25645` |
| 4 | 3.39% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22744` |
| 5 | 2.77% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12301` |
| 6 | 2.33% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 2.30% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 2.23% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 9 | 2.22% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 10 | 2.19% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8916` |
| 11 | 1.93% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 12 | 1.59% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 13 | 1.31% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13001` |
| 14 | 1.12% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 0.90% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23853` |
| 16 | 0.82% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 17 | 0.81% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14144` |
| 18 | 0.72% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20551` |
| 19 | 0.66% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 20 | 0.61% | `net.minecraft.world.entity.SteppedInterpolationTracker.updateTracking(Vec3) line: 40` |
| 21 | 0.57% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 762` |
| 22 | 0.56% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 23 | 0.53% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13916` |
| 24 | 0.53% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11116` |
| 25 | 0.48% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14148` |
| 26 | 0.46% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 27 | 0.46% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 28 | 0.45% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 29 | 0.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 30 | 0.44% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 31 | 0.44% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 32 | 0.42% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23400` |
| 33 | 0.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 34 | 0.40% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 35 | 0.40% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 36 | 0.36% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23961` |
| 37 | 0.35% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 38 | 0.33% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 39 | 0.32% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 40 | 0.32% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 41 | 0.31% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 42 | 0.30% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22843` |
| 43 | 0.28% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 44 | 0.28% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11983` |
| 45 | 0.28% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18352` |
| 46 | 0.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24824` |
| 47 | 0.27% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 48 | 0.27% | `java.util.ArrayList$Itr.next() line: 1058` |
| 49 | 0.26% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 50 | 0.23% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23852` |
| 51 | 0.23% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22737` |
| 52 | 0.21% | `dev.planeta9091.centities.CeHooks.probeSitMutate(Object, String) line: 20830` |
| 53 | 0.20% | `ca.spottedleaf.concurrentutil.lock.ReentrantAreaLock.unlock(ReentrantAreaLock$Node) line: 266` |
| 54 | 0.20% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18293` |
| 55 | 0.19% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 4270` |
| 56 | 0.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11695` |
| 57 | 0.19% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 58 | 0.19% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23382` |
| 59 | 0.19% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23846` |
| 60 | 0.19% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object, int) line: 21351` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.93% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 4.42% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22591` |
| 3 | 4.27% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 4.19% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 5 | 3.63% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22843` |
| 6 | 2.53% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8639` |
| 7 | 2.36% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18198` |
| 8 | 2.33% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 9 | 2.26% | `dev.planeta9091.centities.CeHooks.vec3Cached(ItemEntity, int, double, double, double) line: 5014` |
| 10 | 2.10% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23922` |
| 11 | 2.01% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10394` |
| 12 | 1.85% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12951` |
| 13 | 1.81% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23852` |
| 14 | 1.65% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 15 | 1.59% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 16 | 1.16% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25098` |
| 17 | 0.98% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23972` |
| 18 | 0.83% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 19 | 0.79% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11100` |
| 20 | 0.77% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 20516` |
| 21 | 0.74% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23383` |
| 22 | 0.72% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22775` |
| 23 | 0.71% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11200` |
| 24 | 0.67% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 25 | 0.62% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 26 | 0.57% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 30` |
| 27 | 0.54% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11989` |
| 28 | 0.53% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 29 | 0.52% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 30 | 0.51% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |

GC pauses: 0, total 0 ms

