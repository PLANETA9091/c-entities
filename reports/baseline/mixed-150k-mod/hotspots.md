# JVM hotspots (JFR ExecutionSample)

Samples: 19832

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.93% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 5.84% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 3 | 5.02% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22382` |
| 4 | 4.89% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.90% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21834` |
| 6 | 3.75% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20516` |
| 7 | 3.72% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21827` |
| 8 | 2.01% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 9 | 1.94% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13617` |
| 10 | 1.73% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 11 | 1.53% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20531` |
| 12 | 1.49% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21865` |
| 13 | 1.41% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12548` |
| 14 | 1.30% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 15 | 1.29% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 16 | 1.23% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 21754` |
| 17 | 1.23% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 18 | 1.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11848` |
| 19 | 1.13% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 20 | 1.10% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 21 | 0.96% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19034` |
| 22 | 0.91% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 23 | 0.88% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 24 | 0.88% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 25 | 0.70% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 26 | 0.69% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 27 | 0.67% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21842` |
| 28 | 0.63% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 29 | 0.58% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 30 | 0.57% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 21000` |
| 31 | 0.55% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 32 | 0.54% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13695` |
| 33 | 0.52% | `java.util.ArrayList$Itr.next() line: 1058` |
| 34 | 0.49% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22381` |
| 35 | 0.48% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4576` |
| 36 | 0.45% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22383` |
| 37 | 0.44% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 38 | 0.42% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11530` |
| 39 | 0.42% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 40 | 0.41% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 41 | 0.41% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7949` |
| 42 | 0.40% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23353` |
| 43 | 0.40% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 44 | 0.40% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 45 | 0.37% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 46 | 0.37% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 47 | 0.37% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22399` |
| 48 | 0.35% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23412` |
| 49 | 0.33% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8463` |
| 50 | 0.32% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 51 | 0.31% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15362` |
| 52 | 0.31% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 53 | 0.30% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4580` |
| 54 | 0.30% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 55 | 0.29% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 56 | 0.28% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 57 | 0.28% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 58 | 0.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 59 | 0.25% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10670` |
| 60 | 0.22% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3928` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.28% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 21721` |
| 2 | 6.81% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23656` |
| 3 | 5.83% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 4 | 5.71% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21865` |
| 5 | 4.89% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 4.67% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18983` |
| 7 | 3.46% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21851` |
| 8 | 3.20% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 9 | 2.63% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 10 | 2.60% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22392` |
| 11 | 2.05% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19035` |
| 12 | 1.93% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22383` |
| 13 | 1.89% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 14 | 1.80% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 15 | 1.67% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 16 | 1.51% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23465` |
| 17 | 1.41% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 18 | 1.39% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 19 | 1.34% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 20 | 1.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 21 | 1.15% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 22 | 1.06% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 23 | 1.00% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18991` |
| 24 | 0.97% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 25 | 0.88% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1453` |
| 26 | 0.82% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11536` |
| 27 | 0.77% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 28 | 0.71% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21834` |
| 29 | 0.61% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10647` |
| 30 | 0.59% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |

GC pauses: 0, total 0 ms

