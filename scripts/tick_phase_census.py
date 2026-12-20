#!/usr/bin/env python3
"""Tick-thread phase census: bucket Server-thread samples by tick phase.

Usage: tick_phase_census.py <rec.jfr>

For every 'Server thread' sample, walks the stack top-down and names the
PHASE = the first phase-marker frame encountered (leaf-side):
  drain (newTrackerTick$), itemFlush (itemTickFlush), walkB (rvDrainApply),
  send (ServerEntity.sendChanges outside drain), despawn (nm*/quiet*),
  activation (ActivationRange), spawn (spServeEntity), vanilla-tick
  (tickNonPassenger/guardEntityTick), save (chunk save/NBT), else 'other'.
Also prints the top leaf frames per phase.
"""
import subprocess, sys, re, os
from collections import Counter, defaultdict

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


def stacks(jfr: str, thread_filter=None):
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
                if frames and (thread_filter is None or thread_filter in (cur_thread or "")):
                    yield cur_thread, frames
            elif s and not s.startswith("startTime") and not s.startswith("objectClass"):
                if MEANING_RE.match(s):
                    frames.append(s)


def phase_of(frames):
    for f in frames:
        for name, rx in PHASES:
            if rx.search(f):
                return name, f
    return "other", frames[0] if frames else "?"


def main():
    jfr = sys.argv[1]
    phase_ct = Counter()
    phase_leaf = defaultdict(Counter)
    phase_caller = defaultdict(Counter)
    total = 0
    for thread, frames in stacks(jfr, thread_filter="Server thread"):
        total += 1
        name, mark = phase_of(frames)
        phase_ct[name] += 1
        leaf = re.sub(r" line: \d+$", "", frames[0])
        phase_leaf[name][leaf] += 1
        if len(frames) > 1:
            phase_caller[name][re.sub(r" line: \d+$", "", frames[1])] += 1
    print(f"Server-thread samples: {total}")
    for name, c in phase_ct.most_common():
        print(f"\n== {name}: {c} = {100.0*c/total:.2f}% ==")
        for f, k in phase_leaf[name].most_common(8):
            print(f"  {100.0*k/c:5.1f}%  {f}")


if __name__ == "__main__":
    main()
