#!/usr/bin/env python3
"""b178 dispatch: THE QUEUE-178 SESSION — (1) the activation entity-surface
serve (CE_AENT: the ROUTER-INVISIBLE form the b117 verdict asked for — the
weave moves OFF getEntities onto ActivationRange.activateEntities itself;
the fresh full-depth census named the family: 2.25% the maxBB scan through
the mirror route + 0.57% the consumer intersects + 0.10% the push residual),
(2) the registration cohort census (CE_REG: the per-kind ARENA alive totals
at the AR_N choke points + the same-instant pass sums + the 1/64 sampled
ARENA stripe with the nearest-player d2 buckets), (3) the item istuck
split (bot.js only: istuckA/istuckAir/istuckU — the stop-atomicity witness).

Legs:
1. parity.yml   with extra_env=CE_MVSRV=1 CE_ISRV=1 CE_RGCEN=1 CE_TTW=1
                CE_AENT=1 CE_REG=1 (the honest b95-era shape: the playerless
                legs exercise the replica preamble; the serve's per-player
                loop is inert there)
2. ab-paired.yml the mixed-200k wire leg with CE_AENT=1 CE_REG=1 pinned in
                the static EXTRA_ENV + the ae=/reg= belt judges

Usage: b178_dispatch.py dispatch|poll|art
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
              'reveal': 'true', 'pgf': 'true', 'niapply': 'true'}),
}
STATE = os.path.expanduser('/home/z/my-project/work/b178/legs.json')


def token():
    with open(CREDS) as f:
        raw = f.read().strip()
    m = re.search(r'gh[pousr]_[A-Za-z0-9]{36}', raw)
    if m:
        return m.group(0)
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
    if st.get('parity_id') and not st.get('parity_done'):
        print('parity already dispatched:', st['parity_id'])
    else:
        head = json.loads(api('git/refs/heads/main').read())['object']['sha']
        st['head'] = head
        print('main @', head)
        r = api('actions/workflows/parity.yml/dispatches', {
            'ref': 'main',
            'inputs': {'trace_id': '-1',
                       'extra_env': 'CE_MVSRV=1 CE_ISRV=1 CE_RGCEN=1 '
                                    'CE_TTW=1 CE_AENT=1 CE_REG=1'}})
        print(f'dispatch parity: HTTP {r.status}')
        time.sleep(25)
        runs = json.loads(api(
            f'actions/runs?event=workflow_dispatch&head_sha={head}'
            f'&per_page=20').read())['workflow_runs']
        cand = [r for r in runs if r['name'].lower().startswith('parity')]
        cand.sort(key=lambda r: r['created_at'], reverse=True)
        taken = {v for k, v in st.items() if k.endswith('_id')}
        cand = [r for r in cand if r['id'] not in taken]
        if cand:
            st['parity_id'] = cand[0]['id']
            print('parity run:', st['parity_id'])
    if st.get('wire_id') and not st.get('wire_done'):
        print('wire already dispatched:', st['wire_id'])
    else:
        r = api('actions/workflows/ab-paired.yml/dispatches',
                {'ref': st['head'], 'inputs': LEGS['wire']})
        print(f'dispatch wire: HTTP {r.status}')
        time.sleep(25)
        runs = json.loads(api(
            f'actions/runs?event=workflow_dispatch&head_sha={st["head"]}'
            f'&per_page=20').read())['workflow_runs']
        cand = [r for r in runs if r['name'].lower().startswith('ab-paired')]
        cand.sort(key=lambda r: r['created_at'], reverse=True)
        taken = {v for k, v in st.items() if k.endswith('_id')}
        cand = [r for r in cand if r['id'] not in taken]
        if cand:
            st['wire_id'] = cand[0]['id']
            print('wire run:', st['wire_id'])
    save_state(st)


def poll():
    st = load_state()
    for key, donek in (('parity_id', 'parity_done'), ('wire_id', 'wire_done')):
        rid = st.get(key)
        if not rid:
            print(key, 'not dispatched')
            continue
        r = json.loads(api(f'actions/runs/{rid}').read())
        print(rid, r['status'], r['conclusion'])
        if r['status'] == 'completed' and not st.get(donek):
            st[donek] = True
            save_state(st)


def art():
    st = load_state()
    for key in ('parity_id', 'wire_id'):
        rid = st.get(key)
        if not rid:
            continue
        outdir = f'/home/z/my-project/work/b178/art/{rid}'
        os.makedirs(outdir, exist_ok=True)
        arts = json.loads(api(
            f'actions/runs/{rid}/artifacts?per_page=100').read())
        for a in arts.get('artifacts', []):
            z = os.path.join(outdir, a['name'] + '.zip')
            if os.path.exists(z):
                print('have', z)
                continue
            req = urllib.request.Request(
                f'https://api.github.com/repos/{REPO}/actions/artifacts/'
                f'{a["id"]}/zip',
                headers={'Authorization': f'Bearer {token()}'})
            data = urllib.request.urlopen(req).read()
            open(z, 'wb').write(data)
            print('pulled', a['name'], len(data))


if __name__ == '__main__':
    {'dispatch': dispatch, 'poll': poll, 'art': art}[sys.argv[1]]()
