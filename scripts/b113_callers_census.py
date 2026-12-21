#!/usr/bin/env python3
"""THE CALLERS CENSUS (the census-gate BEFORE the Unsafe-object serve form).

For every Server-thread stack: bucket it by the tick_phase_census markers,
then for the designated bucket leaves (sun.misc.Unsafe.getObject / putInt /
getBoolean) record:
  - the leaf count per bucket
  - the IMMEDIATE caller frame above the leaf (the code line)
  - the leaf->bucket chain (the intermediate CeHooks/vanilla frames),
    depth-bounded, as an attribution table.
Usage: callers_census.py <samples.txt>
"""
import re, sys, collections

BUCKETS = [
    ("drain-newTracker", re.compile(r"CeHooks\.newTrackerTick\$")),
    ("itemFlush", re.compile(r"CeHooks\.itemTickFlush")),
    ("walk-drainApply", re.compile(r"CeHooks\.rvDrainApply")),
    ("trackerDispatch", re.compile(r"CeHooks\.trackerDispatch")),
    ("sendChanges", re.compile(r"ServerEntity\.sendChanges")),
]
LEAVES = ("sun.misc.Unsafe.getObject", "sun.misc.Unsafe.putInt",
          "sun.misc.Unsafe.getBoolean", "sun.misc.Unsafe.putObject")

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
    if re.match(r'^[\w$.]+\.[\w$<>]+\(.*$', s) and 'line:' in s or \
       re.match(r'^[\w$.]+\.[\w$<>]+\(', s):
        s = re.sub(r' line: \d+', '', s)
        frames.append(s)
        continue
    if line.strip() == '}':
        if cur_thread == 'Server thread' and frames:
            stacks.append(frames)
        cur_thread, frames = None, None

def bucket_of(fr):
    # the tick_phase_census order: the FIRST phase-marker frame from the
    # leaf side names the bucket (not the list order)
    for i, f in enumerate(fr):
        for name, pat in BUCKETS:
            if pat.search(f):
                return name, i
    return None, -1

leaf_by_bucket = collections.defaultdict(collections.Counter)
caller_by_bucket_leaf = collections.defaultdict(collections.Counter)
chain_by_bucket_leaf = collections.defaultdict(collections.Counter)

for fr in stacks:
    bname, bidx = bucket_of(fr)
    if bname is None:
        continue
    # leaf-side scan: from the TOP (index 0) down to the bucket frame
    for i in range(min(bidx, len(fr) - 1)):
        f = fr[i]
        if any(f.startswith(lv) for lv in LEAVES):
            leaf = f.split('(')[0]
            leaf_by_bucket[bname][leaf] += 1
            if i + 1 < len(fr):
                caller_by_bucket_leaf[bname][leaf + ' <- ' + fr[i + 1]] += 1
            # the chain: leaf .. bucket frame (bounded 6 hops)
            hop = fr[i + 1: min(bidx + 1, i + 8)]
            chain = ' -> '.join(h[:72] for h in hop)
            chain_by_bucket_leaf[bname][leaf + ' || ' + chain] += 1
            break  # topmost (leaf-side) unsafe frame only

for bname, _ in BUCKETS:
    lc = leaf_by_bucket.get(bname)
    if not lc:
        continue
    tot = sum(lc.values())
    print(f'== {bname}: unsafe-leaves {tot}')
    for leaf, n in lc.most_common():
        print(f'   leaf {leaf}: {n}')
        print('   -- immediate callers:')
        for k, v in caller_by_bucket_leaf[bname].most_common(6):
            if k.startswith(leaf + ' <- '):
                print(f'      {v:5d}  {k}')
        print('   -- chains (leaf->bucket):')
        for k, v in chain_by_bucket_leaf[bname].most_common(6):
            if k.startswith(leaf + ' || '):
                print(f'      {v:5d}  {k}')
    print()
