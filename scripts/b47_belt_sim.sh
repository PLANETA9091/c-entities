#!/usr/bin/env bash
# b47 — the raw-regime pricing belt simulation (the b39/b44 harness pattern):
# the b47 belt block is extracted VERBATIM from the workflow YAML and graded
# against the intended verdict matrix under bash -e (the GitHub Actions
# default). Two layers, the b39 lesson verbatim:
#   (1) the VERDICT matrix: the raw= snapshot present + six numeric fields
#       -> pass; missing or unparsable -> FATAL (the shape, never the
#       workload — fired=0 and fired>0 are both healthy shapes);
#   (2) the PLACEMENT: the block must sit INSIDE the M=on guard (the b39
#       lesson — outside the guard an OFF leg's unset $LOG kills the step).
# Usage: b47_belt_sim.sh <ab-paired.yml>
set -u
YAML="${1:?usage: b47_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b47 belt block VERBATIM (from its comment header to the
# closing esac of the case) ---
awk '/# b47 — the raw-regime pricing belt/{f=1}
     f{print}
     /raw= snapshot missing or unparsable/{getline; print; exit}' "$YAML" \
  > "$WORK/raw_block.sh"
[ -s "$WORK/raw_block.sh" ] || { echo "SIM-FATAL: the b47 block not found"; exit 1; }

# harness: the block INSIDE the M=on guard (the b39 fixed placement)
cat > "$WORK/inside.sh" <<'HDR'
set -e
M="$1"; LOG="$2"; SC="$3"
if [ "$M" = "on" ]; then
HDR
cat "$WORK/raw_block.sh" >> "$WORK/inside.sh"
cat >> "$WORK/inside.sh" <<'FTR'
fi
echo "CASE-PASS"
FTR

# harness: the block OUTSIDE the guard (the b37/flight-105 death placement)
cat > "$WORK/outside.sh" <<'HDR'
set -e
M="$1"; LOG="$2"; SC="$3"
HDR
cat "$WORK/raw_block.sh" >> "$WORK/outside.sh"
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

# --- the verdict matrix (the raw= block, inside the guard) ---
printf 'hooks@T99: fast=1 raw=0/812/0/0/0/0 ttlDecl=0/0/0/0/0/0/0 active=true\n' > "$FIX"
run_case "raw steady-zero shape"        inside on  "$FIX" items-100k  PASS
printf 'hooks@T99: fast=1 raw=137/9215/137/0/0/0 ttlDecl=0/0/0/0/0/0/0 active=true\n' > "$FIX"
run_case "raw churn-fired shape"        inside on  "$FIX" mobs-25k    PASS
printf 'hooks@T99: fast=1 raw=0/4096/0/4096/0/0 ttlDecl=0/0/0/0/0/0/0 active=true\n' > "$FIX"
run_case "raw size-floor shape"         inside on  "$FIX" mixed-150k  PASS
printf 'hooks@T99: fast=1 ttlDecl=0/0/0/0/0/0/0 active=true\n' > "$FIX"
run_case "raw segment missing"          inside on  "$FIX" items-100k  FATAL
printf 'hooks@T99: fast=1 raw=1/2/3/4/5 ttlDecl=0/0/0/0/0/0/0 active=true\n' > "$FIX"
run_case "raw segment short (5 fields)" inside on  "$FIX" items-100k  FATAL
printf 'hooks@T99: fast=1 raw=x/y/z/0/0/0 ttlDecl=0/0/0/0/0/0/0 active=true\n' > "$FIX"
run_case "raw segment unparsable"       inside on  "$FIX" items-100k  FATAL

# --- the placement matrix (the b39 lesson) ---
printf 'hooks@T99: fast=1 raw=0/812/0/0/0/0 active=true\n' > "$FIX"
run_case "OFF leg inside the guard"     inside off "$FIX" items-100k  PASS
cp "$FIX" "$FIX.bak"
rm -f "$FIX"
run_case "OFF leg outside the guard"    outside off "$FIX" items-100k FATAL
mv "$FIX.bak" "$FIX"
run_case "ON leg outside the guard"     outside on  "$FIX" items-100k  PASS

echo "B47-SIM: $PASS passed, $FAIL failed"
[ "$FAIL" = "0" ]
