#!/usr/bin/env bash
# Pull job logs for a workflow run via two-step redirect fetch (with retries).
# Usage: pull_run_logs.sh <run_id> <outdir> <tag>
set -uo pipefail
TOK=$(sed -nE 's|^https://[^:@/]+:([^@]+)@github\.com/?.*|\1|p' /home/z/my-project/.git-credentials | head -1)
test -z "$TOK" && TOK=$(sed -nE 's/^GITHUB_TOKEN=(\S+)/\1/p' /home/z/my-project/.env)
RUN=$1; OUT=$2; TAG=$3
mkdir -p "$OUT"
jobs_json=""
for i in 1 2 3 4 5; do
  jobs_json=$(curl -s -H "Authorization: Bearer $TOK" \
    "https://api.github.com/repos/PLANETA9091/c-entities/actions/runs/$RUN/jobs?per_page=30")
  echo "$jobs_json" | python3 -c "import sys,json; json.load(sys.stdin)['jobs']" 2>/dev/null && break
  sleep 5
done
echo "$jobs_json" | python3 -c "
import sys, json
d = json.load(sys.stdin)
for j in d['jobs']:
    print(j['id'], j['name'])" | while read -r ID NAME; do
  SAFE=$(echo "$NAME" | tr ' /' '__')
  for i in 1 2 3 4 5; do
    LOC=$(curl -s -o /dev/null -w '%{redirect_url}' -H "Authorization: Bearer $TOK" \
      "https://api.github.com/repos/PLANETA9091/c-entities/actions/jobs/$ID/logs")
    test -n "$LOC" && break
    sleep 5
  done
  code=$(curl -s -o "$OUT/${TAG}-${SAFE}.log" -w '%{http_code}' "$LOC")
  echo "${TAG}-${SAFE}.log HTTP=$code size=$(wc -c < "$OUT/${TAG}-${SAFE}.log")"
done
