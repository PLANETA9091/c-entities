#!/usr/bin/env python3
"""b122 sub-decomposition census v2: the five engine bodies of the b121
era-window rank-1 (38.7%), properly attributed:
  - Server-thread samples only (the b121 canonical window: the tick thread);
  - the DEEPEST body frame owns the sample (index-scan from the stack bottom);
  - per body: pure-self share, top leaf buckets, top chain hops.

Input: `jfr print --events jdk.ExecutionSample --stack-depth 64` text of the
era-window rec.jfr (#264 run 51304027480 ON leg). Worker-thread samples that
reach the bodies (RV pool) are printed as a separate section — the RV-ring
share of each body is the fork/worker attribution the diet forms need.
"""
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


def hms_to_s(s):
    """'10:13:49.651 (2026-12-23)' -> seconds since midnight."""
    t = s.split(" ")[0]
    h, m, sec = t.split(":")
    return int(h) * 3600 + int(m) * 60 + float(sec)


def parse_samples(path, since_s=None, until_s=None):
    """Yield (threadName, framesTopFirst). Optional time filter in
    seconds-since-recording-start."""
    with open(path, "r", errors="replace") as f:
        cur_thread = None
        frames = None
        cur_time = None
        t0 = None
        for line in f:
            if line.startswith("jdk.ExecutionSample"):
                frames = []
                cur_thread = None
            elif line.startswith("  startTime = "):
                cur_time = line.split("=", 1)[1].strip()
                if t0 is None and "(" in cur_time:
                    t0 = hms_to_s(cur_time)
            elif frames is not None and line.strip() == "]":
                if frames:
                    if since_s is None or cur_time is None or (
                            hms_to_s(cur_time) - t0) >= since_s:
                        yield cur_thread, frames
                frames = None
            elif frames is not None and line.startswith("    "):
                s = re.sub(r" line: \d+$", "", line.strip())
                if s:
                    frames.append(s)
            elif line.startswith('  sampledThread = "'):
                m = re.match(r'  sampledThread = "([^"]+)"', line)
                if m:
                    cur_thread = m.group(1)


def deepest_body(frames):
    """Deepest (bottom-most) body frame: scan from the END (stack bottom)."""
    for i in range(len(frames) - 1, -1, -1):
        f = frames[i]
        if f.startswith(BODY_PREFIX):
            for name in BODY_NAMES:
                if name in f:
                    return name, i
    return None


def report(title, bucket, total):
    print(f"\n##### {title}: {total} samples #####")
    if not total:
        return
    rank = sorted(bucket.items(), key=lambda kv: -sum(kv[1][2].values()))
    for label, (leaves, hops, cnt) in rank:
        pure = cnt.pop("__PURE_SELF__", 0)
        n = sum(cnt.values())  # excludes pure after pop; label samples intact
        print(f"\n--- {label}: {n} ({100.0*n/total:.2f}% of window), "
              f"pure-self {pure} ({100.0*pure/max(n,1):.1f}%) ---")
        print("  top leaf frames:")
        for fr, c in leaves.most_common(16):
            print(f"    {c:5d}  {100.0*c/max(n,1):5.1f}%  {fr}")
        print("  top chain hops (frame above body):")
        for fr, c in hops.most_common(16):
            print(f"    {c:5d}  {100.0*c/max(n,1):5.1f}%  {fr}")


def main():
    path = sys.argv[1]
    since_s = float(sys.argv[2]) if len(sys.argv) > 2 else None
    total = 0
    server = 0
    worker = 0
    b_srv = defaultdict(lambda: (Counter(), Counter(), Counter()))
    b_wrk = defaultdict(lambda: (Counter(), Counter(), Counter()))
    thread_names = Counter()

    for tname, frames in parse_samples(path, since_s=since_s):
        total += 1
        hit = deepest_body(frames)
        if not hit:
            continue
        label, idx = hit
        thread_names[tname] += 1
        if tname == "Server thread":
            server += 1
            leaves, hops, c = b_srv[label]
        else:
            worker += 1
            leaves, hops, c = b_wrk[label]
        c[label] += 1
        leaves[frames[0]] += 1
        if idx == 0:
            c["__PURE_SELF__"] += 1
        else:
            hops[frames[idx - 1]] += 1

    print(f"total ExecutionSamples: {total}, Server-thread: {server}, "
          f"worker/other: {worker}")
    print("top threads:", thread_names.most_common(8))
    report("SERVER-THREAD BODIES (the tick window)", b_srv, server)
    report("WORKER-THREAD BODIES (RV pool)", b_wrk, worker)


if __name__ == "__main__":
    main()
