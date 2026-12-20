#!/usr/bin/env bash
# b105 — the activation stamp serve belt proof harness.
#
# Extracts the b105 as= belt block VERBATIM from the workflow, wraps it in
# the M=on guard (the b39 lesson: the placement is load-bearing) and grades
# the case matrix: the armed ok shape PASS (the stamps landed, the forks
# fired, the mixed-200k workload assert), the armed ok on the non-goal legs
# PASS (the b35 lesson: assert the SHAPE, never the workload), the armed
# /off FATAL (the switch not honored — the b185 lesson), the armed /BAD
# FATAL (the latch died — the honest refuse class), the armed
# zero-stamps/zero-forks on mixed-200k FATAL (a dead fork ride), the
# missing snapshot FATAL, the opt-out clean shape PASS (0/0/0/off — the
# exact pre-b105 shape), the opt-out dirty counters FATAL, and the token
# coexistence PASS (the b85 token-collision lesson: the as= token must not
# shadow or be shadowed by the aq=/rf=/wl=/ia=/pg= tokens).
#
# Usage: b105_belt_sim.sh <yaml-path>
set -u
YAML="${1:?usage: b105_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b105 belt block VERBATIM from the YAML ---
awk '/# b105 - the ACTIVATION STAMP SERVE belt/{f=1}
     f{print}
     f && /as= snapshot missing/{getline; print; exit;}' "$YAML" \
  > "$WORK/b105_block.sh"
[ -s "$WORK/b105_block.sh" ] || { echo "SIM-FATAL: the b105 block not found"; exit 1; }

# the harness: the block INSIDE the M=on guard (the shipped placement)
cat > "$WORK/new.sh" <<'HDR'
set -e
M="$1"; SC="$2"; LOG="$3"; AST="$4"
CE_ASTAMP_INPUT="$AST"
if [ "$M" = "on" ]; then
HDR
cat "$WORK/b105_block.sh" >> "$WORK/new.sh"
cat >> "$WORK/new.sh" <<'FTR'
fi
echo "CASE-PASS"
FTR

PASS=0; FAIL=0
run_case() { # tag M SC AST log-fixture expected
  local tag="$1" m="$2" sc="$3" ast="$4" fixture="$5" exp="$6"
  local out rc
  out=$(bash "$WORK/new.sh" "$m" "$sc" "$fixture" "$ast" 2>&1); rc=$?
  case "$exp" in
    PASS) if [ $rc -eq 0 ] && [ "${out#CASE-PASS}" != "$out" ]; then
            echo "ok   $tag"; PASS=$((PASS+1)); return; fi ;;
    DIE)  if [ $rc -ne 0 ]; then echo "ok   $tag (rc=$rc: $(echo "$out" | tail -1 | cut -c1-60))"; PASS=$((PASS+1)); return; fi ;;
  esac
  echo "FAIL $tag (rc=$rc: $(echo "$out" | tail -2 | head -1 | cut -c1-70))"; FAIL=$((FAIL+1))
}

mklog() { # $1 = the hooks@ tail line; echoes the fixture path
  printf 'boot line\n%s\n' "$1" > "$WORK/log_tmp"
  echo "$WORK/log_tmp"
}

# --- the case matrix ---
H_ON="hooks@800: fast=79 mirror=6458 desync=0 active=true bigbox=4/173000 bigboxPass=0/0"
run_case "armed-ok-mixed"       on  mixed-200k true  "$(mklog "$H_ON aq=338/499/1828/ok as=27000000/14/295/ok")" PASS
run_case "armed-ok-miss-class"  on  mixed-200k true  "$(mklog "$H_ON aq=338/499/1828/ok as=18900000/2950/295/ok")" PASS
run_case "armed-ok-nongoal"     on  items-100k true  "$(mklog "$H_ON aq=0/0/0/off as=1200000/2/20/ok")" PASS
run_case "armed-off-honored-no" on  mixed-200k true  "$(mklog "$H_ON aq=0/826/0/off as=0/0/0/off")" DIE
run_case "armed-bad-latch"      on  mixed-200k true  "$(mklog "$H_ON aq=338/499/1828/ok as=100/0/3/BAD")" DIE
run_case "zero-stamps-mixed"    on  mixed-200k true  "$(mklog "$H_ON aq=338/499/1828/ok as=0/0/0/ok")" DIE
run_case "zero-forks-mixed"     on  mixed-200k true  "$(mklog "$H_ON aq=338/499/1828/ok as=18900000/0/0/ok")" DIE
run_case "missing-snapshot"     on  mixed-200k true  "$(mklog "$H_ON wl=0/0/off")" DIE
run_case "optout-clean"         on  mixed-200k false "$(mklog "$H_ON aq=0/0/0/off as=0/0/0/off")" PASS
run_case "optout-dirty"         on  mixed-200k false "$(mklog "$H_ON aq=0/0/0/off as=27000000/14/295/ok")" DIE
run_case "token-coexistence"    on  mixed-200k true  "$(mklog "$H_ON wl=0/0/off rg=0/0/0/0/0/0/off aq=338/499/1828/ok as=27000000/14/295/ok ia=0/0/0/0/off rf=3/0/0/4942/ok pg=0/513/ok")" PASS
run_case "bad-missing-entirely" on  mixed-200k true  "$(mklog 'hooks@800: active=true desync=0')" DIE

echo "b105 belt sim: $PASS pass / $FAIL fail"
[ $FAIL -eq 0 ] || exit 1
