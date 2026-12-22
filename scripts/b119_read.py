#!/usr/bin/env python3
"""b119 results reader: the gate tables + the belts + the quantiles from
the completed ab-paired runs. Usage: b119_read.py <run_id> [<run_id>...]"""
import json, re, sys, zipfile, urllib.request, io

tok = open('/home/z/my-project/.git-credentials').read()
tok = re.match(r'https://[^:@/]+:([^@]+)@github.com', tok).group(1)
H = {'Authorization': f'Bearer {tok}', 'Accept': 'application/vnd.github+json'}

def api(url):
    return urllib.request.urlopen(urllib.request.Request(url, headers=H), timeout=120)

for rid in sys.argv[1:]:
    rid = int(rid)
    d = json.load(api(f'https://api.github.com/repos/PLANETA9091/c-entities/actions/runs/{rid}'))
    print(f"=== run {rid} {d['name']} sha {d['head_sha'][:8]} -> {d['conclusion']}")
    jobs = json.load(api(f'https://api.github.com/repos/PLANETA9091/c-entities/actions/runs/{rid}/jobs'))
    for j in jobs.get('jobs', []):
        if j['conclusion'] != 'success':
            print(f"  job {j['name']}: {j['conclusion']}")
    # the gate + the belt from the job logs
    for j in jobs.get('jobs', []):
        try:
            log = api(j['logs_url']).read().decode('utf-8', 'replace')
        except Exception:
            continue
        for ln in log.splitlines():
            if 'AB-PAIRED-GATE' in ln or 'med-off' in ln or 'mixed-200k ' in ln and 'PASS' in ln:
                print('  GATE:', ln.split('Z ', 1)[-1][:160])
        for m in re.finditer(r'(tcf|sem|aq|nia|wf|tc)=[0-9/]+/[a-zA-Z]+', log):
            pass
        # the last hooks@ belt line of the ON leg
        belts = re.findall(r'hooks@[^\n]*', log)
        if belts:
            print('  BELT(tail):', belts[-1][:600])
        break
    # the artifact baseline.json
    arts = json.load(api(f'https://api.github.com/repos/PLANETA9091/c-entities/actions/runs/{rid}/artifacts'))
    for a in arts.get('artifacts', []):
        if a['name'] == 'ab-paired-results':
            zbytes = api(f"https://api.github.com/repos/PLANETA9091/c-entities/actions/artifacts/{a['id']}/zip").read()
            z = zipfile.ZipFile(io.BytesIO(zbytes))
            for n in z.namelist():
                if 'baseline.json' in n and n.endswith('abp-r1-mixed-200k-on/results/baseline.json'):
                    d2 = json.loads(z.read(n))
                    print('  MSPT:', {k: round(v, 3) for k, v in d2['mspt'].items()})
                    print('  spawns:', d2['spawned'])
                    break
            break
