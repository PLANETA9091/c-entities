use centities_core::{Aabb, EntityIndex};

fn compare(idx: &mut EntityIndex, world: u16, b: Aabb) {
    let mut expected = Vec::new();
    idx.query(world, &b, &mut expected);
    let raw = expected.len();
    expected.retain(|&id| {
        let [x0, y0, z0, x1, y1, z1] = idx.box_of(world, id).unwrap();
        x1 > b.x0 && x0 < b.x1 && y1 > b.y0 && y0 < b.y1 && z1 > b.z0 && z0 < b.z1
    });
    let mut actual = vec![-1];
    assert_eq!(idx.query_activation(world, &b, &mut actual), raw);
    assert_eq!(actual, expected);
}

#[test]
fn activation_matches_query_then_trim() {
    for tied in [false, true] {
        let mut idx = EntityIndex::new();
        for step in 0..6 {
            for id in (1..=4096).rev() {
                if step != 0 && id % 7 != step {
                    continue;
                }
                let x = ((id * 719 + step * 127) % 4099) as f64 / 64. - 32.;
                let z = ((id * 353 + step * 89) % 4099) as f64 / 64. - 32.;
                let y = 63. + (id % 3) as f64;
                let b = Aabb::new(x, y, z, x + 0.25, y + 1., z + 0.25);
                idx.upsert_ord(
                    id,
                    (id % 5 == 0) as u16,
                    &b,
                    4,
                    if tied { id % 3 } else { id },
                );
            }
            if step == 3 {
                idx.upsert_ord(5000, 0, &Aabb::new(-12., 64., -12., 12., 65., 12.), 4, 20);
            }
            if step == 4 {
                idx.remove(5000);
            }
            for world in 0..2 {
                for y in [-64., 63.9999, 64., 64.0001, 65., 66.] {
                    for r in [0.25, 4., 16., 32., 64.] {
                        compare(&mut idx, world, Aabb::new(-r, y, -r, r, 320., r));
                    }
                }
            }
        }
    }
}

#[test]
fn activation_rechecks_after_box_only_moves() {
    let mut idx = EntityIndex::new();
    for id in 1..=64 {
        idx.upsert_ord(id, 0, &Aabb::new(1., 64., 1., 2., 65., 2.), 4, id);
    }
    let b = Aabb::new(0., 64., 0., 12., 66., 12.);
    compare(&mut idx, 0, b);
    idx.upsert(4, 0, &Aabb::new(12., 64., 1., 13., 65., 2.));
    idx.upsert(7, 0, &Aabb::new(1., 63., 1., 2., 64., 2.));
    compare(&mut idx, 0, b);
    idx.sort_cell_by_keys(0, 0, 0, |id| (0, -id));
    compare(&mut idx, 0, b);
}

#[test]
fn recycled_tile_storage_keeps_only_live_lanes_in_order() {
    let mut idx = EntityIndex::new();
    let mut out = Vec::new();
    let mut previous = 0;
    for (count, tiles) in [(129, 1), (113, 16), (39, 3), (144, 16), (65, 1)] {
        for id in count + 1..=previous {
            idx.remove(id);
        }
        previous = count;
        for id in 1..=count {
            let tile = id % tiles;
            let x = 1. + 4. * (tile % 4) as f64;
            let z = 1. + 4. * (tile / 4) as f64;
            idx.upsert_ord(id, 0, &Aabb::new(x, 64., z, x + 1., 65., z + 1.), 4, id);
        }
        for t in 0..16 {
            let x = 4. * (t % 4) as f64;
            let z = 4. * (t / 4) as f64;
            let b = Aabb::new(x, 63., z, x + 4., 66., z + 4.);
            let expected: Vec<_> = (1..=count).filter(|id| id % tiles == t).collect();
            idx.query(0, &b, &mut out);
            assert_eq!(out, expected);
            idx.query_activation(0, &b, &mut out);
            assert_eq!(out, expected);
        }
    }
}
