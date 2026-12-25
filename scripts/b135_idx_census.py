#!/usr/bin/env python3
"""b135 idx census: the per-row cost mechanism (queue-173 item 1).

The b134 verdict left the mechanism unnamed: the ST tick_cpu dropped
-18.5% and the worker exec -49% with the SAME rows (r6 26.7M vs 27.0M
applied, tc 17.6M vs 17.9M, trc/tse/wl/wv +-3%), correlated with the
native index working set idx 82680 -> 58491 -> 40075 (IDX_ENTITIES).

This census re-reads the legs' artifacts with ONE lens and answers the
mechanism with numbers:
  1. the per-tick row counts (the hooks@ tokens: tc=, tc2=)
  2. the per-worker cpu (the PGFC per-window cpu deltas per ce-r6-w thread,
     band = measure-open .. BASELINE-DONE — the b130 anchor lesson)
  3. the per-worker faults (the PGF minflt deltas per ce-r6-w thread)
  4. the index working set (idx=entities/cells)
  5. the per-row cost = worker cpu / rows, per leg; the fault-per-row ratio

If the per-row cost tracks the working set (and the per-row faults track
it too), the mechanism = the cache-locality class. If it tracks the
worker-count re-deal (the balance) and NOT the idx, the mechanism = the
join wall (the slowest-worker segment) — the b134 verdict's own shape.

Usage: b135_idx_census.py <leg_dir> [<leg_dir> ...]
"""
import os
import re
import sys

PGF_RE = re.compile(r'\[c-entities\] PGF w=(\d+) n=(\d+) minf=(\d+) '
                    r'majf=(\d+) cpuMs=(\d+) thr=([^:]+):(\d+)/(\d+)/(\d+)(.*)')
PGFC_RE = re.compile(r'\[c-entities\] PGFC w=(\d+) cpuMs=(\d+) thr=(.*)')
SEG_RE = re.compile(r'([^;:]+):(\d+)')
IDX_RE = re.compile(r' idx=(\d+)/(\d+)')
HOOKS_RE = re.compile(r'hooks@T(-?\d+): ')
TC_RE = re.compile(r' tc=(\d+)/(\d+)/(\d+)/(\d+)/(\d+)')
TC2_RE = re.compile(r' tc2=(\d+)/(\d+)')
TS_RE = re.compile(r'\[(\d+):(\d+):(\d+)')


def hms(line):
    m = TS_RE.search(line)
    if not m:
        return None
    return int(m.group(1)) * 3600 + int(m.group(2)) * 60 + int(m.group(3))


def parse_leg(resdir):
    out = {'pgf': [], 'pgfc': [], 'idx': [], 'hooks': [],
           'band_open': None, 'band_done': None}
    sp = os.path.join(resdir, 'server.log')
    if not os.path.exists(sp):
        return None
    for line in open(sp, errors='replace'):
        t = hms(line)
        if 'measure window open' in line:
            out['band_open'] = t
        elif 'BASELINE-DONE' in line:
            out['band_done'] = t
        elif '[c-entities] PGF w=' in line:
            m = PGF_RE.search(line)
            if m:
                segs = [(m.group(6), int(m.group(7)), int(m.group(8)),
                         int(m.group(9)))]
                for seg in m.group(10).split(';'):
                    mm = SEG_RE.match(seg.strip())
                    if mm and not seg.strip().startswith('zero='):
                        segs.append((mm.group(1), int(mm.group(2)), -1,
                                     -1))
                out['pgf'].append({'w': int(m.group(1)), 't': t,
                                   'segs': segs})
        elif '[c-entities] PGFC w=' in line:
            m = PGFC_RE.search(line)
            if m:
                segs = []
                for seg in m.group(3).split(';'):
                    mm = SEG_RE.match(seg.strip())
                    if mm and 'idle' not in seg:
                        segs.append((mm.group(1), int(mm.group(2))))
                out['pgfc'].append({'w': int(m.group(1)), 't': t,
                                    'segs': segs})
        elif 'hooks@' in line:
            mi = IDX_RE.search(line)
            mt = HOOKS_RE.search(line)
            tc = TC_RE.search(line)
            tc2 = TC2_RE.search(line)
            if mi:
                out['idx'].append((int(mi.group(1)), int(mi.group(2))))
            if mt and tc and tc2:
                out['hooks'].append({
                    'tick': int(mt.group(1)),
                    'r6': int(tc.group(1)), 'tickN': int(tc.group(2)),
                    'send': int(tc.group(3)), 'lanes': int(tc.group(4)),
                    'err': int(tc.group(5)),
                    'trans': int(tc2.group(1))})
    return out


def band(leg, lines):
    o, d = leg['band_open'], leg['band_done']
    if o is None and d is None:
        return lines
    out = []
    for ln in lines:
        t = ln.get('t')
        if o is not None and t is not None and t < o:
            continue
        if d is not None and t is not None and t > d + 0.5:
            continue
        out.append(ln)
    return out


