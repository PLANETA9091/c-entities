#!/usr/bin/env python3
"""b125 dispatcher + synchronous poll (the campaign convention).

Dispatches:
  1. parity.yml   with extra_env="CE_SBB=1 CE_SCANSET=1" (the T4 alloc-rank
     weaves armed — the bit-identity gate on the live serve shapes)
  2. ab-paired.yml with the era stack + sbb=true scanset=true, mixed-200k

Polls both runs synchronously (no cron/schedulers — the direct poll loop),
prints the raw job log tails when done.
"""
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

def dump_belt(run_id):
    d = json.load(api(f'https://api.github.com/repos/{REPO}/actions/runs/{run_id}/jobs'))
    for job in d.get('jobs', []):
        print(f"--- job {job['id']} {job['name']}: {job['conclusion']}")
        try:
            log = api(job['log_url']).read().decode('utf-8', 'replace')
            for ln in log.splitlines():
                if 'hooks@' in ln or 'GATE' in ln or 'FATAL' in ln or 'b125' in ln:
                    print('   ', ln[-1500:])
        except Exception as e:
            print('    log fetch failed:', e)

if __name__ == '__main__':
    now = time.strftime('%Y-%m-%dT%H:%M:%SZ', time.gmtime(time.time() - 30))
    if len(sys.argv) > 1 and sys.argv[1] == 'parity':
        dispatch('parity.yml', {'trace_id': 'b125-t4alloc-parity',
                                'extra_env': 'CE_SBB=1 CE_SCANSET=1'})
        time.sleep(15)
        rid = find_run('parity.yml', now)
        print(f'PARITY run {rid}')
        cc = wait_run(rid)
        print(f'PARITY run {rid}: {cc}')
        dump_belt(rid)
    elif len(sys.argv) > 1 and sys.argv[1] == 'consult':
        dispatch('ab-paired.yml', {
            'qSweep': 'true', 'wvList': 'true', 'tbBatch': 'true',
            'rfreeze': 'true', 'tlanes': 'true', 'teSec': 'true',
            'drnpack': 'true', 'slane': 'true',
            'sbb': 'true', 'scanset': 'true', 'scenarios': 'mixed-200k'})
        time.sleep(15)
        rid = find_run('ab-paired.yml', now)
        print(f'CONSULT run {rid}')
        cc = wait_run(rid)
        print(f'CONSULT run {rid}: {cc}')
        dump_belt(rid)
    else:
        raise SystemExit('usage: b125_dispatch.py parity|consult')
