/* Animação passo a passo do Git: terminal + working tree + staging area + repositório (commits).
 *
 * Uso no HTML (estilos em assets/style.css, secção "git-sim"):
 *   <div class="git-sim">
 *     <script type="application/json">
 *       [
 *         { "cmd": "git add Cart.java",                 // comando escrito no terminal (opcional)
 *           "act": "editas o Cart.java no IntelliJ",    // ação fora do terminal (opcional, aparece como comentário)
 *           "out": "saída do comando (opcional)",
 *           "say": "Texto do passo (HTML permitido).",
 *           "wt":  [ ["Cart.java", "v2", "modified"] ],  // estado: untracked | modified | clean
 *           "idx": [ ["Cart.java", "v2", "staged"] ],    // estado: staged (diferente do HEAD) | same (igual ao HEAD)
 *           "commits": [ { "id": "59797b4", "msg": "Add cart with tests", "files": ["Cart.java v1", "CartTest.java v1"] } ],
 *           "branch": "main",                           // opcional; por omissão "main"
 *           "hl": ["idx"] }                              // áreas a destacar neste passo: wt | idx | repo
 *       ]
 *     </script>
 *   </div>
 *
 * - Os commits vão do mais antigo para o mais recente; o HEAD aponta para o último.
 * - O terminal acumula os comandos e saídas de todos os passos até ao atual.
 * - Controlos: botões, setas ← → do teclado (com o foco no componente) e "Auto".
 *   Reutiliza os estilos da barra do stack-sim (ss-bar, ss-say, ss-count).
 */
(function () {
  function el(tag, cls, html) {
    const e = document.createElement(tag);
    if (cls) e.className = cls;
    if (html != null) e.innerHTML = html;
    return e;
  }
  const esc = t => String(t).replace(/&/g, "&amp;").replace(/</g, "&lt;").replace(/>/g, "&gt;");

  const LABEL = {
    untracked: "untracked", modified: "modified", clean: "= staging",
    staged: "≠ HEAD", same: "= HEAD"
  };

  function build(root) {
    const data = JSON.parse(root.querySelector('script[type="application/json"]').textContent);
    root.tabIndex = 0;
    root.innerHTML = "";

    const term = el("pre", "gs-term");
    const areas = el("div", "gs-areas");
    const mk = (key, title, sub) => {
      const box = el("div", "gs-area gs-" + key);
      box.appendChild(el("div", "gs-title", title));
      box.appendChild(el("div", "gs-sub", sub));
      const body = el("div", "gs-body");
      box.appendChild(body);
      areas.appendChild(box);
      return { box, body };
    };
    const wt = mk("wt", "Working tree", "os ficheiros que vês no IntelliJ");
    const arrow1 = el("div", "gs-arrow", "git add →");
    areas.insertBefore(arrow1, null);
    const idx = mk("idx", "Staging area", "o próximo commit, em preparação");
    areas.appendChild(el("div", "gs-arrow", "git commit →"));
    const repo = mk("repo", "Repositório (.git)", "os commits: snapshots completos");

    const say = el("p", "ss-say");
    const bar = el("div", "ss-bar");
    const bPrev = el("button", null, "◀ Anterior");
    const bNext = el("button", "ss-primary", "Seguinte ▶");
    const bAuto = el("button", null, "Auto");
    const bReset = el("button", null, "⟲ Recomeçar");
    const count = el("span", "ss-count");
    [bPrev, bNext, bAuto, bReset, count].forEach(b => bar.appendChild(b));

    root.appendChild(el("div", "gs-label", "Terminal"));
    root.appendChild(term);
    root.appendChild(areas);
    root.appendChild(say);
    root.appendChild(bar);

    let i = 0, timer = null;

    function files(body, list, empty) {
      body.innerHTML = "";
      if (!list || list.length === 0) { body.appendChild(el("div", "ss-empty", empty)); return; }
      list.forEach(([name, ver, state]) => {
        const f = el("div", "gs-file gs-" + state);
        f.appendChild(el("code", null, esc(name)));
        if (ver) f.appendChild(el("span", "gs-ver", esc(ver)));
        f.appendChild(el("span", "gs-state", LABEL[state] || esc(state)));
        body.appendChild(f);
      });
    }

    function commits(step, prev) {
      const list = step.commits || [];
      const before = (prev && prev.commits) ? prev.commits.length : list.length;
      repo.body.innerHTML = "";
      if (list.length === 0) { repo.body.appendChild(el("div", "ss-empty", "ainda sem commits")); return; }
      for (let k = list.length - 1; k >= 0; k--) {
        const c = list[k];
        const box = el("div", "gs-commit" + (k === list.length - 1 ? " gs-head" : "") + (k >= before ? " ss-push" : ""));
        const top = el("div", "gs-ctop");
        top.appendChild(el("code", "gs-id", esc(c.id)));
        if (k === list.length - 1) top.appendChild(el("span", "gs-ref", "HEAD → " + esc(step.branch || "main")));
        box.appendChild(top);
        box.appendChild(el("div", "gs-msg", esc(c.msg)));
        if (c.files) box.appendChild(el("div", "gs-snap", c.files.map(esc).join(" · ")));
        repo.body.appendChild(box);
        if (k > 0) repo.body.appendChild(el("div", "gs-parent", "↓ parent"));
      }
    }

    function render() {
      const step = data[i];
      const lines = [];
      data.slice(0, i + 1).forEach((s, k) => {
        const cur = k === i ? " gs-cur" : "";
        if (s.act) lines.push("<span class='gs-act" + cur + "'># " + esc(s.act) + "</span>");
        if (s.cmd) lines.push("<span class='gs-cmd" + cur + "'><span class='gs-ps'>PS loja&gt;</span> " + esc(s.cmd) + "</span>");
        if (s.out) lines.push("<span class='gs-out'>" + esc(s.out).replace(/^([+-](?![+-]).*)$/gm,
          m => "<span class='" + (m[0] === "+" ? "gs-add" : "gs-del") + "'>" + m + "</span>") + "</span>");
      });
      term.innerHTML = lines.join("\n") || " ";
      term.scrollTop = term.scrollHeight;
      files(wt.body, step.wt, "vazio");
      files(idx.body, step.idx, "vazia");
      commits(step, data[i - 1]);
      [["wt", wt], ["idx", idx], ["repo", repo]].forEach(([k, a]) =>
        a.box.classList.toggle("gs-hl", (step.hl || []).includes(k)));
      say.innerHTML = step.say;
      count.textContent = "passo " + (i + 1) + " de " + data.length;
      bPrev.disabled = i === 0;
      bNext.disabled = i === data.length - 1;
    }

    function go(n) { if (n < 0 || n >= data.length) return; i = n; render(); }
    function stopAuto() { clearInterval(timer); timer = null; bAuto.textContent = "Auto"; }
    bPrev.onclick = () => { stopAuto(); go(i - 1); };
    bNext.onclick = () => { stopAuto(); go(i + 1); };
    bReset.onclick = () => { stopAuto(); go(0); };
    bAuto.onclick = () => {
      if (timer) return stopAuto();
      if (i === data.length - 1) go(0);
      bAuto.textContent = "Pausa";
      timer = setInterval(() => { if (i >= data.length - 1) stopAuto(); else go(i + 1); }, 3200);
    };
    root.addEventListener("keydown", e => {
      if (e.key === "ArrowRight") { stopAuto(); go(i + 1); e.preventDefault(); }
      if (e.key === "ArrowLeft") { stopAuto(); go(i - 1); e.preventDefault(); }
    });
    render();
  }

  document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll(".git-sim").forEach(build);
  });
})();
