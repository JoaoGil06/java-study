# Lição 10: encapsulation dominada; o `pay` passa no comparador por coincidência; Money como class

Lição 10 concluída em 2026-12-08. Quiz: tudo certo (aquecimento 2/2 + final 7/7). Drag and drop (1.º uso do `sort-drop`): 8/9 na 1.ª verificação.

**Evidence**: reportado pelo utilizador; `exercicios/0010/` corrido pelo agente no JDK 25 com dados extra.

- **Drag and drop:** pôs "valor em dinheiro: montante e moeda" em `class`. O modelo mental ainda é "dinheiro muda (o saldo sobe e desce), logo é mutable". Falta separar o **valor** (10,00 €, que nunca muda; uma conta dá um valor novo, como o `BigDecimal`) do **saldo de uma conta** (estado que aponta para valores diferentes ao longo do tempo).
- **Exercício:** conforme. Validações e mensagens exatas, `code` null/em branco tratado, `setScale(2)` no constructor, `compareTo` em vez de `equals`.
  - `redeem(new BigDecimal("40.010"))` funciona, mas o saldo fica `0.000`: o `subtract` fica com a maior scale. O invariant "2 casas" só é garantido no constructor. Ponto menor.
- **Desafio `pay`: saída conforme, lógica errada.** `smallestValue = balance.min(orderTotal)` e depois `if (smallestValue.compareTo(balance) <= 0)`: o mínimo é sempre ≤ ao saldo, por isso o `if` é sempre verdadeiro e o `else` nunca corre. Com saldo 40.01 e encomenda 10.00: devolve **-30.01** e esvazia o cartão. O caso do enunciado (encomenda > saldo) é exatamente o único em que o ramo certo coincide. **2.ª evidência** do padrão de LR 0010 (`Boxes.java`). Pedida correção.
- **Pergunta de Produto (setBalance para o apoio ao cliente): muito boa.** Recusou o setter; propôs `fixBalance` com identificador da conta, operador, justificação e persistência de um histórico (audit trail). Pensamento de compliance/negócio ao nível intermédio-sénior.
  - O que faltou: pedia o saldo **absoluto** novo. Melhor é um **ajuste** (delta, ex.: +5,00 €), registado como um movimento imutável: não perde atualizações feitas entretanto (lost update) e o saldo pode ser reconstruído pela soma dos movimentos (ledger).

**Implications**:
- Escrever casos de teste próprios antes de dizer "feito", sobretudo os ramos que o enunciado não exercita. Ponte direta para JUnit (fase 6). Nos enunciados, passar a dar 2 casos de saída que cubram ramos diferentes.
- Value object vs entity: retomar com o `record Money` (já previsto, LR 0010) na L11 ou L12. Perguntar no aquecimento da L11 com um caso novo.
- O ajuste como movimento imutável (`record BalanceAdjustment(...)`) é o exemplo perfeito para ligar record (o movimento) e class (o cartão). Retomar em L11 e outra vez em transações/BD (fase 7).

**Atualização (2026-12-08): `pay` corrigido.** Agora `amountToRedeem = balance.min(orderTotal)`, só faz `redeem` se for > 0 e devolve `orderTotal.subtract(amountToRedeem)`. Verificado pelo agente: encomenda maior, igual e menor do que o saldo, saldo 0 (o `if` evita a exception do `redeem(0)`, um caso que nem estava pedido), 0.01 e valor negativo. Tudo certo. Não acrescentou os 3 casos ao `main` como pedido: insistir na L11, onde o enunciado já os traz.
