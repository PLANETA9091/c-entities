#!/usr/bin/env python3
"""b134 dispatch: the R6 POOL-WIDTH rung-1 legs (CE_R6CORE_N=4, zero code).

The b134 census (cc320cd4) named the join-poll wall the p95/p50 owner and
killed the form-(c) re-aim by arithmetic. The rung re-deals the drain-pool
row mix over 4 workers (the static block already reads CE_R6CORE_N 2..4).
The b127 QGC brick rides SHIPPED-PASSIVE on every leg (CE_QGC=1 + force —
the b133-era shape; the input qgc=true now means r6n).

Two SEQUENTIAL legs (the b127 mirror lesson: one leg at a time — the
discovery assigns labels newest-first when two legs share a workflow):
  1. consult — ab-paired.yml, the era stack + qgc=true (=r6n) + jfr=false
     (the paired-medians gate + the tail quantiles + the PGF series).
  2. census  — ab-paired.yml, the era stack + qgc=true + jfr=true + reveal
     (the pause/wait re-read on the W=4 shape + the PGFC skew series).

Usage: b134_dispatch.py dispatch|poll|art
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
    'consult': ({**ERA, 'scenarios': 'mixed-200k', 'jfr': 'false',
                 'reveal': 'false', 'pgf': 'true'}),
    'census': ({**ERA, 'scenarios': 'mixed-200k', 'jfr': 'true',
                'reveal': 'true', 'pgf': 'true'}),
}
STATE = os.path.expanduser('/home/z/my-project/work/b134/legs.json')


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
    if st.get('consult_id') and not st.get('consult_done'):
        print('consult already dispatched:', st.get('consult_id'))
        return
    head = json.loads(api('git/refs/heads/main').read())['object']['sha']
    print('main @', head)
    st['head'] = head
    name = 'census' if st.get('consult_done') else 'consult'
    r = api('actions/workflows/ab-paired.yml/dispatches',
            {'ref': 'main', 'inputs': LEGS[name]})
    print(f'dispatch {name}: HTTP {r.status}')
    time.sleep(25)
    runs = json.loads(api(
        f'actions/runs?event=workflow_dispatch&head_sha={head}'
        f'&per_page=10').read())['workflow_runs']
    cand = [r for r in runs if r['name'].lower().startswith('ab-paired')]
    cand.sort(key=lambda r: r['created_at'], reverse=True)
    taken = {v for k, v in st.items() if k.endswith('_id')}
    cand = [r for r in cand if r['id'] not in taken]
    if cand:
        st[f'{name}_id'] = cand[0]['id']
        print(f'{name}: run {cand[0]["id"]} ({cand[0]["html_url"]})')
        save_state(st)
    else:
        print('no run discovered yet — re-run dispatch')


def poll():
    st = load_state()
    if not st:
        print('dispatch first')
        return
    order = [k for k in ('consult', 'census') if f'{k}_id' in st]
    for name in order:
        rid = st[f'{name}_id']
        r = json.loads(api(f'actions/runs/{rid}').read())
        done = r['status'] == 'completed'
        print(f'{name}: run {rid} status={r["status"]} '
              f'conclusion={r["conclusion"]}')
        if done:
            st[f'{name}_done'] = True
            st[f'{name}_conclusion'] = r['conclusion']
        # dispatch the next leg only after the previous one COMPLETED
        if done and name == 'consult' and 'census_id' not in st:
            save_state(st)
            dispatch()
            return
    save_state(st)
    if all(st.get(f'{n}_done') for n in ('consult', 'census')):
        print('ALL LEGS COMPLETE')


def art():
    """Pull the artifacts of the completed legs into work/b134flight*/."""
    st = load_state()
    base = '/home/z/my-project/work'
    for name in ('consult', 'census'):
        rid = st.get(f'{name}_id')
        if not rid or not st.get(f'{name}_done'):
            continue
        out = os.path.join(base, f'b134flight_{name}')
        if os.path.exists(os.path.join(
                out, 'abp-r1-mixed-200k-on_results_baseline.json')):
            print(name, 'already pulled')
            continue
        arts = json.loads(api(f'actions/runs/{rid}/artifacts').read())
        os.makedirs(out, exist_ok=True)
        for a in arts.get('artifacts', []):
            print(name, 'artifact:', a['name'], a['size_in_bytes'])
            url = (f'https://api.github.com/repos/{REPO}'
                   f'/actions/artifacts/{a["id"]}/zip')
            # the download URL 302s to blobstorage and REJECTS the Bearer
            # header there — fetch the Location manually without auth
            req = urllib.request.Request(url, headers={
                'Authorization': f'Bearer {token()}'})
            class _NoRedirect(urllib.request.HTTPRedirectHandler):
                def redirect_request(self, *a, **k):
                    return None
            try:
                urllib.request.build_opener(_NoRedirect).open(req)
                loc = url
            except urllib.error.HTTPError as e:
                loc = e.headers['Location']
            data = urllib.request.urlopen(loc).read()
            zpath = os.path.join(out, a['name'] + '.zip')
            open(zpath, 'wb').write(data)
            os.system(f'cd "{out}" && unzip -o -q "{zpath}" && rm "{zpath}"')
        print(name, 'pulled to', out)


if __name__ == '__main__':
    cmd = sys.argv[1] if len(sys.argv) > 1 else 'poll'
    {'dispatch': dispatch, 'poll': poll, 'art': art}[cmd]()
