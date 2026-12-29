//! L6 core bench: where does the per-item tick time go?
use centities_core::itemtick::Aabb6;
use centities_core::sections::{PaletteEntry, SectionCache, SectionData, SectionGrid, AIR_IDX};
use centities_core::tick::{tick_item, tick_item_inactive, ItemState, Scratch, TickEnv};
use std::time::Instant;

const MIN_SEC: i32 = 0;
const MAX_SEC: i32 = 23;

fn flat_env() -> TickEnv {
    TickEnv {
        min_section_y: MIN_SEC,
        max_section_y: MAX_SEC,
        void_damage: false,
        void_threshold: -64.0,
        border_min_x: -29_999_984.0,
        border_max_x: 29_999_984.0,
        border_min_z: -29_999_984.0,
        border_max_z: 29_999_984.0,
        border_margin: 2.0,
            cur_tick: 0,
            verdict_owned: false,
    }
}

fn main() {
    let env = flat_env();
    let mut sg = SectionGrid::new();
    let mut scratch = Scratch::new();
    // flat world provider (stone ground at y=63, air above), chunk (0,0) only
    let mut prov = move |cx: i32, cy: i32, cz: i32, _load: bool| -> Result<SectionData, ()> {
        if cx != 0 || cz != 0 || cy < MIN_SEC || cy > MAX_SEC {
            return Err(());
        }
        if cy == 3 {
            let mut data = SectionData::all_air();
            data.entries = vec![
                PaletteEntry {
                    colliders: Vec::new(),
                    friction: 0.6,
                    speed: 1.0,
                    is_water: false,
                    has_fluid: false,
                    cobweb: false,
                    entity_inside_special: false,
                    step_on_special: false,
                    fall_on_special: false,
                },
                PaletteEntry {
                    colliders: vec![Aabb6::new(0.0, 0.0, 0.0, 1.0, 1.0, 1.0)],
                    friction: 0.6,
                    speed: 1.0,
                    is_water: false,
                    has_fluid: false,
                    cobweb: false,
                    entity_inside_special: false,
                    step_on_special: false,
                    fall_on_special: false,
                },
            ];
            data.blocks = vec![1u16; 4096];
            return Ok(data);
        }
        Ok(SectionData::all_air())
    };

    // 100k resting items in one cell area
    let n = 100_000usize;
    let mut states = Vec::with_capacity(n);
    for i in 0..n {
        let x = ((i % 316) as f64) * 0.5 + 0.25;
        let z = ((i / 316) as f64) * 0.5 + 0.25;
        states.push(ItemState {
            x,
            y: 64.0,
            z,
            dx: 0.0,
            dy: -0.04,
            dz: 0.0,
            xo: x,
            yo: 64.0,
            zo: z,
            on_ground: true,
            tick_count: 4,
            age: 100,
            despawn_rate: 6000,
            ..ItemState::new()
        });
    }

    // warmup
    for (k, st) in states.iter_mut().enumerate() {
        st.tick_count = (k % 4 + 1) as i32;
        let _ = {
            let mut sc = SectionCache::new(&sg, &mut prov);
            tick_item(st, k as i64, &env, &mut sc, &mut scratch)
        };
    }
    let t = Instant::now();
    let mut moved = 0u32;
    for (k, st) in states.iter_mut().enumerate() {
        st.tick_count = (k % 4 + 1) as i32;
        let o = {
            let mut sc = SectionCache::new(&sg, &mut prov);
            tick_item(st, k as i64, &env, &mut sc, &mut scratch)
        };
        moved += o.0 as u32 & 1;
    }
    let dt = t.elapsed();
    // L150e-diag: the phase split — the gather alone vs the full tick.
    let t2 = Instant::now();
    let mut boxes_out: Vec<Aabb6> = Vec::with_capacity(64);
    for (k, st) in states.iter_mut().enumerate() {
        let bb = Aabb6::item_box(st.x, st.y, st.z).deflate(1.0e-7);
        let mut lsc = SectionCache::new(&sg, &mut prov);
        let _ = lsc.gather(&bb, env.min_section_y, env.max_section_y, &mut boxes_out);
        let _ = k;
    }
    let gather_dt = t2.elapsed();
    let t3 = Instant::now();
    for (k, st) in states.iter_mut().enumerate() {
        let bb = Aabb6::item_box(st.x, st.y, st.z).deflate(1.0e-7);
        let _ = (bb.x0, k);
    }
    let box_dt = t3.elapsed();
    let t4 = Instant::now();
    for (k, st) in states.iter_mut().enumerate() {
        st.tick_count = (k % 4 + 1) as i32;
        let _ = tick_item_inactive(st);
        let _ = k;
    }
    let inact_dt = t4.elapsed();
    drop(scratch);
    println!(
        "np memo: hits {} misses {}",
        centities_core::tick::NP_HITS.load(std::sync::atomic::Ordering::Relaxed),
        centities_core::tick::NP_MISS.load(std::sync::atomic::Ordering::Relaxed),
    );
    println!(
        "inactive-only: {:.1} ns/item",
        inact_dt.as_nanos() as f64 / n as f64,
    );
    println!(
        "split: full {:.1} ns/item | gather-only {:.1} | box-only {:.1}",
        dt.as_nanos() as f64 / n as f64,
        gather_dt.as_nanos() as f64 / n as f64,
        box_dt.as_nanos() as f64 / n as f64,
    );
    println!(
        "tick_item x{}: {:.1}ns/item (moved {}), grid: {} lookups, {} populated",
        n,
        dt.as_nanos() as f64 / n as f64,
        moved,
        sg.lookups.load(std::sync::atomic::Ordering::Relaxed),
        sg.populated.load(std::sync::atomic::Ordering::Relaxed)
    );
}
