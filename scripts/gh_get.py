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
    # artifact/log endpoints answer 302 -> a signed external URL; the
    # Bearer header must NOT be re-sent there (401). Catch the 302,
    # take Location, GET it without auth.
    opener = urllib.request.build_opener(_NoRedirect)
    try:
        opener.open(req, timeout=300)
        raise SystemExit('expected a 302, got a direct 200')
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
