# Lição 15: código conforme; compile time vs runtime classificado pelo momento, não por quem escolheu

Lição 15 reportada em 2026-12-15. Quiz final 6/6, desafios feitos, **drag and drop 4/8 na 1.ª verificação**, e o utilizador disse que a parte "JVM vs compiler" foi difícil. Aquecimento e pergunta de Produto por reportar.

**Evidence (drag and drop):** acertou os 4 cartões que repetiam os exemplos da lição (overload `line(p)`, `static label()`, override `summary()`, `discountFor` dentro do default). Falhou os 4 que pediam transferência, cada um por uma pista falsa:
- recusar um `protected summary()` → pôs runtime ("fala de override");
- `authorize()` dentro do `final pay()` → pôs compile time ("`final` = fixo"). O dynamic dispatch dentro de um method herdado já estava certo na L14 e no `discountFor` desta lição: o gatilho foi a palavra `final`;
- `fee()` herdado num `GiftCardPayment` sem `fee()` → pôs compile time ("o javac vê que não há `fee()` na subclass");
- constructor em `new BigDecimal(0.1)` → pôs runtime ("o `new` cria o object ao correr").

O erro de fundo é um só: classifica pelo **momento em que a coisa acontece** (e por palavras-chave), quando num programa compilado tudo acontece em runtime. A pergunta certa é **quem escolheu**: o javac grava escolhas no `.class` (overload, constructor, `static`) e recusa o que não é permitido; a JVM só escolhe o corpo de um method de instância. Fluência nos exemplos da lição, sem transferência.

**Evidence (código, `exercicios/0015/`, corrido no JDK 25):** `main` do enunciado ✓; desafio ✓ com o `Main` exato do enunciado (saldo 30.00, `12.5` → `12.50`); MB WAY 10.00/25.50/15.00/0.50 → 0.07/0.18/0.10/0.00; a mesma linha em variável `MbWayPayment`, `CardPayment`, `GiftCardPayment` ou `Payment`; array vazio → `0.00`; `javap` sem nenhum `invokestatic` de `label`. Os 3 bugs resolvidos (`@Override fee()`, `label()` de instância, `line(Payment)` funciona para todos). Por arrumar:
- ficaram os overloads `line(CardPayment)` e `line(MbWayPayment)`, que repetem o texto do detalhe. Verificado: se o detalhe do cartão mudar no `printPaymentData()`, o ecrã de confirmação diz `card ****1234` e o recibo `card ending 1234` (o bug 2 regressa);
- ficou o `fee(BigDecimal)` no `MbWayPayment` (o overload acidental, já sem uso);
- `label()` e `printPaymentData()` com valor por omissão (`"Payment"`, `"-"`) em vez de `abstract`: uma subclass que se esqueça dá uma linha errada em silêncio; com `abstract`, o javac recusa (`GiftCardPayment is not abstract and does not override abstract method label() in Payment`, verificado). É o tema da lição aplicado ao desenho: passar um erro de runtime para compile time;
- nome `printPaymentData()` para um method que devolve texto e não imprime;
- mudou o `Main` além da linha do array (saldo e valor 12.50); a versão exata do enunciado também passa.

Primeira vez que todos os casos extra passam sem correção (o padrão "certo só nos casos do `main`" tinha 4 evidências: L8, L10, L11, L14).

**Implications:**
- Reforço acrescentado à L15 (`#reforco`): a regra "quem escolheu?", fluxograma de 2 perguntas (compila? com outro object, sem recompilar a chamada, muda?), tabela das 4 pistas falsas, experiência de recompilar só uma class (`exercicios/0015-experiencia/`, JLS §13.4.23–24: o override novo é apanhado pelo `Main.class` antigo, o overload novo não) e 2.ª ronda de drag and drop com 8 cartões novos (as mesmas 4 armadilhas, superfícies diferentes).
- Aquecimento da L16: a pergunta 3 (IllegalState vs IllegalArgument) foi trocada por "qual destas escolhas é da JVM" (as 4 pistas numa pergunta).
- Voltar a perguntar no teste da fase 2 (cartões com `final`, `new`, erro de compilação e method herdado) e na fase 9: o problema da self-invocation do Spring (`this.x()` dentro de um bean não passa pelo proxy) assenta em saber o que o `this` é ao correr.
- "Se a resposta depende do tipo, pô-la num `abstract`" (o compiler obriga cada subclass) é um princípio de desenho a retomar na L16+ e na fase 13.

**Fecho (2026-12-15):** aquecimento 4/4; 2.ª ronda do drag and drop (8 cartões novos) **8/8 à 1.ª verificação**; respondeu certo às perguntas A/B no chat ("que method?" = javac, "que versão?" = JVM). Na correção apagou primeiro o `fee()` com `@Override` em vez do `fee(BigDecimal)` (o bug 1 voltou: MB WAY 0.00); corrigido e verificado: todos os casos passam, com um só `line(Payment)`. Produto (contra-reembolso): não serve como subclass, com bom argumento (o `Payment` não deve depender da encomenda); faltou o Liskov (`pay()`/`isPaid()` a mentir) e propôs um pagamento que lê o estado da encomenda (seta ao contrário: um evento de cobrança muda o pagamento). **Pedido do utilizador:** mais exercícios de reforço sobre isto no futuro, para garantir que ficou. Fluência demonstrada; falta storage strength: espaçar.
