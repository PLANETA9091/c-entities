#!/usr/bin/env python3
"""b143 gate: THE PER-TYPE MOB GATE (the pre-registered deciders).

The b142 per-type census decomposed the tail: MOBS own it (mgapP95 10642ms
vs the vanilla 1472, mstuck 404 vs 20 — the stroll-wait geometric tail +
the chasers frozen at attack range). The b143 fixes: (a) the wobble in the
sim's move_tick (the vanilla path-alive form — the at-range chasers keep
the movement stream), (b) the idle needsSync stamp on trackerDispatch
(tracked mob rows, send-stale > 6 ticks -> the vanilla body serves and its
rot-delta + tc60 streams reach the wire). The gate is PER-TYPE:

  G1  mgapP95(on) <= mgapP95(off) x 1.10   (the band-window medians, the
      pooled per-kind gap percentiles — the bot.js b142 meter)
  G2  mstuck(on)  <= mstuck(off)          (the per-window stuck cohort)

The readouts (honest, pre-registered):
  - the per-type table (mobs/items/stands): pos/window, gapP50/95, stuck
  - the churn per kind (spw/dsp/rsw — the b143(c) client-side census)
  - the server census tokens: isrv=/rgc=/mvsrv=/cadkv= (the belt)
  - the ratio gate rides the ab-paired paired-medians (the workflow gate).

Usage: b143_gate.py <artdir>   (the run's artifacts dir: the two legs' results/)
"""
import json
import os
import re
import statistics as st
import sys

KEYS = ('known', 'mpos', 'mgapP50', 'mgapP95', 'mstuck',
        'ipos', 'igapP50', 'igapP95', 'istuck', 'spos', 'sgapP50',
        'sgapP95', 'sstuck', 'respawn', 'pos', 'gapP50', 'gapP95',
        'stuck', 'look', 'tele')


def band_windows(path):
    rows = []
    for l in open(path, errors='replace'):
        if 'BOTCAD' not in l or 'known' not in l:
            continue
        d = dict(re.findall(r'(\w+)=([-\d.]+)', l))
        rows.append({k: float(v) for k, v in d.items()})
    if not rows:
        return rows
    kmax = max(r.get('known', 0) for r in rows)
    return [r for r in rows
            if r.get('w', 0) > 5 and r.get('known', 0) >= 0.5 * kmax]


def med(rows, k):
    vals = [r.get(k, 0) for r in rows]
    return st.median(vals) if vals else 0.0


def parse_kind(s):
    # 'i:m:s:o' -> tuple of ints
    if not s or ':' not in s:
        return (0, 0, 0, 0)
    parts = s.split(':')
    out = []
    for p in parts:
        try:
            out.append(int(float(p)))
        except ValueError:
            out.append(0)
    return tuple(out[:4])


def belt_last(path, tok):
    vals = []
    for l in open(path, errors='replace'):
        for m in re.finditer(tok + r'=([^ \r\n]+)', l):
            vals.append(m.group(1))
    return vals[-1] if vals else None


def leg_readout(legdir):
    bot = band_windows(os.path.join(legdir, 'results', 'bot.log'))
    srv = os.path.join(legdir, 'results', 'server.log')
    out = {'windows': len(bot)}
    for k in KEYS:
        out[k] = med(bot, k)
    # the per-kind churn medians (spw/dsp/rsw — the b143(c) client split)
    for tok in ('spw', 'dsp', 'rsw'):
        samples = []
        for l in open(os.path.join(legdir, 'results', 'bot.log'),
                      errors='replace'):
            if 'BOTCAD' not in l:
                continue
            m = re.search(tok + r'=(\d+:\d+:\d+:\d+)', l)
            if m:
                samples.append(parse_kind(m.group(1)))
        out['_' + tok] = tuple(
            st.median([s[i] for s in samples]) if samples else 0
            for i in range(4))
    for tok in ('isrv', 'rgc', 'mvsrv', 'cadkv', 'cadkvs', 'cadkvsg'):
        out['_' + tok] = belt_last(srv, tok)
    return out


def main(artdir):
    # discover the leg dirs
    dirs = sorted(os.listdir(aridir()))
    off_dir = on_dir = None
    for d in dirs:
        full = os.path.join(aridir(), d)
        if not os.path.isdir(full):
            continue
        if d.endswith('-off'):
            off_dir = full
        elif d.endswith('-on'):
            on_dir = full
    if not off_dir or not on_dir:
        print('FATAL: leg dirs not found under', aridir(), dirs)
        return 2
    off = leg_readout(off_dir)
    on = leg_readout(on_dir)

    def tbl(name, o, n):
        print(f'--- {name} (off -> on) ---')
        for k in ('known', 'mpos', 'mgapP50', 'mgapP95', 'mstuck',
                  'ipos', 'igapP50', 'igapP95', 'istuck', 'spos', 'sstuck'):
            print(f'  {k:8s} {o.get(k, 0):10.1f} -> {n.get(k, 0):10.1f}')
        print(f'  spw i:m:s:o {o.get("_spw")} -> {n.get("_spw")}')
        print(f'  dsp i:m:s:o {o.get("_dsp")} -> {n.get("_dsp")}')
        print(f'  rsw i:m:s:o {o.get("_rsw")} -> {n.get("_rsw")}')

    tbl('BAND WINDOWS', off, on)
    print('--- census belts (whole-run, the tail values) ---')
    for tok in ('isrv', 'rgc', 'mvsrv', 'cadkv', 'cadkvs', 'cadkvsg'):
        print(f'  on {tok}={on.get("_" + tok)} | off {tok}={off.get("_" + tok)}')

    print('--- THE PRE-REGISTERED PER-TYPE MOB GATE ---')
    g1_lim = off['mgapP95'] * 1.10
    g1 = on['mgapP95'] <= g1_lim
    g2 = on['mstuck'] <= off['mstuck']
    print(f"  G1 mgapP95: on {on['mgapP95']:.0f}ms <= off {off['mgapP95']:.0f}"
          f" x 1.10 = {g1_lim:.0f}  -> {'PASS' if g1 else 'FAIL'}")
    print(f"  G2 mstuck:  on {on['mstuck']:.0f} <= off {off['mstuck']:.0f}"
          f"  -> {'PASS' if g2 else 'FAIL'}")
    verdict = 'GATE PASS' if (g1 and g2) else 'GATE FAIL'
    print(f'  {verdict}')
    return 0 if (g1 and g2) else 1


def aridir():
    return sys.argv[1]


def aridir_ok(p):
    return p


if __name__ == '__main__':
    sys.exit(main(aridir()))
