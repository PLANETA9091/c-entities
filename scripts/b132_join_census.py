#!/usr/bin/env python3
"""b132 — THE JOIN-PARK CENSUS (queue-172 (3): the join-park diet form
follows the census — artifact-first on the b131 record, zero flights).

SOURCES (ONE record, the b131 ON leg — run 51632843986, the era stack +
qgc + jfr + reveal + pgf, mixed-200k):
  1. jdk.ThreadPark threshold=1ms (the b129 reveal form): the tick
     thread's park cohort BY SITE (the join family: rvDrainApply /
     rvWalkFork; the Paper pool: recordTaskExecutionTime..., the vanilla
     waitForTasks / linearLongBackoff / AQLS).
  2. jdk.GCPhasePause + jdk.ExecuteVMOperation + jdk.SafepointBegin:
     the stop-the-world windows. THE CONTAINMENT question: how much of
     each park's wall sits INSIDE a pause/vmop window (the inflated
     class) vs OUTSIDE (the genuine join-wait: the worker skew + the
     poll-quantum oversleep) — THE DIET CEILING.
  3. The judge (baseline.json tick_ms + tick_cpu_ms): the per-tick
     binding (the piecewise-linear wall axis over the exact-tick belt
     anchors — the b128 lesson: the console prints drift, the anchors
     bind) and the tail/core split with the tick-precise CPU.

VERDICT NUMBERS:
  - the park mass per site (n/sum/p50/p95/max) in the measure band;
  - the duration bands (the bimodality check against the b128 20-39
    empty band);
  - the monsters (>=20ms) each classified GC / VMOP / sched by the
    containment share;
  - per-tick join-park sums: mean / core / tail, with the judge
    wall+cpu of the tail ticks;
  - the parks-per-tick count (the poll churn, the b129 5.1/tick read);
  - the witnesses: the monitors/sleep cohort in band (the b129 zeros),
    the OFF leg's own park cohort (the leg-class check).

Usage: b132_join_census.py <on.jfr> <on.log> <on_baseline.json>
              [--off <off.jfr>] [--cache DIR]
"""
import json
import os
import re
import subprocess
import sys

JDK = "/home/z/my-project/work/jdk/jdk-25.0.5.1+2"
JFR_BIN = os.path.join(JDK, "bin", "jfr")
CACHE = os.environ.get("CE132_CACHE", "/home/z/my-project/work/b132/cache")
os.makedirs(CACHE, exist_ok=True)

# the join family + the known park sites (the FIRST frame match wins)
SITES = [
    ("rvDrainApply", re.compile(r"rvDrainApply")),
    ("rvWalkFork", re.compile(r"rvWalkFork")),
    ("rvStampFork", re.compile(r"rvStampFork")),
    ("sfFork", re.compile(r"sfFork")),
    ("tparDrain", re.compile(r"tparDrain")),
    ("recTaskExecWait", re.compile(r"recordTaskExecutionTime")),
    ("linearLongBackoff", re.compile(r"linearLongBackoff")),
    ("waitForTasks", re.compile(r"waitForTasks")),
    ("aqlsAcquire", re.compile(r"acquire")),
]


def _cls_name(v):
    if isinstance(v, dict):
        return v.get("name") or v.get("type") or str(v)
    return v or ""


def iso_s(stamp):
    time_part = stamp.rstrip("Z").split("T")[1]
    hh, mm, rest = time_part.split(":")
    if "." in rest:
        sec, fr = rest.split(".", 1)
        frac = float("0." + fr[:9])
    else:
        sec, frac = rest, 0.0
    return int(hh) * 3600 + int(mm) * 60 + int(sec) + frac


def dur_s(d):
    m = re.match(r"PT(?:(\d+)H)?(?:(\d+)M)?([\d.]+)S", d or "")
    if not m:
        return 0.0
    h, mi, s = m.groups()
    return int(h or 0) * 3600 + int(mi or 0) * 60 + float(s)


