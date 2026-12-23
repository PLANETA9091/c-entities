#!/usr/bin/env python3
"""b121 UNSAFE CALLERS CENSUS (the doc-70 b110 prerequisite, fresh window).

For every Server-thread stack whose LEAF hits the sun.misc.Unsafe family
(getDouble/getObject/getBoolean/getInt/getLong/putObject/putInt/putLong/
putDouble/getFloat/putFloat/getShort/putShort/getByte/putByte/arrayCopy),
bucket by the tick-phase markers (the b117 set) and itemize the caller
chains (leaf-side, depth-bounded, class+method only).

Usage: b121_unsafe_callers.py <samples.txt> [depth]
"""
import re, sys, collections

BUCKETS = [
    ("drain-newTracker", re.compile(r"CeHooks\.newTrackerTick\$")),
    ("itemFlush", re.compile(r"CeHooks\.itemTickFlush")),
    ("walk-drainApply", re.compile(r"CeHooks\.rvDrainApply")),
    ("sendChanges", re.compile(r"ServerEntity\.sendChanges")),
    ("trackerDispatch", re.compile(r"CeHooks\.trackerDispatch")),
    ("despawn-quiet", re.compile(r"CeHooks\.(nm|quiet|despawn)")),
    ("activation", re.compile(r"ActivationRange")),
    ("spawn", re.compile(r"CeHooks\.spServeEntity|NaturalSpawner")),
    ("save-nbt", re.compile(r"(CompoundTag|SerializableChunkData|NbtIo|DataFixer|ChunkSerializer|bzip2|ChunkIO)")),
    ("vanilla-entity-tick", re.compile(r"(tickNonPassenger|guardEntityTick|ServerLevel\.tick|messenger)")),
    ("chunkmap-tick", re.compile(r"ChunkMap\.(tick|newTrackerTick)")),
    ("walk-rv", re.compile(r"CeHooks\.(rv|ttl|canSee|tsk)")),
    ("ticklist", re.compile(r"CeHooks\.tickListForEach")),
    ("probeBox", re.compile(r"CeHooks\.probeBox")),
    ("batch-upsert", re.compile(r"CeHooks\.batchUpsert|CeHooks\.flushUpTo|CeHooks\.flush\b")),
]

LEAF_PAT = re.compile(r"sun\.misc\.Unsafe\.(get|put)(Double|Object|Boolean|Int|Long|Float|Short|Byte|Reference)")
DEPTH = int(sys.argv[2]) if len(sys.argv) > 2 else 12

txt = open(sys.argv[1]).read().splitlines()

stacks = []
cur_thread, frames = None, None
for line in txt:
    if line.startswith('jdk.ExecutionSample {'):
        cur_thread, frames = None, []
        continue
    if frames is None:
        continue
    m = re.search(r'sampledThread = "(.+?)"', line)
    if m and cur_thread is None:
        cur_thread = m.group(1)
        continue
    s = line.strip().rstrip(';')
    if re.match(r'^[\w$.]+\.[\w$<>]+\(', s):
        s = re.sub(r' line: \d+', '', s)
        frames.append(s)
        continue
    if line.strip() == '}':
        if cur_thread == 'Server thread' and frames:
            stacks.append(frames)
        cur_thread, frames = None, None

total = len(stacks)
hit = 0
leaf_by_bucket = collections.defaultdict(collections.Counter)
chain_by_bucket = collections.defaultdict(collections.Counter)
leaf_total = collections.Counter()

for fr in stacks:
    leaf_i = None
    for i, f in enumerate(fr):
        if LEAF_PAT.search(f):
            leaf_i = i
            break
    if leaf_i is None:
        continue
    hit += 1
    leaf = fr[leaf_i]
    leafname = re.sub(r'^sun\.misc\.Unsafe\.', 'U.', leaf.split('(')[0])
    leaf_total[leafname] += 1
    bucket = "other"
    bidx = 10**9
    for i, f in enumerate(fr):
        for name, pat in BUCKETS:
            if pat.search(f):
                bucket, bidx = name, i
                break
        if bucket != "other":
            break
    leaf_by_bucket[bucket][leafname] += 1
    chain = " <- ".join(
        fr[j].split('(')[0].split('.')[-2] if '.' in fr[j].split('(')[0] else fr[j].split('(')[0]
        for j in range(leaf_i + 1, min(leaf_i + 1 + DEPTH, len(fr))))
    chain_by_bucket[(bucket, leafname)][chain] += 1

print(f"total Server-thread samples {total}, unsafe-leaf hits {hit} "
      f"({100.0*hit/total:.2f}% of window)")
print("\n=== leaf ops (all buckets) ===")
for name, n in leaf_total.most_common(14):
    print(f"  {n:6d} {100.0*n/total:5.2f}%  {name}")
print("\n=== buckets ===")
bsum = collections.Counter({b: sum(c.values()) for b, c in leaf_by_bucket.items()})
for b, n in bsum.most_common():
    print(f"  {b:22s} {n:6d} ({100.0*n/total:5.2f}% window)")
print("\n=== chains per bucket (top 5 each, top leaf each) ===")
seen = set()
for (b, leaf), cnt in sorted(chain_by_bucket.items(), key=lambda kv: -sum(kv[1].values())):
    if b in seen:
        continue
    seen.add(b)
    print(f"\n--- {b} ({bsum[b]} samples) leaf {leaf} ---")
    for ch, n in chain_by_bucket[(b, leaf)].most_common(5):
        print(f"    {n:5d}  {ch[:240]}")
# second-tier buckets too
for (b, leaf), cnt in sorted(chain_by_bucket.items(), key=lambda kv: -sum(kv[1].values())):
    if sum(chain_by_bucket[(b, leaf)].values()) < bsum[b] * 0.5 or b in ("other",):
        pass
