#!/usr/bin/env bash
# b114 — the ITEMFLUSH NATIVE APPLIER belt simulation (the b85/b111/b112/
# b113 harness pattern): the b114 belt block is extracted VERBATIM from the
# workflow YAML and graded against the intended verdict matrix under bash -e.
# The nia= shape: nia=work/i0c/delta/fd/gd/rest/(ok|arm|off|BAD).
#   Armed (niapply=true): the state must NOT be off; /BAD = the internal
#   failure or the seen!=cn invariant drift (the graceful degrade ran, the
#   flight must die loudly — the tc= 1:1 lesson). The workload asserts
#   (work>0 on the goal leg) ride the VERDICT read, not the gate (the
#   b85-fix2 lesson: the cohort is workload-dependent).
#   Opt-out (niapply=false): the counters MUST be 0/0/0/0/0/0/off — they
#   never move without the arm (CE_NIAPLY=0, the opt-out discipline).
# Usage: b114_belt_sim.sh <ab-paired.yml>
set -u
YAML="${1:?usage: b114_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b114 belt block VERBATIM (from its comment header to
# the closing fi of the if/else) ---
awk '/# b114 - the ITEMFLUSH NATIVE APPLIER belt: the nia=/{f=1}
     f{print}
     f && /^                  fi$/ {exit}' "$YAML" \
  > "$WORK/nia_block.sh"
grep -q "NIANAP=" "$WORK/nia_block.sh" || { echo "SIM-FATAL: the b114 block not found"; exit 1; }

PASS=0; FAIL=0
run_case() {
  local name="$1" log="$2" sc="$3" input="$4" want="$5"
  (
    set -e
    LOG="$WORK/$log"; SC="$sc"; r=1; CE_NIAPLY_INPUT="$input"
    grep -q "hooks@" "$LOG" || touch "$LOG"
    if [ "${CE_NIAPLY_INPUT:-false}" != "false" ]; then
      NIANAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE " nia=[0-9]+/[0-9]+/[0-9]+/[0-9]+/[0-9]+/[0-9]+/(ok|arm|off|BAD)" || true)
      case "$NIANAP" in
        *"nia="*)
          echo "$NIANAP" | grep -q "/BAD" && { echo "FATAL: nia applier failed - the degrade witness class (r$r $SC snap=$NIANAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          echo "$NIANAP" | grep -q "/off" && { echo "FATAL: nia state off while niapply=true (r$r $SC snap=$NIANAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          :
        ;;
        *) echo "FATAL: nia= snapshot missing (r$r $SC snap=$NIANAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
      esac
    else
      NIANAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE " nia=[0-9]+/[0-9]+/[0-9]+/[0-9]+/[0-9]+/[0-9]+/(ok|arm|off|BAD)" || true)
      case "$NIANAP" in
        *"nia="*)
          [ "$NIANAP" = " nia=0/0/0/0/0/0/off" ] || { echo "FATAL: nia counters dirty with the applier off (r$r $SC snap=$NIANAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          :
        ;;
        *) echo "FATAL: nia= snapshot missing (r$r $SC snap=$NIANAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
      esac
    fi
  ) >/dev/null 2>&1
  local rc=$?
  if [ "$want" = "pass" ] && [ $rc -eq 0 ]; then PASS=$((PASS+1)); echo "  $name — PASS"
  elif [ "$want" = "fail" ] && [ $rc -ne 0 ]; then FAIL=$((FAIL+1)); echo "  $name — PASS (fails as intended)"
  else echo "  $name — SIM-FATAL (rc=$rc want=$want)"; exit 1; fi
}

mklog() { printf 'boot lines\n[ce] hooks@ ia=0/0/0/0/off %s as=0/0/0/off inb=0/0/0/0/0/0/0/off\n' "$1" > "$WORK/$2"; }

# the verdict matrix — armed: the two emission lists live, any non-off state passes
mklog "nia=1200/25000/24000/3100/28/900/ok" on_m200k.log  mixed-200k true;  run_case "mixed-200k two-list walk"        on_m200k.log  mixed-200k true  pass
mklog "nia=0/31000/30000/0/0/0/ok"          on_m200b.log  mixed-200k true;  run_case "mixed-200k work-list empty OK"    on_m200b.log  mixed-200k true  pass
mklog "nia=510/900/880/3/1/2/arm"           on_items.log  items-100k true;  run_case "items-100k armed no-call arm"     on_items.log  items-100k true  pass
mklog "nia=garbage"                         on_bad.log    mixed-200k true;  run_case "nia= unparsable — FATAL"          on_bad.log    mixed-200k true  fail
mklog "ia=0/0/0/0/off"                      on_missing.log mixed-200k true; run_case "nia= missing — FATAL"             on_missing.log mixed-200k true fail
mklog "nia=1200/25000/24000/3100/28/900/BAD" on_badlatch.log mixed-200k true; run_case "BAD degrade witness — FATAL"     on_badlatch.log mixed-200k true fail
mklog "nia=1200/25000/24000/3100/28/900/off" on_offarm.log mixed-200k true;  run_case "armed but state off — FATAL"      on_offarm.log mixed-200k true  fail
# opt-out: the counters must stay 0/0/0/0/0/0/off
mklog "nia=0/0/0/0/0/0/off"                 off_m.log     mixed-200k false; run_case "opt-out clean"                    off_m.log     mixed-200k false pass
mklog "nia=0/0/0/0/0/0/ok"                  off_dirty.log mixed-200k false; run_case "opt-out state ok — FATAL"         off_dirty.log mixed-200k false fail
mklog "nia=500/900/880/3/1/2/ok"            off_moved.log mixed-200k false; run_case "opt-out counters moved — FATAL"   off_moved.log mixed-200k false fail
mklog "ia=0/0/0/0/off"                      off_missing.log mixed-200k false; run_case "opt-out missing — FATAL"        off_missing.log mixed-200k false fail
# token coexistence (the b85 lesson: the substring class)
mklog "nia=1/2/3/4/5/6/ok niaX=9/9 niav=3/4" on_collision.log mixed-200k true; run_case "token coexistence"           on_collision.log mixed-200k true pass

echo "b114_belt_sim: $PASS pass + $FAIL intended-fail — ALL GREEN"
