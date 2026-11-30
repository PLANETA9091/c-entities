#!/usr/bin/env python3
"""Self-contained belt read: copytree the artifact dir INTO this process's
fs-view, then analyze. One process = one fs snapshot = no cross-call flap.
Usage: beltonce.py [src_dir] [expected_pp]
  src_dir     default /tmp/pp1-art (the pp1 flight); g48 uses /tmp/g48-art
  expected_pp '0' (default, the standard ppPorts=false flights) or '1'
              (the ppPorts=true pricing flights)
Exit 3 if the source view is empty/incomplete (the caller retries).
b22 additions: the ct= field must appear in every ON-leg hooks@ tail and
be NONZERO on legs with >0 applier activity (nmpN>0); the arm-time
'precomputed ServerEntityLookup.checkThread window (both overloads)' line
must be present in each ON-leg server.log."""
import os
import re
import shutil
import sys

SRC = sys.argv[1] if len(sys.argv) > 1 else '/tmp/pp1-art'
EXPECT_PP = sys.argv[2] if len(sys.argv) > 2 else '0'
DST = '/tmp/beltw'
ARM_LINE = 'precomputed ServerEntityLookup.checkThread window (both overloads)'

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

print(f'legs={len(ons)} expected pp={EXPECT_PP}')
print(f'{"leg":<26}{"pp":<4}{"ct":<10}{"nmpN":<9}{"desync":<9}{"active":<8}{"lastErr":<10}arm nmp')
bad = []
for n in ons:
    leg = n[:-len('_results_server.log')].replace('abp-', '')
    txt = open(os.path.join(DST, n), errors='ignore').read()
    hooks = [l for l in txt.splitlines() if 'hooks@' in l]
    t = hooks[-1] if hooks else ''
    arm_ok = ARM_LINE in txt

    def g(p, s=t):
        m = re.search(p, s)
        return m.group(0).strip() if m else '?'
    pp, ds, ac = g(r'pp=[01]'), g(r'desync=\d+'), g(r'active=\w+')
    le = (re.search(r'lastErr= ?\S*', t) or type('x', (), {'group': lambda s, i: ''})()).group(0).strip()
    nm = g(r'nmp=\d+/\d+/\d+')
    nmpn = g(r'nmp=(\d+)', t).replace('nmp=', '') if 'nmp=' in t else '0'
    ct = g(r'ct=\d+', t)
    ctv = int(ct[3:]) if ct.startswith('ct=') else -1
    nmpv = int(nmpn) if nmpn.isdigit() else -1
    ok = (pp == f'pp={EXPECT_PP}' and ds == 'desync=0' and ac == 'active=true'
          and le in ('lastErr=', 'lastErr=') and arm_ok)
    ct_bad = ''
    if ctv < 0:
        ct_bad = ' CT-MISSING'
    elif nmpv > 0 and ctv == 0:
        ct_bad = ' CT-ZERO-WITH-APPLIER'
    if ct_bad:
        ok = False
    if not ok:
        bad.append(leg)
    print(f'{leg:<26}{pp:<4}{ct:<10}{nmpn:<9}{ds:<9}{ac:<8}{le:<10}'
          f'{"arm" if arm_ok else "NO-ARM":<5}{nm}  '
          f'{"OK" if ok else "BELT-FAIL" + ct_bad}')

initfails = 0
for n in latest:
    txt = open(os.path.join(DST, n), errors='ignore').read()
    for m in re.finditer(r'lastErr=(init\S*)', txt):
        initfails += 1
        print(f'INIT-FAIL {n}: {m.group(1)}')
print(f'init-fail hits: {initfails}')
print(f'belt verdict: {"CLEAN" if not bad and not initfails else "FAIL " + ",".join(bad)}')
