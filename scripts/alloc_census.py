#!/usr/bin/env python3
"""Allocation census: aggregate jdk.ObjectAllocationSample from a jfr recording.

Usage: alloc_census.py <rec.jfr> [--top N]

Buckets sampled allocations by class x stack-signature (top 4 frames) so the
allocation-rate diet rungs get their exact sources.
"""
import subprocess, sys, re, os
from collections import Counter, defaultdict

JFR_BIN = os.environ.get("JFR_BIN", "jfr")


def main():
    jfr = sys.argv[1]
    topn = int(sys.argv[sys.argv.index("--top") + 1]) if "--top" in sys.argv else 30
    proc = subprocess.run([JFR_BIN, "print", "--events", "jdk.ObjectAllocationSample", jfr],
                          capture_output=True, text=True)
    if proc.returncode != 0:
        raise RuntimeError(proc.stderr[:400])
    out = proc.stdout
    # events: objectClass = Class (name = ...), weight = ..., stackTrace = [...]
    by_class = Counter()
    by_site = Counter()
    by_thread = Counter()
    total_weight = 0
    n_events = 0
    cur = {}
    in_frames = False
    frames = []
    thread = None
    for line in out.splitlines():
        s = line.strip()
        m = re.match(r'objectClass = ([\w$\[\].]+)\b', s)
        if m:
            cur['cls'] = m.group(1)
            continue
        m = re.match(r'weight = ([\d.]+) (MB|KB|GB)', s)
        if m:
            mult = {'KB': 1e3, 'MB': 1e6, 'GB': 1e9}[m.group(2)]
            cur['w'] = float(m.group(1)) * mult
            continue
        m = re.match(r'eventThread = "([^"]+)"', s)
        if m:
            thread = m.group(1)
            continue
        if s == "stackTrace = [":
            in_frames = True
            frames = []
            continue
        if in_frames:
            if s == "]":
                in_frames = False
                if cur.get('cls') and cur.get('w'):
                    w = cur['w']
                    total_weight += w
                    n_events += 1
                    by_class[cur['cls']] += w
                    by_thread[thread] += w
                    key = cur['cls'] + "  <-  " + " <- ".join(frames[:3])
                    by_site[key] += w
                cur = {}
                frames = []
            elif re.match(r"^[\w$.]+\.[\w$<>]+\(", s):
                frames.append(re.sub(r" line: \d+$", "", s))
    print(f"events={n_events} total_weight={total_weight/1e6:.1f} MB sampled")
    print("\n== top classes by sampled weight ==")
    for c, w in by_class.most_common(topn):
        print(f"{w/1e6:9.2f} MB  {c}")
    print("\n== top allocation sites (class <- 3 frames) ==")
    for k, w in by_site.most_common(topn):
        print(f"{w/1e6:9.2f} MB  {k}")
    print("\n== by thread ==")
    for t, w in by_thread.most_common(8):
        print(f"{w/1e6:9.2f} MB  {t}")


if __name__ == "__main__":
    main()
