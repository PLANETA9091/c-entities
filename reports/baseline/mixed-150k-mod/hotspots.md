# JVM hotspots (JFR ExecutionSample)

Samples: 26686

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 14.78% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 6.41% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23760` |
| 3 | 5.43% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26056` |
| 4 | 5.00% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 4.82% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.50% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 7 | 1.78% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 8 | 1.76% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25221` |
| 9 | 1.75% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 10 | 1.59% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25408` |
| 11 | 1.59% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14674` |
| 12 | 1.41% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23872` |
| 13 | 1.14% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 1.10% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26164` |
| 15 | 1.09% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 16 | 1.05% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 17 | 0.90% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26069` |
| 18 | 0.87% | `dev.planeta9091.centities.CeHooks.tcTryResolve(Object) line: 25984` |
| 19 | 0.86% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23768` |
| 20 | 0.80% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12533` |
| 21 | 0.79% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23799` |
| 22 | 0.79% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 23 | 0.79% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24854` |
| 24 | 0.77% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25187` |
| 25 | 0.75% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24824` |
| 26 | 0.72% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 27 | 0.68% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 28 | 0.67% | `dev.planeta9091.centities.CeHooks.slEmit(int, int, Object) line: 25271` |
| 29 | 0.63% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 30 | 0.58% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 31 | 0.56% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26073` |
| 32 | 0.55% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27161` |
| 33 | 0.55% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27946` |
| 34 | 0.53% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 16420` |
| 35 | 0.52% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 16419` |
| 36 | 0.52% | `net.minecraft.world.entity.LivingEntity.getYHeadRot() line: 4107` |
| 37 | 0.52% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24995` |
| 38 | 0.43% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object, int) line: 22412` |
| 39 | 0.43% | `sun.misc.Unsafe.putLong(Object, long, long) line: 370` |
| 40 | 0.42% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9057` |
| 41 | 0.41% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25381` |
| 42 | 0.39% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object, int) line: 22187` |
| 43 | 0.37% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 44 | 0.37% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object, int) line: 22174` |
| 45 | 0.36% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14752` |
| 46 | 0.35% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 22768` |
| 47 | 0.34% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26071` |
| 48 | 0.33% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26068` |
| 49 | 0.33% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.isEmpty() line: 477` |
| 50 | 0.32% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25480` |
| 51 | 0.32% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 443` |
| 52 | 0.30% | `java.util.ArrayList$Itr.next() line: 1058` |
| 53 | 0.29% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25080` |
| 54 | 0.28% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25026` |
| 55 | 0.27% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 56 | 0.27% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 57 | 0.25% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26140` |
| 58 | 0.25% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 59 | 0.25% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25507` |
| 60 | 0.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.39% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23558` |
| 2 | 9.56% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23872` |
| 3 | 5.83% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26055` |
| 4 | 4.82% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 4.37% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24924` |
| 6 | 3.60% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24854` |
| 7 | 2.81% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27352` |
| 8 | 2.81% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10535` |
| 9 | 2.54% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 10 | 2.22% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26125` |
| 11 | 2.14% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26175` |
| 12 | 1.85% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26162` |
| 13 | 1.64% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 14 | 1.63% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23904` |
| 15 | 1.51% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24988` |
| 16 | 1.49% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23785` |
| 17 | 1.47% | `dev.planeta9091.centities.CeHooks.updatePlayerSkipInner(Object, Object) line: 20460` |
| 18 | 1.38% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 19 | 1.37% | `dev.planeta9091.centities.CeHooks.slEmit(int, int, Object) line: 25270` |
| 20 | 1.20% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 21 | 1.11% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |
| 22 | 1.07% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 23 | 1.04% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23799` |
| 24 | 1.03% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26205` |
| 25 | 0.87% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26102` |
| 26 | 0.81% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25480` |
| 27 | 0.77% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 16419` |
| 28 | 0.75% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25220` |
| 29 | 0.61% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 30 | 0.58% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18832` |

GC pauses: 0, total 0 ms

