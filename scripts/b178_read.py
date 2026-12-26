#!/usr/bin/env python3
"""b178 wire-census reader: parses the flight results (BOTCAD client-view
lines + the hooks@ belt snapshots) into the queue-178 verdict numbers.

Usage: b178_read.py <extracted-results-dir>
  <dir>/abp-r1-mixed-200k-{off,on}/results/{bot.log,server.log}
"""
import re
import sys
from pathlib import Path

BOTCAD_RE = re.compile(r'^BOTCAD ')
NUM = r'([0-9]+(?:\.[0-9]+)?)'


def parse_betcad(path):
    rows = []
    for line in open(path, errors='ignore'):
        if not line.startswith('BOTCAD'):
            continue
        d = dict(re.findall(r'(\w+)=' + NUM, line))
        rows.append(d)
    return rows


def med(vals):
    if not vals:
        return float('nan')
    s = sorted(vals)
    return s[len(s) // 2]


def parse_hooks(path):
    out = []
    for line in open(path, errors='ignore'):
        if 'hooks@' not in line:
            continue
        out.append(line)
    return out


def belt(out_lines, token):
    pats = re.compile(re.escape(token) +
                      r'=([-\w/.]+)')
    for line in reversed(out_lines):
        m = pats.search(line)
        if m:
            return m.group(1)
    return None


def main(root):
    root = Path(root)
    for arm in ('off', 'on'):
        d = root / f'abp-r1-mixed-200k-{arm}' / 'results'
        if not d.exists():
            print(f'== {arm}: missing')
            continue
        bot = parse_betcad(d / 'bot.log')
        # the warmup windows: the first 3 ride the boot churn; the steady
        # read = windows 8+ (the b142 band convention)
        steady = bot[8:] if len(bot) > 10 else bot
        print(f'== {arm}: windows={len(bot)} (steady {len(steady)})')
        for k in ('known', 'mpos', 'mgapP50', 'mgapP95', 'mstuck',
                  'ipos', 'igapP50', 'igapP95', 'istuck',
                  'istuckA', 'istuckAir', 'istuckU',
                  'spw', 'dsp', 'tele'):
            vals = []
            for w in steady:
                v = w.get(k)
                if v is None:
                    continue
                try:
                    vals.append(float(v))
                except ValueError:
                    vals.append(float('nan'))
            if k in ('spw', 'dsp'):
                # the kind-joined tokens: print the mode
                modes = [w.get(k, '?') for w in steady]
                print(f'  {k:9s} last={modes[-1] if modes else "?"}')
                continue
            if vals:
                print(f'  {k:9s} med={med(vals):.1f} min={min(vals):.0f} '
                      f'max={max(vals):.0f}')
        hooks = parse_hooks(d / 'server.log')
        if hooks:
            for tok in ('ae=', 'reg=', 'ttlA=', 'ttwg=', 'ttwgk=', 'aq=',
                        'isrv2=', 'r6=', 'tc2=', 'wl='):
                v = belt(hooks, ' ' + tok if not tok.startswith(('ae',
                                                              'reg')) else tok)
                if v:
                    print(f'  {tok:8s} {v}')


main(sys.argv[1])
