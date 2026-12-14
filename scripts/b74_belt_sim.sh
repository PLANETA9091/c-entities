#!/usr/bin/env bash
# b74 — the mirror value-pack belt proof harness.
#
# Extracts the b74 wg=/ng= belt blocks VERBATIM from the workflow, wraps
# them in the M=on guard (the b39 lesson: the placement is load-bearing)
# and grades the case matrix: the snapshot present and parsable, the
# missing/unparsable snapshot FATAL, the BAD latch FATAL (the judge's
# honest witness — a latched pack must fail the flight), the ng= armed=0
# FATAL (the L185 honor lesson), the M=off legs untouched.
#
# Usage: b74_belt_sim.sh <yaml-path>
set -u
YAML="${1:?usage: b74_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b74 belt blocks VERBATIM from the YAML ---
awk '/# b74 — the mirror value-pack belt: the wg=/{f=1}
     f{print}
     f && /ng= row NOT armed on the ON leg/{print; exit}' "$YAML" \
  > "$WORK/b74_block.sh"
[ -s "$WORK/b74_block.sh" ] || { echo "SIM-FATAL: the b74 block not found"; exit 1; }

# the harness: the block INSIDE the M=on guard (the shipped placement)
cat > "$WORK/new.sh" <<'HDR'
set -e
M="$1"; SC="$2"; LOG="$3"
if [ "$M" = "on" ]; then
HDR
cat "$WORK/b74_block.sh" >> "$WORK/new.sh"
cat >> "$WORK/new.sh" <<'FTR'
fi
echo "CASE-PASS"
FTR

PASS=0; FAIL=0
run_case() { # tag M SC log-fixture expected
  local tag="$1" m="$2" sc="$3" fixture="$4" exp="$5"
  local out rc
  out=$(bash "$WORK/new.sh" "$m" "$sc" "$fixture" 2>&1); rc=$?
  case "$exp" in
    PASS) if [ $rc -eq 0 ] && [ "${out#CASE-PASS}" != "$out" ]; then
            echo "ok   $tag"; PASS=$((PASS+1)); return; fi ;;
    DIE)  if [ $rc -ne 0 ]; then echo "ok   $tag (rc=$rc: $(echo "$out" | tail -1 | cut -c1-60))"; PASS=$((PASS+1)); return; fi ;;
  esac
  echo "FAIL $tag (rc=$rc: $(echo "$out" | tail -2 | head -1 | cut -c1-70))"; FAIL=$((FAIL+1))
}

mklog() { # $1 = the hooks@ tail line; $2 = the fixture tag
  printf 'boot line\nhooks@T1 fast=1 %s active=true\n' "$1" > "$WORK/log_$2"
  echo "$WORK/log_$2"
}

# the healthy snapshot: hits/fills/judge-samples/ok + the ng row armed
mklog "flag=100/99/0 edp=1000/10/5/ok wg=900/10/1/ok ng=800/20/1 delta=1/1 tt=1/0 ttl=1/1/1/1 ttlm=1/1 ttlc=1/1/1 sv=1/1/0/1 dm=1/1 sitD=0/0/1/16/1/0/1 nmp=1/1/1 ttlQ=1/1/1/i0c=1 ttlA=1/1/1 tlM=1/1/1/1/1 wl=1/1/1 wv=1/0/1/1/1 wvl=0/0/0/0 qs=0/0/0/0/0/0 tb=0/0/0/0/0/0/0/0 raw=1/1/1/1/1/0 tbR=0/0/0/0/0/0/0/0 ttlDecl=1/0/0/0/0/0/0 eff=1/1/1 ench=1/1/1 equip=1/1/1/1 mob=0/0/0/0/0/0 oddJ=0 mobwhy=0/-1/0 refused=- wclash=0 indexing=true pp=0 ct=0 pfc=0/0/0 active=true" healthy
H=$(echo "$WORK/log_healthy")

run_case "healthy-5row-on"  on  items-100k   "$H" PASS
run_case "healthy-1m-on"    on  mixed-1m     "$H" PASS
run_case "off-leg-untouched" off items-100k  "$H" PASS

# the missing wg= segment
mklog "flag=1/1/0 edp=1/1/1/ok ng=1/1/1 delta=1/1 tt=1/0 ttl=1/1/1/1 ttlm=1/1 ttlc=1/1/1 sv=1/1/0/1 dm=1/1 sitD=0/0/1/16/1/0/1 nmp=1/1/1 ttlQ=1/1/1/i0c=1 ttlA=1/1/1 tlM=1/1/1/1/1 wl=1/1/1 wv=1/0/1/1/1 wvl=0/0/0/0 qs=0/0/0/0/0/0 tb=0/0/0/0/0/0/0/0 raw=1/1/1/1/1/0 tbR=0/0/0/0/0/0/0/0 ttlDecl=1/0/0/0/0/0/0 eff=1/1/1 ench=1/1/1 equip=1/1/1/1 mob=0/0/0/0/0/0 oddJ=0 mobwhy=0/-1/0 refused=- wclash=0 indexing=true pp=0 ct=0 pfc=0/0/0 active=true" nowg
run_case "missing-wg-FATAL" on items-100k "$WORK/log_nowg" DIE

