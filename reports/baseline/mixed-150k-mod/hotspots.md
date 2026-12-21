# JVM hotspots (JFR ExecutionSample)

Samples: 25209

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 19.90% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 9.41% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22744` |
| 3 | 6.09% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 5.34% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.57% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23853` |
| 6 | 3.36% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13001` |
| 7 | 2.44% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 8 | 2.30% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14070` |
| 9 | 1.61% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23349` |
| 10 | 1.52% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 11 | 1.42% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12301` |
| 12 | 1.42% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 13 | 1.42% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 1.17% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 1.14% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 16 | 1.09% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22843` |
| 17 | 0.85% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23961` |
| 18 | 0.70% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 19 | 0.68% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 20 | 0.65% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8916` |
| 21 | 0.61% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 22 | 0.58% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22737` |
| 23 | 0.52% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22775` |
| 24 | 0.45% | `dev.planeta9091.centities.CeHooks.vec3Cached(ItemEntity, int, double, double, double) line: 5002` |
| 25 | 0.44% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 26 | 0.44% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12971` |
| 27 | 0.43% | `java.util.ArrayList$Itr.next() line: 1058` |
| 28 | 0.40% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 29 | 0.38% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20551` |
| 30 | 0.35% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23870` |
| 31 | 0.34% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15815` |
| 32 | 0.33% | `net.minecraft.world.entity.Entity.moonrise$isHardColliding() line: 418` |
| 33 | 0.33% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23846` |
| 34 | 0.32% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 35 | 0.31% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 36 | 0.30% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24937` |
| 37 | 0.29% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 38 | 0.28% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14148` |
| 39 | 0.27% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23382` |
| 40 | 0.27% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 41 | 0.27% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 42 | 0.27% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23866` |
| 43 | 0.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24802` |
| 44 | 0.26% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23924` |
| 45 | 0.25% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14144` |
| 46 | 0.25% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object, int) line: 21568` |
| 47 | 0.25% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24854` |
| 48 | 0.23% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 49 | 0.23% | `dev.planeta9091.centities.CeHooks.tcTryResolve(Object) line: 23781` |
| 50 | 0.21% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15816` |
| 51 | 0.21% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 52 | 0.21% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22739` |
| 53 | 0.20% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23400` |
| 54 | 0.19% | `dev.planeta9091.centities.CeHooks.vec3Cached(ItemEntity, int, double, double, double) line: 5006` |
| 55 | 0.19% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23868` |
| 56 | 0.19% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 57 | 0.18% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 58 | 0.18% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11116` |
| 59 | 0.17% | `ca.spottedleaf.moonrise.common.misc.NearbyPlayers$TrackedChunk.getPlayers(NearbyPlayers$NearbyMapType) line: 181` |
| 60 | 0.17% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 12.36% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22591` |
| 2 | 6.89% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23852` |
| 3 | 6.72% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22843` |
| 4 | 5.67% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23922` |
| 5 | 5.34% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 5.24% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12951` |
| 7 | 4.04% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 3.52% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10394` |
| 9 | 3.23% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 10 | 2.81% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25128` |
| 11 | 2.58% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23972` |
| 12 | 2.02% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 13 | 1.61% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19803` |
| 14 | 1.55% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 15 | 1.47% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15815` |
| 16 | 1.40% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 17 | 1.39% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 18 | 1.23% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23383` |
| 19 | 1.23% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23959` |
| 20 | 0.98% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 24002` |
| 21 | 0.94% | `dev.planeta9091.centities.CeHooks.vec3Cached(ItemEntity, int, double, double, double) line: 5014` |
| 22 | 0.82% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11989` |
| 23 | 0.79% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8639` |
| 24 | 0.72% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18198` |
| 25 | 0.71% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 26 | 0.71% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 27 | 0.63% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |
| 28 | 0.48% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22761` |
| 29 | 0.46% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 30 | 0.43% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |

GC pauses: 0, total 0 ms

