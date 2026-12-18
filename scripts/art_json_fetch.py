#!/usr/bin/env python3
"""Fetch baseline.json (both legs) from a huge GitHub Actions artifact zip
via HTTP range requests against the signed blob URL, without downloading
the whole archive. Parses the zip central directory (EOCD + records),
range-fetches the local headers + compressed bytes of the two targets,
inflates them locally."""
import io, json, struct, subprocess, sys, urllib.request, zlib

ART = sys.argv[1]          # artifact numeric id
TOKEN = sys.argv[2]
OUT = sys.argv[3]          # output dir

req = urllib.request.Request(
    f"https://api.github.com/repos/PLANETA9091/c-entities/actions/artifacts/{ART}/zip",
    headers={"Authorization": f"Bearer {TOKEN}"})
class NoRedirect(urllib.request.HTTPRedirectHandler):
    def redirect_request(self, *a, **k):
        return None
op = urllib.request.build_opener(NoRedirect)
try:
    op.open(req)
    url = None
except urllib.error.HTTPError as e:
    url = e.headers.get("Location")
assert url, "no redirect location"

class RangedFile:
    def __init__(self, art):
        self.art = art
        self.url = self._issue()
        r = urllib.request.Request(self.url, headers={"Range": "bytes=0-0"})
        with urllib.request.urlopen(r) as resp:
            self.size = int(resp.headers["Content-Range"].split("/")[-1])
    def _issue(self):
        req = urllib.request.Request(
            f"https://api.github.com/repos/PLANETA9091/c-entities/actions/artifacts/{self.art}/zip",
            headers={"Authorization": f"Bearer {TOKEN}"})
        class NoRedirect(urllib.request.HTTPRedirectHandler):
            def redirect_request(self, *a, **k):
                return None
        op = urllib.request.build_opener(NoRedirect)
        try:
            op.open(req)
            raise SystemExit("no redirect")
        except urllib.error.HTTPError as e:
            return e.headers.get("Location")
    def read_range(self, a, b):
        import time
        for attempt in range(6):
            url = self.url if attempt == 0 else self._issue()
            self.url = url  # a fresh signed URL beats the SAS expiry
            try:
                r = urllib.request.Request(url, headers={"Range": f"bytes={a}-{b}"})
                with urllib.request.urlopen(r, timeout=30) as resp:
                    return resp.read()
            except Exception as e:
                print("  range retry", attempt, a, b, e, flush=True)
                time.sleep(2)
        raise SystemExit("range failed")

f = RangedFile(ART)
print("blob size:", f.size)

# EOCD: prefer the zip64 record (the >4GB archive), fall back to classic
tail = f.read_range(max(0, f.size - 65536), f.size - 1)
n_total = cd_size = cd_off = None
i = tail.rfind(b"PK\x06\x06")  # zip64 EOCD
if i >= 0:
    # sig(4) + size(8) + vmade(2) + vneed(2) + disk(4) + cddisk(4) +
    # entries_disk(8) + entries_total(8) + cdsize(8) + cdoff(8)
    n_total, cd_size, cd_off = struct.unpack("<QQQ", tail[i + 32:i + 56])
    print("zip64 EOCD")
else:
    i = tail.rfind(b"PK\x05\x06")
    assert i >= 0, "no EOCD"
    n_total, cd_size, cd_off = struct.unpack("<HII", tail[i + 10:i + 20])
print("entries:", n_total, "cd size:", cd_size, "cd off:", cd_off)

cd = f.read_range(cd_off, cd_off + cd_size - 1)
pos = 0
entries = {}
while pos < len(cd) and cd[pos:pos + 4] == b"PK\x01\x02":
    (ver, vneed, flags, method, mtime, mdate, crc, csize, usize,
     nlen, elen, clen, disk, iattr, eattr, lho) = struct.unpack("<HHHHHHIIIHHHHHII", cd[pos + 4:pos + 46])
    name = cd[pos + 46:pos + 46 + nlen].decode()
    extra = cd[pos + 46 + nlen:pos + 46 + nlen + elen]
    # zip64 extra (the >4GB archive): parse the uncompressed/compressed/local-offset
    if b"\x01\x01" in extra and (usize == 0xFFFFFFFF or csize == 0xFFFFFFFF or lho == 0xFFFFFFFF):
        epos = 0
        while epos + 4 <= len(extra):
            eid, esz = struct.unpack("<HH", extra[epos:epos + 4])
            body = extra[epos + 4:epos + 4 + esz]
            if eid == 1:
                bp = 0
                if usize == 0xFFFFFFFF:
                    usize = struct.unpack("<Q", body[bp:bp + 8])[0]; bp += 8
                if csize == 0xFFFFFFFF:
                    csize = struct.unpack("<Q", body[bp:bp + 8])[0]; bp += 8
                if lho == 0xFFFFFFFF:
                    lho = struct.unpack("<Q", body[bp:bp + 8])[0]; bp += 8
            epos += 4 + esz
    entries[name] = (method, csize, usize, lho)
    pos += 46 + nlen + elen + clen

for name, (method, csize, usize, lho) in entries.items():
    if name.endswith("baseline.json") and "-on" in name:
        print("FOUND:", name, csize, "->", usize)
        # the local header: 30 bytes + name + extra; the local extra may
        # differ from the central one — re-parse it.
        lh = f.read_range(lho, lho + 29)
        _, _, _, m, _, _, _, cs, us, nl, el = struct.unpack("<IHHHHHIIIHH", lh)
        lhex = f.read_range(lho + 30 + nl, lho + 30 + nl + el - 1)
        # zip64 in the local extra
        if cs == 0xFFFFFFFF or us == 0xFFFFFFFF:
            epos = 0
            while epos + 4 <= len(lhex):
                eid, esz = struct.unpack("<HH", lhex[epos:epos + 4])
                body = lhex[epos + 4:epos + 4 + esz]
                if eid == 1:
                    bp = 0
                    if us == 0xFFFFFFFF:
                        us = struct.unpack("<Q", body[bp:bp + 8])[0]; bp += 8
                    if cs == 0xFFFFFFFF:
                        cs = struct.unpack("<Q", body[bp:bp + 8])[0]; bp += 8
                epos += 4 + esz
        data = f.read_range(lho + 30 + nl + el, lho + 30 + nl + el + csize - 1)
        if method == 0:
            raw = data
        elif method == 8:
            raw = zlib.decompress(data, -15)
        else:
            raise SystemExit(f"method {method} unsupported")
        assert len(raw) == us, (len(raw), us)
        safe = name.replace("/", "_")
        open(f"{OUT}/{safe}", "wb").write(raw)
        d = json.loads(raw)
        ms = d.get("mspt", {})
        print(" ", {k: round(ms[k], 2) for k in ("mean", "p50", "p90", "p95", "p99", "max") if k in ms},
              "ticks:", d.get("ticks"), "entities:", d.get("entities"),
              "items:", d.get("items"))
print("DONE")
