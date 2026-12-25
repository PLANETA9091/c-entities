#!/usr/bin/env python3
"""b134 — THE GC CENSUS on the post-vrDiet engine (artifact-first, zero flights).

Source: the b133 flight artifacts (run 51672087135, era stack + qgc + jfr +
reveal + pgf + vrDiet ARMED + trc, mixed-200k). The verifier storm is dead
(b132), the join parks are dead — the p95 tail now belongs to the GC class
(~8 pauses x ~42ms, cadence ~2.5s — worklog 172.3). The queue-172 GC front
needs the honest ledger BEFORE any form (the b128/b130/b133 census-first
discipline): the b110 smaller-young rung and the b126 fewer-but-longer rung
are both REJECTED BY THE NUMBERS, so the remaining levers are the allocation
tempo (the b110 product line) and the form-(c) compactor re-aim (b127 shelf).

PRODUCTS (the form-decision ledger):
  1. pause ledger on the CURRENT engine: whole-run + measure window, paired
     to gcId/name/cause (young Evacuation vs old-cycle STW vs unpaired),
     durations + cadence; the tail-tick co-rank (tick_ms - gc = residual).
  2. the CPU/wall split per band (tick_cpu_ms — the b131 judge form).
  3. the ObjectAllocationSample rank (in-window + whole-run): top classes by
     weight, ST vs ce-r6 workers split, top sites per heavy class, the
     young-gen fill rate (MB/s -> MB per pause interval).
  4. the form-(c) arithmetic: compaction cost vs the in-window pause class.

Usage: b134_gc_census.py <legdir> [<legdir2> ...]
  legdir = flat dir with abp-r1-SC-{arm}_{results_baseline.json,server.log,rec.jfr}
Env: CE134_JDK (default /home/z/my-project/work/jdk/jdk-25.0.5.1+2),
     CE134_CACHE (default <legdir>/../b134_cache)
"""
import glob
import json
import os
import pickle
import re
import subprocess
import sys
from collections import Counter, defaultdict

JDK = os.environ.get("CE134_JDK", "/home/z/my-project/work/jdk/jdk-25.0.5.1+2")
JFR_BIN = os.path.join(JDK, "bin", "jfr")

WORKER_RE = re.compile(r"ce-r6-w\d+")


# ----------------------------------------------------------------- helpers
def iso_s(stamp):
    # "2026-12-24T21:55:33.735029563Z" -> seconds-since-midnight
    time_part = stamp.rstrip("Z").split("T")[1]
    hh, mm, rest = time_part.split(":")
    if "." in rest:
        sec, fr = rest.split(".", 1)
        frac = float("0." + fr[:9])
    else:
        sec, frac = rest, 0.0
    return int(hh) * 3600 + int(mm) * 60 + int(sec) + frac


def dur_s(d):
    # ISO8601 "PT0.141715999S" -> seconds
    m = re.match(r"PT(?:(\d+)H)?(?:(\d+)M)?([\d.]+)S", d)
    if not m:
        return 0.0
    h, mi, s = m.groups()
    return int(h or 0) * 3600 + int(mi or 0) * 60 + float(s)


def quantile(sorted_vals, p):
    if not sorted_vals:
        return 0.0
    idx = p / 100.0 * (len(sorted_vals) - 1)
    lo = int(idx)
    hi = min(lo + 1, len(sorted_vals) - 1)
    frac = idx - lo
    return sorted_vals[lo] * (1 - frac) + sorted_vals[hi] * frac


def pct(xs, p):
    return quantile(sorted(xs), p)


def hms_to_s(hms):
    h, m, rest = hms.split(":")
    return int(h) * 3600 + int(m) * 60 + float(rest)


