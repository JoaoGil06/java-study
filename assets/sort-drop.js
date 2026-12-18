/* sort-drop: exercício de classificação por drag and drop (arrastar e largar).
 *
 * O aluno arrasta cada cartão para a categoria certa e carrega em "Verificar".
 * Funciona com rato, toque (pointer events) e teclado/clique:
 *   - clicar (ou Enter/Espaço) num cartão seleciona-o; clicar numa categoria coloca-o lá;
 *   - com um cartão selecionado, as teclas 1..9 colocam-no na categoria com esse número.
 *
 * Uso no HTML:
 *   <div class="sort-drop" data-prompt="Arrasta cada caso para o tipo certo.">
 *     <div class="sd-bucket" data-key="record"><code>record</code></div>
 *     <div class="sd-bucket" data-key="class"><code>class</code></div>
 *     <div class="sd-item" data-key="record" data-why="Explicação mostrada ao verificar.">Texto do caso</div>
 *     ...
 *   </div>
 *
 * data-key do item pode ter várias chaves separadas por espaço (todas aceites).
 * Os cartões são baralhados a cada carregamento. A pontuação conta a primeira verificação.
 */
(function () {
  function shuffle(arr) {
    for (let i = arr.length - 1; i > 0; i--) {
      const j = Math.floor(Math.random() * (i + 1));
      [arr[i], arr[j]] = [arr[j], arr[i]];
    }
    return arr;
  }

  function el(tag, cls, html) {
    const e = document.createElement(tag);
    if (cls) e.className = cls;
    if (html != null) e.innerHTML = html;
    return e;
  }

  function setup(root) {
    const buckets = Array.from(root.querySelectorAll(":scope > .sd-bucket"));
    const items = Array.from(root.querySelectorAll(":scope > .sd-item"));
    const prompt = root.dataset.prompt || "Arrasta cada cartão para a categoria certa.";

    root.innerHTML = "";
    root.appendChild(el("p", "sd-prompt", prompt));
    const pool = el("div", "sd-zone sd-pool");
    pool.dataset.zone = "";
    pool.setAttribute("aria-label", "Cartões por classificar");
    root.appendChild(pool);

    const grid = el("div", "sd-buckets");
    grid.style.gridTemplateColumns = `repeat(${buckets.length}, minmax(0, 1fr))`;
    const zones = buckets.map((b, i) => {
      const col = el("div", "sd-zone sd-col");
      col.dataset.zone = b.dataset.key;
      col.tabIndex = 0;
      const head = el("div", "sd-head", `<span class="sd-num">${i + 1}</span> ${b.innerHTML}`);
      col.appendChild(head);
      col.setAttribute("aria-label", "Categoria " + b.textContent.trim());
      grid.appendChild(col);
      return col;
    });
    root.appendChild(grid);

    const bar = el("div", "sd-bar");
    const checkBtn = el("button", "sd-check", "Verificar");
    const resetBtn = el("button", "sd-reset", "Recomeçar");
    const score = el("span", "sd-score");
    score.setAttribute("aria-live", "polite");
    bar.append(checkBtn, resetBtn, score);
    root.appendChild(bar);

    shuffle(items).forEach(it => {
      it.tabIndex = 0;
      it.setAttribute("role", "button");
      const why = el("span", "sd-why");
      why.textContent = it.dataset.why || "";
      const body = el("span", "sd-body", it.innerHTML);
      it.innerHTML = "";
      it.append(body, why);
      pool.appendChild(it);
    });

    let selected = null, firstScore = null;

    const clearMark = it => it.classList.remove("sd-ok", "sd-bad");
    const select = it => {
      if (selected) selected.classList.remove("sd-sel");
      selected = (selected === it) ? null : it;
      if (selected) selected.classList.add("sd-sel");
    };
    const place = (it, zone) => {
      if (!zone || it.parentElement === zone) return;
      clearMark(it);
      zone.appendChild(it);
      it.classList.remove("sd-sel");
      if (selected === it) selected = null;
      score.textContent = pool.children.length ? `Faltam ${pool.children.length} por arrumar.` : "Todos arrumados. Verifica.";
    };

    /* Arrastar com pointer events (rato e toque). */
    items.forEach(it => {
      let start = null, clone = null, over = null;
      it.addEventListener("pointerdown", e => {
        if (e.button !== 0) return;
        start = { x: e.clientX, y: e.clientY };
        try { it.setPointerCapture(e.pointerId); } catch (_) { /* evento sintético */ }
      });
      it.addEventListener("pointermove", e => {
        if (!start) return;
        if (!clone && Math.hypot(e.clientX - start.x, e.clientY - start.y) < 6) return;
        if (!clone) {
          const r = it.getBoundingClientRect();
          clone = it.cloneNode(true);
          clone.classList.add("sd-drag");
          clone.style.width = r.width + "px";
          clone.dataset.dx = start.x - r.left;
          clone.dataset.dy = start.y - r.top;
          document.body.appendChild(clone);
          it.classList.add("sd-ghost");
        }
        clone.style.left = (e.clientX - clone.dataset.dx) + "px";
        clone.style.top = (e.clientY - clone.dataset.dy) + "px";
        /* Auto-scroll quando o cartão chega perto do topo ou do fundo do ecrã. */
        const edge = 60;
        if (e.clientY > innerHeight - edge) scrollBy(0, 14);
        else if (e.clientY < edge) scrollBy(0, -14);
        clone.style.display = "none";
        const z = document.elementFromPoint(e.clientX, e.clientY)?.closest(".sd-zone");
        clone.style.display = "";
        if (over !== z) { over?.classList.remove("sd-over"); over = z && root.contains(z) ? z : null; over?.classList.add("sd-over"); }
      });
      const end = () => {
        if (clone) {
          clone.remove(); clone = null;
          it.classList.remove("sd-ghost");
          if (over) { over.classList.remove("sd-over"); place(it, over); }
          it.dataset.dragged = "1";
        }
        start = null; over = null;
      };
      it.addEventListener("pointerup", end);
      it.addEventListener("pointercancel", end);
      it.addEventListener("click", e => {
        e.stopPropagation();
        if (it.dataset.dragged) { delete it.dataset.dragged; return; }
        select(it);
      });
      it.addEventListener("keydown", e => {
        if (e.key === "Enter" || e.key === " ") { e.preventDefault(); select(it); }
      });
    });

    [pool, ...zones].forEach(z => z.addEventListener("click", () => { if (selected) place(selected, z); }));
    zones.forEach(z => z.addEventListener("keydown", e => {
      if ((e.key === "Enter" || e.key === " ") && selected) { e.preventDefault(); place(selected, z); }
    }));
    root.addEventListener("keydown", e => {
      const n = Number(e.key);
      if (selected && n >= 1 && n <= zones.length) { e.preventDefault(); place(selected, zones[n - 1]); selected?.focus(); }
    });

    checkBtn.addEventListener("click", () => {
      let ok = 0;
      items.forEach(it => {
        clearMark(it);
        const zone = it.parentElement.dataset.zone;
        if (!zone) return;
        const good = it.dataset.key.split(/\s+/).includes(zone);
        it.classList.add(good ? "sd-ok" : "sd-bad");
        if (good) ok++;
      });
      const left = pool.children.length;
      if (firstScore === null && left === 0) firstScore = ok;
      let msg = `${ok} de ${items.length} certos`;
      if (left) msg += ` · faltam ${left} por arrumar`;
      else if (ok < items.length) msg += " · lê a explicação dos vermelhos, muda-os e verifica outra vez";
      else msg = "✓ Todos certos";
      if (firstScore !== null) msg += ` · 1.ª verificação: ${firstScore}/${items.length}`;
      score.textContent = msg;
    });

    resetBtn.addEventListener("click", () => {
      shuffle(items.slice()).forEach(it => { clearMark(it); pool.appendChild(it); });
      score.textContent = "";
    });
  }

  document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll(".sort-drop").forEach(setup);
  });
})();
