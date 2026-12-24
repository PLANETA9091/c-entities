#!/usr/bin/env python3
"""b133 — THE SELFS CPU RE-PRICE (queue-172 (2), the p50 front).

Artifact-first on the CLEAN record: run 281 / 51650695974 ON leg (the
verifier storm dead by b132 — the b131 record's tail was storm-polluted,
this record is the honest CPU attribution base). Zero new flights.

SOURCES (one record, the era stack + qgc + jfr + reveal + pgf + vrDiet):
  1. jdk.ExecutionSample --stack-depth 64 (jfr print text): Server-thread
     samples in the measure band -> the selfs FAMILIES (the b128
     classification) + the five DEEPEST BODY frames (the b122 form);
     ce-r6-w* worker samples reaching the bodies -> the RV-pool side.
  2. jdk.NativeMethodSample --stack-depth 64: the native-Rust leaves in
     band (the b129 form: nativeFlush/nativeItemTick/quietSweep/mergeScan/
     walkPrep...) per thread, ST chains site<-c1<-c2.
  3. PGFC lines in the server.log: per-2s-window per-thread cpuMs
     (procfs-honest) — the thread-level CPU anchors in band (ST sum
     cross-checks the judge; ce-r6-w* sum = the worker CPU anchor).
  4. The judge (baseline.json tick_ms + tick_cpu_ms, 300 measure ticks):
     band wall/cpu totals; CORE (p25-p75 wall) / TAIL (>=p95) split.

THE CPU ATTRIBUTION FORM (the b131 lesson: wall ranks re-price by the CPU
coefficient; period-free for the ST side):
  family_cpu = family_samples / total_ST_samples_band * ST_cpu_band
  family_mstick = family_cpu / 300
  worker side: family share x ce-r6-w* PGFC cpu sum in band.

VERDICT NUMBERS:
  - the selfs CPU rank table: tracker (incl rvDrainApply) / walk /
    itemFlush / unsafe-guard / intersects / ce-mirror / other, ST side
    ms/tick + the five-body deepest-frame rank;
  - the native leaf rank in band (ST + all threads);
  - the worker-side family shares (the conveyor CPU outside the tick
    thread);
  - the judge CORE/TAIL cpu/wall split (the b131 form on the clean day);
  - the tb=/tc=/tc2=/l106= tracker counters (whole-run witnesses, the
    diet design volume).

Usage: b133_selfs_cpu_census.py <on_exec.txt> <on_native.txt>
                                <on_server.log> <on_baseline.json>
"""
import json
import os
import re
import sys
from collections import Counter, defaultdict

BODY_PREFIX = "dev.planeta9091.centities.CeHooks."
BODY_NAMES = [
    "newTrackerTick$",
    "trackerDispatch",
    "rvDrainApply",
    "itemTickFlush",
    "tickListForEach",
]

# the body-ownership form (the b122 deepest form, adapted to the RAW jfr
# print frame text 'dev.planeta9091.centities.CeHooks.body(...)'):
# the OUTERMOST (bottom-most) CeHooks body frame owns the sample — the
# vanilla leaves UNDER the body (called by it) are part of the body's cost.
# The b128 family preds were written for the JSON frame form 'CeHooks#m'
# and misown body-owned samples when reused verbatim on raw text (the
# getEntities pred steals from the tracker body, tickListForEach/ce-mirror
# vanish) — the b133 form: BODY first, then the residual families.
BODY_RX = [
    ("tracker", re.compile(r"CeHooks\.(newTrackerTick\$|trackerDispatch|rvDrainApply)")),
    ("itemFlush", re.compile(r"CeHooks\.(itemTickFlush|nativeMobBoundary)")),
    ("ticklist", re.compile(r"CeHooks\.tickListForEach")),
    ("spServe", re.compile(r"CeHooks\.spServe")),
    ("rosterWalk", re.compile(r"CeHooks\.rosterWalk")),
]

