#!/usr/bin/env python3
"""b129 — THE INVISIBLE-CLASS REVEAL CENSUS (the queue-171 rank (1)).

Re-reads the reveal-flight recording (run 51613205634: the extended
recording shape — ThreadPark threshold 1ms, JavaMonitorEnter/Wait 1ms,
ThreadSleep 1ms, NativeMethodSample period 10ms) with the b128 census
machinery: the judge per-tick tick_ms (300 ticks), the M-balance
binding, the family split, and — THE PRODUCT — the invisible-class
split: the sub-threshold parks (1..20ms), the monitor enters/waits,
the ThreadSleep time, the rest% before/after.

Usage: b129_reveal_census.py <legdir>
"""
import os
import pickle
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import b128_p95_tail_census as B128

WORKER_RE = B128.WORKER_RE
CACHE = os.environ.get("CE129_CACHE", "/tmp/b129_cache")
os.makedirs(CACHE, exist_ok=True)


def _jfr_events(jfr, types, tag):
    """The b128 jfr_events machinery with the b129-local cache (the
    b128 module-level cache would serve the OLD-artifact pickles — the
    b129 cache-mix lesson)."""
    import json as _json
    import re as _re
    import subprocess as _subprocess
    cp = os.path.join(CACHE, tag + ".pkl")
    if os.path.exists(cp):
        with open(cp, "rb") as f:
            return pickle.load(f)
    out = _subprocess.run(
        [B128.JFR_BIN, "print", "--json", "--events", types, jfr],
        capture_output=True, text=True, check=True).stdout
    d = _json.loads(out)
    evs = d["recording"]["events"]
    parsed = []
    for e in evs:
        v = e["values"]
        th = v.get("sampledThread") or v.get("eventThread") or {}
        frames = []
        st = v.get("stackTrace") or {}
        for fr in (st.get("frames") or [])[:6]:
            m = fr.get("method") or {}
            cls = ((m.get("type") or {}).get("name") or "?")
            frames.append(cls + "#" + (m.get("name") or "?"))
        parsed.append(dict(
            t=B128.iso_s(v.get("startTime") or ""),
            dur=B128.dur_s(v["duration"]) if "duration" in v else None,
            th=th.get("javaName") or "?",
            frames=frames,
            cause=v.get("cause"),
        ))
    with open(cp, "wb") as f:
        pickle.dump(parsed, f)
    return parsed


def _period_of(evs, thread):
    from collections import Counter
    ts = sorted(e["t"] for e in evs if e["th"] == thread)
    d = Counter()
    for a, b in zip(ts, ts[1:]):
        ms = round((b - a) * 1000)
        if 0 < ms < 100:
            d[ms] += 1
    return d.most_common(1)[0][0] / 1000.0 if d else 0.010


