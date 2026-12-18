/* Explorador de bits: um inteiro com sinal (two's complement) que o aluno pode mexer.
 *
 * Uso no HTML (estilos em assets/style.css, secção "bits"):
 *   <div class="bits" data-bits="8" data-type="byte" data-value="5"></div>
 *
 * - Clicar num bit liga/desliga-o; o valor decimal atualiza-se.
 * - Botões: +1, −1, MIN, MAX, 0. O +1 em MAX mostra o overflow (dá a volta para MIN).
 * - O primeiro bit (o da esquerda) é o bit do sinal e vale −2^(n−1); os outros valem +2^k.
 * - Até 16 bits fica legível; para mais, usar só como ilustração.
 */
(function () {
  function el(tag, cls, html) {
    const e = document.createElement(tag);
    if (cls) e.className = cls;
    if (html != null) e.innerHTML = html;
    return e;
  }

  function build(root) {
    const n = parseInt(root.dataset.bits || "8", 10);
    const type = root.dataset.type || "";
    const min = -(2 ** (n - 1)), max = 2 ** (n - 1) - 1;
    let value = parseInt(root.dataset.value || "0", 10);
    root.tabIndex = 0;
    root.innerHTML = "";

    const head = el("div", "bt-head", (type ? "<code>" + type + "</code> · " : "") + n + " bits · de <code>" + min + "</code> a <code>" + max + "</code>");
    const row = el("div", "bt-row");
    const cells = [];
    for (let k = n - 1; k >= 0; k--) {
      const weight = k === n - 1 ? -(2 ** k) : 2 ** k;
      const c = el("button", "bt-bit" + (k === n - 1 ? " bt-sign" : ""));
      c.innerHTML = "<span class='bt-v'>0</span><span class='bt-w'>" + (weight > 0 ? "+" : "") + weight + "</span>";
      c.onclick = () => { setBits(toBits() ^ (1 << k)); note.innerHTML = "&nbsp;"; };
      cells.push({ k, c });
      row.appendChild(c);
    }
    const out = el("div", "bt-out");
    const note = el("p", "bt-note", "&nbsp;");
    const bar = el("div", "ss-bar");
    const mk = (label, fn) => { const b = el("button", null, label); b.onclick = fn; bar.appendChild(b); return b; };
    mk("−1", () => step(-1));
    mk("+1", () => step(1));
    mk("0", () => { value = 0; note.innerHTML = "&nbsp;"; render(); });
    mk("MIN", () => { value = min; note.innerHTML = "O mais negativo: só o bit do sinal ligado."; render(); });
    mk("MAX", () => { value = max; note.innerHTML = "O maior: bit do sinal a 0, todos os outros a 1. Prevê o que dá <strong>+1</strong>."; render(); });

    [head, row, out, note, bar].forEach(x => root.appendChild(x));

    const mask = (2 ** n) - 1;
    function toBits() { return value & mask; }
    function setBits(bits) { value = (bits & (1 << (n - 1))) ? bits - 2 ** n : bits; render(); }
    function step(d) {
      const next = value + d;
      if (next > max) { value = min; note.innerHTML = "<strong>Overflow!</strong> <code>" + max + " + 1</code> deu a volta para <code>" + min + "</code>. O Java não avisa."; }
      else if (next < min) { value = max; note.innerHTML = "<strong>Overflow!</strong> <code>" + min + " − 1</code> deu a volta para <code>" + max + "</code>."; }
      else { value = next; note.innerHTML = "&nbsp;"; }
      render();
    }
    function render() {
      const bits = toBits();
      cells.forEach(({ k, c }) => {
        const on = (bits >> k) & 1;
        c.classList.toggle("bt-on", !!on);
        c.querySelector(".bt-v").textContent = on;
      });
      out.innerHTML = "valor: <code>" + value + "</code>";
    }
    root.addEventListener("keydown", e => {
      if (e.key === "ArrowUp" || e.key === "ArrowRight") { step(1); e.preventDefault(); }
      if (e.key === "ArrowDown" || e.key === "ArrowLeft") { step(-1); e.preventDefault(); }
    });
    render();
  }

  document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll(".bits").forEach(build);
  });
})();
