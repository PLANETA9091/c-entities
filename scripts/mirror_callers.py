#!/usr/bin/env python3
"""Census: full caller chains above CeHooks.mirror / EntityLookup.getEntities
on the tick thread. Names the box-query serve rung.

Usage: mirror_callers.py <rec.jfr>
"""
import subprocess, sys, re, os
from collections import Counter

JFR_BIN = os.environ.get("JFR_BIN", "jfr")
MEANING_RE = re.compile(r"^[\w$.]+\.[\w$<>]+\(")
MIRROR_RE = re.compile(r"CeHooks\.mirror\(Level, Entity, AABB, Predicate\)")
GETENT_RE = re.compile(r"EntityLookup\.getEntities\(Entity, AABB, List, Predicate\)")


def stacks(jfr, thread_filter=None):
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
            cur_thread = m.group(1); continue
        if s == "stackTrace = [":
            in_frames = True; frames = []; continue
        if in_frames:
            if s == "]":
                in_frames = False
                if frames and (thread_filter is None or thread_filter in (cur_thread or "")):
                    yield cur_thread, frames
            elif s and not s.startswith("startTime") and not s.startswith("objectClass"):
                if MEANING_RE.match(s):
                    frames.append(s)


def norm(f): return re.sub(r" line: \d+$", "", f)


def main():
    jfr = sys.argv[1]
    above_mirror = Counter()   # frames directly above mirror()
    above_getent = Counter()   # frames directly above EntityLookup.getEntities
    deep = Counter()           # 3 frames above mirror
    n_mirror = 0
    n_getent = 0
    total = 0
    for thread, frames in stacks(jfr, thread_filter=None):
        total += 1
        idx = [i for i, f in enumerate(frames) if MIRROR_RE.search(f)]
        if idx:
            n_mirror += 1
            i = idx[0]
            if i + 1 < len(frames):
                above_mirror[norm(frames[i + 1])] += 1
            if i + 3 < len(frames):
                deep[" <- ".join(norm(x) for x in frames[i + 1:i + 4])] += 1
        idx2 = [i for i, f in enumerate(frames) if GETENT_RE.search(f)]
        if idx2:
            n_getent += 1
            i = idx2[0]
            if i + 1 < len(frames):
                above_getent[norm(frames[i + 1])] += 1
    print(f"total samples={total}  mirror-samples={n_mirror}  getEntities-samples={n_getent}")
    print("\n== direct caller above mirror() ==")
    for f, c in above_mirror.most_common(14):
        print(f"{100.0*c/max(n_mirror,1):5.1f}%  {f}")
    print("\n== 3-frame chain above mirror() ==")
    for f, c in deep.most_common(14):
        print(f"{100.0*c/max(n_mirror,1):5.1f}%  {f}")
    print("\n== direct caller above EntityLookup.getEntities ==")
    for f, c in above_getent.most_common(14):
        print(f"{100.0*c/max(n_getent,1):5.1f}%  {f}")


if __name__ == "__main__":
    main()
