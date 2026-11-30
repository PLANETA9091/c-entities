#!/usr/bin/env python3
"""Caller chains (top N frames above) for named leaves in a rec.jfr.
Usage: jfr_above.py <jfr> <leaf-substr>[,<leaf-substr>...] [depth]
Prints per-leaf: the distinct depth-frames-above chains with counts."""
import re, subprocess, sys, collections

JFR = sys.argv[1]
TARGETS = sys.argv[2].split(',')
DEPTH = int(sys.argv[3]) if len(sys.argv) > 3 else 6

proc = subprocess.run(['/home/z/my-project/jdk-25/bin/jfr', 'print',
                       '--events', 'jdk.ExecutionSample', JFR],
                      capture_output=True, text=True)
txt = proc.stdout
pat = re.compile(r'^\s+(.+?)\s+line: (-?\d+)')

above = {t: collections.Counter() for t in TARGETS}
hits = {t: 0 for t in TARGETS}
n = 0
for block in txt.split('jdk.ExecutionSample {')[1:]:
    frames = []
    for line in block.splitlines():
        if line.strip().startswith('}') and frames:
            break
        m = pat.match(line)
        if m:
            frames.append(re.sub(r'\(.*\)', '', m.group(1).strip()))
    if not frames:
        continue
    n += 1
    for t in TARGETS:
        idxs = [i for i, f in enumerate(frames) if t in f]
        if idxs:
            hits[t] += 1
            i0 = idxs[0]
            chain = tuple(frames[i0 + 1:i0 + 1 + DEPTH])
            above[t][chain] += 1

print(f'samples={n}')
for t in TARGETS:
    print(f'\n=== {t}: {hits[t]} samples ===')
    for chain, c in above[t].most_common(14):
        print(f'{c:4d}  {" <- ".join(chain[:DEPTH])}')
