#!/bin/bash
# b108 — the tracker commit route lanes belt proof harness (the b107 shape).
#
# Extracts the b108 tc= belt block VERBATIM from the workflow, wraps it in
# the M=on guard (the b39 lesson: the placement is load-bearing) and grades
# the case matrix: the armed ok shape PASS, the armed /hfail PASS (the
# inert-by-content class — the handle resolve failed, route 1 wholesale,
# the exact pre-b108 shape — NOT a correctness error), the armed /off
# FATAL (the switch not honored), the armed /BAD FATAL (the 1:1 invariant
# drifted — the plumbing drift), the missing snapshot FATAL, the opt-out
# clean shape PASS (0/0/0/0/off — the exact pre-b108 drain), the opt-out
# dirty counters FATAL, and the token coexistence PASS (the b85 token-
# collision lesson: the tc= token must not shadow or be shadowed by the
# inb=/as=/ia=/pg= tokens).
#
# Usage: b108_belt_sim.sh <yaml-path>
set -u
YAML="${1:?usage: b108_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b108 belt block VERBATIM from the YAML ---
awk '/# b108 - the TRACKER COMMIT ROUTE LANES belt/{f=1}
     f{print}
     f && /tc= snapshot missing/{getline; print; exit;}' "$YAML" \
  > "$WORK/b108_block.sh"
[ -s "$WORK/b108_block.sh" ] || { echo "SIM-FATAL: the b108 block not found"; exit 1; }

# the harness: the block INSIDE the M=on guard (the shipped placement)
cat > "$WORK/new.sh" <<'HDR'
set -e
M="$1"; SC="$2"; LOG="$3"; INS="$4"
CE_TLANES_INPUT="$INS"
if [ "$M" = "on" ]; then
HDR
cat "$WORK/b108_block.sh" >> "$WORK/new.sh"
cat >> "$WORK/new.sh" <<'FTR'
fi
echo "CASE-PASS"
FTR

PASS=0; FAIL=0
run_case() { # tag M SC INS log-fixture expected
  local tag="$1" m="$2" sc="$3" ins="$4" fixture="$5" exp="$6"
  local out rc
  out=$(bash "$WORK/new.sh" "$m" "$sc" "$fixture" "$ins" 2>&1); rc=$?
  case "$exp" in
    PASS) if [ $rc -eq 0 ] && [ "${out#CASE-PASS}" != "$out" ]; then
            echo "ok   $tag"; PASS=$((PASS+1)); return; fi ;;
    DIE)  if [ $rc -ne 0 ]; then echo "ok   $tag (rc=$rc: $(echo "$out" | tail -1 | cut -c1-60))"; PASS=$((PASS+1)); return; fi ;;
  esac
  echo "FAIL $tag (rc=$rc: $(echo "$out" | tail -2 | head -1 | cut -c1-70))"; FAIL=$((FAIL+1))
}

mklog() { # $1 = the unique fixture index, $2 = the hooks@ tail line; echoes the path
  printf 'boot line\n%s\n' "$2" > "$WORK/log_tmp.$1"
  echo "$WORK/log_tmp.$1"
}
SIMN=0

# --- the case matrix ---
H_ON="hooks@800: fast=79 mirror=6458 desync=0 active=true bigbox=4/173000 bigboxPass=0/0"
H_ROUTE_OK="$H_ON tc=0/520942/1035478/1035478/0/ok"
H_ROUTE_HFAIL="$H_ON tc=0/1739210/0/0/0/hfail"
H_ROUTE_BAD="$H_ON tc=412833/210944/1167033/1/0/BAD"
H_ROUTE_OFF="$H_ON tc=0/0/0/0/0/off"
H_ROUTE_ARM="$H_ON tc=0/0/0/0/0/arm"
H_COEXIST="$H_ON as=0/0/0/off ia=0/0/0/0/off inb=0/0/0/0/0/0/0/ok tc=0/520942/1035478/1035478/0/ok"
H_DIRTY_OFF="$H_ON tc=5/0/0/0/off"
H_COEXIST_BAD="$H_ON tc=0/0/0/0/0/ok"

L_OK=$(mklog 1 "$H_ROUTE_OK")
L_HFAIL=$(mklog 2 "$H_ROUTE_HFAIL")
L_BAD=$(mklog 3 "$H_ROUTE_BAD")
L_OFF=$(mklog 4 "$H_ROUTE_OFF")
L_ARM=$(mklog 5 "$H_ROUTE_ARM")
L_COEXIST=$(mklog 6 "$H_COEXIST")
L_DIRTY=$(mklog 7 "$H_DIRTY_OFF")
L_CO_BAD=$(mklog 8 "$H_COEXIST_BAD")
L_NOBELT=$(mklog 9 "$H_ON")

run_case "armed ok mixed-200k"        on  mixed-200k true  "$L_OK"     PASS
run_case "armed ok other-scenario"    on  items-100k  true  "$L_OK"     PASS
run_case "armed hfail (inert class)"  on  mixed-200k true  "$L_HFAIL"  PASS
run_case "armed BAD (1:1 drift)"      on  mixed-200k true  "$L_BAD"    DIE
run_case "armed off (switch ignored)" on  mixed-200k true  "$L_OFF"    DIE
run_case "armed arm (no rows)"        on  mixed-200k true  "$L_ARM"    PASS
run_case "off clean shape"            on  mixed-200k false "$L_OFF"    PASS
run_case "off dirty counters"         on  mixed-200k false "$L_DIRTY"  DIE
run_case "armed coexistence ok"       on  mixed-200k true  "$L_COEXIST" PASS
run_case "armed coexistence ok-shape" on  mixed-200k true  "$L_CO_BAD"  PASS
run_case "missing snapshot"           on  mixed-200k true  "$L_NOBELT"  DIE

echo "b108 belt sim: PASS=$PASS FAIL=$FAIL"
[ "$FAIL" -eq 0 ]