def mean_of(series):
    """series = [(w, v)] — the values are ALREADY per-window deltas (the
    sampler diffs the /proc counters internally); the mean IS the read.
    The negative/nonsense windows (the restart) are dropped."""
    vals = [v for _w, v in series if 0 <= v <= 4000]
    if not vals:
        return 0.0, 0
    vals.sort()
    return sum(vals) / len(vals), vals[len(vals) // 2]


def summarize(name, leg):
    pgfc = band(leg, leg['pgfc'])
    pgf = band(leg, leg['pgf'])
    idx_last = leg['idx'][-1] if leg['idx'] else (0, 0)
    print(f'--- {name} ---')
    print(f'idx working set: entities={idx_last[0]} cells={idx_last[1]} '
          f'(witness lines: {len(leg["idx"])})')
    print(f'band: open={leg["band_open"]} done={leg["band_done"]} '
          f'pgfc_windows={len(pgfc)} pgf_windows={len(pgf)}')
    # per-worker cpu from PGFC (the cumulative cpu per thread per window)
    series = {}
    for ln in pgfc:
        for (thr, cpu) in ln['segs']:
            if thr.startswith('ce-r6-w') or thr == 'Server thread':
                series.setdefault(thr, []).append((ln['w'], cpu))
    stats = []
    for thr, s in sorted(series.items()):
        mean, p50 = mean_of(s)
        if mean > 0 or p50 > 0:
            stats.append((thr, mean, p50))
    if stats:
        print('band per-window cpu (ms/2s):')
        wk = [s for s in stats if s[0].startswith('ce-r6-w')]
        for thr, mean, p50 in stats:
            print(f'  {thr}: mean={mean:.0f} p50={p50}')
        if wk:
            means = [m for _, m, _ in wk]
            print(f'  worker skew={max(means) / max(1, min(means)):.2f}x '
                  f'total={sum(means):.0f}ms/2s')
    # per-worker faults from PGF (minflt cumulative)
    fseries = {}
    for ln in pgf:
        for (thr, mf, _mj, _c) in ln['segs']:
            if thr.startswith('ce-r6-w'):
                fseries.setdefault(thr, []).append((ln['w'], mf))
    for thr, s in sorted(fseries.items()):
        mean, _p50 = mean_of(s)
        if mean > 0:
            print(f'  {thr} minflt/2s mean={mean:.0f}')
    return idx_last, len(pgfc), stats


def main():
    names = {
        'b133flight_census': 'b133 W=3 census',
        'b134flight_census': 'b134 W=4 census',
        'b134flight_flip': 'b134 W=4 flip',
    }
    legs = []
    for p in sys.argv[1:]:
        name = None
        for k, v in names.items():
            if k in p:
                name = v
        for arm in ('on', 'off'):
            for layout in (
                    os.path.join(p, 'bench', f'abp-r1-mixed-200k-{arm}',
                                 'results'),
                    os.path.join(p, f'abp-r1-mixed-200k-{arm}', 'results')):
                if os.path.exists(layout):
                    leg = parse_leg(layout)
                    if leg:
                        legs.append((f'{name or os.path.basename(p)} [{arm}]',
                                     leg))
                    break
    for name, leg in legs:
        if '[off]' in name:
            continue
        idx_last, nw, stats = summarize(name, leg)
        hooks = leg['hooks']
        row = {'name': name, 'idx': idx_last[0], 'cells': idx_last[1]}
        if len(hooks) >= 2:
            first, last = hooks[0], hooks[-1]
            ticks = max(1, last['tick'] - first['tick'])
            row['rows_tick'] = ((last['r6'] + last['tickN'] + last['send']
                                 + last['lanes'])
                                - (first['r6'] + first['tickN']
                                   + first['send'] + first['lanes'])) / ticks
            row['trans_tick'] = (last['trans'] - first['trans']) / ticks
        wk = [m for t, m, _ in stats if t.startswith('ce-r6-w')]
        row['wcpu'] = sum(wk) if wk else 0
        row['skew'] = (max(wk) / min(wk) if wk and min(wk) > 0 else 0)
        globals().setdefault('ROWS', []).append(row)
    print('--- THE MECHANISM TABLE (the ON legs) ---')
    print(f'{"leg":28s} {"idx":>7s} {"rows/t":>8s} {"trans/t":>8s} '
          f'{"wkCPU/2s":>9s} {"skew":>6s} {"us/row":>8s}')
    for r in globals().get('ROWS', []):
        us_row = (r['wcpu'] * 1000 / r['rows_tick']
                  if r.get('rows_tick') and r['wcpu'] else 0)
        print(f"{r['name']:28s} {r['idx']:7d} {r.get('rows_tick', 0):8.0f} "
              f"{r.get('trans_tick', 0):8.0f} {r['wcpu']:9.0f} "
              f"{r['skew']:6.2f} {us_row:8.1f}")


if __name__ == '__main__':
    main()
