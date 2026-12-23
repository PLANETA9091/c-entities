#!/usr/bin/env python3
"""b122 THE DRAIN RING PACK — the surgical patch of CeHooks.java.

The pack: the ring's five parallel arrays (RV_TE/RV_CH/RV_EN Object[] +
RV_VER byte[] + TC_ROUTE byte[]) collapse to ONE stride-3 ref array
(RVX_OBJ: [3i]=te, [3i+1]=chunk, [3i+2]=ent) + ONE flags byte per row
(RVX_FLAGS: verdict bits 0-1, route bits 2-3). RV_SID/TC_PVER stay
verbatim. Kill switch CE_DRNPACK=0 = the exact pre-b122 layout. Every
site branches on the clinit-final flag (the JIT folds it — the
SP_MEMO_SCHEME precedent). Belt drnp=ok/off (the passive state witness).
"""
import re
import sys

P = 'crates/centities-module/sources/java/CeHooks.java'
src = open(P).read()
n0 = len(src)


def sub1(old, new, tag):
    global src
    assert old in src, f"ANCHOR MISSING: {tag}"
    assert src.count(old) == 1, f"ANCHOR NOT UNIQUE: {tag} ({src.count(old)})"
    src = src.replace(old, new, 1)
    print(f"ok: {tag}")


# E1: the declarations after RV_SKIP/RV_APPLY/RV_RETRY
sub1(
    "    public static final int RV_SKIP = 0, RV_APPLY = 1, RV_RETRY = 2;\n",
    """    public static final int RV_SKIP = 0, RV_APPLY = 1, RV_RETRY = 2;

    // b122 THE DRAIN RING PACK: the ring's five parallel arrays paid five
    // cache lines per row per drain visit (RV_TE/RV_CH/RV_EN Object[] +
    // RV_VER byte[] + TC_ROUTE byte[] — the measure-window sub-decomposition
    // census scripts/b122_selfs_census.py on the #264 era window: rvDrainApply
    // self 263 samples = the apply loop's 7-array scatter over ~30.3k APPLY
    // rows/tick). The pack: ONE stride-3 ref array RVX_OBJ ([3i]=te,
    // [3i+1]=chunk, [3i+2]=ent — the three refs land in 1-2 cache lines) +
    // ONE flags byte RVX_FLAGS (verdict bits 0-1 = the RV_SKIP/RV_APPLY/
    // RV_RETRY truth, route bits 2-3 = the b108 commit route — the worker
    // OVERWRITES the byte at APPLY: one store replaces the old ver+route
    // pair). RV_SID/TC_PVER stay verbatim (the enq's sid store, the lanes'
    // packed verdicts). The drain per-row loads: 6 array lines -> 4 (flags +
    // sid + the sequential refs); the worker's APPLY stores: 4 -> 3. Kill
    // switch CE_DRNPACK=0 = the exact pre-b122 layout (the classic arrays,
    // the classic sites — every branch folds at the JIT: the flag is a
    // clinit-final read once, the SP_MEMO_SCHEME precedent). Belt
    // drnp=ok/off — a passive state witness (no counters move: the r6=/tc=
    // invariants must hold on BOTH shapes — the 1:1 fast+tick+send+lanes ==
    // rvApplied contract is the form's correctness gate, unchanged).
    public static final boolean CE_DRNPACK =
            !"0".equals(System.getenv("CE_DRNPACK"));
    private static Object[][] RVX_OBJ;      // per worker: stride-3 refs
    private static byte[][] RVX_FLAGS;      // per worker: verdict|route pack
""",
    "E1 declarations")

