//! L172b: the FULL serve-path replica against the iget-woven ItemEntity
//! bytes. The B14 read (bits=103, iget=0) proved the precomputed bytes
//! carry the iget bridge while the running class stays vanilla — the only
//! untested transform between them is the serve's prefix splices. This
//! test applies the EXACT six serve probes in the EXACT order to the
//! probe-produced iget-woven bytes and writes the served candidate for the
//! JVM verification probe (scripts/iget_probe IgetVerify).
//!
//! Input: the env IGET_WOVEN_BYTES (default /tmp/cej/iget-out.class) — the
//! scripts/iget_probe IgetProbe output (the full precompute chain: the
//! tick/inactiveTick/mergeWithNeighbours guards + the iget replace_body).
//! Skipped when the input is absent (CI has no local probe artifacts).

use centities_module::patch::insert_static_call_at_start;

fn read_input() -> Option<Vec<u8>> {
    let p = std::env::var("IGET_WOVEN_BYTES")
        .unwrap_or_else(|_| "/tmp/cej/iget-out.class".to_string());
    std::fs::read(&p).ok()
}

#[test]
fn serve_path_prefixes_on_iget_woven_bytes() {
    let Some(bytes) = read_input() else {
        eprintln!("iget-woven input absent — the serve-path replica skipped");
        return;
    };
    const HOOKS: &str = "dev/planeta9091/centities/CeHooks";
    let mut cur = bytes.clone();

    // 1) hurtServer probe (the serve's first splice)
    cur = insert_static_call_at_start(
        cur,
        "hurtServer",
        "(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/damagesource/DamageSource;F)Z",
        HOOKS,
        "probeHurt",
        "(Lnet/minecraft/world/entity/Entity;)V",
        &[(0, b'L')],
    )
    .expect("hurtServer splice on iget-woven bytes");

    // 2) setItem probe
    cur = insert_static_call_at_start(
        cur,
        "setItem",
        "(Lnet/minecraft/world/item/ItemStack;)V",
        HOOKS,
        "probeSetItem",
        "(Lnet/minecraft/world/entity/item/ItemEntity;Lnet/minecraft/world/item/ItemStack;)V",
        &[(0, b'L'), (1, b'L')],
    )
    .expect("setItem splice on iget-woven bytes");

    // 3-6) the pickupDelay belt probes
    for (mname, mdesc) in [
        ("setDefaultPickUpDelay", "()V"),
        ("setNoPickUpDelay", "()V"),
        ("setNeverPickUp", "()V"),
        ("setPickUpDelay", "(I)V"),
    ] {
        cur = insert_static_call_at_start(
            cur.clone(),
            mname,
            mdesc,
            HOOKS,
            "probePickupDelayWrite",
            "(Lnet/minecraft/world/entity/item/ItemEntity;)V",
            &[(0, b'L')],
        )
        .unwrap_or_else(|e| panic!("{mname} splice refused: {e}"));
    }

    // the iget bridge must survive every splice
    assert!(
        cur.windows(10).any(|w| w == b"igetMirror"),
        "the iget bridge LOST after the serve-path splices"
    );
    let out = std::env::var("IGET_SERVED_OUT")
        .unwrap_or_else(|_| "/tmp/cej/iget-served.class".to_string());
    std::fs::write(&out, &cur).expect("write served candidate");
    eprintln!("served candidate written: {out} ({} bytes)", cur.len());
}
