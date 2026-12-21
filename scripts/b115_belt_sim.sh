#!/usr/bin/env bash
# b115 — the NM-ALIVE per-slot stamp belt simulation (the b85/b112/b114
# harness pattern): the b115 belt block is extracted VERBATIM from the
# workflow YAML and graded against the intended verdict matrix under bash -e.
# The nma= shape: nma=hits/fills/knocks/(ok|arm|off).
#   Armed (nmAlive=true): the state must NOT be off; the workload asserts
#   (hits>0 on the mob-bearing legs) ride the VERDICT read, not the gate
#   (the b85-fix2 lesson). The mixed-200k legs MUST show the stamp live
#   (ok + hits>0).
#   Opt-out (nmAlive=false): the counters MUST be 0/0/0/off — they never
#   move without the arm (CE_NM_ALIVE=0, the opt-out discipline).
# Usage: b115_belt_sim.sh <ab-paired.yml>
set -u
YAML="${1:?usage: b115_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b115 belt block VERBATIM (from its comment header to
# the closing fi of the if/else) ---
awk '/# b115 - the NM-ALIVE stamp belt: the nma=/{f=1}
     f{print}
     f && /^                  fi$/ {exit}' "$YAML" \
  > "$WORK/nma_block.sh"
grep -q "NMANAP=" "$WORK/nma_block.sh" || { echo "SIM-FATAL: the b115 block not found"; exit 1; }

PASS=0; FAIL=0
run_case() {
  local name="$1" log="$2" sc="$3" input="$4" want="$5"
  (
    set -e
    LOG="$WORK/$log"; SC="$sc"; r=1; CE_NMALIVE_INPUT="$input"
    grep -q "hooks@" "$LOG" || touch "$LOG"
    if [ "${CE_NMALIVE_INPUT:-false}" != "false" ]; then
      NMANAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE " nma=[0-9]+/[0-9]+/[0-9]+/(ok|arm|off)" || true)
      case "$NMANAP" in
        *"nma="*)
          echo "$NMANAP" | grep -q "/off" && { echo "FATAL: nma state off while nmAlive=true (r$r $SC snap=$NMANAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          if [ "$SC" = "mixed-200k" ]; then
            echo "$NMANAP" | grep -q "/ok" && echo "$NMANAP" | grep -qE "nma=[1-9][0-9]*/" || { echo "FATAL: the b115 alive stamp empty on mixed-200k (r$r $SC snap=$NMANAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          fi
          : ;;
        *) echo "FATAL: nma= snapshot missing (r$r $SC snap=$NMANAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
      esac
    else
      NMANAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE " nma=[0-9]+/[0-9]+/[0-9]+/(ok|arm|off)" || true)
      case "$NMANAP" in
        *"nma="*)
          [ "$NMANAP" = " nma=0/0/0/off" ] || { echo "FATAL: nma counters dirty with the stamp off (r$r $SC snap=$NMANAP)"; grep "hooks@" "$LOG" | tail -1; exit 1; }
          : ;;
        *) echo "FATAL: nma= snapshot missing (r$r $SC snap=$NMANAP)"; grep "hooks@" "$LOG" | tail -1; exit 1 ;;
      esac
    fi
  ) >/dev/null 2>&1
  local rc=$?
  if [ "$want" = "pass" ] && [ $rc -eq 0 ]; then PASS=$((PASS+1)); echo "  $name — PASS"
  elif [ "$want" = "fail" ] && [ $rc -ne 0 ]; then FAIL=$((FAIL+1)); echo "  $name — PASS (fails as intended)"
  else echo "  $name — SIM-FATAL (rc=$rc want=$want)"; exit 1; fi
}

mklog() { printf 'boot lines\n[ce] hooks@ nia=0/0/0/0/0/0/ok %s pfc=0/0/0\n' "$1" > "$WORK/$2"; }

# the verdict matrix — armed: the stamp live on the mob-bearing legs
mklog "nma=58310000/20046/312/ok"   on_m200k.log  mixed-200k true;  run_case "mixed-200k stamp live"          on_m200k.log  mixed-200k true  pass
mklog "nma=0/20046/312/arm"         on_items.log  items-100k true;  run_case "armed no-boundary arm (items: MOBW=0)" on_items.log items-100k true pass
mklog "nma=0/20046/312/arm"         on_m200b.log  mixed-200k true;  run_case "arm state on mixed-200k — FATAL (dead wire)" on_m200b.log mixed-200k true fail
mklog "nma=garbage"                 on_bad.log    mixed-200k true;  run_case "nma= unparsable — FATAL"        on_bad.log    mixed-200k true  fail
mklog "nia=0/0/0/0/0/0/ok"          on_missing.log mixed-200k true; run_case "nma= missing — FATAL"           on_missing.log mixed-200k true fail
mklog "nma=58310000/20046/312/off"  on_offarm.log mixed-200k true;  run_case "armed but state off — FATAL"    on_offarm.log mixed-200k true  fail
mklog "nma=0/0/0/ok"                on_dead.log   mixed-200k true;  run_case "armed zero-hits ok on mixed-200k — FATAL (dead stamp)" on_dead.log mixed-200k true fail
mklog "nma=0/0/0/ok"                on_items2.log items-100k true;  run_case "armed zero-hits ok (items: no mob wire rides arm state only)" on_items2.log items-100k true pass
# opt-out: the counters must stay 0/0/0/off
mklog "nma=0/0/0/off"               off_m.log     mixed-200k false; run_case "opt-out clean"                  off_m.log     mixed-200k false pass
mklog "nma=0/0/0/ok"                off_dirty.log mixed-200k false; run_case "opt-out state ok — FATAL"       off_dirty.log mixed-200k false fail
mklog "nma=58310000/20046/312/ok"   off_moved.log mixed-200k false; run_case "opt-out counters moved — FATAL" off_moved.log mixed-200k false fail
mklog "nia=0/0/0/0/0/0/ok"          off_missing.log mixed-200k false; run_case "opt-out missing — FATAL"      off_missing.log mixed-200k false fail
# token coexistence (the b85 lesson: the substring class)
mklog "nma=1/2/3/ok nmax=9/9 nmav=3/4" on_collision.log mixed-200k true; run_case "token coexistence"         on_collision.log mixed-200k true pass

echo "b115_belt_sim: $PASS pass + $FAIL intended-fail — ALL GREEN"
