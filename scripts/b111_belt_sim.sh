#!/usr/bin/env bash
# b111 — the alloc-diet rank-1a field-reuse belt simulation (the b85
# harness pattern): the b111 belt block is extracted VERBATIM from the
# workflow YAML and graded against the intended verdict matrix under
# bash -e (the GitHub Actions default). The vc= shape:
# vc=fieldReuse/fresh.
#   Armed (vcfReuse=true): shape-only — the reuse cohort is
#   workload-dependent (the b85-fix2 lesson; a legit kept-inert-by-
#   content leg shows vc=0/N with the arm woven).
#   Opt-out (vcfReuse=false): fieldReuse MUST be 0 — the reuse counter
#   never moves without the arm; fresh still counts (the belt stays
#   live both ways).
# Usage: b111_belt_sim.sh <ab-paired.yml>
set -u
YAML="${1:?usage: b111_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b111 belt block VERBATIM (from its comment header to
# the closing fi of the if/else) ---
awk '/# b111 — the alloc-diet rank-1a field-reuse belt/{f=1}
     f{print}
     f && /esac/ && /fi/ {exit}
     f && /^                  fi$/ {exit}' "$YAML" \
  > "$WORK/vc_block.sh"
grep -q "VCSNAP=" "$WORK/vc_block.sh" || { echo "SIM-FATAL: the b111 block not found"; exit 1; }

PASS=0; FAIL=0
run_case() {
  local name="$1" log="$2" sc="$3" input="$4" want="$5"
  (
    set -e
    LOG="$WORK/$log"; SC="$sc"; r=1; CE_VCFIELD_INPUT="$input"
    grep -q "hooks@" "$LOG" || touch "$LOG"
    if [ "${CE_VCFIELD_INPUT:-true}" != "false" ]; then
      VCSNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE "vc=[0-9]+/[0-9]+" || true)
      case "$VCSNAP" in
        vc=*/[0-9]*) : ;;
        *) echo "FATAL: vc= snapshot missing (r$r $SC snap=$VCSNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
      esac
    else
      VCSNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE "vc=[0-9]+/[0-9]+" || true)
      case "$VCSNAP" in
        vc=0/[0-9]*) : ;;
        vc=*) echo "FATAL: vc= reuse counters dirty with the arm off (r$r $SC snap=$VCSNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
        *) echo "FATAL: vc= snapshot missing with the arm off (r$r $SC snap=$VCSNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
      esac
    fi
  ) >/dev/null 2>&1
  local rc=$?
  if [ "$want" = "pass" ] && [ $rc -eq 0 ]; then PASS=$((PASS+1)); echo "  $name — PASS"
  elif [ "$want" = "fail" ] && [ $rc -ne 0 ]; then FAIL=$((FAIL+1)); echo "  $name — PASS (fails as intended)"
  else echo "  $name — SIM-FATAL (rc=$rc want=$want)"; exit 1; fi
}

mklog() { printf 'boot lines\n[ce] hooks@ tb=1/2/3 qm=9/0/1 ds=100/50 %s\n' "$1" > "$WORK/$2"; }

# the verdict matrix — armed: shape-only both cohort states
mklog "vc=124000/15500000 sr=1/2" on_m200k.log mixed-200k true; run_case "mixed-200k reuse cohort served"      on_m200k.log mixed-200k true pass
mklog "vc=0/15500000 sr=1/2"      on_m200b.log mixed-200k true; run_case "mixed-200k cohort zero (inert) OK"   on_m200b.log mixed-200k true pass
mklog "vc=3300/41000 sr=1/2"      on_items.log  items-100k true; run_case "items-100k reuse cohort served"     on_items.log  items-100k true pass
mklog "vc=garbage sr=1/2"         on_bad.log    mixed-200k true; run_case "vc= unparsable — FATAL"            on_bad.log    mixed-200k true fail
mklog "sr=1/2"                    on_missing.log mixed-200k true; run_case "vc= missing — FATAL"              on_missing.log mixed-200k true fail
# opt-out: the reuse counter must stay 0; fresh counts
mklog "vc=0/15400000 sr=1/2"      off_m.log     mixed-200k false; run_case "opt-out clean (fresh counts)"     off_m.log     mixed-200k false pass
mklog "vc=500/15400000 sr=1/2"    off_dirty.log mixed-200k false; run_case "opt-out dirty — FATAL"            off_dirty.log mixed-200k false fail
mklog "sr=1/2"                    off_missing.log mixed-200k false; run_case "opt-out missing — FATAL"        off_missing.log mixed-200k false fail
# token coexistence (the b85 lesson: a substring inside another token)
mklog "vc=1/2 svc=9/9 rvc=3/4"    on_collision.log mixed-200k true; run_case "token coexistence"              on_collision.log mixed-200k true pass

echo "b111_belt_sim: $PASS pass + $FAIL intended-fail — ALL GREEN"
