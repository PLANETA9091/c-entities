#!/usr/bin/env python3
"""Dispatch ab-paired with the CURRENT input schema (post slot-recycles).
Usage: dispatch_consult.py key=value ...   (keys = the workflow inputs)
Defaults: parsed from .github/workflows/ab-paired.yml at runtime.
The consult era stack (addendum-157 lesson) is NOT auto-applied — the caller
passes it explicitly: qSweep=true wvList=true tbBatch=true rfreeze=true
tlanes=true astamp=true scenarios=mixed-200k"""
import re, sys, urllib.request

ENV = '/home/z/my-project/.git-credentials'
REPO = 'PLANETA9091/c-entities'
WF = '.github/workflows/ab-paired.yml'

def token():
    with open(ENV) as f:
        m = re.match(r'https://[^:@/]+:([^@]+)@github\.com', f.read().strip())
    if m:
        return m.group(1)
    raise SystemExit('no token')

def defaults():
    src = open(WF).read()
    block = src.split('inputs:', 1)[1]
    out = {}
    for m in re.finditer(r"^      (\w+):\n(?:.*\n)*?        default: '?([^'\n]+)'?", block, re.M):
        out[m.group(1)] = m.group(2)
    return out

inp = defaults()
for a in sys.argv[1:]:
    k, v = a.split('=', 1)
    if k not in inp:
        raise SystemExit(f'UNKNOWN INPUT {k} — the 422 guard (only existing slots)')
    inp[k] = v

payload = {'ref': 'main', 'inputs': inp}
req = urllib.request.Request(
    f'https://api.github.com/repos/{REPO}/actions/workflows/ab-paired.yml/dispatches',
    data=__import__('json').dumps(payload).encode(),
    headers={'Authorization': f'Bearer {token()}',
             'Accept': 'application/vnd.github+json',
             'Content-Type': 'application/json'},
    method='POST')
r = urllib.request.urlopen(req, timeout=60)
era = {k: inp[k] for k in ('qSweep', 'wvList', 'tbBatch', 'rfreeze', 'tlanes',
                           'astamp', 'scenarios', 'jfr', 'spFast', 'vcfReuse')}
print('dispatch status:', r.status, '(204 = accepted)')
print('payload:', era)
