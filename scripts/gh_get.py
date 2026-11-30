#!/usr/bin/env python3
"""Generic GitHub API GET. Usage: gh_get.py <api-path> [outfile]
Prints JSON to stdout when no outfile; binary-safe download when given."""
import re, sys, urllib.request

ENV = '/home/z/my-project/.git-credentials'
REPO = 'PLANETA9091/c-entities'

def token():
    with open(ENV) as f:
        m = re.match(r'https://[^:@/]+:([^@]+)@github\.com', f.read().strip())
    if m:
        return m.group(1)
    raise SystemExit('no token')

class _NoRedirect(urllib.request.HTTPRedirectHandler):
    def redirect_request(self, req, fp, code, msg, headers, newurl):
        return None  # surface the 302 to the caller

def fetch(path):
    req = urllib.request.Request(
        f'https://api.github.com/repos/{REPO}/{path}',
        headers={'Authorization': f'Bearer {token()}',
                 'Accept': 'application/vnd.github+json'})
    # JSON endpoints answer 200 directly; artifact/log endpoints answer
    # 302 -> a signed external URL where the Bearer header must NOT be
    # re-sent (401). The no-redirect opener surfaces both cleanly.
    opener = urllib.request.build_opener(_NoRedirect)
    try:
        r = opener.open(req, timeout=300)
        return r  # direct 200 (JSON endpoints)
    except urllib.error.HTTPError as e:
        if e.code not in (301, 302, 303, 307):
            raise
        loc = e.headers['Location']
        return urllib.request.urlopen(urllib.request.Request(loc), timeout=300)

path = sys.argv[1]
out = sys.argv[2] if len(sys.argv) > 2 else None
data = fetch(path).read()
if out:
    with open(out, 'wb') as f:
        f.write(data)
    print(out, len(data))
else:
    print(data.decode())