# the residual families for NON-body-owned samples (the raw-text forms;
# the intersects family = the vanilla AABB/block work OUTSIDE the self
# bodies — inside bodies it is a leaf bucket, not a family)
FAMILIES = [
    ("unsafe-guard", lambda f: f.startswith("sun.misc.Unsafe")
        or f.startswith("jdk.internal.misc.Unsafe")),
    ("walk", lambda f: "wvlWalk" in f),
    ("intersects", lambda f: ("AABB.intersects" in f)
        or ("forEachBlockIntersectedBetween" in f)),
    ("ce-other", lambda f: "dev.planeta9091.centities.CeHooks." in f),
]

NATIVE_LEAVES = [
    ("nativeFlush", re.compile(r"nativeFlush")),
    ("flushUpTo", re.compile(r"flushUpTo")),
    ("nativeItemTick", re.compile(r"nativeItemTick")),
    ("quietSweep", re.compile(r"quietSweep")),
    ("mergeScan", re.compile(r"mergeScan")),
    ("walkPrep", re.compile(r"walkPrep")),
    ("trackerBatch", re.compile(r"trackerBatch")),
    ("yield0", re.compile(r"yield0")),
]

WORKER_RX = re.compile(r"ce-r6-w\d+")


def hms_to_s(stamp):
    t = stamp.split(" ")[0]
    h, m, sec = t.split(":")
    return int(h) * 3600 + int(m) * 60 + float(sec)


def parse_exec_text(path, marker="jdk.ExecutionSample"):
    """(thread, t, frames-top-first) per event of the marker type."""
    out = []
    th = None
    t = None
    frames = None
    for line in open(path, errors="replace"):
        if line.startswith(marker):
            if frames:
                out.append((th, t, frames))
            frames = []
            th = None
            t = None
        elif line.startswith("  startTime = "):
            try:
                t = hms_to_s(line.split("=", 1)[1].strip())
            except Exception:
                t = None
        elif line.startswith('  sampledThread = "'):
            m = re.match(r'  sampledThread = "([^"]*)"', line)
            if m:
                th = m.group(1)
        elif frames is not None and line.strip() == "]":
            out.append((th, t, frames))
            frames = None
        elif frames is not None and line.startswith("    "):
            s = re.sub(r" line: \d+$", "", line.strip())
            if s:
                frames.append(s)
    if frames:
        out.append((th, t, frames))
    return out


def parse_nat_text(path):
    """(thread, t, frames-top-first) per jdk.NativeMethodSample."""
    return parse_exec_text(path, marker="jdk.NativeMethodSample")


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
    for tick, tt in sorted(anchors):
        dedup.setdefault(tick, tt)
    return sorted(dedup.items()), mo_wall


def axis_of_tick(anchors, k):
    """Piecewise-linear wall of absolute tick k (the b128 bind)."""
    if k <= anchors[0][0]:
        return None
    for (a, ta), (b, tb) in zip(anchors, anchors[1:]):
        if a <= k <= b:
            return ta + (tb - ta) * (k - a) / (b - a)
    (a, ta), (b, tb) = anchors[-2], anchors[-1]
    slope = (tb - ta) / (b - a)
    return ta + slope * (k - a) if k > b else None


def tick_of_wall(anchors, w):
    """Invert the axis: the absolute tick at wall w."""
    for (a, ta), (b, tb) in zip(anchors, anchors[1:]):
        if ta <= w <= tb:
            return a + (b - a) * (w - ta) / (tb - ta)
    return None


def parse_pgfc(log):
    """[(wall_s, cpuMs, {thread: cpu})] — the window WALL comes from the
    line's own console timestamp (the w-index x 2s anchors at the PGF
    start, NOT at midnight — the v1 bug read 0 windows in band)."""
    out = []
    rx = re.compile(r"PGFC w=(\d+) cpuMs=(\d+) thr=(.*?)(?: idle=(\d+))?$")
    for line in open(log, errors="replace"):
        m = rx.search(line)
        if not m:
            continue
        mt = re.match(r"\[(\d+):(\d+):(\d+)[^\]]*\]:", line)
        if mt:
            wall = int(mt.group(1)) * 3600 + int(mt.group(2)) * 60 \
                + int(mt.group(3))
        else:
            wall = None
        cpu = int(m.group(2))
        thr = {}
        for tok in m.group(3).split(";"):
            if ":" not in tok:
                continue
            name, c = tok.rsplit(":", 1)
            try:
                thr[name] = int(c)
            except ValueError:
                pass
        if wall is not None:
            out.append((wall, cpu, thr))
    return out


