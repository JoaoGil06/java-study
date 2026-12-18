/* Comparador de saída: o aluno cola a saída do programa e vê, linha a linha,
 * onde difere da especificação. Espaços ficam visíveis (·) nas linhas erradas.
 *
 * Uso no HTML (estilos em assets/style.css, secção "output-check"):
 *   <div class="output-check">
 *     <pre class="out"><code>saída esperada, exatamente</code></pre>
 *   </div>
 *
 * Para exercícios de previsão (a saída esperada não pode estar à vista), usa
 *   <div class="output-check oc-hide" data-label="Escreve aqui a tua previsão:">
 * A classe oc-hide esconde o <pre>; data-label troca o texto por cima da caixa.
 *
 * Normaliza só o que não é culpa do aluno: \r\n → \n e linhas vazias no fim.
 * Tudo o resto (espaços, maiúsculas, "€") conta.
 */
(function () {
  function el(tag, cls, text) {
    const e = document.createElement(tag);
    if (cls) e.className = cls;
    if (text != null) e.textContent = text;
    return e;
  }
  const norm = t => t.replace(/\r\n?/g, "\n").replace(/\n+$/, "").split("\n");
  const show = t => t.replace(/ /g, "·");

  function build(root) {
    const expected = norm(root.querySelector("pre").textContent);
    const label = el("div", "oc-label", root.dataset.label || "Cola aqui a saída do teu programa (tudo o que apareceu na consola):");
    const area = el("textarea", "oc-input");
    area.rows = Math.min(Math.max(expected.length, 4), 18);
    area.spellcheck = false;
    const btn = el("button", "oc-btn", "Comparar com a especificação");
    const result = el("div", "oc-result");
    root.append(label, area, btn, result);

    btn.onclick = () => {
      const got = norm(area.value);
      result.innerHTML = "";
      const n = Math.max(expected.length, got.length);
      let bad = 0;
      const table = el("div", "oc-lines");
      for (let k = 0; k < n; k++) {
        const e = expected[k], g = got[k];
        const ok = e === g;
        if (!ok) bad++;
        const row = el("div", "oc-row " + (ok ? "oc-ok" : "oc-bad"));
        row.appendChild(el("span", "oc-n", String(k + 1)));
        row.appendChild(el("span", "oc-mark", ok ? "✓" : "✗"));
        const body = el("span", "oc-body");
        if (ok) body.appendChild(el("code", null, g));
        else {
          body.appendChild(el("span", "oc-k", "esperado"));
          body.appendChild(el("code", null, e === undefined ? "(nada: linha a mais)" : show(e)));
          body.appendChild(el("span", "oc-k", "o teu"));
          body.appendChild(el("code", "oc-got", g === undefined ? "(falta esta linha)" : show(g)));
        }
        row.appendChild(body);
        table.appendChild(row);
      }
      result.appendChild(el("p", "oc-summary " + (bad ? "oc-bad" : "oc-ok"),
        bad ? bad + " linha(s) diferente(s). Nas linhas com ✗, cada · é um espaço." :
              "Igual à especificação, caractere a caractere. ✓"));
      result.appendChild(table);
    };
  }

  document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll(".output-check").forEach(build);
  });
})();
