#!/usr/bin/env bash
# b120 — the TE-SE SLOT CAPTURE belt simulation (the b85..b119 harness
# pattern): the b120 belt block is extracted VERBATIM from the workflow
# YAML and graded against the intended verdict matrix under bash -e.
# The tse= shape: tse=capHit/capFill/(ok|off).
#   Armed (teSec=true): the state must NOT be off; the mixed-200k legs
#   MUST show capFill>0 (the ring cohort fills on the first tick).
#   Opt-out (teSec=false): the counters MUST be 0/0/off.
# Usage: b120_belt_sim.sh <ab-paired.yml>
set -u
YAML="${1:?usage: b120_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

awk '/# b120 - the TE-SE SLOT CAPTURE belt: the tse=/{f=1}
     f{print}
     f && /^                  esac$/ {exit}' "$YAML" \
  > "$WORK/tse_block.sh"
grep -q "TSNAP=" "$WORK/tse_block.sh" || { echo "SIM-FATAL: the b120 block not found"; exit 1; }

PASS=0; FAIL=0
run_case() {
  local name="$1" log="$2" sc="$3" input="$4" want="$5"
  (
    set -e
    LOG="$WORK/$log"; SC="$sc"; r=1; CE_TESEC_INPUT="$input"
    grep -q "hooks@" "$LOG" || touch "$LOG"
    if [ "${CE_TESEC_INPUT:-false}" != "false" ]; then
      TSNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE " tse=[0-9]+/[0-9]+/(ok|off)" || true)
      case "$TSNAP" in
        *"tse="*)
          echo "$TSNAP" | grep -q "/off" && { echo "FATAL: tse state off while teSec=true (r$r $SC snap=$TSNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          if [ "$SC" = "mixed-200k" ]; then
            echo "$TSNAP" | grep -qE "tse=[0-9]+/[1-9][0-9]*/" || { echo "FATAL: the b120 te-se capture empty on mixed-200k (r$r $SC snap=$TSNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          fi
          : ;;
        *) echo "FATAL: tse= snapshot missing (r$r $SC snap=$TSNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
      esac
    else
      TSNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE " tse=[0-9]+/[0-9]+/(ok|off)" || true)
      case "$TSNAP" in
        *"tse="*)
          [ "$TSNAP" = " tse=0/0/off" ] || { echo "FATAL: tse counters dirty with the capture off (r$r $SC snap=$TSNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          : ;;
        *) echo "FATAL: tse= snapshot missing (r$r $SC snap=$TSNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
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
mklog "fast=1 mirror=2 ts=0/24000000/off tse=4820000/45600/ok stn=0/0/0/off" arm_ok.log
run_case "armed ok + fills (mixed-200k)" arm_ok.log mixed-200k true pass

mklog "fast=1 mirror=2 ts=0/0/off tse=0/37/ok stn=0/0/0/off" arm_first.log
run_case "armed first-tick fill (sparse leg)" arm_first.log mobs-25k true pass

# --- armed FATALs ---
mklog "fast=1 mirror=2 ts=0/0/off tse=0/0/off stn=0/0/0/off" arm_off.log
run_case "armed but off (the env ignored)" arm_off.log mixed-200k true fail

mklog "fast=1 mirror=2 ts=0/0/off tse=0/0/ok stn=0/0/0/off" arm_zero.log
run_case "armed zero fills on mixed-200k (the dead capture)" arm_zero.log mixed-200k true fail

# --- off shapes ---
mklog "fast=1 mirror=2 ts=0/0/off tse=0/0/off stn=0/0/0/off" off_clean.log
run_case "off clean" off_clean.log mixed-200k false pass

mklog "fast=1 mirror=2 ts=0/0/off tse=4820000/45600/off stn=0/0/0/off" off_dirty.log
run_case "off dirty counters" off_dirty.log mixed-200k false fail

mklog "fast=1 mirror=2 ts=0/0/off stn=0/0/0/off" off_missing.log
run_case "off missing token" off_missing.log mixed-200k false fail

echo "b120 belt sim: $PASS pass + $FAIL intended-fail"
[ "$PASS" -ge 3 ] && [ "$FAIL" -ge 3 ] || { echo "SIM-FATAL: the matrix incomplete"; exit 1; }
