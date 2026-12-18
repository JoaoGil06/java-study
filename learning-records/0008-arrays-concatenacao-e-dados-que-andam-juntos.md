# Arrays percebidos; a concatenação com `+` é um equívoco ativo; intuição certa sobre agrupar dados

Lição 6 concluída em 2026-12-05: quiz 6/7 (aquecimento incluído). Falhou só a última pergunta, `"Installment " + i + 1` com `i = 0` (resposta certa: `Installment 01`). O mesmo equívoco aparece no código entregue, por isso não foi distração: é um modelo mental errado de como `+` avalia (da esquerda para a direita; depois de uma String, `+` cola texto, JLS §15.18).

**Evidence**: `exercicios/0006/`, executados pelo agente no JDK 25.
- `Prices.java`: correto (`Subtotal: 75.39 €`).
- `OrderLines.java`: saída conforme à especificação, caractere a caractere. Aqui usou `(i + 1)` com parênteses, corretamente.
- `Installments.java`: **não conforme**, embora tenha dito "fiz todos". Imprime `Installment 01`, `11`, `21`; o cabeçalho sai 6 vezes por valor (dentro do ciclo e dentro do `allocate`); `new BigDecimal[3]` fixo em vez de `count`; não há `printInstallments` (o ciclo está copiado três vezes no `main`). O `allocate` em si calcula bem.
- Pergunta de design (dois arrays paralelos): respondeu "devemos ter outra estrutura de dados para associar a quantidade e preços". A direção está certa. Não descreveu os dois modos de falha: preço a mais dá `ArrayIndexOutOfBoundsException` ao correr; quantidade a mais é ignorada em silêncio (o subtotal sai "certo" e errado). Ambos verificados no JDK pelo agente.

**Implications**:
- **Desvio da especificação, 5.ª vez.** O comparador de saída existia na lição e o exercício foi dado como feito sem ✓. Hipótese atualizada: o problema não é só comparar a olho, é não correr a verificação antes de dizer "feito". Na Lição 7, pedir explicitamente o ✓ do comparador como condição de "feito" e pedir que cole a saída quando reportar.
- A Lição 7 (Strings) abre com este erro de `+`, com animação passo a passo da avaliação (`assets/expr-sim.js`).
- A intuição "preço e quantidade andam juntos" é o gancho para a fase 2 (OO): `record OrderLine(BigDecimal price, int quantity)` com um method `total()`, testado pelo agente. Usar esta resposta como motivação quando chegar às classes.

**Atualização (2026-12-05)**: corrigiu o `Installments.java` em duas iterações (primeiro `(i + 1)` e o cabeçalho no `main`; depois tirou o `println` do `allocate`). A saída ficou igual à especificação, caractere a caractere (diff feito pelo agente). Continuam por corrigir dois pontos que não mudam a saída: `new BigDecimal[3]` fixo (com `count = 4` dá `ArrayIndexOutOfBoundsException`, verificado) e o ciclo copiado três vezes no `main` (falta `printInstallments`). Padrão confirmado: corrige bem quando o desvio é apontado; os desvios "invisíveis na saída" (valores fixos, duplicação) são o próximo alvo, e os testes da fase 6 vão apanhá-los.

**Atualização (2026-12-06)**: extraiu `printInstallments(BigDecimal total, BigDecimal[] installments)`, que recebe o array já calculado em vez de chamar `allocate` (variante válida e boa: separa cálculo de apresentação). Duplicação resolvida; saída conforme. O `new BigDecimal[3]` continua (com `count = 4` rebenta, verificado). Segunda vez que este ponto escapa depois de apontado: valores fixos ("magic numbers") são um ponto fraco a vigiar.
