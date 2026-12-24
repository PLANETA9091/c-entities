#!/usr/bin/env python3
"""b127 THE QUIET-GC COMPACTOR — the pause census (the form (c) read).

The b124 census quantified the collector pauses per flight window
(ON: 98 pauses / 3017.7 ms, p50 38.2, max 69.3). The form (c) target is
the SAVE-BURST segment: the shutdown save (stopServer -> saveAllChunks)
clusters its chunk-serialization allocations into the recording tail on
BOTH legs (baseline.json -> +40 ticks -> Bukkit::shutdown -> stopServer ->
save -> JVM exit -> the JFR dump-on-exit). The form (c) compacts the heap
BEFORE that burst (the save-funnel gate) — the census reads:

  - WHOLE: every STW pause in the recording (the b124 shape re-read).
  - TAIL:  the last TAIL_SECONDS seconds — the shutdown region on every
    leg (marker-free segmentation: both legs take the identical path).
  - SYSTEM-GC: the cause="System.gc()" pauses — the gate's own
    compaction (the platform rebind witness; ON leg only).
  - POST-GC (tail): the tail pauses AFTER the first System.gc() pause —
    the post-compaction burst — compared against the OFF leg's tail
    (the honest same-flight A/B).

Usage: b127_qgc_census.py <rec.jfr> [<rec2.jfr> ...]
Env:   CE127_JDK (default: the JDK on PATH), CE127_TAIL_S (default 90)
"""
import os
import re
import subprocess
import sys

TAIL_S = float(os.environ.get("CE127_TAIL_S", "90"))
JDK = os.environ.get("CE127_JDK", "")
JFR_BIN = os.path.join(JDK, "bin", "jfr") if JDK else "jfr"


def time_to_s(hms):
    h, m, rest = hms.split(":")
    return int(h) * 3600 + int(m) * 60 + float(rest)


def parse(jfr):
    out = subprocess.run(
        [JFR_BIN, "print", "--events", "jdk.GCPhasePause,jdk.GarbageCollection", jfr],
        capture_output=True, text=True, check=True,
    ).stdout
    pauses, gcs = [], []
    for blk in re.split(r"(?=jdk\.(?:GCPhasePause|GarbageCollection) \{)", out):
        m = re.match(r"jdk\.(GCPhasePause|GarbageCollection) \{", blk)
        if not m:
            continue
        kind = m.group(1)
        st = re.search(r"startTime = (\d+:\d+:[\d.]+)", blk)
        if not st:
            continue
        t = time_to_s(st.group(1))
        if kind == "GCPhasePause":
            d = re.search(r"duration = ([\d.]+) (ms|s|us|ns)", blk)
            if not d:
                continue
            mul = {"s": 1e3, "ms": 1.0, "us": 1e-3, "ns": 1e-6}[d.group(2)]
            pauses.append((t, float(d.group(1)) * mul))
        else:
            cause = re.search(r'cause = "([^"]*)"', blk)
            gcs.append((t, cause.group(1) if cause else "?"))
    if not pauses:
        return None
    t0 = min(t for t, _ in pauses)
    rel = [(t - t0, d) for t, d in pauses]
    return rel, gcs


def stats(vals):
    if not vals:
        return dict(n=0, sum=0.0, p50=0.0, p90=0.0, mx=0.0)
    s = sorted(vals)
    n = len(s)

    def pct(p):
        return s[min(n - 1, int(round(p / 100.0 * (n - 1))))]

    return dict(n=n, sum=round(sum(s), 1), p50=round(pct(50), 1),
                p90=round(pct(90), 1), mx=round(s[-1], 1))


def fmt(tag, st):
    return (f"{tag}: n={st['n']} sum={st['sum']}ms p50={st['p50']} "
            f"p90={st['p90']} max={st['mx']}")


def census(jfr):
    parsed = parse(jfr)
    print(f"== {jfr} ==")
    if not parsed:
        print("NO GCPhasePause events")
        return
    rel, gcs = parsed
    horizon = max(t for t, _ in rel)
    st_all = stats([d for _, d in rel])
    print("  " + fmt("WHOLE ", st_all))
    tail = [(t, d) for t, d in rel if t >= horizon - TAIL_S]
    st_tail = stats([d for _, d in tail])
    print(f"  {fmt('TAIL%.0fs' % TAIL_S, st_tail)} (window rel=[%.0f..%.0f]s)"
          % (tail[0][0] if tail else -1, horizon))
    # cause table (GarbageCollection events bracket the pauses)
    causes = {}
    for _, c in gcs:
        causes[c] = causes.get(c, 0) + 1
    top = sorted(causes.items(), key=lambda kv: -kv[1])[:6]
    print("  causes: " + ", ".join(f"{k}={v}" for k, v in top))
    sysgc = [t for t, c in gcs if "System.gc()" in c]
    print(f"  system-gc pauses: n={len(sysgc)} at rel="
          + ",".join(f"{t:.1f}s" for t in sysgc[:8]))
    if sysgc:
        post = [d for t, d in tail if t > sysgc[0]]
        st_post = stats(post)
        print("  POST-GC(tail after the gate compaction): "
              + fmt("", st_post))
        pre = [d for t, d in tail if t <= sysgc[0]]
        print("  PRE-GC (tail before the gate): " + fmt("", stats(pre)))


def main():
    args = sys.argv[1:]
    if not args:
        print(__doc__)
        sys.exit(2)
    for j in args:
        try:
            census(j)
        except subprocess.CalledProcessError as e:
            print(f"== {j} == jfr print failed rc={e.returncode}")
            sys.stderr.write(e.stderr[-500:] if e.stderr else "")


if __name__ == "__main__":
    main()
