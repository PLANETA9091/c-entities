#!/usr/bin/env python3
"""b134 — the PGFC per-worker skew aggregator (the post-flight read).

Reads the PGFC lines of an ON-leg server.log inside the measure band
(measure-open .. BASELINE-DONE — the b130 anchor lesson: the open..EOF
band re-counts the shutdown-save windows, so the right edge is the
BASELINE-DONE print, not EOF) and prints:
  - the per-worker cpu totals + the skew ratio (max/avg),
  - the ST share, the window count.
The band is [measure-open .. BASELINE-DONE] (the b130 anchor lesson: the
open..EOF band re-counts the shutdown-save windows; the fill/warmup
phases skew the shares — the measure band is the honest read).
The series is the post-flight witness of the r6n rung (CE_R6CORE_N=4):
the 4th worker must appear and the skew (max/avg) must shrink vs the
b133 measure-band baseline (2.26x, w0 9.4% vs w1/w2 21.3%).

Usage: b134_pgfc_skew.py <server.log> [<server.log2> ...]
"""
import re
import sys
from collections import defaultdict


def hms(hms):
    h, m, rest = hms.split(":")
    return int(h) * 3600 + int(m) * 60 + float(rest)


def scan(path):
    open_t = None
    done_t = None
    lines = []
    with open(path, errors="replace") as f:
        for line in f:
            if "PGFC" in line:
                lines.append(line)
            elif "measure window open" in line:
                mt = re.match(r"\[(\d+:\d+:\d+) [A-Z]+\]:", line)
                if mt:
                    open_t = hms(mt.group(1))
            elif "BASELINE-DONE" in line:
                mt = re.match(r"\[(\d+:\d+:\d+) [A-Z]+\]:", line)
                if mt:
                    done_t = hms(mt.group(1))
    agg = defaultdict(float)
    nw = 0
    for line in lines:
        mt = re.match(r"\[(\d+:\d+:\d+) [A-Z]+\]:", line)
        if not mt:
            continue
        t = hms(mt.group(1))
        if open_t is not None and t < open_t - 0.5:
            continue
        if done_t is not None and t > done_t:
            continue
        nw += 1
        for t, c in re.findall(r"(Server thread|ce-r6-w\d+):(\d+)", line):
            agg[t] += int(c)
    print(f"== {path} ==")
    print(f"  PGFC windows in the measure band: {nw}")
    if not nw:
        return
    tot = sum(agg.values())
    wnames = sorted(k for k in agg if k.startswith("ce-r6-w"))
    for t in sorted(agg, key=lambda k: -agg[k]):
        print(f"    {t:14s} {agg[t]/1000:8.1f}s  share "
              f"{100.0*agg[t]/tot if tot else 0:5.1f}%")
    if wnames:
        vals = [agg[w] for w in wnames]
        avg = sum(vals) / len(vals)
        mx = max(vals)
        print(f"  workers={len(wnames)} [{', '.join(wnames)}] "
              f"avg={avg/1000:.1f}s max={mx/1000:.1f}s "
              f"skew max/avg={mx/avg if avg else 0:.2f}x  "
              f"(b133 baseline: 3 workers, 2.26x)")


if __name__ == "__main__":
    for p in sys.argv[1:]:
        scan(p)
        print()
