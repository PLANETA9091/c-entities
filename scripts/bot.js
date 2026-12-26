// Fake player for baseline runs: joins the offline-mode Paper server and
// stays AFK at spawn so Paper's Entity Activation Range sees a player.
// Protocol: the bot speaks 26.1 (the newest minecraft-data protocol with
// shipped data); ViaVersion + ViaBackwards translate 26.1 <-> 26.3
// server-side. ViaVersion ALONE refuses old clients ("only supports newer
// client versions") — ViaBackwards is REQUIRED, and its absence is why the
// bench bot was kicked "Outdated client" in EVERY 26.3 run (including
// doc 20's), leaving the A/B legs playerless with entities never
// activated. Both plugins are staged for BOTH A/B legs (paired fairness).
// Verified locally 2026-10-23: ViaVersion+ViaBackwards 5.12.2-SNAPSHOT on
// Paper 26.3 — BOT-LOGGED-IN + BOT-SPAWNED.
//
// b135: THE CLIENT-VIEW CADENCE RECORDER (BOTCAD). The bench was blind to
// the user-reported stutter class: "with many mobs the mobs themselves are
// laggy (visibly janky) while the world (blocks, drops) feels fine — even
// at ~19 TPS". The server-side per-tick numbers cannot see it (parity and
// the judge measure the world, the protocol bot renders nothing); the
// ONLY honest witness is what the client receives. v2 rides the RAW
// mineflayer protocol handlers — the CORRECT 26.1 packet names (the v1
// lesson: the fabricated names ('move_entity_pos', 'entity_position_sync')
// never fired — the real 26.1 names are rel_entity_move / entity_move_look /
// sync_entity_position / entity_teleport / entity_look /
// entity_head_rotation, verified against the mineflayer entities plugin:
// every one of them emits the semantic entityMoved; the recorder listens
// to the SAME raw names mineflayer listens to, splitting POS (the
// position stream — the visual lag class) from LOOK (the rotation-only
// stream); the cohort lifecycle rides the semantic entitySpawn/entityGone.
// Per 2s window one BOTCAD line:
//   BOTCAD w=<n> known=<M> pos=<K> look=<L> gapP50=<ms> gapP95=<ms>
//     gapMax=<ms> jit=<ms> slow120=<N> slow500=<N> stuck=<N> stuckMax=<ms>
//     tele=<T> spawns=<S> despawns=<D>
//   gap*      = the per-entity inter-arrival distribution of the POS
//               packets (the client-view movement cadence: the perfect
//               tick = ~50ms at 20 TPS; the stutter class = the heavy
//               tail: gapP95 >> 3x gapP50, gapMax >> 200ms)
//   jit       = the mean absolute deviation of the gaps (arrival jitter)
//   slow120/500 = the POS arrivals whose gap exceeded 120/500ms (the
//               hitch cohort: an entity went >120ms without an update)
//   stuck     = the entities that were pos-updated (>=2 arrivals) in the
//               PREVIOUS window and got ZERO POS packets in this one
//               while still in the view (the freeze cohort — the worst
//               stutter shape)
//   stuckMax  = the longest current silence among the stuck entities
//   tele      = the full-position syncs (sync_entity_position +
//               entity_teleport — the resync60 carries + the teleports)
// The line rides the leg's bot.log (the artifact) — the census pairs
// BOTCAD against the server cad= token (CeHooks) per leg.
const mineflayer = require('mineflayer')

const host = process.env.BOT_HOST || '127.0.0.1'
const port = parseInt(process.env.BOT_PORT || '25565', 10)

