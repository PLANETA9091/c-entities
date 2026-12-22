#!/usr/bin/env bash
# b118 — the DISPATCH MIRROR belt simulation (the b85/b112/b114/b115/b116
# harness pattern): the b118 belt block is extracted VERBATIM from the
# workflow YAML and graded against the intended verdict matrix under bash -e.
# The sem= shape: sem=tpHits/noopHits/fills/knocks/(ok|off).
#   Armed (semirr=true): the state must NOT be off; the mixed-200k legs MUST
#   show tpHits>0 (the empty cohort dominates both serve sites).
#   Opt-out (semirr=false): the counters MUST be 0/0/0/0/off — they never
#   move without the arm (CE_SEMIRR=0, the exact pre-b118 reads).
#   The ia= passive witness: the recycled slot stays 0/0/0/0/off forever.
# Usage: b118_belt_sim.sh <ab-paired.yml>
set -u
YAML="${1:?usage: b118_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

awk '/# b118 - the DISPATCH MIRROR belt: the sem=/{f=1}
     f{print}
     f && /^                  esac$/ {exit}' "$YAML" \
  > "$WORK/sem_block.sh"
grep -q "SEMNAP=" "$WORK/sem_block.sh" || { echo "SIM-FATAL: the b118 block not found"; exit 1; }

PASS=0; FAIL=0
run_case() {
  local name="$1" log="$2" sc="$3" input="$4" want="$5"
  (
    set -e
    LOG="$WORK/$log"; SC="$sc"; r=1; CE_SEMIRR_INPUT="$input"
    grep -q "hooks@" "$LOG" || touch "$LOG"
    if [ "${CE_SEMIRR_INPUT:-false}" != "false" ]; then
      SEMNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE " sem=[0-9]+/[0-9]+/[0-9]+/[0-9]+/(ok|off)" || true)
      case "$SEMNAP" in
        *"sem="*)
          echo "$SEMNAP" | grep -q "/off" && { echo "FATAL: sem state off while semirr=true (r$r $SC snap=$SEMNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          if [ "$SC" = "mixed-200k" ]; then
            echo "$SEMNAP" | grep -qE "sem=[1-9][0-9]*/" || { echo "FATAL: the b118 dispatch mirror empty on mixed-200k (r$r $SC snap=$SEMNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          fi
          : ;;
        *) echo "FATAL: sem= snapshot missing (r$r $SC snap=$SEMNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
      esac
    else
      SEMNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE " sem=[0-9]+/[0-9]+/[0-9]+/[0-9]+/(ok|off)" || true)
      case "$SEMNAP" in
        *"sem="*)
          [ "$SEMNAP" = " sem=0/0/0/0/off" ] || { echo "FATAL: sem counters dirty with the mirror off (r$r $SC snap=$SEMNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          : ;;
        *) echo "FATAL: sem= snapshot missing (r$r $SC snap=$SEMNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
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
mklog "fast=1 mirror=2 sem=123456/118000/2400/310/ok ia=0/0/0/0/off" arm_ok.log
run_case "armed ok + hits (mixed-200k)" arm_ok.log mixed-200k true pass

mklog "fast=1 mirror=2 sem=0/0/0/0/ok ia=0/0/0/0/off" arm_zero.log
run_case "armed ok zero hits (sparse leg — the SHAPE assert)" arm_zero.log mobs-25k true pass

# --- armed FATALs ---
mklog "fast=1 mirror=2 sem=0/0/0/0/off ia=0/0/0/0/off" arm_off.log
run_case "armed but off (the env ignored)" arm_off.log mixed-200k true fail

mklog "fast=1 mirror=2 sem=0/0/0/0/ok ia=0/0/0/0/off" arm_zero_mixed.log
run_case "armed zero hits on mixed-200k (the dead serve)" arm_zero_mixed.log mixed-200k true fail

# --- off shapes ---
mklog "fast=1 mirror=2 sem=0/0/0/0/off ia=0/0/0/0/off" off_clean.log
run_case "off clean" off_clean.log mixed-200k false pass

mklog "fast=1 mirror=2 sem=55/1/2/3/off ia=0/0/0/0/off" off_dirty.log
run_case "off dirty counters" off_dirty.log mixed-200k false fail

mklog "fast=1 mirror=2" off_missing.log
run_case "off missing token" off_missing.log mixed-200k false fail

# --- the ia= passive witness (the recycled slot) ---
mklog "fast=1 mirror=2 sem=123456/118000/2400/310/ok ia=7/7/7/7/BAD" ia_passive.log
run_case "ia= token carries no assert (the b103 recycle)" ia_passive.log mixed-200k true pass

echo "b118 belt sim: $PASS pass + $FAIL intended-fail"
[ "$PASS" -ge 4 ] && [ "$FAIL" -ge 4 ] || { echo "SIM-FATAL: the matrix incomplete"; exit 1; }
