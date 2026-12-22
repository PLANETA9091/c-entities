#!/usr/bin/env python3
"""b117 DEEP CALLERS CENSUS: the intersects-family (the queue-163 rank-1).

For every Server-thread stack whose LEAF (or any frame) hits the
AABB.intersects family (AABB.intersects(AABB) / intersects(DDDD) /
getBoundingBox / probeBox), bucket by the tick_phase_census markers and
itemize the full caller chain (leaf-side, depth-bounded, class+method
only — the line numbers stripped).

Usage: b117_intersects_callers.py <samples.txt> [depth]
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
]

LEAF_PAT = re.compile(r"AABB\.intersects|\.getBoundingBox\(|CeHooks\.probeBox")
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
chain_by_bucket = collections.defaultdict(collections.Counter)
leaf_by_bucket = collections.defaultdict(collections.Counter)
top_caller = collections.Counter()

for fr in stacks:
    leaf_i = None
    for i, f in enumerate(fr):
        if LEAF_PAT.search(f):
            leaf_i = i
            break
    if leaf_i is None:
        continue
    hit += 1
    bucket = "other"
    bidx = 10**9
    for i, f in enumerate(fr):
        for name, pat in BUCKETS:
            if pat.search(f):
                bucket, bidx = name, i
                break
        if bucket != "other":
            break
    leaf_by_bucket[bucket][fr[leaf_i].split('(')[0]] += 1
    # the chain: leaf .. min(leaf+DEPTH, top)
    chain = fr[leaf_i:min(leaf_i + DEPTH, len(fr))]
    sig = " <- ".join(c.split('(')[0].split('$')[0][:60] for c in chain)
    chain_by_bucket[bucket][sig] += 1
    # the immediate caller above the leaf
    if leaf_i + 1 < len(fr):
        top_caller[fr[leaf_i + 1].split('(')[0]] += 1

print(f"total Server-thread samples {total}, intersects-family hits {hit}"
      f" ({100.0*hit/max(total,1):.2f}% of window)")
print()
print("=== buckets ===")
for b, c in sorted(leaf_by_bucket.items(), key=lambda kv: -sum(kv[1].values())):
    s = sum(c.values())
    print(f"{b:22s} {s:5d}  ({100.0*s/max(total,1):.2f}% window)")
    for leaf, n in c.most_common(6):
        print(f"    {n:5d}  {leaf}")
print()
print("=== top immediate callers above the leaf ===")
for k, n in top_caller.most_common(15):
    print(f"  {n:5d}  {k}")
print()
print("=== chains per bucket (top 8 each) ===")
for b, cc in sorted(chain_by_bucket.items(), key=lambda kv: -sum(kv[1].values())):
    print(f"--- {b} ---")
    for sig, n in cc.most_common(8):
        print(f"  {n:5d}  {sig}")
    print()