// ---- b135: the cadence recorder state (per connection) ----
let cadWin = 0
let entState = new Map() // id -> {last: ms, moves: 0, prevMoves: 0, k: kind, id}
let winGaps = [] // the POS inter-arrival samples in the window
let winPos = 0
let winLook = 0
let winTele = 0
let winSpawns = 0
let winDespawns = 0
let cadTimer = null
// ---- b142: THE PER-TYPE CLIENT-VIEW SPLIT (the tail-owner instrument).
// The b141 verdict: the median FIXED (396ms, 2.5x better than vanilla) but
// the tail gapP95 9564ms + stuck 772 — the idle cohort. The server-side
// wire-kind split (item=2124.7/t mob=615.6/t) cannot see WHO owns the
// tail: the client now buckets EVERY entity by its registry name at the
// spawn and reports the per-kind arrivals/gaps/stuck:
//   ipos/mpos/spos/oth = the POS arrivals per kind per window
//     (i = item, m = mob (zombie family), s = armor stand, o = other)
//   igapP50/igapP95/mgapP50/mgapP95 = the per-kind POS inter-arrival
//     percentiles (the pooled per-kind gap distribution)
//   istuck/mstuck = the per-kind stuck cohort (the prevMoves>=2 && the
//     zero-arrivals entities while still in view)
//   respawn = the ids RE-SPAWNED within 3 windows of their despawn (the
//     seenBy add/remove OSCILLATION witness — the module leg spawns 52k
//     and despawns 17k whole-run vs the vanilla 25k/3.8k: the churn named
//     the seenBy-hygiene target; the oscillation names the mechanism)
let kindGaps = { i: [], m: [], s: [], o: [] }
let winKindPos = { i: 0, m: 0, s: 0, o: 0 }
let winKindStuck = { i: 0, m: 0, s: 0, o: 0 }
// b178: the item stuck split (the stop-atomicity witness)
let winIstuckA = 0, winIstuckAir = 0, winIstuckU = 0
let goneWin = new Map() // id -> the window of the last despawn
let winRespawnOsc = 0
// b143(c): THE PER-KIND CHURN SPLIT (the seenBy-range census client side).
// The b142 verdict named the churn 15x WITHOUT oscillation and the known
// inflation 35k vs 21.6k — the tracker's range semantics own it — but the
// spawn/despawn counts were pooled over all kinds. The add events have no
// cheap server surface (the seenBy adds are inline in updatePlayer's body
// — a per-call prefix would pay 200k rows/tick), so the client carries the
// add side: the per-kind spawn/despawn per window + the per-kind respawn
// window (the id re-spawned within 3 windows of its despawn, per kind).
//   spw=i:m:s:o  — the spawns per kind this window
//   dsp=i:m:s:o  — the despawns per kind this window
//   rsw=i:m:s:o  — the re-spawn-within-3-windows events per kind
let winKindSpawn = { i: 0, m: 0, s: 0, o: 0 }
let winKindDespawn = { i: 0, m: 0, s: 0, o: 0 }
let winKindRespawn = { i: 0, m: 0, s: 0, o: 0 }
// b143-fix3: THE PER-ID MOB SILENCE WITNESS (the tail-owner instrument).
// The fix2 flight proved the server stamps fire but the tail stood — the
// silent cohort's identity is unknown (the stroll-waiters? the far ring
// from the known inflation? the re-spawn churn?). The client now tracks
// per mob id: the spawn count (the re-spawned ids = the duplicate-ADD
// witness), the total silence (the id's current pos-silence ms), and the
// window aggregates:
//   msp2    — the mob ids with >=2 spawns seen (the re-spawn witness)
//   msil10  — the mob ids whose pos-silence exceeded 10s at the window tick
//   msilMax — the longest current mob silence in the window (ms)
let mobIdState = new Map() // id -> { spawns, lastArrive }
let winMsp2 = 0
let winMsil10 = 0
let winMsilMax = 0
const GAP_CAP = 100000

function kindOf(e) {
  const nm = (e && (e.name || e.displayName)) || ''
  if (nm === 'item') return 'i'
  if (nm === 'armor_stand') return 's'
  if (e && (e.type === 'mob' || e.type === 'hostile' ||
            e.type === 'animal' || e.type === 'creature')) return 'm'
  return 'o'
}

const POS_NAMES = new Set([
  'rel_entity_move', 'entity_move_look', 'entity_teleport',
  'sync_entity_position',
])
const LOOK_NAMES = new Set(['entity_look', 'entity_head_rotation'])

function cadArrive(id, isTele, packet) {
  const now = Date.now()
  let e = entState.get(id)
  if (!e) {
    // b178: the position fields ride every entity state (the istuck
    // atomic/air split reads them; unknown = null until a packet arrives)
    e = { last: now, moves: 0, prevMoves: 0, k: 'o',
      px: null, py: null, pz: null, qx: null, qy: null, qz: null }
    entState.set(id, e)
  }
  const gap = now - e.last
  e.last = now
  e.moves++
  // b178: THE POS-POSITION LEDGER (the istuck split's ground truth): the
  // absolute coords (sync_entity_position / entity_teleport) replace the
  // position; the relative deltas (rel_entity_move / entity_move_look —
  // the 1/4096-block short units) accumulate. The previous position rides
  // the q-fields — a stuck item whose LAST TWO served positions are
  // identical stopped ATOMICALLY (the final position WAS served — the
  // client renders the resting item correctly: NO visual artifact); a
  // stuck item whose last position differs from the previous froze
  // MID-FLIGHT (the client interpolates toward a stale point: THE
  // visual-lag class). The vanilla leg's istuck=0 shape stays the judge.
  if (packet) {
    if (packet.x != null) {
      e.qx = e.px; e.qy = e.py; e.qz = e.pz
      e.px = packet.x; e.py = packet.y; e.pz = packet.z
    } else if (packet.dx != null) {
      e.qx = e.px; e.qy = e.py; e.qz = e.pz
      e.px += packet.dx / 4096; e.py += packet.dy / 4096
      e.pz += packet.dz / 4096
    }
  }
  winPos++
  if (winGaps.length < 200000) winGaps.push(gap)
  const k = e.k
  winKindPos[k]++
  const pool = kindGaps[k]
  if (pool.length < GAP_CAP) pool.push(gap)
  if (isTele) winTele++
}

