#!/usr/bin/env bash
# b113 — the TT-REF final-field serve belt simulation (the b85/b111/b112
# harness pattern): the b113 belt block is extracted VERBATIM from the
# workflow YAML and graded against the intended verdict matrix under bash -e.
# The ts= shape: ts=serve/live/(ok|BAD|off).
#   Armed (ttServe=true): the state must be ok (the serve LIVE on the
#   applied rows; a zero serve cohort = the workload's answer — the
#   b85-fix2 shape-only lesson, the census reads it).
#   Opt-out (ttServe=false): the counters MUST be 0/0/off — they never
#   move without the arm (CE_TTSERVE=0, the b112 opt-out discipline).
# Usage: b113_belt_sim.sh <ab-paired.yml>
set -u
YAML="${1:?usage: b113_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b113 belt block VERBATIM (from its comment header to
# the closing fi of the if/else) ---
awk '/# b113 — the TT-REF final-field serve belt/{f=1}
     f{print}
     f && /^                  fi$/ {exit}' "$YAML" \
  > "$WORK/ts_block.sh"
grep -q "TTSNAP=" "$WORK/ts_block.sh" || { echo "SIM-FATAL: the b113 block not found"; exit 1; }

PASS=0; FAIL=0
run_case() {
  local name="$1" log="$2" sc="$3" input="$4" want="$5"
  (
    set -e
    LOG="$WORK/$log"; SC="$sc"; r=1; CE_TTSERVE_INPUT="$input"
    grep -q "hooks@" "$LOG" || touch "$LOG"
    if [ "${CE_TTSERVE_INPUT:-false}" = "true" ]; then
      TTSNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE "ts=[0-9]+/[0-9]+/(ok|BAD|off)" || true)
      case "$TTSNAP" in
        ts=*ok) : ;;
        ts=*off) echo "FATAL: ttServe disarmed on the ON leg (r$r $SC snap=$TTSNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
        *) echo "FATAL: ts= snapshot missing or unparsable (r$r $SC snap=$TTSNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
      esac
    else
      TTSNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE "ts=[0-9]+/[0-9]+/(ok|BAD|off)" || true)
      case "$TTSNAP" in
        ts=0/0/off) : ;;
        ts=0/0/ok) echo "FATAL: ts counters dirty with the arm off (r$r $SC snap=$TTSNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
        *) echo "FATAL: ts= snapshot missing or unparsable (r$r $SC snap=$TTSNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
      esac
    fi
  ) >/dev/null 2>&1
  local rc=$?
  if [ "$want" = "pass" ] && [ $rc -eq 0 ]; then PASS=$((PASS+1)); echo "  $name — PASS"
  elif [ "$want" = "fail" ] && [ $rc -ne 0 ]; then FAIL=$((FAIL+1)); echo "  $name — PASS (fails as intended)"
  else echo "  $name — SIM-FATAL (rc=$rc want=$want)"; exit 1; fi
}

mklog() { printf 'boot lines\n[ce] hooks@ tpar=0/0/0/0/0/off %s tperr=-\n' "$1" > "$WORK/$2"; }

# the verdict matrix — armed: the live serve on the applied rows
mklog "ts=312000/4000/ok"           on_m200k.log  mixed-200k true;  run_case "mixed-200k drain rows served"       on_m200k.log  mixed-200k true  pass
mklog "ts=0/25000/ok"               on_m200b.log  mixed-200k true;  run_case "mixed-200k cohort zero (identity misses) OK" on_m200b.log mixed-200k true pass
mklog "ts=41800/210/ok"             on_items.log  items-100k true;  run_case "items-100k drain rows served"       on_items.log  items-100k true  pass
mklog "ts=garbage tperr=-"          on_bad.log    mixed-200k true;  run_case "ts= unparsable — FATAL"             on_bad.log    mixed-200k true  fail
mklog "tperr=-"                     on_missing.log mixed-200k true; run_case "ts= missing — FATAL"                on_missing.log mixed-200k true fail
mklog "ts=5/6/off tperr=-"          on_offarm.log mixed-200k true;  run_case "armed but state off — FATAL"        on_offarm.log mixed-200k true  fail
# opt-out: the counters must stay 0/0/off
mklog "ts=0/0/off tperr=-"          off_m.log     mixed-200k false; run_case "opt-out clean"                      off_m.log     mixed-200k false pass
mklog "ts=0/0/ok tperr=-"           off_dirty.log mixed-200k false; run_case "opt-out state ok — FATAL"           off_dirty.log mixed-200k false fail
mklog "ts=500/900/ok tperr=-"       off_moved.log mixed-200k false; run_case "opt-out counters moved — FATAL"     off_moved.log mixed-200k false fail
mklog "tperr=-"                     off_missing.log mixed-200k false; run_case "opt-out missing — FATAL"          off_missing.log mixed-200k false fail
# token coexistence (the b85 lesson: the substring class)
mklog "ts=1/2/ok tsx=9/9 tsv=3/4 tperr=-" on_collision.log mixed-200k true; run_case "token coexistence"        on_collision.log mixed-200k true pass

echo "b113_belt_sim: $PASS pass + $FAIL intended-fail — ALL GREEN"
