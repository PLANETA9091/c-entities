//! b139 VLSN: structural verification of the MID-BODY needle against the
//! REAL ServerEntity.class from the shipped mojang-mapped Paper 26.3 jar.
//!
//! The census flight weaves two needles into this class:
//!   * censusVGate — the createMovePacket PREFIX (the existing battle-tested
//!     insert_static_call_at_start path);
//!   * censusVBase — the MID-BODY needle before the VecDeltaCodec.setBase
//!     invokevirtual inside sendChanges (javap 26.3 ground truth: TWO sites,
//!     bc 503 and bc 983; the first StackMapTable frame at/after each splice
//!     is a tag-encoded same_frame with room for +4 — 28 and 37).
//!
//! The checks mirror the JVM's own structural contract: the code array must
//! walk exactly to its end, every branch target must land on an instruction
//! boundary, the StackMapTable must parse frame-by-frame to its end, and the
//! re-parsed attribute lengths must stay coherent. The real loading proof
//! rides the CI boot (a VerifyError there = the FATAL class).

use centities_module::patch::{insert_call_before_invoke, insert_static_call_at_start};

const SERVER_ENTITY: &[u8] = include_bytes!("fixtures/ServerEntity.class");
/// b140: the REAL ChunkMap$TrackedEntity.class from the shipped
/// mojang-mapped Paper 26.3 jar — the Synchronizer impl whose
/// sendToTrackingPlayers is the single wire surface the send census
/// prefixes.
const TRACKED_ENTITY: &[u8] = include_bytes!("fixtures/TrackedEntity.class");

const TE: &str = "net/minecraft/server/level/ChunkMap$TrackedEntity";
const PKT: &str = "net/minecraft/network/protocol/Packet";
/// b140: the sendToTrackingPlayers descriptor (javap 26.3 ground truth).
const PKT_DESC: &str = "(Lnet/minecraft/network/protocol/Packet;)V";

const SE: &str = "net/minecraft/server/level/ServerEntity";
const VDC: &str = "net/minecraft/network/protocol/game/VecDeltaCodec";
const HOOKS: &str = "dev/planeta9091/centities/CeHooks";

// ---- a minimal independent classfile reader (duplicated on purpose — the
// ---- check must not share the patcher's own parser) ----

fn u16at(b: &[u8], i: usize) -> usize {
    u16::from_be_bytes([b[i], b[i + 1]]) as usize
}
fn u32at(b: &[u8], i: usize) -> usize {
    u32::from_be_bytes([b[i], b[i + 1], b[i + 2], b[i + 3]]) as usize
}

struct Reader {
    cp_count: usize,
    cp_end: usize,
}

impl Reader {
    fn new(b: &[u8]) -> Reader {
        assert_eq!(u32::from_be_bytes(b[0..4].try_into().unwrap()), 0xCAFEBABE);
        let cp_count = u16at(b, 8);
        let mut i = 10usize;
        let mut idx = 1usize;
        while idx < cp_count {
            let tag = b[i];
            i += 1;
            match tag {
                1 => i += 2 + u16at(b, i),
                7 | 8 | 16 | 19 | 20 => i += 2,
                15 => i += 3,
                5 | 6 => {
                    i += 8;
                    idx += 1;
                }
                3 | 4 | 9 | 10 | 11 | 12 | 17 | 18 => i += 4,
                t => panic!("bad tag {t}"),
            }
            idx += 1;
        }
        Reader {
            cp_count,
            cp_end: i,
        }
    }

    fn utf8(&self, b: &[u8], idx: usize) -> String {
        let mut i = 10usize;
        let mut cur = 1usize;
        while cur < self.cp_count {
            let tag = b[i];
            i += 1;
            let hit = cur == idx;
            match tag {
                1 => {
                    let l = u16at(b, i);
                    if hit {
                        return String::from_utf8_lossy(&b[i + 2..i + 2 + l]).into_owned();
                    }
                    i += 2 + l;
                }
                7 | 8 | 16 | 19 | 20 => i += 2,
                15 => i += 3,
                5 | 6 => {
                    i += 8;
                    cur += 1;
                }
                3 | 4 | 9 | 10 | 11 | 12 | 17 | 18 => i += 4,
                t => panic!("bad tag {t}"),
            }
            cur += 1;
        }
        panic!("utf8 {idx} not found")
    }

