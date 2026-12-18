# Rounding e allocation: aplica bem; falta perceber a invariante do DOWN

O utilizador concluiu a Lição 3 com 6/6 no quiz (incluindo o aquecimento, que retestava o binary floating point: a ideia errada da Lição 2 continua corrigida). Calculou o IVA com `setScale(2, RoundingMode.HALF_UP)` e fez a allocation das prestações com a soma certa.

**Evidence**: `exercicios/0003/Order.java` e `Installments.java`, revistos e executados pelo agente.

**Implications**:
- Usou `HALF_DOWN` em vez de `DOWN` na allocation. Para 100,00 / 3 funciona, mas o remainder pode ficar negativo. Testado no JDK: 200,00 / 3 dá 66,66 + 66,67 + 66,67 e 0,06 / 10 dá uma 1.ª prestação de **−0,03 €**. Falta-lhe a ideia de *invariante*: arredondar por baixo garante remainder ≥ 0. Pedida a correção; retomar "invariantes" quando chegarmos aos testes (fase 6) e ao design (fase 13).
- **Padrão recorrente (3.ª vez): desvio da especificação de saída.** `"€"` sem espaço, `VAT(0.23)` em vez de `VAT (23%)`, `Total:` em vez de `Sum:`. Na Lição 2 tinha omitido o ` €`. Usar isto como motivação concreta para testes automáticos (JUnit) na fase 6.
- Duplicação: `"100.00"` escrito duas vezes e `each.add(rest)` calculado duas vezes. Motivação para variáveis bem nomeadas e, mais tarde, métodos.
- Pergunta de Produto (IVA linha a linha vs. total): raciocínio orientado ao negócio (vender produtos individualmente). Ideia imprecisa a corrigir: "perder dinheiro para IVA". Com preços sem IVA, o IVA é pago pelo cliente e entregue ao Estado, por isso a diferença não é receita da loja. Com preços com IVA incluído, o método muda a receita líquida em cêntimos.
- Não respondeu à distribuição justa de 100,01 €: perguntar de novo como gancho para a Lição 4 (loops).

**Atualização**: corrigiu o `HALF_DOWN` para `DOWN` em `Installments.java`. Respondeu de memória à distribuição justa de 100,01 € em 3 prestações: "33,34 · 33,34 · 33,33", ou seja, repartir o resto cêntimo a cêntimo. Tem a ideia do algoritmo; falta programá-lo (Lição 4: conditionals e loops).
