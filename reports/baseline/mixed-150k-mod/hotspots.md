# JVM hotspots (JFR ExecutionSample)

Samples: 26879

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 15.33% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.61% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23770` |
| 3 | 6.09% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 5.73% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 5.30% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.75% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26066` |
| 7 | 2.41% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14684` |
| 8 | 2.38% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 9 | 1.94% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25418` |
| 10 | 1.83% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25231` |
| 11 | 1.54% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 12 | 1.43% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 13 | 1.31% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 14 | 1.26% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 1.10% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 16 | 0.96% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 17 | 0.92% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12533` |
| 18 | 0.91% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 19 | 0.86% | `net.minecraft.world.entity.LivingEntity.getYHeadRot() line: 4107` |
| 20 | 0.77% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 21 | 0.73% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23882` |
| 22 | 0.67% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27956` |
| 23 | 0.57% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23775` |
| 24 | 0.57% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9057` |
| 25 | 0.53% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26174` |
| 26 | 0.50% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14755` |
| 27 | 0.48% | `java.util.ArrayList$Itr.next() line: 1058` |
| 28 | 0.47% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23809` |
| 29 | 0.46% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 30 | 0.45% | `dev.planeta9091.centities.CeHooks.semKnockTe(Object) line: 13334` |
| 31 | 0.44% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24864` |
| 32 | 0.39% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 33 | 0.39% | `dev.planeta9091.centities.CeHooks.slEmit(int, int, Object) line: 25281` |
| 34 | 0.39% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21218` |
| 35 | 0.38% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11257` |
| 36 | 0.38% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 37 | 0.35% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27171` |
| 38 | 0.34% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 39 | 0.31% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25005` |
| 40 | 0.30% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 16429` |
| 41 | 0.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27067` |
| 42 | 0.26% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 43 | 0.26% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26059` |
| 44 | 0.25% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 45 | 0.25% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 46 | 0.25% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26081` |
| 47 | 0.24% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25090` |
| 48 | 0.23% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26083` |
| 49 | 0.23% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 443` |
| 50 | 0.23% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24936` |
| 51 | 0.22% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 52 | 0.22% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 53 | 0.22% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24909` |
| 54 | 0.20% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24853` |
| 55 | 0.20% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.isEmpty() line: 477` |
| 56 | 0.19% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25218` |
| 57 | 0.19% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25036` |
| 58 | 0.19% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 23639` |
| 59 | 0.19% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object, int) line: 22422` |
| 60 | 0.19% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26079` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.04% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23568` |
| 2 | 6.33% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26065` |
| 3 | 5.73% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 5.69% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26135` |
| 5 | 4.91% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23882` |
| 6 | 4.60% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10535` |
| 7 | 4.55% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24934` |
| 8 | 3.33% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 9 | 2.63% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26185` |
| 10 | 2.59% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24864` |
| 11 | 2.58% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27362` |
| 12 | 1.64% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24998` |
| 13 | 1.62% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 14 | 1.60% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 15 | 1.54% | `dev.planeta9091.centities.CeHooks.updatePlayerSkipInner(Object, Object) line: 20470` |
| 16 | 1.45% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25230` |
| 17 | 1.39% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 18 | 1.19% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26172` |
| 19 | 1.07% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26215` |
| 20 | 0.99% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 16429` |
| 21 | 0.90% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 22 | 0.90% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25138` |
| 23 | 0.81% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23914` |
| 24 | 0.78% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24923` |
| 25 | 0.76% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24926` |
| 26 | 0.74% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18842` |
| 27 | 0.70% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25490` |
| 28 | 0.70% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23795` |
| 29 | 0.70% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8780` |
| 30 | 0.63% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11241` |

GC pauses: 0, total 0 ms

