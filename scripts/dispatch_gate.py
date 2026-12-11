#!/usr/bin/env python3
"""Dispatch ab-paired on main. Usage: dispatch_gate.py [ppPorts] [ctWindow]"""
import re, sys, urllib.request

ENV = '/home/z/my-project/.git-credentials'
REPO = 'PLANETA9091/c-entities'

def token():
    with open(ENV) as f:
        m = re.match(r'https://[^:@/]+:([^@]+)@github\.com', f.read().strip())
    if m:
        return m.group(1)
    raise SystemExit('no token')

pp = sys.argv[1] if len(sys.argv) > 1 else 'false'
ct = sys.argv[2] if len(sys.argv) > 2 else 'false'  # b23: shipped default = window off
# b24: the PFC opt-out direction (the cache-off pricing flight) rides the
# third input; default 'true' = the shipped b24 default (env unset = ON).
pfc = sys.argv[3] if len(sys.argv) > 3 else 'true'
# b32: the native quiet sweep A/B (CE_QSWEEP=1 + -Dcentities.quietFuse=false
# on both legs via the workflow's qSweep input; default false = shipped).
qs = sys.argv[4] if len(sys.argv) > 4 else 'false'
# b37: the wave15.1 slice-2 dense walk list (CE_WLIST=1 via the workflow's
# wvList input; the phase-A consult rides CE_WVERD=1 already hardcoded at
# the run-baseline line; default false = shipped bitmap walk).
wl = sys.argv[5] if len(sys.argv) > 5 else 'false'
# b42: the wave15.1 slice-3 native tracker batch (CE_TBATCH=1 via the
# workflow's tbBatch input — the L174 pass's quiet bumps + the bulk arm on
# the rayon pool; default false = shipped serial shape).
tb = sys.argv[6] if len(sys.argv) > 6 else 'false'
# b64: the scenario list override (the workflow's scenarios input; the
# default empty string = the workflow's own five-row default — the 1M
# flight passes 'mixed-1m' alone).
sc = sys.argv[7] if len(sys.argv) > 7 else ''
# b65: the opt-in JFR profile (the workflow's jfr input — RUN_JFR=1 on both
# legs, the hotspots.md per leg lands in the artifact).
jf = sys.argv[8] if len(sys.argv) > 8 else ''
scin = '' if not sc else ',"scenarios":"' + sc + '"'
if jf:
    scin += ',"jfr":"' + jf + '"'
req = urllib.request.Request(
    f'https://api.github.com/repos/{REPO}/actions/workflows/ab-paired.yml/dispatches',
    data=('{"ref":"main","inputs":{"ppPorts":"' + pp + '","ctWindow":"' + ct
          + '","pfcCache":"' + pfc + '","qSweep":"' + qs
          + '","wvList":"' + wl + '","tbBatch":"' + tb + '"' + scin + '}}').encode(),
    headers={'Authorization': f'Bearer {token()}',
             'Accept': 'application/vnd.github+json',
             'Content-Type': 'application/json'},
    method='POST')
r = urllib.request.urlopen(req, timeout=60)
print('dispatch status:', r.status, '(204 = accepted) ppPorts=' + pp
      + ' ctWindow=' + ct + ' pfcCache=' + pfc + ' qSweep=' + qs
      + ' wvList=' + wl + ' tbBatch=' + tb + ' scenarios=' + (sc or 'default'))
