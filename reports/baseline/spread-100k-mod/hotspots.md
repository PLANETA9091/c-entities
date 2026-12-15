# JVM hotspots (JFR ExecutionSample)

Samples: 9590

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.82% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12528` |
| 2 | 7.32% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 6.14% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20289` |
| 4 | 4.84% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10972` |
| 5 | 3.17% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 6 | 3.04% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 7 | 2.81% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 8 | 2.62% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20468` |
| 9 | 2.13% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.99% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 1.49% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.45% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11661` |
| 13 | 1.20% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7795` |
| 14 | 0.88% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7030` |
| 15 | 0.70% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 16 | 0.68% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 17 | 0.66% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18432` |
| 18 | 0.60% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 19 | 0.59% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 20 | 0.55% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 21 | 0.52% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 22 | 0.51% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 23 | 0.51% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7041` |
| 24 | 0.49% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 25 | 0.48% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 26 | 0.46% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 27 | 0.43% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 28 | 0.41% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 29 | 0.40% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 30 | 0.40% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16366` |
| 31 | 0.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 32 | 0.36% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 33 | 0.36% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20259` |
| 34 | 0.35% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 35 | 0.34% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 36 | 0.32% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20212` |
| 37 | 0.32% | `java.util.ArrayList$Itr.next() line: 1058` |
| 38 | 0.28% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 39 | 0.27% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3613` |
| 40 | 0.25% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10661` |
| 41 | 0.24% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 42 | 0.24% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 43 | 0.23% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 44 | 0.23% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7807` |
| 45 | 0.22% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 46 | 0.22% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16307` |
| 47 | 0.22% | `net.minecraft.world.entity.decoration.ArmorStand.updateInvisibilityStatus() line: 536` |
| 48 | 0.21% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 49 | 0.21% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 50 | 0.21% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11153` |
| 51 | 0.20% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 52 | 0.19% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 53 | 0.19% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 54 | 0.19% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7804` |
| 55 | 0.18% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 56 | 0.18% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 57 | 0.18% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9831` |
| 58 | 0.18% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 59 | 0.17% | `net.minecraft.util.StaticCache2D.get(int, int) line: 49` |
| 60 | 0.17% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 9.93% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 9.28% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 3 | 6.42% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 3.75% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7034` |
| 5 | 3.22% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 6 | 2.72% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17721` |
| 7 | 2.13% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 8 | 2.06% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16212` |
| 9 | 1.69% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7239` |
| 10 | 1.68% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7518` |
| 11 | 1.52% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 12 | 1.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10678` |
| 13 | 1.17% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17718` |
| 14 | 0.84% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9915` |
| 15 | 0.76% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 16 | 0.72% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12558` |
| 17 | 0.69% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 18 | 0.68% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18397` |
| 19 | 0.66% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 20 | 0.59% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 21 | 0.59% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20478` |
| 22 | 0.58% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 23 | 0.56% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10667` |
| 24 | 0.53% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 25 | 0.52% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20355` |
| 26 | 0.50% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 27 | 0.49% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 28 | 0.48% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 8319` |
| 29 | 0.46% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20268` |
| 30 | 0.45% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14196` |

GC pauses: 0, total 0 ms