function cadWindowTick() {
  const now = Date.now()
  cadWin++
  const known = entState.size
  const g = winGaps.slice().sort((a, b) => a - b)
  const n = g.length
  const q = (p) => (n ? g[Math.min(n - 1, Math.floor(p * n))] : 0)
  const mean = n ? g.reduce((a, b) => a + b, 0) / n : 0
  const jit = n
    ? g.reduce((a, b) => a + Math.abs(b - mean), 0) / n : 0
  const slow120 = n ? g.filter((x) => x > 120).length : 0
  const slow500 = n ? g.filter((x) => x > 500).length : 0
  let stuck = 0, stuckMax = 0
  const kindStuck = { i: 0, m: 0, s: 0, o: 0 }
  // b178: the ITEM stuck split — the freeze cohort decomposed by the
  // stop-atomicity (the client-side instrument, zero server needles —
  // the b142 precedent): istuckA = the atomically stopped items (the
  // final position served — NOT a visual artifact), istuckAir = the
  // mid-flight freezes (the artifact class the item fix needs),
  // istuckU = the position ledger not yet primed (honest unknown).
  let istA = 0, istAir = 0, istU = 0
  for (const [, e] of entState) {
    if (e.prevMoves >= 2 && e.moves === 0) {
      stuck++
      kindStuck[e.k]++
      if (e.k === 'i') {
        if (e.px == null || e.qx == null) istU++
        else {
          const d = Math.abs(e.px - e.qx) + Math.abs(e.py - e.qy)
            + Math.abs(e.pz - e.qz)
          if (d < 0.01) istA++
          else istAir++
        }
      }
      const sil = now - e.last
      if (sil > stuckMax) stuckMax = sil
    }
    e.prevMoves = e.moves
    e.moves = 0
  }
  winKindStuck = kindStuck
  winIstuckA = istA
  winIstuckAir = istAir
  winIstuckU = istU
  const kindJoin = (t) => t.i + ':' + t.m + ':' + t.s + ':' + t.o
  // b143-fix3: the per-id mob silence scan (the tail-owner instrument)
  winMsp2 = 0
  winMsil10 = 0
  winMsilMax = 0
  for (const [, es] of entState) {
    if (es.k !== 'm') continue
    const st0 = mobIdState.get(es.id)
    if (st0 && st0.spawns >= 2) winMsp2++
    const sil = now - es.last
    if (sil > winMsilMax) winMsilMax = sil
    if (sil > 10000) winMsil10++
  }
  const pct = (pool, p) => {
    if (!pool.length) return 0
    const s = pool.slice().sort((a, b) => a - b)
    return s[Math.min(s.length - 1, Math.floor(p * s.length))]
  }
  console.log(
    'BOTCAD w=' + cadWin + ' known=' + known + ' pos=' + winPos +
    ' look=' + winLook +
    ' gapP50=' + q(0.5) + ' gapP95=' + q(0.95) + ' gapMax=' + (n ? g[n - 1] : 0) +
    ' jit=' + Math.round(jit * 10) / 10 +
    ' slow120=' + slow120 + ' slow500=' + slow500 +
    ' stuck=' + stuck + ' stuckMax=' + stuckMax +
    ' tele=' + winTele + ' spawns=' + winSpawns + ' despawns=' + winDespawns +
    ' ipos=' + winKindPos.i + ' mpos=' + winKindPos.m +
    ' spos=' + winKindPos.s + ' opos=' + winKindPos.o +
    ' igapP50=' + pct(kindGaps.i, 0.5) + ' igapP95=' + pct(kindGaps.i, 0.95) +
    ' mgapP50=' + pct(kindGaps.m, 0.5) + ' mgapP95=' + pct(kindGaps.m, 0.95) +
    ' istuck=' + winKindStuck.i + ' mstuck=' + winKindStuck.m +
    // b178: the item stuck split (atomic/air/unknown — the stop-
    // atomicity witness; istuck = istuckA + istuckAir + istuckU)
    ' istuckA=' + winIstuckA + ' istuckAir=' + winIstuckAir +
    ' istuckU=' + winIstuckU +
    ' respawn=' + winRespawnOsc +
    // b143(c): the per-kind churn split (the appended fields keep the
    // BOT_RE prefix match alive — the old parsers survive)
    ' spw=' + kindJoin(winKindSpawn) + ' dsp=' + kindJoin(winKindDespawn) +
    ' rsw=' + kindJoin(winKindRespawn) +
    ' msp2=' + winMsp2 + ' msil10=' + winMsil10 + ' msilMax=' + winMsilMax)
  winGaps = []
  winPos = 0
  winLook = 0
  winTele = 0
  winSpawns = 0
  winDespawns = 0
  winRespawnOsc = 0
  kindGaps = { i: [], m: [], s: [], o: [] }
  winKindPos = { i: 0, m: 0, s: 0, o: 0 }
  winKindSpawn = { i: 0, m: 0, s: 0, o: 0 }
  winKindDespawn = { i: 0, m: 0, s: 0, o: 0 }
  winKindRespawn = { i: 0, m: 0, s: 0, o: 0 }
  winMsp2 = 0
  winMsil10 = 0
  winMsilMax = 0
  // the despawn bookkeeping GC: the entries older than 10 windows die
  for (const [id, w] of goneWin) {
    if (cadWin - w > 10) goneWin.delete(id)
  }
}

