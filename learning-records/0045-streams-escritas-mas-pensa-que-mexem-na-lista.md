# Streams: os pipelines saem, mas ainda pensa que a stream mexe na lista de origem

Em 2026-12-26 o utilizador reportou a Lição 41: aquecimento 4/4, quiz final 2/4 (falhou a 2, quantas vezes corre o `filter` antes do `findFirst`; e a 4, a lista depois do `sorted`), exercício terminado, respondeu à pergunta de Produto. Drag and drop e caderno não reportados; opções escolhidas desconhecidas.

**Evidence:**
- Exercício `exercicios/0041`: 8/8 testes, `Main` exato, 12/12 casos escondidos, sem ciclos. Lambdas, method references e o `Optional` do `findFirst` bem usados (o passo 4 com um exemplo paralelo dado no chat).
- Três dos quatro methods copiam a lista (`new ArrayList<>(this.orders)`) antes do `.stream()`. É coerente com a falha na pergunta 4: protege-se de uma alteração que a stream não faz.
- O `summariesOf` tem um `sorted` por id que ninguém pediu. Compara texto, e a `A-10` fica antes da `A-9`. Os meus testes não o apanhavam: acrescentado um, vermelho.
- Passo 3: dois critérios encadeados com variáveis com nome, na direção certa. Aquecimento: sinal do `compare` e subtração, ambos certos.
- Produto: mais recentes primeiro, 25 de cada vez, com paginação para as mais antigas.

**Implications:**
- L41 fica aberta até os 9 testes estarem verdes.
- **Comparator (LR 0044): direção e subtração recuperadas**; basta espaçar.
- "A stream não mexe na origem" e "o `findFirst`/`anyMatch` param cedo": no aquecimento da L42 com outra superfície. Se voltarem a falhar, pedir uma previsão com o `Lazy.java`.
- Verificar à mão, na L42, se deixou de copiar a lista.
- Tem intuição de paginação: usá-la como entrada para o `LIMIT` em SQL e para a paginação da API.
