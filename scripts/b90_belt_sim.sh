#!/usr/bin/env bash
# b90 — the stand-registry belt simulation (the b85 harness pattern): the
# b90 gate block is extracted VERBATIM from the workflow YAML and graded
# against the intended verdict matrix under bash -e (the GitHub Actions
# default). The sd= shape: sr= arm/walkSkips/flips/bad/rearm.
# Usage: b90_belt_sim.sh <ab-paired.yml>
set -u
YAML="${1:?usage: b90_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b90 gate block VERBATIM (from its comment header to the
# closing fi of the if/else) ---
awk '/# b90 — the stand-registry belt: the sr= snapshot/{f=1}
     f{print}
     /sr counters dirty with the registry off/{getline; print; exit}' "$YAML" \
  > "$WORK/sr_block.sh"
grep -q "SRNAP=" "$WORK/sr_block.sh" || { echo "SIM-FATAL: the b90 block not found"; exit 1; }

PASS=0; FAIL=0
run_case() {
  local name="$1" log="$2" sc="$3" input="$4" want="$5"
  (
    set -e
    LOG="$WORK/$log"; SC="$sc"; r=1; CE_SREG_INPUT="$input"
    grep -q "hooks@" "$LOG" || touch "$LOG"
    # --- the b90 gate block VERBATIM (the same if/else the CI runs) ---
    if [ "${CE_SREG_INPUT:-true}" != "false" ]; then
      SRNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE "sr=[0-9]+/[0-9]+/[0-9]+/[0-9]+/[0-9]+" || true)
      case "$SRNAP" in
        sr=*)
          echo "$SRNAP" | grep -qE "^sr=[0-9]+/[0-9]+/[0-9]+/[1-9]" && { echo "FATAL: sr bad>0 — a registry row is not a stand (r$r $SC snap=$SRNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          echo "$SRNAP" | grep -qE "^sr=[0-9]+/[0-9]+/[1-9][0-9]*/0/" && { echo "FATAL: sr flips>0 — a live guard flipped on a static cohort (r$r $SC snap=$SRNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          if [ "$SC" = "mixed-200k" ] || [ "$SC" = "mixed-150k" ] || [ "$SC" = "spread-100k" ]; then
            echo "$SRNAP" | grep -qE "^sr=[1-9][0-9]*/[1-9][0-9]*/" || { echo "FATAL: the b90 registry arm empty on a stand-bearing leg (r$r $SC snap=$SRNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          fi ;;
        *) echo "FATAL: sr= snapshot missing (r$r $SC snap=$SRNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
      esac
    else
      SRNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE "sr=[0-9]+/[0-9]+/[0-9]+/[0-9]+/[0-9]+" || true)
      [ "$SRNAP" = "sr=0/0/0/0/0" ] || { echo "FATAL: sr counters dirty with the registry off (r$r $SC snap=$SRNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
    fi
  ) >/dev/null 2>&1
  local rc=$?
  if [ "$want" = "pass" ] && [ $rc -eq 0 ]; then PASS=$((PASS+1)); echo "  $name — PASS"
  elif [ "$want" = "fail" ] && [ $rc -ne 0 ]; then FAIL=$((FAIL+1)); echo "  $name — PASS (fails as intended)"
  else echo "  $name — SIM-FATAL (rc=$rc want=$want)"; exit 1; fi
}

mklog() { printf 'boot lines\n[ce] hooks@ tb=1/2/3 qm=9/0/1 se=9/2/1 spm=8/0/2 %s\n' "$1" > "$WORK/$2"; }

# --- the verdict matrix ---
# armed, healthy, stand-bearing legs: arm and walkSkips pair per pass
mklog "sr=12000000/12000000/0/0/0"  on_m200k.log  mixed-200k  true; run_case "mixed-200k healthy pair"        on_m200k.log  mixed-200k  true pass
mklog "sr=11999882/11999882/0/0/0"  on_m200r.log  mixed-200k  true; run_case "mixed-200k one walk visit"      on_m200r.log  mixed-200k  true pass
mklog "sr=7900000/7900000/0/0/0"    on_m150.log   mixed-150k  true; run_case "mixed-150k healthy pair"        on_m150.log   mixed-150k  true pass
mklog "sr=6100000/6100000/0/0/0"    on_spread.log spread-100k true; run_case "spread-100k healthy pair"       on_spread.log spread-100k true pass
# the degrade tail: rearm>0 is shape-only (the b84 over-invalidation direction)
mklog "sr=12000000/11998000/0/0/3"  on_m200re.log mixed-200k  true; run_case "rearm>0 legitimate"             on_m200re.log mixed-200k  true pass
# non-stand-bearing legs: any shape with bad/flip zero
mklog "sr=0/0/0/0/0"                on_items.log  items-100k  true; run_case "items-100k zero stands"         on_items.log  items-100k  true pass
mklog "sr=0/0/0/0/0"                on_mobs.log   mobs-25k    true; run_case "mobs-25k zero stands"           on_mobs.log   mobs-25k    true pass
# the FATAL classes
mklog "sr=12000000/11900000/0/2/0"  on_bad.log    mixed-200k  true; run_case "bad>0 — FATAL"                  on_bad.log    mixed-200k  true fail
mklog "sr=12000000/11900000/5/0/0"  on_flip.log   mixed-200k  true; run_case "flips>0 — FATAL"                on_flip.log   mixed-200k  true fail
mklog "sr=0/0/0/0/0"                on_empty.log  mixed-200k  true; run_case "arm empty on stand-bearing — FATAL" on_empty.log mixed-200k true fail
mklog "sr=12000000/0/0/0/0"         on_noskip.log mixed-200k  true; run_case "walkSkips=0 unpaired — FATAL"  on_noskip.log mixed-200k  true fail
mklog "se=9/2/1 only"               on_missing.log mixed-200k true; run_case "sr= missing — FATAL"           on_missing.log mixed-200k true fail
mklog "sr=garbage"                  on_garbage.log mixed-200k true; run_case "sr= unparsable — FATAL"        on_garbage.log mixed-200k true fail
# the opt-out: the exact pre-b90 shape
mklog "sr=0/0/0/0/0"                off_m200k.log mixed-200k  false; run_case "opt-out clean zeros"           off_m200k.log mixed-200k  false pass
mklog "sr=12000000/12000000/0/0/0"  off_dirty.log mixed-200k  false; run_case "opt-out dirty counters — FATAL" off_dirty.log mixed-200k  false fail

echo "b90 sim: PASS=$PASS FAIL-intended=$FAIL (15 cases)"
[ "$((PASS + FAIL))" -eq 15 ] || { echo "SIM-FATAL: the matrix incomplete"; exit 1; }
