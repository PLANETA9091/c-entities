#!/usr/bin/env python3
"""b125 T4 alloc census: aggregate jdk.ObjectAllocationSample (the #264 ON-leg
print or a fresh jfr) into class x chain buckets, with dedicated rolls for the
two diet targets:
  (a) AABB setPos chains  (makeBoundingBox / setPosRaw / setBoundingBox)
  (b) the network buffer family (ByteBuf / byte[] encode sites, humongous cohort)

Usage: b125_t4_census.py <alloc.txt | rec.jfr> [--top N] [--frames N]
"""
import subprocess, sys, re, os
from collections import Counter, defaultdict

JFR_BIN = os.environ.get("JFR_BIN", "/home/z/my-project/work/jdk/bin/jfr")

AABB_RE = re.compile(r"makeBoundingBox|setBoundingBox|setPosRaw|setPos\b|EntityDimensions")
NET_RE = re.compile(r"ByteBuf|PooledByteBuf|AbstractByteBuf|Netty|encode|Clientbound|Serverbound"
                    r"|PacketEncoder|MessageToByteEncoder|VarInt|packet")
HUMONGOUS_MB = 2.0  # >= 2MB sampled weight = humongous-class cohort on a 2MB region


def load_events(path):
    if path.endswith(".jfr"):
        proc = subprocess.run([JFR_BIN, "print", "--events", "jdk.ObjectAllocationSample", path],
                              capture_output=True, text=True)
        if proc.returncode != 0:
            raise RuntimeError(proc.stderr[:400])
        return proc.stdout.splitlines()
    with open(path) as f:
        return f.read().splitlines()


def main():
    path = sys.argv[1]
    topn = int(sys.argv[sys.argv.index("--top") + 1]) if "--top" in sys.argv else 25
    frames_n = int(sys.argv[sys.argv.index("--frames") + 1]) if "--frames" in sys.argv else 5
    lines = load_events(path)

    by_class = Counter()
    by_site = Counter()          # class <- N frames
    by_thread = Counter()
    aabb_chains = Counter()      # full chain key -> weight
    aabb_sites = Counter()       # caller of the AABB alloc (first 2 frames above ctor)
    net_chains = Counter()
    net_by_class = Counter()
    hum_sites = Counter()        # weight >= HUMONGOUS_MB
    hum_by_class = Counter()
    total = 0.0
    n = 0
    aabb_w = 0.0
    net_w = 0.0
    hum_w = 0.0
    cur = {}
    frames = []
    in_frames = False
    thread = None
    times = []
    for line in lines:
        s = line.strip()
        m = re.match(r'startTime = (\S+) \(', s)
        if m:
            times.append(m.group(1))
            continue
        m = re.match(r'objectClass = ([\w$\[\].]+)\b', s)
        if m:
            cur['cls'] = m.group(1)
            continue
        m = re.match(r'weight = ([\d.]+) (MB|KB|GB)', s)
        if m:
            mult = {'KB': 1e3, 'MB': 1e6, 'GB': 1e9}[m.group(2)]
            cur['w'] = float(m.group(1)) * mult
            continue
        m = re.match(r'eventThread = "([^"]+)"', s)
        if m:
            thread = m.group(1)
            continue
        if s == "stackTrace = [":
            in_frames = True
            frames = []
            continue
        if in_frames:
            if s == "]":
                in_frames = False
                cls = cur.get('cls')
                w = cur.get('w', 0.0)
                if cls and w:
                    total += w
                    n += 1
                    by_class[cls] += w
                    by_thread[thread] += w
                    key = cls + "  <-  " + " <- ".join(frames[:frames_n])
                    by_site[key] += w
                    chain = " <- ".join(frames[:frames_n])
                    if AABB_RE.search(chain):
                        aabb_w += w
                        aabb_chains[chain] += w
                        # caller of the box ctor (frames[0] = ctor/alloc site, frames[1..] = callers)
                        aabb_sites[" <- ".join(frames[1:3])] += w
                    if NET_RE.search(chain) or "byte[]" == cls or "ByteBuf" in cls:
                        net_w += w
                        net_chains[chain] += w
                        net_by_class[cls] += w
                    if w >= HUMONGOUS_MB:
                        hum_w += w
                        hum_by_class[cls] += w
                        hum_sites[chain] += w
                cur = {}
                frames = []
            elif re.match(r"^[\w$.]+\.[\w$<>]+\(", s):
                frames.append(re.sub(r" line: \d+$", "", s))
    print(f"events={n} total_weight={total/1e9:.2f} GB")
    if times:
        print(f"window: {times[0]} .. {times[-1]}")
    print("\n== top classes ==")
    for c, w in by_class.most_common(topn):
        print(f"{w/1e6:9.1f} MB  {c}")
    print("\n== by thread ==")
    for t, w in by_thread.most_common(10):
        print(f"{w/1e9:8.3f} GB  {t}")
    print(f"\n== AABB family total {aabb_w/1e9:.2f} GB ==")
    print("-- callers (2 frames above box alloc):")
    for k, w in aabb_sites.most_common(15):
        print(f"{w/1e6:9.1f} MB  {k}")
    print("-- top chains:")
    for k, w in aabb_chains.most_common(10):
        print(f"{w/1e6:9.1f} MB  {k}")
    print(f"\n== NETWORK family total {net_w/1e9:.2f} GB (broad incl byte[]) ==")
    print("-- classes:")
    for c, w in net_by_class.most_common(15):
        print(f"{w/1e6:9.1f} MB  {c}")
    print("-- top chains:")
    for k, w in net_chains.most_common(15):
        print(f"{w/1e6:9.1f} MB  {k}")
    print(f"\n== HUMONGOUS cohort (>= {HUMONGOUS_MB} MB sampled) total {hum_w/1e9:.2f} GB ==")
    print("-- classes:")
    for c, w in hum_by_class.most_common(12):
        print(f"{w/1e6:9.1f} MB  {c}")
    print("-- top sites:")
    for k, w in hum_sites.most_common(12):
        print(f"{w/1e6:9.1f} MB  {k}")


if __name__ == "__main__":
    main()
