#!/usr/bin/env python3
"""Caller attribution: for stacks whose leaf matches a pattern, credit the caller frame."""
import sys, re, collections
txt = open(sys.argv[1]).read().splitlines()
patterns = sys.argv[2:]
stacks = []
cur = None
for line in txt:
    if line.startswith('jdk.ExecutionSample {'):
        cur = {'thread': None, 'frames': []}
        continue
    if cur is not None:
        m = re.search(r'sampledThread = "(.+?)"', line)
        if m and cur['thread'] is None: cur['thread'] = m.group(1)
        m2 = re.match(r'\s*([\w$.]+\.[\w$<>]+\(.*?\).*?)(?: line: \d+)?;?$', line)
        if m2 and 'stackTrace' not in line and cur['frames'] == [] and not cur['thread']:
            pass
        if 'line:' in line or re.match(r'\s*[\w$.]+\.[\w$<>]+\(', line):
            f = line.strip().rstrip(';')
            f = re.sub(r' line: \d+', '', f)
            cur['frames'].append(f)
        if line.strip() == '}':
            if cur['thread'] == 'Server thread' and cur['frames']:
                stacks.append(cur['frames'])
            cur = None
for pat in patterns:
    c = collections.Counter()
    n = 0
    for fr in stacks:
        for i, f in enumerate(fr):
            if pat in f:
                n += 1
                if i+1 < len(fr):
                    c[fr[i+1][:130]] += 1
                else:
                    c['<TOP>'] += 1
    print(f'== {pat}  leaves={n}')
    for k, v in c.most_common(8): print(f'   {v:5d}  {k}')
