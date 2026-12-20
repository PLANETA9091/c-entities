#!/usr/bin/env python3
"""b110 gcTail verdict reader: pulls both legs' baseline.json from the flight
artifact and prints the paired quantile read + the spike census.

Usage: gc_tail_verdict.py <run_id>
"""
import json, subprocess, sys, os, re

RUN = sys.argv[1]
TOKEN = open('/home/z/my-project/.env').read().split('=', 1)[1].strip()
os.environ.setdefault('ART_DEST', '/tmp/verdict_art')

subprocess.run(['python3', 'scripts/art_pull.py', '--help'], capture_output=True)

# fetch run artifacts id
import urllib.request
req = urllib.request.Request(
    f'https://api.github.com/repos/PLANETA9091/c-entities/actions/runs/{RUN}/artifacts',
    headers={'Authorization': f'token {TOKEN}'})
arts = json.load(urllib.request.urlopen(req))
art_id = None
for a in arts['artifacts']:
    if a['name'] == 'ab-paired-results':
        art_id = a['id']
print(f'artifact {art_id}')

def pull(member):
    env = dict(os.environ, ART_DEST='/tmp/verdict_art')
    subprocess.run(['python3', 'scripts/art_pull.py', str(art_id), 'extract', member],
                   env=env, check=True, capture_output=True)
    return '/tmp/verdict_art/' + member.replace('/', '_')

def spikes(tick_ms, base):
    n = sum(1 for t in tick_ms if t > base * 1.6)
    return n

rows = {}
for arm in ('off', 'on'):
    m = f'abp-r1-mixed-200k-{arm}/results/baseline.json'
    try:
        d = json.load(open(pull(m)))
    except Exception as e:
        print(f'!! {arm} leg missing: {e}')
        continue
    rows[arm] = d
    ms = d['mspt']
    sp = spikes(d.get('tick_ms', []), ms['p50'])
    print(f"\n== {arm}: p50 {ms['p50']:.2f} mean {ms['mean']:.2f} p90 {ms['p90']:.2f} "
          f"p95 {ms['p95']:.2f} p99 {ms['p99']:.2f} max {ms['max']:.2f} spikes(>1.6x p50) {sp}/{len(d.get('tick_ms', []))}")
    h = d.get('hooks', {})
    print('   hooks fast', h.get('fast'), 'batches', h.get('batchesFlushed'))

if 'off' in rows and 'on' in rows:
    off, on = rows['off'], rows['on']
    ratio = on['mspt']['mean'] / off['mspt']['mean']
    print(f"\n== PAIRED READ: mean-ratio {ratio:.4f}  (off mean {off['mspt']['mean']:.2f} / on mean {on['mspt']['mean']:.2f})")
    print(f"   medians: off {off['mspt']['p50']:.2f} / on {on['mspt']['p50']:.2f}")
    print(f"   ON tail vs b109 consult anchor (p95 130.53 / p99 244.74 / max 289.56, p50 73.75):")
    for k in ('p90', 'p95', 'p99', 'max'):
        b = {'p90': 88.97, 'p95': 130.534, 'p99': 244.735, 'max': 289.556}[k]
        v = on['mspt'][k]
        print(f"     {k}: {v:.2f}  ({(v-b)/b*100:+.1f}% vs anchor)")
