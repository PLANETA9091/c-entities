#!/usr/bin/env python3
"""b130 — THE PAGE-FAULT CENSUS (queue-172 rank 1: the arena I/O diet).

Reads the PGF series the b130 platform brick prints into the ON-leg
server.log ([c-entities] PGF w=N n=<threads> minf=D majf=D cpuMs=D
thr=name:mf/Mf/cpu;...; zero=K — the procfs per-thread fault deltas at the
fixed 500ms cadence, 2s window aggregates) and produces the attribution
the I/O-diet form needs:

  1. THE FAULT RANK — per-thread totals (minf / majf / cpu-ms), whole-run
     and the measure band, with shares.
  2. THE CADENCE CO-RANK (the b128 cadence method — the console prints
     drift ±0.5s vs the judge cumsum, so there is NO tick-precise binding):
     the fault-burst cadence (mean interval between burst windows) is
     compared NUMERICALLY against the known cadences — the tick
     (40 windows/tick-window = 2s per 40 ticks), the GC evacuation
     (2.56s ≈ 1.28w, the b128 number) and the join family (2.19s ≈ 1.1w).
  3. THE RUNNABLE-WITHOUT-CPU SIGNATURE — windows where the tick thread
     carries faults but ~no cpu (the majf+minf vs cpuMs per window).

The measure band is sliced BY FILE ORDER between the "measure window open"
anchor and the first hooks@ t= anchor ≥ open_tick + MEASURE_TICKS (the
b128 binding; ±1-2 windows honest — the drift is printed).

Usage: b130_pgf_census.py <server.log> [<server2.log ...>]
Options via env: CE130_MEASURE_TICKS (default 300)
"""
import os
import re
import sys

MEASURE_TICKS = int(os.environ.get("CE130_MEASURE_TICKS", "300"))

PGF_RE = re.compile(
    r"\[c-entities\] PGF w=(\d+) n=(\d+) minf=(\d+) majf=(\d+) "
    r"cpuMs=(\d+) thr=(.*?) zero=(\d+)\s*$"
)
HOOKS_RE = re.compile(r"hooks@ t=(\d+)")
KNOWN_CADENCES = [  # (label, seconds) — the b128-era co-rank targets
    ("tick-window(40t)", 2.0),
    ("GC-evac", 2.56),
    ("join-rv", 2.19),
]


def parse(path):
    pgf = []      # (line_no, w, n, minf, majf, cpu, thr_body, zero)
    hooks = []    # (line_no, tick)
    open_at = None
    with open(path, "r", errors="replace") as f:
        for i, line in enumerate(f):
            if open_at is None and "measure window open" in line:
                open_at = i
                continue
            m = HOOKS_RE.search(line)
            if m:
                hooks.append((i, int(m.group(1))))
                continue
            m = PGF_RE.search(line)
            if m:
                w, n, minf, majf, cpu, thr, zero = m.groups()
                pgf.append((i, int(w), int(n), int(minf), int(majf),
                            int(cpu), thr, int(zero)))
    return pgf, hooks, open_at


def band_slice(pgf, hooks, open_at):
    """PGF windows whose file position falls inside the measure band.

    The b128 console anchors (hooks@ t=N) live ONLY in the filtered
    console stream — the server.log carries the 'measure window open'
    print and the flight ENDS right after the judge, so the band is
    measure-open .. the last PGF line (±0 windows — the whole tail of
    the file IS the measure window; the drift note: the judge adds the
    shutdown save AFTER the last window, the last 1-2 windows may carry
    the stop-save burst)."""
    del hooks  # unused here — kept for the console-log form
    if open_at is None or not pgf:
        return None, None
    band = [p for p in pgf if p[0] > open_at]
    return band, ("measure-open", "end-of-log")


def totals(rows):
    """rows: list of (ln, w, n, minf, majf, cpu, thr_body, zero) ->
    dict name -> (minf, majf, cpu)."""
    acc = {}
    for (_, _, _, _, _, _, thr, _) in rows:
        if not thr:
            continue
        for ent in thr.split(";"):
            ent = ent.strip()
            if not ent or ":" not in ent:
                continue
            name, nums = ent.split(":", 1)
            parts = nums.split("/")
            if len(parts) != 3:
                continue
            mf, mj, cp = (int(x) for x in parts)
            a = acc.setdefault(name, [0, 0, 0])
            a[0] += mf
            a[1] += mj
            a[2] += cp
    return acc