def deepest_body(frames):
    for i in range(len(frames) - 1, -1, -1):
        f = frames[i]
        if f.startswith(BODY_PREFIX):
            for name in BODY_NAMES:
                if name in f:
                    return name, i
    return None


def owner_of(frames):
    """(kind, name): kind='body' (the bottom-most body frame) or kind='fam'
    (the residual family, bottom-most match) or ('top', top bucket)."""
    for i in range(len(frames) - 1, -1, -1):
        f = frames[i]
        for name, rx in BODY_RX:
            if rx.search(f):
                return "body", name
        for name, pred in FAMILIES:
            if pred(f):
                return "fam", name
    return "top", top_bucket(frames)[:44]


def top_bucket(frames):
    if not frames:
        return "?"
    f = frames[0]
    return f.split("(")[0][:64]


def nat_leaf(frames):
    if frames:
        f0 = frames[0]
        m = re.search(r"CeHooks\.([A-Za-z0-9_$]+)", f0)
        if m:
            return m.group(1)
        for f in frames[:6]:
            for name, rx in NATIVE_LEAVES:
                if rx.search(f):
                    return name
        return "other:" + f0.split("(")[0][:44]
    return "?"


def pct(vals, p):
    s = sorted(vals)
    if not s:
        return 0.0
    idx = p / 100.0 * (len(s) - 1)
    lo = int(idx)
    hi = min(lo + 1, len(s) - 1)
    frac = idx - lo
    return s[lo] * (1 - frac) + s[hi] * frac


