#!/usr/bin/env python3
"""b131 — THE CPU RANK (queue-172 rank 2 instruments: the selfs conveyor
re-price). Three sources, one question: WHERE does the tick thread's CPU
go, and are the TAIL ticks CPU-bound or wait-bound?

  1. THE JUDGE (baseline.json, BOTH legs — the b131 plugin brick): the
     per-tick wall (tick_ms, getTickDuration) and the per-tick tick-thread
     CPU (tick_cpu_ms, getCurrentThreadCpuTime deltas) — tick-precise, zero
     drift, no JFR normalization artifact (the b130 lesson). The split:
     core ticks (p25..p75 wall) vs tail ticks (>= p95 wall) — the mean
     CPU ms and the CPU/wall % per class = the tail verdict.
  2. THE PGFC SERIES (the b131 brick v2, ON leg): the CPU-ranked per-thread
     lines ([c-entities] PGFC w=N cpuMs=D thr=name:cpu;...; idle=K) — who
     burns the process CPU per 2s window (the faultless cohort is now
     visible; the b130 lesson).
  3. THE BELT cpu= TOKEN (CeHooks, coarse cross-check): cpu=<dms>/<dt>=<mt>
     — the 100-tick CPU ms/tick read from the hooks@ lines.

Usage: b131_cpu_census.py <on_baseline.json> [<off_baseline.json>]
       [--on-log <server.log>] [--band <startTick>:<endTick>]
"""
import json
import os
import re
import sys

PGFC_RE = re.compile(
    r"\[c-entities\] PGFC w=(\d+) cpuMs=(\d+) thr=(.*?) idle=(\d+)\s*$")
BELT_RE = re.compile(r"cpu=(\d+)/(\d+)=(\d+)mt")
OPEN_RE = re.compile(r"measure window open")


def pct(v, q):
    s = sorted(v)
    if not s:
        return 0.0
    i = min(len(s) - 1, max(0, int(len(s) * q) - 1))
    return s[i]


def judge_split(path, label):
    d = json.load(open(path))
    wall = d.get("tick_ms", [])
    cpu = d.get("tick_cpu_ms", [])
    if not cpu or len(cpu) != len(wall):
        print(f"  {label}: tick_cpu_ms missing/short "
              f"({len(cpu)} vs {len(wall)}) — pre-b131 judge")
        return None
    pairs = [(w, c) for w, c in zip(wall, cpu) if c >= 0 and w > 0]
    if not pairs:
        print(f"  {label}: no cpu samples")
        return None
    ws = [p[0] for p in pairs]
    cs = [p[1] for p in pairs]
    p95 = pct(ws, 0.95)
    p25, p75 = pct(ws, 0.25), pct(ws, 0.75)
    core = [(w, c) for w, c in pairs if p25 <= w <= p75]
    tail = [(w, c) for w, c in pairs if w >= p95]
    print(f"  -- {label}: n={len(pairs)} wall p50={pct(ws, 0.5):.2f} "
          f"p95={p95:.2f} max={max(ws):.2f} | cpu p50={pct(cs, 0.5):.1f} "
          f"max={max(cs):.1f}ms")
    print(f"     CORE (p25-p75 wall, n={len(core)}): mean wall "
          f"{sum(w for w, _ in core) / len(core):.2f}ms, mean cpu "
          f"{sum(c for _, c in core) / len(core):.1f}ms, cpu/wall "
          f"{sum(c for _, c in core) * 100.0 / max(1e-9, sum(w for w, _ in core)):.1f}%")
    if tail:
        print(f"     TAIL (>=p95, n={len(tail)}): mean wall "
              f"{sum(w for w, _ in tail) / len(tail):.2f}ms, mean cpu "
              f"{sum(c for _, c in tail) / len(tail):.1f}ms, cpu/wall "
              f"{sum(c for _, c in tail) * 100.0 / max(1e-9, sum(w for w, _ in tail)):.1f}%"
              f"  <- THE TAIL VERDICT: >70% = CPU-bound (the selfs diet), "
              f"<50% = wait-bound (parks/GC)")
    return pairs


def pgfc_rank(log, tick_lo=None, tick_hi=None):
    """The in-band CPU rank from the PGFC lines (file order after
    measure-open; the optional tick band binds by the belt anchors)."""
    opened = False
    rows = []
    for line in open(log, errors="replace"):
        if not opened and OPEN_RE.search(line):
            opened = True
            continue
        if not opened:
            continue
        m = PGFC_RE.search(line)
        if m:
            rows.append((int(m.group(1)), int(m.group(2)),
                         m.group(3), int(m.group(4))))
    if not rows:
        print("  PGFC: no lines (pre-b131 brick?)")
        return
    print(f"  PGFC: {len(rows)} windows in band")
    acc = {}
    for (_, total, body, _) in rows:
        for ent in body.split(";"):
            ent = ent.strip()
            if not ent or ":" not in ent:
                continue
            name, c = ent.split(":", 1)
            acc[name] = acc.get(name, 0) + int(c)
    tw = len(rows) * 2.0
    tot = sum(acc.values())
    print(f"  CPU rank in band (total {tot}ms / {tw:.0f}s wall = "
          f"{tot / (tw * 1000) * 100:.1f}% of one core, process):")
    for name, c in sorted(acc.items(), key=lambda kv: -kv[1])[:10]:
        print(f"    {name:<22} {c:>7}ms ({c * 100.0 / max(1, tot):4.1f}%)")
    # the tick thread's own share per window
    st = [(r[0], r[2]) for r in rows if "Server thread:" in r[2]]
    if st:
        shares = []
        for w, body in st:
            seg = body.split("Server thread:", 1)[1].split(";")[0]
            shares.append(int(seg))
        print(f"  Server thread per window: mean {sum(shares) / len(shares):.0f}ms "
              f"({sum(shares) / len(shares) * 100.0 / 2000:.1f}% of one core), "
              f"p50 {pct(shares, 0.5):.0f}ms, max {max(shares):.0f}ms")


def belt_cpu(log):
    vals = []
    opened = False
    for line in open(log, errors="replace"):
        if not opened and OPEN_RE.search(line):
            opened = True
        if opened:
            m = BELT_RE.search(line)
            if m:
                vals.append(int(m.group(3)))
    if vals:
        print(f"  belt cpu= (ms/tick, the 100-tick coarse): {vals}")


def main():
    args = sys.argv[1:]
    on_json = args[0] if args else None
    off_json = None
    log = None
    i = 1
    while i < len(args):
        if args[i] == "--on-log" and i + 1 < len(args):
            log = args[i + 1]
            i += 2
        else:
            i += 1
    if not on_json:
        raise SystemExit(__doc__)
    off_json = None
    if "-on_" in on_json:
        cand = on_json.replace("-on_", "-off_")
        if cand != on_json and os.path.exists(cand):
            off_json = cand
    print("== THE JUDGE (tick-precise CPU/wall, the b131 plugin brick) ==")
    if off_json:
        judge_split(off_json, "OFF (vanilla)")
    judge_split(on_json, "ON (module)")
    if log:
        print("== THE PGFC RANK (the brick v2, ON leg, in band) ==")
        pgfc_rank(log)
        print("== THE BELT CROSS-CHECK ==")
        belt_cpu(log)


if __name__ == "__main__":
    main()
