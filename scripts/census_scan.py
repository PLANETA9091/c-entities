#!/usr/bin/env python3
"""Constant-pool census across the whole paper jar: find every class that
REFERENCES the target method/field names (writers, drivers, readers).
Raw UTF8 scan of the class bytes = the javac constant pool carries the
exact names; a hit means a real reference (or a debug string, filtered by
the javap follow-up)."""
import sys
import zipfile

JAR = sys.argv[1] if len(sys.argv) > 1 else (
    '/home/z/my-project/work/paper-merged/paper-26.3.jar')
TARGETS = sys.argv[2:] or [
    'handleFullStatusChange',
    'chunkStatusChange',
    'isPositionEntityTicking',
    'updateCurrentState',
    'currentFullChunkStatus',
]

with zipfile.ZipFile(JAR) as z:
    names = [n for n in z.namelist() if n.endswith('.class')]
    for tgt in TARGETS:
        tb = tgt.encode()
        hits = []
        for n in names:
            data = z.read(n)
            if tb in data:
                hits.append(n)
        print(f'== {tgt}: {len(hits)} classes')
        for h in hits[:24]:
            print('   ', h)
        if len(hits) > 24:
            print(f'    ... +{len(hits) - 24} more')
