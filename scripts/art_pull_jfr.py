#!/usr/bin/env python3
"""Pull the ab-paired-results artifact (id argv[1]) into DEST, extract ONLY
rec.jfr / *.jfr + baseline jsons (the 480MB artifact is mostly server logs)."""
import io, os, re, sys, zipfile, urllib.request

ENV = '/home/z/my-project/.git-credentials'
REPO = 'PLANETA9091/c-entities'
DEST = '/home/z/my-project/work/art'


def token():
    with open(ENV) as f:
        m = re.match(r'https://[^:@/]+:([^@]+)@github\.com', f.read().strip())
    if m:
        return m.group(1)
    raise SystemExit('no token')


class NoAuthRedirect(urllib.request.HTTPRedirectHandler):
    def redirect_request(self, req, fp, code, msg, headers, newurl):
        return urllib.request.Request(
            newurl, headers={k: v for k, v in req.headers.items()
                             if k.lower() != 'authorization'})


def main():
    art = sys.argv[1]
    os.makedirs(DEST, exist_ok=True)
    url = f'https://api.github.com/repos/{REPO}/actions/artifacts/{art}/zip'
    req = urllib.request.Request(url, headers={'Authorization': f'Bearer {token()}'})
    opener = urllib.request.build_opener(NoAuthRedirect)
    r = opener.open(req, timeout=1800)
    data = r.read()
    print('zip bytes:', len(data))
    z = zipfile.ZipFile(io.BytesIO(data))
    for n in z.namelist():
        base = os.path.basename(n)
        leg = 'off' if 'off' in n else ('on' if 'on' in n else '')
        if base.endswith('.jfr') or 'baseline' in base:
            out = os.path.join(DEST, f'{leg}_{base}')
            if not os.path.exists(out):
                with open(out, 'wb') as f:
                    f.write(z.read(n))
                print('extracted:', n, '->', out, os.path.getsize(out))
    print('done')


if __name__ == '__main__':
    main()