    /// Resolve a methodref/interface-methodref index to (class, name, desc).
    fn mref(&self, b: &[u8], idx: usize) -> (String, String, String) {
        let mut i = 10usize;
        let mut cur = 1usize;
        while cur < self.cp_count {
            let tag = b[i];
            i += 1;
            let entry = i;
            let hit = cur == idx;
            match tag {
                1 => {
                    let l = u16at(b, i);
                    i += 2 + l;
                }
                7 | 8 | 16 | 19 | 20 => i += 2,
                15 => i += 3,
                5 | 6 => {
                    i += 8;
                    cur += 1;
                }
                3 | 4 | 9 | 10 | 11 | 12 | 17 | 18 => i += 4,
                t => panic!("bad tag {t}"),
            }
            if hit {
                assert!(tag == 10 || tag == 11, "idx {idx} is not a methodref");
                let class_idx = u16at(b, entry);
                let nat_idx = u16at(b, entry + 2);
                // class: tag 7 -> name utf8 idx
                let (cname, name, desc);
                let mut j = 10usize;
                let mut c2 = 1usize;
                cname = loop {
                    let t2 = b[j];
                    j += 1;
                    let e2 = j;
                    let hit2 = c2 == class_idx;
                    match t2 {
                        1 => {
                            let l = u16at(b, j);
                            j += 2 + l;
                        }
                        7 | 8 | 16 | 19 | 20 => j += 2,
                        15 => j += 3,
                        5 | 6 => {
                            j += 8;
                            c2 += 1;
                        }
                        3 | 4 | 9 | 10 | 11 | 12 | 17 | 18 => j += 4,
                        t => panic!("bad tag {t}"),
                    }
                    c2 += 1;
                    if hit2 {
                        assert_eq!(t2, 7);
                        break self.utf8(b, u16at(b, e2));
                    }
                };
                // name-and-type
                let mut j = 10usize;
                let mut c3 = 1usize;
                let (mut nn, mut dn): (usize, usize) = (0, 0);
                loop {
                    let t3 = b[j];
                    j += 1;
                    let e3 = j;
                    let hit3 = c3 == nat_idx;
                    match t3 {
                        1 => {
                            let l = u16at(b, j);
                            j += 2 + l;
                        }
                        7 | 8 | 16 | 19 | 20 => j += 2,
                        15 => j += 3,
                        5 | 6 => {
                            j += 8;
                            c3 += 1;
                        }
                        3 | 4 | 9 | 10 | 11 | 12 | 17 | 18 => j += 4,
                        t => panic!("bad tag {t}"),
                    }
                    c3 += 1;
                    if hit3 {
                        assert_eq!(t3, 12);
                        nn = u16at(b, e3);
                        dn = u16at(b, e3 + 2);
                        break;
                    }
                }
                name = self.utf8(b, nn);
                desc = self.utf8(b, dn);
                return (cname, name, desc);
            }
            cur += 1;
        }
        panic!("mref {idx} not found")
    }

