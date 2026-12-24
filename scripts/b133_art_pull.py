#!/usr/bin/env python3
"""b133 artifact puller: extracts the server.log files (and the JFR set
listing) from an ab-paired-results artifact into work/b130/.

Usage: b130_art_pull.py <artifact_id>
"""
import io, os, re, sys, urllib.request, zipfile

REPO = 'PLANETA9091/c-entities'
DEST = '/home/z/my-project/work/b133flight'


def token():
    m = re.search(r'https://[^:@/]+:([^@]+)@github.com',
                  open('/home/z/my-project/c-entities/.git/config').read())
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
        base = os.path.basename(i.filename)
        if (base == 'server.log' or base.endswith('.jfr')
                or (base == 'baseline.json' and '/results/' in i.filename)):
            leg = i.filename.split('/')[0]
            dest = os.path.join(DEST,
                                f"{leg}_results_{base}" if base == 'baseline.json'
                                else f"{leg}_{base}")
            with open(dest, 'wb') as f:
                f.write(zf.open(i).read())
            n += 1
            print('  ', dest, i.file_size)
    print('extracted:', n)


if __name__ == '__main__':
    main()
