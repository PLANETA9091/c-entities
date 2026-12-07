#!/usr/bin/env bash
# b49 — the wave15.3 phase-C belt simulation (the b39/b44/b47 harness
# pattern): the b49 belt block is extracted VERBATIM from the workflow YAML
# and graded against the intended verdict matrix under bash -e (the GitHub
# Actions default). Three layers:
#   (1) the VERDICT matrix: the tbR= snapshot present + seven numeric fields
#       -> pass; missing or unparsable -> FATAL (the shape, never the
#       workload — tbR=0/0/0/0/0/0/0 and a warmup-fired value are both
#       healthy shapes);
#   (2) the PLACEMENT: the block must sit INSIDE the M=on guard (the b39
#       lesson — outside the guard an OFF leg's unset $LOG kills the step);
#   (3) the COLLISION: the tb= and raw= greps stay exact against a snapshot
#       carrying all three segments (no anchor bleed).
# Usage: b49_belt_sim.sh <ab-paired.yml>
set -u
YAML="${1:?usage: b49_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b49 belt block VERBATIM (from its comment header to the
# closing esac of the case) ---
awk '/# b49 — the wave15.3 phase-C belt/{f=1}
     f{print}
     /tbR= snapshot missing or unparsable/{getline; print; exit}' "$YAML" \
  > "$WORK/tbr_block.sh"
[ -s "$WORK/tbr_block.sh" ] || { echo "SIM-FATAL: the b49 block not found"; exit 1; }

# harness: the block INSIDE the M=on guard (the b39 fixed placement)
cat > "$WORK/inside.sh" <<'HDR'
set -e
M="$1"; LOG="$2"; SC="$3"
if [ "$M" = "on" ]; then
HDR
cat "$WORK/tbr_block.sh" >> "$WORK/inside.sh"
cat >> "$WORK/inside.sh" <<'FTR'
fi
echo "CASE-PASS"
FTR

# harness: the block OUTSIDE the guard (the b37/flight-105 death placement)
cat > "$WORK/outside.sh" <<'HDR'
set -e
M="$1"; LOG="$2"; SC="$3"
HDR
cat "$WORK/tbr_block.sh" >> "$WORK/outside.sh"
cat >> "$WORK/outside.sh" <<'FTR'
echo "CASE-PASS"
FTR

PASS=0; FAIL=0
run_case() { # tag harness M log sc expected
  local tag="$1" h="$2" m="$3" log="$4" sc="$5" want="$6"
  local rc=0
  bash "$WORK/$h.sh" "$m" "$log" "$sc" >"$WORK/out.txt" 2>&1 || rc=$?
  local got="FATAL"
  grep -q "CASE-PASS" "$WORK/out.txt" && got="PASS"
  if [ "$got" = "$want" ]; then
    echo "ok   $tag -> $got"
    PASS=$((PASS+1))
  else
    echo "FAIL $tag -> got $got want $want"; sed -n '1,6p' "$WORK/out.txt"
    FAIL=$((FAIL+1))
  fi
}

FIX="$WORK/server.log"

# --- the verdict matrix (the tbR= block, inside the guard) ---
printf 'hooks@T99: fast=1 tb=0/0/0/0/0/0/0/1 raw=0/812/0/0/0/0 tbR=0/0/0/0/0/0/0 active=true\n' > "$FIX"
run_case "tbR steady-zero shape"        inside on  "$FIX" items-100k  PASS
printf 'hooks@T99: fast=1 tb=0/0/0/0/0/0/0/1 raw=812/1200/54/17/741/0 tbR=1207/896/311/0/0/0/4 active=true\n' > "$FIX"
run_case "tbR warmup-fired shape"       inside on  "$FIX" mobs-25k    PASS
printf 'hooks@T99: fast=1 tb=0/0/0/0/0/0/0/1 raw=0/812/0/0/0/0 active=true\n' > "$FIX"
run_case "tbR segment missing"          inside on  "$FIX" items-100k  FATAL
printf 'hooks@T99: fast=1 tbR=1/2/3/4/5/6 raw=0/0/0/0/0/0 active=true\n' > "$FIX"
run_case "tbR segment short (6 fields)" inside on  "$FIX" items-100k  FATAL
printf 'hooks@T99: fast=1 tbR=x/y/z/0/0/0/0 raw=0/0/0/0/0/0 active=true\n' > "$FIX"
run_case "tbR segment unparsable"       inside on  "$FIX" items-100k  FATAL

# --- the placement matrix (the b39 lesson) ---
printf 'hooks@T99: fast=1 tbR=0/0/0/0/0/0/0 active=true\n' > "$FIX"
run_case "OFF leg inside the guard"     inside off "$FIX" items-100k  PASS
cp "$FIX" "$FIX.bak"
rm -f "$FIX"
run_case "OFF leg outside the guard"    outside off "$FIX" items-100k FATAL
mv "$FIX.bak" "$FIX"
run_case "ON leg outside the guard"     outside on  "$FIX" items-100k  PASS

# --- the collision matrix (the segment anchors stay exact) ---
LINE='hooks@T958: fast=1 mirror=615 tb=30770093/19980176/10789917/10694389/95528/0/0/1 raw=1806/2574/54/18/1734/0 tbR=1207/896/311/0/0/0/4 active=true desync=0'
TB=$(printf '%s\n' "$LINE" | grep -oE "tb=[0-9]+/[0-9]+/[0-9]+/[0-9]+/[0-9]+/[0-9]+/[0-9]+/[01]" || true)
RAW=$(printf '%s\n' "$LINE" | grep -oE "raw=[0-9]+/[0-9]+/[0-9]+/[0-9]+/[0-9]+/[0-9]+" || true)
TBR=$(printf '%s\n' "$LINE" | grep -oE "tbR=[0-9]+/[0-9]+/[0-9]+/[0-9]+/[0-9]+/[0-9]+/[0-9]+" || true)
c() { # tag got want
  if [ "$2" = "$3" ]; then echo "ok   $1"; PASS=$((PASS+1)); else echo "FAIL $1: got [$2] want [$3]"; FAIL=$((FAIL+1)); fi
}
c "tb= grep exact on the 3-segment line"   "$TB"  "tb=30770093/19980176/10789917/10694389/95528/0/0/1"
c "raw= grep exact on the 3-segment line"  "$RAW" "raw=1806/2574/54/18/1734/0"
c "tbR= grep exact on the 3-segment line"  "$TBR" "tbR=1207/896/311/0/0/0/4"

echo "B49-SIM: $PASS passed, $FAIL failed"
[ "$FAIL" = "0" ]
