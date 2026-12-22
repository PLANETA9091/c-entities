#!/usr/bin/env bash
# b116 — the SIT_TICKS MIRROR javap pins (the L70 mirror protocol extension
# to SteppedInterpolationTracker.ticksSinceLastStep + the predictedDelta
# idempotent-skip). The mirror's exactness license rests on the census of
# EVERY touch of the two fields in the shipped 26.3 jar. If any moves,
# the mirror MUST be re-censused (the harness FAILS and the consult dies
# honestly — the A5/b105 precedent).
#
#   P1  ticksSinceLastStep is `private int` (non-final) — the mirror
#       protocol's plainUnsafe pair is the same field access class.
#   P2  THE WRITERS of ticksSinceLastStep (putfield sites): the census
#       must name EVERY method carrying one. License: the mirror flush
#       probe list = the writer set ∪ the packer set (addStep/replaceAll).
#   P3  THE READERS of ticksSinceLastStep (getfield sites): each reader
#       outside the cohort-exit drain arm needs either the flush probe
#       or the exact-path route (the mirror must never serve a stale
#       value to a vanilla reader).
#   P4  predictedDelta is `private Vec3` (the reference is REPLACED on
#       write — ref-compare against Vec3.ZERO is the idempotent-skip
#       gate; the field is never final).
#   P5  addStep's PositionStep constructor packs ticksSinceLastStep (the
#       packer is real — the flush probe is not cosmetic).
#
# Usage: b116_sit_pin.sh [paper-jar]
set -u
JAR="${1:-/home/z/my-project/work/server/versions/26.3/paper-26.3.jar}"
JAVAP=/tmp/jdk-25.0.5.1+2/bin/javap
[ -x "$JAVAP" ] || JAVAP=$(command -v javap)
[ -f "$JAR" ] || { echo "PIN-FATAL: jar missing: $JAR"; exit 1; }

T=$(mktemp -d)
trap 'rm -rf "$T"' EXIT

CLAZZ=net.minecraft.world.entity.SteppedInterpolationTracker

cd "$T"
unzip -o -q "$JAR" "$CLAZZ" 2>/dev/null || true
CP="$T:$JAR"
CLSFILE="$T/$CLAZZ"

echo "=== P1/P4: the field declarations ==="
$JAVAP -p -cp "$CP" $CLAZZ | grep -E "ticksSinceLastStep|predictedDelta|steps| SteppedInterpolationTracker\("

echo "=== P2+P3: the full member census (writers/readers by method) ==="
$JAVAP -p -c -cp "$CP" $CLAZZ > sit_tracker.bc
grep -n "putfield.*ticksSinceLastStep\|getfield.*ticksSinceLastStep" sit_tracker.bc | wc -l
echo "--- per-method split ---"
python3 - <<'EOF'
import re
cur = '?'
for ln in open('sit_tracker.bc'):
    m = re.match(r'^  [\w ]*?([\w<>$]+)\(.*\);?\s*$', ln.rstrip())
    if m:
        cur = m.group(1)
    if 'ticksSinceLastStep' in ln and ('putfield' in ln or 'getfield' in ln):
        kind = 'WRITE' if 'putfield' in ln else 'READ'
        print(f"{kind:6s} {cur:30s} {ln.strip()[:100]}")
EOF

echo "=== P5: addStep body — the PositionStep pack ==="
$JAVAP -p -c -cp "$CP" $CLAZZ 2>/dev/null | awk '/void addStep|addStep\(/,/^$/' | head -40

echo "=== PIN-DONE ==="
