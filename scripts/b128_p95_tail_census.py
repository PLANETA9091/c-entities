#!/usr/bin/env python3
"""b128 — THE P95 TAIL CENSUS (the north-star read: untaxed p50 ~86-98 -> 50).

Rewrites the p95 tail ON THE NEW ENGINE from the b127 census-leg artifact
(run 51590994343: full era stack + drnpack + slane + sbb + scanset,
jfr=true, stackdepth 64). Artifact-first (the b121/b124 precedent),
zero new flights.

PRODUCT: the CO-RANK of the tail families per the judge's per-tick tick_ms
(the 300 measured ticks 501..800 of the ON leg):
  - tail ticks = tick duration >= the judge p95 threshold
  - core ticks = the interquartile core (p25..p75)
  per group: the Server-thread self time (ExecutionSample, period-scaled),
  the JOIN family (ThreadPark of the Server thread = the RV_TICK_THREAD
  join parks), the collector (GCPhasePause intersections), the worker
  bodies (ExecutionSample of the ce-r6-w* pool), the native samples,
  and the reconciliation remainder.

The tick->wall binding is LINEAR over the log anchors (measure-open =
the end of tick 500, hooks@600, hooks@800 = the end of tick 800) — it is
robust to the judge tick_ms vs wall-clock scale drift; the drift itself
is PRINTED (the b128 lesson slot).

Usage: b128_p95_tail_census.py <legdir> [<legdir2> ...]
Env:   CE128_JDK (default /tmp/jdk), CE128_CACHE (default /tmp/b128_cache)
"""
import json
import os
import pickle
import re
import subprocess
import sys
import time as _time

JDK = os.environ.get("CE128_JDK", "/tmp/jdk")
CACHE = os.environ.get("CE128_CACHE", "/tmp/b128_cache")
JFR_BIN = os.path.join(JDK, "bin", "jfr")
os.makedirs(CACHE, exist_ok=True)

WORKER_RE = re.compile(r"ce-r6-w\d+")


# ----------------------------------------------------------------- helpers
def iso_s(stamp):
    # "2026-12-24T13:17:09.123456789Z" -> seconds-since-midnight (the same
    # scale as the log anchors; the TZ question drops out of the comparison)
    time_part = stamp.rstrip("Z").split("T")[1]
    hh, mm, rest = time_part.split(":")
    if "." in rest:
        sec, fr = rest.split(".", 1)
        frac = float("0." + fr[:9])
    else:
        sec, frac = rest, 0.0
    return int(hh) * 3600 + int(mm) * 60 + int(sec) + frac


def dur_s(d):
    # ISO8601 "PT0.141715999S" / "PT0.142S" -> seconds
    m = re.match(r"PT(?:(\d+)H)?(?:(\d+)M)?([\d.]+)S", d)
    if not m:
        return 0.0
    h, mi, s = m.groups()
    return int(h or 0) * 3600 + int(mi or 0) * 60 + float(s)


def jfr_events(jfr, types, tag):
    cp = os.path.join(CACHE, tag + ".pkl")
    if os.path.exists(cp):
        with open(cp, "rb") as f:
            return pickle.load(f)
    out = subprocess.run(
        [JFR_BIN, "print", "--json", "--events", types, jfr],
        capture_output=True, text=True, check=True).stdout
    d = json.loads(out)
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
            t=iso_s(v.get("startTime") or ""),
            dur=dur_s(v["duration"]) if "duration" in v else None,
            th=th.get("javaName") or "?",
            frames=frames,
            parked=None,
            cause=v.get("cause"),
            opname=v.get("name"),
            state=v.get("state"),
        ))
    with open(cp, "wb") as f:
        pickle.dump(parsed, f)
    return parsed