# the BAD latch
mklog "flag=1/1/0 edp=1/1/1/BAD wg=900/10/1/BAD ng=1/1/1 delta=1/1 tt=1/0 ttl=1/1/1/1 ttlm=1/1 ttlc=1/1/1 sv=1/1/0/1 dm=1/1 sitD=0/0/1/16/1/0/1 nmp=1/1/1 ttlQ=1/1/1/i0c=1 ttlA=1/1/1 tlM=1/1/1/1/1 wl=1/1/1 wv=1/0/1/1/1 wvl=0/0/0/0 qs=0/0/0/0/0/0 tb=0/0/0/0/0/0/0/0 raw=1/1/1/1/1/0 tbR=0/0/0/0/0/0/0/0 ttlDecl=1/0/0/0/0/0/0 eff=1/1/1 ench=1/1/1 equip=1/1/1/1 mob=0/0/0/0/0/0 oddJ=0 mobwhy=0/-1/0 refused=- wclash=0 indexing=true pp=0 ct=0 pfc=0/0/0 active=true" badwg
run_case "BAD-latch-FATAL" on items-100k "$WORK/log_badwg" DIE

# the ng row NOT armed
mklog "flag=1/1/0 edp=1/1/1/ok wg=900/10/1/ok ng=0/0/0 delta=1/1 tt=1/0 ttl=1/1/1/1 ttlm=1/1 ttlc=1/1/1 sv=1/1/0/1 dm=1/1 sitD=0/0/1/16/1/0/1 nmp=1/1/1 ttlQ=1/1/1/i0c=1 ttlA=1/1/1 tlM=1/1/1/1/1 wl=1/1/1 wv=1/0/1/1/1 wvl=0/0/0/0 qs=0/0/0/0/0/0 tb=0/0/0/0/0/0/0/0 raw=1/1/1/1/1/0 tbR=0/0/0/0/0/0/0/0 ttlDecl=1/0/0/0/0/0/0 eff=1/1/1 ench=1/1/1 equip=1/1/1/1 mob=0/0/0/0/0/0 oddJ=0 mobwhy=0/-1/0 refused=- wclash=0 indexing=true pp=0 ct=0 pfc=0/0/0 active=true" disarmed
run_case "ng-disarmed-FATAL" on items-100k "$WORK/log_disarmed" DIE

# the missing ng= segment
mklog "flag=1/1/0 edp=1/1/1/ok wg=900/10/1/ok delta=1/1 tt=1/0 ttl=1/1/1/1 ttlm=1/1 ttlc=1/1/1 sv=1/1/0/1 dm=1/1 sitD=0/0/1/16/1/0/1 nmp=1/1/1 ttlQ=1/1/1/i0c=1 ttlA=1/1/1 tlM=1/1/1/1/1 wl=1/1/1 wv=1/0/1/1/1 wvl=0/0/0/0 qs=0/0/0/0/0/0 tb=0/0/0/0/0/0/0/0 raw=1/1/1/1/1/0 tbR=0/0/0/0/0/0/0/0 ttlDecl=1/0/0/0/0/0/0 eff=1/1/1 ench=1/1/1 equip=1/1/1/1 mob=0/0/0/0/0/0 oddJ=0 mobwhy=0/-1/0 refused=- wclash=0 indexing=true pp=0 ct=0 pfc=0/0/0 active=true" nong
run_case "missing-ng-FATAL" on items-100k "$WORK/log_nong" DIE

# the unparsable wg= (a truncated segment)
mklog "flag=1/1/0 edp=1/1/1/ok wg=900 ng=1/1/1 delta=1/1 tt=1/0 ttl=1/1/1/1 ttlm=1/1 ttlc=1/1/1 sv=1/1/0/1 dm=1/1 sitD=0/0/1/16/1/0/1 nmp=1/1/1 ttlQ=1/1/1/i0c=1 ttlA=1/1/1 tlM=1/1/1/1/1 wl=1/1/1 wv=1/0/1/1/1 wvl=0/0/0/0 qs=0/0/0/0/0/0 tb=0/0/0/0/0/0/0/0 raw=1/1/1/1/1/0 tbR=0/0/0/0/0/0/0/0 ttlDecl=1/0/0/0/0/0/0 eff=1/1/1 ench=1/1/1 equip=1/1/1/1 mob=0/0/0/0/0/0 oddJ=0 mobwhy=0/-1/0 refused=- wclash=0 indexing=true pp=0 ct=0 pfc=0/0/0 active=true" trunc
run_case "truncated-wg-FATAL" on items-100k "$WORK/log_trunc" DIE

echo "b74_belt_sim: PASS=$PASS FAIL=$FAIL"
[ "$FAIL" -eq 0 ] && exit 0
exit 1
