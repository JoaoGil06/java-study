/* zone-sim: o mesmo instante visto por vários relógios, hora a hora.
 *
 * Uso no HTML (estilos em assets/style.css, secção "zone-sim"):
 *   <div class="zone-sim">
 *     <script type="application/json">
 *       { "zones": [ ["UTC", "o servidor"], ["Europe/Lisbon", "a loja"] ],
 *         "scenes": [ { "name": "Noite de verão", "start": "2026-07-31T21:30:00Z", "steps": 4, "minutes": 60, "ask": "Prevê: …" } ] }
 *     </script>
 *   </div>
 *
 * - As horas são calculadas pelo browser (Intl), com as mudanças da hora verdadeiras.
 * - Quem está num dia diferente do primeiro relógio fica realçado. O texto de cada passo é gerado; "ask" aparece no 1.º passo.
 */
(function () {
  function el(tag, cls, html) {
    const e = document.createElement(tag);
    if (cls) e.className = cls;
    if (html != null) e.innerHTML = html;
    return e;
  }
  const esc = s => String(s).replace(/&/g, "&amp;").replace(/</g, "&lt;").replace(/>/g, "&gt;");
  function clock(date, zone) {
    const p = {};
    new Intl.DateTimeFormat("en-GB", { timeZone: zone, hourCycle: "h23", year: "numeric", month: "2-digit", day: "2-digit", hour: "2-digit", minute: "2-digit" })
      .formatToParts(date).forEach(x => { p[x.type] = x.value; });
    return { day: `${p.year}-${p.month}-${p.day}`, time: `${p.hour}:${p.minute}` };
  }

  function build(root) {
    const d = JSON.parse(root.querySelector('script[type="application/json"]').textContent);
    root.innerHTML = "";
    root.tabIndex = 0;
    let scene = d.scenes[0], i = 0, timer = null;

    const pick = el("div", "ss-bar");
    const picks = d.scenes.map(s => {
      const b = el("button", null, esc(s.name));
      b.onclick = () => { stop(); choose(s); };
      pick.appendChild(b);
      return [s, b];
    });
    const head = el("p", "zs-instant");
    const rows = el("div", "zs-rows");
    const say = el("p", "ss-say");
    say.setAttribute("aria-live", "polite");
    const bar = el("div", "ss-bar");
    const bPrev = el("button", null, "◀ Anterior");
    const bNext = el("button", "ss-primary", "Seguinte ▶");
    const bAuto = el("button", null, "Auto");
    const bReset = el("button", null, "⟲ Recomeçar");
    const count = el("span", "ss-count");
    bar.append(bPrev, bNext, bAuto, bReset, count);
    root.append(pick, head, rows, say, bar);

    const at = n => new Date(Date.parse(scene.start) + n * (scene.minutes || 60) * 60000);
    function choose(s) {
      scene = s;
      picks.forEach(([k, b]) => { b.classList.toggle("ss-primary", k === s); b.setAttribute("aria-pressed", String(k === s)); });
      go(0);
    }
    function render() {
      const now = at(i), views = d.zones.map(z => clock(now, z[0]));
      head.innerHTML = `<span class="bs-info">Instant</span> <code>${now.toISOString().replace(".000", "")}</code>`;
      rows.replaceChildren(...d.zones.map(([zone, who], k) => el("div", "zs-row" + (views[k].day !== views[0].day ? " zs-other" : ""),
        `<span class="zs-zone"><code>${esc(zone)}</code> <span class="bs-info">${esc(who)}</span></span><strong>${views[k].time}</strong><span class="zs-day">${views[k].day}</span>`)));
      const notes = [];
      if (i === 0 && scene.ask) notes.push(scene.ask);
      if (i > 0) {
        const before = d.zones.map(z => clock(at(i - 1), z[0]));
        const same = d.zones.filter((z, k) => before[k].day === views[k].day && before[k].time === views[k].time);
        const turned = d.zones.filter((z, k) => before[k].day !== views[k].day);
        if (turned.length) notes.push(`Mudou o dia em ${turned.map(z => `<code>${esc(z[0])}</code>`).join(" e ")}.`);
        if (same.length) notes.push(`Passou tempo, mas ${same.map(z => `<code>${esc(z[0])}</code>`).join(" e ")} mostra a mesma hora outra vez.`);
        const days = new Set(views.map(v => v.day)).size;
        notes.push(days === 1 ? "Todos concordam no dia." : `É o mesmo instante, e há ${days} dias diferentes no ecrã.`);
      }
      say.innerHTML = notes.join(" ");
      count.textContent = "passo " + (i + 1) + " de " + scene.steps;
      bPrev.disabled = i === 0;
      bNext.disabled = i === scene.steps - 1;
    }
    function go(n) { if (n >= 0 && n < scene.steps) { i = n; render(); } }
    function stop() { clearInterval(timer); timer = null; bAuto.textContent = "Auto"; }
    bPrev.onclick = () => { stop(); go(i - 1); };
    bNext.onclick = () => { stop(); go(i + 1); };
    bReset.onclick = () => { stop(); go(0); };
    bAuto.onclick = () => {
      if (timer) return stop();
      if (i === scene.steps - 1) go(0);
      bAuto.textContent = "Pausa";
      timer = setInterval(() => { if (i >= scene.steps - 1) stop(); else go(i + 1); }, 2600);
    };
    root.addEventListener("keydown", e => {
      if (e.key === "ArrowRight") { stop(); go(i + 1); e.preventDefault(); }
      if (e.key === "ArrowLeft") { stop(); go(i - 1); e.preventDefault(); }
    });
    choose(scene);
  }
  document.addEventListener("DOMContentLoaded", () => document.querySelectorAll(".zone-sim").forEach(build));
})();