def jfr_events(jfr, types, tag):
    # the cache tag carries the RECORD's identity (the basename + size) —
    # the b132 census bug: two records sharing the default cache dir and the
    # same tag ("on_gc") swapped their cached event sets silently
    import pickle
    ident = f"{os.path.basename(jfr)}_{os.path.getsize(jfr)}"
    cp = os.path.join(CACHE, ident.replace('.', '_') + "_" + tag + ".pkl")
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
        for fr in (st.get("frames") or [])[:10]:
            m = fr.get("method") or {}
            cls = ((m.get("type") or {}).get("name") or "?")
            frames.append(cls + "#" + (m.get("name") or "?"))
        parsed.append(dict(
            t=iso_s(v.get("startTime") or ""),
            dur=dur_s(v.get("duration")),
            th=th.get("javaName") or "?",
            frames=frames,
            opname=(v.get("operation") or v.get("name")
                    or v.get("vmOperation") or ""),
            caller=(v.get("caller") or {}).get("javaName")
                   if isinstance(v.get("caller"), dict) else
                   (v.get("caller") or ""),
            cls=_cls_name(v.get("redefinedClass")),
        ))
    import pickle
    with open(cp, "wb") as f:
        pickle.dump(parsed, f)
    return parsed


def hms_to_s(hms):
    h, m, rest = hms.split(":")
    return int(h) * 3600 + int(m) * 60 + float(rest)


def parse_anchors(log):
    anchors = []
    mo_wall = None
    for line in open(log, errors="replace"):
        mt = re.match(r"\[(\d+:\d+:\d+)[^\]]*\]:", line)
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
    if k <= anchors[0][0]:
        return None
    for (a, ta), (b, tb) in zip(anchors, anchors[1:]):
        if a <= k <= b:
            return ta + (tb - ta) * (k - a) / (b - a)
    (a, ta), (b, tb) = anchors[-2], anchors[-1]
    slope = (tb - ta) / (b - a)
    return ta + slope * (k - a) if k > b else None


def pct(vals, p):
    s = sorted(vals)
    if not s:
        return 0.0
    idx = p / 100.0 * (len(s) - 1)
    lo = int(idx)
    hi = min(lo + 1, len(s) - 1)
    frac = idx - lo
    return s[lo] * (1 - frac) + s[hi] * frac


def fmt(x):
    return f"{x:.1f}"


def site_of(frames):
    for f in frames:
        for name, rx in SITES:
            if rx.search(f):
                return name
        if "LockSupport" in f or "park" in f.lower():
            continue  # skip the park machinery frames
        return "other:" + f.split("#")[-1][:28]
    return "unknown"


def overlap(a0, a1, b0, b1):
    return max(0.0, min(a1, b1) - max(a0, b0))


