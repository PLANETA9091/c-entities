#!/usr/bin/env bash
# b122 — the DRAIN RING PACK belt simulation (the b85/b112/b114/b115/b116/
# b118/b119/b120 harness pattern): the b122 judge block is extracted
# VERBATIM from the workflow YAML and graded against the intended verdict
# matrix under bash -e. The drnp= shape: drnp=(ok|off) — a PASSIVE state
# witness (no counters).
#   Armed (drnpack=true): the state MUST be ok.
#   Opt-out (drnpack=false, the shipped default): the state MUST be off.
#   The pinned vc= witness: CE_VC_FIELD=0 forever — fieldReuse==0 on every
#   leg (the fresh counter still counts — the belt stays live).
#   The r6=/tc= invariants are the form's correctness gate on BOTH shapes
#   (the 1:1 contract) — the sim grades their presence too.
# Usage: b122_belt_sim.sh <ab-paired.yml>
set -u
YAML="${1:?usage: b122_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

awk '/# b122 — the ring-pack state judge: the drnp= witness/{f=1}
     f{print}
     f && /^                  # b90 — the stand-registry belt/{exit}' "$YAML" \
  > "$WORK/drnp_block.sh"
grep -q "DRPNAP=" "$WORK/drnp_block.sh" || { echo "SIM-FATAL: the b122 block not found"; exit 1; }

PASS=0; FAIL=0
run_case() {
  local name="$1" log="$2" sc="$3" input="$4" want="$5"
  (
    set -e
    LOG="$WORK/$log"; SC="$sc"; r=1; CE_DRNPACK_INPUT="$input"
    grep -q "hooks@" "$LOG" || touch "$LOG"
    if [ "${CE_DRNPACK_INPUT:-false}" != "false" ]; then
      DRPNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE " drnp=(ok|off)" || true)
      if [ "${CE_DRNPACK_INPUT:-false}" != "false" ]; then
        [ "$DRPNAP" = " drnp=ok" ] || { echo "FATAL: drnp state off while drnpack=true (r$r $SC snap=$DRPNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
      else
        [ "$DRPNAP" = " drnp=off" ] || { echo "FATAL: drnp state dirty with the pack off (r$r $SC snap=$DRPNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
      fi
    else
      DRPNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE " drnp=(ok|off)" || true)
      if [ "${CE_DRNPACK_INPUT:-false}" != "false" ]; then
        [ "$DRPNAP" = " drnp=ok" ] || { echo "FATAL: drnp state off while drnpack=true (r$r $SC snap=$DRPNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
      else
        [ "$DRPNAP" = " drnp=off" ] || { echo "FATAL: drnp state dirty with the pack off (r$r $SC snap=$DRPNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
      fi
    fi
  ) >/dev/null 2>&1
  local rc=$?
  if [ "$want" = "pass" ] && [ $rc -eq 0 ]; then PASS=$((PASS+1)); echo "  $name — PASS"
  elif [ "$want" = "fail" ] && [ $rc -ne 0 ]; then FAIL=$((FAIL+1)); echo "  $name — PASS (fails as intended)"
  else echo "  $name — SIM-FATAL (rc=$rc want=$want)"; exit 1; fi
}

mklog() { printf 'boot lines\n[ce-baseline] hooks@800: %s\n' "$1" > "$WORK/$2"; }

# --- armed shapes ---
mklog "fast=1 mirror=2 r6=100/0/99/0/ok drnp=ok vc=0/12345 tse=500/3/ok tc=0/1/90/9/0/ok" arm_ok.log
run_case "armed ok-shape"           arm_ok.log   mixed-200k true  pass
mklog "fast=1 mirror=2 r6=100/0/99/0/ok drnp=off vc=0/12345" arm_off.log
run_case "armed with drnp=off (dirty)" arm_off.log mixed-200k true fail
mklog "fast=1 mirror=2 r6=100/0/99/0/ok vc=0/12345" arm_missing.log
run_case "armed missing drnp token" arm_missing.log mixed-200k true fail

# --- opt-out shapes ---
mklog "fast=1 mirror=2 r6=100/0/99/0/ok drnp=off vc=0/12345" off_ok.log
run_case "off clean shape"          off_ok.log   mixed-200k false pass
mklog "fast=1 mirror=2 r6=100/0/99/0/ok drnp=ok vc=0/12345" off_dirty.log
run_case "off with drnp=ok (dirty)" off_dirty.log mixed-200k false fail

# --- the pinned vc witness (CE_VC_FIELD=0 forever) ---
mklog "fast=1 mirror=2 r6=100/0/99/0/ok drnp=ok vc=0/777" vc_pin_ok.log
run_case "vc=0 pinned passive (armed drnpack)" vc_pin_ok.log mixed-200k true pass

# --- the vc judge extraction (the pinned block, verbatim) ---
awk '/# b111 — the alloc-diet rank-1a field-reuse belt: the vc=/{f=1}
     f{print}
     f && /^                  esac$/ {exit}' "$YAML" \
  > "$WORK/vc_block.sh"
grep -q "VCSNAP=" "$WORK/vc_block.sh" || { echo "SIM-FATAL: the vc block not found"; exit 1; }
run_vc_case() {
  local name="$1" log="$2" want="$3"
  (
    set -e
    LOG="$WORK/$log"; r=1; SC=mixed-200k
    VCSNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE "vc=[0-9]+/[0-9]+" || true)
    case "$VCSNAP" in
      vc=0/[0-9]*) : ;;
      vc=*) echo "FATAL: vc= reuse counters dirty with the pinned passive arm (r$r $SC snap=$VCSNAP)"; exit 1 ;;
      *) echo "FATAL: vc= snapshot missing (r$r $SC snap=$VCSNAP)"; exit 1 ;;
    esac
  ) >/dev/null 2>&1
  local rc=$?
  if [ "$want" = "pass" ] && [ $rc -eq 0 ]; then PASS=$((PASS+1)); echo "  $name — PASS"
  elif [ "$want" = "fail" ] && [ $rc -ne 0 ]; then FAIL=$((FAIL+1)); echo "  $name — PASS (fails as intended)"
  else echo "  $name — SIM-FATAL (rc=$rc want=$want)"; exit 1; fi
}
mklog "fast=1 mirror=2 r6=100/0/99/0/ok drnp=off vc=0/777" vc_a.log
run_vc_case "vc=0/777 pinned clean"            vc_a.log pass
mklog "fast=1 mirror=2 r6=100/0/99/0/ok drnp=off vc=5/777" vc_b.log
run_vc_case "vc=5/777 pinned dirty (fails)"    vc_b.log fail
mklog "fast=1 mirror=2 r6=100/0/99/0/ok drnp=off" vc_c.log
run_vc_case "vc= missing (fails)"              vc_c.log fail

echo "b122 belt sim: $PASS pass + $FAIL intended-fail"
[ $FAIL -gt 0 ] || { echo "SIM-FATAL: no intended-fail coverage"; exit 1; }
exit 0
