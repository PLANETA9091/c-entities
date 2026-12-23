# JVM hotspots (JFR ExecutionSample)

Samples: 12782

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 18.05% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 7.89% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23760` |
| 3 | 7.38% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 6.13% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 4.03% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 3.21% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26056` |
| 7 | 2.63% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14674` |
| 8 | 2.16% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25408` |
| 9 | 1.81% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 10 | 1.60% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12533` |
| 11 | 1.57% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23872` |
| 12 | 1.47% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 1.41% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 14 | 1.21% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 15 | 1.20% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 16 | 1.18% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 17 | 0.97% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 18 | 0.84% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9057` |
| 19 | 0.63% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25080` |
| 20 | 0.63% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 21 | 0.59% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 16419` |
| 22 | 0.56% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23799` |
| 23 | 0.54% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 24 | 0.52% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24854` |
| 25 | 0.50% | `dev.planeta9091.centities.CeHooks.semKnockTe(Object) line: 13334` |
| 26 | 0.38% | `java.util.ArrayList$Itr.next() line: 1058` |
| 27 | 0.35% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26073` |
| 28 | 0.34% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24926` |
| 29 | 0.33% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.isEmpty() line: 477` |
| 30 | 0.32% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26071` |
| 31 | 0.32% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11257` |
| 32 | 0.31% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23765` |
| 33 | 0.31% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24824` |
| 34 | 0.30% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 35 | 0.28% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 36 | 0.28% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24955` |
| 37 | 0.27% | `dev.planeta9091.centities.CeHooks.slEmit(int, int, Object) line: 25271` |
| 38 | 0.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 39 | 0.24% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26049` |
| 40 | 0.23% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23768` |
| 41 | 0.23% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 9591` |
| 42 | 0.23% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25187` |
| 43 | 0.22% | `ca.spottedleaf.moonrise.common.misc.NearbyPlayers$TrackedChunk.getPlayers(NearbyPlayers$NearbyMapType) line: 181` |
| 44 | 0.22% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26069` |
| 45 | 0.21% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23776` |
| 46 | 0.21% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object, int) line: 22174` |
| 47 | 0.20% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 48 | 0.20% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27161` |
| 49 | 0.20% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11264` |
| 50 | 0.20% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26127` |
| 51 | 0.20% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 16420` |
| 52 | 0.18% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 53 | 0.18% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25381` |
| 54 | 0.16% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26164` |
| 55 | 0.16% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25480` |
| 56 | 0.16% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 23629` |
| 57 | 0.15% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12769` |
| 58 | 0.15% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23797` |
| 59 | 0.15% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.contains(long) line: 477` |
| 60 | 0.15% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.30% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23558` |
| 2 | 7.55% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26055` |
| 3 | 7.03% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26125` |
| 4 | 6.13% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 5.35% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23872` |
| 6 | 4.03% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24924` |
| 7 | 4.02% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10535` |
| 8 | 2.93% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27352` |
| 9 | 2.79% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 10 | 2.39% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 11 | 2.13% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24854` |
| 12 | 1.79% | `dev.planeta9091.centities.CeHooks.updatePlayerSkipInner(Object, Object) line: 20460` |
| 13 | 1.59% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26119` |
| 14 | 1.56% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23785` |
| 15 | 1.53% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26205` |
| 16 | 1.46% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 17 | 1.45% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26162` |
| 18 | 1.27% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26175` |
| 19 | 1.19% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24916` |
| 20 | 1.18% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 21 | 1.13% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 22 | 1.00% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8780` |
| 23 | 0.95% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23904` |
| 24 | 0.87% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |
| 25 | 0.73% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11241` |
| 26 | 0.66% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 27 | 0.65% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 28 | 0.56% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23799` |
| 29 | 0.54% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25480` |
| 30 | 0.53% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |

GC pauses: 0, total 0 ms

