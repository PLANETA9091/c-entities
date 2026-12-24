#!/usr/bin/env python3
"""b130 co-rank: the Server-thread minf burst windows (the PGF log series)
against the GC pauses (jdk.GCPhasePause from the ON leg JFR) and the JFR
ThreadCPULoad witness for the Server thread — the cadence comparison the
verdict needs (±0.5s console-drift honest, the b128 lesson).

Usage: b130_pgf_corank.py <server.log> <rec.jfr>
"""
import re
import subprocess
import sys
import os

JFR = "/home/z/my-project/work/jdk/jdk-25.0.5.1+2/bin/jfr"
PGF_RE = re.compile(
    r"\[(\d\d):(\d\d):(\d\d)[^\]]*\].*PGF w=(\d+) n=(\d+) minf=(\d+) "
    r"majf=(\d+) cpuMs=(\d+) thr=(.*?) zero=(\d+)")
OPEN_RE = re.compile(r"measure window open")
ST_RE = re.compile(r"Server thread:(\d+)/(\d+)/(\d+)")


def hms(s):
    h, m, sec = s
    return h * 3600 + m * 60 + sec


def main():
    log, jfrf = sys.argv[1], sys.argv[2]
    pgf, open_at = [], None
    with open(log, errors="replace") as f:
        for i, line in enumerate(f):
            if open_at is None and OPEN_RE.search(line):
                open_at = i
            m = PGF_RE.search(line)
            if m:
                t = hms(tuple(int(x) for x in m.groups()[:3]))
                w, n, minf, majf, cpu = (int(x) for x in m.groups()[3:8])
                st = ST_RE.search(m.group(9))
                pgf.append((i, t, w, minf, cpu,
                            (int(st.group(1)), int(st.group(3))) if st else None))
    out = subprocess.run([JFR, "print", "--events", "jdk.GCPhasePause,jdk.ThreadCPULoad",
                          jfrf], capture_output=True, text=True, check=True).stdout
    pauses, cpuload = [], []
    cur_kind, cur_t = None, None
    for line in out.splitlines():
        if line.startswith("jdk.GCPhasePause"):
            cur_kind, cur_t = "pause", None
        elif line.startswith("jdk.ThreadCPULoad"):
            cur_kind, cur_t = "cpu", None
        elif cur_kind and "startTime = " in line:
            mm = re.search(r"startTime = (\d\d):(\d\d):(\d\d)\.(\d+)", line)
            if mm:
                t = hms(tuple(int(mm.group(i)) for i in (1, 2, 3))) + int(mm.group(4)) / 10 ** 6
                cur_t = t
        elif cur_t is not None and cur_kind == "pause" and "duration = " in line:
            mm = re.search(r"duration = (\d+)\.(\d+) ms", line)
            if mm:
                pauses.append((cur_t, int(mm.group(1)) + int(mm.group(2)) / 1000))
        elif cur_t is not None and cur_kind == "cpu" and "jvmUser = " in line:
            mm = re.search(r"jvmUser = ([\d.]+)", line)
            mv = re.search(r"jvmSystem = ([\d.]+)", out[out.index(line):out.index(line) + 400])
            jvm = (float(mm.group(1)) if mm else 0.0) + (float(mv.group(1)) if mv else 0.0)
            mt = re.search(r"machineTotal = ([\d.]+)", out[out.index(line):out.index(line) + 400])
            cpuload.append((cur_t, jvm, float(mt.group(1)) if mt else 0.0))
    band = [p for p in pgf if open_at is not None and p[0] > open_at]
    print(f"PGF windows: {len(pgf)} total, {len(band)} in band")
    b0, b1 = (band[0][1], band[-1][1]) if band else (0, 0)
    print(f"band wall: {b0}s..{b1}s ({b1 - b0}s)")
    pin = [p for p in pauses if b0 - 1 <= p[0] <= b1 + 1]
    print(f"GC pauses in band: {len(pin)}, sum {sum(p[1] for p in pin):.0f}ms")
    for p in pin:
        print(f"   pause {p[0]:.3f}s dur {p[1]:.1f}ms")
    # the burst windows (ST minf > p75 of the band)
    stv = [p[5][0] for p in band if p[5]]
    if stv:
        nz = sorted(v for v in stv if v > 0) or [0]
        th = nz[max(0, int(len(nz) * 0.75) - 1)]
        print(f"ST minf burst threshold: >{th}")
        for p in band:
            if p[5] and p[5][0] > th:
                near = [f"{q[0]:.3f}({q[1]:.1f}ms)" for q in pin
                        if abs(q[0] - p[1]) <= 2.0]
                print(f"   burst w={p[2]} t={p[1]}s STminf={p[5][0]} "
                      f"STcpu={p[5][1]}ms GC-near=[{'; '.join(near) or '-'}]")
    # the JFR ThreadCPULoad witness inside the band (jvmUser+jvmSystem)
    cin = [c for c in cpuload if b0 - 1 <= c[0] <= b1 + 1]
    if cin:
        avg = sum(c[1] for c in cin) / len(cin)
        print(f"ThreadCPULoad in band: n={len(cin)}, mean jvmUser+System "
              f"{avg * 100:.1f}% (the b128 witness form)")


if __name__ == "__main__":
    main()
