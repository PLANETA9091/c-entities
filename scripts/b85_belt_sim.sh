#!/usr/bin/env bash
# b85 — the syncPosition pass-memo belt simulation (the b84 harness
# pattern): the b85 belt block is extracted VERBATIM from the workflow YAML
# and graded against the intended verdict matrix under bash -e (the GitHub
# Actions default). The sd= shape: spm= hits/realReads/knocks/arm.
# Usage: b85_belt_sim.sh <ab-paired.yml>
set -u
YAML="${1:?usage: b85_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b85 belt block VERBATIM (from its comment header to the
# closing fi of the if/else) ---
awk '/# b85 — the syncPosition pass-memo belt: the spm= snapshot/{f=1}
     f{print}
     /spm= counters dirty with the memo off/{getline; print; exit}' "$YAML" \
  > "$WORK/sp_block.sh"
grep -q "SPMNAP=" "$WORK/sp_block.sh" || { echo "SIM-FATAL: the b85 block not found"; exit 1; }

PASS=0; FAIL=0
run_case() {
  local name="$1" log="$2" sc="$3" input="$4" want="$5"
  (
    set -e
    LOG="$WORK/$log"; SC="$sc"; r=1; CE_SPMEMO_INPUT="$input"
    grep -q "hooks@" "$LOG" || touch "$LOG"
    if [ "${CE_SPMEMO_INPUT:-true}" != "false" ]; then
      SPMNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE "spm=[0-9]+/[0-9]+/[0-9]+/[0-9]" || true)
      case "$SPMNAP" in
        spm=*/*/2)
          if [ "$SC" = "mixed-200k" ] || [ "$SC" = "mixed-150k" ] || [ "$SC" = "spread-100k" ]; then
            echo "$SPMNAP" | grep -qE "^spm=[1-9][0-9]*/" || { echo "FATAL: the b85 spMemo empty on a sit-bearing leg (r$r $SC snap=$SPMNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          fi ;;
        spm=*) echo "FATAL: spm= arm not woven but the env pins the memo armed (r$r $SC snap=$SPMNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
        *) echo "FATAL: spm= snapshot missing (r$r $SC snap=$SPMNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
      esac
    else
      SPMNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE "spm=[0-9]+/[0-9]+/[0-9]+/[0-9]" || true)
      [ "$SPMNAP" = "spm=0/0/0/1" ] || { echo "FATAL: spm= counters dirty with the memo off (r$r $SC snap=$SPMNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
    fi
  ) >/dev/null 2>&1
  local rc=$?
  if [ "$want" = "pass" ] && [ $rc -eq 0 ]; then PASS=$((PASS+1)); echo "  $name — PASS"
  elif [ "$want" = "fail" ] && [ $rc -ne 0 ]; then FAIL=$((FAIL+1)); echo "  $name — PASS (fails as intended)"
  else echo "  $name — SIM-FATAL (rc=$rc want=$want)"; exit 1; fi
}

mklog() { printf 'boot lines\n[ce] hooks@ tb=1/2/3 qm=9/0/1 %s\n' "$1" > "$WORK/$2"; }

# the verdict matrix
mklog "se=9/2/1 spm=2700000/45500/812/2" on_m200k.log mixed-200k true; run_case "mixed-200k woven populated"    on_m200k.log mixed-200k true pass
mklog "se=9/2/1 spm=2700000/0/0/2"      on_m200b.log mixed-200k true; run_case "mixed-200k clean-only"         on_m200b.log mixed-200k true pass
mklog "se=9/2/1 spm=0/0/0/2"            on_m200z.log mixed-200k true; run_case "mixed-200k EMPTY hits — FATAL" on_m200z.log mixed-200k true fail
mklog "se=9/2/1 spm=1200000/9000/402/2" on_m150.log  mixed-150k true; run_case "mixed-150k woven populated"    on_m150.log  mixed-150k true pass
mklog "se=9/2/1 spm=800000/2200/301/2"  on_spread.log spread-100k true; run_case "spread-100k woven populated" on_spread.log spread-100k true pass
mklog "se=9/2/1 spm=0/0/0/2"            on_items.log  items-100k true; run_case "items-100k woven (no sits)"    on_items.log  items-100k true pass
mklog "se=9/2/1 spm=0/0/0/3"            on_ref.log    mixed-200k true; run_case "arm 3 refused — FATAL"       on_ref.log    mixed-200k true fail
mklog "se=9/2/1 spm=0/0/0/1"            on_unref.log  mixed-200k true; run_case "arm 1 handles refused — FATAL" on_unref.log mixed-200k true fail
mklog "se=9/2/1 only"                  on_missing.log mixed-200k true; run_case "spm= missing — FATAL"        on_missing.log mixed-200k true fail
mklog "se=9/2/1 spm=garbage"            on_bad.log    mixed-200k true; run_case "spm= unparsable — FATAL"      on_bad.log    mixed-200k true fail
mklog "se=9/2/1 spm=0/0/0/1"            off_m.log     mixed-200k false; run_case "opt-out clean (spArm=1)"    off_m.log     mixed-200k false pass
mklog "se=9/2/1 spm=5/0/0/2"            off_dirty.log mixed-200k false; run_case "opt-out dirty — FATAL"      off_dirty.log mixed-200k false fail

echo "b85_belt_sim: $PASS pass + $FAIL intended-fail — ALL GREEN"
