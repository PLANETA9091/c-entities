#!/usr/bin/env python3
"""b178 pull: fetch artifacts + key log tails for given run ids (artifact-first
census for queue-178: name the intersects-caller family from the fresh b177
profiles, read the client istuck cohort). Usage: b178_pull.py <run_id>..."""
import json
import os
import re
import sys
import urllib.request

REPO = 'PLANETA9091/c-entities'
CREDS = os.path.expanduser('~/.git-credentials')


def token():
    with open(CREDS) as f:
        raw = f.read().strip()
    m = re.search(r'gh[pousr]_[A-Za-z0-9]{36}', raw)
    if m:
        return m.group(0)
    raise SystemExit('no token in ' + CREDS)


def api(path):
    req = urllib.request.Request(
        f'https://api.github.com/repos/{REPO}/{path}',
        headers={'Authorization': f'Bearer {token()}',
                 'Accept': 'application/vnd.github+json'})
    return urllib.request.urlopen(req)


class _NoRedirect(urllib.request.HTTPRedirectHandler):
    def redirect_request(self, *a, **k):
        return None


def dl_artifact(aid, zpath):
    """Artifact zip = 302 to a signed URL; the Authorization header must NOT
    ride the redirect (401). Manual two-step fetch."""
    url = (f'https://api.github.com/repos/{REPO}'
           f'/actions/artifacts/{aid}/zip')
    req = urllib.request.Request(url, headers={
        'Authorization': f'Bearer {token()}'})
    loc = url
    try:
        urllib.request.build_opener(_NoRedirect).open(req)
    except urllib.error.HTTPError as e:
        loc = e.headers['Location']
    data = urllib.request.urlopen(loc).read()
    open(zpath, 'wb').write(data)


def main(rids):
    for rid in rids:
        r = json.loads(api(f'actions/runs/{rid}').read())
        print(f'== run {rid} {r["name"]} {r["status"]} {r["conclusion"]} '
              f'head={r["head_sha"][:8]}')
        outdir = f'/home/z/my-project/work/b178/art/{rid}'
        os.makedirs(outdir, exist_ok=True)
        arts = json.loads(api(
            f'actions/runs/{rid}/artifacts?per_page=100').read())
        for a in arts.get('artifacts', []):
            z = os.path.join(outdir, a['name'] + '.zip')
            if os.path.exists(z):
                print('have', a['name'], a['size_in_bytes'])
                continue
            dl_artifact(a['id'], z)
            print('pulled', a['name'], os.path.getsize(z))


if __name__ == '__main__':
    main(sys.argv[1:])
