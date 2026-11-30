#!/usr/bin/env python3
"""Belt table for the pp1 flight: read the ON-leg server.log/latest.log from
the extracted artifact dir, print pp/desync/active/lastErr/nmp per leg and
count the init-fail judge hits. Usage: pp1_belt.py <art_dir>"""
import os
import re
import sys

d = sys.argv[1]
names = sorted(os.listdir(d))
ons = [n for n in names if n.endswith('_on_results_server.log')]
print(f'legs={len(ons)}')
print(f'{"leg":<24}{"pp":<4}{"desync":<9}{"active":<8}{"lastErr":<10}nmp')
bad = []
for n in ons:
    leg = n[:-len('_results_server.log')].replace('abp-', '')
    txt = open(os.path.join(d, n), errors='ignore').read()
    hooks = [l for l in txt.splitlines() if 'hooks@' in l]
    t = hooks[-1] if hooks else ''
    g = lambda p: (re.search(p, t) or re.match(r'$', '')).group(0).strip()
    pp = g(r'pp=[01]')
    ds = g(r'desync=\d+')
    ac = g(r'active=\w+')
    le = (re.search(r'lastErr= ?\S*', t) or [''])[0].strip()
    nm = g(r'nmp=\d+/\d+/\d+')
    ok = pp == 'pp=1' and ds == 'desync=0' and ac == 'active=true' and le in ('lastErr=', 'lastErr=')
    if not ok:
        bad.append(leg)
    print(f'{leg:<24}{pp:<4}{ds:<9}{ac:<8}{le:<10}{nm}  {"OK" if ok else "BELT-FAIL"}')

initfails = 0
for n in names:
    if n.endswith('_on_results_latest.log'):
        txt = open(os.path.join(d, n), errors='ignore').read()
        for m in re.finditer(r'lastErr=(init\S*)', txt):
            initfails += 1
            print(f'INIT-FAIL {n}: {m.group(1)}')
print(f'init-fail hits: {initfails}')
print(f'belt verdict: {"CLEAN" if not bad and not initfails else "FAIL " + ",".join(bad)}')