# E2: rvEnsure — the alloc branch
sub1(
    """            Thread[] ws = new Thread[n];
            RV_DONE = new java.util.concurrent.atomic.AtomicInteger(0);
            RV_TICK_THREAD = Thread.currentThread();
            for (int w = 0; w < n; w++) {
                final int ww = w;
                final int cap = 65536;
                sids[w] = new int[cap];
                ens[w] = new Object[cap];
                tes[w] = new Object[cap];
                chs[w] = new Object[cap];
                vers[w] = new byte[cap];
""",
    """            Thread[] ws = new Thread[n];
            RV_DONE = new java.util.concurrent.atomic.AtomicInteger(0);
            RV_TICK_THREAD = Thread.currentThread();
            // b122: the packed shape allocates RVX_OBJ (stride 3) +
            // RVX_FLAGS and leaves the classic trio null; the classic
            // shape allocates exactly the pre-b122 arrays.
            Object[][] xo = CE_DRNPACK ? new Object[n][] : null;
            byte[][] fl = CE_DRNPACK ? new byte[n][] : null;
            for (int w = 0; w < n; w++) {
                final int ww = w;
                final int cap = 65536;
                sids[w] = new int[cap];
                if (CE_DRNPACK) {
                    xo[w] = new Object[cap * 3];
                    fl[w] = new byte[cap];
                } else {
                    ens[w] = new Object[cap];
                    tes[w] = new Object[cap];
                    chs[w] = new Object[cap];
                    vers[w] = new byte[cap];
                }
""",
    "E2 rvEnsure loop")

sub1(
    """            RV_SID = sids; RV_EN = ens; RV_TE = tes; RV_CH = chs;
            RV_VER = vers; RV_CNT = cnts;""",
    """            RV_SID = sids;
            if (CE_DRNPACK) {
                RVX_OBJ = xo;
                RVX_FLAGS = fl;
            } else {
                RV_EN = ens; RV_TE = tes; RV_CH = chs;
                RV_VER = vers;
            }
            RV_CNT = cnts;""",
    "E2b rvEnsure assigns")

# E2c: TC_ROUTE alloc — classic only (the flags carry the route under DRNP)
sub1(
    """            TC_ROUTE = new byte[n][];
            TC_PVER = new int[n][];
            for (int w = 0; w < n; w++) {
                TC_ROUTE[w] = new byte[65536];
                TC_PVER[w] = new int[65536];
            }""",
    """            TC_ROUTE = CE_DRNPACK ? null : new byte[n][];
            TC_PVER = new int[n][];
            for (int w = 0; w < n; w++) {
                if (!CE_DRNPACK) TC_ROUTE[w] = new byte[65536];
                TC_PVER[w] = new int[65536];
            }""",
    "E2c TC_ROUTE alloc")

# E3: rvEnq — the grow
sub1(
    """        if (i + 1 > RV_SID[w].length) {
            int nc = RV_SID[w].length * 2;
            int[] ns = new int[nc];
            System.arraycopy(RV_SID[w], 0, ns, 0, RV_SID[w].length);
            RV_SID[w] = ns;
            Object[] ne = new Object[nc];
            System.arraycopy(RV_EN[w], 0, ne, 0, RV_EN[w].length);
            RV_EN[w] = ne;
            Object[] nt = new Object[nc];
            System.arraycopy(RV_TE[w], 0, nt, 0, RV_TE[w].length);
            RV_TE[w] = nt;
            Object[] nh = new Object[nc];
            System.arraycopy(RV_CH[w], 0, nh, 0, RV_CH[w].length);
            RV_CH[w] = nh;
            byte[] nv = new byte[nc];
            System.arraycopy(RV_VER[w], 0, nv, 0, RV_VER[w].length);
            RV_VER[w] = nv;
""",
    """        int capNow = CE_DRNPACK ? RVX_FLAGS[w].length : RV_SID[w].length;
        if (i + 1 > capNow) {
            int nc = capNow * 2;
            int[] ns = new int[nc];
            System.arraycopy(RV_SID[w], 0, ns, 0, RV_SID[w].length);
            RV_SID[w] = ns;
            if (CE_DRNPACK) {
                Object[] no = new Object[nc * 3];
                System.arraycopy(RVX_OBJ[w], 0, no, 0, RVX_OBJ[w].length);
                RVX_OBJ[w] = no;
                byte[] nf = new byte[nc];
                System.arraycopy(RVX_FLAGS[w], 0, nf, 0, RVX_FLAGS[w].length);
                RVX_FLAGS[w] = nf;
            } else {
                Object[] ne = new Object[nc];
                System.arraycopy(RV_EN[w], 0, ne, 0, RV_EN[w].length);
                RV_EN[w] = ne;
                Object[] nt = new Object[nc];
                System.arraycopy(RV_TE[w], 0, nt, 0, RV_TE[w].length);
                RV_TE[w] = nt;
                Object[] nh = new Object[nc];
                System.arraycopy(RV_CH[w], 0, nh, 0, RV_CH[w].length);
                RV_CH[w] = nh;
                byte[] nv = new byte[nc];
                System.arraycopy(RV_VER[w], 0, nv, 0, RV_VER[w].length);
                RV_VER[w] = nv;
            }
""",
    "E3 rvEnq grow")

