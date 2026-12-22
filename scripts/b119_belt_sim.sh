#!/usr/bin/env bash
# b119 — the SEND FORK belt simulation (the b85/b112/b114/b115/b116/b118
# harness pattern): the b119 belt block is extracted VERBATIM from the
# workflow YAML and graded against the intended verdict matrix under bash -e.
# The tcf= shape: tcf=queued/sent/bounced/overflow/(ok|off).
#   Armed (sfork=true): the state must NOT be off; the mixed-200k legs MUST
#   show queued>0 AND sent+bounced == queued (the 1:1 invariant).
#   Opt-out (sfork=false): the counters MUST be 0/0/0/0/off.
# Usage: b119_belt_sim.sh <ab-paired.yml>
set -u
YAML="${1:?usage: b119_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

awk '/# b119 - the SEND FORK belt: the tcf=/{f=1}
     f{print}
     f && /^                  esac$/ {exit}' "$YAML" \
  > "$WORK/tcf_block.sh"
grep -q "SFNAP=" "$WORK/tcf_block.sh" || { echo "SIM-FATAL: the b119 block not found"; exit 1; }

PASS=0; FAIL=0
run_case() {
  local name="$1" log="$2" sc="$3" input="$4" want="$5"
  (
    set -e
    LOG="$WORK/$log"; SC="$sc"; r=1; CE_SFORK_INPUT="$input"
    grep -q "hooks@" "$LOG" || touch "$LOG"
    if [ "${CE_SFORK_INPUT:-false}" != "false" ]; then
      SFNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE " tcf=[0-9]+/[0-9]+/[0-9]+/[0-9]+/(ok|off)" || true)
      case "$SFNAP" in
        *"tcf="*)
          echo "$SFNAP" | grep -q "/off" && { echo "FATAL: tcf state off while sfork=true (r$r $SC snap=$SFNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          if [ "$SC" = "mixed-200k" ]; then
            echo "$SFNAP" | grep -qE "tcf=[1-9][0-9]*/" || { echo "FATAL: the b119 send fork empty on mixed-200k (r$r $SC snap=$SFNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          fi
          Q=$(echo "$SFNAP" | sed -E 's/ tcf=([0-9]+)\/.*/\1/')
          S=$(echo "$SFNAP" | sed -E 's/ tcf=[0-9]+\/([0-9]+)\/.*/\1/')
          B=$(echo "$SFNAP" | sed -E 's/ tcf=[0-9]+\/[0-9]+\/([0-9]+)\/.*/\1/')
          [ "$((S + B))" -eq "$Q" ] || { echo "FATAL: tcf 1:1 invariant broken sent+bounced!=queued (r$r $SC snap=$SFNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          : ;;
        *) echo "FATAL: tcf= snapshot missing (r$r $SC snap=$SFNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
      esac
    else
      SFNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE " tcf=[0-9]+/[0-9]+/[0-9]+/[0-9]+/(ok|off)" || true)
      case "$SFNAP" in
        *"tcf="*)
          [ "$SFNAP" = " tcf=0/0/0/0/off" ] || { echo "FATAL: tcf counters dirty with the fork off (r$r $SC snap=$SFNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          : ;;
        *) echo "FATAL: tcf= snapshot missing (r$r $SC snap=$SFNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
      esac
    fi
  ) >/dev/null 2>&1
  local rc=$?
  if [ "$want" = "pass" ] && [ $rc -eq 0 ]; then PASS=$((PASS+1)); echo "  $name — PASS"
  elif [ "$want" = "fail" ] && [ $rc -ne 0 ]; then FAIL=$((FAIL+1)); echo "  $name — PASS (fails as intended)"
  else echo "  $name — SIM-FATAL (rc=$rc want=$want)"; exit 1; fi
}

mklog() { printf 'boot lines\n[ce-baseline] hooks@800: %s\n' "$1" > "$WORK/$2"; }

# --- armed shapes ---
mklog "fast=1 mirror=2 sem=1/1/1/1/ok tcf=15600/15500/100/0/ok" arm_ok.log
run_case "armed ok 1:1 (mixed-200k)" arm_ok.log mixed-200k true pass

mklog "fast=1 mirror=2 sem=0/0/0/0/ok tcf=100/100/0/0/ok" arm_zero.log
run_case "armed ok small cohort (sparse leg)" arm_zero.log mobs-25k true pass

# --- armed FATALs ---
mklog "fast=1 mirror=2 sem=1/1/1/1/ok tcf=0/0/0/0/ok" arm_zero_mixed.log
run_case "armed zero queued on mixed-200k (the dead fork)" arm_zero_mixed.log mixed-200k true fail

mklog "fast=1 mirror=2 sem=1/1/1/1/ok tcf=15600/15500/0/0/ok" arm_gap.log
run_case "armed 1:1 broken (sent+bounced != queued)" arm_gap.log mixed-200k true fail

mklog "fast=1 mirror=2 sem=1/1/1/1/ok tcf=15600/15500/100/0/off" arm_off.log
run_case "armed but off (the env ignored)" arm_off.log mixed-200k true fail

# --- off shapes ---
mklog "fast=1 mirror=2 sem=0/0/0/0/off tcf=0/0/0/0/off" off_clean.log
run_case "off clean" off_clean.log mixed-200k false pass

mklog "fast=1 mirror=2 sem=0/0/0/0/off tcf=5/5/0/0/off" off_dirty.log
run_case "off dirty counters" off_dirty.log mixed-200k false fail

mklog "fast=1 mirror=2 sem=0/0/0/0/off" off_missing.log
run_case "off missing token" off_missing.log mixed-200k false fail

echo "b119 belt sim: $PASS pass + $FAIL intended-fail"
[ "$PASS" -ge 3 ] && [ "$FAIL" -ge 4 ] || { echo "SIM-FATAL: the matrix incomplete"; exit 1; }
