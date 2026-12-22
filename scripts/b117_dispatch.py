#!/usr/bin/env python3
"""b117 dispatcher + synchronous poll (the campaign convention).

Dispatches:
  1. parity.yml   with extra_env=CE_ACTQ=1 (the actq arm leg)
  2. ab-paired.yml with the era stack + actQuery=true, scenarios=mixed-200k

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

def wait_run(wf, since_epoch, timeout_s=5400, poll_s=60):
    """Find the run dispatched after since_epoch and wait for completion."""
    url = f'https://api.github.com/repos/{REPO}/actions/workflows/{wf}/runs?per_page=5'
    t0 = time.time()
    run_id = None
    while time.time() - t0 < timeout_s:
        d = json.load(api(url))
        for run in d.get('workflow_runs', []):
            if run['event'] == 'workflow_dispatch' and run['created_at'] >= since_epoch:
                run_id = run['id']
                break
        if run_id:
            break
        time.sleep(poll_s)
    if not run_id:
        raise SystemExit(f'{wf}: no run found after {since_epoch}')
    print(f'{wf}: run {run_id}')
    while time.time() - t0 < timeout_s:
        d = json.load(api(f'https://api.github.com/repos/{REPO}/actions/runs/{run_id}'))
        st, cc = d['status'], d['conclusion']
        print(f'  {time.strftime("%H:%M:%S")} status={st} conclusion={cc}', flush=True)
        if st == 'completed':
            return run_id, cc
        time.sleep(poll_s)
    raise SystemExit(f'{wf}: run {run_id} timeout')

def job_logs(run_id):
    d = json.load(api(f'https://api.github.com/repos/{REPO}/actions/runs/{run_id}/jobs'))
    for job in d.get('jobs', []):
        print(f"--- job {job['id']} {job['name']}: {job['conclusion']}")
        try:
            log = api(job['log_url']).read().decode('utf-8', 'replace')
            tail = log.splitlines()[-70:]
            for ln in tail:
                print('   ', ln[:240])
        except Exception as e:
            print('    log fetch failed:', e)

if __name__ == '__main__':
    which = sys.argv[1] if len(sys.argv) > 1 else 'all'
    now = time.strftime('%Y-%m-%dT%H:%M:%SZ', time.gmtime(time.time() - 30))
    if which in ('parity', 'all'):
        dispatch('parity.yml', {'trace_id': 'b117-actq-parity',
                                'extra_env': 'CE_ACTQ=1'})
        time.sleep(20)
        rid, cc = wait_run('parity.yml', now)
        print(f'PARITY run {rid}: {cc}')
    if which in ('consult', 'all'):
        dispatch('ab-paired.yml', {
            'qSweep': 'true', 'wvList': 'true', 'tbBatch': 'true',
            'tlanes': 'true', 'actQuery': 'true',
            'scenarios': 'mixed-200k'})
        time.sleep(20)
        rid, cc = wait_run('ab-paired.yml', now)
        print(f'CONSULT run {rid}: {cc}')
        job_logs(rid)
