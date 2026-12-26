/* stream-sim: um stream pipeline, elemento a elemento, com terminal operation à escolha.
 *
 * Uso no HTML (estilos em assets/style.css, secção "stream-sim"):
 *   <div class="stream-sim" data-terminals="none toList findFirst">
 *     <script type="application/json">
 *       { "source": "orders",
 *         "items": [ ["A-1", "por pagar"], ["A-2", "paga"] ],
 *         "stages": [
 *           { "op": "filter", "code": "order -> order.paid()", "out": [false, true] },
 *           { "op": "map",    "code": "order -> order.id()",   "out": [null, "\"A-2\""] } ] }
 *     </script>
 *   </div>
 *
 * - Cada linha é um elemento, cada coluna uma operation. Os passos e os textos são gerados.
 * - "out" de um filter: true/false por elemento. De um map: o valor (null se o elemento não lá chega).
 * - Terminais: none (nada corre), toList, findFirst (para no primeiro que passa).
 * - Não simula sorted, que precisa de todos os elementos antes de deixar passar o primeiro.
 */
(function () {
  function el(tag, cls, html) {
    const e = document.createElement(tag);
    if (cls) e.className = cls;
    if (html != null) e.innerHTML = html;
    return e;
  }
  const esc = s => String(s).replace(/&/g, "&amp;").replace(/</g, "&lt;").replace(/>/g, "&gt;");

  function makeSteps(d, terminal) {
    const cells = {}, result = [], steps = [];
    const push = (say, o) => steps.push(Object.assign({ say, cells: Object.assign({}, cells), result: result.slice(), row: -1, col: -1 }, o));
    if (terminal === "none") {
      push("Sem terminal operation, não corre nada. O pipeline está montado, mas nenhum elemento saiu da lista.", { end: true });
      return steps;
    }
    push(`O <code>${terminal}()</code> é a terminal operation: é ele que põe tudo a andar. Prevê: que quadrado se preenche primeiro, e qual vem a seguir?`);
    for (let r = 0; r < d.items.length; r++) {
      const id = `<code>${esc(d.items[r][0])}</code>`;
      let value = d.items[r][0], alive = true;
      for (let c = 0; c < d.stages.length && alive; c++) {
        const s = d.stages[c], out = s.out[r];
        if (s.op === "filter") {
          cells[r + "," + c] = out ? "✓ passa" : "✕ fica de fora";
          alive = out;
          push(out ? `A ${id} passa no <code>filter</code>. Prevê: segue já para a coluna seguinte, ou espera pelas outras?`
                   : `A ${id} não passa: não chega à coluna seguinte.` + (r < d.items.length - 1 ? " Vem a próxima." : ""), { row: r, col: c });
        } else {
          value = out;
          cells[r + "," + c] = "→ " + out;
          push(`A mesma ${id} segue logo para o <code>map</code>, que a transforma em <code>${esc(out)}</code>. Não esperou pelas outras.`, { row: r, col: c });
        }
      }
      if (!alive) continue;
      result.push(value);
      cells[r + "," + d.stages.length] = String(value);
      if (terminal === "findFirst") {
        push(`O <code>findFirst()</code> já tem o que queria, e para. ` + (r < d.items.length - 1 ? "As que faltam nem chegam a ser vistas." : ""),
          { row: r, col: d.stages.length, end: true, ret: `Optional[${String(value).replace(/"/g, "")}]` });
        return steps;
      }
      push(`Chegou ao fim: o <code>toList()</code> guarda <code>${esc(value)}</code>.`, { row: r, col: d.stages.length });
    }
    push(terminal === "findFirst" ? "Nenhum elemento passou." : "A lista chegou ao fim. Cada elemento fez o caminho todo antes de o seguinte sair.",
      { end: true, ret: terminal === "findFirst" ? "Optional.empty" : `[${result.join(", ").replace(/"/g, "")}]` });
    return steps;
  }

  function build(root) {
    const d = JSON.parse(root.querySelector('script[type="application/json"]').textContent);
    const terminals = (root.dataset.terminals || "toList").split(" ");
    root.innerHTML = "";
    root.tabIndex = 0;
    let terminal = terminals[0], steps = [], i = 0, timer = null;

    const pick = el("div", "ss-bar st-pick");
    pick.appendChild(el("span", "bs-info", "Terminal operation:"));
    const picks = terminals.map(t => {
      const b = el("button", null, t === "none" ? "nenhuma" : t + "()");
      b.onclick = () => { stop(); choose(t); };
      pick.appendChild(b);
      return [t, b];
    });
    const call = el("pre", "st-call");
    const wrap = el("div", "st-wrap");
    const say = el("p", "ss-say");
    say.setAttribute("aria-live", "polite");
    const bar = el("div", "ss-bar");
    const bPrev = el("button", null, "◀ Anterior");
    const bNext = el("button", "ss-primary", "Seguinte ▶");
    const bAuto = el("button", null, "Auto");
    const bReset = el("button", null, "⟲ Recomeçar");
    const ret = el("span", "ss-ret");
    const count = el("span", "ss-count");
    bar.append(bPrev, bNext, bAuto, bReset, ret, count);
    root.append(pick, call, wrap, say, bar);

    function choose(t) {
      terminal = t;
      steps = makeSteps(d, t);
      picks.forEach(([k, b]) => { b.classList.toggle("ss-primary", k === t); b.setAttribute("aria-pressed", String(k === t)); });
      call.textContent = d.source + ".stream()" + d.stages.map(s => `\n    .${s.op}(${s.code})`).join("") + (t === "none" ? ";" : `\n    .${t}();`);
      go(0);
    }
    function render() {
      const s = steps[i], cols = d.stages.length + (terminal === "none" ? 0 : 1);
      const table = el("table", "st-table");
      const head = el("tr");
      head.appendChild(el("th", null, esc(d.source)));
      d.stages.forEach(x => head.appendChild(el("th", null, esc(x.op))));
      if (terminal !== "none") head.appendChild(el("th", null, terminal));
      table.appendChild(head);
      d.items.forEach((item, r) => {
        const seen = Object.keys(s.cells).some(k => k.startsWith(r + ","));
        const tr = el("tr", s.end && !seen ? "st-unseen" : "");
        tr.appendChild(el("td", null, `<code>${esc(item[0])}</code> <span class="bs-info">${esc(item[1] || "")}</span>`));
        for (let c = 0; c < cols; c++) {
          const v = s.cells[r + "," + c];
          const cls = "st-cell" + (r === s.row && c === s.col ? " st-on" : "") + (v && v.startsWith("✕") ? " st-no" : v ? " st-yes" : "");
          tr.appendChild(el("td", cls, v ? esc(v) : ""));
        }
        table.appendChild(tr);
      });
      wrap.replaceChildren(table);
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
    choose(terminal);
  }
  document.addEventListener("DOMContentLoaded", () => document.querySelectorAll(".stream-sim").forEach(build));
})();