# ----------------------------------------------------------------- events
def jfr_events(jfr, types, tag, want_frames=False):
    cp = os.path.join(tag + ".pkl")
    if os.path.exists(cp):
        with open(cp, "rb") as f:
            return pickle.load(f)
    # --stack-depth 3: the alloc census needs only the top sites; the full
    # stacks (30+ frames x 100k events) blow the json.loads budget (the
    # OFF leg died at ~2 GB stdout on the b133 record)
    depth = "3" if want_frames else "0"
    out = subprocess.run(
        [JFR_BIN, "print", "--json", "--stack-depth", depth,
         "--events", types, jfr],
        capture_output=True, text=True, check=True).stdout
    d = json.loads(out)
    evs = d["recording"]["events"]
    parsed = []
    for e in evs:
        v = e["values"]
        th = v.get("sampledThread") or v.get("eventThread") or {}
        rec = dict(
            t=iso_s(v.get("startTime") or ""),
            dur=dur_s(v["duration"]) if "duration" in v else None,
            th=th.get("javaName") if isinstance(th, dict) else str(th),
            name=v.get("name"),
            cause=v.get("cause"),
            gcId=v.get("gcId"),
            cls=(v.get("objectClass") or {}).get("name"),
            weight=v.get("weight") or 0,
            machineTotal=v.get("machineTotal"),
            jvmUser=v.get("jvmUser"),
        )
        if want_frames:
            st = v.get("stackTrace") or {}
            rec["site"] = "|".join(
                ((fr.get("method") or {}).get("type") or {}).get("name", "?")
                + "#" + ((fr.get("method") or {}).get("name") or "?")
                for fr in (st.get("frames") or [])[:3])
        parsed.append(rec)
    with open(cp, "wb") as f:
        pickle.dump(parsed, f)
    return parsed


# ----------------------------------------------------------------- anchors
def parse_anchors(log):
    """Exact-tick anchors (tick, wall_s) + the measure-open wall (b128 form)."""
    anchors = []
    mo_wall = None
    with open(log, errors="replace") as f:
        for line in f:
            mt = re.match(r"\[(\d+:\d+:\d+) [A-Z]+\]:", line)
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
    (a, ta), (b, tb) = anchors[-2], anchors[-1]
    slope = (tb - ta) / (b - a)
    return ta + slope * (k - a) if k > b else None


# ----------------------------------------------------------------- census
def census(legdir, stem=None):
    base_file = sorted(glob.glob(os.path.join(legdir, "*_results_baseline.json")))
    if not base_file and os.path.exists(os.path.join(legdir, "baseline.json")):
        # the CI artifact layout: <run>/results/{baseline.json, server.log,
        # rec.jfr} — the census reads the dir directly
        base_file = [os.path.join(legdir, "baseline.json")]
        log = os.path.join(legdir, "server.log")
        jfr = os.path.join(legdir, "rec.jfr")
        cache = os.environ.get("CE134_CACHE") or os.path.join(
            legdir, "..", "..", "b134_cache")
        os.makedirs(cache, exist_ok=True)
        tag = lambda n: os.path.join(cache, legdir.rstrip("/").replace("/", "_") + "_" + n)
        return _census_core(base_file[0], log, jfr, tag)
    if not base_file:
        print("FATAL: no results json in", legdir)
        return
    if stem:
        base_file = [os.path.join(legdir, stem + "_results_baseline.json")]
    base_file = base_file[0]
    stem = os.path.basename(base_file)[: -len("_results_baseline.json")]
    log = os.path.join(legdir, stem + "_server.log")
    jfr = os.path.join(legdir, stem + "_rec.jfr")
    cache = os.environ.get("CE134_CACHE") or os.path.join(legdir, "..", "b134_cache")
    os.makedirs(cache, exist_ok=True)
    tag = lambda n: os.path.join(cache, stem + "_" + n)
    _census_core(base_file, log, jfr, tag)


