# Overflow: achava que lança exception; código que passa no comparador por coincidência

Lição 8 concluída em 2026-12-06: quiz 7/8. Falhou a pergunta 4: respondeu que somar dois `int` acima de `Integer.MAX_VALUE` "lança uma exception ao correr a soma". O modelo mental certo é o contrário: o overflow é silencioso (JLS §4.2.2); só `Math.addExact` lança `ArithmeticException`. Provável confusão com a `ArithmeticException` do `BigDecimal.divide` (Lição 3). Reforçado na pergunta 1 do teste da fase 1.

**Evidence**: `exercicios/0008/`, executados pelo agente.
- `Revenue.java`: correto e conforme (`int` e `long` no mesmo ciclo, `BigDecimal.valueOf(sumInLong, 2)`).
- `Boxes.java`: saída conforme, mas **lógica errada**: `return numberOfBoxes + remain;` soma o resto em vez de 1. Os casos do enunciado (7, 6, 0, 13) têm todos resto 0 ou 1; com 8 itens dá 4 caixas (deviam ser 3), com 2 itens dá 2 caixas. Responsabilidade partilhada: os casos de teste do enunciado eram fracos.
- Pergunta de Produto (Stripe em cêntimos): boa intuição de que inteiros na menor unidade uniformizam o tratamento entre moedas e evitam erros de casas decimais. Não identificou o risco: a menor unidade varia por moeda (iene sem casas, algumas moedas com 3), por isso o valor nunca pode viajar sem a moeda, e código que assume "÷ 100" cobra 100 vezes mais em ienes.

**Implications**:
- "Passa no comparador" ≠ "está certo". É a ponte natural para testes automáticos com casos de fronteira (fase 6). No teste da fase 1, a revisão usa dados extra, e o enunciado avisa.
- Pensamento de Produto sobre dinheiro é sólido; o passo seguinte é pensar nos casos-limite (que moeda? que fronteira?). Retomar o "valor + moeda" na fase 2 (um `record Money(long minorUnits, String currency)`) e na fase 7 (colunas na BD).

**Atualização (2026-12-06)**: corrigiu o `boxesFor` com `remain > 0 ? 1 : 0`. Verificado pelo agente com os casos do enunciado e com 8, 5, 2, 11, 3, 1, 9 (restos 0, 1 e 2, fronteiras 1 e 3): tudo certo.
