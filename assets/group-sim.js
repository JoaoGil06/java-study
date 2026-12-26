/* group-sim: somar e agrupar numa stream, elemento a elemento, com a terminal operation à escolha.
 *
 * Uso no HTML (estilos em assets/style.css, secção "group-sim"):
 *   <div class="group-sim" data-modes="reduce groupingBy counting reducing">
 *     <script type="application/json">
 *       { "source": "orders", "key": "Order::customerId", "value": "Order::total",
 *         "items": [ ["A-1", "C-102", "49.90"], ["A-2", "C-101", "120.10"] ] }
 *     </script>
 *   </div>
 *
 * - Cada item é [id, key, valor com 2 casas decimais]. Os passos, os textos e as contas (em cêntimos) são gerados.
 * - Modos: reduce (uma só caixa), groupingBy (uma caixa por key, com a lista), counting e reducing (uma caixa por key, com um número).
 */
(function () {
  function el(tag, cls, html) {
    const e = document.createElement(tag);
    if (cls) e.className = cls;
    if (html != null) e.innerHTML = html;
    return e;
  }
  const esc = s => String(s).replace(/&/g, "&amp;").replace(/</g, "&lt;").replace(/>/g, "&gt;");
  const cents = s => Math.round(Number(s) * 100);
  const money = c => c === 0 ? "0" : (c / 100).toFixed(2);
  const LABELS = { reduce: "reduce", groupingBy: "groupingBy", counting: "groupingBy + counting", reducing: "groupingBy + reducing" };

  function codeOf(d, mode) {
    const sum = "BigDecimal.ZERO, ";
    if (mode === "reduce") return `${d.source}.stream()\n    .map(${d.value})\n    .reduce(${sum}BigDecimal::add);`;
    const second = mode === "counting" ? ",\n        Collectors.counting()"
      : mode === "reducing" ? `,\n        Collectors.reducing(\n            ${sum}${d.value}, BigDecimal::add)` : "";
    return `${d.source}.stream()\n    .collect(Collectors.groupingBy(${d.key}${second}));`;
  }

  function makeSteps(d, mode) {
    const steps = [], boxes = new Map();
    const single = mode === "reduce";
    const push = (say, o) => steps.push(Object.assign(
      { say, boxes: Array.from(boxes, ([k, v]) => [k, Array.isArray(v) ? v.slice() : v]), item: -1, on: null, taken: 0 }, o));
    const show = v => Array.isArray(v) ? `[${v.join(", ")}]` : mode === "counting" ? String(v) : money(v);
    if (single) {
      boxes.set("sum", 0);
      push("Uma só caixa, que começa em <code>0</code>. Prevê: quanto tem depois de duas encomendas?", { on: "sum" });
    } else {
      push("Ainda não há caixas nenhumas. Prevê: quantas vão existir no fim?");
    }
    d.items.forEach(([id, key, value], i) => {
      const k = single ? "sum" : key, isNew = !boxes.has(k);
      const before = boxes.get(k);
      const intro = single ? "" : isNew
        ? `A <code>${esc(id)}</code> é do <code>${esc(key)}</code>, que ainda não tem caixa: cria-se uma. `
        : `A <code>${esc(id)}</code> é do <code>${esc(key)}</code>, que já tem caixa. `;
      let after, what;
      if (mode === "groupingBy") {
        after = (before || []).concat(id);
        what = "Entra na lista dessa caixa.";
      } else if (mode === "counting") {
        after = (before || 0) + 1;
        what = `A conta passa de ${before || 0} para ${after}.`;
      } else {
        after = (before || 0) + cents(value);
        what = `${single ? `Chega o total da <code>${esc(id)}</code>: ` : ""}<code>${money(before || 0)} + ${esc(value)} = ${money(after)}</code>.`;
      }
      boxes.set(k, after);
      push(intro + what, { item: i, on: k, taken: i + 1 });
    });
    const result = single ? money(boxes.get("sum")) : `{${Array.from(boxes, ([k, v]) => `${k}=${show(v)}`).join(", ")}}`;
    push(single ? "Acabaram as encomendas. O que está na caixa é o resultado."
      : `Acabaram as encomendas: ${boxes.size} caixas, uma por cada key que apareceu. O <code>Map</code> é isto, sem ordem garantida.`,
      { taken: d.items.length, end: true, ret: result });
    steps.forEach(s => { s.show = show; });
    return steps;
  }

  function build(root) {
    const d = JSON.parse(root.querySelector('script[type="application/json"]').textContent);
    const modes = (root.dataset.modes || "reduce groupingBy").split(" ");
    root.innerHTML = "";
    root.tabIndex = 0;
    let mode = modes[0], steps = [], i = 0, timer = null;

    const pick = el("div", "ss-bar");
    const picks = modes.map(m => {
      const b = el("button", null, LABELS[m]);
      b.onclick = () => { stop(); choose(m); };
      pick.appendChild(b);
      return [m, b];
    });
    const call = el("pre", "st-call");
    const area = el("div", "gb-area");
    const queue = el("div", "gb-queue"), out = el("div", "gb-boxes");
    area.append(queue, out);
    const say = el("p", "ss-say");
    say.setAttribute("aria-live", "polite");
    const bar = el("div", "ss-bar");
    const bPrev = el("button", null, "◀ Anterior");
    const bNext = el("button", "ss-primary", "Seguinte ▶");
    const bAuto = el("button", null, "Auto");
    const bReset = el("button", null, "⟲ Recomeçar");
    const count = el("span", "ss-count");
    bar.append(bPrev, bNext, bAuto, bReset, count);
    const ret = el("p", "ss-ret gb-ret");
    root.append(pick, call, area, say, ret, bar);

    function choose(m) {
      mode = m;
      steps = makeSteps(d, m);
      picks.forEach(([k, b]) => { b.classList.toggle("ss-primary", k === m); b.setAttribute("aria-pressed", String(k === m)); });
      call.textContent = codeOf(d, m);
      go(0);
    }
    function render() {
      const s = steps[i];
      queue.replaceChildren(...d.items.map(([id, key, value], n) => el("div",
        "gb-item" + (n === s.item ? " gb-on" : n < s.taken ? " gb-done" : ""),
        `<code>${esc(id)}</code> <span>${esc(key)}</span> <span>${esc(value)}</span>`)));
      out.replaceChildren(...s.boxes.map(([k, v]) => el("div", "gb-box" + (k === s.on ? " gb-on" : ""),
        `<span class="gb-key">${esc(k)}</span><code>${esc(s.show(v))}</code>`)));
      if (!s.boxes.length) out.appendChild(el("p", "ss-empty", "nenhuma caixa"));
      say.innerHTML = s.say;
      ret.textContent = s.ret != null ? "devolve " + s.ret : "";
      ret.style.visibility = s.ret != null ? "visible" : "hidden";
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
      timer = setInterval(() => { if (i >= steps.length - 1) stop(); else go(i + 1); }, 2600);
    };
    root.addEventListener("keydown", e => {
      if (e.key === "ArrowRight") { stop(); go(i + 1); e.preventDefault(); }
      if (e.key === "ArrowLeft") { stop(); go(i - 1); e.preventDefault(); }
    });
    choose(mode);
  }
  document.addEventListener("DOMContentLoaded", () => document.querySelectorAll(".group-sim").forEach(build));
})();
