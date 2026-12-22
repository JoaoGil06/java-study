# Pass-by-value dominado; as validações de null do enunciado ficaram de fora outra vez

Em 2026-12-21 o utilizador reportou a Lição 24 (pass-by-value e object lifecycle): quiz todo certo, drag and drop certo à 2.ª verificação, exercício feito e com commit, resposta de Produto dada.

**Evidence:**
- Exercício `exercicios/0024` (commit `3d615df`): os 12 testes do enunciado passam, o `Main` sai exato, e há 25/27 casos escondidos. As 3 correções estão certas pela razão certa: A `cart.clear()` em vez de reatribuir, B `total = total.add(...)`, C array novo. O D valida os nulls antes de mexer, compara com `==` e só depois junta e limpa. **Falharam os 2 nulls escritos no enunciado e não cobertos pelos testes:** B `cart` null e C `netPrices` null davam NPE em vez de `IllegalArgumentException` (`Cart is required`, `Prices are required`).
- O `RESPOSTAS.md` (o que cada chamada copiou e o que faria o `mergeGuestCart(cart, cart)` ingénuo) não foi escrito, e o exercício de papel não foi reportado.
- Drag and drop: o erro da 1.ª verificação veio do enunciado, que era ambíguo. Dizia "mexe num parâmetro", mas os cartões não mostravam a assinatura, e o `total` era uma variável local na Parte B. Corrigido: cada cartão passou a ser um method inteiro (`void m(Cart cart) { ... }`).
- Produto (1 ou 2 camisolas): escolheu 2 e decidiu uma regra (fundir e somar as quantidades) com um argumento de negócio (risco menor). Não disse o que mostrava à Rita.
- Commit: mensagem em estilo Conventional Commits (`feat: lesson 0024`); levou o workspace todo e não só a 0024.

**Implications:**
- Pass-by-value (cópia da reference, mudar o object vs reatribuir, immutables) está adquirido. Fica para o aquecimento espaçado e não precisa de reforço.
- Padrão que se repete (LR 0011, 0019): **os casos do enunciado que os testes visíveis não cobrem ficam por fazer.** No próximo exercício, deixar visível pelo menos um teste de null, ou pedir-lhe uma checklist "li cada linha do enunciado" antes de reportar.
- Nas perguntas de Produto, lembrar-lhe as duas metades (o que decides **e** o que comunicas ao cliente).
- Nos drag and drop sobre código, mostrar o contexto que a decisão exige (a assinatura, o tipo) dentro do cartão.
