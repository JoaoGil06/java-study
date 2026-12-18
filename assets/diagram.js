/* Diagramas Mermaid com paleta Dracula.
 *
 * Uso: inclua no <head> (script clássico, NÃO type="module": módulos locais
 * são bloqueados quando a página é aberta via file://)
 *   <script src="../assets/diagram.js" defer></script>
 * e escreva:
 *   <figure class="diagram">
 *     <pre class="mermaid">
 *       flowchart LR
 *         A --> B
 *     </pre>
 *     <figcaption>Legenda curta.</figcaption>
 *   </figure>
 *
 * Classes de destaque na paleta Dracula: copie para dentro do diagrama quando precisar
 * e aplique com `class NoX ok;`:
 *   classDef ok fill:#1f3a2a,stroke:#50fa7b,color:#f8f8f2
 *   classDef bad fill:#3a1f24,stroke:#ff5555,color:#f8f8f2
 *   classDef focus fill:#2e2540,stroke:#bd93f9,color:#f8f8f2
 */
(function () {
  const s = document.createElement("script");
  s.src = "https://cdn.jsdelivr.net/npm/mermaid@11/dist/mermaid.min.js";
  s.onload = () => {
    window.mermaid.initialize({
      startOnLoad: false,
      theme: "base",
      fontFamily: "system-ui, sans-serif",
      themeVariables: {
        darkMode: true,
        background: "#121215",
        primaryColor: "#282a36",
        primaryTextColor: "#f8f8f2",
        primaryBorderColor: "#bd93f9",
        secondaryColor: "#44475a",
        secondaryTextColor: "#f8f8f2",
        secondaryBorderColor: "#ff79c6",
        tertiaryColor: "#1e1f29",
        tertiaryTextColor: "#f8f8f2",
        tertiaryBorderColor: "#6272a4",
        lineColor: "#8be9fd",
        textColor: "#f8f8f2",
        edgeLabelBackground: "#121215",
        clusterBkg: "#1e1f29",
        clusterBorder: "#6272a4",
        noteBkgColor: "#44475a",
        noteTextColor: "#f8f8f2",
        noteBorderColor: "#f1fa8c",
        actorBkg: "#282a36",
        actorBorder: "#bd93f9",
        actorTextColor: "#f8f8f2",
        signalColor: "#8be9fd",
        signalTextColor: "#f8f8f2",
        fontSize: "15px"
      }
    });
    window.mermaid.run({ querySelector: "pre.mermaid" });
  };
  document.head.appendChild(s);
})();
