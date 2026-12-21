//! Native descriptor parity (doc 21 regression guard).
//!
//! The e2e caught it the hard way: RegisterNatives is all-or-nothing, so a
//! single mismatched descriptor (queryNative2 was registered with a stale
//! `[J` out-param) fails the WHOLE arm sequence -> the module silently
//! stays vanilla. This test parses the compiled CeHooks.class and asserts
//! the native-method set equals the Rust-registered table EXACTLY — a
//! mismatch now fails in `cargo test` instead of in CI boot.

use std::collections::BTreeSet;

/// The Rust side of the contract: (name, descriptor) pairs passed to
/// RegisterNatives in crates/centities-module/src/lib.rs::register_natives.
/// KEEP IN SYNC — the test fails on any drift from either direction.
fn rust_registered() -> BTreeSet<(&'static str, &'static str)> {
    let mut s = BTreeSet::new();
    // PARITY ORDER (doc 36b): b68 — the query natives carry the pending
    // batch as the 2 PACKED arrays (the 4-long id row + the 11-double float
    // row; the sy/seq stamps live inside the packed id row).
    s.insert(("queryNative", "(IDDDDDD[JI[J[D)I"));
    s.insert(("queryNative2", "(IDDDDDDI[J[D)I"));
    s.insert(("nativeSetOutBuffer", "(Ljava/nio/ByteBuffer;)I"));
    // L12: the flush carries the push-state extension + the delta batch
    // b68: the batch wire = (n, packedIds[J], packedBoxes[D], dbn, dbIds, dbDv)
    s.insert(("nativeFlush", "(I[J[DI[J[D)V"));
    // L50: + realNcol — the REAL numCollisions field the cap replay reads
    // ADDENDUM-18e: + diag — the KPI per-candidate intersect dump flag
    s.insert(("nativePush", "(IIIIIIIIII)J"));
    s.insert(("nativePushNcol", "(II)I"));
    // L53-diag: the marginExtra sample's Rust side — the INDEX box of
    // (world, id) into a double[6] (CE_FQ_IBOX=1; read-only, never creates
    // the state).
    s.insert(("nativeIndexBox", "(IJ[D)I"));
    s.insert(("nativeBoxDirect", "(JIDDDDDD)V"));
    s.insert(("nativeRemoveDirect", "(J)V"));
    s.insert(("nativeReset", "()V"));
    // B22 (doc 67): + the fast-row lane (fastN, frKey, frPd).
    // B31: + fdSnap — the fd-same probe-generation gate.
    // b114: + the NATIVE APPLIER wire — the refs (Object[] erasures), the
    // mirror/marker arrays, the out/work lists, the flags, the Class pins.
    // The descriptor and the Java declaration moved in the SAME commit
    // (the b87 wire-gap lesson).
    s.insert(("nativeItemTick", "(II[J[I[DI[I[D[I[D[I[II[J[II[Ljava/lang/Object;[Ljava/lang/Object;[B[F[B[I[I[I[IILjava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)I"));
    // B21: the kernel verdict walk — the walk-verdict precompute (doc 66).
    // b87: + the trailing I — the diet flag (the lib.rs RegisterNatives
    // descriptor and the Java declaration both grew it in the b87 fix;
    // this pinned table drifted — the e2e red since a3508f65 named it).
    s.insert(("nativeWalkPrep", "(I[J[I[I[IIIIIIII[I[II)I"));
    // WAVE15.1 (b32): the native quiet sweep — the cohort's body on the
    // rayon pool; the report list feeds the Java tail.
    s.insert(("nativeQuietSweep", "([Lnet/minecraft/world/entity/Entity;[J[F[I[ILjava/lang/Class;Ljava/lang/Class;[I[II)I"));
    // WAVE15.1 (b42): the native tracker batch — the L174 pass's quiet
    // bump + the bulk arm on the rayon pool (s22 in ALLOC_SITE, the table
    // grew 22->23 in the same commit as the Java allocLine reader).
    // b89b: the two block summaries (liveNz/sitNz) became the ONE compact
    // live-slot int list (TB_OUT[8] = the count) — the descriptor and the
    // Java declaration moved in the SAME commit (the b87 wire-gap lesson).
    s.insert(("nativeTrackerBatch", "([J[J[J[J[Lnet/minecraft/world/entity/Entity;Ljava/lang/Class;[I[J[II)I"));
    // i0-b v3: the in-process merge scan (one crossing per scan at the
    // loop B's timing; the candidates fill in the vanilla order)
    s.insert(("nativeMergeScan", "(IDDDDDJ[J)I"));
    s.insert(("nativeItemInvalidate", "(II[I[I[I)V"));
    // b95: the ACTIVATION QUERY SERVE — the push! registration rides lib.rs
    // with the descriptor (IDDDDDD[J)I; the TABLE ROW MISSED the b95 commit
    // (the grow-both-sides rule — the b87 wire-gap lesson). Every push after
    // b95 rode [skip ci], so the drift stayed dormant until the first
    // non-skip push (the b103-fix) surfaced it on the module CI: 28 java
    // natives vs 27 table rows — the b95-re-priced R5-deep rung shipped its
    // code, its alloc-site row and its push! arm, but not this row.
    s.insert(("nativeActivationScan", "(IDDDDDD[J)I"));
    // L112/L114: the leak-probe counters ([live,total,peak,s0..s22,32
    // size-buckets,idx entities/cells,badB]) — the hooks stats line reads
    // them once per stats print; a no-op for the runtime paths.
    s.insert(("nativeAllocStats", "([J)I"));
    // L22a: the native goal engine
    s.insert(("nativeMobAiFloor", "([I[I)I"));
    // N3-N1 phase-2a: the resolved despawn config table (doc 61)
    s.insert(("nativeDespawnCfg", "(III[D[I)Z"));
    // doc-41 L101: the per-mob serve ledger (CE_MOB_LEDGER) arm+drain
    s.insert(("nativeMobLedgerTake", "(I)[J"));
    // L89: the gate ledger — per-class canUse census read+reset
    s.insert(("nativeGlTake", "(I)[I"));
    // N2-M0: the wholesale native-mob wire (mobcore.rs — MobBatch shim)
    s.insert(("nativeMobInit", "(J)V"));
    s.insert(("nativeMobReset", "()V"));
    s.insert(("nativeMobAdd", "(IIJDDDI)I"));
    s.insert(("nativeMobRemove", "(IJ)I"));
    s.insert(("nativeMobPlayers", "(I[D[I)V"));
    s.insert(("nativeMobBatch", "(III[J[D)I"));
    s
}