# E3b: rvEnq writes
sub1(
    """        RV_SID[w][i] = sid;
        RV_EN[w][i] = ent;
        RV_VER[w][i] = RV_SKIP; // the default; the worker stamps the truth
        RV_CNT[w] = i + 1;
        rvEnqCount++;""",
    """        RV_SID[w][i] = sid;
        if (CE_DRNPACK) {
            RVX_OBJ[w][3 * i + 2] = ent;
            RVX_FLAGS[w][i] = RV_SKIP; // the default; the worker stamps
        } else {
            RV_EN[w][i] = ent;
            RV_VER[w][i] = RV_SKIP; // the default; the worker stamps the truth
        }
        RV_CNT[w] = i + 1;
        rvEnqCount++;""",
    "E3b rvEnq writes")

# E4: the worker loop head
sub1(
    """            int[] sids = RV_SID[w];
            Object[] ens = RV_EN[w];
            Object[] tes = RV_TE[w];
            Object[] chs = RV_CH[w];
            byte[] vs = RV_VER[w];
            int n = RV_CNT[w];""",
    """            int[] sids = RV_SID[w];
            Object[] ens = CE_DRNPACK ? null : RV_EN[w];
            Object[] tes = CE_DRNPACK ? null : RV_TE[w];
            Object[] chs = CE_DRNPACK ? null : RV_CH[w];
            byte[] vs = CE_DRNPACK ? null : RV_VER[w];
            Object[] xo = CE_DRNPACK ? RVX_OBJ[w] : null;
            byte[] flg = CE_DRNPACK ? RVX_FLAGS[w] : null;
            int n = RV_CNT[w];""",
    "E4 worker loop head")

sub1(
    """                    int sid = sids[i];
                    net.minecraft.world.entity.Entity ent =
                            (net.minecraft.world.entity.Entity) ens[i];
                    // the cached path (the exact arm; ttlFuse rides the""",
    """                    int sid = sids[i];
                    net.minecraft.world.entity.Entity ent =
                            (net.minecraft.world.entity.Entity)
                                    (CE_DRNPACK ? xo[3 * i + 2] : ens[i]);
                    // the cached path (the exact arm; ttlFuse rides the""",
    "E4b worker row ent read")

