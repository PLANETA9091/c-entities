#!/usr/bin/env python3
"""Dispatch ab-paired on ANY ref (the pinned-branch discipline).
Usage: dispatch_ref.py <ref> [ppPorts] [ctWindow] [pfcCache] [qSweep] [wvList] [tbBatch] [scenarios] [jfr]"""
import re, sys, urllib.request

ENV = '/home/z/my-project/.git-credentials'
REPO = 'PLANETA9091/c-entities'

def token():
    with open(ENV) as f:
        m = re.match(r'https://[^:@/]+:([^@]+)@github\.com', f.read().strip())
    if m:
        return m.group(1)
    raise SystemExit('no token')

ref = sys.argv[1]
pp = sys.argv[2] if len(sys.argv) > 2 else 'false'
ct = sys.argv[3] if len(sys.argv) > 3 else 'false'
pfc = sys.argv[4] if len(sys.argv) > 4 else 'false'
qs = sys.argv[5] if len(sys.argv) > 5 else 'false'
wl = sys.argv[6] if len(sys.argv) > 6 else 'false'
tb = sys.argv[7] if len(sys.argv) > 7 else 'false'
sc = sys.argv[8] if len(sys.argv) > 8 else ''
jf = sys.argv[9] if len(sys.argv) > 9 else ''
scin = '' if not sc else ',"scenarios":"' + sc + '"'
if jf:
    scin += ',"jfr":"' + jf + '"'
req = urllib.request.Request(
    f'https://api.github.com/repos/{REPO}/actions/workflows/ab-paired.yml/dispatches',
    data=('{"ref":"' + ref + '","inputs":{"ppPorts":"' + pp + '","ctWindow":"' + ct
          + '","pfcCache":"' + pfc + '","qSweep":"' + qs
          + '","wvList":"' + wl + '","tbBatch":"' + tb + '"' + scin + '}}').encode(),
    headers={'Authorization': f'Bearer {token()}',
             'Accept': 'application/vnd.github+json',
             'Content-Type': 'application/json'},
    method='POST')
r = urllib.request.urlopen(req, timeout=60)
print('dispatch status:', r.status, '(204 = accepted) ref=' + ref
      + ' pfcCache=' + pfc + ' scenarios=' + (sc or 'default') + ' jfr=' + (jf or 'false'))
