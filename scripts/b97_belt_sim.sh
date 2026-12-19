#!/usr/bin/env bash
# b97 — the phase-B dispatch lane belt proof harness.
#
# Extracts the b97 wl= belt block VERBATIM from the workflow, wraps it in
# the M=on guard (the b39 lesson: the placement is load-bearing) and grades
# the case matrix: the snapshot present and parsed (the LEADING-SPACE
# anchor), the armed ok shape PASS, the /arm (the fork never fed the lanes)
# FATAL, the all-zero consumed on mixed-200k FATAL (a dead lane ride), the
# BAD (laned != consumed — the 1:1 invariant) FATAL, the missing snapshot
# FATAL, the opt-out clean shape PASS, the opt-out dirty counters FATAL,
# the wfork=false veto PASS (the lanes live inside the fork — the off
# shape is the exact pre-b97 walk), the non-goal-scale armed legs PASS
# (only mixed-200k asserts the lanes), and the token coexistence PASS
# (the b85 token-collision lesson: the wl= token must not shadow or be
# shadowed by the wf=/rg=/aq= tokens).
#
# Usage: b97_belt_sim.sh <yaml-path>
set -u
YAML="${1:?usage: b97_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b97 belt block VERBATIM from the YAML ---
awk '/# b97 - the PHASE-B DISPATCH LANES belt/{f=1}
     f{print}
     f && /wl= snapshot missing/{getline; print; exit;}' "$YAML" \
  > "$WORK/b97_block.sh"
[ -s "$WORK/b97_block.sh" ] || { echo "SIM-FATAL: the b97 block not found"; exit 1; }

# the harness: the block INSIDE the M=on guard (the shipped placement)
cat > "$WORK/new.sh" <<'HDR'
set -e
M="$1"; SC="$2"; LOG="$3"; WLI="$4"; WFI="$5"
CE_WLANES_INPUT="$WLI"
CE_WFORK_INPUT="$WFI"
if [ "$M" = "on" ]; then
HDR
cat "$WORK/b97_block.sh" >> "$WORK/new.sh"
cat >> "$WORK/new.sh" <<'FTR'
fi
echo "CASE-PASS"
FTR

PASS=0; FAIL=0
run_case() { # tag M SC WLI WFI log-fixture expected
  local tag="$1" m="$2" sc="$3" wli="$4" wfi="$5" fixture="$6" exp="$7"
  local out rc
  out=$(bash "$WORK/new.sh" "$m" "$sc" "$fixture" "$wli" "$wfi" 2>&1); rc=$?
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
H_ON="hooks@800: flm=170311/0/41/0/ok tsk=7511182/25271514/0/ok desync=0 active=true wf=23100000/23200000/0/0/11600000/0/ok"
run_case "armed-ok-mixed"        on  mixed-200k true  true  "$(mklog "$H_ON rg=0/0/0/0/0/0/off wl=23090000/23090000/ok")" PASS
run_case "armed-ok-nongoal"      on  items-100k true  true  "$(mklog "$H_ON wl=550000/550000/ok")" PASS
run_case "armed-arm-fork-starved" on mixed-200k true true  "$(mklog "$H_ON wl=0/0/arm")" DIE
run_case "armed-zero-mixed"      on  mixed-200k true  true  "$(mklog "$H_ON wl=0/0/ok")" DIE
run_case "bad-1to1"              on  mixed-200k true  true  "$(mklog "$H_ON wl=23090000/23089999/BAD")" DIE
run_case "missing-snapshot"      on  mixed-200k true  true  "$(mklog "$H_ON rg=0/0/0/0/0/0/off")" DIE
run_case "optout-clean"          on  mixed-200k false true  "$(mklog "$H_ON wl=0/0/off")" PASS
run_case "optout-dirty"          on  mixed-200k false true  "$(mklog "$H_ON wl=500000/500000/ok")" DIE
run_case "wfork-veto-off-shape"  on  mixed-200k true  false "$(mklog "$H_ON wl=0/0/off")" PASS
run_case "token-coexistence"     on  mixed-200k true  true  "$(mklog "$H_ON rg=0/0/0/0/0/0/off aq=0/0/0/off wl=23090000/23090000/ok pg=0/0/ok")" PASS
run_case "bad-missing-entirely"  on  mixed-200k true  true  "$(mklog 'hooks@800: active=true desync=0')" DIE

echo "b97 belt sim: $PASS pass / $FAIL fail"
[ $FAIL -eq 0 ] || exit 1
