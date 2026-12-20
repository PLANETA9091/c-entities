#!/usr/bin/env python3
"""b110 pre-design census: deep caller chains of the Unsafe-family leaves.

Usage: b110_census.py <rec.jfr> [--top N]

Reads `jfr print --events jdk.ExecutionSample` output, reconstructs stacks,
and aggregates:
  * total samples, per-thread sample counts
  * Unsafe-family share (any frame matching sun.misc.Unsafe / jdk.internal...)
  * immediate callers (frame above the deepest Unsafe frame)
  * call-path signatures (first 4 meaningful frames above Unsafe)
  * same census for named leaves: itemTickFlush hot lines, ChunkPos.z,
    AABB.intersects, trackerDispatch
"""
import subprocess, sys, re, os
from collections import Counter, defaultdict

JFR_BIN = os.environ.get("JFR_BIN", "jfr")
UNSAFE_RE = re.compile(r"^(sun\.misc\.Unsafe|jdk\.internal\.misc\.Unsafe)\.")
MEANING_RE = re.compile(r"^[\w$.]+\.[\w$<>]+\(")
NAMED_LEAVES = [
    ("itemTickFlush12217", re.compile(r"CeHooks\.itemTickFlush\(Level\) line: 12217$")),
    ("itemTickFlush11899", re.compile(r"CeHooks\.itemTickFlush\(Level\) line: 11899$")),
    ("ChunkPos.z", re.compile(r"^net\.minecraft\.world\.level\.ChunkPos\.z\(\) line: 20$")),
    ("AABB.intersects", re.compile(r"^net\.minecraft\.world\.phys\.AABB\.intersects\(double")),
    ("trackerDispatch", re.compile(r"CeHooks\.trackerDispatch\(ServerEntity\) line: 12917$")),
    ("rvWalkSegment22457", re.compile(r"CeHooks\.lambda\$rvEnsure\$0\(int\) line: 22457$")),
]


def stacks(jfr: str):
    proc = subprocess.run([JFR_BIN, "print", "--events", "jdk.ExecutionSample", jfr],
                          capture_output=True, text=True)
    if proc.returncode != 0:
        raise RuntimeError(proc.stderr[:400])
    cur_thread = None
    in_frames = False
    frames = []
    for line in proc.stdout.splitlines():
        s = line.strip()
        m = re.match(r'sampledThread = "([^"]+)"', s)
        if m:
            cur_thread = m.group(1)
            continue
        if s == "stackTrace = [":
            in_frames = True
            frames = []
            continue
        if in_frames:
            if s == "]":
                in_frames = False
                if frames:
                    yield cur_thread, frames
            elif s and not s.startswith("startTime") and not s.startswith("objectClass"):
                if MEANING_RE.match(s):
                    frames.append(s)


def norm(f: str) -> str:
    f = re.sub(r" line: \d+$", "", f)
    return f


def sig_above(frames, leaf_idx, depth=4):
    """First `depth` meaningful frames above leaf_idx (skipping Unsafe frames)."""
    out = []
    i = leaf_idx + 1
    while i < len(frames) and len(out) < depth:
        f = norm(frames[i])
        if UNSAFE_RE.match(f):
            i += 1
            continue
        out.append(f)
        i += 1
    return out


def main():
    jfr = sys.argv[1]
    topn = int(sys.argv[sys.argv.index("--top") + 1]) if "--top" in sys.argv else 25
    total = 0
    thread_ct = Counter()
    unsafe_any = 0
    imm_caller = Counter()
    path_sig = Counter()
    by_op = defaultdict(Counter)  # op -> immediate caller
    named_leaf_ct = Counter()
    named_caller = defaultdict(Counter)
    for thread, frames in stacks(jfr):
        total += 1
        thread_ct[thread] += 1
        # deepest Unsafe frame
        idxs = [i for i, f in enumerate(frames) if UNSAFE_RE.match(f)]
        for name, rx in NAMED_LEAVES:
            for i, f in enumerate(frames):
                if rx.search(f):
                    named_leaf_ct[name] += 1
                    above = sig_above(frames, i, depth=2)
                    if above:
                        named_caller[name][above[0]] += 1
                    break
        if idxs:
            unsafe_any += 1
            leaf = idxs[0]
            op = frames[leaf].split("(")[0]
            above = sig_above(frames, leaf, depth=4)
            if above:
                imm_caller[above[0]] += 1
                by_op[op][above[0]] += 1
                path_sig[" <- ".join(above)] += 1

    print(f"samples={total}")
    for t, c in thread_ct.most_common(12):
        print(f"  thread {t}: {c} ({100.0*c/total:.1f}%)")
    print(f"unsafe-family samples: {unsafe_any} = {100.0*unsafe_any/total:.2f}%")
    print(f"\n== immediate callers above deepest Unsafe frame ==")
    for f, c in imm_caller.most_common(topn):
        print(f"{100.0*c/unsafe_any:6.2f}%  {f}")
    print(f"\n== call-path signatures (top-4 frames above Unsafe) ==")
    for f, c in path_sig.most_common(topn):
        print(f"{100.0*c/unsafe_any:6.2f}%  {f}")
    print(f"\n== per-op immediate callers ==")
    for op, ct in sorted(by_op.items(), key=lambda kv: -sum(kv[1].values())):
        tot = sum(ct.values())
        print(f"-- {op}  ({tot} samples, {100.0*tot/unsafe_any:.1f}% of unsafe)")
        for f, c in ct.most_common(8):
            print(f"   {100.0*c/tot:6.2f}%  {f}")
    print(f"\n== named leaves ==")
    for name, ct in sorted(named_leaf_ct.items(), key=lambda kv: -kv[1]):
        tot = ct
        print(f"-- {name}  ({tot} samples = {100.0*tot/total:.2f}%)")
        for f, c in named_caller[name].most_common(6):
            print(f"   {100.0*c/tot:6.2f}%  {f}")


if __name__ == "__main__":
    main()
