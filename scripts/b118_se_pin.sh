#!/usr/bin/env bash
# b118 — the Unsafe-object serve javap pins (the per-row EMPTY/NO_OP mirror
# protocol for ServerEntity.trackedPlayers + interpolationTracker).
# The mirror's exactness license rests on the census of EVERY touch of the
# two fields in the shipped 26.3 jar. If any moves, the mirror MUST be
# re-censused (the harness FAILS and the consult dies honestly — the
# b116/A5 precedent).
#
#   P1  trackedPlayers is `private Set<ServerPlayer>` (non-final) — the
#       plainUnsafe pair is the same field access class.
#   P2  THE WRITERS of trackedPlayers (putfield/invokedynamic set sites
#       reachable in-class): the census must name EVERY method carrying
#       one. License: the knock probe list = the writer set.
#   P3  THE READERS of trackedPlayers (getfield sites): each reader
#       outside the dispatch fast-exit needs either the knock-protocol
#       safety (the byte mirrors the EMPTINESS, never the set identity)
#       or the exact-path route.
#   P4  interpolationTracker: the writer set (the knock list) + the
#       default-value init site (the NO_OP seed).
#   P5  the ServerEntity constructor: which of the two fields get a
#       non-default seed (the mirror's initial fill class).
#
# Usage: b118_se_pin.sh [paper-jar]
set -u
JAR="${1:-/home/z/my-project/work/server/versions/26.3/paper-26.3.jar}"
JAVAP=/tmp/jdk-25.0.5.1+2/bin/javap
[ -x "$JAVAP" ] || JAVAP=$(command -v javap)
[ -f "$JAR" ] || { echo "PIN-FATAL: jar missing: $JAR"; exit 1; }

T=$(mktemp -d)
trap 'rm -rf "$T"' EXIT

CLAZZ=net.minecraft.server.level.ServerEntity

cd "$T"
unzip -o -q "$JAR" "$CLAZZ" 2>/dev/null || true
CP="$T:$JAR"

echo "=== P1/P4/P5: the field declarations ==="
$JAVAP -p -cp "$CP" $CLAZZ | grep -E "trackedPlayers|interpolationTracker| ServerEntity\("

echo "=== P2/P3/P4: the full member census ==="
$JAVAP -p -c -cp "$CP" $CLAZZ > se.bc
echo "putfield trackedPlayers: $(grep -c 'putfield.*trackedPlayers' se.bc)"
echo "getfield trackedPlayers: $(grep -c 'getfield.*trackedPlayers' se.bc)"
echo "putfield interpolationTracker: $(grep -c 'putfield.*interpolationTracker' se.bc)"
echo "getfield interpolationTracker: $(grep -c 'getfield.*interpolationTracker' se.bc)"
echo "--- per-method split (writers) ---"
python3 - <<'EOF'
import re
cur = '?'
by = {}
for ln in open('se.bc'):
    m = re.match(r'^  [\w$<>]+\(.*\);?$', ln.strip()) or re.match(r'^  [\w$<>]+;$', ln.strip())
    if m and ln.startswith('  ') and '(' in ln and not ln.startswith('    '):
        cur = ln.strip()
        continue
    if 'putfield' in ln and ('trackedPlayers' in ln or 'interpolationTracker' in ln):
        f = 'trackedPlayers' if 'trackedPlayers' in ln else 'interpolationTracker'
        by.setdefault(f, {}).setdefault(cur, []).append(ln.strip()[:100])
for f, ms in by.items():
    print(f'--- {f} writers ---')
    for m, lines in ms.items():
        print(f'  {m}')
        for l in lines:
            print(f'      {l}')
EOF
echo "--- per-method split (readers) ---"
python3 - <<'EOF'
import re
cur = '?'
by = {}
for ln in open('se.bc'):
    if re.match(r'^  [\w$<>]+\(.*\);?$', ln.strip()) and not ln.startswith('    '):
        cur = ln.strip()
        continue
    if 'getfield' in ln and ('trackedPlayers' in ln or 'interpolationTracker' in ln):
        f = 'trackedPlayers' if 'trackedPlayers' in ln else 'interpolationTracker'
        by.setdefault(f, {}).setdefault(cur, 0)
        by[f][cur] += 1
for f, ms in by.items():
    print(f'--- {f} readers ---')
    for m, n in ms.items():
        print(f'  {n:3d}  {m}')
EOF
echo "=== the OUT-OF-CLASS writers (the whole jar grep for putfield on the two fields via other classes is impossible; the set identity leaks through ServerPlayer seenBy/updatePlayer paths — the dispatch mirror reads EMPTINESS, not identity, so the knock rides the IN-CLASS writers + the ChunkMap updatePlayer/removePlayer guards (the b78 weave points) ==="
echo "PIN-DONE"
