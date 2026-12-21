# JVM hotspots (JFR ExecutionSample)

Samples: 13260

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 16.29% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 6.40% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23853` |
| 3 | 6.14% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22744` |
| 4 | 4.16% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.65% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22843` |
| 6 | 2.52% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13001` |
| 7 | 2.35% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 8 | 2.21% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 9 | 2.13% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12971` |
| 10 | 1.86% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14070` |
| 11 | 1.65% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23349` |
| 12 | 1.50% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23866` |
| 13 | 1.46% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 14 | 1.29% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 15 | 1.24% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23870` |
| 16 | 1.14% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22775` |
| 17 | 1.09% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23382` |
| 18 | 1.08% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12301` |
| 19 | 0.97% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22737` |
| 20 | 0.94% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15815` |
| 21 | 0.94% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object, int) line: 21568` |
| 22 | 0.93% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 23 | 0.93% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 24 | 0.90% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23868` |
| 25 | 0.86% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23865` |
| 26 | 0.81% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 27 | 0.79% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 21870` |
| 28 | 0.75% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 29 | 0.69% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22752` |
| 30 | 0.66% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object, int) line: 21351` |
| 31 | 0.60% | `net.minecraft.world.entity.Entity.moonrise$isHardColliding() line: 418` |
| 32 | 0.59% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8916` |
| 33 | 0.59% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object, int) line: 21364` |
| 34 | 0.55% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 35 | 0.53% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15816` |
| 36 | 0.51% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23872` |
| 37 | 0.48% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 38 | 0.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 39 | 0.41% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 40 | 0.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24937` |
| 41 | 0.35% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.contains(long) line: 481` |
| 42 | 0.34% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 43 | 0.33% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.isEmpty() line: 477` |
| 44 | 0.33% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11123` |
| 45 | 0.32% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23383` |
| 46 | 0.30% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 443` |
| 47 | 0.29% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 48 | 0.29% | `java.util.ArrayList$Itr.next() line: 1058` |
| 49 | 0.28% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23322` |
| 50 | 0.27% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22773` |
| 51 | 0.26% | `ca.spottedleaf.moonrise.common.misc.NearbyPlayers$TrackedChunk.getPlayers(NearbyPlayers$NearbyMapType) line: 181` |
| 52 | 0.26% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11111` |
| 53 | 0.23% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 54 | 0.23% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13002` |
| 55 | 0.22% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12990` |
| 56 | 0.18% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11989` |
| 57 | 0.18% | `net.minecraft.world.level.ChunkPos.x() line: 20` |
| 58 | 0.17% | `net.minecraft.world.entity.Entity.getBukkitEntity() line: 209` |
| 59 | 0.17% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 60 | 0.16% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 24009` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.24% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22591` |
| 2 | 12.32% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22843` |
| 3 | 6.45% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23852` |
| 4 | 5.21% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 5 | 4.16% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 3.70% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25128` |
| 7 | 2.66% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12951` |
| 8 | 2.56% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23972` |
| 9 | 2.20% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 10 | 2.12% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22761` |
| 11 | 2.04% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23922` |
| 12 | 2.01% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 13 | 1.71% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10394` |
| 14 | 1.68% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22775` |
| 15 | 1.66% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |
| 16 | 1.64% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23959` |
| 17 | 1.40% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19803` |
| 18 | 1.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 19 | 0.94% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22767` |
| 20 | 0.93% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 21 | 0.84% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22744` |
| 22 | 0.81% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 23 | 0.81% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15815` |
| 24 | 0.80% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11100` |
| 25 | 0.76% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8639` |
| 26 | 0.76% | `dev.planeta9091.centities.CeHooks.vec3Cached(ItemEntity, int, double, double, double) line: 5014` |
| 27 | 0.75% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13001` |
| 28 | 0.63% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12950` |
| 29 | 0.63% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 24002` |
| 30 | 0.62% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |

GC pauses: 0, total 0 ms

