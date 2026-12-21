/* Animação passo a passo da call stack: código + stack de frames + consola.
 *
 * Uso no HTML (estilos em assets/style.css, secção "stack-sim"):
 *   <div class="stack-sim">
 *     <pre><code class="language-java">...código, uma instrução por linha...</code></pre>
 *     <script type="application/json">
 *       [
 *         { "line": 2, "say": "Texto do passo (HTML permitido).",
 *           "stack": [ { "name": "main", "at": 2 },
 *                      { "name": "printOrder", "vars": [["total", "75.00"]] } ],
 *           "out": "linha impressa na consola (opcional)",
 *           "ret": "2.99 (opcional: valor devolvido a mostrar)" },
 *         ...
 *       ]
 *     </script>
 *   </div>
 *
 * - "line" é 1-based e marca a linha a executar.
 * - "stack" vai do fundo (main) para o topo; o último é o frame atual.
 *   "at" num frame de baixo indica a linha onde ficou parado à espera.
 * - Push/pop são animados comparando o tamanho da stack com o passo anterior.
 * - Heap (opcional): se algum passo tiver "heap", aparece um painel Heap por baixo da stack.
 *   O título do painel muda com data-heap-title="..." no div (ex.: "Classes carregadas", na Lição 21).
 *     "heap": [ { "id": "#1", "type": "BigDecimal[]", "cells": ["33.34", "null", "null"],
 *                 "mark": [0], "note": "texto curto opcional" } ]
 *   Para um object com fields, usa "fields" em vez de "cells" (cada célula mostra o nome do field):
 *     "heap": [ { "id": "#1", "type": "GiftCard", "fields": [["code", "XMAS-001"], ["balance", "30.00"]], "mark": [1] } ]
 *   "mark" destaca as células alteradas neste passo. Nas variáveis, um valor como "→ #1"
 *   representa uma reference (referência) para o objeto #1 do heap.
 * - Controlos: botões, setas ← → do teclado (com o foco no componente) e "Auto".
 */
