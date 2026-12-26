#!/usr/bin/env python3
"""b178: caller-depth census for named leaf frames in a JDK-25 JFR dump.

jfr print defaults to a 5-frame stack print (the b117 lesson: "--stack-depth
64"); the stacks are LEAF-FIRST so the caller of frame i sits at i+d.

Usage: b178_callers.py <rec.jfr> <callee-substring> [<callee2> ...]
"""
import collections
import os
import re
import subprocess
import sys

JFR_BIN = os.environ.get("JFR_BIN", "jfr")
DEPTHS = (1, 2, 3, 4, 5, 6, 7, 8, 10, 12, 14, 16, 20, 24)
SKIP_SUBSTR = ("startTime=", "eventDuration", "weight", "sampleWeight",
               "stackTrace", "thread", "state =", "trimmed", "objectClass")


def is_frame(line):
    s = line.strip()
    if not s or s in ("[", "]", "{", "}", "..."):
        return False
    if any(k in s for k in SKIP_SUBSTR):
        return False
    if "(" not in s and not re.match(r"^[A-Za-z_][\w$.]*\.[A-Za-z_$<>][\w$<>]*$", s):
        return False
    return True


def main():
    jfr = sys.argv[1]
    targets = sys.argv[2:]
    out = subprocess.run(
        [JFR_BIN, "print", "--events", "jdk.ExecutionSample",
         "--stack-depth", "64", jfr],
        capture_output=True, text=True)
    if out.returncode != 0:
        raise SystemExit(out.stderr[:400])
    total = 0
    depths = {t: {d: collections.Counter() for d in DEPTHS} for t in targets}
    cur = []
    in_st = False

    def census(frames):
        # leaf-first: caller of frame i = frames[i+d]; "<bottom>" = the
        # recorded stack ended above this depth (jfr recording stackdepth)
        for t in targets:
            for i, fr in enumerate(frames):
                if t in fr:
                    for d in DEPTHS:
                        j = i + d
                        frame = frames[j] if j < len(frames) else "<bottom>"
                        depths[t][d][frame] += 1
                    break

    for line in out.stdout.splitlines():
        s = line.strip()
        if s.startswith("jdk.ExecutionSample"):
            if cur:
                total += 1
                census(cur)
            cur = []
            in_st = False
        elif s.startswith("stackTrace = ["):
            in_st = True
        elif s in ("]", "}"):
            in_st = False
        elif in_st and is_frame(line):
            cur.append(s)
    if cur:
        total += 1
        census(cur)

    print(f"samples={total}")
    for t in targets:
        hit = sum(depths[t][1].values())
        if not hit:
            print(f"\n== {t}: NO HITS")
            continue
        print(f"\n== {t}: hits={hit} ({hit / total * 100:.2f}%)")
        for d in DEPTHS:
            print(f"  depth-{d} callers:")
            for fr, n in depths[t][d].most_common(8):
                print(f"    {n / total * 100:6.2f}%  {n:6d}  {fr[:130]}")


main()
