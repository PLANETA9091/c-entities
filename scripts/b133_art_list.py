#!/usr/bin/env python3
"""b133 helper: list artifacts of an ab-paired run (id) with sizes/expiry."""
import json, re, sys, urllib.request

REPO = 'PLANETA9091/c-entities'
ENV = '/home/z/my-project/c-entities/.git/config'


def token():
    m = re.search(r'https://[^:@/]+:([^@]+)@github.com', open(ENV).read())
    if m:
        return m.group(1)
    raise SystemExit('no token')


def api(url):
    req = urllib.request.Request(url, headers={
        'Authorization': f'Bearer {token()}',
        'Accept': 'application/vnd.github+json'})
    return urllib.request.urlopen(req, timeout=120)


run_id = sys.argv[1]
d = json.load(api(
    f'https://api.github.com/repos/{REPO}/actions/runs/{run_id}/artifacts'))
for a in d.get('artifacts', []):
    print(f"{a['id']}  {a['name']}  {a['size_in_bytes']} bytes  "
          f"expired={a['expired']}")