(function () {
  function el(tag, cls, html) {
    const e = document.createElement(tag);
    if (cls) e.className = cls;
    if (html != null) e.innerHTML = html;
    return e;
  }

  function build(root) {
    const pre = root.querySelector("pre");
    const data = JSON.parse(root.querySelector('script[type="application/json"]').textContent);
    root.tabIndex = 0;

    const grid = el("div", "ss-grid");
    const codeCol = el("div", "ss-code");
    const marker = el("div", "ss-marker");
    codeCol.appendChild(marker);
    codeCol.appendChild(pre);
    const nums = el("div", "ss-nums");
    const nLines = pre.textContent.replace(/\n$/, "").split("\n").length;
    for (let i = 1; i <= nLines; i++) nums.appendChild(el("span", null, String(i)));
    codeCol.insertBefore(nums, pre);

    const right = el("div", "ss-right");
    right.appendChild(el("div", "ss-title", "Call stack · thread <code>main</code>"));
    const stack = el("div", "ss-stack");
    right.appendChild(stack);
    const useHeap = data.some(d => d.heap);
    let heap = null;
    if (useHeap) {
      right.appendChild(el("div", "ss-title", root.dataset.heapTitle || "Heap · objetos"));
      heap = el("div", "ss-heap");
      right.appendChild(heap);
    }
    right.appendChild(el("div", "ss-title", "Consola"));
    const cons = el("pre", "out ss-console");
    right.appendChild(cons);

    grid.appendChild(codeCol);
    grid.appendChild(right);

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

    let i = 0, prevSize = 0, timer = null;

    function lineHeight() {
      const code = pre.querySelector("code") || pre;
      return parseFloat(getComputedStyle(code).lineHeight);
    }

    function renderStack(step) {
      const frames = step.stack || [];
      const size = frames.length;
      stack.innerHTML = "";
      if (size === 0) stack.appendChild(el("div", "ss-empty", "stack vazia: o programa terminou"));
      // topo primeiro
      for (let k = size - 1; k >= 0; k--) {
        const f = frames[k];
        const card = el("div", "ss-frame" + (k === size - 1 ? " ss-top" : ""));
        card.appendChild(el("div", "ss-fname", "<code>" + f.name + "</code>"));
        (f.vars || []).forEach(([n, v]) => {
          card.appendChild(el("div", "ss-var", "<code>" + n + "</code> = <code>" + v + "</code>"));
        });
        if (f.at) card.appendChild(el("div", "ss-at", "à espera na linha " + f.at));
        if (k === size - 1 && size > prevSize) card.classList.add("ss-push");
        stack.appendChild(card);
      }
      if (size < prevSize) {
        const ghost = el("div", "ss-frame ss-pop", "<div class='ss-fname'>pop</div>");
        stack.insertBefore(ghost, stack.firstChild);
        setTimeout(() => ghost.remove(), 600);
      }
      prevSize = size;
    }

    function renderHeap(step) {
      if (!heap) return;
      const objs = step.heap || [];
      heap.innerHTML = "";
      if (objs.length === 0) heap.appendChild(el("div", "ss-empty", "sem objetos"));
      objs.forEach(o => {
        const box = el("div", "ss-obj" + (o.gone ? " ss-gone" : ""));
        box.appendChild(el("div", "ss-oname", "<code>" + o.id + "</code> <span>" + (o.type || "") + "</span>"));
        if (o.cells || o.fields) {
          const row = el("div", "ss-cells");
          (o.fields || o.cells).forEach((c, k) => {
            const label = o.fields ? c[0] : "[" + k + "]";
            const value = o.fields ? c[1] : c;
            const cell = el("div", "ss-cell" + ((o.mark || []).includes(k) ? " ss-mark" : ""),
              "<span class='ss-idx'>" + label + "</span><code>" + value + "</code>");
            row.appendChild(cell);
          });
          box.appendChild(row);
        }
        if (o.note) box.appendChild(el("div", "ss-at", o.note));
        heap.appendChild(box);
      });
    }

    function render() {
      const step = data[i];
      marker.style.top = (pre.offsetTop + parseFloat(getComputedStyle(pre).paddingTop) +
        (step.line - 1) * lineHeight()) + "px";
      marker.style.height = lineHeight() + "px";
      renderStack(step);
      renderHeap(step);
      say.innerHTML = step.say + (step.ret ? " <span class='ss-ret'>return " + step.ret + "</span>" : "");
      cons.textContent = data.slice(0, i + 1).filter(s => s.out).map(s => s.out).join("\n") || " ";
      count.textContent = "passo " + (i + 1) + " de " + data.length;
      bPrev.disabled = i === 0;
      bNext.disabled = i === data.length - 1;
    }

    function go(n) {
      if (n < 0 || n >= data.length) return;
      if (n < i) prevSize = data[n].stack.length; // recuar sem animações
      i = n; render();
    }
    function stopAuto() { clearInterval(timer); timer = null; bAuto.textContent = "Auto"; }

    bPrev.onclick = () => { stopAuto(); go(i - 1); };
    bNext.onclick = () => { stopAuto(); go(i + 1); };
    bReset.onclick = () => { stopAuto(); prevSize = 0; i = 0; render(); };
    bAuto.onclick = () => {
      if (timer) return stopAuto();
      if (i === data.length - 1) { prevSize = 0; i = 0; render(); }
      bAuto.textContent = "Pausa";
      timer = setInterval(() => { if (i >= data.length - 1) stopAuto(); else go(i + 1); }, 2600);
    };
    root.addEventListener("keydown", e => {
      if (e.key === "ArrowRight") { stopAuto(); go(i + 1); e.preventDefault(); }
      if (e.key === "ArrowLeft") { stopAuto(); go(i - 1); e.preventDefault(); }
    });

    render();
    // o realce de sintaxe e as fontes podem mudar alturas depois de carregar
    window.addEventListener("load", render);
    setTimeout(render, 1500);
  }

  document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll(".stack-sim").forEach(build);
  });
})();