def _census_core(base_file, log, jfr, tag):
    base = json.load(open(base_file))
    tick_ms = base["tick_ms"]
    tick_cpu = base.get("tick_cpu_ms") or []
    mspt = base["mspt"]
    n = len(tick_ms)
    print(f"== {stem} ==")
    print(f"  judge: p50={mspt['p50']} p95={mspt['p95']} p99={mspt['p99']} "
          f"max={mspt['max']} mean={mspt['mean']} n={mspt['n']}")
    print(f"  sanity: mean(tick_ms)={sum(tick_ms)/n:.3f} sum={sum(tick_ms)/1000:.1f}s")

    # ---- bands -------------------------------------------------------
    p95_thr = mspt["p95"]
    p25, p75 = pct(tick_ms, 25), pct(tick_ms, 75)
    tail_idx = [i for i, v in enumerate(tick_ms) if v >= p95_thr]
    core_idx = [i for i, v in enumerate(tick_ms) if p25 <= v <= p75]

    # CPU/wall split per band (the b131 judge form; tick_cpu_ms may carry -1)
    print("  CPU/wall per band (tick_cpu_ms):")
    for gname, gidx in (("TAIL", tail_idx), ("CORE", core_idx),
                        ("ALL300", list(range(n)))):
        walls = [tick_ms[i] for i in gidx]
        cpus = [tick_cpu[i] for i in gidx if i < len(tick_cpu) and tick_cpu[i] >= 0]
        if not cpus:
            print(f"    {gname:7s} n={len(gidx)} wall_mean={sum(walls)/len(walls):7.2f} "
                  f"cpu: NO DATA")
            continue
        wm = sum(walls) / len(walls)
        cm = sum(cpus) / len(cpus)
        print(f"    {gname:7s} n={len(gidx)} wall_mean={wm:7.2f} cpu_mean={cm:7.2f} "
              f"cpu/wall={100.0*cm/wm:5.1f}% (wait {wm-cm:6.2f} ms/tick)")

    # ---- anchors & M balance ----------------------------------------
    anchors, mo_wall = parse_anchors(log)
    print("  anchors: " + (", ".join(f"t{t}@{v:.0f}" for t, v in anchors)
                           or "NONE (the OFF leg-class: cumsum binding)"))
    sum_ms = sum(tick_ms)
    tick_int = {}
    if len(anchors) >= 2:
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
        wm_, we_ = wall_of_tick(anchors, M), wall_of_tick(anchors, M + n)
        print(f"  BIND: M={M} -> measure ticks {M+1}..{M+n}; balance err "
              f"{best_err:.2f}s; wall(M)={wm_:.1f} vs open "
              f"{mo_wall if mo_wall else -1:.1f}; window wall {we_-wm_:.1f}s "
              f"vs judge sum {sum_ms/1000:.1f}s")
        anchors_ext = sorted(set(anchors + ([(M, mo_wall)] if mo_wall else [])))
        for i, v in enumerate(tick_ms):
            k = M + 1 + i
            w = wall_of_tick(anchors_ext, k)
            if w is None:
                w = wall_of_tick(anchors_ext, k - 1)
            if w is None:
                continue
            tick_int[k] = (w, w + v / 1000.0)
    else:
        # the OFF leg-class: no module belt anchors. The judge prints
        # measure-open (left edge) and BASELINE-DONE (right edge — the
        # b130 anchor lesson). The tick intervals ride the judge cumsum
        # (ticks are back-to-back: cum[i] - cum[i-1] = tick i-1 duration,
        # the b132 off-by-one lesson).
        done_wall = None
        with open(log, errors="replace") as f:
            for line in f:
                mt = re.match(r"\[(\d+:\d+:\d+) [A-Z]+\]:", line)
                if mt and "BASELINE-DONE" in line:
                    done_wall = hms_to_s(mt.group(1))
        if not mo_wall:
            print("  FATAL: no measure-open print for the cumsum binding")
            return
        cum = mo_wall
        for i, v in enumerate(tick_ms):
            tick_int[i] = (cum, cum + v / 1000.0)
            cum += v / 1000.0
        print(f"  BIND: cumsum from measure-open {mo_wall:.1f}; window end "
              f"{cum:.1f} vs BASELINE-DONE "
              f"{done_wall if done_wall else -1:.1f}")
    win_lo = min(ws for ws, _ in tick_int.values())
    win_hi = max(we for _, we in tick_int.values())
    tk = (lambda i: M + 1 + i) if len(anchors) >= 2 else (lambda i: i)
    tail_ticks = [tk(i) for i in tail_idx]
    print(f"  tail: {len(tail_idx)} ticks >= p95 {p95_thr} (window ticks "
          f"{tail_ticks[:6]}..{tail_ticks[-2:]}); core {len(core_idx)} ticks "
          f"in [{p25:.1f}..{p75:.1f}]")

    # ---- events ------------------------------------------------------
    gcps = jfr_events(jfr, "jdk.GCPhasePause", tag("gc"))
    gcs = jfr_events(jfr, "jdk.GarbageCollection", tag("gcc"))
    young = jfr_events(jfr, "jdk.YoungGarbageCollection", tag("ygc"))
    old = jfr_events(jfr, "jdk.OldGarbageCollection", tag("ogc"))
    allocs = jfr_events(jfr, "jdk.ObjectAllocationSample", tag("alloc"),
                        want_frames=True)
    parks = jfr_events(jfr, "jdk.ThreadPark", tag("park"), want_frames=True)
    vents = jfr_events(jfr, "jdk.JavaMonitorEnter", tag("mon"))
    waits = jfr_events(jfr, "jdk.JavaMonitorWait", tag("monw"))
    vmops = jfr_events(jfr, "jdk.VMOperation", tag("vm"))
    cpul = jfr_events(jfr, "jdk.CPULoad", tag("cpu"))
    execs = jfr_events(jfr, "jdk.ExecutionSample", tag("exec"))
    print(f"  events: gcPause={len(gcps)} GC={len(gcs)} young={len(young)} "
          f"old={len(old)} allocSamples={len(allocs)} parks={len(parks)} "
          f"mon={len(vents)}/{len(waits)} vmop={len(vmops)} cpu={len(cpul)} "
          f"exec={len(execs)}")

    # gcId -> label
    young_ids = {e["gcId"] for e in young}
    old_ids = {e["gcId"] for e in old}
    label_of = {}
    for e in gcs:
        cls = "Y" if e["gcId"] in young_ids else ("O" if e["gcId"] in old_ids else "?")
        label_of[e["gcId"]] = (cls, e["name"] or "?", (e["cause"] or "?")[:40])

    # ---- pause ledger ------------------------------------------------
    def pair_pause(p):
        # a pause belongs to the collection whose startTime matches the pause
        # start (STW young), or whose [start, start+dur] covers the pause
        # (old-cycle STW phases: remark/cleanup land INSIDE the cycle window)
        for e in gcs:
            gs, gd = e["t"], (e["dur"] or 0.0)
            if abs(gs - p["t"]) < 0.002:
                return e["gcId"], "STW-start"
            if gs - 0.003 <= p["t"] and p["t"] <= gs + gd + 0.003:
                return e["gcId"], "cycle-phase"
        return None, "unpaired"

    def ledger(ivs_list, title):
        tot = 0.0  # seconds of overlap
        rows = []
        for e in gcps:
            a, b = e["t"], e["t"] + (e["dur"] or 0.0)
            for ws, we in ivs_list:
                o = min(b, we) - max(a, ws)
                if o > 0:
                    tot += o
                    rows.append((e, o))
                    break
        print(f"  {title}: {len(rows)} pauses, {tot*1000.0:.1f} ms total "
              f"({tot*1000.0/(len(ivs_list) or 1):.2f} ms/tick amortized on "
              f"{len(ivs_list)} ticks)")
        bycls = defaultdict(lambda: [0, 0.0, []])
        for e, o in rows:
            gid, how = pair_pause(e)
            lab = label_of.get(gid, ("?", "?", "?")) if gid else ("?", "-", "unpaired")
            key = f"{lab[0]} {lab[1]} / {lab[2]}" + (
                f" [{how}]" if how == "cycle-phase" else "")
            c = bycls[key]
            c[0] += 1
            c[1] += e["dur"] * 1000.0
            c[2].append(e["dur"] * 1000.0)
        for key, (c, s, ds) in sorted(bycls.items(), key=lambda kv: -kv[1][1]):
            print(f"    {key:70s} n={c:3d} sum={s:8.1f}ms p50={pct(sorted(ds),50):6.1f} "
                  f"max={max(ds):6.1f}")
        # cadence of the in-window pauses
        starts = sorted(e["t"] for e, _ in rows)
        if len(starts) >= 3:
            d = [b - a for a, b in zip(starts, starts[1:])]
            print(f"    cadence: mean {sum(d)/len(d):.2f}s "
                  f"p50 {pct(sorted(d),50):.2f}s over {len(d)} gaps")
        return rows

    whole = [(0.0, 1e9)]
    ledger(whole, "PAUSE LEDGER whole-run")
    rows_win = ledger([(ws, we) for ws, we in tick_int.values()],
                      "PAUSE LEDGER measure-window")

    # ---- tail-tick co-rank ------------------------------------------
    print()
    print("  tail-tick co-rank (tick ms vs gc overlap ms):")
    print(f"  {'tick':>5s} {'ms':>7s} {'cpu':>7s} {'gc':>6s} {'resid':>7s}")
    for i in tail_idx:
        k = tk(i)
        iv = tick_int.get(k)
        if not iv:
            continue
        g = 0.0
        for e in gcps:
            a, b = e["t"], e["t"] + (e["dur"] or 0.0)
            o = min(b, iv[1]) - max(a, iv[0])
            if o > 0:
                g += o * 1000.0
        cpu = tick_cpu[i] if i < len(tick_cpu) and tick_cpu[i] >= 0 else float("nan")
        print(f"  {k:>5d} {tick_ms[i]:7.1f} {cpu:7.1f} {g:6.1f} "
              f"{tick_ms[i]-g:7.1f}")

    # ---- wait-owner ledger (who pays the wait mass per band) ---------
    def ov(ivs_list, evs, pred):
        total = 0.0
        for e in evs:
            if not pred(e) or e["dur"] is None:
                continue
            a, b = e["t"], e["t"] + e["dur"]
            for ws, we in ivs_list:
                o = min(b, we) - max(a, ws)
                if o > 0:
                    total += o
                    break
        return total * 1000.0

    st_park = lambda e: e["th"] == "Server thread"
    print()
    print("  WAIT-OWNER LEDGER (band wait from tick_cpu_ms vs the event ledger):")
    for gname, gidx in (("TAIL", tail_idx), ("CORE", core_idx),
                        ("ALL300", list(range(n)))):
        ivs = [tick_int[tk(i)] for i in gidx if tk(i) in tick_int]
        walls = sum(tick_ms[i] for i in gidx)
        cpus = sum(tick_cpu[i] for i in gidx
                   if i < len(tick_cpu) and tick_cpu[i] >= 0)
        wait = walls - cpus
        gc_ms = ov(ivs, gcps, lambda e: True)
        pk_ms = ov(ivs, parks, st_park)
        mon_ms = ov(ivs, vents, st_park) + ov(ivs, waits, st_park)
        unexp = wait - gc_ms - pk_ms - mon_ms
        print(f"    {gname:7s} wait={wait:8.1f}ms | gc={gc_ms:7.1f} "
              f"park={pk_ms:7.1f} mon={mon_ms:6.1f} "
              f"unexplained={unexp:8.1f} ({100.0*unexp/wait if wait else 0:.0f}%)")
    # ST park sites by total in-window overlap (the owner names)
    print("  ST park sites in-window (overlap ms by call site):")
    agg = defaultdict(float)
    ivs_all = [tick_int[tk(i)] for i in range(n) if tk(i) in tick_int]
    for e in parks:
        if not st_park(e):
            continue
        a, b = e["t"], e["t"] + (e["dur"] or 0.0)
        for ws, we in ivs_all:
            o = min(b, we) - max(a, ws)
            if o > 0:
                agg[(e.get("site") or "?")[:90]] += o * 1000.0
                break
    for site, ms in sorted(agg.items(), key=lambda kv: -kv[1])[:8]:
        print(f"    {ms:8.1f} ms  {site}")
    wk_park_ms = ov(ivs_all, parks,
                    lambda e: e["th"] and WORKER_RE.match(e["th"]))
    print(f"    (worker-pool parks in-window: {wk_park_ms:.1f} ms — context)")

    # the window-start cluster (the phase-flip warm-in class, leg-neutral)
    head = [tk(i) for i in range(min(10, n))]
    heads = ", ".join(f"t{k}={tick_ms[i]:.0f}/cpu{tick_cpu[i]:.0f}"
                      for i, k in enumerate(head) if k in tick_int
                      and i < len(tick_cpu))
    print(f"  window head 10 ticks (wall/cpu ms): {heads}")

    # ---- the unexplained-wait hunt -----------------------------------
    # (a) worker exec-sample density per band: the join-wait reads the
    #     worker progress — a join-bound tail tick has the workers BUSY.
    wk = lambda e: e["th"] and WORKER_RE.match(e["th"])
    per = 0.010  # ExecutionSample period fallback (the b128 10ms mode)
    if execs:
        from collections import Counter as _C
        ts = sorted(e["t"] for e in execs if e["th"] == "Server thread")
        d = _C()
        for a, b in zip(ts, ts[1:]):
            ms = round((b - a) * 1000)
            if 0 < ms < 100:
                d[ms] += 1
        if d:
            per = d.most_common(1)[0][0] / 1000.0
    print(f"  UNEXPLAINED-WAIT HUNT (exec period {per*1000:.0f} ms):")
    for gname, gidx in (("TAIL", tail_idx), ("CORE", core_idx)):
        ivs = [tick_int[tk(i)] for i in gidx if tk(i) in tick_int]
        wk_n = 0
        for e in execs:
            if not wk(e):
                continue
            for ws, we in ivs:
                if ws <= e["t"] <= we:
                    wk_n += 1
                    break
        st_n = 0
        for e in execs:
            if e["th"] != "Server thread":
                continue
            for ws, we in ivs:
                if ws <= e["t"] <= we:
                    st_n += 1
                    break
        wk_ms = wk_n * per * 1000.0
        st_ms = st_n * per * 1000.0
        print(f"    {gname:5s}: worker exec {wk_n:4d} samples = {wk_ms:6.1f} ms "
              f"= {wk_ms/len(gidx):6.2f} ms/tick aggregate; ST exec "
              f"{st_ms/len(gidx):6.2f} ms/tick")
    # (b) box saturation during the window (jdk.CPULoad, 1s cadence; the
    #     values are FRACTIONS 0-1 — x100 for the per-core percent scale)
    cl = [e for e in cpul if win_lo - 1 <= e["t"] <= win_hi + 1
          and e.get("machineTotal") is not None]
    if cl:
        mt = [e["machineTotal"] * 100.0 for e in cl]
        ju = [e["jvmUser"] * 100.0 for e in cl if e.get("jvmUser") is not None]
        print(f"    jdk.CPULoad in-window ({len(cl)} s-samples): "
              f"machineTotal mean {sum(mt)/len(mt):.0f}% max {max(mt):.0f}% "
              f"(4 cores = 400%), jvmUser mean "
              f"{sum(ju)/len(ju):.0f}% ({sum(ju)/len(ju)*4:.0f}% of 400%)" if ju
              else f"    jdk.CPULoad in-window ({len(cl)} s-samples): "
                   f"machineTotal mean {sum(mt)/len(mt):.0f}% max {max(mt):.0f}%")
    else:
        print("    jdk.CPULoad: no in-window samples")
    # (c) VMOperation (non-GC) overlap per band — the safepoint class
    for gname, gidx in (("TAIL", tail_idx), ("CORE", core_idx),
                        ("ALL300", list(range(n)))):
        ivs = [tick_int[tk(i)] for i in gidx if tk(i) in tick_int]
        vm = ov(ivs, vmops, lambda e: not (e.get("name") or "").startswith("GC"))
        print(f"    vmop(non-GC) {gname:7s}: {vm:7.1f} ms "
              f"({vm/(len(gidx) or 1):.2f} ms/tick)")
    # (d) the ST park duration histogram (the sub-threshold park class is
    #     invisible below the 1ms reveal threshold — the shape of the
    #     RECORDED parks hints at the loop structure)
    ds = sorted(e["dur"] * 1000.0 for e in parks
                if st_park(e) and e["dur"] is not None
                and win_lo <= e["t"] <= win_hi)
    if ds:
        bands = [(0, 1.5), (1.5, 3), (3, 6), (6, 12), (12, 40), (40, 1e9)]
        hist = []
        for lo, hi_ in bands:
            c = sum(1 for x in ds if lo <= x < hi_)
            hist.append(f"[{lo:g}-{hi_:g}):{c}")
        print(f"    ST parks in-window n={len(ds)} sum={sum(ds):.1f}ms "
              f"p50={pct(ds,50):.2f}ms histogram(1ms-bins): {' '.join(hist)}")
    def alloc_rank(title, pred):
        agg = defaultdict(lambda: [0, 0.0])
        thr = defaultdict(lambda: [0, 0.0])
        sites = defaultdict(lambda: defaultdict(float))
        tw = 0.0
        for e in allocs:
            if not pred(e):
                continue
            w = e["weight"] or 0
            agg[e["cls"] or "?"][0] += 1
            agg[e["cls"] or "?"][1] += w
            tw += w
            g = ("ST" if e["th"] == "Server thread"
                 else ("W" if e["th"] and WORKER_RE.match(e["th"]) else "O"))
            thr[g][0] += 1
            thr[g][1] += w
            sites[e["cls"] or "?"][e.get("site") or "?"] += w
        print(f"  {title}: total sampled weight {tw/1e6:.1f} MB")
        for g, (c, w) in sorted(thr.items(), key=lambda kv: -kv[1][1]):
            print(f"    thread {g}: n={c} weight={w/1e6:.1f} MB "
                  f"({100.0*w/tw if tw else 0:.1f}%)")
        top = sorted(agg.items(), key=lambda kv: -kv[1][1])[:10]
        for cls, (c, w) in top:
            share = 100.0 * w / tw if tw else 0
            print(f"    {cls:34s} n={c:5d} w={w/1e6:8.1f} MB ({share:4.1f}%)")
            for site, sw in sorted(sites[cls].items(), key=lambda kv: -kv[1])[:3]:
                print(f"        {sw/1e6:8.1f} MB  {site[:100]}")
        return tw

    n_win = len(tick_int)
    tw_win = alloc_rank("ALLOC RANK in-window (weight = sampled young bytes)",
                        lambda e: win_lo - 0.5 <= e["t"] <= win_hi + 0.5)
    alloc_rank("ALLOC RANK whole-run", lambda e: True)
    wall_s = sum_ms / 1000.0
    if tw_win:
        rate = tw_win / wall_s
        # in-window pause cadence
        starts = sorted(e["t"] for e, _ in rows_win)
        cad = (sum(b - a for a, b in zip(starts, starts[1:])) / (len(starts) - 1)
               if len(starts) >= 3 else 2.5)
        print(f"  young fill: {rate/1e6:.1f} MB/s over the window wall "
              f"{wall_s:.1f}s; at pause cadence {cad:.2f}s = "
              f"{rate*cad/1e6:.1f} MB allocated per pause interval")

    # ---- form-(c) arithmetic ------------------------------------------
    print()
    print("  FORM-(c) ARITHMETIC (the b127 compactor re-aim):")
    ysum = sum(e["dur"] for e, _ in rows_win
               if pair_pause(e)[0] in young_ids)
    ysum_all = sum(e["dur"] * 1000.0 for e, _ in rows_win
                   if pair_pause(e)[0] in young_ids)
    osum_all = sum(e["dur"] * 1000.0 for e, _ in rows_win
                   if pair_pause(e)[0] in old_ids)
    unpaired = sum(e["dur"] * 1000.0 for e, _ in rows_win
                   if pair_pause(e)[0] is None)
    print(f"    in-window pause mass: young-evac {ysum_all:.1f} ms, "
          f"old-cycle {osum_all:.1f} ms, unpaired {unpaired:.1f} ms")
    print(f"    compaction witness costs (b127/b133): boot slot 199-256 ms, "
          f"shutdown slot 942-1155 ms (~2.9 GB heap)")
    print(f"    re-aim on the young cadence: compaction {199}-{1155} ms "
          f"every {sum(b - a for a, b in zip(sorted(e['t'] for e, _ in rows_win), sorted(e['t'] for e, _ in rows_win)[1:]))/(max(1,len(rows_win)-1)):.2f}s "
          f"vs the pause p50 it would pre-pay — the ratio decides")


if __name__ == "__main__":
    stems = []
    for legdir in sys.argv[1:]:
        if os.path.exists(os.path.join(legdir, "baseline.json")):
            # the CI artifact layout: <run>/results/{baseline.json,
            # server.log, rec.jfr} — one leg per dir
            if legdir.rstrip("/") not in [d for d, _ in stems]:
                stems.append((legdir, None))
            continue
        for bf in sorted(glob.glob(os.path.join(legdir, "*_results_baseline.json"))):
            s = os.path.basename(bf)[: -len("_results_baseline.json")]
            if s not in stems:
                stems.append((legdir, s))
    for legdir, stem in stems:
        census(legdir, stem)
        print()