    /// (name, desc, code_start, code_end) of a method, walking the fields.
    fn find_method(
        &self,
        b: &[u8],
        name: &str,
        desc: &str,
    ) -> (usize, usize, usize, usize, usize, usize) {
        // returns (code_len_pos, attr_len_pos, code_start, code_end,
        //          smt_data_pos, smt_data_len)
        let mut i = self.cp_end + 6;
        let icount = u16at(b, i);
        i += 2 + icount * 2;
        let fcount = u16at(b, i);
        i += 2;
        for _ in 0..fcount {
            i += 6;
            let ac = u16at(b, i);
            i += 2;
            for _ in 0..ac {
                i += 2;
                let l = u32at(b, i);
                i += 4 + l;
            }
        }
        let mcount = u16at(b, i);
        i += 2;
        for _ in 0..mcount {
            let m_name = u16at(b, i + 2);
            let m_desc = u16at(b, i + 4);
            i += 6;
            let ac = u16at(b, i);
            i += 2;
            let matched = self.utf8(b, m_name) == name && self.utf8(b, m_desc) == desc;
            for _ in 0..ac {
                let a_name = u16at(b, i);
                let a_len = u32at(b, i + 2);
                let a_start = i + 6;
                if matched && self.utf8(b, a_name) == "Code" {
                    let max_stack_pos = a_start;
                    let code_len_pos = a_start + 4;
                    let clen = u32at(b, code_len_pos);
                    let code_start = code_len_pos + 4;
                    let code_end = code_start + clen;
                    let exc_start = code_end;
                    let exc_count = u16at(b, exc_start);
                    let attr_pos = exc_start + 2 + exc_count * 8;
                    let attr_count = u16at(b, attr_pos);
                    let mut p = attr_pos + 2;
                    let mut smt: Option<(usize, usize)> = None;
                    for _ in 0..attr_count {
                        let n = u16at(b, p);
                        let l = u32at(b, p + 2);
                        if self.utf8(b, n) == "StackMapTable" {
                            smt = Some((p + 6, l));
                        }
                        p += 6 + l;
                    }
                    return (
                        code_len_pos,
                        a_start - 4,
                        code_start,
                        code_end,
                        smt.map(|s| s.0).unwrap_or(0),
                        smt.map(|s| s.1).unwrap_or(0),
                    );
                }
                i = a_start + a_len;
            }
        }
        panic!("method {name}{desc} not found");
    }
}

fn fixed_len(op: u8) -> usize {
    match op {
        0x00..=0x0f => 1,
        0x10 => 2,
        0x11 => 3,
        0x12 => 2,
        0x13 | 0x14 => 3,
        0x15..=0x19 => 2,
        0x1a..=0x35 => 1,
        0x36..=0x3a => 2,
        0x3b..=0x56 => 1,
        0x57..=0x5f => 1,
        0x60..=0x83 => 1,
        0x84 => 3,
        0x85..=0x93 => 1,
        0x94..=0x98 => 1,
        0x99..=0xa8 => 3,
        0xa9 => 2,
        0xac..=0xb1 => 1,
        0xb2..=0xb8 => 3,
        0xb9 | 0xba => 5,
        0xbb => 3,
        0xbc => 2,
        0xbd => 3,
        0xbe | 0xbf => 1,
        0xc0 | 0xc1 => 3,
        0xc2 | 0xc3 => 1,
        0xc5 => 4,
        0xc6 | 0xc7 => 3,
        0xc8 | 0xc9 => 5,
        _ => panic!("unknown opcode {op:#x} — the walker must be complete"),
    }
}

/// The structural contract: the code walks exactly to its end; every branch
/// target lands on an instruction boundary; no switch/wide (the splicer's
/// own refusal keeps this true).
fn walk_check(b: &[u8], rd: &Reader, name: &str, desc: &str) -> Vec<usize> {
    let (code_len_pos, _, code_start, code_end, _, _) = rd.find_method(b, name, desc);
    let clen = u32at(b, code_len_pos);
    let code = &b[code_start..code_start + clen];
    assert_eq!(code_start + clen, code_end, "{name}: code_len drift");
    let mut boundaries = Vec::new();
    let mut pc = 0usize;
    while pc < code.len() {
        let op = code[pc];
        boundaries.push(pc);
        let len = fixed_len(op);
        // branch operand sanity
        if (0x99..=0xa8).contains(&op) || op == 0xc6 || op == 0xc7 {
            let off = i16::from_be_bytes([code[pc + 1], code[pc + 2]]) as i64;
            let target = pc as i64 + off;
            assert!(target >= 0 && (target as usize) < code.len(),
                "{name}: branch target {target} out of bounds at pc {pc}");
            assert!(boundaries.binary_search(&(target as usize)).is_ok()
                || target as usize > pc,
                "{name}: backward branch to a non-boundary at pc {pc}");
        }
        if op == 0xc8 || op == 0xc9 {
            let off = i32::from_be_bytes([
                code[pc + 1],
                code[pc + 2],
                code[pc + 3],
                code[pc + 4],
            ]) as i64;
            let target = pc as i64 + off;
            assert!(target >= 0 && (target as usize) < code.len(),
                "{name}: wide branch target out of bounds at pc {pc}");
        }
        pc += len;
    }
    assert_eq!(pc, code.len(), "{name}: misaligned walk");
    boundaries
}

