#!/usr/bin/env python3
"""Depth-2..5 caller aggregation for named leaf frames in a JFR profile
(reproduces the addendum-13 read shape on the fresh B26 head)."""
import re, subprocess, sys, collections

JFR = sys.argv[1]
TARGETS = {
    "Arrays.copyOf": ["Arrays.copyOf"],
    "U.getInt": ["Unsafe.getInt"],
    "U.getDouble": ["Unsafe.getDouble"],
    "U.getBoolean": ["Unsafe.getBoolean"],
    "tickListForEach": ["tickListForEach"],
    "spawner$": ["spawnerCreateState$"],
}
out = subprocess.run(
    ["jfr", "view", "--events", "ExecutionSample", "stacktrace", JFR],
    capture_output=True, text=True)
if out.returncode != 0:
    # older jfr: use the summary + print route
    out = subprocess.run(["jfr", "print", "--events", "ExecutionSample", JFR],
                         capture_output=True, text=True)
txt = out.stdout
# ExecutionSample blocks: find stackTrace lines
blocks = txt.split("jdk.ExecutionSample")
leaf_self = collections.Counter()
caller_at = collections.Counter()
pat_frame = re.compile(r"^\s+(.+?)\s+line: (\d+)")
depth_hits = collections.defaultdict(collections.Counter)
n_samples = 0
for b in blocks:
    frames = []
    for line in b.splitlines():
        m = pat_frame.match(line)
        if m:
            frames.append(m.group(1).strip())
    if not frames:
        continue
    n_samples += 1
    leaf = frames[0] if frames else ""
    for name, keys in TARGETS.items():
        hit_idx = -1
        for k in keys:
            if k in leaf:
                hit_idx = 0
                break
            for i, f in enumerate(frames):
                if k in f:
                    hit_idx = i
                    break
            if hit_idx >= 0:
                break
        if hit_idx >= 0:
            leaf_self[name] += 1
            for d in range(1, 6):
                if hit_idx + d < len(frames):
                    depth_hits[name][frames[hit_idx + d]] += 1

print(f"samples={n_samples}")
for name in TARGETS:
    print(f"\n== {name} leaf-self {leaf_self[name]} ({100.0*leaf_self[name]/max(1,n_samples):.2f}%) ==")
    for f, c in depth_hits[name].most_common(6):
        print(f"   {c:6d}  {f[:110]}")
