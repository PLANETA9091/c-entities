#!/usr/bin/env bash
# b98 — the router freeze belt proof harness.
#
# Extracts the b98 rf= belt block VERBATIM from the workflow, wraps it in
# the M=on guard (the b39 lesson: the placement is load-bearing) and grades
# the case matrix: the snapshot present and parsed (the LEADING-SPACE
# anchor), the armed ok shape PASS, the armed /arm (the freeze never fired)
# FATAL, the zero-freezes on mixed-200k FATAL (a dead freeze ride), the
# missing snapshot FATAL, the opt-out clean shape PASS, the opt-out dirty
# counters FATAL, the non-goal-scale armed legs PASS (only mixed-200k
# asserts the freezes), the thaw shape PASS (the escape-hatch witness is
# shape-only — the b35 lesson), and the token coexistence PASS (the b85
# token-collision lesson: the rf= token must not shadow or be shadowed by
# the wl=/rg=/aq=/wf= tokens).
#
# Usage: b98_belt_sim.sh <yaml-path>
set -u
YAML="${1:?usage: b98_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b98 belt block VERBATIM from the YAML ---
awk '/# b98 - the ROUTER FREEZE belt/{f=1}
     f{print}
     f && /rf= snapshot missing/{getline; print; exit;}' "$YAML" \
  > "$WORK/b98_block.sh"
[ -s "$WORK/b98_block.sh" ] || { echo "SIM-FATAL: the b98 block not found"; exit 1; }

# the harness: the block INSIDE the M=on guard (the shipped placement)
cat > "$WORK/new.sh" <<'HDR'
set -e
M="$1"; SC="$2"; LOG="$3"; RFI="$4"
CE_RFREEZE_INPUT="$RFI"
if [ "$M" = "on" ]; then
HDR
cat "$WORK/b98_block.sh" >> "$WORK/new.sh"
cat >> "$WORK/new.sh" <<'FTR'
fi
echo "CASE-PASS"
FTR

PASS=0; FAIL=0
run_case() { # tag M SC RFI log-fixture expected
  local tag="$1" m="$2" sc="$3" rfi="$4" fixture="$5" exp="$6"
  local out rc
  out=$(bash "$WORK/new.sh" "$m" "$sc" "$fixture" "$rfi" 2>&1); rc=$?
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
run_case "armed-ok-mixed"      on  mixed-200k true  "$(mklog "$H_ON rf=144/0/23000000/8000000/ok")" PASS
run_case "armed-ok-thaw"       on  mixed-200k true  "$(mklog "$H_ON rf=146/2/23000000/8000000/ok")" PASS
run_case "armed-ok-nongoal"    on  items-100k true  "$(mklog "$H_ON rf=0/0/0/0/arm")" PASS
run_case "armed-arm-no-freeze" on  mixed-200k true  "$(mklog "$H_ON rf=0/0/0/0/arm")" DIE
run_case "zero-freezes-mixed"  on  mixed-200k true  "$(mklog "$H_ON rf=0/0/5000000/2000000/ok")" DIE
run_case "missing-snapshot"    on  mixed-200k true  "$(mklog "$H_ON wl=0/0/off")" DIE
run_case "optout-clean"        on  mixed-200k false "$(mklog "$H_ON rf=0/0/0/0/off")" PASS
run_case "optout-dirty"        on  mixed-200k false "$(mklog "$H_ON rf=144/0/1/2/ok")" DIE
run_case "token-coexistence"   on  mixed-200k true  "$(mklog "$H_ON wl=0/0/off rg=0/0/0/0/0/0/off aq=0/0/0/off rf=144/0/23000000/8000000/ok pg=0/0/ok")" PASS
run_case "bad-missing-entirely" on mixed-200k true  "$(mklog 'hooks@800: active=true desync=0')" DIE

echo "b98 belt sim: $PASS pass / $FAIL fail"
[ $FAIL -eq 0 ] || exit 1
