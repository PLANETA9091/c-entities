# Baseline run: `items-100k`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63028 -> 63028) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 70.729 / 127.239 / 195.485 / 253.637 |
| MSPT mean, ms | 84.929 |
| TPS estimate (1000/p50) | 14.1 |
| heap used / max, MB | 1679.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.48% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer) line: 39` |
| 2 | 3.69% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1286` |
| 3 | 3.52% | `net.minecraft.world.item.ItemInstance.getMaxStackSize() line: 15` |
| 4 | 3.36% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 5 | 2.91% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 6 | 2.40% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 122` |
| 7 | 2.07% | `net.minecraft.world.entity.Entity.setSharedFlag(int, boolean) line: 3874` |
| 8 | 1.76% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 9 | 1.67% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 160` |
| 10 | 1.47% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 11 | 1.31% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 12 | 1.27% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 13 | 1.27% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 14 | 1.17% | `net.minecraft.core.Vec3i.getY() line: 67` |
| 15 | 1.17% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |

