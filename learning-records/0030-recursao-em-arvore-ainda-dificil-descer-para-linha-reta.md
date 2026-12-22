# A recursão em árvore continua difícil; o reforço desce para uma linha reta

Em 2026-12-21, depois dos Exercícios A e B da Lição 23 (feitos com muita ajuda: no B, ~6 voltas de perguntas e a solução dada no fim), o utilizador pediu "algo mais simples ainda" para dominar as três famílias de recursão que ele próprio nomeou: **agregar**, **procurar** e **transformar**. O Exercício C da Lição 23 continua por fazer.

**Evidence:**
- Pedido explícito: "ainda estou a sentir muita dificuldade, sinto que preciso de algo mais simples para dominar melhor".
- Nas LR 0028 e nas notas de 2026-12-20/21, os bloqueios foram sempre em três sítios que aparecem juntos nos exercícios de árvore: combinar várias respostas das filhas (`maxDepth` a somar; `hiddenInMenu` com o `return` do primeiro ≠ 0 copiado do A), dizer "não está aqui" a partir de uma filha, e passar estado como parâmetro extra. As perguntas conceptuais, respondidas em palavras, costumam sair certas.
- Ele dá nomes às famílias, e isso mostra que já vê os padrões. O que falta é passar de um padrão ao código sem esqueleto.

**Implications:**
- Lição 26: uma cadeia (`Stop` com `next`) tira o `for` e as várias respostas; os parâmetros extra só entram no último exercício. Para cada família, primeiro um exemplo resolvido e depois um "irmão" para escrever: o *worked example* seguido de um problema parecido.
- A verificar no relatório da L26: se escreve os 4 sem esqueleto; se no B e no D diz "não há" sem ajuda; se no D o número desce como parâmetro (ou sobe, também é válido).
- Se a L26 sair limpa, o C da L23 (subir pelo `parentId`, que é uma linha reta) deve sair com pouca ajuda. Só depois voltar às árvores, com o mesmo formato (exemplo resolvido + irmão), antes do teste da fase 3.
- Se a L26 também custar, o problema não é a árvore mas o salto "resposta da chamada → a minha resposta" (o general case). Aí, exercícios só de trace (prever o `return` de cada frame) antes de escrever código.