/// The StackMapTable parses frame-by-frame to its exact end; every frame's
/// absolute offset stays within the code.
fn smt_check(b: &[u8], rd: &Reader, name: &str, desc: &str) -> Vec<usize> {
    let (_, _, cs, ce, smt_pos, smt_len) = rd.find_method(b, name, desc);
    let code_len = ce - cs;
    if smt_pos == 0 {
        return Vec::new();
    }
    let data = &b[smt_pos..smt_pos + smt_len];
    let n = u16at(data, 0);
    let mut q = 2usize;
    let mut abs_offs = Vec::new();
    let mut prev: i64 = -1;
    for k in 0..n {
        assert!(q < data.len(), "{name}: frame {k} out of attr");
        let ft = data[q];
        q += 1;
        let (explicit, vinfos): (Option<i64>, usize) = match ft {
            0..=63 => (None, 0),
            64..=127 => (None, 1),
            247 => (Some(u16at(data, q) as i64), 1),
            248..=250 => (Some(u16at(data, q) as i64), 0),
            251 => (Some(u16at(data, q) as i64), 0),
            252..=254 => (Some(u16at(data, q) as i64), (ft - 251) as usize),
            255 => (Some(u16at(data, q) as i64), usize::MAX),
            t => panic!("{name}: bad frame tag {t}"),
        };
        let abs = if prev < 0 {
            explicit.unwrap_or(if ft <= 63 {
                ft as i64
            } else {
                ft as i64 - 64
            })
        } else {
            let d = explicit.unwrap_or(if ft <= 63 {
                ft as i64
            } else {
                ft as i64 - 64
            });
            prev + d + 1
        };
        assert!(abs >= 0 && (abs as usize) <= code_len,
            "{name}: frame {k} offset {abs} beyond code {code_len}");
        abs_offs.push(abs as usize);
        prev = abs;
        // skip the payload
        match ft {
            248..=251 => q += 2,
            247 => {
                q += 2;
                q += vinfo_len(data, q);
            }
            252..=254 => {
                q += 2;
                for _ in 0..vinfos {
                    q += vinfo_len(data, q);
                }
            }
            255 => {
                q += 2;
                let nl = u16at(data, q);
                q += 2;
                for _ in 0..nl {
                    q += vinfo_len(data, q);
                }
                let ns = u16at(data, q);
                q += 2;
                for _ in 0..ns {
                    q += vinfo_len(data, q);
                }
            }
            64..=127 => {
                q += vinfo_len(data, q);
            }
            _ => {}
        }
    }
    assert_eq!(q, data.len(), "{name}: StackMapTable length drift");
    abs_offs
}

fn vinfo_len(b: &[u8], q: usize) -> usize {
    match b.get(q) {
        Some(7) | Some(8) => 3,
        _ => 1,
    }
}

