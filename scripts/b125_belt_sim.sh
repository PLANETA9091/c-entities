#!/usr/bin/env bash
# b125 — the T4 ALLOC RANKS belt simulation (the b123 harness pattern): the
# b125 judge blocks are extracted VERBATIM from the workflow YAML and graded
# against the intended verdict matrix under bash -e. The token shapes:
#   sbb=skip/copy/(ok|off)   ss=clears/twarn/(ok|off)
#   Armed (sbb/scanset=true): the state MUST be ok; the cohort counters MUST
#     be non-zero (the movers ~7k/tick + the scans ~600/tick are
#     census-proven on the goal scale — hard asserts); an armed-but-zero/off
#     snapshot FATALs (the silent-vanilla-world class).
#   Opt-out: the state MUST be off and the counters MUST be 0/0 (the passive
#     token contract — the counters never move without the arm).
#   The missing-snapshot case FATALs (the honest witness).
# Usage: b125_belt_sim.sh <ab-paired.yml>
set -u
YAML="${1:?usage: b125_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

awk '/^                  # b125 - the T4 ALLOC RANK belts: sbb=skip\/copy/{f=1}
     f{print}
     f && /^                  # b24 - the PFC gate asserts MOVED OUT/{exit}' "$YAML" \
  > "$WORK/b125_block.sh"
grep -q "SBBSNAP=" "$WORK/b125_block.sh" || { echo "SIM-FATAL: the b125 block not found"; exit 1; }
# the extracted block carries the judge ifs verbatim
awk '/if \[ "\$\{CE_SBB_INPUT/{f=1} f{print}' "$WORK/b125_block.sh" > "$WORK/judge.sh"
grep -q "SCSNAP" "$WORK/judge.sh" || { echo "SIM-FATAL: the sbb/ss judge body not found"; exit 1; }

PASS=0; FAIL=0
run() { # <name> <sbb_input> <scan_input> <belt_line>
  local name="$1" sbb_in="$2" sc_in="$3" belt="$4"
  local log="$WORK/log.txt"
  echo "hooks@ ...$belt" > "$log"
  local out
  out=$(
    export CE_SBB_INPUT="$sbb_in" CE_SCANSET_INPUT="$sc_in"
    set -e
    LOG="$log" r=1 SC=sim
    # inline the judge body with the sim bindings
    bash -c "$(cat "$WORK/judge.sh" | sed "s|\$LOG|\"$LOG\"|g; s|\$r\$SC|r1sim|g")" 2>&1
  ) || { echo "PASS(intended-fail) $name: $out" | head -1; FAIL=$((FAIL+1)); return 0; }
  echo "PASS $name"
  PASS=$((PASS+1))
}

# the armed happy shape (the movers + scans live)
run "armed-ok" true true " ... nma=1/0/0/ok sbb=192341/0/ok ss=44102/0/ok"
# the armed shapes with ONE arm only (the other opt-out asserts clean)
run "armed-sbb-only" true false " ... sbb=192341/0/ok ss=0/0/off"
run "armed-ss-only" false true " ... sbb=0/0/off ss=44102/0/ok"
# the twarn witness: armed + the cross-thread fallback counts — the VERDICT
# read (nonfatal), the gate must NOT fatal on twarn>0
run "armed-twarn-witness" true true " ... sbb=5/0/ok ss=44102/2/ok"
# the opt-out: the counters must be clean
run "optout-clean" false false " ... sbb=0/0/off ss=0/0/off"
# armed but the counters ZERO — the silent-vanilla-world class
run "armed-zero-sbb" true true " ... sbb=0/0/ok"
# armed but off — the weave did not land
run "armed-off" true true " ... sbb=0/0/off"
# the opt-out with DIRTY counters
run "optout-dirty-sbb" false false " ... sbb=1/0/off"

echo "== belt sim: pass=$PASS intended-fail=$FAIL =="
[ "$PASS" -eq 5 ] && [ "$FAIL" -eq 3 ] && { echo "B125-BELT-SIM OK: 5 pass + 3 intended-fail ALL GREEN"; exit 0; }
echo "B125-BELT-SIM-FATAL: unexpected matrix (want 5 pass + 3 intended-fail)"
exit 1
