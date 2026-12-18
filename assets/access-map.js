/* access-map: quem consegue usar um member, conforme o access modifier (modificador de acesso).
 *
 * O aluno escolhe um modifier, marca a previsão em cada class (clique: ? → ✓ compila → ✗ não compila)
 * e carrega em "Verificar". Nas classes onde não compila aparece a mensagem exata do javac.
 *
 * Uso no HTML (estilos em assets/style.css, secção "access-map"):
 *   <div class="access-map">
 *     <script type="application/json">
 *     {
 *       "member": "fee()",                         // nome usado nas mensagens do javac
 *       "kind": "method",                          // "method" (omissão) ou "field"
 *       "owner": "Payment",                        // class que declara o member
 *       "decl": "{mod}BigDecimal fee() { ... }",   // {mod} é trocado pelo modifier escolhido
 *       "packages": [
 *         { "name": "shop.payments", "classes": [
 *             { "name": "Payment", "role": "owner" },
 *             { "name": "CardPayment", "role": "sub" },   // subclass do owner
 *             { "name": "Masking" } ] },
 *         { "name": "shop.giftcards", "classes": [ { "name": "GiftCardPayment", "role": "sub" } ] }
 *       ],
 *       "start": "public"                          // opcional: modifier inicial
 *     }
 *     </script>
 *   </div>
 *
 * Roles: "owner" (declara; sempre acessível), "sub" (subclass do owner), "nested" (class aninhada
 * dentro do owner: vê até o private). Sem role: uma class qualquer.
 * Regras (JLS §6.6): private → só dentro da class de topo; sem modifier → o mesmo package;
 * protected → o mesmo package e as subclasses (no próprio object); public → todos.
 * Mensagens confirmadas no javac do JDK 25. Um method que a subclass não herda (private, ou sem
 * modifier noutro package) dá "cannot find symbol" quando ela o chama no próprio object; um field dá
 * "has private access" / "is not public".
 */
(function () {
  const MODS = [
    { key: "private", label: "private", word: "private " },
    { key: "package", label: "sem modifier", word: "" },
    { key: "protected", label: "protected", word: "protected " },
    { key: "public", label: "public", word: "public " }
  ];

  function el(tag, cls, html) {
    const e = document.createElement(tag);
    if (cls) e.className = cls;
    if (html != null) e.innerHTML = html;
    return e;
  }
  const esc = s => String(s).replace(/&/g, "&amp;").replace(/</g, "&lt;");

  function allowed(mod, cls, pkg, ownerPkg) {
    if (cls.role === "owner" || cls.role === "nested") return true;
    if (mod === "public") return true;
    if (mod === "private") return false;
    if (mod === "package") return pkg === ownerPkg;
    return pkg === ownerPkg || cls.role === "sub"; // protected
  }

  function error(mod, d, cls) {
    if (cls.role === "sub" && d.kind !== "field" && mod !== "protected")
      return `cannot find symbol · symbol: method ${d.member} (não é herdado)`;
    if (mod === "private") return `${d.member} has private access in ${d.owner}`;
    if (mod === "package") return `${d.member} is not public in ${d.owner}; cannot be accessed from outside package`;
    return `${d.member} has protected access in ${d.owner}`;
  }

  function build(root) {
    const d = JSON.parse(root.querySelector('script[type="application/json"]').textContent);
    const ownerPkg = d.packages.find(p => p.classes.some(c => c.role === "owner")).name;
    let mod = d.start || "public";

    root.innerHTML = "";
    const modBar = el("div", "am-mods");
    modBar.appendChild(el("span", "am-k", "Modifier:"));
    const modBtns = MODS.map(m => {
      const b = el("button", null, m.label);
      b.type = "button";
      b.onclick = () => { mod = m.key; reset(); };
      modBar.appendChild(b);
      return b;
    });
    root.appendChild(modBar);

    const decl = el("pre", "am-decl");
    root.appendChild(decl);
    root.appendChild(el("p", "am-prompt",
      "Prevê: em que classes compila uma chamada a <code>" + esc(d.member) + "</code>? Clica em cada class para marcar ✓ ou ✗."));

    const grid = el("div", "am-pkgs");
    const chips = [];
    d.packages.forEach(p => {
      const box = el("div", "am-pkg");
      box.appendChild(el("div", "am-pname", "package <code>" + esc(p.name) + "</code>"));
      p.classes.forEach(c => {
        const chip = el("button", "am-class");
        chip.type = "button";
        const role = c.role === "owner" ? "declara" : c.role === "sub" ? "subclass" : c.role === "nested" ? "aninhada" : "";
        chip.innerHTML = "<span class='am-mark'>?</span><code>" + esc(c.name) + "</code>" +
          (role ? "<span class='am-role'>" + role + "</span>" : "") + "<span class='am-err'></span>";
        const item = { chip, cls: c, pkg: p.name, guess: null };
        if (c.role === "owner") {
          chip.disabled = true;
          chip.classList.add("am-owner");
          chip.querySelector(".am-mark").textContent = "✓";
        } else {
          chip.onclick = () => {
            if (root.classList.contains("am-done")) return;
            item.guess = item.guess === null ? true : item.guess === true ? false : null;
            chip.querySelector(".am-mark").textContent = item.guess === null ? "?" : item.guess ? "✓" : "✗";
            chip.classList.toggle("am-yes", item.guess === true);
            chip.classList.toggle("am-no", item.guess === false);
          };
          chips.push(item);
        }
        box.appendChild(chip);
      });
      grid.appendChild(box);
    });
    root.appendChild(grid);

    const bar = el("div", "am-bar");
    const check = el("button", "am-check", "Verificar");
    const again = el("button", null, "Recomeçar");
    check.type = again.type = "button";
    const score = el("span", "am-score");
    score.setAttribute("aria-live", "polite");
    bar.append(check, again, score);
    root.appendChild(bar);

    function reset() {
      root.classList.remove("am-done");
      modBtns.forEach((b, k) => b.classList.toggle("am-on", MODS[k].key === mod));
      const word = MODS.find(m => m.key === mod).word;
      decl.innerHTML = "<code>" + esc(d.decl.replace("{mod}", word)) + "</code>";
      chips.forEach(it => {
        it.guess = null;
        it.chip.classList.remove("am-yes", "am-no", "am-ok", "am-bad", "am-denied");
        it.chip.querySelector(".am-mark").textContent = "?";
        it.chip.querySelector(".am-err").textContent = "";
      });
      score.textContent = "";
    }

    check.onclick = () => {
      if (chips.some(it => it.guess === null)) {
        score.textContent = "Marca primeiro todas as classes (✓ ou ✗).";
        return;
      }
      let right = 0;
      chips.forEach(it => {
        const ok = allowed(mod, it.cls, it.pkg, ownerPkg);
        if (it.guess === ok) right++;
        it.chip.classList.add(it.guess === ok ? "am-ok" : "am-bad");
        it.chip.classList.toggle("am-denied", !ok);
        it.chip.querySelector(".am-mark").textContent = ok ? "✓" : "✗";
        it.chip.querySelector(".am-err").textContent = ok ? "compila" : error(mod, d, it.cls);
      });
      root.classList.add("am-done");
      score.textContent = `${right} de ${chips.length} certas` +
        (right === chips.length ? ". Experimenta outro modifier." : ". Verde: previste bem; vermelho: previste mal.");
    };
    again.onclick = reset;
    reset();
  }

  document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll(".access-map").forEach(build);
  });
})();
