//! b85 structural verification of the Entity.restituteMovementAfterCollisions
//! prefix probe against the REAL Entity.class from the shipped mojang-mapped
//! Paper 26.3 jar (extracted at test time via the zip dev-dep — the jar path
//! rides PAPER_JAR, the build.rs convention). The probe spec mirrors the
//! apply_entity_frozen_and_probes b85 block verbatim:
//! restituteMovementAfterCollisions(BlockState;ZZVec3;)V ->
//! CeHooks.spKnockBump(Ljava/lang/Object;)V with the receiver (aload 0) as
//! the single argument. The runtime side adds the verifier's COMPUTE_FRAMES
//! rebuild — here the structural proofs are the ones the patcher itself
//! guarantees (the CP splice, the stack-neutral prefix, the code-length
//! bookkeeping) plus the javap readability of the patched bytes (checked by
//! the driver script, scripts/b85_weave_verify.sh).

use centities_module::patch::insert_static_call_at_start;

fn real_entity_bytes() -> Option<Vec<u8>> {
    let jar = std::env::var("PAPER_JAR").ok()?;
    let f = std::fs::File::open(&jar).ok()?;
    let mut z = zip::ZipArchive::new(f).ok()?;
    let mut e = z
        .by_name("net/minecraft/world/entity/Entity.class")
        .ok()?;
    let mut b = Vec::with_capacity(e.size() as usize);
    std::io::Read::read_to_end(&mut e, &mut b).ok()?;
    Some(b)
}

#[test]
fn b85_restitute_probe_weaves() {
    let Some(bytes) = real_entity_bytes() else {
        eprintln!("b85: PAPER_JAR absent — the structural leg skipped (the bench/CI env always has it)");
        return;
    };
    let out = insert_static_call_at_start(
        bytes.clone(),
        "restituteMovementAfterCollisions",
        "(Lnet/minecraft/world/level/block/state/BlockState;ZZLnet/minecraft/world/phys/Vec3;)V",
        "ce/CeHooks",
        "spKnockBump",
        "(Ljava/lang/Object;)V",
        &[(0, b'L')],
    )
    .expect("the patch must find restituteMovementAfterCollisions in the real bytes");
    // the woven bridge name rides the CP additions
    for needle in [b"spKnockBump".as_slice(), b"(Ljava/lang/Object;)V".as_slice()] {
        assert!(
            out.windows(needle.len()).any(|w| w == needle),
            "the woven bytes must carry {}",
            String::from_utf8_lossy(needle)
        );
    }
    // the prefix is exactly 4 bytes: aload 0 (0x19 0x00) + invokestatic
    // (0xb8) with the 2-byte CP index
    let prologue = [0x19u8, 0x00, 0xb8];
    assert!(
        out.windows(prologue.len()).any(|w| w == prologue),
        "the woven prologue aload 0 + invokestatic must be present"
    );
    assert!(
        out.len() > bytes.len() + 4,
        "the patched size must grow by the prefix + CP additions"
    );
    // the driver writes the patched bytes when CE_B85_PATCHED_OUT is set;
    // javap -v on them is the CP/code structural proof
    if let Ok(path) = std::env::var("CE_B85_PATCHED_OUT") {
        std::fs::write(&path, &out).expect("write patched bytes");
    }
}

#[test]
fn b85_probe_refuses_bogus_method() {
    let Some(bytes) = real_entity_bytes() else {
        eprintln!("b85: PAPER_JAR absent — the refusal leg skipped");
        return;
    };
    let r = insert_static_call_at_start(
        bytes,
        "restituteMovementAfterCollisionsX",
        "(Lnet/minecraft/world/level/block/state/BlockState;ZZLnet/minecraft/world/phys/Vec3;)V",
        "ce/CeHooks",
        "spKnockBump",
        "(Ljava/lang/Object;)V",
        &[(0, b'L')],
    );
    assert!(
        r.is_err(),
        "a missing method must be refused (the all-or-nothing discipline)"
    );
}
