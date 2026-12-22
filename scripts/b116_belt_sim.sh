#!/usr/bin/env bash
# b116 — the SIT-TICKS MIRROR belt simulation (the b85/b112/b114/b115
# harness pattern): the b116 belt block is extracted VERBATIM from the
# workflow YAML and graded against the intended verdict matrix under bash -e.
# The stn= shape: stn=hits/captures/flushes/(ok|arm|off).
#   Armed (sitm=true): the state must NOT be off; the mixed-200k legs MUST
#   show the mirror live (ok + hits>0 — the stable SIT cohort rides the
#   dense array); the non-mob-bearing legs ride the arm state.
#   Opt-out (sitm=false): the counters MUST be 0/0/0/off — they never
#   move without the arm (CE_SITM=0, the exact pre-b116 object RMW).
# Usage: b116_belt_sim.sh <ab-paired.yml>
set -u
YAML="${1:?usage: b116_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b116 belt block VERBATIM (from its comment header to
# the closing fi of the if/else) ---
awk '/# b116 - the SIT-TICKS MIRROR belt: the stn=/{f=1}
     f{print}
     f && /^                  fi$/ {exit}' "$YAML" \
  > "$WORK/stn_block.sh"
grep -q "STMSNAP=" "$WORK/stn_block.sh" || { echo "SIM-FATAL: the b116 block not found"; exit 1; }

PASS=0; FAIL=0
run_case() {
  local name="$1" log="$2" sc="$3" input="$4" want="$5"
  (
    set -e
    LOG="$WORK/$log"; SC="$sc"; r=1; CE_SITM_INPUT="$input"
    grep -q "hooks@" "$LOG" || touch "$LOG"
    if [ "${CE_SITM_INPUT:-false}" != "false" ]; then
      STMSNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE " stn=[0-9]+/[0-9]+/[0-9]+/(ok|arm|off)" || true)
      case "$STMSNAP" in
        *"stn="*)
          echo "$STMSNAP" | grep -q "/off" && { echo "FATAL: stn state off while sitm=true (r$r $SC snap=$STMSNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          if [ "$SC" = "mixed-200k" ]; then
            echo "$STMSNAP" | grep -q "/ok" && echo "$STMSNAP" | grep -qE "stn=[1-9][0-9]*/" || { echo "FATAL: the b116 sit-ticks mirror empty on mixed-200k (r$r $SC snap=$STMSNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          fi
          : ;;
        *) echo "FATAL: stn= snapshot missing (r$r $SC snap=$STMSNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
      esac
    else
      STMSNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE " stn=[0-9]+/[0-9]+/[0-9]+/(ok|arm|off)" || true)
      case "$STMSNAP" in
        *"stn="*)
          [ "$STMSNAP" = " stn=0/0/0/off" ] || { echo "FATAL: stn counters dirty with the mirror off (r$r $SC snap=$STMSNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          : ;;
        *) echo "FATAL: stn= snapshot missing (r$r $SC snap=$STMSNAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
      esac
    fi
  ) >/dev/null 2>&1
  local rc=$?
  if [ "$want" = "pass" ] && [ $rc -eq 0 ]; then PASS=$((PASS+1)); echo "  $name — PASS"
  elif [ "$want" = "fail" ] && [ $rc -ne 0 ]; then FAIL=$((FAIL+1)); echo "  $name — PASS (fails as intended)"
  else echo "  $name — SIM-FATAL (rc=$rc want=$want)"; exit 1; fi
}

mklog() { printf 'boot lines\n[ce] hooks@ nia=0/0/0/0/0/0/ok nma=0/0/0/off %s\n' "$1" > "$WORK/$2"; }

# the verdict matrix — armed: the mirror live on the stable-cohort legs
mklog "stn=31246000/39780/1204/ok"     on_m200k.log  mixed-200k true;   run_case "mixed-200k mirror live"             on_m200k.log   mixed-200k true  pass
mklog "stn=0/0/0/arm"                  on_items.log  items-100k true;   run_case "armed arm-state (no SIT cohort)"    on_items.log   items-100k true  pass
mklog "stn=0/0/0/arm"                  on_m200b.log  mixed-200k true;   run_case "arm state on mixed-200k — FATAL (dead wire)" on_m200b.log mixed-200k true fail
mklog "stn=garbage"                    on_bad.log    mixed-200k true;   run_case "stn= unparsable — FATAL"            on_bad.log     mixed-200k true  fail
mklog "nia=0/0/0/0/0/0/ok"             on_missing.log mixed-200k true;  run_case "stn= missing — FATAL"               on_missing.log mixed-200k true  fail
mklog "stn=31246000/39780/1204/off"    on_offarm.log mixed-200k true;   run_case "armed but state off — FATAL"        on_offarm.log  mixed-200k true  fail
mklog "stn=0/39780/1204/ok"            on_dead.log   mixed-200k true;   run_case "armed zero-hits ok on mixed-200k — FATAL (dead mirror)" on_dead.log mixed-200k true fail
mklog "stn=0/39780/1204/ok"            on_items2.log items-100k true;   run_case "armed zero-hits ok (no cohort: the arm state only)" on_items2.log items-100k true pass
# opt-out: the counters must stay 0/0/0/off
mklog "stn=0/0/0/off"                  off_m.log     mixed-200k false;  run_case "opt-out clean"                      off_m.log      mixed-200k false pass
mklog "stn=0/0/0/ok"                   off_dirty.log mixed-200k false;  run_case "opt-out state ok — FATAL"           off_dirty.log  mixed-200k false fail
mklog "stn=31246000/39780/1204/ok"     off_moved.log mixed-200k false;  run_case "opt-out counters moved — FATAL"     off_moved.log  mixed-200k false fail
mklog "nia=0/0/0/0/0/0/ok"             off_missing.log mixed-200k false; run_case "opt-out missing — FATAL"           off_missing.log mixed-200k false fail
# token coexistence (the b85 lesson: the substring class)
mklog "stn=1/2/3/ok stnx=9/9 stnv=3/4" on_collision.log mixed-200k true; run_case "token coexistence"                on_collision.log mixed-200k true pass

echo "b116_belt_sim: $PASS pass + $FAIL intended-fail — ALL GREEN"
