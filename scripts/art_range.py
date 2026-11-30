#!/usr/bin/env python3
"""Selective extractor for a GitHub Actions artifact zip via HTTP Range on
the signed URL (zip ~6GB, box has <5GB free; fetch only the tail central
directory + the members needed). The streaming writer's stored offsets can
lie, so: locate the PK\x01\x02 entry run inside the fetched tail, walk it
self-describingly, and auto-correct each local header offset by scanning
around the claimed position for the matching PK\x03\x04.

Usage:
  art_range.py <artifact_id> <dest_dir> <suffix1> [suffix2 ...]
  art_range.py <artifact_id> --list"""
import re
import struct
import sys
import urllib.request
import urllib.error
import zlib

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
        return None


def signed_url(art_id):
    req = urllib.request.Request(
        f'https://api.github.com/repos/{REPO}/actions/artifacts/{art_id}/zip',
        headers={'Authorization': f'Bearer {token()}',
                 'Accept': 'application/vnd.github+json'})
    opener = urllib.request.build_opener(_NoRedirect)
    try:
        opener.open(req, timeout=120)
        raise SystemExit('expected 302, got direct 200')
    except urllib.error.HTTPError as e:
        if e.code not in (301, 302, 303, 307):
            raise
        return e.headers['Location']


URL = None


def fetch_range(start, end, tries=4):
    """Fetch [start, end] with retries and exact-length verification: the
    serving layer intermittently returns short/garbage bodies (the very
    first pull got 'blob does not exist'), which once silently poisoned a
    whole extraction run."""
    want = end - start + 1
    for t in range(tries):
        try:
            req = urllib.request.Request(
                URL, headers={'Range': f'bytes={start}-{end}'})
            with urllib.request.urlopen(req, timeout=600) as r:
                data = r.read()
            if len(data) == want:
                return data
            print(f'  [range {start}-{end}] short body {len(data)}/{want}, retry')
        except urllib.error.HTTPError as e:
            print(f'  [range {start}-{end}] HTTP {e.code}, retry')
        except Exception as e:
            print(f'  [range {start}-{end}] {e!r}, retry')
        import time
        time.sleep(3 * (t + 1))
    raise SystemExit(f'range {start}-{end} unusable after {tries} tries')


def total_size():
    req = urllib.request.Request(URL, headers={'Range': 'bytes=0-0'})
    with urllib.request.urlopen(req, timeout=120) as r:
        cr = r.headers.get('Content-Range', '')
        m = re.search(r'/(\d+)$', cr)
        if not m:
            raise SystemExit(f'no Content-Range: {cr}')
        return int(m.group(1))


def zip64_extra(data, f):
    """ZIP64 extended info (extra id 0x0001): fills 0xFFFFFFFF fields in
    order uncomp, comp, local_offset."""
    pos = 0
    while pos + 4 <= len(data):
        eid, sz = struct.unpack('<HH', data[pos:pos + 4])
        if eid == 0x0001:
            body, bp = data[pos + 4:pos + 4 + sz], 0
            for key in ('uncomp', 'comp', 'loff'):
                if f.get(key) == 0xFFFFFFFF and bp + 8 <= len(body):
                    f[key] = struct.unpack('<Q', body[bp:bp + 8])[0]
                    bp += 8
        pos += 4 + sz


