# Optional já visto noutro curso; exercício da L38 resolvido pelo agente, a pedido

Em 2026-12-26 o utilizador disse que já tinha passado por este tema noutro curso e pediu: "podes resolver os exercícios, só quero mesmo confirmar".

**Evidence:**
- Perguntou se "nunca vir um null" não era já o `Optional`. Depois da explicação, previu bem as duas linhas: `Optional.empty().orElse("pending")` dá `pending`, e o mesmo num `Optional` que é `null` rebenta. Não escreveu o porquê.
- O código de `exercicios/0038` **não é dele**: foi escrito pelo agente (9/9 testes, `Main` exato, 14/14 escondidos). Não conta como prova de domínio.
- Não reportou quizzes nem classificação.

**Implications:**
- `Optional` = conhecimento prévio declarado; só a diferença entre `Optional.empty()` e `null` está verificada.
- Por verificar num aquecimento: `of` vs `ofNullable`, e o argumento do `orElse` que corre sempre. A L39 (lambdas) retoma isto com `orElseGet` e `map`.
- **Atualização (mesmo dia):** pediu para passar a aula à frente, sem responder à pergunta sobre o `orElse(createCart())`. L38 fechada. O argumento do `orElse` continua **por verificar**: é a pergunta 1 do aquecimento da L39.
- Como já fez outro curso, pode conhecer também lambdas e streams. A L39 tem um atalho: aquecimento e quiz final primeiro e, com no máximo uma falha em cada, só o exercício. Se o usar bem, manter o formato nas L40 a L42.
