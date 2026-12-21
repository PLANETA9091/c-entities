# JVM hotspots (JFR ExecutionSample)

Samples: 8401

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.93% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 6.14% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14070` |
| 3 | 4.13% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12301` |
| 4 | 3.15% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 5 | 2.87% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.57% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 7 | 2.57% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22744` |
| 8 | 2.33% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8916` |
| 9 | 1.77% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13001` |
| 10 | 1.48% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 11 | 1.40% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 12 | 1.23% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 13 | 1.11% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 14 | 0.94% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23853` |
| 15 | 0.83% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24854` |
| 16 | 0.74% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 17 | 0.71% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20551` |
| 18 | 0.65% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25699` |
| 19 | 0.64% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 20 | 0.61% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 21 | 0.60% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 22 | 0.56% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 23 | 0.54% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24884` |
| 24 | 0.49% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 25 | 0.45% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 26 | 0.45% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 27 | 0.45% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14148` |
| 28 | 0.45% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 29 | 0.45% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18293` |
| 30 | 0.43% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 31 | 0.39% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24937` |
| 32 | 0.39% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12485` |
| 33 | 0.38% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 34 | 0.36% | `net.minecraft.world.entity.Entity.moonrise$isHardColliding() line: 418` |
| 35 | 0.35% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 36 | 0.33% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 37 | 0.32% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23961` |
| 38 | 0.31% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 39 | 0.30% | `dev.planeta9091.centities.CeHooks.vec3Cached(ItemEntity, int, double, double, double) line: 5002` |
| 40 | 0.30% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 41 | 0.27% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 42 | 0.27% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13916` |
| 43 | 0.26% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 44 | 0.26% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 45 | 0.26% | `java.lang.Double.isFinite(double) line: 1023` |
| 46 | 0.26% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 4270` |
| 47 | 0.26% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14141` |
| 48 | 0.25% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11864` |
| 49 | 0.24% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22737` |
| 50 | 0.24% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 51 | 0.24% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22775` |
| 52 | 0.23% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 53 | 0.23% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22843` |
| 54 | 0.23% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 55 | 0.21% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 56 | 0.21% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13002` |
| 57 | 0.20% | `org.bukkit.craftbukkit.entity.CraftZombie.getHandle() line: 17` |
| 58 | 0.20% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23382` |
| 59 | 0.20% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 60 | 0.19% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getUpdating(int) line: 393` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 8.02% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 6.09% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 3.68% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22591` |
| 4 | 3.61% | `dev.planeta9091.centities.CeHooks.vec3Cached(ItemEntity, int, double, double, double) line: 5014` |
| 5 | 3.31% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 6 | 2.74% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8639` |
| 7 | 2.67% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23852` |
| 8 | 2.63% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 9 | 2.44% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23922` |
| 10 | 2.20% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 11 | 1.87% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22843` |
| 12 | 1.52% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18198` |
| 13 | 1.48% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24863` |
| 14 | 1.25% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12951` |
| 15 | 1.11% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 16 | 0.90% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11989` |
| 17 | 0.85% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23383` |
| 18 | 0.83% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 19 | 0.76% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25128` |
| 20 | 0.74% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 20516` |
| 21 | 0.71% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11200` |
| 22 | 0.70% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10394` |
| 23 | 0.65% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 24 | 0.63% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 24002` |
| 25 | 0.61% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23972` |
| 26 | 0.61% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15815` |
| 27 | 0.60% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 28 | 0.57% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 29 | 0.55% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 30 | 0.52% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 9453` |

GC pauses: 0, total 0 ms

