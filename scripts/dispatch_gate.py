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
req = urllib.request.Request(
    f'https://api.github.com/repos/{REPO}/actions/workflows/ab-paired.yml/dispatches',
    data=('{"ref":"main","inputs":{"ppPorts":"' + pp + '","ctWindow":"' + ct + '"}}').encode(),
    headers={'Authorization': f'Bearer {token()}',
             'Accept': 'application/vnd.github+json',
             'Content-Type': 'application/json'},
    method='POST')
r = urllib.request.urlopen(req, timeout=60)
print('dispatch status:', r.status, '(204 = accepted) ppPorts=' + pp + ' ctWindow=' + ct)
