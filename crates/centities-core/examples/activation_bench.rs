//! cargo run --release -p centities-core --example activation_bench
//! Measures the native part only, excluding JNI and the Java stamp loop.
use centities_core::{Aabb, EntityIndex};
use std::time::Instant;

fn entity(id: i64, dx: f64) -> Aabb {
    let x = (id * 719 % 200003) as f64 * 0.0008 - 80. + dx;
    let z = (id * 13171 % 200003) as f64 * 0.0008 - 80.;
    let y = 64. + (id % 4) as f64;
    Aabb::new(x - 0.3, y, z - 0.3, x + 0.3, y + 1.8, z + 0.3)
}

fn main() {
    let mut idx = EntityIndex::new();
    for id in 1..=200_000 {
        idx.upsert_ord(id, 0, &entity(id, 0.), 4, id);
    }
    let mut out = Vec::new();
    for (radius, moves) in [(32., 0), (64., 0), (32., 2000)] {
        for pass in 0..=1 {
            let start = Instant::now();
            let mut hits = 0;
            for i in 0..100 {
                for id in 1..=moves {
                    idx.upsert_ord(id, 0, &entity(id, (i % 2) as f64 * 0.05), 4, id);
                }
                let x = (i % 16) as f64 - 8.;
                let b = Aabb::new(x - radius, -64., -radius, x + radius, 320., radius);
                idx.query_activation(0, &b, &mut out);
                hits += std::hint::black_box(&out).len();
            }
            if pass == 1 {
                println!(
                    "radius {radius}, moves {moves}: {:.1} us/query, {hits} hits",
                    start.elapsed().as_secs_f64() * 10000.
                );
            }
        }
    }
}