def main():
    exec_txt, nat_txt, log, js = sys.argv[1:5]
    anchors, mo_wall = parse_anchors(log)
    if not anchors:
        raise SystemExit("no belt anchors in log")
    d = json.load(open(js))
    tw = [x for x in d["tick_ms"] if x >= 0]
    tc = [x for x in d["tick_cpu_ms"] if x >= 0]
    nticks = len(tw)
    cum = [0.0]
    for x in tw:
        cum.append(cum[-1] + x / 1000.0)
    band_wall = cum[-1]
    # the measure open: the drifted console line vs the axis bind —
    # prefer the axis at the interpolated tick (drift +-0.5s noted)
    if tick_of_wall(anchors, mo_wall) is not None:
        t_open = tick_of_wall(anchors, mo_wall)
    else:
        t_open = None
    # the judge-side open: the axis at the LAST anchor tick + the remaining
    # judge cumsum — the band = the LAST nticks judge ticks before
    # BASELINE-DONE. Use the axis(T_open) when known; the b132-fix form
    # windows [open+cum[i], open+cum[i+1]].
    # Simplest honest band: [axis(T_open), axis(T_open)+band_wall].
    if t_open is None:
        raise SystemExit("measure window open not found")
    open_wall = axis_of_tick(anchors, int(round(t_open)))
    b0 = open_wall - 0.5   # the console drift class
    b1 = open_wall + band_wall + 0.5
    print(f"== band: axis-open tick ~{t_open:.1f} wall {open_wall:.1f}s "
          f"band [{b0:.1f}..{b1:.1f}] ({band_wall:.1f}s judge wall, "
          f"{nticks} ticks) ==")
    st_cpu = sum(tc)
    print(f"judge: wall p50 {pct(tw,50):.1f} p95 {pct(tw,95):.1f} max "
          f"{max(tw):.1f}; cpu p50 {pct(tc,50):.1f} p95 {pct(tc,95):.1f} "
          f"sum {st_cpu/1000:.1f}s")
    core = [c for w, c in zip(tw, tc) if pct(tw, 25) <= w <= pct(tw, 75)]
    tail = [c for w, c in zip(tw, tc) if w >= pct(tw, 95)]
    if core:
        print(f"judge CORE (p25-p75, {len(core)} ticks): wall "
              f"{pct(tw,50):.1f} cpu mean {sum(core)/len(core):.1f}")
    if tail:
        wt = [w for w in tw if w >= pct(tw, 95)]
        print(f"judge TAIL (>=p95, {len(tail)} ticks): wall mean "
              f"{sum(wt)/len(wt):.1f} cpu mean {sum(tail)/len(tail):.1f} "
              f"= cpu/wall {100.0*sum(tail)/max(1,sum(wt)):.1f}%")

    execs = parse_exec_text(exec_txt)
    band_execs = [e for e in execs if e[1] is not None and b0 <= e[1] <= b1]
    st = [e for e in band_execs if e[0] == "Server thread"]
    wk = [e for e in band_execs if e[0] and WORKER_RX.search(e[0])]
    print(f"\nExecutionSample: whole {len(execs)}, band {len(band_execs)}, "
          f"ST {len(st)}, ce-r6 workers {len(wk)}")
    # the PGFC thread anchors in band (the window wall = the console stamp
    # of the line; the w-index anchors at the PGF start — the v1 bug)
    pgfc = parse_pgfc(log)
    band_pgfc = [p for p in pgfc if b0 - 2 <= p[0] <= b1]
    st_pgfc_detailed = defaultdict(int)
    tot_pgfc = 0
    for wall, cpu, thr in band_pgfc:
        tot_pgfc += cpu
        for name, c in thr.items():
            st_pgfc_detailed[name] += c
    st_pgfc = st_pgfc_detailed.get("Server thread", 0)
    wk_pgfc = sum(c for n, c in st_pgfc_detailed.items()
                  if WORKER_RX.search(n))
    print(f"PGFC in-band: {len(band_pgfc)} windows, procfs total "
          f"{tot_pgfc/1000:.1f}s | ST {st_pgfc/1000:.1f}s (judge "
          f"{st_cpu/1000:.1f}s), ce-r6 workers {wk_pgfc/1000:.1f}s")

    # the ST owner rank (body-ownership first — the b133 form)
    st_owners = [owner_of(e[2]) for e in st]
    own = Counter(st_owners)
    print(f"\n## ST owner rank (share x judge {st_cpu/1000:.1f}s / "
          f"{nticks} ticks):")    
    body_leaf = defaultdict(Counter)
    for e, (kind, name) in zip(st, st_owners):
        if kind == "body" and e[2]:
            body_leaf[name][top_bucket(e[2])[:52]] += 1
    selfs_names = {n for _, n in BODY_RX} | {n for n, _ in FAMILIES}
    for (kind, name), n in own.most_common():
        mst = n / max(1, len(st)) * st_cpu / nticks
        tag = ("SELF-body" if kind == "body" else
               ("SELF-residual" if name in selfs_names else "vanilla/rest"))
        print(f"  [{kind}] {name:<44} {n:>5} {mst:6.2f} ms/tick  [{tag}]")
    selfs_mst = sum(n / max(1, len(st)) * st_cpu / nticks
                    for (kind, name), n in own.items()
                    if kind == "body" or name in selfs_names)
    print(f"  SELFS TOTAL: {selfs_mst:.2f} ms/tick of the ST CPU front")

    # the leaf decomposition per body (the diet volume: WHAT the body pays)
    print("\n## body leaf tops (top-frame buckets per body):")
    for bname, lc in body_leaf.items():
        tot = sum(lc.values())
        print(f"  -- {bname} ({tot} samples):")
        for leaf, n in lc.most_common(6):
            print(f"     {n:>4}  {leaf}")

    # the worker side: the owners the ce-r6 pool burns
    wk_owners = [owner_of(e[2]) for e in wk]
    ownw = Counter(wk_owners)
    wk_body_leaf = defaultdict(Counter)
    wk_fam_leaf = defaultdict(Counter)
    for e, (kind, name) in zip(wk, wk_owners):
        if kind == "body" and e[2]:
            wk_body_leaf[name][top_bucket(e[2])[:52]] += 1
        elif kind == "fam" and e[2]:
            wk_fam_leaf[name][top_bucket(e[2])[:52]] += 1
    print(f"\n## ce-r6 worker owner shares (PGFC anchor {wk_pgfc/1000:.1f}s "
          f"in band = {wk_pgfc/nticks:.1f} ms/tick aggregate):")
    for (kind, name), n in ownw.most_common(12):
        mst = n / max(1, len(wk)) * wk_pgfc / nticks
        print(f"  [{kind}] {name:<44} {n:>5} {mst:6.2f} ms/tick")
    print("## worker body leaf tops:")
    for bname, lc in wk_body_leaf.items():
        tot = sum(lc.values())
        print(f"  -- {bname} ({tot} samples):")
        for leaf, n in lc.most_common(5):
            print(f"     {n:>4}  {leaf}")
    print("## worker residual-family leaf tops:")
    for fname, lc in wk_fam_leaf.items():
        tot = sum(lc.values())
        print(f"  -- {fname} ({tot} samples):")
        for leaf, n in lc.most_common(8):
            print(f"     {n:>4}  {leaf}")

    # the residual family leaf decomposition (the ce-other volume)
    fam_leaf = defaultdict(Counter)
    for e, (kind, name) in zip(st, st_owners):
        if kind == "fam" and e[2]:
            fam_leaf[name][top_bucket(e[2])[:52]] += 1
    print("\n## residual-family leaf tops:")
    for fname, lc in fam_leaf.items():
        tot = sum(lc.values())
        print(f"  -- {fname} ({tot} samples):")
        for leaf, n in lc.most_common(6):
            print(f"     {n:>4}  {leaf}")

    # the CALLER CHAINS (the b129 form, leaf <- parent <- grandparent) for
    # the hot residual owners — the diet needs WHO pays
    def chains_of(samples, label, leaf_rx=None, topn=8):
        agg = Counter()
        for e in samples:
            fr = e[2]
            if not fr:
                continue
            if leaf_rx and not leaf_rx.search(fr[0]):
                continue
            c1 = fr[1] if len(fr) > 1 else "?"
            c2 = fr[2] if len(fr) > 2 else "?"
            agg[f"{top_bucket(fr)[:40]}\n      <- {c1.split('(')[0][:56]}"
                f"\n          <- {c2.split('(')[0][:56]}"] += 1
        print(f"\n## chains {label}:")
        for k, n in agg.most_common(topn):
            print(f"  {n:>5}  {k}")

    chains_of(st, "ST ce-other (the AABB.getBoundingBox volume)",
              re.compile(r"AABB\.intersects|getBoundingBox|CeHooks\."))
    chains_of(wk, "ce-r6 tcWorkerRoute (the tracker-check route)",
              re.compile(r"tcWorkerRoute"))
    chains_of(wk, "ce-r6 slTranscribeSe (the send-lane transcribe)",
              re.compile(r"slTranscribe"))

    # the native leaves in band
    nats = parse_nat_text(nat_txt)
    band_nats = [e for e in nats if e[1] is not None and b0 <= e[1] <= b1]
    stn = [e for e in band_nats if e[0] == "Server thread"]
    wkn = [e for e in band_nats if e[0] and WORKER_RX.search(e[0])]
    print(f"\nNativeMethodSample: whole {len(nats)}, band {len(band_nats)}, "
          f"ST {len(stn)}, ce-r6 {len(wkn)}")
    ln = Counter(nat_leaf(e[2]) for e in stn)
    print("## ST native leaves in band (wall-sample share):")
    for name, n in ln.most_common(14):
        print(f"  {name:<52} {n:>5}")
    lwn = Counter(nat_leaf(e[2]) for e in wkn)
    print("## ce-r6 native leaves in band:")
    for name, n in lwn.most_common(10):
        print(f"  {name:<52} {n:>5}")

    # the tracker counters (whole-run witnesses, the diet volume)
    print("\n## tracker-counter witnesses (the LAST hooks@ belt line):")
    last = None
    for line in open(log, errors="replace"):
        if "hooks@" in line:
            last = line
    if last:
        for tok in ("tc=", "tc2=", "tb=", "l106=", "tracker=", "ticklist=",
                    "sitD=", "tse=", "wvl=", "qs="):
            m = re.search(r"\b" + re.escape(tok) + r"(\S+)", last)
            if m:
                print(f"  {tok}{m.group(1)}")


if __name__ == "__main__":
    main()
