# Baseline run: `mixed-150k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111802 -> 111241) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 68.434 / 129.432 / 260.226 / 351.369 |
| MSPT mean, ms | 84.922 |
| TPS estimate (1000/p50) | 14.6 |
| heap used / max, MB | 1918.3 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.35% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 7.35% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 6.92% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18755` |
| 4 | 5.78% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 5 | 3.14% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 1.94% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16969` |
| 7 | 1.69% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.43% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.42% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 10 | 1.29% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 11 | 1.19% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18789` |
| 12 | 1.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12198` |
| 13 | 1.01% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6696` |
| 14 | 0.92% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3887` |
| 15 | 0.91% | `net.minecraft.world.entity.Entity.getType() line: 633` |

