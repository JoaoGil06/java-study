/* Animação passo a passo da avaliação de uma expressão (expression).
 *
 * Uso no HTML (estilos em assets/style.css, secção "expr-sim"; os botões reutilizam .ss-bar):
 *   <div class="expr-sim">
 *     <script type="application/json">
 *       { "context": "int i = 0;",
 *         "steps": [
 *           { "expr": "<mark>\"Installment \" + i</mark> + 1",
 *             "say": "Texto do passo (HTML permitido).",
 *             "type": "String (opcional: tipo do valor marcado)" },
 *           ...
 *         ] }
 *     </script>
 *   </div>
 *
 * - "expr" é HTML: <mark> destaca a parte que vai ser avaliada neste passo.
 * - O último passo costuma mostrar o resultado final.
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
    const data = JSON.parse(root.querySelector('script[type="application/json"]').textContent);
    const steps = data.steps;
    root.tabIndex = 0;
    root.innerHTML = "";

    if (data.context) root.appendChild(el("div", "es-context", "<code>" + data.context + "</code>"));
    const expr = el("div", "es-expr");
    const type = el("div", "es-type");
    const say = el("p", "ss-say");
    const bar = el("div", "ss-bar");
    const bPrev = el("button", null, "◀ Anterior");
    const bNext = el("button", "ss-primary", "Seguinte ▶");
    const bAuto = el("button", null, "Auto");
    const bReset = el("button", null, "⟲ Recomeçar");
    const count = el("span", "ss-count");
    [bPrev, bNext, bAuto, bReset, count].forEach(b => bar.appendChild(b));
    [expr, type, say, bar].forEach(x => root.appendChild(x));

    let i = 0, timer = null;

    function render() {
      const s = steps[i];
      expr.innerHTML = "<code>" + s.expr + "</code>";
      expr.classList.remove("es-flash"); void expr.offsetWidth; expr.classList.add("es-flash");
      type.innerHTML = s.type ? "tipo do valor marcado: <code>" + s.type + "</code>" : "&nbsp;";
      say.innerHTML = s.say;
      count.textContent = "passo " + (i + 1) + " de " + steps.length;
      bPrev.disabled = i === 0;
      bNext.disabled = i === steps.length - 1;
    }
    function go(n) { if (n >= 0 && n < steps.length) { i = n; render(); } }
    function stopAuto() { clearInterval(timer); timer = null; bAuto.textContent = "Auto"; }

    bPrev.onclick = () => { stopAuto(); go(i - 1); };
    bNext.onclick = () => { stopAuto(); go(i + 1); };
    bReset.onclick = () => { stopAuto(); go(0); };
    bAuto.onclick = () => {
      if (timer) return stopAuto();
      if (i === steps.length - 1) go(0);
      bAuto.textContent = "Pausa";
      timer = setInterval(() => { if (i >= steps.length - 1) stopAuto(); else go(i + 1); }, 2600);
    };
    root.addEventListener("keydown", e => {
      if (e.key === "ArrowRight") { stopAuto(); go(i + 1); e.preventDefault(); }
      if (e.key === "ArrowLeft") { stopAuto(); go(i - 1); e.preventDefault(); }
    });
    render();
  }

  document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll(".expr-sim").forEach(build);
  });
})();