def main():
    args = sys.argv[1:]
    on_jfr, on_log, on_json = args[0], args[1], args[2]
    off_jfr = None
    if "--off" in args:
        off_jfr = args[args.index("--off") + 1]

    # ---------------- the axis ----------------
    anchors, mo_wall = parse_anchors(on_log)
    base = json.load(open(on_json))
    tick_ms = base["tick_ms"]
    tick_cpu = base.get("tick_cpu_ms", [])
    n = len(tick_ms)
    cum = [0.0]
    for w in tick_ms:
        cum.append(cum[-1] + w)
    # find the measure's first tick number: the judge index 0's END wall
    # (open + tick_ms[0]) matched against the anchors
    best, k0 = 1e9, None
    if mo_wall is not None:
        target = mo_wall + tick_ms[0] / 1000.0
        for k in range(anchors[0][0], anchors[-1][0]):
            w = wall_of_tick(anchors, k)
            if w is None:
                continue
            if abs(w - target) < best:
                best, k0 = abs(w - target), k
    print("== B132 THE JOIN-PARK CENSUS (the b131 record, zero flights) ==")
    print(f"  measure-open wall {mo_wall:.0f}s, judge sum {cum[-1]:.1f}s, "
          f"n={n} ticks; first-tick match k0={k0} (err {best:.2f}s)")
    drifts = []
    if k0 is not None:
        for (tk, tw) in anchors:
            if k0 <= tk <= k0 + n:
                j = tk - k0
                if 1 <= j <= n:
                    judge_end = mo_wall + cum[j] / 1000.0
                    drifts.append((tk, judge_end - tw))
        print("  anchor drift (judge cumsum - anchor wall, s): "
              + ", ".join(f"T{tk}:{d:+.2f}" for tk, d in drifts))

    # ---------------- the windows ----------------
    parks_ev = jfr_events(on_jfr, "jdk.ThreadPark", "on_parks")
    gc_ev = jfr_events(on_jfr, "jdk.GCPhasePause", "on_gc")
    vm_ev = jfr_events(on_jfr, "jdk.ExecuteVMOperation", "on_vmop")
    sp_ev = jfr_events(on_jfr, "jdk.SafepointBegin", "on_sp")
    mon_ev = jfr_events(
        on_jfr, "jdk.JavaMonitorEnter,jdk.JavaMonitorWait", "on_mon")
    sleep_ev = jfr_events(on_jfr, "jdk.ThreadSleep", "on_sleep")
    conc_ev = jfr_events(on_jfr, "jdk.GCPhaseConcurrent", "on_conc")
    redef_ev = jfr_events(on_jfr, "jdk.ClassRedefinition,jdk.RetransformClasses",
                          "on_redef")

    tick_lo, tick_hi = k0 + 1, k0 + n  # the tick numbers of the judge window
    w_lo = wall_of_tick(anchors, tick_lo - 1)
    w_hi = wall_of_tick(anchors, tick_hi)
    print(f"  analyzed wall band: {w_lo:.0f}..{w_hi:.0f}s "
          f"(ticks {tick_lo}..{tick_hi})")

    def in_band(t):
        return w_lo <= t <= w_hi

    st_parks = [e for e in parks_ev
                if e["th"] == "Server thread" and in_band(e["t"])]
    pauses = [(e["t"], e["t"] + e["dur"], e["dur"]) for e in gc_ev
              if in_band(e["t"])]
    vmops = [(e["t"], e["t"] + e["dur"], e["dur"], e["opname"])
             for e in vm_ev if in_band(e["t"])]
    print(f"  parks(tick thread, band): {len(st_parks)}; pauses: "
          f"{len(pauses)} ({sum(p[2] for p in pauses) * 1000:.0f} ms); "
          f"vmops: {len(vmops)} "
          f"({sum(v[2] for v in vmops) * 1000:.0f} ms)")

    # ---------------- the cohort by site ----------------
    cohorts = {}
    for e in st_parks:
        site = site_of(e["frames"])
        cohorts.setdefault(site, []).append(e)
    print(f"\n== PARK COHORT BY SITE (tick thread, measure band, "
          f"{len(st_parks)} events) ==")
    rows = sorted(cohorts.items(), key=lambda kv: -sum(
        e["dur"] for e in kv[1]))
    for site, evs in rows:
        durs = sorted(e["dur"] for e in evs)
        tot = sum(durs)
        print(f"  {site:<34} n={len(evs):>5}  sum={tot * 1000:>8.0f}ms  "
              f"p50={pct(durs, 50) * 1000:>6.1f}  p95={pct(durs, 95) * 1000:>6.1f}"
              f"  max={durs[-1] * 1000:>7.1f}ms"
              f"  ({tot / max(1e-9, w_hi - w_lo) * 1000:.2f} ms/s of the band wall)")

    # ---------------- the duration bands ----------------
    print("\n== DURATION BANDS (tick thread parks, count / sum ms) ==")
    bands = [(0.001, 0.002), (0.002, 0.005), (0.005, 0.01),
             (0.01, 0.02), (0.02, 0.04), (0.04, 1.0)]
    for lo, hi in bands:
        evs = [e for e in st_parks if lo <= e["dur"] < hi]
        print(f"  [{lo * 1000:>4.0f}-{hi * 1000:<4.0f}ms) n={len(evs):>5} "
              f"sum={sum(e['dur'] for e in evs) * 1000:>8.0f}")

    # ---------------- the containment ----------------
    print("\n== CONTAINMENT (park wall inside GC pause / VM-op windows) ==")
    cls_tot = {"GC": 0.0, "VMOP": 0.0, "sched": 0.0}
    cls_n = {"GC": 0, "VMOP": 0, "sched": 0}
    cls_site = {}
    monsters = []
    for e in st_parks:
        p0, p1 = e["t"], e["t"] + e["dur"]
        inside_gc = sum(overlap(p0, p1, a, b) for a, b, _ in pauses)
        inside_vm = sum(overlap(p0, p1, a, b) for a, b, _, _ in vmops)
        inside = max(inside_gc, inside_vm)
        cls = ("GC" if inside_gc >= 0.5 * e["dur"]
               else "VMOP" if inside_vm >= 0.5 * e["dur"] else "sched")
        cls_tot[cls] += e["dur"]
        cls_n[cls] += 1
        site = site_of(e["frames"])
        cs = cls_site.setdefault(site, {"GC": 0.0, "VMOP": 0.0,
                                        "sched": 0.0})
        cs[cls] += e["dur"]
        if e["dur"] >= 0.02:
            monsters.append((e, inside_gc, inside_vm, cls))
    tot_all = sum(cls_tot.values())
    print(f"  GC-contained    n={cls_n['GC']:>5} sum={cls_tot['GC'] * 1000:>8.0f}ms "
          f"({cls_tot['GC'] / max(1e-9, tot_all) * 100:.1f}%)")
    print(f"  VMOP-contained  n={cls_n['VMOP']:>5} sum={cls_tot['VMOP'] * 1000:>8.0f}ms "
          f"({cls_tot['VMOP'] / max(1e-9, tot_all) * 100:.1f}%)")
    print(f"  sched (outside) n={cls_n['sched']:>5} sum={cls_tot['sched'] * 1000:>8.0f}ms "
          f"({cls_tot['sched'] / max(1e-9, tot_all) * 100:.1f}%)  <- THE DIET CEILING")
    print("  by site:")
    for site, cs in sorted(cls_site.items(),
                           key=lambda kv: -sum(kv[1].values())):
        s = sum(cs.values())
        print(f"    {site:<34} GC={cs['GC'] * 1000:>7.0f} "
              f"VMOP={cs['VMOP'] * 1000:>7.0f} sched={cs['sched'] * 1000:>7.0f} "
              f"(total {s * 1000:.0f}ms)")

    print(f"\n== MONSTERS (>=20ms, {len(monsters)} events) ==")
    for e, ig, iv, cls in sorted(monsters, key=lambda m: -m[0]["dur"]):
        print(f"  t={e['t']:.3f} dur={e['dur'] * 1000:6.1f}ms [{cls:>5}] "
              f"site={site_of(e['frames']):<16} insideGC={ig * 1000:6.1f} "
              f"insideVMOP={iv * 1000:6.1f}")

    # ---------------- the per-tick binding ----------------
    print("\n== PER-TICK JOIN PARKS (rvDrainApply+rvWalkFork, "
          "the piecewise-linear anchor axis) ==")
    tick_park = [0.0] * (n + 1)
    tick_n = [0] * (n + 1)
    for e in st_parks:
        site = site_of(e["frames"])
        if site not in ("rvDrainApply", "rvWalkFork"):
            continue
        mid = e["t"] + e["dur"] / 2
        j = None
        for i in range(n):
            t0 = mo_wall + cum[i] / 1000.0
            t1 = mo_wall + cum[i + 1] / 1000.0
            if t0 <= mid <= t1:
                j = i
                break
        if j is None:
            continue
        tick_park[j] += e["dur"] * 1000
        tick_n[j] += 1
    walls = tick_ms[1:]
    core_n = 0
    core_park, core_wall, core_cpu = 0.0, 0.0, 0.0
    tail = []
    p95w = pct(tick_ms, 95)
    for i in range(1, n):
        w = tick_ms[i]
        if w >= p95w:
            tail.append(i)
        elif pct(tick_ms, 25) <= w <= pct(tick_ms, 75):
            core_n += 1
            core_park += tick_park[i]
            core_wall += w
            core_cpu += tick_cpu[i] if i < len(tick_cpu) else 0
    mean_park = sum(tick_park) / max(1, n - 1)
    mean_nparks = sum(tick_n) / max(1, n - 1)
    print(f"  mean park sum/tick {mean_park:.2f}ms, parks/tick "
          f"{mean_nparks:.2f} (the b129 read: 5.1)")
    if core_n:
        print(f"  CORE (p25-p75 wall, n={core_n}): mean park "
              f"{core_park / core_n:.2f}ms/tick (wall {core_wall / core_n:.1f} "
              f"cpu {core_cpu / core_n:.1f})")
    if tail:
        tp = sum(tick_park[i] for i in tail) / len(tail)
        print(f"  TAIL (>=p95 {p95w:.1f}ms, n={len(tail)}): mean park {tp:.2f}"
              f"ms/tick")
        for i in tail[:16]:
            cpu = tick_cpu[i] if i < len(tick_cpu) else -1
            print(f"    tick {tick_lo + i - 1}: wall {tick_ms[i]:7.1f}ms "
                  f"cpu {cpu:6.1f}ms  joinpark {tick_park[i]:7.2f}ms "
                  f"({tick_n[i]} parks)")

    # ---------------- the op->tick map ----------------
    print("\n== REDefineClasses OP -> TICK MAP (the 55 in-band ops) ==")
    op_rows = []
    for e in vm_ev:
        if e["opname"] != "RedefineClasses" or not in_band(e["t"]):
            continue
        mid = e["t"] + e["dur"] / 2
        j = None
        for i in range(n):
            t0 = mo_wall + cum[i] / 1000.0
            t1 = mo_wall + cum[i + 1] / 1000.0
            if t0 <= mid <= t1:
                j = i
                break
        op_rows.append((e["t"], e["dur"] * 1000, j))
    tail_set = set(tail)
    ops_per_tick = {}
    for _, _, j in op_rows:
        if j is not None:
            ops_per_tick[j] = ops_per_tick.get(j, 0) + 1
    n_tail_ops = sum(k for j, k in ops_per_tick.items() if j in tail_set)
    multi = {j: k for j, k in ops_per_tick.items() if k >= 2}
    print(f"  ops={len(op_rows)}, ops landing in TAIL ticks: {n_tail_ops}, "
          f"ticks with >=2 ops: {len(multi)}")
    for t, dms, j in op_rows[:60]:
        w = tick_ms[j] if j is not None else -1
        tag = "TAIL" if j in tail_set else ""
        print(f"    op @{t:.3f} {dms:6.1f}ms -> tick "
              f"{tick_lo + j - 1 if j is not None else '?'} wall {w:7.1f}ms {tag}")

    # ---------------- the witnesses ----------------
    mon_t = [e for e in mon_ev if e["th"] == "Server thread" and in_band(e["t"])]
    sl_t = [e for e in sleep_ev if e["th"] == "Server thread" and in_band(e["t"])]
    print(f"\n== WITNESS: monitors(tick thread, band)={len(mon_t)} "
          f"sleep={len(sl_t)} (the b129 zeros)")
    for e in mon_t[:6]:
        print(f"    {e['t']:.3f} {e['dur'] * 1000:.2f}ms "
              f"{site_of(e['frames'])}")

    # ---------------- the VM-op breakdown ----------------
    print("\n== VM-OPERATIONS (band, by name: n / sum / p50 / max) ==")
    by_op = {}
    for a, b, d, name in vmops:
        by_op.setdefault(name, []).append(d)
    for name, ds in sorted(by_op.items(), key=lambda kv: -sum(kv[1])):
        ds = sorted(ds)
        print(f"  {name:<40} n={len(ds):>3}  sum={sum(ds) * 1000:>7.0f}ms  "
              f"p50={pct(ds, 50) * 1000:>6.1f}  max={ds[-1] * 1000:>7.1f}")
    print("  GC pauses (band): "
          + ", ".join(f"{d * 1000:.0f}" for _, _, d in sorted(
              pauses, key=lambda p: p[0])) + " ms")
    redefs = [(e["t"], e["t"] + e["dur"], e["dur"], e["caller"])
              for e in vm_ev if e["opname"] == "RedefineClasses"
              and in_band(e["t"])]
    if redefs:
        callers = {}
        for _, _, _, c in redefs:
            callers[c] = callers.get(c, 0) + 1
        print(f"  RedefineClasses callers (band, n={len(redefs)}): "
              + ", ".join(f"{k}x{v}" for k, v in callers.items()))
    print(f"  ClassRedefinition/Retransform events whole record: "
          f"{len(redef_ev)}; in-band {sum(1 for e in redef_ev if in_band(e['t']))}")
    inb_redef = [e for e in redef_ev if in_band(e["t"])]
    if inb_redef:
        durs = sorted(e["dur"] for e in inb_redef)
        print(f"    in-band redef event duration: sum {sum(durs) * 1000:.0f}ms "
              f"p50 {pct(durs, 50) * 1000:.1f} max {durs[-1] * 1000:.1f}")
        byc = {}
        for e in inb_redef:
            if e.get("cls"):
                byc.setdefault(e["cls"], 0)
                byc[e["cls"]] += 1
        for c, k in sorted(byc.items(), key=lambda kv: -kv[1]):
            print(f"      {c}: x{k}")
    print("  GCPhaseConcurrent (band, by name):")
    conc = [(e["t"], e["t"] + e["dur"], e["dur"], e["opname"])
            for e in conc_ev if in_band(e["t"])]
    by_c = {}
    for a, b, d, name in conc:
        by_c.setdefault(name, []).append(d)
    for name, ds in sorted(by_c.items(), key=lambda kv: -sum(kv[1])):
        print(f"    {name:<40} n={len(ds):>3}  sum={sum(ds) * 1000:>7.0f}ms "
              f"p50={pct(sorted(ds), 50) * 1000:.1f}")

    # ---------------- per-tick VM-op + GC overlap ----------------
    print("\n== PER-TICK STOP-THE-WORLD OVERLAP "
          "(wall - cpu - joinpark - stw residual) ==")
    tick_stw = [0.0] * (n + 1)
    for i in range(n):
        t0 = mo_wall + cum[i] / 1000.0
        t1 = mo_wall + cum[i + 1] / 1000.0
        s = sum(overlap(t0, t1, a, b) for a, b, _ in pauses)
        s += sum(overlap(t0, t1, a, b) for a, b, _, _ in vmops)
        tick_stw[i] = s * 1000
    mean_stw = sum(tick_stw) / max(1, n)
    print(f"  mean STW/tick {mean_stw:.2f}ms")
    if tail:
        ts = sum(tick_stw[i] for i in tail) / len(tail)
        print(f"  TAIL mean STW {ts:.2f}ms/tick")
        for i in tail[:16]:
            cpu = tick_cpu[i] if i < len(tick_cpu) else -1
            print(f"    tick {tick_lo + i - 1}: wall {tick_ms[i]:7.1f}ms "
                  f"cpu {cpu:6.1f}ms  stw {tick_stw[i]:7.1f}ms "
                  f"residual {tick_ms[i] - cpu - tick_stw[i]:8.1f}ms")

    # ---------------- the tail forensics ----------------
    print("\n== TAIL FORENSICS (all events inside the first 6 tail ticks' "
          "windows) ==")
    all_pauses = [(e["t"], e["t"] + e["dur"], f"pause {e['dur'] * 1000:.0f}ms")
                  for e in gc_ev]
    all_conc = [(e["t"], e["t"] + e["dur"],
                 f"conc {e['opname']} {e['dur'] * 1000:.0f}ms") for e in conc_ev]
    all_ops = [(e["t"], e["t"] + e["dur"],
                f"op {e['opname']} {e['dur'] * 1000:.0f}ms by {e['caller']}")
               for e in vm_ev if e["dur"] > 0.001]
    for i in tail[:6]:
        t0 = mo_wall + cum[i] / 1000.0
        t1 = mo_wall + cum[i + 1] / 1000.0
        print(f"  tick {tick_lo + i - 1} wall {tick_ms[i]:.0f}ms "
              f"[{t0:.3f}..{t1:.3f}]:")
        for evs in (all_ops, all_pauses, all_conc):
            for a, b, lab in evs:
                if overlap(t0, t1, a, b) > 0.002:
                    print(f"      {lab} @{a:.3f}")
        for e in st_parks:
            if overlap(t0, t1, e["t"], e["t"] + e["dur"]) > 0.002:
                print(f"      park {site_of(e['frames'])} "
                      f"{e['dur'] * 1000:.1f}ms @{e['t']:.3f}")

    if off_jfr:
        off_parks = jfr_events(off_jfr, "jdk.ThreadPark", "off_parks")
        off_ev = [e for e in off_parks if e["th"] == "Server thread"]
        if off_ev:
            durs = sorted(e["dur"] for e in off_ev)
            print(f"== OFF LEG WITNESS: Server-thread parks whole record: "
                  f"{len(off_ev)}, sum {sum(durs) * 1000:.0f}ms, "
                  f"p50 {pct(durs, 50) * 1000:.1f}ms, max {durs[-1] * 1000:.1f}ms")
        off_vm = jfr_events(off_jfr, "jdk.ExecuteVMOperation", "off_vmop")
        off_by = {}
        for e in off_vm:
            off_by.setdefault(e["opname"], []).append(e["dur"])
        print("== OFF LEG VM-OPS (whole record, by name) ==")
        for name, ds in sorted(off_by.items(), key=lambda kv: -sum(kv[1])):
            print(f"  {name:<40} n={len(ds):>3}  sum={sum(ds) * 1000:>7.0f}ms "
                  f"max={max(ds) * 1000:.1f}")


if __name__ == "__main__":
    main()
