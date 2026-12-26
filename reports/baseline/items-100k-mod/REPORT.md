# Baseline run: `items-100k-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63073 -> 63073) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 19.894 / 30.832 / 104.402 / 197.055 |
| MSPT mean, ms | 25.129 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1532.4 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 12.28% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14947` |
| 2 | 4.06% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12733` |
| 3 | 3.20% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9253` |
| 4 | 2.00% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 1.73% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11453` |
| 6 | 1.71% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 7 | 1.65% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12969` |
| 8 | 1.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 9 | 1.44% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 10 | 1.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 11 | 0.80% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 12 | 0.72% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11448` |
| 13 | 0.67% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28385` |
| 14 | 0.64% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11460` |
| 15 | 0.61% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |

