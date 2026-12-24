#!/usr/bin/env python3
"""b133 dispatcher: THE TRACKER-ROUTE CENSUS flight — the b129/b130/b131/
b132 census-leg form verbatim (the era stack + qgc=true + jfr=true +
reveal=true + pgf=true, mixed-200k, BOTH legs pay the recording tax)
+ wfork=true (the NINETEENTH b110-fix: the recycled b93 slot pins
CE_TRC=1 — the tracker-route census; CE_WFORK=1 rides passive in
EXTRA_ENV, the b93 armed shape unchanged) + nmAlive=true (the b132
vrDiet stays ARMED — the storm stays dead). Behavior-neutral: the
sampled counters ride per-worker flat arrays merged at the join; the
OFF leg never loads the module (inert). Single leg dispatch; the run is
polled to completion."""
import json, re, sys, time, urllib.request

REPO = 'PLANETA9091/c-entities'
ENV = '/home/z/my-project/c-entities/.git/config'

def token():
    m = re.search(r'https://[^:@/]+:([^@]+)@github.com', open(ENV).read())
    if m:
        return m.group(1)
    raise SystemExit('no token')

def api(url, payload=None):
    req = urllib.request.Request(url, headers={
        'Authorization': f'Bearer {token()}',
        'Accept': 'application/vnd.github+json',
        'Content-Type': 'application/json'})
    if payload is not None:
        req.data = json.dumps(payload).encode()
        req.method = 'POST'
    return urllib.request.urlopen(req, timeout=120)

def dispatch(wf, inputs):
    r = api(f'https://api.github.com/repos/{REPO}/actions/workflows/{wf}/dispatches',
            {'ref': 'main', 'inputs': inputs})
    print(f'dispatch {wf} -> status {r.status} (204 = accepted)')
    print('  inputs:', json.dumps(inputs, indent=1))

def find_run(wf, since_epoch, timeout_s=600):
    url = f'https://api.github.com/repos/{REPO}/actions/workflows/{wf}/runs?per_page=5'
    t0 = time.time()
    while time.time() - t0 < timeout_s:
        d = json.load(api(url))
        for run in d.get('workflow_runs', []):
            if run['event'] == 'workflow_dispatch' and run['created_at'] >= since_epoch:
                return run['id']
        time.sleep(20)
    raise SystemExit(f'{wf}: no run found after {since_epoch}')

def wait_run(run_id, timeout_s=10800, poll_s=60):
    t0 = time.time()
    while time.time() - t0 < timeout_s:
        d = json.load(api(f'https://api.github.com/repos/{REPO}/actions/runs/{run_id}'))
        st, cc = d['status'], d['conclusion']
        print(f'  {time.strftime("%H:%M:%S")} run {run_id} status={st} conclusion={cc}', flush=True)
        if st == 'completed':
            return cc
        time.sleep(poll_s)
    raise SystemExit(f'run {run_id}: timeout')

ERA = {'qSweep': 'true', 'wvList': 'true', 'tbBatch': 'true',
       'rfreeze': 'true', 'tlanes': 'true', 'teSec': 'true',
       'drnpack': 'true', 'slane': 'true', 'sbb': 'true', 'scanset': 'true',
       'scenarios': 'mixed-200k'}

if __name__ == '__main__':
    now = time.strftime('%Y-%m-%dT%H:%M:%SZ', time.gmtime(time.time() - 30))
    inputs = dict(ERA)
    inputs.update({'qgc': 'true', 'jfr': 'true', 'reveal': 'true',
                   'pgf': 'true', 'nmAlive': 'true', 'wfork': 'true'})
    dispatch('ab-paired.yml', inputs)
    run_id = find_run('ab-paired.yml', now)
    print('run:', run_id)
    cc = wait_run(run_id)
    print('CONCLUSION:', cc)
