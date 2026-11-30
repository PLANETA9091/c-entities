#!/usr/bin/env python3
"""A/B two ab-paired job logs: parse the AB-PAIRED judge tables, print the
paired delta. Usage: ab_compare.py <base_log> <a_log> <base_tag> <a_tag>
Rows: scenario, med-off, med-on, ratio, verdict (+ pop line for despawn).
The A/B delta: the ON-leg change (base -> a), since the OFF legs are the
same vanilla world measured on a different runner (cross-flight OFF shifts
are the known +-10-25% runner family noise — read in-pair, never alone)."""
import re
import sys

ROW = re.compile(
    # NOTE: a 16-char scenario name (mobs-despawn-10k) consumes the whole
    # column — the bracket follows with NO whitespace.
    r'^(?P<sc>[a-z0-9-]+)\s*(?P<off>\[[\d., ]+\])\s+(?P<on>\[[\d., ]+\])\s+'
    r'(?P<mo>[\d.]+)\s+(?P<mn>[\d.]+)\s+(?P<ratio>[\d.]+)\s+'
    r'(?P<verdict>PASS|FAIL(?:\(missing\))?)(?P<pop>.*)$')
POP = re.compile(r'pop off=(-?\d+) on=(-?\d+) delta=(-?\d+) (OK|POP-FAIL)')


def parse(path):
    table, gate, pops = {}, None, {}
    with open(path, errors='ignore') as f:
        for line in f:
            line = line.replace('\r', '')
            # GitHub Actions job logs carry an ISO timestamp prefix
            line = re.sub(r'^\d{4}-\d{2}-\d{2}T[\d:.]+Z\s+', '', line)
            m = ROW.match(line.strip())
            if m:
                d = m.groupdict()
                table[d['sc']] = d
                pm = POP.search(d['pop'])
                if pm:
                    pops[d['sc']] = pm.groups()
            g = re.search(r'AB-PAIRED-GATE: (PASS|FAIL:.+)', line)
            if g:
                gate = g.group(1)
            if 'FATAL: ppPorts' in line:
                gate = (gate or '') + ' PP-BELT-FAIL'
    return table, gate, pops


def show(tag, t, gate, pops):
    print(f'--- {tag} (gate: {gate}) ---')
    for sc, d in t.items():
        pop = ''
        if sc in pops:
            po, pn, dl, ok = pops[sc]
            pop = f'  pop {po}/{pn} d={dl} {ok}'
        print(f"{sc:<20} {d['mo']:>8} {d['mn']:>8} {d['ratio']:>7} {d['verdict']}{pop}")


def main():
    b, a, bt, at = sys.argv[1], sys.argv[2], sys.argv[3], sys.argv[4]
    tb, gb, pb = parse(b)
    ta, ga, pa = parse(a)
    show(bt, tb, gb, pb)
    show(at, ta, ga, pa)
    print(f'--- A/B {at} vs {bt}: the ON-leg delta (in-pair each flight) ---')
    print(f"{'scenario':<20}{'base off/on':>16}{'a off/on':>16}"
          f"{'base r':>9}{'a r':>8}{'dON%':>8}{'dRATIO':>9}")
    for sc in sorted(ta):
        if sc not in tb:
            print(f'{sc:<20} (no base row)')
            continue
        b_, a_ = tb[sc], ta[sc]
        bon, aon = float(b_['mn']), float(a_['mn'])
        don = (aon - bon) / bon * 100 if bon else float('nan')
        dr = float(a_['ratio']) - float(b_['ratio'])
        print(f"{sc:<20}{float(b_['mo']):>8.2f}{bon:>8.2f}"
              f"{float(a_['mo']):>8.2f}{aon:>8.2f}"
              f"{float(b_['ratio']):>9.3f}{float(a_['ratio']):>8.3f}"
              f"{don:>+8.1f}{dr:>+9.3f}")


main()