def census(legdir):
    base = B128.json.load(open(os.path.join(legdir, "results",
                                            "baseline.json")))
    tick_ms = base["tick_ms"]
    mspt = base["mspt"]
    n = len(tick_ms)
    legname = os.path.basename(legdir)
    print(f"== {legname} ==")
    print(f"  judge: p50={mspt['p50']} p95={mspt['p95']} p99={mspt['p99']} "
          f"max={mspt['max']} mean={mspt['mean']}")

    # anchors + M balance (the b128 machinery verbatim)
    anchors, mo_wall = B128.parse_anchors(
        os.path.join(legdir, "results", "latest.log"))
    anchors = [(t, v) for t, v in anchors]  # already deduped
    sum_ms = sum(tick_ms)
    best, best_err = None, None
    hi = anchors[-1][0] + 60
    for M in range(max(1, hi - 500), hi):
        w_m = B128.wall_of_tick(anchors, M)
        w_end = B128.wall_of_tick(anchors, M + n)
        if w_m is None or w_end is None:
            continue
        e1 = abs(w_m - mo_wall) * 0.5 if mo_wall else 0.0
        e2 = abs((w_end - w_m) - sum_ms / 1000.0)
        err = e1 + e2
        if best_err is None or err < best_err:
            best_err, best = err, M
    M = best
    print(f"  BIND: M={M} (ticks {M+1}..{M+n}), err {best_err:.2f}s")

    p95_thr = mspt["p95"]
    p25, p75 = B128.pct(tick_ms, 25), B128.pct(tick_ms, 75)
    tail_idx = [i for i, v in enumerate(tick_ms) if v >= p95_thr]
    core_idx = [i for i, v in enumerate(tick_ms) if p25 <= v <= p75]

    anchors_ext = sorted(set(anchors + ([(M, mo_wall)] if mo_wall else [])))
    tick_int = {}
    for i, v in enumerate(tick_ms):
        k = M + 1 + i
        w = B128.wall_of_tick(anchors_ext, k)
        if w is None:
            w = B128.wall_of_tick(anchors_ext, k - 1)
        if w is None:
            continue
        tick_int[k] = (w, w + v / 1000.0)

    def windows(gidx):
        return [tick_int[M + 1 + i] for i in gidx if (M + 1 + i) in tick_int]

    jfr = os.path.join(legdir, "results", "rec.jfr")
    tag = legname
    execs = _jfr_events(jfr, "jdk.ExecutionSample", tag + "_exec")
    parks = _jfr_events(jfr, "jdk.ThreadPark", tag + "_park")
    gcps = _jfr_events(jfr, "jdk.GCPhasePause", tag + "_gc")
    nats = _jfr_events(jfr, "jdk.NativeMethodSample", tag + "_nat")
    ment = _jfr_events(jfr, "jdk.JavaMonitorEnter", tag + "_ment")
    mwait = _jfr_events(jfr, "jdk.JavaMonitorWait", tag + "_mwait")
    tsleep = _jfr_events(jfr, "jdk.ThreadSleep", tag + "_tsleep")
    print(f"  events: exec={len(execs)} park={len(parks)} gc={len(gcps)} "
          f"nat={len(nats)} monEnter={len(ment)} monWait={len(mwait)} "
          f"sleep={len(tsleep)}")

    exec_p = _period_of(execs, "Server thread")
    nat_p = _period_of(nats, "main") if nats else 0.010
    if nat_p > _period_of(nats, "Server thread"):
        nat_p = _period_of(nats, "Server thread")
    print(f"  periods: exec={exec_p*1000:.0f}ms native={nat_p*1000:.0f}ms")

    server = lambda e: e["th"] == "Server thread"
    sp = sorted([e for e in parks if server(e)], key=lambda e: e["t"])
    sme = sorted([e for e in ment if server(e)], key=lambda e: e["t"])
    smw = sorted([e for e in mwait if server(e)], key=lambda e: e["t"])
    sts = sorted([e for e in tsleep if server(e)], key=lambda e: e["t"])
    print(f"  Server-thread: parks={len(sp)} monEnter={len(sme)} "
          f"monWait={len(smw)} sleep={len(sts)}")

    # park size classes (the b128 sub-threshold class made visible)
    big = [e for e in sp if e["dur"] >= 0.020]
    sub = [e for e in sp if e["dur"] < 0.020]
    print(f"  park classes (tick thread): >=20ms n={len(big)} "
          f"sum={sum(e['dur'] for e in big):.1f}s; 1-20ms n={len(sub)} "
          f"sum={sum(e['dur'] for e in sub):.1f}s")
    sites = {}
    for e in sp:
        key = " <- ".join((e["frames"][1:3] if len(e["frames"]) > 1
                           else e["frames"]) or ["?"])
        d = sites.setdefault(key, [0, 0.0])
        d[0] += 1
        d[1] += e["dur"]
    for k, (c, s) in sorted(sites.items(), key=lambda kv: -kv[1][1])[:6]:
        print(f"    {c:5d} {s:7.1f}s  {k}")

    # the group decomposition
    def ov(ivs, evs):
        tot = 0.0
        for e in evs:
            if e["dur"] is None:
                continue
            a, b = e["t"], e["t"] + e["dur"]
            for ws, we in ivs:
                o = min(b, we) - max(a, ws)
                if o > 0:
                    tot += o
        return tot * 1000.0

    def scnt(ivs, pred, evs):
        c = 0
        for e in evs:
            if not pred(e):
                continue
            for ws, we in ivs:
                if ws <= e["t"] <= we:
                    c += 1
                    break
        return c

    groups = [("TAIL", tail_idx), ("CORE", core_idx), ("ALL300", list(range(n)))]
    print()
    print(f"  {'group':7s} {'ticks':>6s} {'sum_ms':>9s} {'mean':>7s} | "
          f"{'self':>7s} {'native':>7s} {'park>=20':>8s} {'park1-20':>8s} "
          f"{'monEnt':>7s} {'monWait':>7s} {'sleep':>6s} {'gc':>6s} {'rest%':>6s}")
    for gname, gidx in groups:
        ivs = windows(gidx)
        if not ivs:
            continue
        sum_ms = sum(tick_ms[i] for i in gidx)
        mean_ms = sum_ms / len(gidx)
        self_ms = scnt(ivs, server, execs) * exec_p * 1000.0
        nat_ms = scnt(ivs, server, nats) * nat_p * 1000.0
        pb = ov(ivs, big)
        ps = ov(ivs, sub)
        me = ov(ivs, sme)
        mw = ov(ivs, smw)
        tsl = ov(ivs, sts)
        gc = ov(ivs, gcps)
        explained = self_ms + nat_ms + pb + ps + me + mw + tsl + gc
        rest = max(0.0, sum_ms - explained)
        print(f"  {gname:7s} {len(gidx):6d} {sum_ms:9.1f} {mean_ms:7.2f} | "
              f"{self_ms:7.1f} {nat_ms:7.1f} {pb:8.1f} {ps:8.1f} {me:7.1f} "
              f"{mw:7.1f} {tsl:6.1f} {gc:6.1f} "
              f"{100.0*rest/sum_ms if sum_ms else 0:5.1f}%")

    # monitor sites (who synchronizes)
    if sme:
        print()
        print("  monitor-enter sites (Server thread, top):")
        cnt = {}
        for e in sme:
            f = e["frames"][1] if len(e["frames"]) > 1 else "?"
            cnt[f] = cnt.get(f, 0) + 1
        for k, c in sorted(cnt.items(), key=lambda kv: -kv[1])[:6]:
            print(f"    {c:5d}  {k}")
    if smw:
        print("  monitor-wait sites (Server thread, top):")
        cnt = {}
        for e in smw:
            f = e["frames"][1] if len(e["frames"]) > 1 else "?"
            cnt[f] = cnt.get(f, 0) + 1
        for k, c in sorted(cnt.items(), key=lambda kv: -kv[1])[:6]:
            print(f"    {c:5d}  {k}")
    print()


def main():
    for leg in sys.argv[1:]:
        census(leg)


if __name__ == "__main__":
    main()
