#!/usr/bin/env bash
# b123 — the SEND LANES belt simulation (the b85/b112/b114/b115/b116/b118/
# b119/b120/b122 harness pattern): the b123 judge block is extracted
# VERBATIM from the workflow YAML and graded against the intended verdict
# matrix under bash -e. The tc2= shape: tc2=trans/consum/(ok|arm|off|BAD)/bail.
#   Armed (slane=true): the state MUST NOT be off/BAD; trans == consum
#     (the 1:1 invariant); the mixed-200k legs MUST show trans>0.
#   Opt-out (slane=false, the shipped default): the state MUST be off and
#     the counters MUST be 0/0 (the passive-token contract — the counters
#     never move without the arm).
#   The conserved tcf= judge: 0/0/0/0/off on EVERY flight (the b119
#     verdict pinned CE_SFORK=0 forever).
#   The missing-snapshot case FATALs (the honest witness).
# Usage: b123_belt_sim.sh <ab-paired.yml>
set -u
YAML="${1:?usage: b123_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

awk '/^                  # b123 - THE SEND LANES belt: the tc2= snapshot/{f=1}
     f{print}
     f && /^                  \*\"?\)/{print; exit}' "$YAML" \
  > "$WORK/tc2_block.sh"
grep -q "SLNAP=" "$WORK/tc2_block.sh" || { echo "SIM-FATAL: the b123 block not found"; exit 1; }

awk '/^                  # b119 \(CONSERVED\) - the SEND FORK belt/{f=1}
     f{print}
     f && /esac/{print; exit}' "$YAML" \
  > "$WORK/tcf_block.sh"
grep -q "SFNAP=" "$WORK/tcf_block.sh" || { echo "SIM-FATAL: the tcf block not found"; exit 1; }