def parse_cd(buf, base):
    """Walk the run of consecutive central-directory entries starting at the
    first PK\x01\x02 in buf. Returns (entries, next_run_start_candidates)."""
    entries = []
    pos = buf.find(b'PK\x01\x02')
    while pos >= 0 and pos + 46 <= len(buf):
        try:
            (sig, vmade, vneed, flags, method, mt, md, crc,
             comp, uncomp, nlen, elen, clen, dsk, iattr, eattr,
             loff) = struct.unpack('<IHHHHHHIIIHHHHHII', buf[pos:pos + 46])
        except struct.error:
            break
        if sig != 0x02014b50:
            break
        name = buf[pos + 46:pos + 46 + nlen].decode('utf-8', 'replace')
        extra = buf[pos + 46 + nlen:pos + 46 + nlen + elen]
        f = {'uncomp': uncomp, 'comp': comp, 'loff': loff}
        if 0xFFFFFFFF in (uncomp, comp, loff):
            zip64_extra(extra, f)
        entries.append({'name': name, 'method': method, 'flags': flags,
                        'comp': f['comp'], 'uncomp': f['uncomp'],
                        'loff': f['loff']})
        nxt = pos + 46 + nlen + elen + clen
        if buf[nxt:nxt + 4] != b'PK\x01\x02':
            break
        pos = nxt
    return entries


def find_local(buf, base, want):
    """Find a PK\x03\x04 local header in buf whose name matches `want`;
    return absolute data-start offset. False sigs inside compressed data
    are skipped (guarded parse; they can be truncated by the window)."""
    pos = buf.find(b'PK\x03\x04')
    while pos >= 0:
        if pos + 46 > len(buf):  # truncated candidate: not a real header
            pos = buf.find(b'PK\x03\x04', pos + 4)
            continue
        try:
            ver, flg, meth, mt, md = struct.unpack('<HHHHH',
                                                   buf[pos + 4:pos + 14])
            nlen, elen = struct.unpack('<HH', buf[pos + 26:pos + 30])
        except struct.error:
            pos = buf.find(b'PK\x03\x04', pos + 4)
            continue
        if pos + 30 + nlen + elen > len(buf):
            pos = buf.find(b'PK\x03\x04', pos + 4)
            continue
        name = buf[pos + 30:pos + 30 + nlen].decode('utf-8', 'replace')
        if name == want:
            return base + pos + 30 + nlen + elen
        pos = buf.find(b'PK\x03\x04', pos + 4)
    return None


def main():
    global URL
    art_id = sys.argv[1]
    listing = '--list' in sys.argv[2:]
    dest = None if listing else sys.argv[2]
    suffixes = [a for a in sys.argv[2:] if not a.startswith('--') and a != dest]
    URL = signed_url(art_id)
    size = total_size()
    print(f'signed ok, zip size {size / 1e9:.2f} GB')

    TAIL = 2 * 1024 * 1024
    base = max(0, size - TAIL)
    tail = fetch_range(base, size - 1)
    entries = parse_cd(tail, base)
    print(f'CD run parsed: {len(entries)} entries (from tail @{base})')
    if not entries:
        raise SystemExit('no CD entries found in tail')

    if listing:
        for e in entries:
            print(f"  {e['comp']:>12} -> {e['uncomp']:>12}  {e['name']}")
        return

    import os
    os.makedirs(dest, exist_ok=True)
    got = 0
    delta = None  # actual - claimed local offset correction
    for e in entries:
        if not any(e['name'].endswith(s) for s in suffixes):
            continue
        loff = e['loff']
        win = fetch_range(max(0, loff - 4096), loff + 1023)
        ds = find_local(win, max(0, loff - 4096), e['name'])
        if ds is None:
            w2 = fetch_range(max(0, loff - 262144), min(size - 1, loff + 262143))
            ds = find_local(w2, max(0, loff - 262144), e['name'])
        if ds is None:
            print(f'SKIP (local header not found) {e["name"]}')
            continue
        comp = fetch_range(ds, ds + e['comp'] - 1)
        if e['method'] == 8:
            raw = zlib.decompress(comp, -15)
        elif e['method'] == 0:
            raw = comp
        else:
            print(f'SKIP (method {e["method"]}) {e["name"]}')
            continue
        out = os.path.join(dest, e['name'].replace('/', '_'))
        with open(out, 'wb') as fh:
            fh.write(raw)
        got += 1
        print(f'  {e["name"]} -> {out} ({len(raw) / 1e6:.1f} MB)')
    print(f'extracted {got} members into {dest}')


if __name__ == '__main__':
    main()