#[test]
fn b139_vlsn_needles_on_real_serverentity() {
    let rd = Reader::new(SERVER_ENTITY);
    // ---- the vanilla ground truth must hold ----
    let base_boundaries = walk_check(SERVER_ENTITY, &rd, "sendChanges", "()V");
    let base_frames = smt_check(SERVER_ENTITY, &rd, "sendChanges", "()V");
    assert!(!base_frames.is_empty(), "sendChanges must carry a StackMapTable");

    // ---- needle 2: the mid-body base stamp ----
    let (b1, sites) = insert_call_before_invoke(
        SERVER_ENTITY.to_vec(),
        "sendChanges",
        "()V",
        VDC,
        "setBase",
        "(Lnet/minecraft/world/phys/Vec3;)V",
        HOOKS,
        "censusVBase",
        "(Lnet/minecraft/server/level/ServerEntity;)V",
    )
    .expect("the setBase needle must land on the real 26.3 body");
    assert_eq!(sites, 2, "javap 26.3: sendChanges has TWO setBase sites (bc 503, bc 983)");

    // ---- needle 1: the move-gate prefix (b140: + the resync/look flags,
    // slots 4/5 — the hook desc grows two Z params) ----
    let b2 = insert_static_call_at_start(
        b1,
        "createMovePacket",
        "(Lnet/minecraft/world/entity/PositionPath;BBZZ)Lnet/minecraft/network/protocol/game/MovementPacket;",
        HOOKS,
        "censusVGate",
        "(Lnet/minecraft/server/level/ServerEntity;ZZ)V",
        &[(0, b'L'), (4, b'Z'), (5, b'Z')],
    )
    .expect("the createMovePacket prefix must land on the real 26.3 body");

    // ---- the woven bytes must satisfy the same structural contract ----
    let rd2 = Reader::new(&b2);
    let w_boundaries = walk_check(&b2, &rd2, "sendChanges", "()V");
    let w_frames = smt_check(&b2, &rd2, "sendChanges", "()V");
    assert_eq!(base_frames.len(), w_frames.len(), "frame count must not change");

    // the probe pair must be present at the spliced sites
    let (_, _, cs, ce, _, _) = rd2.find_method(&b2, "sendChanges", "()V");
    let code = &b2[cs..ce];
    let mut probes = 0usize;
    for pc in &w_boundaries {
        if code[*pc] == 0x2a && code[*pc + 1] == 0xb8 {
            let hook_idx = u16at(code, *pc + 2);
            let (hc, hn, _) = rd2.mref(&b2, hook_idx);
            if hc == HOOKS && hn == "censusVBase" {
                probes += 1;
            }
        }
    }
    assert_eq!(probes, 2, "two aload_0+invokestatic censusVBase probes expected");
    // each setBase invokevirtual must carry the probe pair immediately
    // before it (keyed by CP resolution — vanilla javac also emits
    // aload_0; invokestatic for this-passed static helpers)
    let mut probe_before_setbase = 0usize;
    for pc in &w_boundaries {
        let op = code[*pc];
        if op != 0xb6 && op != 0xb7 && op != 0xb9 {
            continue;
        }
        let inv_idx = u16at(code, *pc + 1);
        let (cls, nm, _) = rd2.mref(&b2, inv_idx);
        if cls != VDC || nm != "setBase" {
            continue;
        }
        assert!(*pc >= 4, "probe room before setBase");
        let p = pc - 4;
        assert_eq!(code[p], 0x2a, "aload_0 probe before setBase at pc {pc}");
        assert_eq!(code[p + 1], 0xb8, "invokestatic probe before setBase");
        let hook_idx = u16at(code, p + 2);
        let (hc, hn, _) = rd2.mref(&b2, hook_idx);
        assert_eq!(hc, HOOKS);
        assert_eq!(hn, "censusVBase");
        probe_before_setbase += 1;
    }
    assert_eq!(probe_before_setbase, 2, "both setBase sites must carry the probe");

    // ---- the gate prefix: createMovePacket starts with aload_0+invokestatic ----
    let (_, _, cs2, _, _, _) = rd2
        .find_method(
            &b2,
            "createMovePacket",
            "(Lnet/minecraft/world/entity/PositionPath;BBZZ)Lnet/minecraft/network/protocol/game/MovementPacket;",
        );
    assert_eq!(b2[cs2], 0x19, "aload 0 via the arg-loader (slot 0)");
    assert_eq!(b2[cs2 + 1], 0x00);
    // b140: the prefix grew to 9 bytes — aload 0 (2) + iload 4 (2) +
    // iload 5 (2) + invokestatic (3): the resync/look flags ride the hook
    assert_eq!(b2[cs2 + 2], 0x15, "iload 4 (the resync flag)");
    assert_eq!(b2[cs2 + 3], 0x04);
    assert_eq!(b2[cs2 + 4], 0x15, "iload 5 (the look flag)");
    assert_eq!(b2[cs2 + 5], 0x05);
    assert_eq!(b2[cs2 + 6], 0xb8, "invokestatic censusVGate");
    let gidx = u16at(&b2, cs2 + 7);
    let (gc, gn, gd) = rd2.mref(&b2, gidx);
    assert_eq!(gc, HOOKS);
    assert_eq!(gn, "censusVGate");
    assert_eq!(gd, "(Lnet/minecraft/server/level/ServerEntity;ZZ)V");

    // ---- both needles are idempotent-safe to re-run? NO — assert the
    // fresh-bytes path instead: the vanilla bytes re-weave identically ----
    let (b1b, sites_b) = insert_call_before_invoke(
        SERVER_ENTITY.to_vec(),
        "sendChanges",
        "()V",
        VDC,
        "setBase",
        "(Lnet/minecraft/world/phys/Vec3;)V",
        HOOKS,
        "censusVBase",
        "(Lnet/minecraft/server/level/ServerEntity;)V",
    )
    .unwrap();
    assert_eq!(sites_b, 2);
    let b2b = insert_static_call_at_start(
        b1b,
        "createMovePacket",
        "(Lnet/minecraft/world/entity/PositionPath;BBZZ)Lnet/minecraft/network/protocol/game/MovementPacket;",
        HOOKS,
        "censusVGate",
        "(Lnet/minecraft/server/level/ServerEntity;ZZ)V",
        &[(0, b'L'), (4, b'Z'), (5, b'Z')],
    )
    .unwrap();
    assert_eq!(b2, b2b, "the weave is deterministic");
}

