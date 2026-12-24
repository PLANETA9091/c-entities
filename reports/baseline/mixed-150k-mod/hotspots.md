# JVM hotspots (JFR ExecutionSample)

Samples: 27302

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 15.47% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 7.79% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23839` |
| 3 | 5.79% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 5.33% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 5.01% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 3.00% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26135` |
| 7 | 2.11% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14753` |
| 8 | 1.66% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25487` |
| 9 | 1.61% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.59% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 11 | 1.56% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 12 | 1.49% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25300` |
| 13 | 1.41% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 1.20% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 15 | 1.15% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 16 | 0.94% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12540` |
| 17 | 0.93% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 18 | 0.90% | `net.minecraft.world.entity.LivingEntity.getYHeadRot() line: 4107` |
| 19 | 0.90% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 20 | 0.85% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23951` |
| 21 | 0.70% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 22 | 0.68% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26243` |
| 23 | 0.65% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9064` |
| 24 | 0.54% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28025` |
| 25 | 0.52% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 26 | 0.50% | `java.util.ArrayList$Itr.next() line: 1058` |
| 27 | 0.50% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24933` |
| 28 | 0.45% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23844` |
| 29 | 0.45% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23878` |
| 30 | 0.39% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 31 | 0.38% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 16498` |
| 32 | 0.36% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21287` |
| 33 | 0.34% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25074` |
| 34 | 0.34% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27240` |
| 35 | 0.33% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 36 | 0.33% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 37 | 0.31% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 38 | 0.31% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25159` |
| 39 | 0.31% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27136` |
| 40 | 0.30% | `dev.planeta9091.centities.CeHooks.tcTryResolve(Object) line: 26063` |
| 41 | 0.30% | `dev.planeta9091.centities.CeHooks.semKnockTe(Object) line: 13403` |
| 42 | 0.30% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14831` |
| 43 | 0.29% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14827` |
| 44 | 0.28% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 45 | 0.27% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26152` |
| 46 | 0.27% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25287` |
| 47 | 0.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27084` |
| 48 | 0.25% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.isEmpty() line: 477` |
| 49 | 0.24% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 50 | 0.24% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 51 | 0.22% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11264` |
| 52 | 0.22% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26148` |
| 53 | 0.21% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23847` |
| 54 | 0.21% | `dev.planeta9091.centities.CeHooks.slEmit(int, int, Object) line: 25350` |
| 55 | 0.21% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25105` |
| 56 | 0.21% | `sun.misc.Unsafe.getObject(Object, long) line: 221` |
| 57 | 0.20% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24991` |
| 58 | 0.20% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5185` |
| 59 | 0.19% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25005` |
| 60 | 0.19% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 9598` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.48% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23637` |
| 2 | 6.11% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26134` |
| 3 | 5.46% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23951` |
| 4 | 5.44% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26204` |
| 5 | 5.33% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 4.29% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25003` |
| 7 | 4.03% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10542` |
| 8 | 3.12% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 9 | 2.93% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24933` |
| 10 | 2.30% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27431` |
| 11 | 1.78% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25299` |
| 12 | 1.74% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 13 | 1.62% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 14 | 1.53% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 15 | 1.47% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25067` |
| 16 | 1.46% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26198` |
| 17 | 1.40% | `dev.planeta9091.centities.CeHooks.updatePlayerSkipInner(Object, Object) line: 20539` |
| 18 | 1.31% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 16498` |
| 19 | 1.31% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26284` |
| 20 | 1.23% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26241` |
| 21 | 1.15% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26254` |
| 22 | 0.99% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25207` |
| 23 | 0.98% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24992` |
| 24 | 0.86% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 25 | 0.84% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23983` |
| 26 | 0.84% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23864` |
| 27 | 0.77% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8787` |
| 28 | 0.69% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24995` |
| 29 | 0.69% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18911` |
| 30 | 0.58% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |

GC pauses: 0, total 0 ms

