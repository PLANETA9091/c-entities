#!/usr/bin/env python3
"""f148 window slice: last N seconds of the recording, per-site shares in
the targets-2c style (deepest CeHooks frame) + top leaves + the
newTrackerTick$ split. Usage: f148_window.py <rec.jfr> [window_sec]"""
import re, subprocess, sys, collections

path = sys.argv[1]
win = int(sys.argv[2]) if len(sys.argv) > 2 else 40
JFR_CMD = ['java', '-m', 'jdk.jfr/jdk.jfr.internal.tool.Main', 'print',
           '--events', 'jdk.ExecutionSample', path]

txt = subprocess.run(JFR_CMD, capture_output=True, text=True).stdout
MOD = re.compile(r'dev\.planeta9091|centities|CeHooks')

samples = []          # (ts_seconds, thread, frames[list of 'cls.method'])
cur = None
for line in txt.splitlines():
    if line.startswith('jdk.ExecutionSample {'):
        if cur is not None:
            samples.append(cur)
        cur = {'ts': None, 'th': None, 'fr': []}
        continue
    if cur is None:
        continue
    if line.strip() == '}':
        samples.append(cur)
        cur = None
        continue
    m = re.search(r'startTime = (.+)', line)
    if m and cur['ts'] is None:
        cur['ts'] = m.group(1).strip()
        continue
    m = re.search(r'sampledThread = "(.+?)"', line)
    if m and cur['th'] is None:
        cur['th'] = m.group(1)
        continue
    m = re.match(r'\s{4}(.+) line: \d+$', line)
    if m:
        cur['fr'].append(m.group(1).strip())
if cur is not None:
    samples.append(cur)

def parse_ts(ts):
    m = re.search(r'(\d+):(\d+):(\d+)', ts)
    if m:
        return int(m.group(1)) * 3600 + int(m.group(2)) * 60 + int(m.group(3))
    return None

tss = [parse_ts(s['ts']) for s in samples if parse_ts(s['ts'])]
t0, t1 = min(tss), max(tss)
cut = t1 - win
serv = [s for s in samples
        if s['th'] == 'Server thread' and parse_ts(s['ts']) is not None
        and cut <= parse_ts(s['ts']) <= t1]
print(f'rec window: {t0}s..{t1}s, slice >= {cut}s; server-thread samples in slice: {len(serv)}')

# deepest CeHooks frame share
deep = collections.Counter()
nohooks = collections.Counter()
leaf = collections.Counter()
for s in serv:
    fr = s['fr']
    if not fr:
        continue
    leaf[fr[0]] += 1
    di = next((i for i, f in enumerate(fr) if MOD.search(f)), None)
    if di is None:
        nohooks[fr[0]] += 1
    else:
        deep[fr[di]] += 1

n = len(serv)
print(f'\n== deepest-CeHooks frame (share of {n}) ==')
for f, c in deep.most_common(28):
    print(f'{100*c/n:6.2f}%  {c:5d}  {f[:110]}')
print(f'\n== no-hooks vanilla leaves (share of {n}) ==')
for f, c in nohooks.most_common(14):
    print(f'{100*c/n:6.2f}%  {c:5d}  {f[:110]}')
print(f'\n== top leaves ==')
for f, c in leaf.most_common(16):
    print(f'{100*c/n:6.2f}%  {c:5d}  {f[:110]}')

# newTrackerTick$ split: self / getObject / vanilla tail / other children
ntt = 0; ntt_self = 0; ntt_obj = 0; ntt_van = 0
for s in serv:
    fr = s['fr']
    idx = next((i for i, f in enumerate(fr) if 'newTrackerTick$' in f), None)
    if idx is None:
        continue
    ntt += 1
    callee = fr[0] if idx > 0 else None
    if idx == 0:
        ntt_self += 1
    elif callee and 'getObject' in callee:
        ntt_obj += 1
    elif callee and re.search(r'updatePlayer|sendChanges|removePlayer|broadcast', callee):
        ntt_van += 1
if ntt:
    print(f'\n== newTrackerTick$ split (samples {ntt}, share {100*ntt/n:.2f}%) ==')
    print(f'self {100*ntt_self/ntt:.1f}%  getObject {100*ntt_obj/ntt:.1f}%  vanilla-tail {100*ntt_van/ntt:.1f}%')
