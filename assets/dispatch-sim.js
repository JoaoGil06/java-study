/* Animação passo a passo de quem escolhe o method que corre:
 * o compiler (compile time, pelos tipos declarados) e a JVM (runtime, pela class do object).
 *
 * Uso no HTML (estilos em assets/style.css, secção "dispatch-sim"; reutiliza o código e os botões do stack-sim):
 *   <div class="dispatch-sim">
 *     <pre><code class="language-java">...código...</code></pre>
 *     <script type="application/json">
 *       { "classes": [
 *           { "name": "Payment", "tag": "abstract", "methods": ["summary()", "fee()"] },
 *           { "name": "CardPayment", "parent": "Payment", "methods": ["summary()"] }
 *         ],
 *         "steps": [
 *           { "line": 9, "phase": "compile",
 *             "lens": "O javac vê: <code>p</code> é um <code>Payment</code>",
 *             "tags": { "Payment": "tipo declarado" },
 *             "walk": [["CardPayment"], ["Payment", "fee()"]],
 *             "skip": [["ReceiptPrinter", "line(CardPayment)"]],
 *             "bytecode": "invokevirtual Payment.fee:()Ljava/math/BigDecimal;",
 *             "out": "texto impresso (opcional)",
 *             "say": "Texto do passo (HTML permitido)." }
 *         ] }
 *     </script>
 *   </div>
 *
 * - "classes": as classes a desenhar. "parent" põe a class por baixo da sua superclass.
 * - "phase": "compile" (roxo: javac) ou "run" (verde: JVM). Sem "phase" = passo de contexto.
 * - "walk": a procura, por ordem, animada uma class de cada vez.
 *   [class] = procurou ali e não encontrou (sobe); [class, method] = encontrou.
 * - "skip": methods candidatos postos de parte (riscados), por exemplo um overload que não serve.
 * - "tags": etiqueta curta numa class ("tipo declarado", "object").
 * - "bytecode": fica visível até um passo o mudar; "" limpa.
 * - Controlos: botões, setas ← → do teclado (com o foco no componente) e "Auto".
 */
