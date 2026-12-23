#!/usr/bin/env python3
"""b126 dispatcher: the G1 ergonomics consult leg (the gcTail=fewer form —
the b124 form (b) FEWER-BUT-LONGER) + the NM_ALIVE quiet-day re-price leg.
The flag/leg-only A/B rides the shipped armed defaults + the era stack."""
import json, re, sys, time, urllib.request

REPO = 'PLANETA9091/c-entities'
ENV = '/home/z/my-project/.git-credentials'

def token():
    m = re.match(r'https://[^:@/]+:([^@]+)@github.com', open(ENV).read())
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
    print('  inputs:', json.dumps(inputs))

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
    mode = sys.argv[1] if len(sys.argv) > 1 else 'g1'
    if mode == 'g1':
        inp = dict(ERA); inp['gcTail'] = 'fewer'
        dispatch('ab-paired.yml', inp)
    elif mode == 'nm':
        inp = dict(ERA); inp['nmAlive'] = 'true'
        dispatch('ab-paired.yml', inp)
    else:
        raise SystemExit('usage: b126_dispatch.py g1|nm')
    time.sleep(15)
    rid = find_run('ab-paired.yml', now)
    print(f'CONSULT ({mode}) run {rid}')
    cc = wait_run(rid)
    print(f'CONSULT ({mode}) run {rid}: {cc}')
    d = json.load(api(f'https://api.github.com/repos/{REPO}/actions/runs/{rid}/jobs'))
    for job in d.get('jobs', []):
        try:
            log = api(job['log_url']).read().decode('utf-8', 'replace')
            for ln in log.splitlines():
                if 'AB-PAIRED-GATE' in ln or 'mixed-200k' in ln and 'PASS' in ln:
                    print('   ', ln[-600:])
        except Exception as e:
            print('    log fetch failed:', e)
