#!/usr/bin/env python3
"""b42 — the javap-exact MNEMONIC-ONLY diff of the compiled CeHooks.class
across two build dirs (the b32/b37 discipline): javap -c -p both, strip the
operands (keep the mnemonics + the method boundaries), unified-diff, count
the hunks. The intended-hunk list is asserted by the caller (the session's
proof battery). Usage: b42_mnemonic.py <old_dir> <new_dir> [dump]"""
import re, subprocess, sys, difflib

JAVA = "/home/z/my-project/work/jdk-25.0.5.1+2/bin/javap"
CLS = "dev.planeta9091.centities.CeHooks"

def mnemonics(out_dir):
    p = subprocess.run([JAVA, "-c", "-p", "-cp", out_dir, CLS],
                       capture_output=True, text=True)
    if p.returncode != 0:
        sys.exit(f"javap failed: {p.stderr[:400]}")
    lines = []
    for ln in p.stdout.splitlines():
        s = ln.strip()
        # keep the method headers + the instruction mnemonics only
        m = re.match(r"^(\s*)(\d+): ([a-z0-9_]+)", s)
        if m:
            lines.append(f"{m.group(1)}{m.group(3)}")
        elif re.match(r"^\s{4}(public|private|protected|static|final|\S)*.*[\(;]", s) and "(" in s:
            lines.append(s.rstrip())
        elif re.match(r"^[\w$]+\(.*\);", s):
            lines.append(s.rstrip())
    return lines

old, new = sys.argv[1], sys.argv[2]
a, b = mnemonics(old), mnemonics(new)
d = list(difflib.unified_diff(a, b, "old", "new", n=2, lineterm=""))
hunks = sum(1 for ln in d if ln.startswith("@@"))
print(f"mnemonic lines old={len(a)} new={len(b)} hunks={hunks}")
if len(sys.argv) > 3 and sys.argv[3] == "dump":
    print("\n".join(d))
else:
    for ln in d[:120]:
        print(ln)
    if len(d) > 120:
        print(f"... ({len(d)} diff lines total)")