(function () {
  function el(tag, cls, html) {
    const e = document.createElement(tag);
    if (cls) e.className = cls;
    if (html != null) e.innerHTML = html;
    return e;
  }

  const PHASES = {
    compile: { cls: "ds-compile", label: "Compile time · <code>javac</code> · olha para os tipos declarados" },
    run: { cls: "ds-run", label: "Runtime · JVM · olha para o object" }
  };
  const HOP_MS = 700;

  function build(root) {
    const pre = root.querySelector("pre");
    const data = JSON.parse(root.querySelector('script[type="application/json"]').textContent);
    const steps = data.steps;
    root.tabIndex = 0;

    // Coluna do código: o mesmo aspeto do stack-sim.
    const grid = el("div", "ss-grid ds-grid");
    const codeCol = el("div", "ss-code");
    const marker = el("div", "ss-marker");
    codeCol.appendChild(marker);
    const nums = el("div", "ss-nums");
    const nLines = pre.textContent.replace(/\n$/, "").split("\n").length;
    for (let i = 1; i <= nLines; i++) nums.appendChild(el("span", null, String(i)));
    codeCol.appendChild(nums);
    codeCol.appendChild(pre);

    // Coluna da direita: fase, lente, classes, bytecode, consola.
    const right = el("div", "ss-right");
    const phase = el("div", "ds-phase");
    const lens = el("div", "ds-lens");
    const forest = el("div", "ds-forest");
    const bc = el("pre", "out ds-bc");
    const cons = el("pre", "out ss-console");
    right.appendChild(phase);
    right.appendChild(lens);
    right.appendChild(el("div", "ss-title", "Classes e os seus methods"));
    right.appendChild(forest);
    right.appendChild(el("div", "ss-title", "Bytecode escrito pelo <code>javac</code>"));
    right.appendChild(bc);
    right.appendChild(el("div", "ss-title", "Consola"));
    right.appendChild(cons);
    grid.appendChild(codeCol);
    grid.appendChild(right);

    // Desenhar as classes em árvore (superclass em cima, subclasses por baixo).
    const boxes = {};
    const names = new Set(data.classes.map(c => c.name));
    const kidsOf = {};
    data.classes.forEach(c => {
      if (c.parent && names.has(c.parent)) (kidsOf[c.parent] = kidsOf[c.parent] || []).push(c);
    });
    function makeBox(c) {
      const box = el("div", "ds-class");
      const head = el("div", "ds-head");
      head.appendChild(el("code", "ds-name", c.name));
      if (c.tag) head.appendChild(el("span", "ds-kind", c.tag));
      if (c.parent) head.appendChild(el("span", "ds-kind", "extends " + c.parent));
      const note = el("span", "ds-note");
      const tag = el("span", "ds-tag");
      head.appendChild(note);
      head.appendChild(tag);
      box.appendChild(head);
      const ul = el("ul", "ds-methods");
      const methods = {};
      (c.methods || []).forEach(m => {
        const li = el("li", null, "<code>" + m + "</code>");
        methods[m] = li;
        ul.appendChild(li);
      });
      if (!(c.methods || []).length) ul.appendChild(el("li", "ds-nomethods", "sem methods próprios"));
      box.appendChild(ul);
      boxes[c.name] = { box, methods, tag, note };
      return box;
    }
    function makeTree(c) {
      const tree = el("div", "ds-tree");
      tree.appendChild(makeBox(c));
      const kids = kidsOf[c.name] || [];
      if (kids.length) {
        const row = el("div", "ds-kids");
        kids.forEach(k => row.appendChild(makeTree(k)));
        tree.appendChild(row);
      }
      return tree;
    }
    data.classes.filter(c => !c.parent || !names.has(c.parent)).forEach(c => forest.appendChild(makeTree(c)));

    const say = el("p", "ss-say");
    const bar = el("div", "ss-bar");
    const bPrev = el("button", null, "◀ Anterior");
    const bNext = el("button", "ss-primary", "Seguinte ▶");
    const bAuto = el("button", null, "Auto");
    const bReset = el("button", null, "⟲ Recomeçar");
    const count = el("span", "ss-count");
    [bPrev, bNext, bAuto, bReset, count].forEach(b => bar.appendChild(b));

    root.innerHTML = "";
    root.appendChild(grid);
    root.appendChild(say);
    root.appendChild(bar);

    let i = 0, timer = null, pending = [];

    function lineHeight() {
      const code = pre.querySelector("code") || pre;
      return parseFloat(getComputedStyle(code).lineHeight);
    }

    function clearMarks() {
      pending.forEach(clearTimeout);
      pending = [];
      Object.values(boxes).forEach(b => {
        b.box.classList.remove("ds-visit", "ds-miss", "ds-found");
        b.tag.textContent = "";
        b.note.textContent = "";
        Object.values(b.methods).forEach(li => li.classList.remove("ds-hit", "ds-skip"));
      });
    }

    function bytecodeAt(n) {
      for (let k = n; k >= 0; k--) if (steps[k].bytecode !== undefined) return steps[k].bytecode;
      return "";
    }

    function render(animate) {
      const s = steps[i];
      marker.style.top = (pre.offsetTop + parseFloat(getComputedStyle(pre).paddingTop) +
        (s.line - 1) * lineHeight()) + "px";
      marker.style.height = lineHeight() + "px";

      clearMarks();
      const ph = PHASES[s.phase];
      const phCls = ph ? ph.cls : "ds-context";
      phase.className = "ds-phase " + phCls;
      phase.innerHTML = ph ? ph.label : "Antes das chamadas";
      forest.className = "ds-forest " + phCls;
      lens.innerHTML = s.lens || "";

      Object.entries(s.tags || {}).forEach(([name, text]) => {
        if (boxes[name]) boxes[name].tag.textContent = text;
      });
      (s.skip || []).forEach(([c, m]) => {
        const b = boxes[c];
        if (b && b.methods[m]) b.methods[m].classList.add("ds-skip");
      });
      (s.walk || []).forEach(([c, m], k) => {
        const apply = () => {
          const b = boxes[c];
          if (!b) return;
          b.box.classList.add("ds-visit");
          if (m && b.methods[m]) {
            b.box.classList.add("ds-found");
            b.methods[m].classList.add("ds-hit");
          } else {
            b.box.classList.add("ds-miss");
            b.note.textContent = "não tem: sobe ↑";
          }
        };
        if (animate && k > 0) pending.push(setTimeout(apply, k * HOP_MS));
        else apply();
      });

      const code = bytecodeAt(i);
      bc.textContent = code || "(ainda nada)";
      bc.classList.toggle("ds-bc-empty", !code);
      cons.textContent = steps.slice(0, i + 1).filter(t => t.out).map(t => t.out).join("\n") || " ";
      say.innerHTML = s.say;
      count.textContent = "passo " + (i + 1) + " de " + steps.length;
      bPrev.disabled = i === 0;
      bNext.disabled = i === steps.length - 1;
    }

    function go(n, animate) {
      if (n < 0 || n >= steps.length) return;
      i = n;
      render(animate);
    }
    function stopAuto() { clearInterval(timer); timer = null; bAuto.textContent = "Auto"; }

    bPrev.onclick = () => { stopAuto(); go(i - 1, false); };
    bNext.onclick = () => { stopAuto(); go(i + 1, true); };
    bReset.onclick = () => { stopAuto(); go(0, false); };
    bAuto.onclick = () => {
      if (timer) return stopAuto();
      if (i === steps.length - 1) go(0, false);
      bAuto.textContent = "Pausa";
      timer = setInterval(() => { if (i >= steps.length - 1) stopAuto(); else go(i + 1, true); }, 3400);
    };
    root.addEventListener("keydown", e => {
      if (e.key === "ArrowRight") { stopAuto(); go(i + 1, true); e.preventDefault(); }
      if (e.key === "ArrowLeft") { stopAuto(); go(i - 1, false); e.preventDefault(); }
    });

    render(false);
    // o realce de sintaxe e as fontes podem mudar alturas depois de carregar
    window.addEventListener("load", () => render(false));
    setTimeout(() => render(false), 1500);
  }

  document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll(".dispatch-sim").forEach(build);
  });
})();
