#!/usr/bin/env python3
"""javap-exact caller census: parse a class file's constant pool + Code
attributes, and report WHICH methods reference a target method name.
Usage: callers_exact.py <jar> <class-path> [<target-name> ...]"""
import struct, sys, zipfile

JAR, CLS = sys.argv[1], sys.argv[2]
TARGETS = sys.argv[3:] or ['isPositionEntityTicking']

class Reader:
    def __init__(self, b): self.b, self.o = b, 0
    def u1(self): v = self.b[self.o]; self.o += 1; return v
    def u2(self): v = struct.unpack_from('>H', self.b, self.o)[0]; self.o += 2; return v
    def u4(self): v = struct.unpack_from('>I', self.b, self.o)[0]; self.o += 4; return v
    def take(self, n): v = self.b[self.o:self.o+n]; self.o += n; return v

with zipfile.ZipFile(JAR) as z:
    data = z.read(CLS)

r = Reader(data)
assert r.u4() == 0xCAFEBABE
r.u2(); r.u2()  # minor, major
n = r.u2()
pool = [None]  # 1-indexed
while len(pool) < n:
    tag = r.u1()
    if tag == 1:  # Utf8
        ln = r.u2(); pool.append(('Utf8', r.take(ln).decode('utf-8', 'replace')))
    elif tag == 7: pool.append(('Class', r.u2()))
    elif tag == 9 or tag == 10 or tag == 11:  # Field/Method/InterfaceMethodref
        pool.append(('Ref', r.u2(), r.u2()))
    elif tag == 8: pool.append(('Str', r.u2()))
    elif tag == 3: r.take(4); pool.append(('Int',))
    elif tag == 4: r.take(4); pool.append(('Float',))
    elif tag == 5: r.take(8); pool.append(('Long',)); pool.append(None)
    elif tag == 6: r.take(8); pool.append(('Double',)); pool.append(None)
    elif tag == 12: pool.append(('Nat', r.u2(), r.u2()))  # NameAndType
    elif tag == 15: r.take(3); pool.append(('MH',))
    elif tag == 16: r.u2(); pool.append(('RT',))
    elif tag == 17: r.take(4); pool.append(('Dyn',))
    elif tag == 18: r.take(4); pool.append(('CD',))
    elif tag == 19: pool.append(('Mod', r.u2()))
    elif tag == 20: pool.append(('Pkg', r.u2()))
    else: raise SystemExit(f'unknown tag {tag}')

def utf8(i): return pool[i][1]
def nat(i): nm, d = pool[i][1], pool[i][2]; return utf8(nm), utf8(d)
def ref(i): cls_i, nt_i = pool[i][1], pool[i][2]; cls = utf8(pool[cls_i][1]); return cls, nat(nt_i)

# find target methodref indexes
tgt_refs = set()
for i, e in enumerate(pool):
    if e and e[0] == 'Ref':
        try:
            cls, (nm, d) = ref(i)
            if nm in TARGETS: tgt_refs.add(i)
        except Exception: pass

acc_flags, this_cls = r.u2(), r.u2()
r.u2()  # super
ni = r.u2()
for _ in range(ni): r.u2()
fi = r.u2()
for _ in range(fi):
    r.u2(); r.u2(); r.u2(); at = r.u2()
    for _ in range(at):
        an = r.u2(); alen = r.u4(); r.take(alen)

mi = r.u2()
print(f'== {CLS} methods: {mi}, target refs: {sorted(tgt_refs)}')
for _ in range(mi):
    af, nm_i, d_i = r.u2(), r.u2(), r.u2()
    mname = utf8(nm_i); mdesc = utf8(d_i)
    at = r.u2()
    body_ref_hits = []
    for _ in range(at):
        an = r.u2(); alen = r.u4(); ab = r.take(alen)
        if utf8(an) == 'Code':
            cr = Reader(ab)
            cr.u2(); cr.u2(); clen = cr.u4(); code = cr.take(clen)
            # scan bytecode for ldc/ldc_w/ldc2_w of our refs is unreliable;
            # simpler: the constant pool indexes appear as 2-byte operands.
            # Walk a coarse scan for any u2 == a target ref index.
            for j in range(0, len(code) - 1):
                v = struct.unpack_from('>H', code, j)[0]
                if v in tgt_refs: body_ref_hits.append(v)
    if body_ref_hits:
        uniq = sorted(set(body_ref_hits))
        print(f'  {mname}{mdesc}  -> refs {uniq}')
