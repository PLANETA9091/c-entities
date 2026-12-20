# JVM hotspots (JFR ExecutionSample)

Samples: 9651

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.34% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13965` |
| 2 | 4.11% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12196` |
| 3 | 3.62% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.00% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24930` |
| 5 | 2.77% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22563` |
| 6 | 2.76% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 7 | 2.64% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 8 | 2.41% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 9 | 2.19% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 10 | 2.03% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8811` |
| 11 | 1.90% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23111` |
| 12 | 1.79% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 13 | 1.72% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 14 | 1.44% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 0.94% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11878` |
| 16 | 0.79% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12896` |
| 17 | 0.73% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20446` |
| 18 | 0.73% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14036` |
| 19 | 0.66% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 20 | 0.57% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 21 | 0.57% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 22 | 0.57% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 23 | 0.56% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 24 | 0.56% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 25 | 0.55% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14043` |
| 26 | 0.53% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 27 | 0.51% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 28 | 0.47% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22556` |
| 29 | 0.47% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 30 | 0.46% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18247` |
| 31 | 0.40% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 32 | 0.39% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 33 | 0.34% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11011` |
| 34 | 0.33% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 35 | 0.33% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 36 | 0.33% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 37 | 0.32% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 38 | 0.30% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 39 | 0.30% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 40 | 0.30% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21438` |
| 41 | 0.29% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 42 | 0.29% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23128` |
| 43 | 0.27% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 44 | 0.26% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 45 | 0.25% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.idFor(Object, PaletteResize) line: 135` |
| 46 | 0.25% | `java.util.Collection.stream() line: 748` |
| 47 | 0.24% | `org.spigotmc.WatchdogThread.monotonicMillis() line: 36` |
| 48 | 0.24% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 49 | 0.24% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 50 | 0.24% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 51 | 0.23% | `com.mojang.serialization.DataResult$Instance.ap2(App, App, App) line: 434` |
| 52 | 0.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 53 | 0.21% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18188` |
| 54 | 0.21% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 4236` |
| 55 | 0.21% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 56 | 0.21% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4924` |
| 57 | 0.20% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 58 | 0.20% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4928` |
| 59 | 0.20% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 60 | 0.19% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.24% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 6.29% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 3.69% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22436` |
| 4 | 3.35% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 5 | 2.64% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 2.39% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24385` |
| 7 | 2.33% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8534` |
| 8 | 2.23% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18093` |
| 9 | 2.03% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19698` |
| 10 | 1.82% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 11 | 1.75% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 12 | 1.13% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 13 | 1.10% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11895` |
| 14 | 1.04% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23121` |
| 15 | 0.90% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11095` |
| 16 | 0.86% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 17 | 0.78% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 20411` |
| 18 | 0.74% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11884` |
| 19 | 0.71% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10995` |
| 20 | 0.66% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 21 | 0.64% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 22 | 0.61% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 23 | 0.59% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 24 | 0.57% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 25 | 0.56% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 26 | 0.55% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 27 | 0.54% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 28 | 0.52% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 29 | 0.51% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 30 | 0.47% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |

GC pauses: 0, total 0 ms