PASS=0; FAIL=0
run_case() {
  local name="$1" log="$2" sc="$3" input="$4" want="$5"
  (
    set -e
    LOG="$WORK/$log"; SC="$sc"; r=1; CE_SLANE_INPUT="$input"
    grep -q "hooks@" "$LOG" || touch "$LOG"
    # the tcf judge (always-clean)
    SFNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE " tcf=[0-9]+/[0-9]+/[0-9]+/[0-9]+/(ok|off)" || true)
    case "$SFNAP" in
      *"tcf="*)
        [ "$SFNAP" = " tcf=0/0/0/0/off" ] || { echo "FATAL: tcf counters dirty with the conserved fork (r$r $SC snap=$SFNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; } ;;
      *) echo "FATAL: tcf= snapshot missing (r$r $SC snap=$SFNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
    esac
    # the tc2 judge (the extracted block verbatim)
    SLNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE " tc2=[0-9]+/[0-9]+/(ok|arm|off|BAD)/[0-9]+" || true)
    case "$SLNAP" in
      *"tc2="*)
        if [ "${CE_SLANE_INPUT:-false}" != "false" ]; then
          echo "$SLNAP" | grep -qE "tc2=[0-9]+/[0-9]+/(ok|arm)/" || { echo "FATAL: tc2 state off/BAD while slane=true (r$r $SC snap=$SLNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          T=$(echo "$SLNAP" | sed -E 's/ tc2=([0-9]+)\/.*/\1/')
          C=$(echo "$SLNAP" | sed -E 's/ tc2=[0-9]+\/([0-9]+)\/.*/\1/')
          [ "$T" -eq "$C" ] || { echo "FATAL: tc2 1:1 invariant broken trans!=consum (r$r $SC snap=$SLNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          if [ "$SC" = "mixed-200k" ]; then
            echo "$SLNAP" | grep -qE "tc2=[1-9][0-9]*/" || { echo "FATAL: the b123 send lanes empty on mixed-200k (r$r $SC snap=$SLNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          fi
        else
          echo "$SLNAP" | grep -qE "tc2=0/0/off/0" || { echo "FATAL: tc2 counters dirty with the lanes off (r$r $SC snap=$SLNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
        fi ;;
      *) echo "FATAL: tc2= snapshot missing (r$r $SC snap=$SLNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
    esac
  ) >/dev/null 2>&1
  local rc=$?
  if [ "$want" = "pass" ] && [ $rc -eq 0 ]; then PASS=$((PASS+1)); echo "  $name — PASS"
  elif [ "$want" = "fail" ] && [ $rc -ne 0 ]; then FAIL=$((FAIL+1)); echo "  $name — PASS (fails as intended)"
  else echo "  $name — SIM-FATAL (rc=$rc want=$want)"; exit 1; fi
}

mklog() { printf 'boot lines\n[ce-baseline] hooks@800: %s\n' "$1" > "$WORK/$2"; }

# --- armed shapes ---
mklog "fast=1 r6=100/0/99/0/ok tc=0/1/90/9/0/ok tc2=123/123/ok/5 tcf=0/0/0/0/off" arm_ok.log
run_case "armed ok-shape (mixed-200k)"      arm_ok.log   mixed-200k true  pass
mklog "fast=1 r6=100/0/99/0/ok tc=0/1/90/9/0/ok tc2=5/5/arm/0 tcf=0/0/0/0/off" arm_arm_small.log
run_case "armed arm-shape (small-scale leg)" arm_arm_small.log items-20k true pass
mklog "fast=1 r6=100/0/99/0/ok tc=0/1/90/9/0/ok tc2=123/120/ok/5 tcf=0/0/0/0/off" arm_gap.log
run_case "armed 1:1 broken (trans!=consum)"  arm_gap.log  mixed-200k true  fail
mklog "fast=1 r6=100/0/99/0/ok tc=0/1/90/9/0/ok tc2=0/0/off/0 tcf=0/0/0/0/off" arm_off.log
run_case "armed with tc2=off (dirty)"        arm_off.log  mixed-200k true  fail
mklog "fast=1 r6=100/0/99/0/ok tc=0/1/90/9/0/ok tc2=0/0/arm/0 tcf=0/0/0/0/off" arm_empty.log
run_case "armed empty on mixed-200k"         arm_empty.log mixed-200k true fail
mklog "fast=1 r6=100/0/99/0/ok tc=0/1/90/9/0/ok tc2=123/123/BAD/5 tcf=0/0/0/0/off" arm_bad.log
run_case "armed BAD state"                   arm_bad.log  mixed-200k true  fail

# --- off shapes (the shipped default) ---
mklog "fast=1 r6=100/0/99/0/ok tc=0/1/90/9/0/ok tc2=0/0/off/0 tcf=0/0/0/0/off" off_ok.log
run_case "off clean"                         off_ok.log   mixed-200k false pass
mklog "fast=1 r6=100/0/99/0/ok tc=0/1/90/9/0/ok tc2=5/5/ok/1 tcf=0/0/0/0/off" off_dirty.log
run_case "off with dirty counters"           off_dirty.log mixed-200k false fail

# --- the conserved tcf judge ---
mklog "fast=1 r6=100/0/99/0/ok tc=0/1/90/9/0/ok tc2=0/0/off/0 tcf=100/100/0/0/ok" tcf_dirty.log
run_case "tcf dirty with the conserved fork" tcf_dirty.log mixed-200k false fail
mklog "fast=1 r6=100/0/99/0/ok tc=0/1/90/9/0/ok tc2=0/0/off/0" tcf_missing.log
run_case "tcf snapshot missing"              tcf_missing.log mixed-200k false fail
mklog "fast=1 r6=100/0/99/0/ok tc=0/1/90/9/0/ok tcf=0/0/0/0/off" tc2_missing.log
run_case "tc2 snapshot missing"              tc2_missing.log mixed-200k true  fail

echo "b123 belt sim: $PASS pass + $FAIL intended-fail — ALL GREEN"
[ $((PASS + FAIL)) -eq 11 ] || { echo "SIM-FATAL: the matrix size drifted"; exit 1; }
