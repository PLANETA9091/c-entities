#!/usr/bin/env python3
"""Pull job logs for a workflow run. Usage: pull_run_logs.py <run_id> <outdir> <tag>"""
import json, os, re, sys, urllib.request

ENV = '/home/z/my-project/.git-credentials'
REPO = 'PLANETA9091/c-entities'

def token():
    # .git-credentials is the canonical store (the .env path was blanked by
    # the platform); format: https://user:token@github.com/...
    with open(ENV) as f:
        m = re.match(r'https://[^:@/]+:([^@]+)@github\.com', f.read().strip())
    if m:
        return m.group(1)
    raise SystemExit('no token in .git-credentials')

def api(path):
    req = urllib.request.Request(
        f'https://api.github.com/repos/{REPO}/{path}',
        headers={'Authorization': f'Bearer {token()}',
                 'Accept': 'application/vnd.github+json'})
    return urllib.request.urlopen(req)


class _NoRedirect(urllib.request.HTTPRedirectHandler):
    def redirect_request(self, req, fp, code, msg, headers, newurl):
        return None  # surface the 302 to the caller


def api_follow_log(path):
    """The jobs/{id}/logs endpoint answers 302 -> a signed
    logs.githubusercontent.com URL. Re-sending our Bearer header there
    yields 401, so: catch the 302, take Location, GET it WITHOUT auth."""
    req = urllib.request.Request(
        f'https://api.github.com/repos/{REPO}/{path}',
        headers={'Authorization': f'Bearer {token()}',
                 'Accept': 'application/vnd.github+json'})
    opener = urllib.request.build_opener(_NoRedirect)
    try:
        opener.open(req, timeout=300)
        raise SystemExit('expected a 302, got a direct 200')
    except urllib.error.HTTPError as e:
        if e.code not in (301, 302, 303, 307):
            raise
        loc = e.headers['Location']
    return urllib.request.urlopen(urllib.request.Request(loc), timeout=300)

run_id, outdir, tag = sys.argv[1], sys.argv[2], sys.argv[3]
os.makedirs(outdir, exist_ok=True)
jobs = json.loads(api(f'actions/runs/{run_id}/jobs').read())['jobs']
for j in jobs:
    data = api_follow_log(f'actions/jobs/{j["id"]}/logs').read()
    name = f'{tag}-{j["name"].replace(" ", "_").replace("/", "_")}.log'
    with open(os.path.join(outdir, name), 'wb') as f:
        f.write(data)
    print(name, len(data))
