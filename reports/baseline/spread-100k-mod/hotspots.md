# JVM hotspots (JFR ExecutionSample)

Samples: 8195

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.82% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13965` |
| 2 | 6.11% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12196` |
| 3 | 4.08% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.66% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24918` |
| 5 | 3.40% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 6 | 3.01% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 7 | 2.28% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 8 | 2.10% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22551` |
| 9 | 2.06% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8811` |
| 10 | 1.73% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 11 | 1.72% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 12 | 1.60% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 13 | 1.39% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23099` |
| 14 | 1.38% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12896` |
| 15 | 1.00% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20434` |
| 16 | 0.79% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 17 | 0.72% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14036` |
| 18 | 0.70% | `java.lang.invoke.VarHandleReferences$Array.getVolatile(VarHandle, Object, int) line: 604` |
| 19 | 0.70% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 20 | 0.67% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 21 | 0.65% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 22 | 0.61% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 23 | 0.60% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 24 | 0.60% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14043` |
| 25 | 0.55% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 26 | 0.55% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 27 | 0.50% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 28 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 29 | 0.44% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18176` |
| 30 | 0.43% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 31 | 0.40% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 32 | 0.40% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 33 | 0.39% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11878` |
| 34 | 0.39% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 35 | 0.38% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 4236` |
| 36 | 0.37% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 37 | 0.35% | `java.util.ArrayList$Itr.next() line: 1058` |
| 38 | 0.31% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 39 | 0.31% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 40 | 0.31% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 41 | 0.29% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getUpdating(int) line: 393` |
| 42 | 0.29% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 43 | 0.29% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22459` |
| 44 | 0.29% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22544` |
| 45 | 0.28% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 46 | 0.28% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 47 | 0.28% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 48 | 0.27% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 49 | 0.24% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19692` |
| 50 | 0.23% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8820` |
| 51 | 0.23% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11011` |
| 52 | 0.22% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22582` |
| 53 | 0.22% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 54 | 0.22% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23116` |
| 55 | 0.21% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |
| 56 | 0.21% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 57 | 0.21% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 58 | 0.21% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 59 | 0.20% | `net.minecraft.world.level.levelgen.Heightmap.lambda$static$0(BlockState) line: 28` |
| 60 | 0.20% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 8.75% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.11% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 4.04% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 4 | 3.45% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 5 | 2.82% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22424` |
| 6 | 2.48% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8534` |
| 7 | 2.25% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 8 | 2.11% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19686` |
| 9 | 1.77% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18081` |
| 10 | 1.73% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24373` |
| 11 | 1.60% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 12 | 1.49% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 13 | 1.49% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11895` |
| 14 | 1.20% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23109` |
| 15 | 1.01% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 20399` |
| 16 | 0.87% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11095` |
| 17 | 0.84% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 18 | 0.72% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 19 | 0.72% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.NewChunkHolder.getChunkIfPresentUnchecked(ChunkStatus) line: 475` |
| 20 | 0.70% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 21 | 0.70% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11884` |
| 22 | 0.68% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 23 | 0.67% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 24 | 0.65% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 25 | 0.61% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 26 | 0.60% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 27 | 0.60% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 9348` |
| 28 | 0.59% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 29 | 0.56% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 30 | 0.52% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |

GC pauses: 0, total 0 ms

