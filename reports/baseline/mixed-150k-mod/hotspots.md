# JVM hotspots (JFR ExecutionSample)

Samples: 24054

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 17.74% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.28% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22599` |
| 3 | 5.91% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 4.44% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 5 | 3.92% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23182` |
| 6 | 3.59% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23500` |
| 7 | 2.98% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12916` |
| 8 | 2.63% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13985` |
| 9 | 2.27% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22698` |
| 10 | 1.94% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12216` |
| 11 | 1.84% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 12 | 1.43% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 13 | 1.05% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 1.03% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 15 | 1.00% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 16 | 0.89% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22592` |
| 17 | 0.87% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 18 | 0.67% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22630` |
| 19 | 0.67% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 20 | 0.59% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8831` |
| 21 | 0.49% | `java.util.ArrayList$Itr.next() line: 1058` |
| 22 | 0.48% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 23 | 0.44% | `net.minecraft.world.entity.Entity.moonrise$getChunkStatus() line: 423` |
| 24 | 0.44% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 25 | 0.44% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23517` |
| 26 | 0.43% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4944` |
| 27 | 0.41% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23513` |
| 28 | 0.41% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14056` |
| 29 | 0.39% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 30 | 0.39% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 31 | 0.38% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 32 | 0.37% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 33 | 0.36% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 34 | 0.34% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20466` |
| 35 | 0.34% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21458` |
| 36 | 0.32% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 37 | 0.31% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 38 | 0.31% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 39 | 0.31% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23515` |
| 40 | 0.30% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22500` |
| 41 | 0.30% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 42 | 0.30% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 43 | 0.30% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24374` |
| 44 | 0.30% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 45 | 0.29% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15730` |
| 46 | 0.29% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14063` |
| 47 | 0.27% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23207` |
| 48 | 0.25% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.isEmpty() line: 477` |
| 49 | 0.23% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 50 | 0.22% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5185` |
| 51 | 0.22% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 52 | 0.22% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 53 | 0.21% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4948` |
| 54 | 0.21% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23177` |
| 55 | 0.20% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23512` |
| 56 | 0.20% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 57 | 0.20% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 58 | 0.20% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11031` |
| 59 | 0.20% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23190` |
| 60 | 0.18% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 21266` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 12.76% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22456` |
| 2 | 7.38% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23499` |
| 3 | 5.91% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 5.25% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22698` |
| 5 | 5.17% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24670` |
| 6 | 4.42% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 7 | 4.39% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19718` |
| 8 | 3.64% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 9 | 3.30% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 10 | 2.81% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 11 | 2.56% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12866` |
| 12 | 1.88% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 13 | 1.77% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10309` |
| 14 | 1.19% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19770` |
| 15 | 1.07% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 16 | 1.02% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 17 | 0.95% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23554` |
| 18 | 0.89% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18113` |
| 19 | 0.89% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 20 | 0.87% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23198` |
| 21 | 0.82% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22616` |
| 22 | 0.78% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11904` |
| 23 | 0.76% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23579` |
| 24 | 0.74% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8554` |
| 25 | 0.69% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 26 | 0.66% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 27 | 0.62% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24479` |
| 28 | 0.62% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23183` |
| 29 | 0.60% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 30 | 0.50% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11015` |

GC pauses: 0, total 0 ms

