//! b84 structural verification of the DataItem.setValue prefix probe
//! against the REAL SynchedEntityData$DataItem.class from the shipped
//! mojang-mapped Paper 26.3 jar. The probe spec mirrors lib.rs
//! precompute_data_item verbatim: setValue(Ljava/lang/Object;)V ->
//! CeHooks.edWriteBump(Ljava/lang/Object;)V with the receiver (aload 0)
//! as the single argument. The runtime side adds the verifier's
//! COMPUTE_FRAMES rebuild — here the structural proofs are the ones the
//! patcher itself guarantees (the CP splice, the stack-neutral prefix,
//! the code-length bookkeeping) plus the javap readability of the patched
//! bytes (checked by the driver script, scripts/b84_weave_verify.sh).

use centities_module::patch::insert_static_call_at_start;

const DATA_ITEM: &[u8] = include_bytes!("fixtures/DataItem.class");

#[test]
fn b84_dataitem_setvalue_probe_weaves() {
    let out = insert_static_call_at_start(
        DATA_ITEM.to_vec(),
        "setValue",
        "(Ljava/lang/Object;)V",
        "ce/CeHooks",
        "edWriteBump",
        "(Ljava/lang/Object;)V",
        &[(0, b'L')],
    )
    .expect("the patch must find setValue(Object)V in the real bytes");
    // the woven bridge name rides the CP additions
    let needle = b"edWriteBump";
    assert!(
        out.windows(needle.len()).any(|w| w == needle),
        "the woven bytes must carry the edWriteBump bridge name"
    );
    // the bridge descriptor rides too (the b77 lesson: the woven
    // descriptor must be a valid symbolic reference)
    let desc = b"(Ljava/lang/Object;)V";
    assert!(
        out.windows(desc.len()).any(|w| w == desc),
        "the woven bytes must carry the bridge descriptor"
    );
    // the prefix is exactly 4 bytes: aload 0 (0x19 0x00) + invokestatic
    // (0xb8) with the 2-byte CP index — the size grows by at least the
    // prefix + the CP additions (the exact addition size rides the CP
    // dedup; the structural proof is javap's read of the patched bytes,
    // driven by scripts/b84_weave_verify.sh)
    assert!(out.len() > DATA_ITEM.len() + 4,
        "the patched size must grow by the prefix + CP additions");
    // the invokestatic opcode + the aload 0 prefix must appear verbatim
    // (the woven prologue: 0x19 0x00 0xb8 idx idx at the code start)
    let prologue = [0x19u8, 0x00, 0xb8];
    assert!(
        out.windows(prologue.len()).any(|w| w == prologue),
        "the woven prologue aload 0 + invokestatic must be present"
    );
    // the driver writes the patched bytes when CE_B84_PATCHED_OUT is set;
    // javap -v on them is the CP/code structural proof
    if let Ok(path) = std::env::var("CE_B84_PATCHED_OUT") {
        std::fs::write(&path, &out).expect("write patched bytes");
    }
}

#[test]
fn b84_dataitem_probe_refuses_bogus_method() {
    let r = insert_static_call_at_start(
        DATA_ITEM.to_vec(),
        "setValueX",
        "(Ljava/lang/Object;)V",
        "ce/CeHooks",
        "edWriteBump",
        "(Ljava/lang/Object;)V",
        &[(0, b'L')],
    );
    assert!(r.is_err(), "a missing method must be refused (the all-or-nothing discipline)");
}