function cadAttach(bot) {
  if (cadTimer) clearInterval(cadTimer)
  cadTimer = setInterval(cadWindowTick, 2000)
  const raw = (name) => (packet) => {
    if (!packet || packet.entityId == null) return
    if (POS_NAMES.has(name)) {
      // b178: the packet rides (the pos ledger — the istuck split)
      cadArrive(packet.entityId,
        name === 'sync_entity_position' || name === 'entity_teleport',
        packet)
    } else winLook++
  }
  for (const name of [...POS_NAMES, ...LOOK_NAMES]) {
    bot._client.on(name, raw(name))
  }
  bot.on('entitySpawn', (e) => {
    if (!e || e.id == null) return
    if (!entState.has(e.id)) winSpawns++
    const k = kindOf(e)
    // b178: the spawn position seeds the pos ledger (the first rel-move
    // accumulates from the spawn point — the atomic verdict needs BOTH
    // positions known)
    const p0 = e.position || null
    entState.set(e.id, { last: Date.now(), moves: 0, prevMoves: 0, k,
      id: e.id,
      px: p0 ? p0.x : null, py: p0 ? p0.y : null, pz: p0 ? p0.z : null,
      qx: null, qy: null, qz: null })
    winKindSpawn[k]++
    // b143-fix3: the per-id spawn counter (the re-spawn witness)
    if (k === 'm') {
      let st0 = mobIdState.get(e.id)
      if (!st0) {
        st0 = { spawns: 0 }
        mobIdState.set(e.id, st0)
      }
      st0.spawns++
    }
    // b142: the seenBy OSCILLATION witness — the id re-spawned within 3
    // windows of its despawn = the add/remove churn cycle; b143(c) splits
    // it per kind (the rsw= token)
    const gw = goneWin.get(e.id)
    if (gw != null && cadWin - gw <= 3) {
      winRespawnOsc++
      winKindRespawn[k]++
    }
    if (gw != null) goneWin.delete(e.id)
  })
  bot.on('entityGone', (e) => {
    if (e && e.id != null && entState.has(e.id)) {
      winKindDespawn[entState.get(e.id).k]++
      entState.delete(e.id)
      mobIdState.delete(e.id)
      winDespawns++
      goneWin.set(e.id, cadWin)
    }
  })
}

function connect(attempt) {
  const bot = mineflayer.createBot({
    host,
    port,
    username: 'baseline_bot',
    auth: 'offline',
    version: process.env.BOT_VERSION || '26.1',
  })
  bot.on('login', () => console.log('BOT-LOGGED-IN'))
  bot.on('spawn', () => {
    // L119: the client-side physics OFF — mineflayer's gravity/flying sim
    // emits position packets the 26.3 server (via ViaVersion) rejects with
    // "moved too quickly" -> "Invalid move player packet" -> the kick loop.
    // An AFK bot needs NO movement: the activation range only wants the
    // player PRESENT at spawn. The bot holds its spawn position silently.
    bot.physicsEnabled = false
    cadAttach(bot)
    console.log('BOT-SPAWNED (physics off)')
  })
  bot.on('kicked', (r) => console.log('BOT-KICKED', String(r).slice(0, 200)))
  bot.on('error', (e) => console.log('BOT-ERROR', e && e.message))
  bot.on('end', (r) => {
    console.log('BOT-END', String(r).slice(0, 200))
    if (cadTimer) { clearInterval(cadTimer); cadTimer = null }
    entState = new Map()
    if (attempt < 30) setTimeout(() => connect(attempt + 1), 3000)
  })
}

connect(0)
