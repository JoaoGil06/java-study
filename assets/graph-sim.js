/* graph-sim: o grafo de commits do Git, comando a comando (branches, merge, rebase).
 *
 * Uso no HTML (estilos em assets/style.css, secção "graph-sim"):
 *   <div class="graph-sim">
 *     <script type="application/json">
 *       { "scenes": [ { "name": "merge", "steps": [
 *           { "cmd": "git switch -c feature",            // opcional; aceita \n
 *             "say": "Texto do passo (HTML permitido).",
 *             "add": [ ["C", 2, 1, ["B"]] ],             // commits novos: id, coluna, linha (0 em cima, 1 em baixo), parents
 *             "ghost": ["C"],                            // commits que deixam de estar em alguma branch
 *             "refs": { "feature": "C" },                // etiquetas que mudam de sítio
 *             "head": "feature" } ] } ] }                // branch atual
 *     </script>
 *   </div>
 *
 * - Cada passo só diz o que muda: o resto vem do passo anterior.
 * - As etiquetas da linha 0 empilham-se por cima do commit, e as da linha 1 por baixo.
 */
(function () {
  const NS = "http://www.w3.org/2000/svg";
  function el(tag, cls, html) {
    const e = document.createElement(tag);
    if (cls) e.className = cls;
    if (html != null) e.innerHTML = html;
    return e;
  }
  function svg(tag, attrs, text) {
    const e = document.createElementNS(NS, tag);
    Object.entries(attrs).forEach(([k, v]) => e.setAttribute(k, v));
    if (text != null) e.textContent = text;
    return e;
  }
  const X = c => 60 + c * 125, Y = r => r === 0 ? 105 : 195;

  function states(scene) {
    let commits = [], refs = {}, head = null, ghosts = [];
    return scene.steps.map(s => {
      commits = commits.concat(s.add || []);
      refs = Object.assign({}, refs, s.refs);
      head = s.head || head;
      ghosts = ghosts.concat(s.ghost || []);
      return { cmd: s.cmd, say: s.say, commits, refs, head, ghosts, fresh: (s.add || []).map(c => c[0]), moved: Object.keys(s.refs || {}) };
    });
  }

  function draw(s, cols) {
    const root = svg("svg", { viewBox: `0 0 ${X(cols) + 60} 300`, class: "gg-svg", role: "img", "aria-label": "Grafo de commits" });
    const by = Object.fromEntries(s.commits.map(c => [c[0], c]));
    s.commits.forEach(([id, c, r, parents]) => parents.forEach(p => {
      const [, pc, pr] = by[p];
      root.appendChild(svg("line", { x1: X(c), y1: Y(r), x2: X(pc), y2: Y(pr), class: "gg-line" + (s.ghosts.includes(id) ? " gg-ghost" : "") }));
    }));
    s.commits.forEach(([id, c, r]) => {
      const g = svg("g", { class: "gg-commit" + (s.ghosts.includes(id) ? " gg-ghost" : "") + (s.fresh.includes(id) ? " gg-new" : "") });
      g.appendChild(svg("circle", { cx: X(c), cy: Y(r), r: 20 }));
      g.appendChild(svg("text", { x: X(c), y: Y(r) + 5, "text-anchor": "middle" }, id));
      root.appendChild(g);
    });
    const used = {};
    Object.entries(s.refs).forEach(([name, id]) => {
      const [, c, r] = by[id], n = used[id] = (used[id] || 0) + 1;
      const label = name === s.head ? "HEAD → " + name : name, w = label.length * 7.4 + 14;
      const y = r === 0 ? Y(0) - 20 - n * 24 : Y(1) + 4 + n * 24;
      const g = svg("g", { class: "gg-ref" + (name === s.head ? " gg-head" : "") + (name.startsWith("origin/") ? " gg-remote" : "") + (s.moved.includes(name) ? " gg-new" : "") });
      g.appendChild(svg("rect", { x: X(c) - w / 2, y, width: w, height: 20, rx: 4 }));
      g.appendChild(svg("text", { x: X(c), y: y + 14, "text-anchor": "middle" }, label));
      root.appendChild(g);
    });
    return root;
  }

  function build(root) {
    const d = JSON.parse(root.querySelector('script[type="application/json"]').textContent);
    root.innerHTML = "";
    root.tabIndex = 0;
    let steps = [], cols = 1, i = 0, timer = null;

    const pick = el("div", "ss-bar");
    const picks = d.scenes.map(s => {
      const b = el("button", null, s.name);
      b.onclick = () => { stop(); choose(s); };
      pick.appendChild(b);
      return [s, b];
    });
    const cmd = el("pre", "gg-cmd");
    const area = el("div", "gg-area");
    const say = el("p", "ss-say");
    say.setAttribute("aria-live", "polite");
    const bar = el("div", "ss-bar");
    const bPrev = el("button", null, "◀ Anterior");
    const bNext = el("button", "ss-primary", "Seguinte ▶");
    const bAuto = el("button", null, "Auto");
    const bReset = el("button", null, "⟲ Recomeçar");
    const count = el("span", "ss-count");
    bar.append(bPrev, bNext, bAuto, bReset, count);
    if (d.scenes.length > 1) root.append(pick);
    root.append(cmd, area, say, bar);

    function choose(scene) {
      steps = states(scene);
      cols = Math.max(...steps[steps.length - 1].commits.map(c => c[1]));
      picks.forEach(([k, b]) => { b.classList.toggle("ss-primary", k === scene); b.setAttribute("aria-pressed", String(k === scene)); });
      go(0);
    }
    function render() {
      const s = steps[i];
      cmd.textContent = s.cmd ? s.cmd.split("\n").map(c => "> " + c).join("\n") : "> ";
      area.replaceChildren(draw(s, cols));
      say.innerHTML = s.say;
      count.textContent = "passo " + (i + 1) + " de " + steps.length;
      bPrev.disabled = i === 0;
      bNext.disabled = i === steps.length - 1;
    }
    function go(n) { if (n >= 0 && n < steps.length) { i = n; render(); } }
    function stop() { clearInterval(timer); timer = null; bAuto.textContent = "Auto"; }
    bPrev.onclick = () => { stop(); go(i - 1); };
    bNext.onclick = () => { stop(); go(i + 1); };
    bReset.onclick = () => { stop(); go(0); };
    bAuto.onclick = () => {
      if (timer) return stop();
      if (i === steps.length - 1) go(0);
      bAuto.textContent = "Pausa";
      timer = setInterval(() => { if (i >= steps.length - 1) stop(); else go(i + 1); }, 3200);
    };
    root.addEventListener("keydown", e => {
      if (e.key === "ArrowRight") { stop(); go(i + 1); e.preventDefault(); }
      if (e.key === "ArrowLeft") { stop(); go(i - 1); e.preventDefault(); }
    });
    choose(d.scenes[0]);
  }
  document.addEventListener("DOMContentLoaded", () => document.querySelectorAll(".graph-sim").forEach(build));
})();