fn u16at(b: &[u8], i: usize) -> u16 {
    u16::from_be_bytes([b[i], b[i + 1]])
}
fn u32at(b: &[u8], i: usize) -> u32 {
    u32::from_be_bytes([b[i], b[i + 1], b[i + 2], b[i + 3]])
}

/// Minimal classfile walk: returns (name, descriptor) of every ACC_NATIVE
/// method. Only the pieces needed for the methods table are parsed.
fn native_methods(class: &[u8]) -> Result<BTreeSet<(String, String)>, String> {
    if class.len() < 10 || u32at(class, 0) != 0xCAFE_BABE {
        return Err("not a classfile".into());
    }
    let mut i = 8usize;
    let cp_count = u16at(class, i) as usize;
    i += 2;
    // constant pool: idx 1..cp_count; keep only Utf8 (tag 1) strings
    let mut utf8: std::collections::HashMap<u16, String> = std::collections::HashMap::new();
    let mut idx = 1usize;
    while idx < cp_count {
        let tag = class[i];
        i += 1;
        match tag {
            1 => {
                let len = u16at(class, i) as usize;
                i += 2;
                utf8.insert(
                    idx as u16,
                    String::from_utf8_lossy(&class[i..i + len]).into_owned(),
                );
                i += len;
            }
            7 | 8 | 16 | 19 | 20 => i += 2,
            15 => i += 3,
            5 | 6 => {
                i += 8;
                idx += 1; // long/double occupy two slots
            }
            3 | 4 | 9 | 10 | 11 | 12 | 17 | 18 => i += 4,
            other => return Err(format!("bad cp tag {other}")),
        }
        idx += 1;
    }
    let _access = u16at(class, i);
    i += 2;
    let _this = u16at(class, i);
    i += 2;
    let _super = u16at(class, i);
    i += 2;
    let ifc = u16at(class, i) as usize;
    i += 2 + ifc * 2;
    // fields (skip)
    let fcount = u16at(class, i) as usize;
    i += 2;
    for _ in 0..fcount {
        i += 6; // access, name, desc
        let attrs = u16at(class, i) as usize;
        i += 2;
        for _ in 0..attrs {
            let alen = u32at(class, i + 2) as usize; // length sits after name_index
            i += 6 + alen;
        }
    }
    // methods
    let mcount = u16at(class, i) as usize;
    i += 2;
    let ACC_NATIVE = 0x0100u16;
    let mut out = BTreeSet::new();
    for _ in 0..mcount {
        let access = u16at(class, i);
        let name = u16at(class, i + 2);
        let desc = u16at(class, i + 4);
        i += 6;
        let attrs = u16at(class, i) as usize;
        i += 2;
        for _ in 0..attrs {
            let alen = u32at(class, i + 2) as usize; // length sits after name_index
            i += 6 + alen;
        }
        if access & ACC_NATIVE != 0 {
            out.insert((
                utf8.get(&name).cloned().ok_or("bad name idx")?,
                utf8.get(&desc).cloned().ok_or("bad desc idx")?,
            ));
        }
    }
    Ok(out)
}

#[test]
fn registered_natives_match_compiled_ce_hooks() {
    let path = env!("CE_HOOKS_CLASS");
    let bytes = std::fs::read(path)
        .unwrap_or_else(|e| panic!("cannot read compiled CeHooks.class at {path}: {e}"));
    let java_side = native_methods(&bytes).expect("parse CeHooks.class");
    let rust_side = rust_registered();

    let rust_side_strings: BTreeSet<(String, String)> = rust_registered()
        .into_iter()
        .map(|(n, d)| (n.to_string(), d.to_string()))
        .collect();
    let java_missing_in_rust: Vec<_> = java_side.difference(&rust_side_strings).collect();
    let rust_missing_in_java: Vec<_> = rust_side_strings.difference(&java_side).collect();
    assert!(
        java_missing_in_rust.is_empty() && rust_missing_in_java.is_empty(),
        "native descriptor drift — RegisterNatives would fail the whole arm:\n  java-only: {java_missing_in_rust:?}\n  rust-only: {rust_missing_in_java:?}"
    );
}
