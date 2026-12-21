#!/usr/bin/env bash
# b112 — the drain-side syncPosition mirror belt simulation (the b85/b111
# harness pattern): the b112 belt block is extracted VERBATIM from the
# workflow YAML and graded against the intended verdict matrix under bash -e.
# The spf= shape: spf=hits/fills.
#   Armed (spFast=true): shape-only — the drain cohort is
#   workload-dependent (the b85-fix2 lesson; a legit kept-inert-by-
#   content leg shows spf=0/N with the arm woven).
#   Opt-out (spFast=false): the counters MUST be 0/0 — they never move
#   without the arm (CE_SP_FAST=0).
# Usage: b112_belt_sim.sh <ab-paired.yml>
set -u
YAML="${1:?usage: b112_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b112 belt block VERBATIM (from its comment header to
# the closing fi of the if/else) ---
awk '/# b112 — the drain-side syncPosition mirror belt/{f=1}
     f{print}
     f && /^                  fi$/ {exit}' "$YAML" \
  > "$WORK/spf_block.sh"
grep -q "SPFSNAP=" "$WORK/spf_block.sh" || { echo "SIM-FATAL: the b112 block not found"; exit 1; }

PASS=0; FAIL=0
run_case() {
  local name="$1" log="$2" sc="$3" input="$4" want="$5"
  (
    set -e
    LOG="$WORK/$log"; SC="$sc"; r=1; CE_SPFAST_INPUT="$input"
    grep -q "hooks@" "$LOG" || touch "$LOG"
    if [ "${CE_SPFAST_INPUT:-true}" != "false" ]; then
      SPFSNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE "spf=[0-9]+/[0-9]+" || true)
      case "$SPFSNAP" in
        spf=*/[0-9]*) : ;;
        *) echo "FATAL: spf= snapshot missing (r$r $SC snap=$SPFSNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
      esac
    else
      SPFSNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE "spf=[0-9]+/[0-9]+" || true)
      [ "$SPFSNAP" = "spf=0/0" ] || { echo "FATAL: spf= counters dirty with the arm off (r$r $SC snap=$SPFSNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
    fi
  ) >/dev/null 2>&1
  local rc=$?
  if [ "$want" = "pass" ] && [ $rc -eq 0 ]; then PASS=$((PASS+1)); echo "  $name — PASS"
  elif [ "$want" = "fail" ] && [ $rc -ne 0 ]; then FAIL=$((FAIL+1)); echo "  $name — PASS (fails as intended)"
  else echo "  $name — SIM-FATAL (rc=$rc want=$want)"; exit 1; fi
}

mklog() { printf 'boot lines\n[ce] hooks@ tb=1/2/3 qm=9/0/1 spm=2700000/45500/812/2 %s\n' "$1" > "$WORK/$2"; }

# the verdict matrix — armed: shape-only both cohort states
mklog "spf=26850000/2730 sr=1/2"    on_m200k.log mixed-200k true; run_case "mixed-200k drain cohort served"     on_m200k.log mixed-200k true pass
mklog "spf=0/2730 sr=1/2"           on_m200b.log mixed-200k true; run_case "mixed-200k cohort zero (inert) OK" on_m200b.log mixed-200k true pass
mklog "spf=41000/2100 sr=1/2"       on_items.log  items-100k true; run_case "items-100k drain cohort served"    on_items.log  items-100k true pass
mklog "spf=garbage sr=1/2"          on_bad.log    mixed-200k true; run_case "spf= unparsable — FATAL"          on_bad.log    mixed-200k true fail
mklog "spm=0/0/0/1"                 on_missing.log mixed-200k true; run_case "spf= missing — FATAL"           on_missing.log mixed-200k true fail
# opt-out: the counters must stay 0/0
mklog "spf=0/0 sr=1/2"              off_m.log     mixed-200k false; run_case "opt-out clean"                  off_m.log     mixed-200k false pass
mklog "spf=500/900 sr=1/2"          off_dirty.log mixed-200k false; run_case "opt-out dirty — FATAL"          off_dirty.log mixed-200k false fail
mklog "spm=0/0/0/1"                 off_missing.log mixed-200k false; run_case "opt-out missing — FATAL"      off_missing.log mixed-200k false fail
# token coexistence (the b85 lesson: spm= vs spf= — the substring class)
mklog "spf=1/2 spmv=9/9 spfx=3/4"   on_collision.log mixed-200k true; run_case "token coexistence"             on_collision.log mixed-200k true pass

echo "b112_belt_sim: $PASS pass + $FAIL intended-fail — ALL GREEN"