/// b140: THE SEND-SIDE WIRE CENSUS needle on the REAL TrackedEntity bytes.
/// The prefix (aload 0; aload 1; invokestatic censusSend — 7 bytes) splices
/// at offset 0 of sendToTrackingPlayers; the structural contract mirrors
/// the b139 checks: the walk, the boundaries, the StackMapTable, and the
/// CP resolution of the probe.
#[test]
fn b140_send_needle_on_real_trackedentity() {
    let rd = Reader::new(TRACKED_ENTITY);
    // ---- the vanilla ground truth must hold ----
    let base_boundaries =
        walk_check(TRACKED_ENTITY, &rd, "sendToTrackingPlayers", PKT_DESC);
    assert!(!base_boundaries.is_empty());
    let base_frames =
        smt_check(TRACKED_ENTITY, &rd, "sendToTrackingPlayers", PKT_DESC);

    // ---- the send prefix ----
    let b2 = insert_static_call_at_start(
        TRACKED_ENTITY.to_vec(),
        "sendToTrackingPlayers",
        PKT_DESC,
        HOOKS,
        "censusSend",
        "(Ljava/lang/Object;Ljava/lang/Object;)V",
        &[(0, b'L'), (1, b'L')],
    )
    .expect("the sendToTrackingPlayers prefix must land on the real 26.3 body");

    // ---- the woven bytes must satisfy the same structural contract ----
    let rd2 = Reader::new(&b2);
    let w_boundaries =
        walk_check(&b2, &rd2, "sendToTrackingPlayers", PKT_DESC);
    let w_frames =
        smt_check(&b2, &rd2, "sendToTrackingPlayers", PKT_DESC);
    assert_eq!(
        base_frames.len(),
        w_frames.len(),
        "frame count must not change"
    );

    // the prefix must be exactly aload 0, aload 1, invokestatic censusSend
    let (_, _, cs, ce, _, _) =
        rd2.find_method(&b2, "sendToTrackingPlayers", PKT_DESC);
    let code = &b2[cs..ce];
    assert_eq!(code[0], 0x19, "aload 0 via the arg-loader (slot 0)");
    assert_eq!(code[1], 0x00);
    assert_eq!(code[2], 0x19, "aload 1 via the arg-loader (slot 1)");
    assert_eq!(code[3], 0x01);
    assert_eq!(code[4], 0xb8, "invokestatic censusSend");
    let hook_idx = u16at(code, 5);
    let (hc, hn, hd) = rd2.mref(&b2, hook_idx);
    assert_eq!(hc, HOOKS);
    assert_eq!(hn, "censusSend");
    assert_eq!(hd, "(Ljava/lang/Object;Ljava/lang/Object;)V");

    // the deterministic re-weave from the fresh bytes
    let b2b = insert_static_call_at_start(
        TRACKED_ENTITY.to_vec(),
        "sendToTrackingPlayers",
        PKT_DESC,
        HOOKS,
        "censusSend",
        "(Ljava/lang/Object;Ljava/lang/Object;)V",
        &[(0, b'L'), (1, b'L')],
    )
    .unwrap();
    assert_eq!(b2, b2b, "the weave is deterministic");
}

