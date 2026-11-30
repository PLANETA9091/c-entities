#!/usr/bin/env python3
"""Selective extractor for a GitHub Actions artifact zip via HTTP range reads.
Usage:
  art_pull.py list                    -> list zip entries (name, size)
  art_pull.py extract <name> [<name>] -> extract members to /tmp/art/
"""
import io, os, re, sys, zipfile, subprocess, urllib.request

ENV = '/home/z/my-project/.env'
REPO = 'PLANETA9091/c-entities'
DEST = os.environ.get('ART_DEST', '/tmp/art')

def token():
    try:
        with open('/home/z/my-project/.git-credentials') as f:
            for line in f:
                m = re.match(r'https://[^:@/]+:([^@]+)@github\.com', line)
                if m:
                    return m.group(1)
    except FileNotFoundError:
        pass
    with open(ENV) as f:
        for line in f:
            m = re.match(r'GITHUB_TOKEN=(\S+)', line)
            if m:
                return m.group(1)
    raise SystemExit('no token')

class HTTPFile(io.RawIOBase):
    def __init__(self, url):
        self.url = url
        self.pos = 0
        self._size = None
        self.bytes_fetched = 0
    def seekable(self): return True
    def readable(self): return True
    def tell(self): return self.pos
    def seek(self, off, whence=0):
        if whence == 0: self.pos = off
        elif whence == 1: self.pos += off
        elif whence == 2: self.pos = self.size() + off
        return self.pos
    def size(self):
        if self._size is None:
            req = urllib.request.Request(self.url, headers={'Range': 'bytes=0-0'})
            with urllib.request.urlopen(req) as r:
                cr = r.headers.get('Content-Range', '')
            self._size = int(cr.rsplit('/', 1)[1])
        return self._size
    def read(self, n=-1):
        if n is None or n < 0:
            n = self.size() - self.pos
        if n <= 0:
            return b''
        end = min(self.pos + n, self.size()) - 1
        req = urllib.request.Request(self.url, headers={'Range': f'bytes={self.pos}-{end}'})
        with urllib.request.urlopen(req) as r:
            data = r.read()
        self.pos += len(data)
        self.bytes_fetched += len(data)
        return data

def open_artifact(art_id):
    tok = token()
    api = f'https://api.github.com/repos/{REPO}/actions/artifacts/{art_id}/zip'
    out = subprocess.run(
        ['curl', '-s', '-o', '/dev/null', '-w', '%{redirect_url}',
         '-H', f'Authorization: Bearer {tok}', api],
        capture_output=True, text=True).stdout.strip()
    if not out.startswith('http'):
        raise SystemExit(f'no redirect url: {out!r}')
    return zipfile.ZipFile(HTTPFile(out))

def main():
    art_id = sys.argv[1]
    cmd = sys.argv[2]
    zf = open_artifact(art_id)
    infos = zf.infolist()
    if cmd == 'list':
        total_c = sum(i.compress_size for i in infos)
        print(f'entries={len(infos)} compressed={total_c}')
        for i in infos:
            print(f'{i.compress_size:>12} {i.file_size:>12} {i.filename}')
        return
    if cmd == 'extract':
        os.makedirs(DEST, exist_ok=True)
        names = set(sys.argv[3:])
        picked = [i for i in infos if i.filename in names]
        if len(picked) != len(names):
            have = {i.filename for i in infos}
            raise SystemExit(f'missing members: {sorted(names - have)}')
        for i in picked:
            dest = os.path.join(DEST, i.filename.replace('/', '_'))
            with zf.open(i) as src, open(dest, 'wb') as dst:
                while True:
                    chunk = src.read(1 << 20)
                    if not chunk:
                        break
                    dst.write(chunk)
            print(f'extracted {dest} {os.path.getsize(dest)}')
        print(f'fetched_bytes_total={zf.fp.bytes_fetched}')

if __name__ == '__main__':
    main()
