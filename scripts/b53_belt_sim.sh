#!/usr/bin/env bash
# b53 — the wave15.4 roster belt simulation (the b39/b44/b47/b49 harness
# pattern): the b53 belt block is extracted VERBATIM from the workflow YAML
# and graded against the intended verdict matrix under bash -e (the GitHub
# Actions default). Three layers:
#   (1) the VERDICT matrix: the spr= snapshot present + five numeric fields
#       + the arm bit 1 + drift 0 + walks > 0 -> pass; missing/unparsable/
#       not-armed/drift-nonzero/never-served -> FATAL (the shape, never the
#       workload — walks/mobs VALUES are free);
#   (2) the PLACEMENT: the block must sit INSIDE the M=on guard (the b39
#       lesson — outside the guard an OFF leg's unset $LOG kills the step);
#   (3) the COLLISION: the spr= grep stays exact against a snapshot
#       carrying sp= (the sp= prefix must not bleed into spr= and vice
#       versa — the r/== boundary).
# Usage: b53_belt_sim.sh <ab-paired.yml>
set -u
YAML="${1:?usage: b53_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b53 belt block VERBATIM (from its comment header to the
# last roster FATAL check) ---
awk '/# b53 — the wave15.4 roster belt/{f=1}
     f{print}
     /roster walk never served/{exit}' "$YAML" \
  > "$WORK/spr_block.sh"
[ -s "$WORK/spr_block.sh" ] || { echo "SIM-FATAL: the b53 block not found"; exit 1; }

# harness: the block INSIDE the M=on guard (the b39 fixed placement)
cat > "$WORK/inside.sh" <<'HDR'
set -e
M="$1"; LOG="$2"; SC="$3"
if [ "$M" = "on" ]; then
HDR
cat "$WORK/spr_block.sh" >> "$WORK/inside.sh"
cat >> "$WORK/inside.sh" <<'FTR'
fi
echo "CASE-PASS"
FTR

# harness: the block OUTSIDE the guard (the b37/flight-105 death placement)
cat > "$WORK/outside.sh" <<'HDR'
set -e
M="$1"; LOG="$2"; SC="$3"
HDR
cat "$WORK/spr_block.sh" >> "$WORK/outside.sh"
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

# --- the verdict matrix (the spr= block, inside the guard) ---
printf 'hooks@T99: fast=1 sp=37130890/0/2874/1 spr=2874/51234/0/0/1 active=true\n' > "$FIX"
run_case "spr healthy armed shape"      inside on  "$FIX" items-100k  PASS
printf 'hooks@T99: fast=1 spr=3110/17244800/0/0/1 active=true\n' > "$FIX"
run_case "spr mob-heavy armed shape"    inside on  "$FIX" mobs-25k    PASS
printf 'hooks@T99: fast=1 spr=2874/0/0/12/1 active=true\n' > "$FIX"
run_case "spr mixed-serving shape"      inside on  "$FIX" spread-100k PASS
printf 'hooks@T99: fast=1 spr=0/0/0/0/1 active=true\n' > "$FIX"
run_case "spr walk never served"        inside on  "$FIX" items-100k  FATAL
printf 'hooks@T99: fast=1 spr=2874/50000/7/0/1 active=true\n' > "$FIX"
run_case "spr drift nonzero"            inside on  "$FIX" items-100k  FATAL
printf 'hooks@T99: fast=1 spr=2874/50000/0/0/0 active=true\n' > "$FIX"
run_case "spr not armed"                inside on  "$FIX" items-100k  FATAL
printf 'hooks@T99: fast=1 sp=0/0/0/0 active=true\n' > "$FIX"
run_case "spr segment missing"          inside on  "$FIX" items-100k  FATAL
printf 'hooks@T99: fast=1 spr=1/2/3/4 active=true\n' > "$FIX"
run_case "spr segment short (4 fields)" inside on  "$FIX" items-100k  FATAL
printf 'hooks@T99: fast=1 spr=x/y/z/w/v active=true\n' > "$FIX"
run_case "spr segment unparsable"       inside on  "$FIX" items-100k  FATAL

# --- the placement matrix (the b39 lesson) ---
printf 'hooks@T99: fast=1 spr=2874/0/0/0/1 active=true\n' > "$FIX"
run_case "OFF leg inside the guard"     inside off "$FIX" items-100k  PASS
cp "$FIX" "$FIX.bak"
rm -f "$FIX"
run_case "OFF leg outside the guard"    outside off "$FIX" items-100k FATAL
mv "$FIX.bak" "$FIX"
run_case "ON leg outside the guard"     outside on  "$FIX" items-100k  PASS

# --- the collision matrix (the segment anchors stay exact) ---
LINE='hooks@T958: fast=1 mirror=615 sp=37130890/0/2874/1 spr=2874/51234/0/0/1 tb=30770093/19980176/10789917/10694389/95528/0/0/1 raw=1806/2574/54/18/1734/0 tbR=1207/896/311/0/0/0/4 active=true desync=0'
SP=$(printf '%s\n' "$LINE" | grep -oE "sp=[0-9]+/[0-9]+/[0-9]+/[0-9]+" || true)
SPR=$(printf '%s\n' "$LINE" | grep -oE "spr=[0-9]+/[0-9]+/[0-9]+/[0-9]+/[0-9]+" || true)
TBR=$(printf '%s\n' "$LINE" | grep -oE "tbR=[0-9]+/[0-9]+/[0-9]+/[0-9]+/[0-9]+/[0-9]+/[0-9]+" || true)
c() { # tag got want
  if [ "$2" = "$3" ]; then echo "ok   $1"; PASS=$((PASS+1)); else echo "FAIL $1: got [$2] want [$3]"; FAIL=$((FAIL+1)); fi
}
c "sp= grep exact on the 4-segment line"    "$SP"  "sp=37130890/0/2874/1"
c "spr= grep exact on the 4-segment line"   "$SPR" "spr=2874/51234/0/0/1"
c "tbR= grep exact on the 4-segment line"   "$TBR" "tbR=1207/896/311/0/0/0/4"
# the r/== boundary: the spr= pattern must not match the sp= segment and
# the sp= pattern must not swallow the spr= tail
SPBAD=$(printf 'spr=1/2/3/4/5\n' | grep -oE "sp=[0-9]+(/[0-9]+){3}" || true)
c "sp= does not match spr= (r/ boundary)"   "$SPBAD" ""

echo "B53-SIM: $PASS passed, $FAIL failed"
[ "$FAIL" = "0" ]
