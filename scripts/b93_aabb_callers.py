#!/usr/bin/env python3
"""b93 caller census: the FULL caller chains of the AABB.intersects leaves
in the b91 ON-leg jfr (the R5-deep rung design input). Prints the depth-3
caller frames above every AABB.intersects sample + the aggregate shares."""
import re, sys, collections

path = sys.argv[1] if len(sys.argv) > 1 else '/tmp/b91samples.txt'
samples = []
cur = None
for line in open(path):
    if line.startswith('jdk.ExecutionSample {'):
        cur = []
        continue
    if cur is not None:
        s = line.strip()
        if s == '}':
            samples.append(cur)
            cur = None
            continue
        m = re.match(r'(.+) line: \d+$', s)
        if m:
            cur.append(m.group(1).strip())
        elif s and not re.match(r'(startTime|sampledThread|stackTrace|weight|eventThread)', s):
            cur.append(s)

def key(f):
    return f.split('(')[0]

# the AABB leaf frames
leaf_a = 'net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double)'
leaf_b = 'net.minecraft.world.phys.AABB.intersects(net.minecraft.world.phys.AABB)'

tot = len(samples)
hit = 0
# the caller chains: the frame ABOVE the leaf (depth1) and depth2/3
d1 = collections.Counter()
d2 = collections.Counter()
d3 = collections.Counter()
for fr in samples:
    # the jfr print lists the frames TOP-DOWN: frame[0] = the leaf
    for i, f in enumerate(fr):
        k = key(f)
        if k.startswith('net.minecraft.world.phys.AABB.intersects'):
            hit += 1
            for depth, ctr in ((1, d1), (2, d2), (3, d3)):
                if len(fr) > i + depth:
                    ctr[key(fr[i + depth])] += 1
            break

print(f'samples={tot} AABB-leaf={hit} ({100.0*hit/tot:.2f}%)')
dd = {'d1': 1, 'd2': 2, 'd3': 3}
for name, ctr in (('d1', d1), ('d2', d2), ('d3', d3)):
    print('--- ' + name + ' (the frame +' + str(dd[name]) + ' above the leaf) ---')
    for f, n in ctr.most_common(18):
        print(f'  {100.0*n/hit:5.1f}%  {n:5d}  {f[:110]}')