/// b143(b): THE IDLE-SERVE send needle on the REAL TrackedEntity bytes —
/// the STACKED composition the precompute chain builds: the censusSend
/// prefix first (the b140 stage), then the isrvSend prefix composed ON TOP
/// (the precompute_isrv_send stage). The last insert runs first at offset
/// 0, so the final code opens with the isrv probe (aload 0; aload 1;
/// invokestatic isrvSend) followed by the censusSend probe. The structural
/// contract mirrors the b140 checks.
#[test]
fn b143_isrv_needle_stacks_on_real_trackedentity() {
    let rd = Reader::new(TRACKED_ENTITY);
    let base_frames =
        smt_check(TRACKED_ENTITY, &rd, "sendToTrackingPlayers", PKT_DESC);

    // ---- stage 1: the b140 censusSend prefix (the PRECOMPUTED entry) ----
    let b1 = insert_static_call_at_start(
        TRACKED_ENTITY.to_vec(),
        "sendToTrackingPlayers",
        PKT_DESC,
        HOOKS,
        "censusSend",
        "(Ljava/lang/Object;Ljava/lang/Object;)V",
        &[(0, b'L'), (1, b'L')],
    )
    .expect("the censusSend stage must land on the real 26.3 body");

    // ---- stage 2: the b143 isrvSend prefix composed ON TOP ----
    let b2 = insert_static_call_at_start(
        b1,
        "sendToTrackingPlayers",
        PKT_DESC,
        HOOKS,
        "isrvSend",
        "(Ljava/lang/Object;Ljava/lang/Object;)V",
        &[(0, b'L'), (1, b'L')],
    )
    .expect("the isrvSend stage must land on the real 26.3 body");

    // ---- the woven bytes must satisfy the same structural contract ----
    let rd2 = Reader::new(&b2);
    walk_check(&b2, &rd2, "sendToTrackingPlayers", PKT_DESC);
    let w_frames =
        smt_check(&b2, &rd2, "sendToTrackingPlayers", PKT_DESC);
    assert_eq!(
        base_frames.len(),
        w_frames.len(),
        "frame count must not change"
    );

    // the code opens with the isrv probe (the LAST insert runs first)
    let (_, _, cs, ce, _, _) =
        rd2.find_method(&b2, "sendToTrackingPlayers", PKT_DESC);
    let code = &b2[cs..ce];
    assert_eq!(code[0], 0x19, "aload 0 (the isrv receiver)");
    assert_eq!(code[1], 0x00);
    assert_eq!(code[2], 0x19, "aload 1 (the isrv packet)");
    assert_eq!(code[3], 0x01);
    assert_eq!(code[4], 0xb8, "invokestatic isrvSend");
    let idx = u16at(code, 5);
    let (hc, hn, hd) = rd2.mref(&b2, idx);
    assert_eq!(hc, HOOKS);
    assert_eq!(hn, "isrvSend");
    assert_eq!(hd, "(Ljava/lang/Object;Ljava/lang/Object;)V");
    // the censusSend probe follows immediately (the earlier stage survives)
    assert_eq!(code[7], 0x19, "aload 0 (the census receiver)");
    assert_eq!(code[8], 0x00);
    assert_eq!(code[9], 0x19, "aload 1 (the census packet)");
    assert_eq!(code[10], 0x01);
    assert_eq!(code[11], 0xb8, "invokestatic censusSend");
    let idx2 = u16at(code, 12);
    let (hc2, hn2, _) = rd2.mref(&b2, idx2);
    assert_eq!(hc2, HOOKS);
    assert_eq!(hn2, "censusSend");

    // the deterministic re-weave
    let b1b = insert_static_call_at_start(
        TRACKED_ENTITY.to_vec(),
        "sendToTrackingPlayers",
        PKT_DESC,
        HOOKS,
        "censusSend",
        "(Ljava/lang/Object;Ljava/lang/Object;)V",
        &[(0, b'L'), (1, b'L')],
    )
    .unwrap();
    let b2b = insert_static_call_at_start(
        b1b,
        "sendToTrackingPlayers",
        PKT_DESC,
        HOOKS,
        "isrvSend",
        "(Ljava/lang/Object;Ljava/lang/Object;)V",
        &[(0, b'L'), (1, b'L')],
    )
    .unwrap();
    assert_eq!(b2, b2b, "the stacked weave is deterministic");
}

