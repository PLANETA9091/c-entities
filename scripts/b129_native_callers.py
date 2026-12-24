#!/usr/bin/env python3
"""b129 — THE NATIVE-RUST CALLERS CENSUS (the queue-171 rank (2)).

Rewrites the Server-thread NativeMethodSample population of the b128
census artifact (run 51590994343, jdk.NativeMethodSample period 20ms)
INTO the caller chains: site <- caller1 <- caller2, period-scaled into
ms per flight window, with the measure-window share (the ticks 568..867
binding of the b128 census). Artifact-first: zero new flights.

The product: the native-Rust diet rank list (the b125 census measured
the ALLOCATIONS, never the native time; the b128 census surfaced the
37.7% RUNNABLE native share — this census names WHO calls it).

Usage: b129_native_callers.py <legdir>
Env:   CE129_CACHE (default /tmp/b128_cache — the b128 pickle reuse)
"""
import os
import pickle
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
CACHE = os.environ.get("CE129_CACHE", "/tmp/b128_cache")


def load_cached(legdir, tag):
    p = os.path.join(CACHE, os.path.basename(legdir) + "_" + tag + ".pkl")
    if os.path.exists(p):
        with open(p, "rb") as f:
            return pickle.load(f)
    raise SystemExit(f"missing cache {p} — run b128_p95_tail_census first")


def main():
    legdir = sys.argv[1] if len(sys.argv) > 1 else \
        "/tmp/art127/abp-r1-mixed-200k-on"
    nats = load_cached(legdir, "nat")
    execs = load_cached(legdir, "exec")
    print(f"== {os.path.basename(legdir)} ==")

    # the measure window (the b128 binding): ticks 568..867 start at the
    # measure-open wall; the window wall = 30.7s. The recording spans the
    # whole flight; native samples outside the window are the boot/spawn/
    # shutdown classes — counted separately.
    # measure-open wall from the log = 13:17:09 == 47829s since midnight.
    # (the b128 census anchored it; hardcode keeps this census standalone)
    MO = 47829.0
    WIN = 30.7
    st = [e for e in nats if e["th"] == "Server thread"]
    st.sort(key=lambda e: e["t"])
    inwin = [e for e in st if MO <= e["t"] <= MO + WIN]
    print(f"  Server-thread native samples: {len(st)} whole-record "
          f"({len(st)*20.0/1000:.1f}s @20ms), {len(inwin)} in the measure "
          f"window ({len(inwin)*20.0/1000:.1f}s)")

    # site <- caller1 <- caller2 chains
    chains = {}
    for e in st:
        f = e["frames"]
        site = f[0] if f else "?"
        c1 = f[1] if len(f) > 1 else "?"
        c2 = f[2] if len(f) > 2 else "?"
        key = f"{site}\n      <- {c1}\n          <- {c2}"
        w = 20.0
        d = chains.setdefault(key, [0, 0])
        d[0] += 1
        d[1] += w
    print("  chains (whole record, ms @20ms period):")
    rows = sorted(chains.items(), key=lambda kv: -kv[1][1])
    total_ms = len(st) * 20.0
    for k, (cnt, ms) in rows[:22]:
        share = 100.0 * ms / total_ms if total_ms else 0
        print(f"    {cnt:5d} {ms:8.0f}ms {share:5.1f}%  {k}")

    # the CeHooks vs the rest summary
    ce = sum(20.0 for e in st if e["frames"] and
             "CeHooks#native" in e["frames"][0])
    yld = sum(20.0 for e in st if e["frames"] and "yield0" in e["frames"][0])
    other = total_ms - ce - yld
    print(f"  summary: CeHooks#native* {ce/1000:.1f}s "
          f"({100.0*ce/total_ms if total_ms else 0:.1f}%), yield0-spin "
          f"{yld/1000:.1f}s ({100.0*yld/total_ms if total_ms else 0:.1f}%), "
          f"other-native (netty/zip/nio/file) {other/1000:.1f}s "
          f"({100.0*other/total_ms if total_ms else 0:.1f}%)")

    # the measure-window share of the big sites
    print("  measure-window (the tick-owning) split:")
    wch = {}
    for e in inwin:
        f = e["frames"]
        site = f[0] if f else "?"
        wch[site] = wch.get(site, 0) + 1
    wtot = len(inwin) * 20.0
    for k, c in sorted(wch.items(), key=lambda kv: -kv[1])[:10]:
        ms = c * 20.0
        print(f"    {c:5d} {ms:7.0f}ms {100.0*ms/wtot if wtot else 0:5.1f}%"
              f"  {k}")


if __name__ == "__main__":
    main()
