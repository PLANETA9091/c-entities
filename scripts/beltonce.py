#!/usr/bin/env python3
"""Self-contained belt read: copytree the artifact dir INTO this process's
fs-view, then analyze. One process = one fs snapshot = no cross-call flap.
Exit 3 if the source view is empty (the caller retries)."""
import os
import re
import shutil
import sys

SRC = '/tmp/pp1-art'
DST = '/tmp/beltw'

try:
    shutil.copytree(SRC, DST, dirs_exist_ok=True)
except Exception as e:
    print(f'copytree failed: {e}')
    sys.exit(3)

names = sorted(os.listdir(DST))
ons = [n for n in names if n.endswith('-on_results_server.log')]
latest = [n for n in names if n.endswith('-on_results_latest.log')]
if len(ons) < 13 or len(latest) < 13:
    print(f'view incomplete: ons={len(ons)} latest={len(latest)} total={len(names)}')
    sys.exit(3)

print(f'legs={len(ons)}')
print(f'{"leg":<24}{"pp":<4}{"desync":<9}{"active":<8}{"lastErr":<10}nmp')
bad = []
for n in ons:
    leg = n[:-len('_results_server.log')].replace('abp-', '')
    txt = open(os.path.join(DST, n), errors='ignore').read()
    hooks = [l for l in txt.splitlines() if 'hooks@' in l]
    t = hooks[-1] if hooks else ''
    def g(p, s=t):
        m = re.search(p, s)
        return m.group(0).strip() if m else '?'
    pp, ds, ac = g(r'pp=[01]'), g(r'desync=\d+'), g(r'active=\w+')
    le = (re.search(r'lastErr= ?\S*', t) or type('x', (), {'group': lambda s, i: ''})()).group(0).strip()
    nm = g(r'nmp=\d+/\d+/\d+')
    ok = pp == 'pp=1' and ds == 'desync=0' and ac == 'active=true' and le in ('lastErr=', 'lastErr=')
    if not ok:
        bad.append(leg)
    print(f'{leg:<24}{pp:<4}{ds:<9}{ac:<8}{le:<10}{nm}  {"OK" if ok else "BELT-FAIL"}')

initfails = 0
for n in latest:
    txt = open(os.path.join(DST, n), errors='ignore').read()
    for m in re.finditer(r'lastErr=(init\S*)', txt):
        initfails += 1
        print(f'INIT-FAIL {n}: {m.group(1)}')
print(f'init-fail hits: {initfails}')
print(f'belt verdict: {"CLEAN" if not bad and not initfails else "FAIL " + ",".join(bad)}')