# E5: the worker APPLY stores
sub1(
    """                    if (CE_TLANE && TC_ARM) {
                        TC_ROUTE[w][i] = (byte) tcWorkerRoute(w, i, ent, te, chunk);
                    }
                    tes[i] = te;
                    chs[i] = chunk;
                    vs[i] = RV_APPLY;""",
    """                    if (CE_DRNPACK) {
                        int rt = 0;
                        if (CE_TLANE && TC_ARM) {
                            rt = tcWorkerRoute(w, i, ent, te, chunk);
                        }
                        xo[3 * i] = te;
                        xo[3 * i + 1] = chunk;
                        // one byte store replaces the old ver+route pair;
                        // !TC_ARM keeps route bits 0 — the drain's
                        // !TC_ARM ternary serves route 1 exactly as the
                        // classic shape does.
                        flg[i] = (byte) ((rt << 2) | RV_APPLY);
                    } else {
                        if (CE_TLANE && TC_ARM) {
                            TC_ROUTE[w][i] = (byte) tcWorkerRoute(w, i, ent, te, chunk);
                        }
                        tes[i] = te;
                        chs[i] = chunk;
                        vs[i] = RV_APPLY;
                    }""",
    "E5 worker APPLY stores")

# E6: the worker RETRY
sub1(
    """                    vs[i] = RV_RETRY;""",
    """                    if (CE_DRNPACK) {
                        flg[i] = RV_RETRY;
                    } else {
                        vs[i] = RV_RETRY;
                    }""",
    "E6 worker RETRY")

# E7: the drain — the loop head + the row reads
sub1(
    """            Object[] tes = RV_TE[w];
            Object[] chs = RV_CH[w];
            byte[] vs = RV_VER[w];
            int[] sids = RV_SID[w];
            Object[] ens = RV_EN[w];
            int c = RV_CNT[w];
            for (int i = 0; i < c; i++) {
                byte v = vs[i];
                if (v == RV_APPLY) {
                    applyDelta++;""",
    """            Object[] tes = CE_DRNPACK ? null : RV_TE[w];
            Object[] chs = CE_DRNPACK ? null : RV_CH[w];
            byte[] vs = CE_DRNPACK ? null : RV_VER[w];
            int[] sids = RV_SID[w];
            Object[] ens = CE_DRNPACK ? null : RV_EN[w];
            Object[] xo = CE_DRNPACK ? RVX_OBJ[w] : null;
            byte[] flg = CE_DRNPACK ? RVX_FLAGS[w] : null;
            int c = RV_CNT[w];
            for (int i = 0; i < c; i++) {
                byte fv = CE_DRNPACK ? flg[i] : vs[i];
                byte v = CE_DRNPACK ? (byte) (fv & 3) : fv;
                if (v == RV_APPLY) {
                    applyDelta++;""",
    "E7 drain loop head")

sub1(
    """                    int sid = sids[i];
                    Object te = tes[i];
                    Object ent = ens[i];
                    Object chunk = chs[i];
                    final int route = (CE_TLANE && TC_ARM)
                            ? TC_ROUTE[w][i] : 1;""",
    """                    int sid = sids[i];
                    Object te = CE_DRNPACK ? xo[3 * i] : tes[i];
                    Object ent = CE_DRNPACK ? xo[3 * i + 2] : ens[i];
                    Object chunk = CE_DRNPACK ? xo[3 * i + 1] : chs[i];
                    final int route = (CE_TLANE && TC_ARM)
                            ? (CE_DRNPACK ? (fv >>> 2) & 3 : TC_ROUTE[w][i])
                            : 1;""",
    "E7b drain row reads")

# E8: the belt witness — append drnp= right after the r6= token
sub1(
    """                + " r6=" + rvEnqTotal + "/" + rvSkip + "/" + rvApplied + "/" + rvErr
                + (rvErr > 0 ? "/BAD" : (RV_N > 0 ? "/ok" : "/off"))""",
    """                + " r6=" + rvEnqTotal + "/" + rvSkip + "/" + rvApplied + "/" + rvErr
                + (rvErr > 0 ? "/BAD" : (RV_N > 0 ? "/ok" : "/off"))
                // b122: the ring-pack state witness (passive — no counters;
                // the r6=/tc= invariants hold on both shapes).
                + " drnp=" + (CE_DRNPACK ? "ok" : "off")""",
    "E8 belt drnp witness")

open(P, 'w').write(src)
print(f"patched: {n0} -> {len(src)} bytes")