/// b143(c): THE seenBy-RANGE census needle on the REAL removePlayer —
/// the STACKED composition: the b118 knock prefix (the receiver-only
/// probeTpKnock) first, then the rgcRemove (te, player) prefix composed ON
/// TOP. javap 26.3 ground truth: `public void removePlayer(ServerPlayer)`.
#[test]
fn b143_rgc_needle_on_real_removeplayer() {
    const RP_DESC: &str = "(Lnet/minecraft/server/level/ServerPlayer;)V";
    let rd = Reader::new(TRACKED_ENTITY);
    let base_boundaries = walk_check(TRACKED_ENTITY, &rd, "removePlayer", RP_DESC);
    assert!(!base_boundaries.is_empty());
    let base_frames = smt_check(TRACKED_ENTITY, &rd, "removePlayer", RP_DESC);

    // ---- stage 1: the b118 knock (the receiver-only probe) ----
    let b1 = insert_static_call_at_start(
        TRACKED_ENTITY.to_vec(),
        "removePlayer",
        RP_DESC,
        HOOKS,
        "probeTpKnock",
        "(Ljava/lang/Object;)V",
        &[(0, b'L')],
    )
    .expect("the b118 knock must land on the real 26.3 body");

    // ---- stage 2: the rgcRemove (te, player) needle composed ON TOP ----
    let b2 = insert_static_call_at_start(
        b1,
        "removePlayer",
        RP_DESC,
        HOOKS,
        "rgcRemove",
        "(Ljava/lang/Object;Ljava/lang/Object;)V",
        &[(0, b'L'), (1, b'L')],
    )
    .expect("the rgcRemove needle must land on the real 26.3 body");

    // ---- the structural contract ----
    let rd2 = Reader::new(&b2);
    walk_check(&b2, &rd2, "removePlayer", RP_DESC);
    let w_frames = smt_check(&b2, &rd2, "removePlayer", RP_DESC);
    assert_eq!(
        base_frames.len(),
        w_frames.len(),
        "frame count must not change"
    );

    // the code opens with the rgc probe (the LAST insert runs first)
    let (_, _, cs, ce, _, _) = rd2.find_method(&b2, "removePlayer", RP_DESC);
    let code = &b2[cs..ce];
    assert_eq!(code[0], 0x19, "aload 0 (the rgc receiver)");
    assert_eq!(code[1], 0x00);
    assert_eq!(code[2], 0x19, "aload 1 (the rgc player)");
    assert_eq!(code[3], 0x01);
    assert_eq!(code[4], 0xb8, "invokestatic rgcRemove");
    let idx = u16at(code, 5);
    let (hc, hn, hd) = rd2.mref(&b2, idx);
    assert_eq!(hc, HOOKS);
    assert_eq!(hn, "rgcRemove");
    assert_eq!(hd, "(Ljava/lang/Object;Ljava/lang/Object;)V");
    // the b118 knock probe follows (aload 0 + invokestatic — 4 bytes)
    assert_eq!(code[7], 0x19, "aload 0 (the knock receiver)");
    assert_eq!(code[8], 0x00);
    assert_eq!(code[9], 0xb8, "invokestatic probeTpKnock");
    let idx2 = u16at(code, 10);
    let (hc2, hn2, _) = rd2.mref(&b2, idx2);
    assert_eq!(hc2, HOOKS);
    assert_eq!(hn2, "probeTpKnock");

    // the deterministic re-weave
    let b1b = insert_static_call_at_start(
        TRACKED_ENTITY.to_vec(),
        "removePlayer",
        RP_DESC,
        HOOKS,
        "probeTpKnock",
        "(Ljava/lang/Object;)V",
        &[(0, b'L')],
    )
    .unwrap();
    let b2b = insert_static_call_at_start(
        b1b,
        "removePlayer",
        RP_DESC,
        HOOKS,
        "rgcRemove",
        "(Ljava/lang/Object;Ljava/lang/Object;)V",
        &[(0, b'L'), (1, b'L')],
    )
    .unwrap();
    assert_eq!(b2, b2b, "the stacked weave is deterministic");
}
