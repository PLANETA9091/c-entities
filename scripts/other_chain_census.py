#!/usr/bin/env python3
"""Depth-census of the 'other' tick-thread bucket + GC pause stats.

Usage: other_chain_census.py <rec.jfr>
"""
import subprocess, sys, re, os
from collections import Counter

JFR_BIN = os.environ.get("JFR_BIN", "jfr")
MEANING_RE = re.compile(r"^[\w$.]+\.[\w$<>]+\(")
PHASES = [
    ("drain-newTracker", re.compile(r"CeHooks\.newTrackerTick\$")),
    ("itemFlush", re.compile(r"CeHooks\.itemTickFlush")),
    ("walk-drainApply", re.compile(r"CeHooks\.rvDrainApply")),
    ("sendChanges", re.compile(r"ServerEntity\.sendChanges")),
    ("trackerDispatch", re.compile(r"CeHooks\.trackerDispatch")),
    ("despawn-quiet", re.compile(r"CeHooks\.(nm|quiet|despawn)")),
    ("activation", re.compile(r"ActivationRange")),
    ("spawn", re.compile(r"CeHooks\.spServeEntity|NaturalSpawner")),
    ("save-nbt", re.compile(r"(CompoundTag|SerializableChunkData|NbtIo|DataFixer|ChunkSerializer|bzip2|ChunkIO)")),
    ("vanilla-entity-tick", re.compile(r"(tickNonPassenger|guardEntityTick|ServerLevel\.tick|messenger)")),
    ("chunkmap-tick", re.compile(r"ChunkMap\.(tick|newTrackerTick)")),
    ("walk-rv", re.compile(r"CeHooks\.(rv|ttl|canSee|tsk)")),
]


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


def phase_of(frames):
    for f in frames:
        for name, rx in PHASES:
            if rx.search(f):
                return name
    return "other"


def main():
    jfr = sys.argv[1]
    chains = Counter()
    tops = Counter()
    total = 0
    for thread, frames in stacks(jfr, thread_filter="Server thread"):
        if phase_of(frames) != "other":
            continue
        total += 1
        meaningful = [norm(f) for f in frames[:5]]
        chains[" <- ".join(meaningful[:4])] += 1
        tops[meaningful[0]] += 1
    print(f"'other' bucket samples: {total}")
    print("\n== leaf ==")
    for f, c in tops.most_common(12):
        print(f"{100.0*c/total:5.1f}%  {f}")
    print("\n== depth-4 chains from leaf ==")
    for f, c in chains.most_common(30):
        print(f"{100.0*c/total:5.1f}%  {f}")


if __name__ == "__main__":
    main()
