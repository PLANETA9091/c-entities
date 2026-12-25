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
// ONLY honest witness is what the client receives. The recorder listens
// to the raw movement packets (the move family + the full-position sync +
// the rotation family) and per 2s window prints one BOTCAD line:
//   BOTCAD w=<n> ents=<M> arr=<K> gapP50=<ms> gapP95=<ms> gapMax=<ms>
//     jit=<ms> slow120=<N> slow500=<N> stuck=<N> stuckMax=<ms> tele=<T> rot=<R>
//   gap*   = the per-entity inter-arrival distribution of the move-family
//            packets in the window (the client-view update cadence: the
//            perfect tick = ~50ms at 20 TPS; the stutter class = the
//            heavy tail: gapP95 >> 3x gapP50, gapMax >> 200ms)
//   jit    = the mean absolute deviation of the gaps (arrival jitter)
//   slow120/slow500 = the arrivals whose gap exceeded 120/500ms (the
//            hitch cohort: an entity went >120ms without an update)
//   stuck  = the entities that were moving (>=2 arrivals) in the PREVIOUS
//            window and got ZERO move-family packets in this one while
//            still spawned (the freeze cohort — the worst stutter shape)
//   stuckMax = the longest current silence among the stuck entities
//   tele   = the full-position sync packets (the resync60 carries + the
//            teleports — the resync60 mass = the server-side sub-threshold
//            cohort the 3s step class comes from)
//   rot    = the rotation-only packets (the view updates without movement)
// The line rides the leg's bot.log (the artifact) — the census pairs
// BOTCAD against the server cad= token (CeHooks) per leg.
const mineflayer = require('mineflayer')

const host = process.env.BOT_HOST || '127.0.0.1'
const port = parseInt(process.env.BOT_PORT || '25565', 10)

// ---- b135: the cadence recorder state (per connection) ----
const MOVE_NAMES = new Set([
  'move_entity_pos', 'move_entity_pos_rot', 'entity_position_sync',
  'teleport_entity', 'set_entity_motion',
])
const SYNC_NAMES = new Set(['entity_position_sync', 'teleport_entity'])
let cadWin = 0
let entState = new Map() // entityId -> {last: ms, moves: 0, prevMoves: 0, lastMoveWin}
let winGaps = [] // the move-family inter-arrival samples in the window
let winRot = 0
let winTele = 0
let winArr = 0
let winStart = Date.now()
let cadTimer = null

function cadArrive(name, id) {
  const now = Date.now()
  let e = entState.get(id)
  if (!e) {
    e = { last: now, moves: 0, prevMoves: 0, stuckPrinted: false }
    entState.set(id, e)
    return
  }
  const gap = now - e.last
  e.last = now
  e.moves++
  if (MOVE_NAMES.has(name)) {
    winArr++
    if (winGaps.length < 200000) winGaps.push(gap)
    if (SYNC_NAMES.has(name)) winTele++
  }
}

function cadWindowTick() {
  const now = Date.now()
  cadWin++
  const ents = entState.size
  // the gap distribution (the exact-percentile form on the sorted copy)
  const g = winGaps.slice().sort((a, b) => a - b)
  const n = g.length
  const q = (p) => (n ? g[Math.min(n - 1, Math.floor(p * n))] : 0)
  const mean = n ? g.reduce((a, b) => a + b, 0) / n : 0
  const jit = n
    ? g.reduce((a, b) => a + Math.abs(b - mean), 0) / n : 0
  const slow120 = n ? g.filter((x) => x > 120).length : 0
  const slow500 = n ? g.filter((x) => x > 500).length : 0
  // the freeze cohort: moved in the previous window, silent in this one
  let stuck = 0, stuckMax = 0
  for (const [, e] of entState) {
    if (e.prevMoves >= 2 && e.moves === 0) {
      stuck++
      const sil = now - e.last
      if (sil > stuckMax) stuckMax = sil
    }
    e.prevMoves = e.moves
    e.moves = 0
  }
  console.log(
    'BOTCAD w=' + cadWin + ' ents=' + ents + ' arr=' + winArr +
    ' gapP50=' + q(0.5) + ' gapP95=' + q(0.95) + ' gapMax=' + (n ? g[n - 1] : 0) +
    ' jit=' + Math.round(jit * 10) / 10 +
    ' slow120=' + slow120 + ' slow500=' + slow500 +
    ' stuck=' + stuck + ' stuckMax=' + stuckMax +
    ' tele=' + winTele + ' rot=' + winRot)
  winGaps = []
  winRot = 0
  winTele = 0
  winArr = 0
}

function cadAttach(bot) {
  if (cadTimer) clearInterval(cadTimer)
  cadTimer = setInterval(cadWindowTick, 2000)
  const onPacket = (data, meta) => {
    if (!data || !meta) return
    const n = meta.name
    if (n === 'bundle' && Array.isArray(data.packets)) {
      for (const p of data.packets) {
        if (p && p.name && p.params) onPacket(p.params, { name: p.name })
      }
      return
    }
    if (MOVE_NAMES.has(n) && data.entityId != null) cadArrive(n, data.entityId)
    else if (n === 'move_entity_rot' && data.entityId != null) {
      cadArrive(n, data.entityId)
      winRot++
    } else if (n === 'rotate_head' && data.entityId != null) winRot++
  }
  bot._client.on('packet', onPacket)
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
