#!/usr/bin/env python3
"""b140 dispatch: THE WIRE CENSUS (queue-175 (2) — the synchronizer
census: moved-builds -> seenBy sends -> client receipts).

The b138 differential exonerated the tracker-loop family: the freeze
survived the family-off leg (stuck 445 vs vanilla 93) — the freeze lives
in the serve surface itself. But W6 (the tracked movers with builds
stalled 7+ ticks) is BLIND on that shape: CADK_LSN is stamped by the
transcriber, and the family-off tracker pass rides the EXACT vanilla body
(moonrise$tick + sendChanges through the ring). The VLSN brick (CeHooks
b139, CE_VLSN=1 via the static EXTRA_ENV pin — the CE_CADK precedent)
stamps the LSN AT the vanilla body's own base-advance:
  * censusVBase — the mid-body needle before each VecDeltaCodec.setBase
    inside sendChanges (javap 26.3: TWO sites, bc 503/983);
  * censusVGate — the createMovePacket prefix (the move-gate pass).
The witness (at the applier's MOVED rows): the tracked mover whose
vanilla-body position send is > 6 ticks stale = the serving/build stop
PROVEN AT THE VANILLA MOTION SOURCE. cadkvg= = the vanilla body's own
inter-send cadence for the mover cohort (the contrast to the ON-leg
cadki= 47.3% at 17+).

The flight rides the b138 differential shape verbatim: trackerLoop=false
on BOTH legs (the identical argv pairing rule), mixed-200k, the ERA stack.

Usage: b140_dispatch.py dispatch|poll|art
"""
import json
import os
import re
import sys
import time
import urllib.request

REPO = 'PLANETA9091/c-entities'
CREDS = os.path.expanduser('~/.git-credentials')

ERA = {
    'qSweep': 'true', 'wvList': 'true', 'tbBatch': 'true', 'teSec': 'true',
    'drnpack': 'true', 'slane': 'true', 'tlanes': 'true', 'rfreeze': 'true',
    'sbb': 'true', 'scanset': 'true', 'nmAlive': 'true', 'wfork': 'true',
    'qgc': 'true',
}
LEGS = {
    'wire': ({**ERA, 'scenarios': 'mixed-200k', 'jfr': 'true',
              'reveal': 'true', 'pgf': 'true', 'niapply': 'false'}),
}
STATE = os.path.expanduser('/home/z/my-project/work/b140/legs.json')


def token():
    with open(CREDS) as f:
        raw = f.read().strip()
    m = re.search(r'gh[pousr]_[A-Za-z0-9]{36}', raw)
    if m:
        return m.group(0)
    mm = re.match(r'https://([^:@/]+)(?::([^@]+))?@github\.com', raw)
    if mm:
        return mm.group(2) or mm.group(1)
    raise SystemExit('no token in ' + CREDS)


def api(path, payload=None):
    data = json.dumps(payload).encode() if payload is not None else None
    req = urllib.request.Request(
        f'https://api.github.com/repos/{REPO}/{path}',
        data=data, method='POST' if data else 'GET',
        headers={'Authorization': f'Bearer {token()}',
                 'Accept': 'application/vnd.github+json',
                 'Content-Type': 'application/json'})
    return urllib.request.urlopen(req)


def load_state():
    if os.path.exists(STATE):
        return json.load(open(STATE))
    return {}


def save_state(st):
    os.makedirs(os.path.dirname(STATE), exist_ok=True)
    json.dump(st, open(STATE, 'w'), indent=1)


def dispatch():
    st = load_state()
    if st.get('wire_id') and not st.get('wire_done'):
        print('wire already dispatched:', st.get('wire_id'))
        return
    head = json.loads(api('git/refs/heads/main').read())['object']['sha']
    print('main @', head)
    st['head'] = head
    r = api('actions/workflows/ab-paired.yml/dispatches',
            {'ref': 'main', 'inputs': LEGS['wire']})
    print(f'dispatch wire: HTTP {r.status}')
    time.sleep(25)
    runs = json.loads(api(
        f'actions/runs?event=workflow_dispatch&head_sha={head}'
        f'&per_page=10').read())['workflow_runs']
    cand = [r for r in runs if r['name'].lower().startswith('ab-paired')]
    cand.sort(key=lambda r: r['created_at'], reverse=True)
    taken = {v for k, v in st.items() if k.endswith('_id')}
    cand = [r for r in cand if r['id'] not in taken]
    if cand:
        st['wire_id'] = cand[0]['id']
        print('run:', st['wire_id'])
    save_state(st)


def poll():
    st = load_state()
    rid = st.get('wire_id')
    if not rid:
        raise SystemExit('dispatch first')
    r = json.loads(api(f'actions/runs/{rid}').read())
    print(rid, r['status'], r['conclusion'])
    if r['status'] == 'completed':
        st['wire_done'] = True
        save_state(st)


def art():
    st = load_state()
    rid = st.get('wire_id')
    if not rid:
        raise SystemExit('dispatch first')
    os.makedirs(f'/home/z/my-project/work/b139/art/{rid}', exist_ok=True)
    arts = json.loads(api(f'actions/runs/{rid}/artifacts?per_page=100').read())
    for a in arts.get('artifacts', []):
        z = f'/home/z/my-project/work/b139/art/{rid}/{a["name"]}.zip'
        if os.path.exists(z):
            print('have', z)
            continue
        req = urllib.request.Request(
            f'https://api.github.com/repos/{REPO}/actions/artifacts/'
            f'{a["id"]}/zip',
            headers={'Authorization': f'Bearer {token()}'})
        open(z, 'wb').write(urllib.request.urlopen(req).read())
        print('pulled', a['name'])


if __name__ == '__main__':
    {'dispatch': dispatch, 'poll': poll, 'art': art}[sys.argv[1]]()
