#!/usr/bin/env python3
"""b132 run waiter: polls the ab-paired run to completion (log to a file)."""
import json, re, sys, time, urllib.request

REPO = 'PLANETA9091/c-entities'
RUN = sys.argv[1]
ENV = '/home/z/my-project/c-entities/.git/config'

def token():
    m = re.search(r'https://[^:@/]+:([^@]+)@github.com', open(ENV).read())
    return m.group(1) if m else None

def api(url):
    req = urllib.request.Request(url, headers={
        'Authorization': f'Bearer {token()}',
        'Accept': 'application/vnd.github+json'})
    return urllib.request.urlopen(req, timeout=120)

while True:
    d = json.load(api(f'https://api.github.com/repos/{REPO}/actions/runs/{RUN}'))
    st, cc = d['status'], d['conclusion']
    print(f'{time.strftime("%H:%M:%S")} status={st} conclusion={cc}',
          flush=True)
    if st == 'completed':
        break
    time.sleep(60)
print('CONCLUSION:', cc)
