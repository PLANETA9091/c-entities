#!/usr/bin/env python3
"""Pull the ab-paired results artifact and extract the per-leg baseline
jsons into /home/z/my-project/work/art/ (redirect-safe: the Authorization
header is dropped on the 302 to the signed blob store)."""
import io, os, re, sys, zipfile, urllib.request

ENV = '/home/z/my-project/.env'
REPO = 'PLANETA9091/c-entities'
DEST = '/home/z/my-project/work/art'


def token():
    for line in open(ENV):
        m = re.match(r'GITHUB_TOKEN=(\S+)', line)
        if m:
            return m.group(1)
    # the .env fallback (the b130 era): the git-config embedded token —
    # the same source the dispatchers read (b129/b130 dispatch form).
    m = re.search(r'https://[^:@/]+:([^@]+)@github.com',
                  open('/home/z/my-project/c-entities/.git/config').read())
    if m:
        return m.group(1)
    raise SystemExit('no GITHUB_TOKEN')


class NoAuthRedirect(urllib.request.HTTPRedirectHandler):
    def redirect_request(self, req, fp, code, msg, headers, newurl):
        return urllib.request.Request(
            newurl, headers={k: v for k, v in req.headers.items()
                             if k.lower() != 'authorization'})


def main():
    art = sys.argv[1] if len(sys.argv) > 1 else '15260894334'
    tok = token()
    url = f'https://api.github.com/repos/{REPO}/actions/artifacts/{art}/zip'
    opener = urllib.request.build_opener(NoAuthRedirect)
    with opener.open(urllib.request.Request(
            url, headers={'Authorization': f'Bearer {tok}'})) as r:
        data = r.read()
    print('zip bytes:', len(data))
    os.makedirs(DEST, exist_ok=True)
    zf = zipfile.ZipFile(io.BytesIO(data))
    n = 0
    for i in zf.infolist():
        if i.filename.endswith('_results_baseline.json'):
            dest = os.path.join(DEST, os.path.basename(i.filename))
            with open(dest, 'wb') as f:
                f.write(zf.open(i).read())
            n += 1
    print('baseline jsons extracted:', n)


if __name__ == '__main__':
    main()
