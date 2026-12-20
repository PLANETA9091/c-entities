#!/bin/bash
# b107 — the inside-blocks air serve belt proof harness (the b105 shape).
#
# Extracts the b107 inb= belt block VERBATIM from the workflow, wraps it in
# the M=on guard (the b39 lesson: the placement is load-bearing) and grades
# the case matrix: the armed ok shape PASS (any counter shape — the belt
# NAMES the cohort, the verdict reads it: the b85 fix2 lesson), the armed
# /off FATAL (the switch not honored), the armed /BAD FATAL (the judge
# latched — the honest refuse class), the missing snapshot FATAL, the
# opt-out clean shape PASS (0/0/0/0/0/0/0/off — the exact pre-b107 shape),
# the opt-out dirty counters FATAL, and the token coexistence PASS (the
# b85 token-collision lesson: the inb= token must not shadow or be
# shadowed by the as=/aq=/flm=/pg= tokens).
#
# Usage: b107_belt_sim.sh <yaml-path>
set -u
YAML="${1:?usage: b107_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b107 belt block VERBATIM from the YAML ---
awk '/# b107 - the INSIDE-BLOCKS AIR SERVE belt/{f=1}
     f{print}
     f && /inb= snapshot missing/{getline; print; exit;}' "$YAML" \
  > "$WORK/b107_block.sh"
[ -s "$WORK/b107_block.sh" ] || { echo "SIM-FATAL: the b107 block not found"; exit 1; }

# the harness: the block INSIDE the M=on guard (the shipped placement)
cat > "$WORK/new.sh" <<'HDR'
set -e
M="$1"; SC="$2"; LOG="$3"; INS="$4"
CE_INSIDE_INPUT="$INS"
if [ "$M" = "on" ]; then
HDR
cat "$WORK/b107_block.sh" >> "$WORK/new.sh"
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

mklog() { # $1 = the hooks@ tail line; echoes the fixture path
  printf 'boot line\n%s\n' "$1" > "$WORK/log_tmp"
  echo "$WORK/log_tmp"
}

# --- the case matrix ---
H_ON="hooks@800: fast=79 mirror=6458 desync=0 active=true bigbox=4/173000 bigboxPass=0/0"
# 7 counters: fast/slow/fill/judge/bad/gate-miss/ground + the state
run_case "armed-ok-mixed"       on  mixed-200k true  "$(mklog "$H_ON aq=338/499/1828/ok inb=27000000/140000/27000000/6/0/140000/12/ok")" PASS
run_case "armed-ok-slow-only"   on  mixed-200k true  "$(mklog "$H_ON aq=338/499/1828/ok inb=0/18900000/0/0/0/18900000/0/ok")" PASS
run_case "armed-ok-nongoal"     on  items-100k true  "$(mklog "$H_ON aq=0/0/0/off inb=1200000/60/1200000/0/0/60/1/ok")" PASS
run_case "armed-off-honored-no" on  mixed-200k true  "$(mklog "$H_ON aq=0/826/0/off inb=0/0/0/0/0/0/0/off")" DIE
run_case "armed-bad-latch"      on  mixed-200k true  "$(mklog "$H_ON aq=338/499/1828/ok inb=27000000/140000/27000000/6/1/140000/12/BAD")" DIE
run_case "missing-snapshot"     on  mixed-200k true  "$(mklog "$H_ON wl=0/0/off")" DIE
run_case "optout-clean"         on  mixed-200k false "$(mklog "$H_ON aq=0/0/0/off inb=0/0/0/0/0/0/0/off")" PASS
run_case "optout-dirty"         on  mixed-200k false "$(mklog "$H_ON aq=0/0/0/off inb=27000000/140000/27000000/6/0/140000/12/ok")" DIE
run_case "optout-bad"           on  mixed-200k false "$(mklog "$H_ON aq=0/0/0/off inb=0/0/0/0/1/0/0/BAD")" DIE
run_case "token-coexistence"    on  mixed-200k true  "$(mklog "$H_ON wl=0/0/off rg=0/0/0/0/0/0/off aq=338/499/1828/ok as=27000000/14/295/ok inb=27000000/140000/27000000/6/0/140000/12/ok ia=0/0/0/0/off rf=3/0/0/4942/ok pg=0/513/ok")" PASS
run_case "bad-missing-entirely" on  mixed-200k true  "$(mklog 'hooks@800: active=true desync=0')" DIE

echo "b107 belt sim: $PASS pass / $FAIL fail"
[ $FAIL -eq 0 ] || exit 1
