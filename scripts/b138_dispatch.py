#!/usr/bin/env python3
"""b138 dispatch: THE TRACKER-LOOP DIFFERENTIAL (the freeze bisect) (queue-174 (1) — the item-engine
motion cadence).

The SVRFY verdict (b136) named the under-send the REAL server-side motion
cadence ("the motion lives on a K-tick period the transcriber's per-tick
reads can't see"). The CADK brick (CeHooks b137, CE_CADK=1 via the static
EXTRA_ENV pin — the b136 CE_SVRFY precedent) rides BOTH sides:
  - the applier's MOVED branch (the SINGLE choke point of every applied
    item motion): the per-entity moved ledger (CADK_LMV) + the per-entity
    MOVED-gap histogram (cadkg= — the item engine's K) + the freeze
    witness (Q = MOVED rows with the quiet bit still standing);
  - the transcriber's move gate: the SEND-LAG histogram (cadks= — how
    many ticks the client-visible build trailed the server motion), the
    per-entity inter-build cadence (cadki=), the moved-but-declined
    contradiction witnesses (DM0/DM0Z);
  - the tracker quiet-skip site: QS = the skips of slots that moved
    within the last 2 ticks (the freeze class at the skip site).
The pairing (OFF vs ON bot.log) is the vanilla-vs-module client view; the
census (b137_cadk_census.py) names K and the freeze owner by numbers.

Usage: b137_dispatch.py dispatch|poll|art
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
    'cadk': ({**ERA, 'scenarios': 'mixed-200k', 'jfr': 'true',
              'reveal': 'true', 'pgf': 'true', 'trackerLoop': 'false'}),
}
STATE = os.path.expanduser('/home/z/my-project/work/b138/legs.json')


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
    if st.get('cadk_id') and not st.get('cadk_done'):
        print('cadk already dispatched:', st.get('cadk_id'))
        return
    head = json.loads(api('git/refs/heads/main').read())['object']['sha']
    print('main @', head)
    st['head'] = head
    r = api('actions/workflows/ab-paired.yml/dispatches',
            {'ref': 'main', 'inputs': LEGS['cadk']})
    print(f'dispatch cadk: HTTP {r.status}')
    time.sleep(25)
    runs = json.loads(api(
        f'actions/runs?event=workflow_dispatch&head_sha={head}'
        f'&per_page=10').read())['workflow_runs']
    cand = [r for r in runs if r['name'].lower().startswith('ab-paired')]
    cand.sort(key=lambda r: r['created_at'], reverse=True)
    taken = {v for k, v in st.items() if k.endswith('_id')}
    cand = [r for r in cand if r['id'] not in taken]
    if cand:
        st['cadk_id'] = cand[0]['id']
        print(f'cadk: run {cand[0]["id"]} ({cand[0]["html_url"]})')
        save_state(st)
    else:
        print('no run discovered yet — re-run dispatch')


def poll():
    st = load_state()
    if not st:
        print('dispatch first')
        return
    rid = st.get('cadk_id')
    if not rid:
        print('dispatch first')
        return
    r = json.loads(api(f'actions/runs/{rid}').read())
    print(f'cadk: run {rid} status={r["status"]} conclusion={r["conclusion"]}')
    if r['status'] == 'completed':
        st['cadk_done'] = True
        st['cadk_conclusion'] = r['conclusion']
    save_state(st)


def art():
    """Pull the artifacts of the completed leg into work/b138flight_tloop/."""
    st = load_state()
    rid = st.get('cadk_id')
    if not rid or not st.get('cadk_done'):
        print('not done yet')
        return
    out = '/home/z/my-project/work/b138flight_tloop'
    if os.path.exists(os.path.join(
            out, 'abp-r1-mixed-200k-on_results_baseline.json')):
        print('already pulled')
        return
    arts = json.loads(api(f'actions/runs/{rid}/artifacts').read())
    os.makedirs(out, exist_ok=True)
    for a in arts.get('artifacts', []):
        print('artifact:', a['name'], a['size_in_bytes'])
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
    print('pulled to', out)


if __name__ == '__main__':
    cmd = sys.argv[1] if len(sys.argv) > 1 else 'poll'
    {'dispatch': dispatch, 'poll': poll, 'art': art}[cmd]()
