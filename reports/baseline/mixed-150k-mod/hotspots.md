# JVM hotspots (JFR ExecutionSample)

Samples: 26011

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 20.66% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.60% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22744` |
| 3 | 5.83% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 5.57% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.37% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23853` |
| 6 | 3.30% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13001` |
| 7 | 2.28% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14070` |
| 8 | 2.05% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23349` |
| 9 | 1.62% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.49% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 11 | 1.46% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 12 | 1.45% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 13 | 1.42% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12301` |
| 14 | 1.34% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 1.30% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22843` |
| 16 | 0.93% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 17 | 0.83% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23961` |
| 18 | 0.83% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22737` |
| 19 | 0.76% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22775` |
| 20 | 0.75% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 21 | 0.65% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 22 | 0.64% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 23 | 0.56% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8916` |
| 24 | 0.56% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 25 | 0.53% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 26 | 0.49% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15815` |
| 27 | 0.45% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23382` |
| 28 | 0.43% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 29 | 0.41% | `java.util.ArrayList$Itr.next() line: 1058` |
| 30 | 0.40% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25645` |
| 31 | 0.40% | `dev.planeta9091.centities.CeHooks.vec3Cached(ItemEntity, int, double, double, double) line: 5002` |
| 32 | 0.36% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14141` |
| 33 | 0.35% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20551` |
| 34 | 0.34% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 21867` |
| 35 | 0.32% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 36 | 0.30% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 37 | 0.30% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14148` |
| 38 | 0.30% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12971` |
| 39 | 0.29% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24907` |
| 40 | 0.28% | `net.minecraft.world.entity.Entity.moonrise$isHardColliding() line: 418` |
| 41 | 0.25% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23866` |
| 42 | 0.25% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 43 | 0.25% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24802` |
| 44 | 0.25% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23400` |
| 45 | 0.24% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 46 | 0.24% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 47 | 0.23% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23846` |
| 48 | 0.22% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 49 | 0.22% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23870` |
| 50 | 0.22% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11116` |
| 51 | 0.20% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23868` |
| 52 | 0.20% | `dev.planeta9091.centities.CeHooks.vec3Cached(ItemEntity, int, double, double, double) line: 5006` |
| 53 | 0.19% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23383` |
| 54 | 0.19% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 55 | 0.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 56 | 0.18% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15816` |
| 57 | 0.17% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22640` |
| 58 | 0.16% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.isEmpty() line: 477` |
| 59 | 0.16% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22739` |
| 60 | 0.16% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 12.16% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22591` |
| 2 | 6.87% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23852` |
| 3 | 5.87% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22843` |
| 4 | 5.65% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12951` |
| 5 | 5.57% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 5.50% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23922` |
| 7 | 3.79% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 3.51% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10394` |
| 9 | 3.49% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25098` |
| 10 | 3.14% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 11 | 2.22% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 12 | 1.73% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19803` |
| 13 | 1.66% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 14 | 1.57% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23972` |
| 15 | 1.55% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15815` |
| 16 | 1.45% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 17 | 1.30% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23383` |
| 18 | 1.23% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 19 | 1.18% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 24002` |
| 20 | 1.01% | `dev.planeta9091.centities.CeHooks.vec3Cached(ItemEntity, int, double, double, double) line: 5014` |
| 21 | 0.97% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23959` |
| 22 | 0.83% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11989` |
| 23 | 0.78% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18198` |
| 24 | 0.75% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 25 | 0.72% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |
| 26 | 0.71% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8639` |
| 27 | 0.63% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 28 | 0.60% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 29 | 0.56% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23916` |
| 30 | 0.53% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |

GC pauses: 0, total 0 ms

