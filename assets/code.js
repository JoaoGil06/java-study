/* Realce de sintaxe com tema Dracula (cores em assets/style.css).
 *
 * Uso: inclua no <head>
 *   <script src="../assets/code.js" defer></script>
 * e escreva o código em <pre><code class="language-java">...</code></pre>.
 * Blocos de saída/erro (<pre class="out"> / <pre class="err">) não são realçados.
 */
(function () {
  const BASE = "https://cdnjs.cloudflare.com/ajax/libs/highlight.js/11.9.0/";
  const LANGS = ["java", "sql", "yaml", "properties", "bash", "json", "xml"];

  function load(src) {
    return new Promise((ok, fail) => {
      const s = document.createElement("script");
      s.src = src; s.onload = ok; s.onerror = fail;
      document.head.appendChild(s);
    });
  }

  load(BASE + "highlight.min.js")
    .then(() => Promise.all(LANGS.map(l => load(BASE + "languages/" + l + ".min.js").catch(() => {}))))
    .then(() => {
      document.querySelectorAll("pre:not(.out):not(.err):not(.mermaid) code")
        .forEach(el => window.hljs.highlightElement(el));
    })
    .catch(() => { /* sem internet: o código continua legível em texto Dracula simples */ });
})();
