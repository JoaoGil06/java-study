# Revisão acumulada 1: 17/20; `divide` posto em "não compila" e `final` confundido com immutable

Revisão acumulada 1 (Lições 1 a 14) feita em 2026-12-16. Quiz 11/12 à primeira, drag and drop 6/9 na 1.ª verificação (8/9 na 2.ª), caderno 4/4. Nota: 21/25 → **17/20**.

**Evidence:**
- Quiz 12: `final GiftCard card = ...; card.redeem(...)` → escolheu "não compila: um object final não pode mudar de estado". Confunde `final` (a variável não muda de seta) com immutable (a class não deixa mudar o object), apesar de acertar no caderno que `BigDecimal.add` e `String.toLowerCase` não mudam o valor.
- Drag and drop: `new BigDecimal("10").divide(new BigDecimal("3"))` sem scale ficou em "não compila" mesmo depois da 2.ª verificação (é `ArithmeticException` ao correr). Mais um caso do ponto fraco compile time vs runtime: julgou por um **valor** (10/3 não acaba) como se o compiler fizesse as contas. Os outros 2 cartões falhados na 1.ª verificação não foram identificados.
- Caderno 4/4: reference partilhada de array, `int + int` antes da String, immutable (`add`, `toLowerCase`), divisão de int.
- Pergunta de controlo no chat, certa: `final int[] stock` → `stock[0] = 9` compila, `stock = new int[3]` não ("não podemos alterar o array inteiro", que é impreciso: o que não se pode é apontar a variável para outro array; os 3 elementos podem mudar um a um). `10 / boxes` com `boxes = 0` → exception ao correr ✓.

**Implications:**
- Heurística nova para compile time vs runtime, a reforçar: **"depende de um valor ou de um tipo?"** (valor → runtime; tipo/assinatura → compiler). Complementa o "quem escolheu" da L15.
- `final` vs immutable: voltar num aquecimento com outra superfície (ex.: `final List<String>` + `add`, na fase das collections; field `final` num record com um array lá dentro: defensive copy).
- A 1.ª verificação do drag and drop (6/9) é a medida que conta: perguntar quais cartões falharam logo à primeira na próxima vez.