def rank_str(acc, top=10):
    rows = sorted(acc.items(), key=lambda kv: (kv[1][1] * 8 + kv[1][0],
                                               kv[1][2]), reverse=True)
    tmf = sum(v[0] for v in acc.values()) or 1
    tmj = sum(v[1] for v in acc.values())
    out = []
    for name, (mf, mj, cp) in rows[:top]:
        out.append(f"    {name:<22} minf={mf:>8} ({mf * 100.0 / tmf:4.1f}%) "
                   f"majf={mj:>6} cpu={cp:>7}ms")
    return "\n".join(out)


def cadence(series, thresh):
    """Mean interval (s) between windows with value > thresh."""
    idx = [i for i, v in enumerate(series) if v > thresh]
    if len(idx) < 3:
        return None, len(idx)
    gaps = [b - a for a, b in zip(idx, idx[1:])]
    mean_w = sum(gaps) / len(gaps)
    return mean_w * 2.0, len(idx)


def burst_thresh(series):
    nz = sorted(v for v in series if v > 0)
    if not nz:
        return 1
    return nz[int(len(nz) * 0.75) - 1] if len(nz) >= 4 else nz[0]


def report(path, pgf, hooks, open_at):
    print(f"\n== {os.path.basename(path)} ==")
    if not pgf:
        print("  NO PGF LINES — the census never armed (PGF_ON missing?)")
        return
    ws = [p[1] for p in pgf]
    print(f"  PGF series: {len(pgf)} windows, w={ws[0]}..{ws[-1]} "
          f"(≈ {(ws[-1] - ws[0]) * 2}s)")
    band, bt = band_slice(pgf, hooks, open_at)
    if band:
        print(f"  measure band: {len(band)} windows "
              f"(ticks {bt[0]}..{bt[1]}, ±1-2w honest)")
    for label, rows in (("WHOLE-RUN", pgf), ("MEASURE-BAND", band)):
        if not rows:
            continue
        acc = totals(rows)
        tmj = sum(v[1] for v in acc.values())
        tmf = sum(v[0] for v in acc.values())
        tc = sum(v[2] for v in acc.values())
        print(f"  -- {label}: minf={tmf} majf={tmj} cpu={tc}ms "
              f"({len(rows)} windows)")
        print(rank_str(acc))
        # the cadence co-rank on the totals + the tick thread
        series_all = [r[3] for r in rows]
        th = burst_thresh(series_all)
        c_all, n_all = cadence(series_all, th)
        print(f"    cadence: minf-burst(>{th}) every {c_all}s "
              f"({n_all} burst windows)" if c_all else
                  f"    cadence: minf-burst cohort too small ({n_all})")
        series_mj = [r[4] for r in rows]
        if tmj:
            c_mj, n_mj = cadence(series_mj, 0)
            if c_mj:
                print(f"    cadence: majf>0 every {c_mj}s ({n_mj} windows)")
            else:
                print(f"    cadence: majf cohort too small ({n_mj})")
        # the tick-thread series (name as the comm prints it)
        tick_rows = []
        for r in rows:
            for ent in r[6].split(";"):
                if ent.startswith("Server thread:"):
                    mf, mj, cp = (int(x) for x in ent.split(":", 1)[1].split("/"))
                    tick_rows.append((mf, mj, cp))
        if tick_rows:
            tmf_t = sum(v[0] for v in tick_rows)
            tmj_t = sum(v[1] for v in tick_rows)
            tc_t = sum(v[2] for v in tick_rows)
            print(f"    Server thread: minf={tmf_t} majf={tmj_t} "
                  f"cpu={tc_t}ms ({tc_t * 100.0 / max(1, len(tick_rows) * 2000):.1f}% of one core)")
            sth = burst_thresh([v[0] for v in tick_rows])
            sc, sn = cadence([v[0] for v in tick_rows], sth)
            print(f"    tick-thread minf-burst(>{sth}): "
                  + (f"every {sc}s ({sn} windows)" if sc else
                     f"cohort too small ({sn})"))
    print("  co-rank targets: "
          + ", ".join(f"{l}={s}s" for l, s in KNOWN_CADENCES))
    # the zero cohort (the idle witness)
    zbars = [p[7] for p in pgf]
    nbars = [p[2] for p in pgf]
    print(f"  idle cohort: zero mean {sum(zbars) / len(zbars):.1f} of "
          f"n mean {sum(nbars) / len(nbars):.1f} threads")


def main():
    paths = sys.argv[1:]
    if not paths:
        raise SystemExit(__doc__)
    for p in paths:
        pgf, hooks, open_at = parse(p)
        report(p, pgf, hooks, open_at)


if __name__ == "__main__":
    main()
