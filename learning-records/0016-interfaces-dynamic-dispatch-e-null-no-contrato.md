# Lição 13: classes dos descontos certas; dynamic dispatch dentro de um default method falhou; "devolver null" para alargar o contrato

Lição 13 reportada em 2026-12-13. Aquecimento: tudo certo. Quiz final: todas menos a 3. Drag and drop: 6/7. Utilizador disse "fiz tudo" nos desafios.

**Evidence**: o agente correu `exercicios/0013/` no JDK 25.
- `PercentOff`, `FixedOff`, `NoDiscount`, `DiscountPolicy` sealed: todos os casos extra certos (PercentOff 0/101/-1 → mensagem exata, 100 % de 40.00 → 40.00, 15 % de 19.99 → 3.00, 10 % de 0.25 → 0.02, FixedOff null/0/-1 → mensagem exata, FixedOff(5) sobre 5.00 → 5.00 e sobre 0.00 → 0.00, toString `amount=5.00`).
- **`Main.java` não compila** (falta o `;` a fechar a switch expression: `';' expected`) e o `PercentOff` dá `10 off` em vez de `10% off`. O "fiz tudo" não foi verificado no comparador (4.ª evidência do padrão; regra "feito = ✓" das notas).
- **`Checks.java` obrigatório não existe.**
- **Quiz 3 errado:** `p.finalPrice(subtotal)` com `p` a apontar para um `FixedOff`: que `discountFor` corre dentro do default `finalPrice`. Não ligou que a chamada dentro do default é `this.discountFor(...)` e que o `this` é o object real (FixedOff). Dynamic dispatch percebido na chamada direta, não dentro de um method herdado.
- **Drag and drop:** "O SUMMER15 só vale de 1 a 31 de agosto" posto em "class nova". Datas de validade são colunas do código promocional (dados), não comportamento novo. A distinção código vs tipo (falhada na L12) melhorou mas ainda não é sólida quando o cartão fala de uma regra (validade).
- **Pergunta de Produto:** certo que o contrato `discountFor(subtotal)` não chega, e muito bem que **a acumulação é decidida pelo checkout, cada desconto só sabe de si** (responsabilidade única). Falhas:
  - propôs acrescentar um segundo method à interface e as outras classes **devolverem null**: rompe o contrato (quem chama recebe null e rebenta com NPE; o `finalPrice` não sabe qual chamar). Uma interface deve prometer só o que todos os implementadores conseguem cumprir (Liskov / Interface Segregation, a nomear na L14–L15);
  - a solução é **mudar o input do único method**: `discountFor(Cart cart)` ou `discountFor(List<OrderLine> lines)`. O PercentOff e o FixedOff mudam uma linha (passam a usar `cart.subtotal()`), o BuyThreePayTwo usa as linhas;
  - `int quantity, Product[] products` duplica o que o `OrderLine` (L9) já junta (produto + preço + quantidade).

**Implications**:
- Aquecimento da L14: default method que chama um abstract method (que versão corre), e "porque é que devolver null num method de interface é mau".
- Validade/datas de um código promocional: voltar a perguntar no drag and drop da L14 ou na revisão de janeiro.
- L13 fechada em 2026-12-13: `Main.java` corrigido (✓); o utilizador não quis escrever o `Checks.java`, o agente correu 24 casos do enunciado, todos certos.
- Null como "não se aplica": tema para Optional (fase 3/4) e para o null object pattern (o `NoDiscount` já é um).
