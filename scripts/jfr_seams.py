#!/usr/bin/env python3
"""Full-stack aggregation for named leaves in a rec.jfr ExecutionSample dump.
For each sample whose stack contains any TARGET frame, collect the stack
(top K frames, class+method only) and count it. Prints the distinct caller
chains with sample counts — the seam map for a replacement cut.
Usage: jfr_seams.py <jfr> <topK>"""
import re, subprocess, sys, collections

JFR = sys.argv[1]
TOPK = int(sys.argv[2]) if len(sys.argv) > 2 else 12
TARGETS = sys.argv[3].split(',') if len(sys.argv) > 3 else [
    'AABB.intersects', 'playerTouch', 'BasicEntityList.indexOf',
    'EntityCollectionBySection.getEntities',
]

proc = subprocess.run(['/home/z/my-project/jdk-25/bin/jfr', 'print',
                       '--events', 'jdk.ExecutionSample', JFR],
                      capture_output=True, text=True)
txt = proc.stdout

pat = re.compile(r'^\s+(.+?)\s+line: (-?\d+)')
chains = collections.Counter()
hits = collections.Counter()
n = 0
for block in txt.split('jdk.ExecutionSample {')[1:]:
    frames = []
    for line in block.splitlines():
        if line.strip().startswith('}') and frames:
            break
        m = pat.match(line)
        if m:
            frames.append(m.group(1).strip())
    if not frames:
        continue
    n += 1
    joined = '\n'.join(frames)
    for t in TARGETS:
        if t in joined:
            hits[t] += 1
            chain = ' <- '.join(
                re.sub(r'\(.*\)', '', f) for f in frames[:TOPK])
            chains[(t, chain)] += 1
            break

print(f'samples={n}')
for t in TARGETS:
    print(f'\n=== {t}: {hits[t]} samples ===')
for (t, chain), c in chains.most_common(40):
    print(f'{c:5d}  [{t}]')
    for f in chain.split(' <- '):
        print(f'        {f}')
    print()