def setting_periods(jfr):
    """Read the sampling periods from the jdk.RecordingSetting events."""
    out = subprocess.run(
        [JFR_BIN, "print", "--json", "--events", "jdk.RecordingSetting", jfr],
        capture_output=True, text=True).stdout
    if not out.strip():
        return {}
    try:
        d = json.loads(out)
    except json.JSONDecodeError:
        return {}
    res = {}
    for e in d.get("recording", {}).get("events", []):
        v = e["values"]
        if v.get("name") == "period":
            res[v.get("type")] = v.get("value")
    return res


def quantile(sorted_vals, p):
    if not sorted_vals:
        return 0.0
    idx = p / 100.0 * (len(sorted_vals) - 1)
    lo = int(idx)
    hi = min(lo + 1, len(sorted_vals) - 1)
    frac = idx - lo
    return sorted_vals[lo] * (1 - frac) + sorted_vals[hi] * frac


def hms_to_s(hms):
    h, m, rest = hms.split(":")
    return int(h) * 3600 + int(m) * 60 + float(rest)


# ----------------------------------------------------------------- anchors
def parse_anchors(log):
    """Exact-tick anchors (tick, wall_s) + the measure-open wall.

    ONLY exact-tick anchors bind the wall axis: the belt prints
    (hooks@T###, period 100 from the spawn offset) and the judge MEASURE
    prints (hooks@###, tickNo % 200 == 0) both print their own tickNo.
    The "fill done" and "measure window open" prints carry NO tick —
    the measure-open wall is consumed by the M balance below instead.
    """
    anchors = []
    mo_wall = None
    with open(log, errors="replace") as f:
        for line in f:
            mt = re.match(r"\[(\d+:\d+:\d+)\] \[Server thread/INFO\]:", line)
            if not mt:
                continue
            t = hms_to_s(mt.group(1))
            m = re.search(r"hooks@(?:T)?(\d+):", line)
            if m:
                anchors.append((int(m.group(1)), t))
                continue
            if "measure window open" in line:
                mo_wall = t
    dedup = {}
    for tick, t in sorted(anchors):
        dedup.setdefault(tick, t)
    return sorted(dedup.items()), mo_wall


def wall_of_tick(anchors, k):
    """Piecewise-linear wall time of the END of tick k (None if out of range)."""
    if k <= anchors[0][0]:
        return None
    for (a, ta), (b, tb) in zip(anchors, anchors[1:]):
        if a <= k <= b:
            return ta + (tb - ta) * (k - a) / (b - a)
    # extrapolate on the last segment slope
    (a, ta), (b, tb) = anchors[-2], anchors[-1]
    slope = (tb - ta) / (b - a)
    return ta + slope * (k - a) if k > b else None


# ----------------------------------------------------------------- families
FAM_RULES = [
    ("unsafe-guard", lambda f: f.startswith("sun.misc.Unsafe")
        or f.startswith("jdk.internal.misc.Unsafe")),
    ("itemFlush", lambda f: ("itemTickFlush" in f) or ("nativeMobBoundary" in f)
        or ("CeHooks#i" in f and False)),
    ("walk", lambda f: any(s in f for s in (
        "tickListForEach", "rvWalkSegment", "walkDrainApply", "quietFuse",
        "wvlWalk", "CeHooks#w"))),
    ("tracker", lambda f: any(s in f for s in (
        "newTrackerTick", "trackerDispatch", "rvDrainApply", "tcWorkerRoute",
        "tcGate", "updatePlayer", "removePlayer", "moonrise$tick",
        "sendDirtyEntityData", "seenBy", "TrackedEntity"))),
    ("send-lanes", lambda f: any(s in f for s in (
        "sendChanges", "slMetaGroup", "slSync", "sendNow", "sendToTracking",
        "slEncode", "CeHooks#sl"))),
    ("intersects", lambda f: any(s in f for s in (
        "AABB#intersects", "forEachBlockIntersectedBetween", "getEntities",
        "EntityGetter", "CollisionPath"))) ,
    ("ce-mirror", lambda f: f.startswith("CeHooks#")),
]


