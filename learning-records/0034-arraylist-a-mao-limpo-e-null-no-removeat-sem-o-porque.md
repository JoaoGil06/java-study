# ArrayList à mão limpo; põe o null no removeAt, mas falha a pergunta sobre porquê

Em 2026-12-22 o utilizador reportou a Lição 29 (array vs `ArrayList` e Big-O): drag and drop todo certo; quiz com 2 erros; exercício terminado; respondeu à pergunta de Produto.

**Evidence:**
- Exercício `exercicios/0029`: 20/20 testes, **41/41 casos escondidos** à 1.ª, sem `java.util` no `SkuList`. O C com o acumulado em `long` (passa `[2147483647, 1]`): o overflow não voltou a falhar aqui.
- As duas últimas linhas do `Main` ficaram comentadas, por isso a saída tinha 5 linhas em vez de 6. Com elas ativas, a saída sai certa.
- Revisão à mão: o `contains` percorre o array inteiro (até à capacity) em vez de parar no `size`. Só está certo porque o `removeAt` põe a célula a `null` e as células por usar são `null`. Há uma variável morta (`String item = ""`) no `removeAt`.
- Pergunta de previsão B errada: o que causa uma reference que fica na célula depois do `removeAt`. No entanto, o código dele **põe** `items[lastItemPos] = null`.
- Quiz final 3 errado (ArrayDeque para uma fila). O utilizador queixou-se, com razão: o `ArrayDeque` só tinha sido nomeado, nunca ensinado. A pergunta foi trocada por uma sobre o custo do `remove(0)`.
- Produto: "se vendermos o stock todo, quanto tempo demora a gerar o gráfico?". Está certo: testar com o pior volume realista, ligado à complexidade. Melhorou em relação à LR 0032, onde faltava a ligação aos dados de produção.

**Implications:**
- O ligar "uma reference que fica guardada ⇒ o GC não pode recuperar ⇒ leak" ainda não está automático (L25). Escreveu o null por imitação da animação, não pelo modelo. Perguntar outra vez num aquecimento, noutro contexto (ex.: uma cache que guarda a encomenda depois de entregue).
- Hábito a corrigir: percorrer o array até ao `length` em vez de ir só até ao `size` (os dados válidos vs a capacity). Vai voltar no `HashMap` por dentro (buckets vazios).
- Big-O: classificou os 9 cartões sem erro e escreveu o O(n) do C sozinho. Uma boa base para o `HashMap` por dentro.
- Reforça a regra "nenhuma API sem lição de uso" (memória `no-api-before-its-lesson`): também vale para quizzes e cartões, não só para os exercícios.
