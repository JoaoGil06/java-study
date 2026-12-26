# Map e Set limpos à primeira; na pergunta de Produto propõe normalizar o email

Em 2026-12-23 o utilizador reportou a Lição 31 (`Map` e `Set` na prática): quizzes e drag and drop todos certos, exercício terminado, respondeu à pergunta de Produto.

**Evidence:**
- Exercício `exercicios/0031`: 12/12 testes, `Main` exato, **14/14 casos escondidos** à 1.ª.
- `uniqueEmails` usa o `boolean` do `Set.add` para decidir se acrescenta à lista: O(n) e mantém a ordem.
- `Stock.available` faz um só `get` e testa o `null`, guardado num `Integer`: evitou o unboxing de `null` (LR 0032).
- O field do `Stock` é `private final`, o que faltou na LR 0035.
- Detalhe: declara variáveis e fields como `HashMap`/`HashSet` em vez de `Map`/`Set`.
- Produto: a Rita recebe emails em duplicado; perguntar se devemos normalizar para minúsculas. Certo. Faltou dizer que a regra tem de ser a mesma no registo e no login.
- O commit do exercício ainda não estava feito.

**Implications:**
- As bases de `Map`/`Set` que faltavam na L28 estão adquiridas. Pode abrir o `HashMap`.
- O contrato `equals`/`hashCode` continua exposto mas não verificado (LR 0033): o passo 5 da L32 (`Variant`) é a verificação.
- Declarar pelo tipo da interface (`Map<…> x = new HashMap<>()`): lembrar na próxima revisão de código.
