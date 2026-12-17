#!/usr/bin/env python3
"""b76 — the operand-aware per-method javap diff (the b74 shape, recreated).

Compiles the OLD (git HEAD) and the NEW (working tree) CeHooks.java against
the same paper jar + libraries classpath, javap -c -p both, and diffs the
per-method instruction streams with the b74 normalization:
  - the constant-pool indices (#NNN) stripped;
  - the CP-resolution comments (// ...) stripped;
  - ldc vs ldc_w unified (the byte widths ride the pool growth);
  - the branch targets and the table operands normalized to '#';
  - the line-number / exception tables ignored (the ranges ride offsets).
Reports IDENTICAL / CHANGED / ADDED / REMOVED per method. The battery
verdict: 0 ADDED / 0 REMOVED except the DECLARED additions (canSee$), and
every CHANGED method accounted.
"""
import re
import subprocess
import sys
import os
import tempfile

JDK = __import__('os').environ.get('PM_JDK', '/tmp/my-project/work/jdk-25/bin')
PAPER = __import__('os').environ.get('PM_PAPER', '/tmp/my-project/work/paperboot/versions/26.3/paper-26.3.jar')
LIBS = __import__('os').environ.get('PM_LIBS', '/tmp/my-project/work/paperboot/libraries/*')
SRC = __import__('os').environ.get('PM_SRC', '/home/z/my-project/c-entities/crates/centities-module/sources/java/CeHooks.java')

METHOD_RE = re.compile(r'^  (?:public |protected |private |static |final |synchronized |abstract |native |)*'
                       r'[\w \[\]<>,$.]*?\s([\w$<>]+)\(([^)]*)\)\s*(?:throws [\w$.,\s<>]+)?;$')


def compile_tree(src_path, out_dir):
    os.makedirs(out_dir, exist_ok=True)
    # the recursive libraries walk (the build.rs shape): fastutil/bukkit
    # live in nested dirs, the flat glob misses them.
    import glob as _g
    jars = [PAPER] + sorted(_g.glob(LIBS + '/**/*.jar', recursive=True))
    cp = ':'.join(jars)
    r = subprocess.run([f'{JDK}/javac', '--release', '17', '-nowarn', '-cp',
                        cp, '-d', out_dir, src_path],
                       capture_output=True, text=True)
    if r.returncode != 0:
        print('JAVAC FAILED:', r.stderr[-2000:])
        sys.exit(1)
    return out_dir


def javap(classes_dir):
    r = subprocess.run([f'{JDK}/javap', '-c', '-p', '-cp', classes_dir,
                        'dev.planeta9091.centities.CeHooks'],
                       capture_output=True, text=True)
    if r.returncode != 0:
        print('JAVAP FAILED:', r.stderr[-2000:])
        sys.exit(1)
    return r.stdout


def parse_methods(text):
    """-> {signature: op-stream-string}; also returns the native list.
    The static initializer is captured as <clinit> (javap prints it as
    `static {};` — the property reads land there, the b74 ledger counted
    them too)."""
    methods = {}
    natives = []
    cur = None
    body = []
    in_codes = 0
    for line in text.splitlines():
        if line.startswith('  static {};'):
            if cur is not None:
                methods[cur] = '\n'.join(body)
            cur = '<clinit>'
            body = []
            in_codes = 0
            continue
        m = METHOD_RE.match(line)
        if m and not line.startswith('    '):
            if cur is not None:
                methods[cur] = '\n'.join(body)
            cur = f'{m.group(1)}({m.group(2)})'
            body = []
            in_codes = 0
            if ' native ' in line or line.strip().startswith('native'):
                natives.append(cur)
            continue
        if cur is None:
            continue
        if re.match(r'^    (static \{|})', line):
            continue
        if line.strip().startswith('Code:'):
            in_codes = 1
            continue
        if in_codes:
            if 'LineNumberTable' in line or 'LocalVariableTable' in line:
                in_codes = 0
                continue
            s = line.strip()
            if not s or s.startswith('descriptor') or s.startswith('flags'):
                continue
            body.append(normalize(s))
    if cur is not None:
        methods[cur] = '\n'.join(body)
    return methods, natives


def normalize(opline):
    # strip the CP comment
    opline = opline.split('//')[0].strip()
    # unify the wide forms
    opline = re.sub(r'^ldc_w\b', 'ldc', opline)
    opline = re.sub(r'goto_w', 'goto', opline)
    opline = re.sub(r'jsr_w', 'jsr', opline)
    # strip CP indices
    opline = re.sub(r'#\d+', '#', opline)
    # normalize branch targets / table indices / iinc consts
    opline = re.sub(r'\s-?\d+(,|-?\d+)*$', ' T', opline)
    # strip any trailing numeric operand (the invokestatic varargs count etc.)
    opline = re.sub(r'\s\d+$', ' T', opline)
    return opline


def main():
    with tempfile.TemporaryDirectory() as td:
        old_src = os.path.join(td, 'CeHooks.java')
        os.makedirs(os.path.dirname(old_src), exist_ok=True)
        head = subprocess.run(
            ['git', '-C', __import__('os').environ.get('PM_REPO', '/home/z/my-project/c-entities'), 'show',
             'HEAD:crates/centities-module/sources/java/CeHooks.java'],
            capture_output=True, text=True)
        assert head.returncode == 0, head.stderr
        with open(old_src, 'w') as f:
            f.write(head.stdout)

        old_dir = compile_tree(old_src, os.path.join(td, 'old'))
        new_dir = compile_tree(SRC, os.path.join(td, 'new'))

        old_methods, old_natives = parse_methods(javap(old_dir))
        new_methods, new_natives = parse_methods(javap(new_dir))

        # the JNI-wire guard: the native declarations byte-identical
        if old_natives == new_natives:
            print(f'JNI-WIRE GUARD: native declarations {len(old_natives)}='
                  f'{len(new_natives)} byte-identical, no new natives')
        else:
            print('JNI-WIRE GUARD FAILED: the native lists differ')
            print('  old:', old_natives)
            print('  new:', new_natives)
            sys.exit(1)

        ident, changed, added, removed = [], [], [], []
        for k in new_methods:
            if k not in old_methods:
                added.append(k)
            elif new_methods[k] != old_methods[k]:
                changed.append(k)
        for k in old_methods:
            if k not in new_methods:
                removed.append(k)
        for k in new_methods:
            if k not in changed and k not in added:
                ident.append(k)

        print(f'PERMETHOD javap diff (normalized op streams): '
              f'{len(ident)} IDENTICAL / {len(changed)} CHANGED / '
              f'{len(added)} ADDED / {len(removed)} REMOVED')
        if added:
            print('  ADDED:', ', '.join(added))
        if removed:
            print('  REMOVED:', ', '.join(removed))
        for k in changed:
            print(f'  CHANGED: {k}')
        sys.exit(0)


if __name__ == '__main__':
    main()