def family(frames):
    if not frames:
        return "unknown"
    f = frames[0]
    for name, pred in FAM_RULES:
        if pred(f):
            return name
    if f.startswith(("net.minecraft", "ca.spottedleaf", "io.papermc")):
        return "vanilla-tick"
    if f.startswith(("java.", "jdk.", "sun.", "com.sun.")):
        return "jvm"
    if f.startswith(("it.unimi", "org.", "com.mojang.datafixers")):
        return "vanilla-tick"
    return "other:" + f.split("#")[0].split(".")[-1]


def pct(xs, p):
    s = sorted(xs)
    return quantile(s, p)


def fmt_s(x):
    return f"{x:.1f}"


# ----------------------------------------------------------------- census
def census(legdir):
    res = os.path.join(legdir, "results")
    base = json.load(open(os.path.join(res, "baseline.json")))
    tick_ms = base["tick_ms"]
    mspt = base["mspt"]
    n = len(tick_ms)
    print(f"== {os.path.basename(legdir)} ==")
    print(f"  judge: p50={mspt['p50']} p95={mspt['p95']} p99={mspt['p99']} "
          f"max={mspt['max']} n={mspt['n']}")
    my_mean = sum(tick_ms) / n
    print(f"  sanity: mean(tick_ms)={my_mean:.3f} (judge {mspt['mean']}) "
          f"sum={sum(tick_ms)/1000:.1f}s")

    # ---- tick groups ------------------------------------------------
    p95_thr = mspt["p95"]
    p25, p75 = pct(tick_ms, 25), pct(tick_ms, 75)
    tail_idx = [i for i, v in enumerate(tick_ms) if v >= p95_thr]
    core_idx = [i for i, v in enumerate(tick_ms) if p25 <= v <= p75]

    # ---- anchors & the M balance ------------------------------------
    anchors, mo_wall = parse_anchors(os.path.join(res, "latest.log"))
    print("  anchors: " + ", ".join(f"t{t}@{v:.0f}" for t, v in anchors))
    print(f"  measure-open wall = {mo_wall}")
    sum_ms = sum(tick_ms)
    # The measure window = ticks M+1..M+300 (the judge adds the duration
    # in onTickEnd starting the tick AFTER the phase flip at tick M).
    # Balance: wall(M) ~= mo_wall (the open print lands at the end of
    # tick M) AND wall(M+n) - wall(M) ~= sum(tick_ms) (cpu-bound ticks
    # pack tightly). Two independent constraints -> M is unique.
    best, best_err = None, None
    hi = anchors[-1][0] + 60
    for M in range(max(1, hi - 500), hi):
        w_m = wall_of_tick(anchors, M)
        w_end = wall_of_tick(anchors, M + n)
        if w_m is None or w_end is None:
            continue
        e1 = abs(w_m - mo_wall) * 0.5 if mo_wall else 0.0
        e2 = abs((w_end - w_m) - sum_ms / 1000.0)
        err = e1 + e2
        if best_err is None or err < best_err:
            best_err, best = err, M
    if best is None:
        print("  FATAL: M balance failed")
        return
    M = best
    wm = wall_of_tick(anchors, M)
    we = wall_of_tick(anchors, M + n)
    print(f"  BIND: M={M} -> measure ticks {M+1}..{M+n}; balance err "
          f"{best_err:.2f}s; wall(M)={wm:.1f} vs open {mo_wall if mo_wall else -1:.1f}; "
          f"window wall {we-wm:.1f}s vs judge sum {sum_ms/1000:.1f}s")
    # pin the left edge with the measure-open print
    anchors_ext = sorted(set(anchors + ([(M, mo_wall)] if mo_wall else [])))
    tick_int = {}
    for i, v in enumerate(tick_ms):
        k = M + 1 + i
        w = wall_of_tick(anchors_ext, k)
        if w is None:
            w = wall_of_tick(anchors_ext, k - 1)
        if w is None:
            continue
        tick_int[k] = (w, w + v / 1000.0)
    tail_ticks = [M + 1 + i for i in tail_idx]
    print(f"  tail: {len(tail_idx)} ticks >= p95 thr {p95_thr} "
          f"(server ticks {tail_ticks[:8]}..{tail_ticks[-3:]})")
    print(f"  core (p25..p75): {len(core_idx)} ticks in [{p25:.1f}..{p75:.1f}]")

    def period_of(evs, thread):
        """Sampling period by the mode of inter-sample deltas (ms)."""
        from collections import Counter
        ts = sorted(e["t"] for e in evs if e["th"] == thread)
        d = Counter()
        for a, b in zip(ts, ts[1:]):
            ms = round((b - a) * 1000)
            if 0 < ms < 100:
                d[ms] += 1
        return d.most_common(1)[0][0] / 1000.0 if d else 0.010

    def densest_delta_count(evs):
        best = 0
        for th in set(e["th"] for e in evs):
            ts = sorted(e["t"] for e in evs if e["th"] == th)
            c = Counter()
            for a, b in zip(ts, ts[1:]):
                ms = round((b - a) * 1000)
                if 0 < ms < 100:
                    c[ms] += 1
            best = max(best, sum(c.values()))
        return best

    # ---- events -----------------------------------------------------
    jfr = os.path.join(res, "rec.jfr")
    tag = os.path.basename(legdir)
    execs = jfr_events(jfr, "jdk.ExecutionSample", tag + "_exec")
    parks = jfr_events(jfr, "jdk.ThreadPark", tag + "_park")
    gcps = jfr_events(jfr, "jdk.GCPhasePause", tag + "_gc")
    gcs = jfr_events(jfr, "jdk.GarbageCollection", tag + "_gcc")
    nats = jfr_events(jfr, "jdk.NativeMethodSample", tag + "_nat")
    vmops = jfr_events(jfr, "jdk.VMOperation", tag + "_vm")
    print(f"  events: exec={len(execs)} park={len(parks)} gcPause={len(gcps)} "
          f"native={len(nats)} vmop={len(vmops)}")

    def windows(group_idx):
        return [tick_int[M + 1 + i] for i in group_idx
                if (M + 1 + i) in tick_int]

    def overlap_sum(ivs, evs, keep=lambda e: True):
        total = 0.0
        for e in evs:
            if not keep(e) or e["dur"] is None:
                continue
            a, b = e["t"], e["t"] + e["dur"]
            for ws, we in ivs:
                o = min(b, we) - max(a, ws)
                if o > 0:
                    total += o
        return total * 1000.0  # ms

    def samples_in(ivs, pred):
        cnt = {}
        for e in execs:
            if not pred(e):
                continue
            for ws, we in ivs:
                if ws <= e["t"] <= we:
                    cnt[e["th"]] = cnt.get(e["th"], 0) + 1
                    break
        return cnt

    # sampling periods
    periods = setting_periods(jfr)
    exec_period_s = period_of(execs, "Server thread")
    # native period: the mode over the DENSEST native thread (main sits
    # in native through the boot) — the Server-thread mode is the dwell
    # frequency, NOT the sampler period (the b128 lesson)
    dense_main = period_of(nats, "main") if nats else 0.020
    nat_period_s = dense_main if dense_main < period_of(nats, "Server thread") \
        else period_of(nats, "Server thread")
    print(f"  sampling: exec period={exec_period_s*1000:.0f}ms (mode-of-deltas) "
          f"native period={nat_period_s*1000:.0f}ms (mode over main/boot) "
          f"(settings {'found' if periods else 'NOT in record'})")

    server_pred = lambda e: e["th"] == "Server thread"
    worker_pred = lambda e: WORKER_RE.match(e["th"]) is not None

    groups = [("TAIL", tail_idx), ("CORE", core_idx), ("ALL300", list(range(n)))]
    print()
    print(f"  {'group':7s} {'ticks':>6s} {'sum_ms':>9s} {'mean':>7s} | "
          f"{'self_s':>7s} {'native_s':>8s} {'join_park':>9s} {'gc':>6s} "
          f"{'vmop':>6s} {'workers':>8s} {'rest%':>6s}")
    summary = {}
    for gname, gidx in groups:
        ivs = windows(gidx)
        if not ivs:
            continue
        sum_ms = sum(tick_ms[i] for i in gidx)
        mean_ms = sum_ms / len(gidx)
        sc = samples_in(ivs, server_pred)
        wk = samples_in(ivs, worker_pred)
        self_s = sc.get("Server thread", 0) * exec_period_s * 1000.0
        nat_s = 0.0
        for e in nats:
            if e["th"] == "Server thread" and any(ws <= e["t"] <= we for ws, we in ivs):
                nat_s += 1
        nat_s *= nat_period_s * 1000.0
        park_ms = overlap_sum(ivs, parks, server_pred)
        gc_ms = overlap_sum(ivs, gcps)
        wk_ms = sum(wk.values()) * exec_period_s * 1000.0
        vm_ms = overlap_sum(ivs, vmops, lambda e: not (e.get("opname") or "").startswith("GC"))
        explained = self_s + nat_s + park_ms + gc_ms + vm_ms
        rest = max(0.0, sum_ms - explained)
        print(f"  {gname:7s} {len(gidx):6d} {sum_ms:9.1f} {mean_ms:7.2f} | "
              f"{self_s:7.1f} {nat_s:8.1f} {park_ms:9.1f} {gc_ms:6.1f} "
              f"{vm_ms:6.1f} {wk_ms:8.1f} "
              f"{100.0*rest/sum_ms if sum_ms else 0:5.1f}%")
        summary[gname] = dict(
            n=len(gidx), sum_ms=sum_ms, mean_ms=mean_ms,
            self_server_ms=self_s, native_ms=nat_s, join_park_ms=park_ms,
            gc_ms=gc_ms, vmop_ms=vm_ms, worker_exec_ms=wk_ms)

    # ---- per-tail-tick detail (the co-rank table) -------------------
    print()
    print("  per-tail-tick decomposition (ms, self=nats-scaled):")
    print(f"  {'tick':>5s} {'ms':>6s} {'self':>6s} {'native':>7s} {'park':>6s} "
          f"{'gc':>6s} {'vmop':>6s} {'wkrs':>6s} {'rest':>6s}")
    for i in tail_idx:
        k = M + 1 + i
        ivs = windows([i])
        if not ivs:
            continue
        tm = tick_ms[i]
        scnt = samples_in(ivs, server_pred).get("Server thread", 0)
        self_ms = scnt * exec_period_s * 1000.0
        ns = 0
        for e in nats:
            if e["th"] == "Server thread" and any(ws <= e["t"] <= we for ws, we in ivs):
                ns += 1
        nat_ms = ns * nat_period_s * 1000.0
        pms = overlap_sum(ivs, parks, server_pred)
        gms = overlap_sum(ivs, gcps)
        vms = overlap_sum(ivs, vmops, lambda e: not (e.get("opname") or "").startswith("GC"))
        wcnt = samples_in(ivs, worker_pred)
        wms = sum(wcnt.values()) * exec_period_s * 1000.0
        rest = tm - (self_ms + nat_ms + pms + gms + vms)
        print(f"  {k:>5d} {tm:6.1f} {self_ms:6.1f} {nat_ms:7.1f} {pms:6.1f} "
              f"{gms:6.1f} {vms:6.1f} {wms:6.1f} {rest:6.1f}")

    # ---- family split of the Server-thread self time per group -----
    print()
    print(f"  family split of Server-thread ExecutionSample (ms/tick, "
          f"period-scaled):")
    hdr = ["TAIL", "CORE"]
    rows = {}
    for gname, gidx in groups[:2]:
        ivs = windows(gidx)
        cnt_total = samples_in(ivs, server_pred)
        tot = sum(cnt_total.values())
        fam_cnt = {}
        for e in execs:
            if e["th"] != "Server thread":
                continue
            if not any(ws <= e["t"] <= we for ws, we in ivs):
                continue
            fam = family(e["frames"])
            fam_cnt[fam] = fam_cnt.get(fam, 0) + 1
        scale = exec_period_s * 1000.0 / max(1, len(gidx))
        rows[gname] = {f: c * scale for f, c in fam_cnt.items()}
        rows[gname]["#samples"] = tot

    fams = sorted({f for r in rows.values() for f in r},
                  key=lambda f: -(rows["TAIL"].get(f, 0)))
    print(f"  {'family':22s} {'TAIL ms/t':>10s} {'CORE ms/t':>10s} "
          f"{'TAIL share%':>11s}")
    tail_tot = sum(v for k, v in rows["TAIL"].items() if k != "#samples") or 1
    for f in fams:
        tv, cv = rows["TAIL"].get(f, 0), rows["CORE"].get(f, 0)
        if f == "#samples":
            continue
        print(f"  {f:22s} {tv:10.2f} {cv:10.2f} {100.0*tv/tail_tot:10.1f}%")

    # ---- top methods in the TAIL (server + workers) -----------------
    def top_methods(ivs, pred, topn=12):
        cnt = {}
        for e in execs:
            if not pred(e) or not any(ws <= e["t"] <= we for ws, we in ivs):
                continue
            f = e["frames"][0] if e["frames"] else "?"
            cnt[f] = cnt.get(f, 0) + 1
        return sorted(cnt.items(), key=lambda kv: -kv[1])[:topn]

    tail_ivs = windows(tail_idx)
    core_ivs = windows(core_idx)
    print()
    print("  TAIL top Server-thread self methods (samples):")
    for m, c in top_methods(tail_ivs, server_pred):
        print(f"    {c:5d}  {m}")
    print("  CORE top Server-thread self methods (samples):")
    for m, c in top_methods(core_ivs, server_pred):
        print(f"    {c:5d}  {m}")
    print("  TAIL top WORKER self methods (samples, ce-r6-w*):")
    for m, c in top_methods(tail_ivs, worker_pred):
        print(f"    {c:5d}  {m}")
    print("  CORE top WORKER self methods (samples, ce-r6-w*):")
    for m, c in top_methods(core_ivs, worker_pred):
        print(f"    {c:5d}  {m}")

    # ---- the JOIN family detail: Server-thread parks ---------------
    sp = [e for e in parks if e["th"] == "Server thread"]
    if sp:
        durs = sorted(e["dur"] for e in sp if e["dur"] is not None)
        in_tail = [e for e in sp if any(ws <= e["t"] <= we for ws, we in tail_ivs)]
        in_tail_d = [e["dur"] for e in in_tail if e["dur"] is not None]
        print()
        print(f"  JOIN family (Server-thread ThreadPark): n={len(sp)} "
              f"whole-record sum={sum(durs):.1f}s "
              f"p50={pct(durs,50)*1000:.0f}ms p90={pct(durs,90)*1000:.0f}ms "
              f"max={durs[-1]*1000:.0f}ms")
        print(f"  parks inside TAIL tick windows: n={len(in_tail)} "
              f"sum={sum(in_tail_d):.1f}s (raw, before tick-clip)")
        sites = {}
        for e in sp:
            key = " <- ".join((e["frames"][1:4] if len(e["frames"]) > 1
                               else e["frames"]) or ["?"])
            sites[key] = sites.get(key, 0) + 1
        for k, c in sorted(sites.items(), key=lambda kv: -kv[1])[:6]:
            print(f"    {c:5d}  {k}")

    # ---- GC causes in the measure window ---------------------------
    mw = windows(range(n))
    gc_in = [e for e in gcps if any(ws <= e["t"] <= we for ws, we in mw)]
    gcs_in = [e for e in gcs if any(ws <= e["t"] <= we for ws, we in mw)]
    # GarbageCollection has no dur in the parsed form; count causes
    causes = {}
    for e in gcs_in:
        causes[e.get("cause") or "?"] = causes.get(e.get("cause") or "?", 0) + 1
    print()
    print(f"  GC pauses inside the measure window: n={len(gc_in)} "
          f"sum={sum(e['dur'] or 0 for e in gc_in):.1f}ms")
    if gcs_in:
        print(f"  GC (GarbageCollection events) in window: n={len(gcs_in)} "
              + ", ".join(f"{k}={v}" for k, v in
                          sorted(causes.items(), key=lambda kv: -kv[1])[:6]))

    # ---- CADENCE co-rank (tick-precise binding is NOT achievable from
    # this record: the log prints drift +/-0.5s vs the judge cumsum —
    # the drift is printed above; so the tail is co-ranked by CADENCE:
    # for every tail tick, the nearest join-park and the nearest GC pause
    # (hybrid anchor+cumsum axis), vs the core baseline.
    print()
    print("  CADENCE co-rank (nearest join-park / GC-pause per tail tick, "
          "seconds on the hybrid axis):")
    gc_t = sorted((e["t"], e["dur"] or 0) for e in gcps
                  if mw and mw[0][0] - 5 <= e["t"] <= mw[-1][1] + 5)
    pk_t = sorted((e["t"], e["dur"] or 0) for e in sp)

    def nearest(pairs, t):
        if not pairs:
            return None
        return min(pairs, key=lambda p: abs(p[0] - t))

    tail_centers = [tick_int[M + 1 + i][0] + tick_ms[i] / 2000.0
                    for i in tail_idx if (M + 1 + i) in tick_int]
    core_centers = [tick_int[M + 1 + i][0] + tick_ms[i] / 2000.0
                    for i in core_idx if (M + 1 + i) in tick_int]

    def dist_stats(centers):
        dp, dg = [], []
        for c in centers:
            np_ = nearest(pk_t, c)
            ng = nearest(gc_t, c)
            dp.append(abs(np_[0] - c) if np_ else 999)
            dg.append(abs(ng[0] - c) if ng else 999)
        return dp, dg

    dp_t, dg_t = dist_stats(tail_centers)
    dp_c, dg_c = dist_stats(core_centers)
    # core has 150 centers vs 12 GC/14 park -> nearest-dist is
    # structurally small; the honest read is the FRACTION of tail ticks
    # with a park/GC within the tick-magnitude window (<=0.3s ~ 3 ticks)
    def frac_close(ds, thr=0.30):
        return 100.0 * sum(1 for d in ds if d <= thr) / max(1, len(ds))
    print(f"    tail ticks (n={len(dp_t)}): park<=0.3s for "
          f"{frac_close(dp_t):.0f}%, GC<=0.3s for {frac_close(dg_t):.0f}%, "
          f"either {max(frac_close(dp_t), frac_close(dg_t)):.0f}% "
          f"(park+GC in one tick = the b124 co-rank shape)")
    print(f"    core ticks (n={len(dp_c)}): park<=0.3s for "
          f"{frac_close(dp_c):.0f}%, GC<=0.3s for {frac_close(dg_c):.0f}% "
          f"(densities: {len(pk_t)/((mw[-1][1]-mw[0][0]) or 1):.2f} park/s, "
          f"{len(gc_t)/((mw[-1][1]-mw[0][0]) or 1):.2f} GC/s window-wide)")
    print(f"    median park={pct([d for _, d in pk_t], 50)*1000:.0f}ms, "
          f"median GC={pct([d for _, d in gc_t], 50)*1000:.0f}ms -> "
          f"median tick {mspt['p50']} + park+GC = "
          f"{mspt['p50'] + pct([d for _, d in pk_t], 50)*1000 + pct([d for _, d in gc_t], 50)*1000:.0f}ms "
          f"(observed tail band 171-302)")
    print()
    print("  per-tail-tick nearest-event table:")
    print(f"    {'tick':>5s} {'ms':>6s} {'park_s':>7s} {'gc_s':>7s} {'class':>14s}")
    for i in tail_idx:
        k = M + 1 + i
        if k not in tick_int:
            continue
        c = tick_int[k][0] + tick_ms[i] / 2000.0
        np_ = nearest(pk_t, c)
        ng = nearest(gc_t, c)
        dp_ = abs(np_[0] - c) if np_ else 999
        dg_ = abs(ng[0] - c) if ng else 999
        cls = ("park+GC" if dp_ <= 0.3 and dg_ <= 0.3 else
               "park" if dp_ <= 0.3 else
               "GC" if dg_ <= 0.3 else "self-spike/inv")
        print(f"    {k:>5d} {tick_ms[i]:6.1f} {dp_:7.2f} {dg_:7.2f} {cls:>14s}")

    # ---- native (Rust JNI) families of the tick thread --------------
    st_nat = [e for e in nats if e["th"] == "Server thread"]
    if st_nat:
        print()
        print(f"  NATIVE family (Server-thread NativeMethodSample, "
              f"n={len(st_nat)}, period {nat_period_s*1000:.0f}ms):")
        fam = {}
        for e in st_nat:
            f0 = e["frames"][0] if e["frames"] else "?"
            fam[f0] = fam.get(f0, 0) + 1
        for k, c in sorted(fam.items(), key=lambda kv: -kv[1])[:10]:
            print(f"    {c:5d} ({c*nat_period_s*1000:.0f}ms)  {k}")

    # ---- thread CPU load readout (the RUNNABLE-vs-CPU witness) ------
    try:
        out = subprocess.run(
            [JFR_BIN, "print", "--events", "jdk.ThreadCPULoad", jfr],
            capture_output=True, text=True, check=True).stdout
        rows = []
        for blk in re.split(r"(?=jdk\.ThreadCPULoad \{)", out):
            if '"Server thread"' not in blk:
                continue
            st_ = re.search(r"startTime = (\d+:\d+:[\d.]+)", blk)
            u_ = re.search(r"user = ([\d.]+)%", blk)
            s_ = re.search(r"system = ([\d.]+)%", blk)
            if st_ and u_:
                t_ = hms_to_s(st_.group(1))
                rows.append((t_, float(u_.group(1)) +
                             (float(s_.group(1)) if s_ else 0.0)))
        mw_rows = [v for t_, v in rows if
                   mw and mw[0][0] <= t_ <= mw[-1][1]]
        if mw_rows:
            print()
            print(f"  CPU-load witness (Server thread, ThreadCPULoad "
                  f"10s-period, n={len(mw_rows)} in window): "
                  f"mean {sum(mw_rows)/len(mw_rows):.1f}% of one core — "
                  f"the exec-sample share of the window is ~"
                  f"{100.0 * summary['ALL300']['self_server_ms'] / max(1, summary['ALL300']['sum_ms']):.0f}%; "
                  f"the gap = the safepoint-sampler bias + "
                  f"page-I/O-in-RUNNABLE class — NOT cpu time")
    except subprocess.CalledProcessError:
        pass

    print()


def main():
    args = sys.argv[1:]
    if not args:
        print(__doc__)
        sys.exit(2)
    for leg in args:
        try:
            census(leg)
        except Exception as exc:
            print(f"== {leg} == FAILED: {exc}")
            raise


if __name__ == "__main__":
    main()
