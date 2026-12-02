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
EXPECT_CT = sys.argv[3] if len(sys.argv) > 3 else 'off'  # on | off (b23: shipped default off)
EXPECT_PFC = sys.argv[4] if len(sys.argv) > 4 else 'on'  # on | off (b24: shipped default on)
DST = '/tmp/beltw'
ARM_LINE = 'precomputed ServerEntityLookup.checkThread window (both overloads)'
OFF_LINE = 'checkThread window disabled (CE_CT_WINDOW)'
PFC_ARM = 'precomputed NewChunkHolder.updateCurrentState invalidation feed'
PFC_BRIDGE = 'patched LivingEntity.isCollidable (the PFC cache bridge)'
PFC_OFF = 'PFC cache disabled (CE_PFC_CACHE)'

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

print(f'legs={len(ons)} expected pp={EXPECT_PP} expected ct={EXPECT_CT}')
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
    pfc = g(r'pfc=\d+/\d+/[01]', t)
    pfc_ok = True
    if pfc.startswith('pfc='):
        h, m, s = pfc[4:].split('/')
        if EXPECT_PFC == 'on':
            if s != '1':
                pfc_ok = False
            # b25 — the belt SCOPE mirrors the ab-paired judge: the
            # javap-exact dispatch chain (EntitySelector.pushableBy ->
            # Entity.isPushable -> invokevirtual isCollidable(Z)Z) means
            # items-only legs carry ZERO living receivers — the
            # armed-but-idle shape pfc=0/0/1 IS correct there — while the
            # living-bearing legs must show cache traffic (H+M>0).
            elif 'items-100k' in leg:
                if h != '0' or m != '0':
                    pfc_ok = False  # items legs: armed-but-idle is the shape
            elif int(h) == 0 and int(m) == 0:
                pfc_ok = False  # living legs: the cache must engage
        else:
            if pfc != 'pfc=0/0/0':
                pfc_ok = False
    else:
        pfc_ok = False  # the snapshot field missing = the pre-b24 module
    arm_ok = ARM_LINE in txt
    off_ok = OFF_LINE in txt
    pfc_arm = PFC_ARM in txt
    pfc_bridge = PFC_BRIDGE in txt
    pfc_off = PFC_OFF in txt
    ok = (pp == f'pp={EXPECT_PP}' and ds == 'desync=0' and ac == 'active=true'
          and le in ('lastErr=', 'lastErr='))
    ct_bad = ''
    if EXPECT_CT == 'off':
        # the kill-switch flight: the disabled line must be present, the
        # weave must NOT have landed (no arm line), ct= stays 0
        if ctv != 0:
            ct_bad = ' CT-NOT-ZERO'
        if not off_ok:
            ct_bad += ' NO-DISABLED-LINE'
        if arm_ok:
            ct_bad += ' ARMED-DESPITE-OFF'
    else:
        if not arm_ok:
            ct_bad = ' NO-ARM'
        elif ctv < 0:
            ct_bad = ' CT-MISSING'
        elif nmpv > 0 and ctv == 0:
            ct_bad = ' CT-ZERO-WITH-APPLIER'
    if ct_bad:
        ok = False
    if not pfc_ok:
        ok = False
        bad.append(leg + ':PFC')
    if EXPECT_PFC == 'on':
        if not (pfc_arm and pfc_bridge):
            ok = False
            bad.append(leg + ':PFC-ARM')
        if pfc_off:
            ok = False
            bad.append(leg + ':PFC-OFFLINE')
    else:
        if not pfc_off:
            ok = False
            bad.append(leg + ':PFC-NO-OFFLINE')
        if pfc_bridge or pfc_arm:
            ok = False
            bad.append(leg + ':PFC-ARMED-DESPITE-OFF')
    if not ok:
        bad.append(leg)
    armcol = 'off' if EXPECT_CT == 'off' else 'arm'
    fail = '' if ok else ('BELT-FAIL' + ct_bad
                          + (' PFC-BAD' if not pfc_ok else ''))
    print(f'{leg:<26}{pp:<4}{ct:<10}{nmpn:<9}{ds:<9}{ac:<8}{le:<10}'
          f'{armcol if (arm_ok if EXPECT_CT == "on" else off_ok) else "NONE":<5}{nm}  '
          f'{pfc}  '
          f'{"OK" if ok else fail}')

initfails = 0
for n in latest:
    txt = open(os.path.join(DST, n), errors='ignore').read()
    for m in re.finditer(r'lastErr=(init\S*)', txt):
        initfails += 1
        print(f'INIT-FAIL {n}: {m.group(1)}')
print(f'init-fail hits: {initfails}')
print(f'belt verdict: {"CLEAN" if not bad and not initfails else "FAIL " + ",".join(bad)}')
