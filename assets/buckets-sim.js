/* buckets-sim: um HashMap<String, …> por dentro, passo a passo, com os hash codes verdadeiros do Java.
 *
 * Uso no HTML (estilos em assets/style.css, secção "buckets-sim"):
 *   <div class="buckets-sim" data-buckets="16" data-more="HAT BAG PEN">
 *     <script type="application/json">
 *       [ ["put", "MUG", 5], ["get", "MUG"], ["get", "CUP", "Texto extra opcional no 1.º passo"] ]
 *     </script>
 *   </div>
 *
 * - Os passos e os textos são gerados a partir das operações; put aceita um 4.º elemento e get um 3.º, com texto extra.
 * - Calcula String.hashCode() e a mistura do JDK (h ^ h >>> 16), por isso os buckets são os do HashMap real.
 * - Duplica os buckets quando size > 0,75 × buckets, como o JDK. data-buckets tem de ser potência de 2.
 * - No fim, o aluno pode fazer put/get com keys suas; data-more dá um botão que mete vários SKUs de uma vez.
 */
(function () {
  function el(tag, cls, html) {
    const e = document.createElement(tag);
    if (cls) e.className = cls;
    if (html != null) e.innerHTML = html;
    return e;
  }
  const esc = s => String(s).replace(/&/g, "&amp;").replace(/</g, "&lt;").replace(/>/g, "&gt;").replace(/"/g, "&quot;");
  function hashCode(s) {
    let h = 0;
    for (let i = 0; i < s.length; i++) h = (Math.imul(31, h) + s.charCodeAt(i)) | 0;
    return h;
  }
  const indexFor = (key, n) => { const h = hashCode(key); return (h ^ (h >>> 16)) & (n - 1); };
  const copy = t => t.map(b => b.map(e => ({ k: e.k, v: e.v })));
  const sizeOf = t => t.reduce((a, b) => a + b.length, 0);

  function run(table, op, steps) {
    const [kind, key] = op;
    const isPut = kind === "put";
    const value = isPut ? op[2] : null;
    const extra = isPut ? op[3] : op[2];
    const call = isPut ? `put("${esc(key)}", ${esc(value)})` : `get("${esc(key)}")`;
    const i = indexFor(key, table.length);
    const push = (say, o) => steps.push(Object.assign({ call, say, table: copy(table), bucket: i }, o));

    push(`<code>"${esc(key)}".hashCode()</code> dá <code>${hashCode(key)}</code>. Com ${table.length} buckets, calha no <strong>bucket ${i}</strong>.` +
      (extra ? " " + extra : ""));

    const bucket = table[i];
    const pos = bucket.findIndex(e => e.k === key);
    const seen = (pos < 0 ? bucket : bucket.slice(0, pos + 1)).map(e => `<code>${esc(e.k)}</code>`).join(", ");
    if (!isPut) {
      if (pos >= 0) push(`Compara só com o que está neste bucket: ${seen}. O <code>equals</code> deu <code>true</code>: encontrou.`, { mark: key, ret: String(bucket[pos].v) });
      else if (bucket.length) push(`Compara com ${seen}: nenhum é igual. Não procura em mais lado nenhum.`, { ret: "null" });
      else push("O bucket está vazio: a resposta sai sem comparar nada.", { ret: "null" });
      return table;
    }
    if (pos >= 0) {
      const old = bucket[pos].v;
      bucket[pos].v = value;
      push(`A key já cá está (<code>equals</code> deu <code>true</code>): o value é substituído.`, { mark: key, ret: String(old) });
    } else if (bucket.length) {
      bucket.push({ k: key, v: value });
      push(`Já cá está ${seen}, mas o <code>equals</code> dá <code>false</code>. É uma <strong>collision</strong>: ficam no mesmo bucket.`, { mark: key, ret: "null" });
    } else {
      bucket.push({ k: key, v: value });
      push("O bucket está vazio: o par fica aqui, sem comparar nada.", { mark: key, ret: "null" });
    }
    if (sizeOf(table) > table.length * 0.75) {
      const n = table.length * 2;
      const bigger = Array.from({ length: n }, () => []);
      table.forEach(b => b.forEach(e => bigger[indexFor(e.k, n)].push(e)));
      steps.push({ call: "resize", table: copy(bigger), bucket: -1,
        say: `<strong>Resize:</strong> ${sizeOf(bigger)} pares passam de 75 % de ${table.length}. O <code>HashMap</code> duplica para ${n} buckets e volta a arrumar tudo.` });
      return bigger;
    }
    return table;
  }

  function build(root) {
    const ops = JSON.parse(root.querySelector('script[type="application/json"]').textContent);
    const start = parseInt(root.dataset.buckets || "16", 10);
    const more = (root.dataset.more || "").split(" ").filter(Boolean);
    root.innerHTML = "";
    root.tabIndex = 0;

    const steps = [{ call: "new HashMap<>()", say: `Um <code>HashMap</code> vazio: ${start} buckets, nenhum par.`,
      table: Array.from({ length: start }, () => []), bucket: -1 }];
    let table = copy(steps[0].table);
    ops.forEach(op => { table = run(table, op, steps); });

    const head = el("div", "bs-head");
    const call = el("code", "bs-call");
    const ret = el("span", "ss-ret");
    const info = el("span", "bs-info");
    head.append(call, ret, info);
    const grid = el("div", "bs-grid");
    const say = el("p", "ss-say");
    say.setAttribute("aria-live", "polite");

    const bar = el("div", "ss-bar");
    const bPrev = el("button", null, "◀ Anterior");
    const bNext = el("button", "ss-primary", "Seguinte ▶");
    const bAuto = el("button", null, "Auto");
    const bReset = el("button", null, "⟲ Recomeçar");
    const count = el("span", "ss-count");
    bar.append(bPrev, bNext, bAuto, bReset, count);

    const own = el("div", "ss-bar bs-own");
    const kIn = el("input"); kIn.placeholder = "key"; kIn.setAttribute("aria-label", "key"); kIn.maxLength = 14;
    const vIn = el("input"); vIn.placeholder = "value"; vIn.type = "number"; vIn.setAttribute("aria-label", "value");
    const bPut = el("button", null, "put");
    const bGet = el("button", null, "get");
    own.append(el("span", "bs-info", "Experimenta tu:"), kIn, vIn, bPut, bGet);
    root.append(head, grid, say, bar, own);

    let i = 0, timer = null;
    function render() {
      const s = steps[i];
      call.textContent = s.call;
      ret.textContent = s.ret != null ? "devolve " + s.ret : "";
      ret.style.visibility = s.ret != null ? "visible" : "hidden";
      info.textContent = `size ${sizeOf(s.table)} · ${s.table.length} buckets`;
      grid.innerHTML = "";
      s.table.forEach((b, k) => {
        const cell = el("div", "bs-bucket" + (k === s.bucket ? " bs-on" : ""));
        cell.appendChild(el("span", "bs-num", String(k)));
        b.forEach(e => cell.appendChild(el("div", "bs-entry" + (k === s.bucket && e.k === s.mark ? " bs-mark" : ""),
          `<code>${esc(e.k)}</code><span>${esc(e.v)}</span>`)));
        grid.appendChild(cell);
      });
      say.innerHTML = s.say;
      count.textContent = "passo " + (i + 1) + " de " + steps.length;
      bPrev.disabled = i === 0;
      bNext.disabled = i === steps.length - 1;
    }
    function go(n) { if (n >= 0 && n < steps.length) { i = n; render(); } }
    function stop() { clearInterval(timer); timer = null; bAuto.textContent = "Auto"; }
    function add(list) {
      stop();
      const first = steps.length;
      list.forEach(op => { table = run(table, op, steps); });
      go(first);
    }
    bPrev.onclick = () => { stop(); go(i - 1); };
    bNext.onclick = () => { stop(); go(i + 1); };
    bReset.onclick = () => { stop(); go(0); };
    bAuto.onclick = () => {
      if (timer) return stop();
      if (i === steps.length - 1) go(0);
      bAuto.textContent = "Pausa";
      timer = setInterval(() => { if (i >= steps.length - 1) stop(); else go(i + 1); }, 2600);
    };
    bPut.onclick = () => { if (kIn.value) add([["put", kIn.value, vIn.value === "" ? 1 : Number(vIn.value)]]); };
    bGet.onclick = () => { if (kIn.value) add([["get", kIn.value]]); };
    if (more.length) {
      const bMore = el("button", null, `put de mais ${more.length} SKUs`);
      bMore.onclick = () => { bMore.disabled = true; add(more.map(k => ["put", k, 1])); stop(); go(steps.length - 1); };
      own.appendChild(bMore);
    }
    root.addEventListener("keydown", e => {
      if (e.target.tagName === "INPUT") return;
      if (e.key === "ArrowRight") { stop(); go(i + 1); e.preventDefault(); }
      if (e.key === "ArrowLeft") { stop(); go(i - 1); e.preventDefault(); }
    });
    render();
  }
  document.addEventListener("DOMContentLoaded", () => document.querySelectorAll(".buckets-sim").forEach(build));
})();
