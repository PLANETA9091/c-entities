#!/usr/bin/env python3
"""b77 — the bridge-resolution probe (the b76 in-vivo lesson, made
permanent).

The b76 failure class: a ReplaceBody weave whose bridge_desc names a
CONCRETE receiver type while the compiled CeHooks declares `Object` (or
any other divergence) — a valid symbolic reference at javap time, but
UNRESOLVABLE at runtime (NoSuchMethodError inside the woven body, thrown
on every call, swallowed by tick wrappers -> silent output break, the
parity gate the only witness).

THE PROBE: parse EVERY bridge_name/bridge_desc and check_name/check_desc
pair from lib.rs (the weave specs the engine can emit), compile
CeHooks.java against the paper classpath, and require the compiled
CeHooks.class to declare EACH name with the BYTE-EXACT descriptor the
weave will emit. Any missing name or any descriptor mismatch = EXIT 1.

Run: python3 scripts/bridge_resolve_b77.py
"""
import os
import re
import subprocess
import sys

JDK = os.environ.get('B77_JDK', '/home/z/jdk25/bin')
PAPER = os.environ.get('B77_PAPER',
                       '/home/z/my-project/work/server/versions/26.3/paper-26.3.jar')
LIBS = os.environ.get('B77_LIBS', '/home/z/my-project/work/server/libraries/*')
REPO = '/home/z/my-project/work/c-entities'
LIB_RS = f'{REPO}/crates/centities-module/src/lib.rs'
HOOKS = f'{REPO}/crates/centities-module/sources/java/CeHooks.java'
OUT = '/tmp/b77_hooks_classes'


def parse_specs(text):
    """Every (name, desc) the weave engine can emit: ReplaceBody
    bridge_name/bridge_desc + guard check_name/check_desc pairs, in file
    order."""
    pairs = []
    for m in re.finditer(r'(bridge_name|check_name):\s*"([^"]+)"', text):
        name = m.group(2)
        tail = text[m.end():m.end() + 1600]
        dm = re.search(r'(bridge_desc|check_desc):\s*"([^"]+)"', tail)
        if dm:
            pairs.append((name, dm.group(2)))
    return pairs


def compile_hooks():
    os.makedirs(OUT, exist_ok=True)
    r = subprocess.run([f'{JDK}/javac', '--release', '17', '-nowarn', '-cp',
                        f'{PAPER}:{LIBS}', '-d', OUT, HOOKS],
                       capture_output=True, text=True)
    if r.returncode != 0:
        print('JAVAC FAILED:', r.stderr[-2000:])
        sys.exit(1)


def declared_signatures():
    """-> {name: set(descriptor strings)} from javap -s -p (the JVM
    descriptor form, exactly what the weave emits)."""
    r = subprocess.run([f'{JDK}/javap', '-s', '-p', '-cp', OUT,
                        'dev.planeta9091.centities.CeHooks'],
                       capture_output=True, text=True)
    if r.returncode != 0:
        print('JAVAP FAILED:', r.stderr[-2000:])
        sys.exit(1)
    sigs = {}
    cur_name = None
    for line in r.stdout.splitlines():
        m = re.match(r'\s+(?:public |protected |private |static |final |)*'
                     r'[\w \[\]<>,$.]*?\s([\w$<>]+)\(([^)]*)\)\s*(?:throws [\w$.,\s<>]+)?;$',
                     line)
        if m:
            cur_name = m.group(1)
            continue
        m = re.match(r'\s+descriptor:\s*\(([^)]*)\)(\S+);?', line)
        if m and cur_name:
            sigs.setdefault(cur_name, set()).add(f'({m.group(1)}){m.group(2)}')
            cur_name = None
    return sigs


def main():
    with open(LIB_RS) as f:
        specs = parse_specs(f.read())
    if not specs:
        print('BRIDGE-RESOLVE: FAIL — no specs parsed from lib.rs')
        sys.exit(1)
    compile_hooks()
    sigs = declared_signatures()
    fails = []
    print(f'{len(specs)} weave bridges to resolve:')
    for name, desc in specs:
        ok = desc in sigs.get(name, set())
        have = sorted(sigs.get(name, {'<MISSING>'}))
        print(f'  {"OK  " if ok else "FAIL"} {name} {desc}'
              + ('' if ok else f'   declared: {have}'))
        if not ok:
            fails.append(name)
    if fails:
        print('BRIDGE-RESOLVE: FAIL —', ', '.join(fails))
        sys.exit(1)
    print('BRIDGE-RESOLVE: PASS — every woven call site resolves against '
          'the compiled CeHooks byte-exactly')


if __name__ == '__main__':
    main()
